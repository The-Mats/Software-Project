

function add_click_listeners(popup) {
    let group_rows = popup.querySelectorAll('.group-row');
    for (let group_row of group_rows) {
        let id = group_row.id.slice(1);
        let objects = popup.querySelectorAll('.object-row#g' + id);

        group_row.addEventListener('click', () => {
            let unfold = group_row.classList.contains('unfolded')
            group_row.querySelector('img').src = unfold ? arr_right : arr_down
            unfold ? group_row.classList.remove('unfolded') : group_row.classList.add('unfolded')
            for (let object of objects) {
                object.hidden = unfold
            }
        })

        let group_checkbox = group_row.querySelector('input[type=checkbox]')

        group_checkbox.addEventListener('click', (e) => {
            for (let object of objects) {
                object.querySelector('input[type=checkbox]').checked = group_checkbox.checked
                e.stopPropagation()
            }
        })

    }

    let object_rows = popup.querySelectorAll('.object-row')
    for (let object_row of object_rows) {
        let checkbox = object_row.querySelector('input[type=checkbox]');
        object_row.addEventListener('click', (e) => {
            checkbox.checked = !checkbox.checked;
        })
        checkbox.addEventListener('click', (e) => {
            e.stopPropagation();
        })

    }
}

function send_task_edit_request(path, popup_form) {

    const name = popup_form.querySelector('input[name=name]').value
    const description = popup_form.querySelector('textarea[name=description]').value
    const objects = []

    for (let checkbox of popup_form.querySelectorAll('input[type=checkbox]')) {
        if (checkbox.checked && checkbox.value !== '') objects.push(checkbox.value)
    }

    const body = {
        'name': name,
        'description': description,
        'objects': objects
    }


    fetch('/popup' + path, {
        method: "PUT",
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(body)
    }).then(response => {
        console.log(response)
        if (response.status !== 202) {
            return response.text()
        } else {
            close_popup()
            location.reload()
        }
    }).then(data => {
        console.log(data)
        fill_popup_edit_task(data)
    })
}
function fill_popup_edit_task(data) {
    let popup = document.querySelector('.popup-window');

    popup.innerHTML = data
    popup.querySelector('.btn-cancel').addEventListener('click', () => {
        close_popup()
    })


    let popup_form = popup.querySelector('.popup-form');
    let form_path = popup_form.getAttribute('action')
    popup_form.querySelector('.btn-submit').addEventListener('click', () => {
        send_task_edit_request(form_path, popup_form)
    })

    add_click_listeners(popup)
    open_popup()
}

for (let edit_column of document.querySelectorAll('td.edit-column')) {
    if (edit_column.innerHTML === '') continue
    let edit_button = edit_column.querySelector('button')


    edit_button.addEventListener('click', (e) => {
        e.stopPropagation()

        fetch('/popup' + edit_button.getAttribute('href')).then(response => {
            if (response.status === 403) {
                edit_column.querySelector('p:first-of-type').style.display = 'unset'
                edit_button.style.display = 'none'
            } else {
                if (!response.ok) {
                    edit_column.querySelector('p:last-of-type').style.display = 'unset'
                    edit_button.style.display = 'none'
                    throw new Error("Anfrage fehlgeschlagen.");
                }
                return response.text()
            }
        }).then(data => {
            if (data != null) fill_popup_edit_task(data)
        })

    })
}