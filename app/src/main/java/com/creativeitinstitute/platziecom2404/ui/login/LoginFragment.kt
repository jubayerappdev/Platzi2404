package com.creativeitinstitute.platziecom2404.ui.login

import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.creativeitinstitute.platziecom2404.R
import com.creativeitinstitute.platziecom2404.base.BaseFragment
import com.creativeitinstitute.platziecom2404.data.models.login.RequestLogin
import com.creativeitinstitute.platziecom2404.databinding.FragmentLoginBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginFragment : BaseFragment<FragmentLoginBinding>(FragmentLoginBinding::inflate) {

    private val viewModel : LoginViewModel by viewModels ()


    override fun setListener() {

        binding.btnLogin.setOnClickListener {

            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()

            handleLogin("john@mail.com", "changeme")
        }


    }

    private fun handleLogin(email: String, password: String) {
        val requestLogin = RequestLogin(email = email, password = password)
        viewModel.login(requestLogin)

    }


    override fun allObserver() {

        viewModel.loginResponse.observe(viewLifecycleOwner){

            if (it.isSuccessful){

                findNavController().navigate(R.id.action_loginFragment_to_homeFragment)
            }

        }

    }


}