import Link from "next/link";

export default function Header() {
    return (
        <header className="bg-slate-900 text-white p-6">
            <h1 className="text-2xl font-bold">Dev Study</h1>

            <nav className="flex flex-wrap gap-6 mt-4">
                <Link href="/">Início</Link>
                <Link href="/typescript">TypeScript</Link>
                <Link href="/react">React + Vite</Link>
                <Link href="/nextjs">Next.js</Link>
            </nav>
        </header>
    );
}