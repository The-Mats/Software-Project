const logout_form = document.querySelector('#logout')
const logout_button = document.querySelector('#logout_button')


logout_button.addEventListener('click', (e) => {
    e.stopPropagation();
    logout_form.submit();
})