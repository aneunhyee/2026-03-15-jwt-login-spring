import { useEffect, useState } from "react"
import { userInfoApi } from "../api/loginApi";

export const Home = () => {
    const [user, setUser] = useState("");
    const [error, setError] = useState("");

    const fetchUser = async () => {
        try {
            const { data } = await userInfoApi();
            setUser(data.name);
        } catch (err) {
            setError(err.response?.data?.message);
        }
    }

    useEffect(() => {

        fetchUser();
    }, []);

    return (
        <div>
            <h1>{user}님 안녕하세요</h1>
        </div>
    )
}