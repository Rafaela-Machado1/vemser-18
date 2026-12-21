export default function TypeScript() {
    return (
        <div className="bg-white p-6 rounded-lg shadow space-y-4">
            <h1 className="text-3xl font-bold text-blue-600">
                Transpilação de TypeScript para JavaScript
            </h1>

            <h2 className="text-xl font-bold">O que é TypeScript?</h2>

            <p>
                TypeScript é uma linguagem desenvolvida pela Microsoft
                que estende o JavaScript, adicionando tipagem estática,
                interfaces e outros recursos que facilitam o desenvolvimento.
            </p>

            <h2 className="text-xl font-bold">O que é transpilação?</h2>

            <p>
                Transpilação é o processo de transformação de código-fonte
                de uma linguagem para outra de nível semelhante.
                O código TypeScript é convertido para JavaScript,
                permitindo sua execução no navegador.
            </p>

            <h2 className="text-xl font-bold">Exemplo em TypeScript</h2>

            <pre className="bg-slate-900 text-white p-4 rounded overflow-auto">
{`function somar(a: number, b: number): number {
    return a + b;
}`}
            </pre>

            <h2 className="text-xl font-bold">Resultado em JavaScript</h2>

            <pre className="bg-slate-900 text-white p-4 rounded overflow-auto">
{`function somar(a, b) {
    return a + b;
}`}
            </pre>

            <p>
                Durante a transpilação, as anotações de tipos são removidas,
                mantendo a lógica original do código.
                O compilador oficial do TypeScript é chamado TSC.
            </p>

            <a
                href="https://www.typescriptlang.org/docs/"
                className="text-blue-600 underline"
                target="_blank"
                rel="noreferrer"
            >
                Documentação oficial do TypeScript
            </a>
        </div>
    );
}