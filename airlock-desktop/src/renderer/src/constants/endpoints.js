// const userService = baseUrl + "/up/api/v1";
const loginService ="api/v1";

export const endpoints = {
  user: {
    loginUrl: loginService + "/auth/login",
    userGroup:loginService +"/user/groups",
  },
  fileManagement:{
    fileUpload:loginService + "/upload/file",
    requestSave:loginService + "/formrequest/save",
    requestSubmmit:loginService + "/formrequest"
  }
};
