import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { reissueApi } from "../api/loginApi";

export const AuthInit = ({ onReady }) => {
    const navigate = useNavigate();

    useEffect(() => {
        const initAuth = async () => {
            try {
                await reissueApi();
            } catch (e) {
                navigate('/');
            } finally {
                onReady();
            }
        };
        initAuth();
    }, []);

    return null;
}