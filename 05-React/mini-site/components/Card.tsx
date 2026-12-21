import Link from "next/link";

interface CardProps {
    titulo: string;
    descricao: string;
    href: string;
}

export default function Card({
    titulo,
    descricao,
    href,
}: CardProps) {
    return (
        <div className="bg-white p-6 rounded-lg shadow">
            <h2 className="text-xl font-bold">{titulo}</h2>

            <p className="my-4">{descricao}</p>

            <Link href={href} className="text-blue-600 font-semibold">
                Saiba mais
            </Link>
        </div>
    );
}