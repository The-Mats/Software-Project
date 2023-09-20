for (let edit_column of document.querySelectorAll('tr.maintenanceObject td.edit-column')) {
    if (edit_column.innerHTML === '') continue
    let edit_button = edit_column.querySelector('button')

    edit_button.addEventListener('click', (e) => {
        e.stopPropagation()

        fetch('/popup' + edit_button.getAttribute('href')).then(response => {
            console.log(response)
            if (response.status === 403) {
                edit_column.querySelector('p:first-of-type').style.display = 'unset'
                edit_button.style.display = 'none'
            } else if (!response.ok) {
                edit_column.querySelector('p:last-of-type').style.display = 'unset'
                edit_button.style.display = 'none'
                throw new Error("Anfrage fehlgeschlagen.");
            }
            return response.text()
        }).then(data => {
            fill_popup_edit_object(data)
        })

    })
}

function send_object_edit_request(form_path, popup_form) {
    const name = popup_form.querySelector('input[name=name]').value

    const body = {
        'name': name,
    }

    fetch('/popup' + form_path, {
        method: "PUT",
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(body)
    }).then(response => {
        if (response.status !== 202) {
            return response.text()
        } else {
            close_popup()
            location.reload()
        }
    }).then(data => {
        console.log(data)
        fill_popup_edit_object(data)
    })
}

function fill_popup_edit_object(data) {
    let popup = document.querySelector('.popup-window');

    popup.innerHTML = data;
    popup.querySelector('.btn-cancel').addEventListener('click', () => {
        close_popup()
    })

    let popup_form = popup.querySelector('.popup-form');
    let form_path = popup_form.getAttribute('action')

    popup_form.querySelector('.btn-submit').addEventListener('click', () => {
        send_object_edit_request(form_path, popup_form)
    })

    open_popup()
}