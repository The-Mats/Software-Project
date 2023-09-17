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

function get_check_cell(id, isObject) {
    let check_cell = document.createElement('td')
    let checkbox = document.createElement('input')
    checkbox.type = "checkbox"
    if (isObject) {
        checkbox.name = 'object' + id
    }
    checkbox.value = id
    check_cell.appendChild(checkbox)
    check_cell.classList.add("select_column")
    return check_cell
}

function get_empty_cell() {
    return document.createElement('td')
}

function get_object_row(object, group_name) {
    let object_row = document.createElement('tr')
    let object_cell = document.createElement('td')
    object_cell.innerHTML = object.name

    object_row.appendChild(get_empty_cell())
    object_row.appendChild(object_cell)
    object_row.appendChild(get_check_cell(object.id, true))
    object_row.hidden = true
    return object_row
}

function load_objects() {
    let selected_option = select_location.selectedOptions[0]

    if (selected_option.value === '') {
        return
    }

    fetch('/webapi/maintenance-objects/by-location-id/' + selected_option.value + '/grouped')
        .then(response => {
            if (!response.ok) {
                throw new Error('Anfrage fehlgeschlagen.')
            }
            return response.json()
        })
        .then(data => {
            // clear current table
            maintenanceObject_table_content.innerHTML = ""

            // show the table
            maintenanceObject_table.hidden = false;
            for (let group_name in data) {
                let maintenanceObjects = data[group_name]

                let row = document.createElement('tr')
                let cell = document.createElement('td')
                cell.innerHTML = group_name
                row.appendChild(get_arrow_cell())
                row.appendChild(cell);
                let check_cell = get_check_cell("", false)
                let check_box = check_cell.querySelector('input[type=checkbox]')
                row.appendChild(check_cell)


                maintenanceObject_table_content.appendChild(row)
                let html_objects = []

                for (let i in maintenanceObjects) {
                    let object = maintenanceObjects[i]

                    let html_object = get_object_row(object, group_name)

                    html_object.addEventListener('click', () => {
                        let select = html_object.querySelector('input[type=checkbox]')
                        select.checked = !select.checked
                    })

                    html_objects.push(html_object)

                    maintenanceObject_table_content.appendChild(html_object)
                }

                // toggle visibility and arrow of group
                row.addEventListener('click', () => {
                    let unfold = row.classList.contains("unfolded")

                    unfold ? row.classList.remove("unfolded") : row.classList.add('unfolded')
                    for (let obj of html_objects) {
                        obj.hidden = unfold
                    }

                    let img = row.querySelector('img')
                    unfold ? img.src = arr_right : img.src = arr_down
                })

                // check all checkboxes of object group
                check_box.addEventListener('click', (e) => {
                    for (let obj of html_objects) {
                        obj.querySelector('input[type=checkbox]').checked = check_box.checked
                    }
                    e.stopPropagation()
                })

            }

            for (let checkbox of maintenanceObject_table_content.querySelectorAll('input[type=checkbox]')) {
                if (checkbox.value !== "") {
                    checkbox.addEventListener('click', () => {
                        checkbox.checked = !checkbox.checked
                    })
                }
            }

        }).then(() => {
            if (maintenanceObjects != null) {
                for (let checkbox of document.querySelectorAll('input[type=checkbox]')) {
                    if (maintenanceObjects.some(object => object.id.toString() == checkbox.value)) {
                        checkbox.checked = true;
                    }
                }
            }
        }

    )


}

maintenanceObjects = null

select_location.addEventListener('change', load_objects)

load_objects()