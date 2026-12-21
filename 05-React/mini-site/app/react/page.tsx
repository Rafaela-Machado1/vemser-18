export default function ReactPage() {
    return (
        <div className="bg-white p-6 rounded-lg shadow space-y-4">
            <h1 className="text-3xl font-bold text-blue-600">
                Estrutura do React com Vite
            </h1>

            <h2 className="text-xl font-bold">React e Vite</h2>

            <p>
                React é uma biblioteca JavaScript utilizada para construir
                interfaces baseadas em componentes. Vite é uma ferramenta
                que facilita a criação, execução e build de aplicações
                front-end.
            </p>

            <h2 className="text-xl font-bold">Estrutura do projeto</h2>

            <pre className="bg-slate-900 text-white p-4 rounded overflow-auto">
{`src/
├── App.tsx
├── main.tsx
└── index.css

index.html
package.json
vite.config.ts
tsconfig.json`}
            </pre>

            <ul className="list-disc pl-6 space-y-2">
                <li>App.tsx: componente principal da aplicação.</li>
                <li>main.tsx: ponto de entrada do React.</li>
                <li>index.html: documento HTML inicial.</li>
                <li>vite.config.ts: configurações do Vite.</li>
            </ul>

            <h2 className="text-xl font-bold">React DOM</h2>

            <p>
                React DOM é o pacote responsável por integrar os
                componentes React ao DOM do navegador.
                O método createRoot cria a raiz da aplicação,
                enquanto render exibe o componente principal.
            </p>

            <pre className="bg-slate-900 text-white p-4 rounded overflow-auto">
{`import { createRoot } from 'react-dom/client';
import App from './App';

createRoot(document.getElementById('root')!).render(
    <App />
);`}
            </pre>

            <h2 className="text-xl font-bold">React Router</h2>

            <p>
                React Router é uma biblioteca de roteamento que permite
                navegar entre páginas de uma aplicação React sem
                recarregar completamente o documento.
            </p>

            <ul className="list-disc pl-6 space-y-2">
                <li>Versão consultada: 8.5.5 (21/12/2026).</li>
                <li>Criadores: Michael Jackson e Ryan Florence.</li>
                <li>Desenvolvimento: equipe Remix e comunidade open source.</li>
                <li>Licença: MIT.</li>
                <li>Aplicação: navegação, rotas dinâmicas e redirecionamentos.</li>
            </ul>

            <p>
                Seus principais componentes no modo declarativo são
                BrowserRouter, Routes, Route e Link.
            </p>

            <pre className="bg-slate-900 text-white p-4 rounded overflow-auto">
{`<BrowserRouter>
    <Link to="/">Início</Link>

    <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/sobre" element={<Sobre />} />
    </Routes>
</BrowserRouter>`}
            </pre>

            <div className="flex flex-wrap gap-4 text-blue-600 underline">
                <a href="https://react.dev/" target="_blank" rel="noreferrer">
                    React
                </a>

                <a href="https://vite.dev/" target="_blank" rel="noreferrer">
                    Vite
                </a>

                <a href="https://reactrouter.com/" target="_blank" rel="noreferrer">
                    React Router
                </a>
            </div>
        </div>
    );
}