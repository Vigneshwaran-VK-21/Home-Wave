package com.prop.homeautomationhardware;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class LoginActivity extends Activity {

    private EditText editTextEmail, editTextPassword;
    private CheckBox rememberMeCheckBox;
    private Button signIn;
    private TextView register, forgotPassword;
    private Connection conn;
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "LoginPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editTextEmail = findViewById(R.id.login_email);
        editTextPassword = findViewById(R.id.login_password);
        rememberMeCheckBox = findViewById(R.id.remember_me);
        signIn = findViewById(R.id.login_button);
        register = findViewById(R.id.signUpRedirectText);
        forgotPassword = findViewById(R.id.forgot_password);

        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        loadSavedCredentials();

        signIn.setOnClickListener(v -> {
            String user = editTextEmail.getText().toString();
            String pass = editTextPassword.getText().toString();

            if (rememberMeCheckBox.isChecked()) {
                saveCredentials(user, pass);
            } else {
                clearSavedCredentials();
            }

            new QuerySQL().execute(user, pass);
        });

        register.setOnClickListener(v -> startActivity(new Intent(LoginActivity.this, RegisterActivity.class)));

        forgotPassword.setOnClickListener(v -> {
            String userEmail = editTextEmail.getText().toString();
            if (!userEmail.isEmpty()) {
                new ForgotPasswordSQL().execute(userEmail);
            } else {
                Toast.makeText(getApplicationContext(), "Enter your email first!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadSavedCredentials() {
        boolean isRemembered = sharedPreferences.getBoolean("remember", false);
        if (isRemembered) {
            editTextEmail.setText(sharedPreferences.getString("username", ""));
            editTextPassword.setText(sharedPreferences.getString("password", ""));
            rememberMeCheckBox.setChecked(true);
        }
    }



    private void saveCredentials(String user, String pass) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("username", user);
        editor.putString("password", pass);
        editor.putBoolean("remember", true);  // Save Remember Me state
        editor.apply();
    }


    private void clearSavedCredentials() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
    }



    public class QuerySQL extends AsyncTask<String, Void, Boolean> {
        ProgressDialog pDialog;
        Exception error;
        ResultSet rs;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            pDialog = new ProgressDialog(LoginActivity.this);
            pDialog.setTitle("Authentication");
            pDialog.setMessage("Verifying your credentials...");
            pDialog.setCancelable(false);
            pDialog.show();
        }

        @Override
        protected Boolean doInBackground(String... args) {
            try {
                Class.forName("com.mysql.jdbc.Driver");
                conn = DriverManager.getConnection("jdbc:mysql://mysql-75344-0.cloudclusters.net:18880/homeautomationhardware", "admin", "cU5zYktH");

                String sql = "SELECT * FROM userdetails WHERE email = ? AND password = ?";
                PreparedStatement statement = conn.prepareStatement(sql);
                statement.setString(1, args[0]);
                statement.setString(2, args[1]);
                rs = statement.executeQuery();

                return rs.next();

            } catch (Exception e) {
                error = e;
                return false;
            } finally {
                try {
                    if (rs != null) rs.close();
                    if (conn != null) conn.close();
                } catch (SQLException ignored) {}
            }
        }

        @Override
        protected void onPostExecute(Boolean result) {
            pDialog.dismiss();
            if (result) {
                if (rememberMeCheckBox.isChecked()) {
                    saveCredentials(editTextEmail.getText().toString(), editTextPassword.getText().toString());
                } else {
                    clearSavedCredentials();
                }
                startActivity(new Intent(LoginActivity.this, UserActivity.class));
                finish();
            } else {
                Toast.makeText(getBaseContext(), error != null ? error.getMessage() : "Check your credentials!", Toast.LENGTH_LONG).show();
            }
        }

    }

    public class ForgotPasswordSQL extends AsyncTask<String, Void, Boolean> {
        ProgressDialog pDialog;
        Exception error;
        String tempPassword;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            pDialog = new ProgressDialog(LoginActivity.this);
            pDialog.setTitle("Password Reset");
            pDialog.setMessage("Processing...");
            pDialog.setCancelable(false);
            pDialog.show();
        }

        @Override
        protected Boolean doInBackground(String... args) {
            try {
                Class.forName("com.mysql.jdbc.Driver");
                conn = DriverManager.getConnection("jdbc:mysql://mysql-75344-0.cloudclusters.net:18880/homeautomationhardware", "admin", "cU5zYktH");

                String checkUserSql = "SELECT * FROM userdetails WHERE email = ?";
                PreparedStatement checkStatement = conn.prepareStatement(checkUserSql);
                checkStatement.setString(1, args[0]);
                ResultSet resultSet = checkStatement.executeQuery();

                if (resultSet.next()) {
                    tempPassword = "NewPass123"; // You can generate a random one
                    String updatePasswordSql = "UPDATE userdetails SET password = ? WHERE email = ?";
                    PreparedStatement updateStatement = conn.prepareStatement(updatePasswordSql);
                    updateStatement.setString(1, tempPassword);
                    updateStatement.setString(2, args[0]);
                    updateStatement.executeUpdate();
                    return true;
                }

                return false;
            } catch (Exception e) {
                error = e;
                return false;
            } finally {
                try {
                    if (conn != null) conn.close();
                } catch (SQLException ignored) {}
            }
        }

        @Override
        protected void onPostExecute(Boolean result) {
            pDialog.dismiss();
            if (result) {
                Toast.makeText(getBaseContext(), "Temporary password: " + tempPassword, Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(getBaseContext(), error != null ? error.getMessage() : "Email not found!", Toast.LENGTH_LONG).show();
            }
        }
    }
}