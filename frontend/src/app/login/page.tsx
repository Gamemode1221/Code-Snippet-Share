import Link from 'next/link';

export default function LoginPage() {
    return (
        <div className="min-h-screen flex items-center justify-center bg-gray-100">
            <div className="max-w-md w-full bg-white shadow-lg rounded-lg p-8">
                <h1 className="text-2xl font-bold text-center mb-6 text-gray-800">Welcome Back</h1>
                <div className="space-y-4">
                    <Link href="http://localhost:8080/oauth2/authorization/google">
                        <div className="w-full flex items-center justify-center px-4 py-2 border border-gray-300 rounded-md shadow-sm text-sm font-medium text-gray-700 bg-white hover:bg-gray-50 cursor-pointer">
                            Login with Google
                        </div>
                    </Link>
                    {/* Add Kakao if configured */}
                    <div className="w-full flex items-center justify-center px-4 py-2 border border-transparent rounded-md shadow-sm text-sm font-medium text-gray-900 bg-yellow-400 hover:bg-yellow-500 cursor-pointer">
                        Login with Kakao
                    </div>
                </div>
            </div>
        </div>
    );
}
