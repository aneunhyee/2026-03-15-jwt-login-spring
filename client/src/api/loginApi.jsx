import api from "./axiosInstance";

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
 * @requires 인증필요 (AT)
 * @returns {email, name}
 * 
 */

export const userInfoApi = () => {
    return api.get('/user/userInfo')
}


/**
 * 로그아웃
 * 
 */
export const logoutApi = () => {
    return api.post("/auth/logout")
}