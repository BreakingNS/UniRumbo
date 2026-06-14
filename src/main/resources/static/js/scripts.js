/*!
* Start Bootstrap - Clean Blog v6.0.9 (https://startbootstrap.com/theme/clean-blog)
* Copyright 2013-2023 Start Bootstrap
* Licensed under MIT (https://github.com/StartBootstrap/startbootstrap-clean-blog/blob/master/LICENSE)
*/
window.addEventListener('DOMContentLoaded', () => {
    let scrollPos = 0;
    const mainNav = document.getElementById('mainNav');
    const headerHeight = mainNav.clientHeight;
    window.addEventListener('scroll', function() {
        const currentTop = document.body.getBoundingClientRect().top * -1;
        if ( currentTop < scrollPos) {
            // Scrolling Up
            if (currentTop > 0 && mainNav.classList.contains('is-fixed')) {
                mainNav.classList.add('is-visible');
            } else {
                console.log(123);
                mainNav.classList.remove('is-visible', 'is-fixed');
            }
        } else {
            // Scrolling Down
            mainNav.classList.remove(['is-visible']);
            if (currentTop > headerHeight && !mainNav.classList.contains('is-fixed')) {
                mainNav.classList.add('is-fixed');
            }
        }
        scrollPos = currentTop;
    });
})

// Renderizado del estado de autenticación en el nav (usa localStorage para prototipo)
function renderNavAuth() {
    const container = document.getElementById('nav-auth-placeholder');
    if (!container) return;

    const userJson = localStorage.getItem('unirumbo_user');
    const session = localStorage.getItem('unirumbo_session');

    if (session === 'active' && userJson) {
        try {
            const user = JSON.parse(userJson);
            const displayName = user.name || (user.email ? user.email.split('@')[0] : 'Usuario');
            container.classList.remove('nav-item');
            container.innerHTML = `
                <a class="nav-link dropdown-toggle px-lg-3 py-3 py-lg-4" href="#" id="authDropdown" role="button" data-bs-toggle="dropdown" aria-expanded="false">${displayName}</a>
                <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="authDropdown">
                    <li><h6 class="dropdown-header">${user.email || ''}</h6></li>
                    <li><a class="dropdown-item" href="/profile">Perfil</a></li>
                    <li><a class="dropdown-item" href="/settings">Configuraciones</a></li>
                    <li><hr class="dropdown-divider"></li>
                    <li><a class="dropdown-item" href="#" id="logoutBtn">Cerrar sesión</a></li>
                </ul>
            `;

            const logoutBtn = container.querySelector('#logoutBtn');
            if (logoutBtn) {
                logoutBtn.addEventListener('click', function(e){
                    e.preventDefault();
                    localStorage.removeItem('unirumbo_user');
                    localStorage.removeItem('unirumbo_session');
                    // recargar para que nav vuelva al estado sin sesión
                    location.reload();
                });
            }
        } catch (err) {
            console.warn('Error parsing unirumbo_user', err);
        }
    } else {
        container.classList.add('nav-item');
        container.innerHTML = `
            <a class="nav-link dropdown-toggle px-lg-3 py-3 py-lg-4" href="#" id="authDropdown" role="button" data-bs-toggle="dropdown" aria-expanded="false"><i class="fas fa-user-circle fa-lg"></i></a>
            <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="authDropdown">
                <li><a class="dropdown-item" href="login.html">Ingresar</a></li>
                <li><a class="dropdown-item" href="register.html">Registrarse</a></li>
            </ul>
        `;
    }
}

// Ejecutar al cargar (las páginas insertan el fragmento nav antes de incluir este archivo)
window.addEventListener('DOMContentLoaded', () => {
    renderNavAuth();
});

// Exponer por si se necesita re-render desde otras partes
window.renderNavAuth = renderNavAuth;
