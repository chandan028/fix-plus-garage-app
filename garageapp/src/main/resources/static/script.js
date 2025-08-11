document.addEventListener('DOMContentLoaded', function() {
    loadCustomers();
    loadIndianCars();

    const customerForm = document.getElementById('customer-form');
    customerForm.addEventListener('submit', addCustomer);
});

async function loadCustomers() {
    try {
        const response = await fetch('/api/customers');
        const customers = await response.json();
        const tableBody = document.querySelector('#customers-table tbody');
        tableBody.innerHTML = '';
        customers.forEach(customer => {
            const row = `<tr>
                            <td>${customer.id}</td>
                            <td>${customer.name}</td>
                            <td>${customer.phone}</td>
                            <td>${customer.email}</td>
                         </tr>`;
            tableBody.innerHTML += row;
        });
    } catch (error) {
        console.error('Failed to load customers:', error);
    }
}

async function addCustomer(event) {
    event.preventDefault();
    const name = document.getElementById('customer-name').value;
    const phone = document.getElementById('customer-phone').value;
    const email = document.getElementById('customer-email').value;

    try {
        const response = await fetch('/api/customers', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ name, phone, email })
        });
        if (response.ok) {
            document.getElementById('customer-form').reset();
            loadCustomers();
        } else {
            console.error('Failed to add customer');
        }
    } catch (error) {
        console.error('Error adding customer:', error);
    }
}

async function loadIndianCars() {
    try {
        const response = await fetch('/api/indiancars');
        const cars = await response.json();
        const tableBody = document.querySelector('#cars-table tbody');
        tableBody.innerHTML = '';
        cars.forEach(car => {
            const row = `<tr>
                            <td>${car.brand}</td>
                            <td>${car.model}</td>
                         </tr>`;
            tableBody.innerHTML += row;
        });
    } catch (error) {
        console.error('Failed to load cars:', error);
    }
}