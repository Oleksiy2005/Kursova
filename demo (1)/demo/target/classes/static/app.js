let allClients = [];

document.addEventListener("DOMContentLoaded", () => {
    updateDailyIncome();

    if (document.getElementById('clients-table-body')) fetchClients();

    if (document.getElementById('addClientForm')) {
        populateTrainerSelectForClient();
        document.getElementById('addClientForm').addEventListener('submit', e => {
            e.preventDefault();
            addClient();
        });
    }

    if (document.getElementById('trainers-table-body')) fetchTrainers();

    if (document.getElementById('addTrainerForm')) {
        document.getElementById('addTrainerForm').addEventListener('submit', e => {
            e.preventDefault();
            addTrainer();
        });
    }

    if (document.getElementById('sellShopForm')) {
        populateClientSelect();
        document.getElementById('sellShopForm').addEventListener('submit', e => {
            e.preventDefault();
            sellShopItem();
        });
    }

    if (document.getElementById('orders-table-body')) fetchOrdersHistory();

    if (document.getElementById('inventory-table-body')) {
        fetchInventory();
        const invForm = document.getElementById('addInventoryForm');
        if(invForm) {
            invForm.addEventListener('submit', e => {
                e.preventDefault();
                addInventory();
            });
        }
    }
});

// ================= КЛІЄНТИ =================
function fetchClients() {
    fetch('/clients').then(res => res.json()).then(clients => {
        allClients = clients;
        renderClientsTable(allClients);
    });
}

function renderClientsTable(clients) {
    const tableBody = document.getElementById('clients-table-body');
    if(!tableBody) return;
    tableBody.innerHTML = '';

    clients.forEach(c => {
        let activeTraining = "Без абонемента";
        let daysLeftText = '<span class="badge bg-secondary">-</span>';
        let trainerName = c.trainer ? `<span class="fw-bold text-dark">${c.trainer.fullName}</span>` : '<span class="text-muted">Без тренера</span>';

        if (c.orders && c.orders.length > 0) {
            const trainings = c.orders.filter(o => !o.membershipType.includes("порція") && !o.membershipType.includes("Вода") && !o.membershipType.includes("Батончик"));
            if (trainings.length > 0) {
                const lastTraining = trainings[trainings.length - 1];
                activeTraining = lastTraining.membershipType;
                const daysLeft = Math.ceil((new Date(lastTraining.endDate) - new Date()) / (1000 * 60 * 60 * 24));
                daysLeftText = daysLeft > 0 ? `<span class="badge bg-info text-dark">${daysLeft}</span>` : '<span class="badge bg-danger">Закінчився</span>';
            }
        }

        tableBody.insertAdjacentHTML('beforeend', `
            <tr>
                <td>${c.id}</td><td class="fw-bold">${c.fullName}</td><td>${c.phone}</td>
                <td class="text-primary fw-bold">${activeTraining}</td>
                <td>${trainerName}</td>
                <td>${daysLeftText}</td>
                <td><button class="btn btn-sm btn-outline-danger" onclick="deleteClient(${c.id})">Видалити</button></td>
            </tr>
        `);
    });
}

function searchClients() {
    const q = document.getElementById('searchInput').value.toLowerCase();
    renderClientsTable(allClients.filter(c => c.fullName.toLowerCase().includes(q) || c.phone.includes(q)));
}

function toggleExistingDate() {
    const isExisting = document.getElementById('isExistingOrder').checked;
    const customEndDate = document.getElementById('customEndDate');
    const customDateDiv = document.getElementById('customDateDiv');
    if(customDateDiv) customDateDiv.style.display = isExisting ? 'block' : 'none';
    if(customEndDate) isExisting ? customEndDate.setAttribute('required', 'true') : customEndDate.removeAttribute('required');
}

function populateTrainerSelectForClient() {
    fetch('/trainers').then(res => res.json()).then(trainers => {
        const select = document.getElementById('clientTrainer');
        if(!select) return;
        select.innerHTML = '<option value="">Без тренера (самостійно)</option>';
        trainers.forEach(t => select.insertAdjacentHTML('beforeend', `<option value="${t.id}">${t.fullName} (${t.specialization})</option>`));
    });
}

function toggleTrainerSurcharge() {
    const trainerId = document.getElementById('clientTrainer').value;
    const surchargeText = document.getElementById('trainerSurchargeText');
    if (surchargeText) surchargeText.style.display = trainerId ? 'block' : 'none';
}

function addClient() {
    const newClient = { fullName: document.getElementById('fullName').value, email: document.getElementById('email').value, phone: document.getElementById('phone').value, active: true };
    const trainerId = document.getElementById('clientTrainer').value;
    if (trainerId) newClient.trainer = { id: parseInt(trainerId) };

    fetch('/clients', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(newClient) })
    .then(res => res.json())
    .then(savedClient => {
        const parsedOrder = JSON.parse(document.getElementById('initialOrder').value);
        const isExisting = document.getElementById('isExistingOrder').checked;
        let start = new Date(), end = new Date(), finalPrice = parsedOrder.price, finalType = parsedOrder.type;

        if (trainerId) { finalPrice += 200; finalType += " (з тренером)"; }

        if (isExisting) {
            finalPrice = 0; finalType += " (Відновлений)";
            end = new Date(document.getElementById('customEndDate').value);
        } else {
            end.setDate(start.getDate() + parsedOrder.days);
        }

        return fetch(`/clients/${savedClient.id}/orders`, {
            method: 'POST', headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ membershipType: finalType, price: finalPrice, startDate: start.toISOString().split('T')[0], endDate: end.toISOString().split('T')[0], status: "ACTIVE" })
        });
    }).then(() => window.location.replace("clients.html"));
}

function deleteClient(id) { if (confirm('Видалити клієнта?')) fetch(`/clients/${id}`, { method: 'DELETE' }).then(() => fetchClients()); }

// ================= ТРЕНЕРИ =================
function fetchTrainers() {
    fetch('/trainers').then(res => res.json()).then(trainers => {
        const tbody = document.getElementById('trainers-table-body');
        if(!tbody) return;
        tbody.innerHTML = '';
        trainers.forEach(t => {
            let stars = '⭐'.repeat(Math.round(t.rating));
            // НОВЕ: Додано кнопку видалення
            tbody.insertAdjacentHTML('beforeend', `
                <tr>
                    <td>${t.id}</td>
                    <td class="fw-bold">${t.fullName}</td>
                    <td>${t.specialization}</td>
                    <td class="text-warning">${stars}</td>
                    <td><button class="btn btn-sm btn-outline-danger" onclick="deleteTrainer(${t.id})">Видалити</button></td>
                </tr>
            `);
        });
    });
}

function addTrainer() {
    fetch('/trainers', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify({ fullName: document.getElementById('trainerName').value, specialization: document.getElementById('trainerSpec').value, rating: parseFloat(document.getElementById('trainerRating').value) }) })
    .then(() => window.location.replace("trainers.html"));
}

// НОВЕ: Функція видалення тренера
function deleteTrainer(id) {
    if(confirm('Видалити цього тренера? Усі клієнти, закріплені за ним, залишаться в базі, але без тренера.')) {
        fetch(`/trainers/${id}`, { method: 'DELETE' }).then(res => {
            if(res.ok) fetchTrainers();
            else alert("Сталася помилка при видаленні.");
        });
    }
}

// ================= ІНВЕНТАР, БАР, ЗВІТИ ТА ФІНАНСИ =================
function fetchInventory() {
    fetch('/inventory').then(res => res.json()).then(inv => {
        const tbody = document.getElementById('inventory-table-body');
        if(!tbody) return;
        tbody.innerHTML = '';
        if(inv.length === 0) { tbody.innerHTML = '<tr><td colspan="5" class="text-muted">Інвентар ще не додано</td></tr>'; return; }
        inv.forEach(i => tbody.insertAdjacentHTML('beforeend', `<tr><td>${i.id}</td><td class="fw-bold">${i.equipmentName}</td><td><span class="badge bg-secondary">${i.gymZone}</span></td><td>${i.lastMaintenanceDate}</td><td><button class="btn btn-sm btn-outline-danger" onclick="deleteInventory(${i.id})">Видалити</button></td></tr>`));
    });
}
function addInventory() {
    fetch('/inventory', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify({ equipmentName: document.getElementById('equipmentName').value, gymZone: document.getElementById('gymZone').value, lastMaintenanceDate: document.getElementById('lastMaintenanceDate').value }) })
    .then(() => { bootstrap.Modal.getInstance(document.getElementById('addInventoryModal')).hide(); document.getElementById('addInventoryForm').reset(); fetchInventory(); });
}
function deleteInventory(id) { if(confirm('Видалити цей інвентар?')) fetch(`/inventory/${id}`, { method: 'DELETE' }).then(() => fetchInventory()); }

function updateDailyIncome() {
    const incomeElem = document.getElementById('daily-income');
    if(!incomeElem) return;
    fetch('/orders').then(res => res.json()).then(orders => {
        const todayStr = new Date().toISOString().split('T')[0];
        let todayIncome = orders.filter(o => o.startDate === todayStr).reduce((sum, o) => sum + o.price, 0);
        incomeElem.innerText = `💰 Дохід: ${todayIncome} грн`;
    }).catch(e => console.log("Помилка фінансів", e));
}
function populateClientSelect() {
    fetch('/clients').then(res => res.json()).then(clients => {
        const select = document.getElementById('shopClientId');
        if(!select) return;
        select.innerHTML = '<option value="" disabled selected>-- Оберіть клієнта зі списку --</option>';
        clients.forEach(c => select.insertAdjacentHTML('beforeend', `<option value="${c.id}">${c.fullName} (${c.phone})</option>`));
    });
}
function sellShopItem() {
    const clientId = document.getElementById('shopClientId').value, item = JSON.parse(document.getElementById('shopItemSelect').value), today = new Date().toISOString().split('T')[0];
    fetch(`/clients/${clientId}/orders`, { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify({ membershipType: item.type, price: item.price, startDate: today, endDate: today, status: "ACTIVE" }) })
    .then(() => { alert('Продаж успішний!'); updateDailyIncome(); document.getElementById('sellShopForm').reset(); });
}
function fetchOrdersHistory() {
    fetch('/orders').then(res => res.json()).then(orders => {
        const tbody = document.getElementById('orders-table-body');
        if(!tbody) return;
        orders.reverse().forEach(o => tbody.insertAdjacentHTML('beforeend', `<tr><td>${o.id}</td><td class="fw-bold">${o.membershipType}</td><td class="text-success fw-bold">${o.price} ₴</td><td>${o.startDate}</td></tr>`));
    });
}