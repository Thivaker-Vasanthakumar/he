import axios from "axios";
import { error } from '@sveltejs/kit';
import 'dotenv/config';

const API_BASE_URL = process.env.API_BASE_URL;

export async function load({ url, locals }) {
    const jwt_token = locals.jwt_token;
    const user_info = locals.user;

    if (!jwt_token) {
        return {
            jobs: [],
            companies: [],
            nrOfPages: 0,
            currentPage: 1
        };
    }

    try {
        const currentPage = parseInt(url.searchParams.get('pageNumber') || '1');
        const pageSize = parseInt(url.searchParams.get('pageSize') || '20');

        // Build query string (also pass filter params if present)
        const min = url.searchParams.get('min') || '';
        const type = url.searchParams.get('type') || '';
        let query = `?pageSize=${pageSize}&pageNumber=${currentPage}`;
        if (min) query += `&min=${min}`;
        if (type) query += `&type=${type}`;

        const jobsResponse = await axios({
            method: "get",
            url: `${API_BASE_URL}/api/job` + query,
            headers: { Authorization: 'Bearer ' + jwt_token }
        });

        let companies = [];
        if (user_info && user_info.user_roles && user_info.user_roles.includes('admin')) {
            const companiesResponse = await axios({
                method: "get",
                url: `${API_BASE_URL}/api/company?pageNumber=1&pageSize=1000`,
                headers: { Authorization: 'Bearer ' + jwt_token }
            });
            companies = companiesResponse.data.content ?? [];
        }

        return {
            jobs: jobsResponse.data.content,
            companies: companies,
            nrOfPages: jobsResponse.data.totalPages || 0,
            currentPage: currentPage
        };

    } catch (axiosError) {
        console.log('Error loading jobs/companies:', axiosError);
        return {
            jobs: [],
            companies: [],
            nrOfPages: 0,
            currentPage: 1
        };
    }
}

export const actions = {
    createJob: async ({ request, locals }) => {
        const jwt_token = locals.jwt_token;
        const user_info = locals.user;

        if (!jwt_token) {
            throw error(401, 'Authentication required');
        }
        if (!user_info || !user_info.user_roles || !user_info.user_roles.includes('admin')) {
            throw error(403, 'Admin role required');
        }

        const data = await request.formData();
        const job = {
            title: data.get('title'),
            description: data.get('description'),
            earnings: parseFloat(data.get('earnings')),
            jobType: data.get('jobType'),
            companyId: data.get('companyId')
        };

        try {
            await axios({
                method: "post",
                url: `${API_BASE_URL}/api/job`,
                headers: {
                    "Content-Type": "application/json",
                    Authorization: 'Bearer ' + jwt_token
                },
                data: job,
            });
            return { success: true };
        } catch (axiosError) {
            console.log('Error creating job:', axiosError);
            return { success: false, error: 'Could not create job' };
        }
    },

    assignToMe: async ({ request, locals }) => {
        const jwt_token = locals.jwt_token;
        if (!jwt_token) {
            throw error(401, 'Authentication required');
        }
        const data = await request.formData();
        const jobId = data.get('jobId');
        try {
            await axios({
                method: "put",
                url: `${API_BASE_URL}/api/service/me/assignjob?jobId=${jobId}`,
                headers: { Authorization: "Bearer " + jwt_token },
            });
        } catch (axiosError) {
            console.log('Error assigning job:', axiosError);
        }
    },

    completeMyJob: async ({ request, locals }) => {
        const jwt_token = locals.jwt_token;
        if (!jwt_token) {
            throw error(401, 'Authentication required');
        }
        const data = await request.formData();
        const jobId = data.get('jobId');
        try {
            await axios({
                method: "put",
                url: `${API_BASE_URL}/api/service/me/completejob?jobId=${jobId}`,
                headers: { Authorization: "Bearer " + jwt_token },
            });
        } catch (axiosError) {
            console.log('Error completing job:', axiosError);
        }
    }
};