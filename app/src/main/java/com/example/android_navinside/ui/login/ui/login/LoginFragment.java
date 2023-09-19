package com.example.android_navinside.ui.login.ui.login;

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.example.android_navinside.databinding.FragmentLoginBinding;

import dagger.hilt.android.AndroidEntryPoint;

import com.example.android_navinside.R;

@AndroidEntryPoint
public class LoginFragment extends Fragment {


    private FragmentLoginBinding binding;

    private LoginViewModel loginViewModel;

    private NavController navController;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        loginViewModel = new ViewModelProvider(this).get(LoginViewModel.class);
        binding = FragmentLoginBinding.inflate(inflater, container, false);

        final EditText usernameEditText = binding.username;
        final EditText passwordEditText = binding.password;
        final Button loginButton = binding.login;
        final ProgressBar loadingProgressBar = binding.loading;

        loginViewModel.getLoginFormState().observe(getViewLifecycleOwner(), new Observer<Integer>() {
            @Override
            public void onChanged(@Nullable Integer loginFormState) {
                if (loginFormState == null) {
                    return;
                }
                loginButton.setEnabled(loginFormState == 2);
                if (loginFormState == 0) {

                    usernameEditText.setError(getString(R.string.invalid_username));
                }
                if (loginFormState == 1) {
                    passwordEditText.setError(getString(R.string.invalid_password));
                }
            }
        });


        // TODO Könnte man bestimmt hübscher platzieren

        NavHostFragment navHostFragment =
                (NavHostFragment) requireActivity().getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_activity_main);
        assert navHostFragment != null;
        this.navController = navHostFragment.getNavController();

        loginViewModel.getLoginResult().observe(getViewLifecycleOwner(), new Observer<Integer>() {
            @Override
            public void onChanged(@Nullable Integer loginResult) {
                if (loginResult == null) {
                    return;
                }
                loadingProgressBar.setVisibility(View.GONE);

                switch (loginResult) {
                    case 0:
                        //navHostFragment.getNavController().navigate(R.id.action_navigation_login_to_navigation_home);
                        onLoginClicked();
                        break;
                    case 1:
                        Toast.makeText(
                                getContext().getApplicationContext(),
                                "Credentials invalid. Please try again with a different password or username.",
                                Toast.LENGTH_LONG).show();
                        break;
                    case 2:
                        Toast.makeText(
                                getContext().getApplicationContext(),
                                "Whoops, no connection to server",
                                Toast.LENGTH_LONG).show();
                        Log.d("LoginFragment", "Ich bin hier");
                        onLoginClicked();
                        break;
                }
            }

        });


        TextWatcher afterTextChangedListener = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // ignore
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // ignore
            }

            @Override
            public void afterTextChanged(Editable s) {
                loginViewModel.loginDataChanged(usernameEditText.getText().toString(),
                        passwordEditText.getText().toString());
            }
        };
        usernameEditText.addTextChangedListener(afterTextChangedListener);
        passwordEditText.addTextChangedListener(afterTextChangedListener);
        passwordEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() {

            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_DONE) {
                    loginViewModel.login(usernameEditText.getText().toString(),
                            passwordEditText.getText().toString());
                }
                return false;
            }
        });

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadingProgressBar.setVisibility(View.VISIBLE);
                loginViewModel.login(usernameEditText.getText().toString(),
                        passwordEditText.getText().toString());
            }
        });


        return binding.getRoot();
    }


    //@Override
    //public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
    //    super.onViewCreated(view, savedInstanceState);
//
    //    loginViewModel = new ViewModelProvider(this).get(LoginViewModel.class);
//
//
    //    super.onCreate(savedInstanceState);
//
    //    Log.d("Error", "bis hier kommt er noch");
//
//
    //
    //}
    private void onLoginClicked() {
        this.navController.navigate(R.id.action_navigation_login_to_navigation_setting);
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}