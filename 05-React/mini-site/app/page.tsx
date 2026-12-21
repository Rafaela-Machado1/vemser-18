import Card from "../components/Card";

export default function Home() {
    return (
        <div>
            <h1 className="text-3xl font-bold mb-4">
                Desenvolvimento Web
            </h1>

            <p className="mb-8">
                Conheça os principais conceitos de TypeScript,
                React e Next.js.
            </p>

            <div className="grid grid-cols-1 md:grid-cols-3 gap-6">

                <Card
                    titulo="TypeScript"
                    descricao="Transpilação de TypeScript para JavaScript."
                    href="/typescript"
                />

                <Card
                    titulo="React + Vite"
                    descricao="Estrutura do React, React DOM e React Router."
                    href="/react"
                />

                <Card
                    titulo="Next.js"
                    descricao="App Router, Pages Router e componentes."
                    href="/nextjs"
                />

            </div>
        </div>
    );
}