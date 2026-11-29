
package com.victor.player1

import androidx.lifecycle.ViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.LiveData

class RegisterViewModel : ViewModel() {

    private val _username = MutableLiveData<String>()
    val username: LiveData<String> = _username

    private val _email = MutableLiveData<String>()
    val email: LiveData<String> = _email

    private val _password = MutableLiveData<String>()
    val password: LiveData<String> = _password

    private val _confirmPassword = MutableLiveData<String>()
    val confirmPassword: LiveData<String> = _confirmPassword

    private val _usernameError = MutableLiveData<String?>()
    val usernameError: LiveData<String?> = _usernameError

    private val _emailError = MutableLiveData<String?>()
    val emailError: LiveData<String?> = _emailError

    private val _passwordError = MutableLiveData<String?>()
    val passwordError: LiveData<String?> = _passwordError

    private val _confirmPasswordError = MutableLiveData<String?>()
    val confirmPasswordError: LiveData<String?> = _confirmPasswordError

    fun setUsername(username: String) {
        _username.value = username
    }

    fun setEmail(email: String) {
        _email.value = email
    }

    fun setPassword(password: String) {
        _password.value = password
    }

    fun setConfirmPassword(confirmPassword: String) {
        _confirmPassword.value = confirmPassword
    }

    fun validateUsername(): Boolean {
        val usernameValue = _username.value ?: ""

        if (usernameValue.isEmpty()) {
            _usernameError.value =
                "El nom d'usuari és obligatori"
            return false
        }

        _usernameError.value = null
        return true
    }

    fun validateEmail(): Boolean {
        val emailValue = _email.value ?: ""

        if (emailValue.isEmpty()) {
            _emailError.value =
                "El correu electrònic és obligatori"
            return false
        }

        _emailError.value = null
        return true
    }

    fun validatePassword(): Boolean {
        val passwordValue = _password.value ?: ""

        if (passwordValue.isEmpty()) {
            _passwordError.value =
                "La contrasenya és obligatòria"
            return false
        }

        if (passwordValue.length < 6) {
            _passwordError.value =
                "La contrasenya ha de tenir almenys 6 caràcters"
            return false
        }

        _passwordError.value = null
        return true
    }

    fun validateConfirmPassword(): Boolean {
        val confirmPasswordValue = _confirmPassword.value ?: ""
        val passwordValue = _password.value ?: ""

        if (confirmPasswordValue.isEmpty()) {
            _confirmPasswordError.value =
                "Has de confirmar la contrasenya"
            return false
        }

        if (confirmPasswordValue != passwordValue) {
            _confirmPasswordError.value =
                "Les contrasenyes no coincideixen"
            return false
        }

        _confirmPasswordError.value = null
        return true
    }

    fun validateRegister(): Boolean {
        val usernameValid = validateUsername()
        val emailValid = validateEmail()
        val passwordValid = validatePassword()
        val confirmPasswordValid = validateConfirmPassword()

        return usernameValid && emailValid &&
                passwordValid && confirmPasswordValid
    }
}
