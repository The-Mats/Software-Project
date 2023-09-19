const button = document.querySelector('.new-maintenance');
const maintenance_objects_div = document.querySelector(".maintenanceObjects");

let count = 0;


function get_maintenance_group(i) {
    const div = document.createElement('div')
    div.classList.add("maintenance-group")
    div.id = `g${i}`

    const input = document.createElement('input')
    input.type = "text"
    input.name = `object${i}`
    input.classList.add("form-text")
    input.classList.add("form-control")
    input.placeholder = "Bezeichnung"
    input.required = true

    const button = document.createElement('button')
    button.type = "button"
    button.onclick = () => {
        div.remove()
    }
    button.classList.add("btn")
    button.classList.add("btn-close")

    div.appendChild(input)
    div.appendChild(button)

    return div
}

button.addEventListener('click', (ev) => {
    maintenance_objects_div.appendChild(get_maintenance_group(count))
    count += 1
})

function delete_group(i) {
    let group_div = document.querySelector('#g' + i)
    group_div.remove()
}
