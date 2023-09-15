const select_location = document.querySelector('select');
const maintenanceObject_table = document.querySelector('.maintenanceObjects-table');
const maintenanceObject_table_content = document.querySelector('#maintenanceObjects');

const empty_cell = document.createElement('td')
const arr_right = "/webjars/bootstrap-icons/1.10.5/icons/chevron-right.svg"
const arr_down = "/webjars/bootstrap-icons/1.10.5/icons/chevron-down.svg"



function get_arrow_cell() {
    const arrow_img = document.createElement('img')
    arrow_img.src = arr_right
    arrow_img.alt = ">"

    const arrow_cell = document.createElement('td')
    arrow_cell.classList.add("arrow-column")
    arrow_cell.appendChild(arrow_img)

    return arrow_cell
}

function get_check_cell(id) {
    let check_cell = document.createElement('td')
    let checkbox = document.createElement('input')
    checkbox.type = "checkbox"
    checkbox.value = id
    check_cell.appendChild(checkbox)
    return check_cell
}

function get_empty_cell() {
    return document.createElement('td')
}

select_location.addEventListener('change', () => {
    let selected_option = select_location.selectedOptions[0]

    fetch('/webapi/maintenanceObjects/byLocationId/' + selected_option.value + '/grouped')
        .then(response => {
            if (!response.ok) {
                throw new Error('Anfrage fehlgeschlagen.')
            }
            return response.json()
        })
        .then(data => {
            // clear current table
            maintenanceObject_table_content.innerHTML = ""
            maintenanceObject_table.hidden = false;
            for (let group_name in data) {
                let maintenanceObjects = data[group_name]


                let row = document.createElement('tr')
                let cell = document.createElement('td');
                cell.innerHTML = group_name
                row.appendChild(get_arrow_cell())
                row.appendChild(cell);
                row.appendChild(get_check_cell())

                maintenanceObject_table_content.appendChild(row)

                for (let i in maintenanceObjects) {
                    let object = maintenanceObjects[i]

                    let object_row = document.createElement('tr')
                    let object_cell = document.createElement('td')
                    object_cell.innerHTML = object.name;

                    object_row.appendChild(get_empty_cell())
                    object_row.appendChild(object_cell)
                    object_row.appendChild(get_check_cell(object.id));
                    object_row.hidden = true;
                    maintenanceObject_table_content.appendChild(object_row)
                }
            }
        })

})