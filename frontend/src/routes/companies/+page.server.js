import axios from "axios";
import 'dotenv/config';

const API_BASE_URL = process.env.API_BASE_URL;

export async function load({ url, locals }) {
    const jwt_token = locals.jwt_token;

    if (!jwt_token) {
        return { companies: [], nrOfPages: 0, currentPage: 1 };
    }

    try {
        const currentPage = parseInt(url.searchParams.get('pageNumber') || '1');
        const pageSize = parseInt(url.searchParams.get('pageSize') || '20');

        const query = `?pageSize=${pageSize}&pageNumber=${currentPage}`;

        const response = await axios({
            method: 'get',
            url: `${API_BASE_URL}/api/company` + query,
            headers: { Authorization: 'Bearer ' + jwt_token }
        });

        return {
            companies: response.data.content,
            nrOfPages: response.data.totalPages || 0,
            currentPage: currentPage
        };
    } catch (error) {
        console.log('Error loading companies:', error);
        return { companies: [], nrOfPages: 0, currentPage: 1 };
    }
}

export const actions = {
    createCompany: async ({ request, locals }) => {
        const jwt_token = locals.jwt_token;

        if (!jwt_token) {
            throw new Error('401: Authentication required');
        }

        const data = await request.formData();
        const company = {
            name: data.get('name'),
            email: data.get('email')
        };

        try {
            await axios({
                method: 'post',
                url: `${API_BASE_URL}/api/company`,
                headers: {
                    'Content-Type': 'application/json',
                    Authorization: 'Bearer ' + jwt_token
                },
                data: company
            });
            return { success: true };
        } catch (error) {
            console.log('Error creating company:', error);
            return { success: false, error: 'Could not create company' };
        }
    }
};