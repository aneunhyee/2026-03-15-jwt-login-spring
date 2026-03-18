import axios from "axios";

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

//응답 인터셉터 - 토큰만료처리
api.interceptors.response.use(
)

export default api;