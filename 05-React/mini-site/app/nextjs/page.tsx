import Contador from "../../components/Contador";

export default function NextPage() {
  return (
    <div className="bg-white p-6 rounded-lg shadow space-y-4">
      <h1 className="text-3xl font-bold text-blue-600">Framework Next.js</h1>

      <p>
        Next.js é um framework baseado em React, desenvolvido pela Vercel. Ele
        oferece funcionalidades como roteamento integrado, renderização no
        servidor, geração de páginas estáticas e otimização de recursos.
      </p>

      <h2 className="text-xl font-bold">App Router</h2>

      <p>
        Introduzido no Next.js 13, o App Router utiliza a pasta app para
        organizar as rotas da aplicação. Cada pasta pode possuir um arquivo
        page.tsx, responsável pelo conteúdo daquela rota.
      </p>

      <pre className="bg-slate-900 text-white p-4 rounded overflow-auto">
        {`app/
├── layout.tsx
├── page.tsx
├── typescript/
│   └── page.tsx
├── react/
│   └── page.tsx
└── nextjs/
    └── page.tsx`}
      </pre>

      <h2 className="text-xl font-bold">Pages Router</h2>

      <p>
        Pages Router é o sistema de roteamento tradicional do Next.js. As rotas
        são definidas pelos nomes dos arquivos existentes dentro da pasta pages.
        Continua sendo suportado, mas o App Router é recomendado para novos
        projetos.
      </p>

      <pre className="bg-slate-900 text-white p-4 rounded overflow-auto">
        {`pages/
├── _app.tsx
├── index.tsx
├── typescript.tsx
├── react.tsx
└── nextjs.tsx`}
      </pre>

      <h2 className="text-xl font-bold">Server Components</h2>

      <p>
        São componentes executados no servidor. Permitem consultar APIs, acessar
        bancos de dados e processar informações sem enviar o código do
        componente ao navegador.
      </p>

      <p>
        No App Router, as páginas e os layouts são Server Components por padrão.
      </p>

      <h2 className="text-xl font-bold">Client Components</h2>

      <p>
        São componentes que permitem adicionar interatividade, gerenciamento de
        estado, eventos e acesso às APIs do navegador. Utilizam a diretiva use
        client para marcar a entrada do módulo cliente.
      </p>

      <h2 className="text-xl font-bold">Exemplo de Client Component</h2>

      <Contador />

      <h2 className="text-xl font-bold">Comparação</h2>

      <table className="w-full border-collapse">
        <thead className="bg-slate-900 text-white">
          <tr>
            <th className="p-3">Recurso</th>
            <th className="p-3">Server</th>
            <th className="p-3">Client</th>
          </tr>
        </thead>

        <tbody className="text-center">
          <tr className="border-b">
            <td className="p-3">useState</td>
            <td>Não</td>
            <td>Sim</td>
          </tr>

          <tr className="border-b">
            <td className="p-3">Eventos de clique</td>
            <td>Não</td>
            <td>Sim</td>
          </tr>

          <tr className="border-b">
            <td className="p-3">Acesso direto ao banco</td>
            <td>Sim</td>
            <td>Não</td>
          </tr>

          <tr className="border-b">
            <td className="p-3">Diretiva use client</td>
            <td>Não</td>
            <td>Na entrada cliente</td>
          </tr>
        </tbody>
      </table>

      <a
        href="https://nextjs.org/docs"
        target="_blank"
        rel="noreferrer"
        className="text-blue-600 underline"
      >
        Documentação oficial do Next.js
      </a>
    </div>
  );
}
