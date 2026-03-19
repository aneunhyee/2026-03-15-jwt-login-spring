import api, { getAccessToken, setAccessToken } from "./axiosInstance";

api

/**
 * 로그인
 * @param {string} email
 * @param {string} password
 * @returns {accessToken}
 */

export const loginApi = (email, password) => {
    return api.post('/auth/login', { email, password });
};


/**
 * 유저조회
 * @requires 인증필요(AT)
 * @returns {email, name}
 * 
 */

export const userInfoApi = () => {
    return api.get('/user/userInfo')
}


/**
 * 로그아웃
 * @requires 인증필요(AT)
 */
export const logoutApi = () => {
    return api.post("/auth/logout")
}

/**
 * AT 재발급
 * @requires 인증필요(AT)
 * @returns {accessToken}
 */
export const reissueApi = async () => {
    const response = await api.post("/auth/reissue");
    setAccessToken(response.data.accessToken);
    console.log(getAccessToken());
}