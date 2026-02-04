const base = {
    get() {
        return {
            url : "http://localhost:8080/reciperecsys/",
            name: "reciperecsys",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/reciperecsys/front/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "菜品识别小程序系统"
        } 
    }
}
export default base
