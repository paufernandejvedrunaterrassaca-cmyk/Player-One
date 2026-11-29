
package com.victor.player1

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import com.victor.player1.databinding.FragmentRegisterBinding

class RegisterFragment : BindingFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {

    private val viewModel: RegisterViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.usernameError.observe(viewLifecycleOwner) { error ->
            binding.editUsername.error = error
        }

        viewModel.emailError.observe(viewLifecycleOwner) { error ->
            binding.editRegisterEmail.error = error
        }

        viewModel.passwordError.observe(viewLifecycleOwner) { error ->
            binding.editRegisterPassword.error = error
        }

        viewModel.confirmPasswordError.observe(viewLifecycleOwner) { error ->
            binding.editConfirmPassword.error = error
        }

        viewModel.username.observe(viewLifecycleOwner) { username ->
            binding.editUsername.setText(username)
        }

        viewModel.email.observe(viewLifecycleOwner) { email ->
            binding.editRegisterEmail.setText(email)
        }

        viewModel.password.observe(viewLifecycleOwner) { password ->
            binding.editRegisterPassword.setText(password)
        }

        viewModel.confirmPassword.observe(viewLifecycleOwner) { password ->
            binding.editConfirmPassword.setText(password)
        }

        binding.buttonRegister.setOnClickListener {
            viewModel.setUsername(binding.editUsername.text.toString())
            viewModel.setEmail(binding.editRegisterEmail.text.toString())
            viewModel.setPassword(binding.editRegisterPassword.text.toString())
            viewModel.setConfirmPassword(binding.editConfirmPassword.text.toString())

            viewModel.validateRegister()
        }

        binding.buttonGoLogin.setOnClickListener {
            navigateTo(LoginFragment())
        }
    }
}
