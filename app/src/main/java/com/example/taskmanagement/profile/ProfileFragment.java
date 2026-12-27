package com.example.taskmanagement.profile;

import static android.content.ContentValues.TAG;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.databinding.Observable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.LanguageHelper;
import com.example.taskmanagement.LoginActivity;
import com.example.taskmanagement.R;
import com.example.taskmanagement.ThemeHelper;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.factory.ViewModelFactory;
import com.example.taskmanagement.user.AuthViewModel;
import com.example.taskmanagement.user.User;
import com.example.taskmanagement.api.ApiSesson;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.customclasses.CustomMaterialDialogues;
import com.example.taskmanagement.databinding.FragmentProfileBinding;
import com.example.taskmanagement.response.LogoutResponse;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.firebase.messaging.FirebaseMessaging;


public class ProfileFragment extends Fragment {
    FragmentProfileBinding binding;

    AuthViewModel authViewModel;
    String name, jobtitle, password, token;

    CustomMaterialDialogues materialDialogues;

    public ProfileFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        ImageView filterBtn = requireActivity().findViewById(R.id.filterBtn);
        materialDialogues = new CustomMaterialDialogues(getContext());
        filterBtn.setVisibility(View.GONE);
//        authViewModel = new AuthViewModel(new AuthRepository());
        ViewModelFactory factory = new ViewModelFactory();
        authViewModel = new ViewModelProvider(this, factory)
                .get(AuthViewModel.class);
        showlanguage();
        showTheme();

        setUserDataIntoView();
        authViewModel.user.addOnPropertyChangedCallback(new Observable.OnPropertyChangedCallback() {
            @Override
            public void onPropertyChanged(Observable sender, int propertyId) {


                setUserDataIntoView();
            }
        });


        authViewModel.getAuthMe();
        binding.optionbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                UpdateProfileFragment fragment = new UpdateProfileFragment();

                Bundle bundle = new Bundle();
                bundle.putString("name", name);
                bundle.putString("jobTitle", jobtitle);

                fragment.setArguments(bundle);

                getParentFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragmentContainer, fragment)
                        .addToBackStack(null)
                        .commit();
            }
        });

        binding.editProfileBtn.setOnClickListener(v -> {

            materialDialogues.confirmationDialogue(
                    "Are you sure you want to logout",

                    yes -> {

                        binding.progressloader.setVisibility(View.VISIBLE);

                        FirebaseMessaging.getInstance().getToken()
                                .addOnCompleteListener(task -> {

                                    if (!task.isSuccessful()) {
                                        binding.progressloader.setVisibility(View.GONE);
                                        materialDialogues.ErrorDialogue(
                                                "Unable to get FCM token"
                                        );
                                        return;
                                    }

                                    token = task.getResult();

                                    authViewModel.logout(token, new ResponseCallback<LogoutResponse>() {

                                        @Override
                                        public void onSuccess(LogoutResponse data, String message) {
                                            Log.d(TAG, "OnLogout Token: " + token);
                                            FirebaseMessaging.getInstance().deleteToken();
                                            binding.progressloader.setVisibility(View.GONE);

                                            ApiSesson.clearSession(requireContext());

                                            Toast.makeText(requireContext(),
                                                    "Logout", Toast.LENGTH_SHORT).show();

                                            Intent intent = new Intent(
                                                    requireActivity(),
                                                    LoginActivity.class
                                            );

                                            intent.setFlags(
                                                    Intent.FLAG_ACTIVITY_NEW_TASK |
                                                            Intent.FLAG_ACTIVITY_CLEAR_TASK
                                            );

                                            startActivity(intent);
                                        }

                                        @Override
                                        public void onError(String message) {

                                            binding.progressloader.setVisibility(View.GONE);
                                            materialDialogues.ErrorDialogue(message);
                                        }
                                    });
                                });
                    },

                    no -> {
                        // Logout cancel
                    }
            );
        });

        binding.langnuagecard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showLanguageDialog();
            }
        });
        binding.themecard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showThemeDialogue();

            }
        });
        binding.paswordcard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                UpdatePasswordFragment fragment = new UpdatePasswordFragment();
                getParentFragmentManager().beginTransaction().replace(R.id.fragmentContainer, fragment).addToBackStack(null).commit();
            }
        });
        return binding.getRoot();
    }

    private void setUserDataIntoView() {

        User data = authViewModel.user.get();
        if (data==null){
            return;
        }
        binding.name.setText(data.getName());

        binding.email.setText(data.getEmail());
        binding.role.setText(data.getRole());
        binding.jobtitle.setText(data.getJob_title());
        binding.status.setText("Status :" + data.getStatus());
        name = data.getName();
        jobtitle = data.getJob_title();
        password = data.getPassword();
    }

    private void showTheme() {
        int theme = ThemeHelper.getTheme(getContext());
        if (theme == AppCompatDelegate.MODE_NIGHT_YES) {
            binding.selectedtheme.setText("Dark Theme");
        } else {
            binding.selectedtheme.setText("Light Theme");
        }
    }

    private void showThemeDialogue() {
        String[] Theme = {"Light", "Dark"};
        AlertDialog.Builder builder = new MaterialAlertDialogBuilder(getContext());
        builder.setTitle("SELECT THEME");
        builder.setSingleChoiceItems(Theme, -1, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which == 0) {
                    ThemeHelper.savetheme(getContext(), AppCompatDelegate.MODE_NIGHT_NO);
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                }
                if (which == 1) {
                    ThemeHelper.savetheme(requireContext(), AppCompatDelegate.MODE_NIGHT_YES);
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                }
            }
        });
        builder.create();
        builder.show();
    }

    private void showLanguageDialog() {
        String[] language = {"English", "Urdu"};
        AlertDialog.Builder builder = new MaterialAlertDialogBuilder(getContext());
        builder.setTitle("SELECT LANGAUGE");
        builder.setSingleChoiceItems(language, -1, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which == 0) {
                    setLocal("en");
                }
                if (which == 1) {
                    setLocal("ur");
                }
            }
        });
        builder.create();
        builder.show();
    }

    private void setLocal(String language) {

        LanguageHelper.saveLanguage(requireContext(), language);

        requireActivity().recreate();
    }

    private void showlanguage() {
        String language = LanguageHelper.getLanguage(getContext());
        if (language.equals("ur")) {
            binding.selectedLanguage.setText("Urdu");
        } else {
            binding.selectedLanguage.setText("English");
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.profile));
    }

}