import { useEffect } from "react"
import { setAccessToken } from "../api/axiosInstance";
import { useNavigate } from "react-router-dom";

export const Callback = () => {
    const navigate = useNavigate();

    useEffect(() => {
        console.log("콜백진입")
        const params = new URLSearchParams(windows.location.search);
        const accessToken = params.get("accessToken");
        setAccessToken(accessToken);

        navigate("/home");
    }, []);
}