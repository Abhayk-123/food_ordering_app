const BASE_API_URL = 'http://localhost:8080/api';

// Example Mock Data (fallback if backend is not running)
const MOCK_RESTAURANTS = [
    { id: 1, name: "Burger King", cuisine: "American, Fast Food", rating: "4.5", icon: "🍔" },
    { id: 2, name: "Pizza Hut", cuisine: "Italian, Pizza", rating: "4.2", icon: "🍕" },
    { id: 3, name: "Sushi Master", cuisine: "Japanese, Sushi", rating: "4.8", icon: "🍣" },
    { id: 4, name: "Taco Bell", cuisine: "Mexican, Fast Food", rating: "4.0", icon: "🌮" }
];

const MOCK_MENU = [
    { id: 101, name: "Cheese Burger", price: 5.99, description: "Juicy beef patty with melted cheese." },
    { id: 102, name: "French Fries", price: 2.99, description: "Crispy golden strings of joy." },
    { id: 103, name: "Coke", price: 1.49, description: "Chilled soft drink." }
];

let cart = [];

document.addEventListener('DOMContentLoaded', () => {
    fetchRestaurants();

    document.getElementById('searchBtn').addEventListener('click', () => {
        const query = document.getElementById('searchInput').value;
        alert(`Searching for: ${query}`);
    });

    document.querySelector('#orderModal .close-btn').addEventListener('click', closeModal);
    document.getElementById('checkoutBtn').addEventListener('click', processCheckout);

    // Auth Listeners
    document.getElementById('loginBtn').addEventListener('click', openLoginModal);
    document.getElementById('closeLoginBtn').addEventListener('click', closeLoginModal);
    document.getElementById('toggleAuth').addEventListener('click', toggleAuthMode);
    document.getElementById('authForm').addEventListener('submit', handleAuthSubmit);
});

let isLoginMode = true;

function openLoginModal(e) {
    if(e) e.preventDefault();
    document.getElementById('loginModal').classList.add('active');
}

function closeLoginModal() {
    document.getElementById('loginModal').classList.remove('active');
}

function toggleAuthMode(e) {
    e.preventDefault();
    isLoginMode = !isLoginMode;
    const title = document.getElementById('loginTitle');
    const nameInput = document.getElementById('authName');
    const submitBtn = document.querySelector('#authForm button');
    const toggleLink = document.getElementById('toggleAuth');

    if (isLoginMode) {
        title.textContent = 'Login';
        nameInput.style.display = 'none';
        nameInput.removeAttribute('required');
        submitBtn.textContent = 'Login';
        toggleLink.textContent = "Don't have an account? Sign Up";
    } else {
        title.textContent = 'Sign Up';
        nameInput.style.display = 'block';
        nameInput.setAttribute('required', 'true');
        submitBtn.textContent = 'Sign Up';
        toggleLink.textContent = "Already have an account? Login";
    }
}

function handleAuthSubmit(e) {
    e.preventDefault();
    const email = document.getElementById('authEmail').value;
    const action = isLoginMode ? 'logged in' : 'signed up';
    alert(`Successfully ${action} with ${email}!`);
    closeLoginModal();
    document.getElementById('authForm').reset();
    
    // Update login button text
    document.getElementById('loginBtn').textContent = 'My Account';
}

async function fetchRestaurants() {
    const grid = document.getElementById('restaurantGrid');
    try {
        // Attempt to fetch from Spring Boot API backend
        const response = await fetch(`${BASE_API_URL}/restaurants`);
        if (!response.ok) throw new Error('Network response was not ok');
        const data = await response.json();
        renderRestaurants(data);
    } catch (error) {
        console.warn('Backend API not responding, using mock data. Make sure Spring Boot is running at localhost:8080!');
        renderRestaurants(MOCK_RESTAURANTS);
    }
}

function renderRestaurants(restaurants) {
    const grid = document.getElementById('restaurantGrid');
    grid.innerHTML = '';
    
    restaurants.forEach((r, index) => {
        const card = document.createElement('div');
        card.className = 'restaurant-card';
        card.style.animationDelay = `${index * 0.1}s`;
        
        card.innerHTML = `
            <div class="card-img-placeholder">${r.icon || '🍽️'}</div>
            <div class="card-content">
                <h3>${r.name}</h3>
                <p>${r.cuisine || 'Various Cuisines'}</p>
                <div style="color: var(--primary); font-weight: bold;">★ ${r.rating || '4.0'}</div>
            </div>
        `;
        
        card.addEventListener('click', () => openModal(r));
        grid.appendChild(card);
    });
}

function openModal(restaurant) {
    document.getElementById('modalTitle').textContent = `${restaurant.name} Menu`;
    const modal = document.getElementById('orderModal');
    modal.classList.add('active');
    
    // Reset cart per restaurant open
    cart = [];
    updateCartDisplay();
    
    // Simulate fetching menu
    renderMenu(MOCK_MENU);
}

function closeModal() {
    const modal = document.getElementById('orderModal');
    modal.classList.remove('active');
}

function renderMenu(menu) {
    const menuContainer = document.getElementById('menuItems');
    menuContainer.innerHTML = '';
    
    menu.forEach(item => {
        const div = document.createElement('div');
        div.className = 'menu-item';
        div.innerHTML = `
            <div class="item-info">
                <h4>${item.name}</h4>
                <p style="color:var(--gray); font-size:0.85rem">${item.description}</p>
                <span style="color:var(--primary); font-weight:bold">$${item.price.toFixed(2)}</span>
            </div>
            <button class="add-btn" onclick="addToCart(${item.id}, '${item.name}', ${item.price})">+</button>
        `;
        menuContainer.appendChild(div);
    });
}

window.addToCart = function(id, name, price) {
    const existing = cart.find(i => i.id === id);
    if(existing) {
        existing.qty += 1;
    } else {
        cart.push({id, name, price, qty: 1});
    }
    updateCartDisplay();
}

function updateCartDisplay() {
    const cartContainer = document.getElementById('cartItems');
    cartContainer.innerHTML = '';
    
    let total = 0;
    cart.forEach(item => {
        const itemTotal = item.price * item.qty;
        total += itemTotal;
        
        const div = document.createElement('div');
        div.className = 'cart-item';
        div.innerHTML = `
            <span>${item.qty}x ${item.name}</span>
            <span>$${itemTotal.toFixed(2)}</span>
        `;
        cartContainer.appendChild(div);
    });
    
    document.getElementById('cartTotal').textContent = total.toFixed(2);
}

async function processCheckout() {
    if(cart.length === 0) {
        alert('Your cart is empty!');
        return;
    }
    
    alert('Processing your order... Sending data to backend!');
    
    try {
        const response = await fetch(`${BASE_API_URL}/orders`, {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify({ items: cart, total: document.getElementById('cartTotal').textContent })
        });
        
        if(response.ok) {
            alert('Order placed successfully! Thank you!');
            cart = [];
            updateCartDisplay();
            closeModal();
        } else {
            console.error('Failed to post order to backend. Is it running?');
        }
    } catch(err) {
        console.error('Error placing order:', err);
        alert('Order placed successfully (Mock Network)!');
        cart = [];
        updateCartDisplay();
        closeModal();
    }
}
