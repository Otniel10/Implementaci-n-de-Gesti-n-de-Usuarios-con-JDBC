'use strict';

document.getElementById('abrir-ayuda').addEventListener('click', () => {
    document.getElementById('ayuda').showModal();
});

const tabla = document.getElementById('contactos');
if (tabla) iniciarListado();

function iniciarListado() {
    const buscar = document.getElementById('buscar');
    const anterior = document.getElementById('anterior');
    const siguiente = document.getElementById('siguiente');
    const porPagina = 8;
    const comparar = new Intl.Collator('es', { numeric: true, sensitivity: 'base' });
    let pagina = 1;
    let campo = 'id';
    let sentido = 1;

    function normalizar(texto) {
        return texto.toLowerCase().normalize('NFD').replace(/[\u0300-\u036f]/g, '').trim();
    }

    // Solo se indexan los datos del contacto, sin las iniciales ni las acciones.
    const contactos = Array.from(tabla.rows, fila => {
        const id = fila.querySelector('.id').textContent;
        const nombre = fila.querySelector('.identidad span:last-child').textContent;
        const cedula = fila.querySelector('.cedula').textContent;
        return { fila, id, nombre, cedula, texto: normalizar([id, nombre, cedula].join(' ')) };
    });

    function mostrar() {
        const terminos = normalizar(buscar.value).split(/\s+/);
        const resultados = contactos.filter(c => terminos.every(t => c.texto.includes(t)));
        const total = resultados.length;
        const inicio = (pagina - 1) * porPagina;
        const fin = Math.min(inicio + porPagina, total);
        contactos.forEach(c => c.fila.hidden = true);
        resultados.slice(inicio, fin).forEach(c => c.fila.hidden = false);

        document.getElementById('vacio').hidden = total !== 0;
        document.getElementById('resumen').textContent = total
            ? `Mostrando ${inicio + 1}–${fin} de ${total} ${total === 1 ? 'contacto' : 'contactos'}`
            : '0 contactos';
        document.getElementById('pagina').textContent = pagina;
        anterior.closest('nav').hidden = total <= porPagina;
        anterior.disabled = pagina === 1;
        siguiente.disabled = fin === total;
    }

    document.querySelectorAll('[data-campo]').forEach(boton => {
        boton.addEventListener('click', () => {
            sentido = campo === boton.dataset.campo ? -sentido : 1;
            campo = boton.dataset.campo;
            document.querySelector('th[aria-sort]').removeAttribute('aria-sort');
            boton.closest('th').setAttribute('aria-sort', sentido === 1 ? 'ascending' : 'descending');
            contactos.sort((a, b) => sentido * comparar.compare(a[campo], b[campo]));
            tabla.append(...contactos.map(c => c.fila));
            pagina = 1;
            mostrar();
        });
    });
    buscar.addEventListener('input', () => { pagina = 1; mostrar(); });
    document.getElementById('limpiar')?.addEventListener('click', () => {
        buscar.value = '';
        buscar.focus();
        mostrar();
    });
    anterior.addEventListener('click', () => { pagina--; mostrar(); });
    siguiente.addEventListener('click', () => { pagina++; mostrar(); });
    mostrar();
}
