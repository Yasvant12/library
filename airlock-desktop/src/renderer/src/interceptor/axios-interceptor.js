import axios from 'axios';
// import router from '@/router'; // Import your router if you're using Vue Router
import router from "../router/index"

let config = {
    baseURL: 'http://173.212.201.133/'
};

const httpClient = axios.create(config);

httpClient.interceptors.request.use(
    function (config) {
        const token = localStorage.getItem('token');
        if (token) {
            config.headers['Authorization'] = 'Bearer ' + token;
        }
        return config;
    },
    function (error) {
        return Promise.reject(error);
    }
);

httpClient.interceptors.response.use(
    function (response) {
        return response;
    },
    function (error) {
        const originalRequest = error.config;

        // If the response status is 401 (Unauthorized)
        if (error.response && error.response.status === 401 && !originalRequest._retry) {
            // Clear the token and redirect to the login page
            localStorage.removeItem('token');
            router.push('/'); // Adjust the route according to your login page route
        }

        return Promise.reject(error);
    }
);

export default httpClient;
