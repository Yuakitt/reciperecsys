// pages/dish/dish.js
Page({

    /**
     * 页面的初始数据
     */
    data: {
        baseUrl: 'http://127.0.0.1:8080/reciperecsys/',
        imagePath: '',
        results: [],
        loading: false
    },

    /**
     * 生命周期函数--监听页面加载
     */
    onLoad(options) {

    },

    /**
     * 选择图片
     */
    chooseImage() {
        wx.chooseMedia({
            count: 1,
            mediaType: ['image'],
            sourceType: ['album', 'camera'],
            maxDuration: 30,
            camera: 'back',
            success: (res) => {
                const tempFilePath = res.tempFiles[0].tempFilePath;
                this.setData({
                    imagePath: tempFilePath
                });
                // 选择图片后自动上传
                this.uploadImage(tempFilePath);
            },
            fail: (err) => {
                console.error('选择图片失败', err);
            }
        });
    },

    /**
     * 上传图片到服务器
     */
    uploadImage(filePath) {
        this.setData({ loading: true, results: [] });
        
        wx.uploadFile({
            url: `${this.data.baseUrl}file/upload2`,
            filePath: filePath,
            name: 'file',
            header: {
                'Token': wx.getStorageSync("token")
            },
            success: (res) => {
                // 解析返回结果
                try {
                    const data = JSON.parse(res.data);
                    console.log('上传成功', data);
                    
                    if (data.code === 0 && data.result) {
                        // 解析result字段中的JSON数据
                        const resultData = JSON.parse(data.result);
                        // 处理概率百分比
                        const formattedResults = resultData.result.map(item => ({
                            ...item,
                            probability_percent: (item.probability * 100).toFixed(2)
                        }));
                        this.setData({
                            results: formattedResults
                        });
                    } else {
                        wx.showToast({
                            title: '识别失败',
                            icon: 'none'
                        });
                    }
                } catch (error) {
                    console.error('解析结果失败', error);
                    wx.showToast({
                        title: '解析结果失败',
                        icon: 'none'
                    });
                }
            },
            fail: (err) => {
                console.error('上传失败', err);
                wx.showToast({
                    title: '上传失败',
                    icon: 'none'
                });
            },
            complete: () => {
                this.setData({ loading: false });
            }
        });
    },

    /**
     * 生命周期函数--监听页面初次渲染完成
     */
    onReady() {

    },

    /**
     * 生命周期函数--监听页面显示
     */
    onShow() {

    },

    /**
     * 生命周期函数--监听页面隐藏
     */
    onHide() {

    },

    /**
     * 生命周期函数--监听页面卸载
     */
    onUnload() {

    },

    /**
     * 页面相关事件处理函数--监听用户下拉动作
     */
    onPullDownRefresh() {

    },

    /**
     * 页面上拉触底事件的处理函数
     */
    onReachBottom() {

    },

    /**
     * 用户点击右上角分享
     */
    onShareAppMessage() {

    }
})