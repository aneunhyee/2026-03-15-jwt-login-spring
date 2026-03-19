import axios from "axios";
import { reissueApi } from "./loginApi";

//AT : 메모리 저장
//RT : 쿠키 저장
let accessToken = null;
export const setAccessToken = (token) => {
    accessToken = token;
}
export const getAccessToken = () => accessToken;

const api = axios.create({
    baseURL: "http://localhost:8080",
    timeout: 10000,
    headers: {
        'ContentType': 'application/json'
    },
    withCredentials: true,
})

//요청 인터셉터 - AT 자동 첨부
api.interceptors.request.use((config) => {
    const token = getAccessToken();
    if (token) {
        config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
});

api.interceptors.response.use(
    (response) => response,
    async (error) => {
        if (error.response?.status === 401) {
            const originalRequest = error.config;
            try {
                console.log("응답인터셉터 401 감지완료")
                if (originalRequest.url === '/auth/logout') return;
                await reissueApi();
                return api(error.config);
            } catch (refreshError) {
                window.location.href = '/';
                return Promise.reject(refreshError);
            }
        }
        return Promise.reject(error);
    }
);

export default api;