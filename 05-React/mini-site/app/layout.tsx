import "./globals.css";
import Header from "../components/Header";
import Footer from "../components/Footer";
import type { Metadata } from "next";

export const metadata: Metadata = {
    title: "Dev Study",
    description: "Estudos sobre TypeScript, React e Next.js.",
};

export default function RootLayout({
    children,
}: {
    children: React.ReactNode;
}) {
    return (
        <html lang="pt-BR">
            <body className="min-h-screen flex flex-col bg-gray-100">
                <Header />

                <main className="flex-1 w-full max-w-5xl mx-auto p-8">
                    {children}
                </main>

                <Footer />
            </body>
        </html>
    );
}