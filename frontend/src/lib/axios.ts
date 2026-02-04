import axios from 'axios';

const api = axios.create({
    baseURL: '/api', // Proxied via next.config.js
    headers: {
        'Content-Type': 'application/json',
    },
});

export default api;
