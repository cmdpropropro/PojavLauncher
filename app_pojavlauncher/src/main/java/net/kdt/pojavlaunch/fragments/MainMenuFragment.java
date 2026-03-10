package net.kdt.pojavlaunch.fragments;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import net.kdt.pojavlaunch.R;
import net.kdt.pojavlaunch.extra.ExtraConstants;
import net.kdt.pojavlaunch.extra.ExtraCore;
import net.kdt.pojavlaunch.prefs.LauncherPreferences;

public class MainMenuFragment extends Fragment {
    public static final String TAG = "MainMenuFragment";

    private EditText mUsernameEdit;
    private Spinner mRamSpinner;
    private Button mPlayButton;

    public MainMenuFragment(){
        super(R.layout.fragment_launcher);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        mUsernameEdit = view.findViewById(R.id.username_edit);
        mRamSpinner = view.findViewById(R.id.ram_spinner);
        mPlayButton = view.findViewById(R.id.play_button);

        // Set up RAM spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, new String[]{"128", "256"});
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        mRamSpinner.setAdapter(adapter);
        mRamSpinner.setSelection(1); // Default to 256MB

        // Load saved username
        String savedUsername = LauncherPreferences.DEFAULT_PREF.getString("lightweight_username", "");
        if (!savedUsername.isEmpty()) {
            mUsernameEdit.setText(savedUsername);
        }

        mPlayButton.setOnClickListener(v -> {
            String username = mUsernameEdit.getText().toString().trim();
            if (username.isEmpty()) {
                Toast.makeText(requireContext(), "Please enter a username", Toast.LENGTH_SHORT).show();
                return;
            }

            // Save username
            LauncherPreferences.DEFAULT_PREF.edit().putString("lightweight_username", username).apply();

            // Set RAM preference
            String ram = (String) mRamSpinner.getSelectedItem();
            LauncherPreferences.DEFAULT_PREF.edit().putString("lightweight_ram", ram).apply();

            // Set username for launch
            ExtraCore.setValue(ExtraConstants.MOJANG_LOGIN_TODO, new String[]{username, ""});

            // Launch game
            ExtraCore.setValue(ExtraConstants.LAUNCH_GAME, true);
        });
    }
}
        if(Tools.isLocalProfile(requireContext()) || Tools.isDemoProfile(requireContext())){
            Toast.makeText(requireContext(), R.string.toast_not_available_demo, Toast.LENGTH_LONG).show();
            return;
        }

        if (ProgressKeeper.getTaskCount() == 0)
            Tools.installMod(requireActivity(), isCustomArgs);
        else
            Toast.makeText(requireContext(), R.string.tasks_ongoing, Toast.LENGTH_LONG).show();
    }
}
