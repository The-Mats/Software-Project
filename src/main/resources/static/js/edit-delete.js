for (let delete_column of document.querySelectorAll('td.delete-column')) {

    if (delete_column.innerHTML === "") {
        continue;
    }

    let delete_button = delete_column.querySelector('.btn-delete')
    let confirm_button = delete_column.querySelector('.btn-confirm')
    let cancel_button = delete_column.querySelector('.btn-cancel')
    let error_not_deletable = delete_column.querySelector('p:first-of-type')
    let error_text = delete_column.querySelector('p:last-of-type');

    delete_button.addEventListener('click', (e) => {
        e.stopPropagation()
        delete_button.style.display = 'none'
        confirm_button.style.display = 'unset'
        cancel_button.style.display = 'unset'
    })

    confirm_button.addEventListener('click', (e) => {
        e.stopPropagation()
        let path = confirm_button.getAttribute('href')
        fetch('/webapi' + path, {method: 'DELETE'})
            .then(response => {
                if (!response.ok) {
                    error_text.style.display = 'unset'
                    confirm_button.style.display = 'none'
                    cancel_button.style.display = 'none'
                    throw new Error('Anfrage fehlgeschlagen.')
                }
                return response.json()
            })
            .then(data => {
                if (data.status === 403) {
                    error_not_deletable.style.display = 'unset'
                    confirm_button.style.display = 'none'
                    cancel_button.style.display = 'none'
                    return
                }
                if (data.status === 200) {
                    location.reload()
                    return
                }
                error_text.style.display = 'unset'
                confirm_button.style.display = 'none'
                cancel_button.style.display = 'none'
            })

    })

    cancel_button.addEventListener('click', (e) => {
        e.stopPropagation()
        delete_button.style.display = 'unset'
        confirm_button.style.display = 'none'
        cancel_button.style.display = 'none'
    })
}

for (let edit_column of document.querySelectorAll('td.edit-column')) {
    if (edit_column.innerHTML === '') continue
    let edit_button = edit_column.querySelector('button')


    edit_button.addEventListener('click', (e) => {
        e.stopPropagation()

        fetch('/popup' + edit_button.getAttribute('href')).then(response => {
            if (!response.ok) {
                throw new Error("Request failed")
            }
            return response.text()
        }).then(data => {
            let popup = document.querySelector('.popup-window');
            popup.innerHTML = data
            popup.querySelector('.btn-secondary').addEventListener('click', () => {
                close_popup()
            })
            open_popup()
        })

    })
}