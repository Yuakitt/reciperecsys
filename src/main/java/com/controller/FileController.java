package com.controller;

import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.entity.ChatEntity;
import com.entity.DailyplanEntity;
import com.entity.UsersEntity;
import com.service.ChatService;
import com.service.DailyplanService;
import com.service.UsersService;
import com.utils.AIUitl;
import com.utils.Base64Util;
import com.utils.HttpUtil;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONObject;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.annotation.IgnoreAuth;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.ConfigEntity;
import com.entity.EIException;
import com.service.ConfigService;
import com.utils.R;

/**
 * 上传文件映射表
 */
@RestController
@RequestMapping("file")
@SuppressWarnings({"unchecked","rawtypes"})
public class FileController{
	@Autowired
    private ConfigService configService;
	
	@Autowired
	private ChatService chatService;
	
	@Autowired
	private DailyplanService dailyplanService;
	
	@Autowired
	private UsersService usersService;

	/**
	 * 上传文件
	 */
	@RequestMapping("/upload")
	public R upload(@RequestParam("file") MultipartFile file,String type) throws Exception {
		if (file.isEmpty()) {
			throw new EIException("上传文件不能为空");
		}
		String fileExt = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf(".")+1);
		File path = new File(ResourceUtils.getURL("classpath:static").getPath());
		if(!path.exists()) {
		    path = new File("");
		}
		File upload = new File(path.getAbsolutePath(),"/upload/");
		if(!upload.exists()) {
		    upload.mkdirs();
		}
		String fileName = new Date().getTime()+"."+fileExt;
		File dest = new File(upload.getAbsolutePath()+"/"+fileName);
		file.transferTo(dest);
		if(StringUtils.isNotBlank(type) && type.equals("1")) {
			ConfigEntity configEntity = configService.selectOne(new EntityWrapper<ConfigEntity>().eq("name", "faceFile"));
			if(configEntity==null) {
				configEntity = new ConfigEntity();
				configEntity.setName("faceFile");
				configEntity.setValue(fileName);
			} else {
				configEntity.setValue(fileName);
			}
			configService.insertOrUpdate(configEntity);
		}
		return R.ok().put("file", fileName);
	}
	
	/**
	 * 下载文件
	 */
	@IgnoreAuth
	@RequestMapping("/download")
	public ResponseEntity<byte[]> download(@RequestParam String fileName) {
		try {
			File path = new File(ResourceUtils.getURL("classpath:static").getPath());
			if(!path.exists()) {
			    path = new File("");
			}
			File upload = new File(path.getAbsolutePath(),"/upload/");
			if(!upload.exists()) {
			    upload.mkdirs();
			}
			File file = new File(upload.getAbsolutePath()+"/"+fileName);
			if(file.exists()){
				HttpHeaders headers = new HttpHeaders();
			    headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);    
			    headers.setContentDispositionFormData("attachment", fileName);    
			    return new ResponseEntity<byte[]>(FileUtils.readFileToByteArray(file),headers, HttpStatus.CREATED);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return new ResponseEntity<byte[]>(HttpStatus.INTERNAL_SERVER_ERROR);
	}

	public static final String API_KEY = "aJ7fTuDDnz782VTyCuG9QBbx";
	public static final String SECRET_KEY = "bKNTo35UcFn0ai512AqPDyn5HTjNgXnU";
	public static final String URL ="https://aip.baidubce.com/rest/2.0/image-classify/v2/dish";
	static final OkHttpClient HTTP_CLIENT = new OkHttpClient().newBuilder().build();

	static String getAccessToken() throws Exception {
		okhttp3.MediaType mediaType = okhttp3.MediaType.parse("application/x-www-form-urlencoded");
		okhttp3.RequestBody body = RequestBody.create(mediaType, "grant_type=client_credentials&client_id=" + API_KEY
				+ "&client_secret=" + SECRET_KEY);
		Request request = new Request.Builder()
				.url("https://aip.baidubce.com/oauth/2.0/token")
				.method("POST", body)
				.addHeader("Content-Type", "application/x-www-form-urlencoded")
				.build();
		Response response = HTTP_CLIENT.newCall(request).execute();
		return new JSONObject(response.body().string()).getString("access_token");
	}

	@IgnoreAuth
	@RequestMapping("/upload2")
	public R upload2(@RequestParam("file") MultipartFile file, String type, 
					 @RequestParam(required = false) Long userid,
					 @RequestParam(required = false) String useridStr) throws Exception {
		if (file.isEmpty()) {
			throw new EIException("上传文件不能为空");
		}
		
		// 尝试从不同参数获取userid
		Long finalUserid = userid;
		if (finalUserid == null && StringUtils.isNotBlank(useridStr)) {
			try {
				finalUserid = Long.parseLong(useridStr);
			} catch (Exception e) {
				System.out.println("解析useridStr失败: " + useridStr);
			}
		}
		System.out.println("接收到的userid: " + finalUserid);
		
		byte[] imgData = file.getBytes();
		String fileExt = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf(".")+1);
		File path = new File(ResourceUtils.getURL("classpath:static").getPath());
		if(!path.exists()) {
			path = new File("");
		}
		File upload = new File(path.getAbsolutePath(),"/upload/");
		if(!upload.exists()) {
			upload.mkdirs();
		}
		String fileName = new Date().getTime()+"."+fileExt;
		File dest = new File(upload.getAbsolutePath()+"/"+fileName);
		file.transferTo(dest);

		// 调用百度菜品识别API
		String imgStr = Base64Util.encode(imgData);
		String imgParam = URLEncoder.encode(imgStr, "UTF-8");
		String param = "image=" + imgParam;
		String accessToken = getAccessToken();
		String result = HttpUtil.post(URL, accessToken, param);
		System.out.println("百度识别结果: " + result);

		// 解析识别结果，构建AI分析提示
		String aiAnalysis = "";
		String dishSummary = "";
		try {
			JSONObject jsonResult = new JSONObject(result);
			if (jsonResult.has("result")) {
				JSONArray resultArray = jsonResult.getJSONArray("result");
				StringBuilder dishInfo = new StringBuilder();
				StringBuilder dishNames = new StringBuilder();
				
				for (int i = 0; i < resultArray.length() && i < 5; i++) {
					JSONObject dish = resultArray.getJSONObject(i);
					String name = dish.getString("name");
					double probability = dish.getDouble("probability");
					
					if (probability > 0.1) {
						dishInfo.append(name);
						if (dish.has("calorie") && !dish.isNull("calorie")) {
							dishInfo.append("(卡路里:").append(dish.getString("calorie")).append(")");
						}
						dishInfo.append("、");
						dishNames.append(name).append("、");
					}
				}
				
				if (dishInfo.length() > 0) {
					dishInfo.deleteCharAt(dishInfo.length() - 1);
					dishNames.deleteCharAt(dishNames.length() - 1);
					dishSummary = dishNames.toString();
					
					// 调用AI进行营养分析和建议
					String aiPrompt = "用户拍照识别到的菜品有：" + dishInfo.toString() + 
						"。请分析这些菜品的营养成分（卡路里、蛋白质、脂肪、碳水等），" +
						"评价是否健康均衡，并推荐下一餐应该吃什么来平衡营养。简洁回答，不超过150字。";
					aiAnalysis = AIUitl.getResponse(aiPrompt);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			aiAnalysis = "识别结果解析失败，请重新拍照尝试。";
		}

		// 保存到聊天记录和饮食档案（改为不自动保存，由用户确认后保存）
		System.out.println("识别完成，finalUserid: " + finalUserid + ", dishSummary: " + dishSummary);

		return R.ok()
			.put("file", fileName)
			.put("result", result)
			.put("aiAnalysis", aiAnalysis)
			.put("dishSummary", dishSummary);
	}
}
