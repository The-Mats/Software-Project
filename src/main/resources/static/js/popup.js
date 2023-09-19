const popup_elems = document.querySelectorAll('.popup')
const popup_window = document.querySelector('.popup-window')

function open_popup() {
    popup_elems.forEach(e => e.style.display = "unset")
}
function close_popup() {
    popup_elems.forEach(e => e.style.display = "none")
}

function fill_popup() {
    Array.from(arguments).forEach(elem => popup_window.appendChild(elem))
}