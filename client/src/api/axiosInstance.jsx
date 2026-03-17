import axios from "axios";

//AT : 메모리 저장
//RT : 쿠키 저장
let accessToken = null;
export const setAccessToken = (token) => {
    accessToken = token;
}

const api = axios.create({
    baseURL: "http://localhost:8080",
    timeout: 10000,
    headers: {
        'ContentType': 'application/json'
    },
})

//요청 인터셉터 - AT 자동 첨부
api.interceptors.request.use((config) => {
    if (accessToken) {
        config.headers.Authorization = `Bearer ${accessToken}`;
    }
    return config;
});

//응답 인터셉터 - 토큰만료처리
api.interceptors.response.use(
)

export default api;