"use client";

import { useState } from "react";

export default function Contador() {
    const [contador, setContador] = useState(0);

    return (
        <div className="bg-gray-100 p-4 rounded-lg">
            <p className="mb-4">Contador: {contador}</p>

            <button
                onClick={() => setContador(contador + 1)}
                className="bg-blue-600 text-white px-4 py-2 rounded"
            >
                Incrementar
            </button>
        </div>
    );
}