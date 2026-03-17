import { useState } from "react";
import { loginApi } from "../api/loginApi";
import { useNavigate } from "react-router-dom";
import { setAccessToken } from "../api/axiosInstance";

function Login() {
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");
    const navigate = useNavigate();

    const handleLogin = async (e) => {
        e.preventDefault();
        try {
            const { data } = await loginApi(email, password);
            setAccessToken(data.accessToken);
            console.log(data.accessToken);
            navigate('/home');
        } catch (err) {
            setError(err.response?.data?.message);
        }
    }

    return (
        <div>
            <h1>로그인</h1>
            <form onSubmit={handleLogin}>
                <div>
                    <label>Email</label>
                    <input
                        type="email"
                        placeholder="abc1234@naver.com"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                    />
                </div>
                <div>
                    <label>Password</label>
                    <input
                        type="password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                    />
                </div>
                {error && <p>{error}</p>}
                <button type="submit">Login</button>
            </form>
        </div>
    )
}

export default Login;