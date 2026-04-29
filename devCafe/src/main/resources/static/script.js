const API_URL = "http://localhost:8080";

// --- CLIENTES ---
async function listarClientes() {
    try {
        const res = await fetch(`${API_URL}/clientes`);
        const clientes = await res.json();
        
        // Atualiza a lista visual lateral (Comunidade)
        const container = document.getElementById("lista-clientes");
        if(container) {
            container.innerHTML = "";
            clientes.slice(-4).reverse().forEach(c => {
                container.innerHTML += `
                    <div class="bg-white/40 p-4 rounded-xl border border-stone-200 flex justify-between items-center">
                        <span class="font-bold text-[#442a22]">${c.nome}</span>
                        <span class="material-symbols-outlined text-green-700">check_circle</span>
                    </div>`;
            });
        }

        // Atualiza o menu de seleção (Select) para novos pedidos
        const select = document.getElementById("ped-cliente");
        if(select) {
            select.innerHTML = '<option value="">Selecione o Cliente</option>';
            clientes.forEach(c => {
                select.innerHTML += `<option value="${c.id}">${c.nome}</option>`;
            });
        }
    } catch (e) { console.error("Erro ao carregar clientes", e); }
}

// Salvar Cliente
document.getElementById("form-cliente")?.addEventListener("submit", async (e) => {
    e.preventDefault();
    const data = {
        nome: document.getElementById("cli-nome").value,
        email: document.getElementById("cli-email").value
    };
    const res = await fetch(`${API_URL}/clientes`, {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(data)
    });
    if(res.ok) { 
        alert("Cliente Salvo!"); 
        e.target.reset(); 
        listarClientes(); 
    }
});

// --- PEDIDOS ---

// Listar Pedidos no Quadro de Giz
async function listarPedidos() {
    try {
        const res = await fetch(`${API_URL}/pedidos`);
        const pedidos = await res.json();
        const tbody = document.getElementById("table-pedidos-body");
        
        if(tbody) {
            tbody.innerHTML = "";
            pedidos.forEach(p => {
                tbody.innerHTML += `
                    <tr class="border-b border-stone-700/50 hover:bg-white/5 transition-all">
                        <td class="py-4 text-white font-bold">${p.clienteNome}</td> <td class="py-4 text-stone-400">${p.descricao}</td>
                        <td class="py-4 text-amber-200 font-bold">R$ ${p.valorTotal.toFixed(2)}</td>
                        <td class="py-4 text-right">
                            <button onclick="excluirPedido(${p.id})" class="text-red-500 hover:text-red-400 transition p-2">
                                <span class="material-symbols-outlined">delete</span>
                            </button>
                        </td>
                    </tr>`;
            });
        }
    } catch (e) { console.error("Erro ao carregar pedidos", e); }
}

// Função para EXCLUIR o pedido
async function excluirPedido(id) {
    if(confirm("Deseja remover este pedido da comanda?")) {
        const res = await fetch(`${API_URL}/pedidos/${id}`, {
            method: 'DELETE'
        });

        if(res.ok) {
            alert("Pedido removido!");
            listarPedidos(); // Recarrega a tabela
        }
    }
}

// Salvar Pedido
document.getElementById("form-pedido")?.addEventListener("submit", async (e) => {
    e.preventDefault();
    const data = {
        descricao: document.getElementById("ped-desc").value,
        valorTotal: parseFloat(document.getElementById("ped-valor").value),
        cliente: { id: parseInt(document.getElementById("ped-cliente").value) }
    };
    const res = await fetch(`${API_URL}/pedidos`, {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(data)
    });
    if(res.ok) { 
        alert("Pedido Confirmado!"); 
        e.target.reset(); 
        listarPedidos(); 
    }
});

// Inicialização ao carregar a página
listarClientes();
listarPedidos();