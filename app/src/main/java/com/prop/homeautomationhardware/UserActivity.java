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
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.BasicResponseHandler;
import org.apache.http.impl.client.DefaultHttpClient;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

//import org.apache.http.client.ClientProtocolException;
//import org.apache.http.client.HttpClient;
//import org.apache.http.client.ResponseHandler;
//import org.apache.http.client.methods.HttpGet;
//import org.apache.http.impl.client.BasicResponseHandler;
//import org.apache.http.impl.client.DefaultHttpClient;


public class UserActivity extends Activity {

	Button b1,b2,b3,b4,b5,b6,b7,b8,b9,b10;
	String user1;
	Connection conn;
	TextView t1;
	String bmi2;
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		
		SharedPreferences preferences1=getSharedPreferences("username", Context.MODE_PRIVATE);
		user1=preferences1.getString("username",null);

		
		b1=(Button)findViewById(R.id.FAN1);
		b2=(Button)findViewById(R.id.FAN2);
		b3=(Button)findViewById(R.id.LED11);
		b4=(Button)findViewById(R.id.LED12);
		b5=(Button)findViewById(R.id.LED21);
		b6=(Button)findViewById(R.id.LED22);
		b7=(Button)findViewById(R.id.LED31);
		b8=(Button)findViewById(R.id.LED32);
		b9=(Button)findViewById(R.id.LED41);
		b10=(Button)findViewById(R.id.LED42);
		
		b1.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				String serverURL = "https://blynk.cloud/external/api/update?token=6s6Dtv5CABLM50vn0_dig1S28kTkKx3x&V0=1";

				new LongOperation().execute(serverURL);

				
			}
			
		});

		b2.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				String serverURL = "https://blynk.cloud/external/api/update?token=6s6Dtv5CABLM50vn0_dig1S28kTkKx3x&V0=2";

				new LongOperation().execute(serverURL);


			}

		});
		
		b3.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				String serverURL = "https://blynk.cloud/external/api/update?token=6s6Dtv5CABLM50vn0_dig1S28kTkKx3x&V0=3";

				new LongOperation().execute(serverURL);
				
			}
			
		});

		b4.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				String serverURL = "https://blynk.cloud/external/api/update?token=6s6Dtv5CABLM50vn0_dig1S28kTkKx3x&V0=4";

				new LongOperation().execute(serverURL);

			}

		});

		b5.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				String serverURL = "https://blynk.cloud/external/api/update?token=6s6Dtv5CABLM50vn0_dig1S28kTkKx3x&V0=5";

				new LongOperation().execute(serverURL);

			}

		});

		b6.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				String serverURL = "https://blynk.cloud/external/api/update?token=6s6Dtv5CABLM50vn0_dig1S28kTkKx3x&V0=6";

				new LongOperation().execute(serverURL);

			}

		});

		b7.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View view) {
				String serverURL = "https://blynk.cloud/external/api/update?token=6s6Dtv5CABLM50vn0_dig1S28kTkKx3x&V0=7";

				new LongOperation().execute(serverURL);
			}
		});

		b8.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View view) {
				String serverURL = "https://blynk.cloud/external/api/update?token=6s6Dtv5CABLM50vn0_dig1S28kTkKx3x&V0=8";

				new LongOperation().execute(serverURL);
			}
		});

		b9.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View view) {
				String serverURL = "https://blynk.cloud/external/api/update?token=6s6Dtv5CABLM50vn0_dig1S28kTkKx3x&V0=9";

				new LongOperation().execute(serverURL);
			}
		});

		b10.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View view) {
				String serverURL = "https://blynk.cloud/external/api/update?token=6s6Dtv5CABLM50vn0_dig1S28kTkKx3x&V0=10";

				new LongOperation().execute(serverURL);
			}
		});
		
	}
	private class LongOperation  extends AsyncTask<String, Void, Void> {

		//private final HttpClient Client = new DefaultHttpClient();
		private String Content;
		private String Error = null;
		private ProgressDialog Dialog = new ProgressDialog(UserActivity.this);

		protected void onPreExecute() {
			// NOTE: You can call UI Element here.

			//UI Element

			Dialog.setMessage("Processing..");
			Dialog.show();
		}

		// Call after onPreExecute method
		protected Void doInBackground(String... urls) {
			try {

				// Call long running operations here (perform background computation)
				// NOTE: Don't call UI Element here.

				// Server url call by GET method
				//HttpGet httpget = new HttpGet(urls[0]);
				//ResponseHandler<String> responseHandler = new BasicResponseHandler();
				//Content = Client.execute(httpget, responseHandler);

// Create a URL object
                URL url = new URL(urls[0]);
// Retrieve its input stream
                HttpURLConnection connection = ((HttpURLConnection) url.openConnection());
                InputStream instream = connection.getInputStream();



			} catch (ClientProtocolException e) {
				Error = e.getMessage();
				cancel(true);
			} catch (IOException e) {
				Error = e.getMessage();
				cancel(true);
			}

			return null;
		}

		protected void onPostExecute(Void unused) {
			// NOTE: You can call UI Element here.

			// Close progress dialog
			Dialog.dismiss();

            Toast.makeText(getBaseContext(),"Request sent!!!" ,Toast.LENGTH_LONG).show();

			if (Error != null) {

				// uiUpdate.setText("Output : "+Error);

			} else {

				//uiUpdate.setText("Output : "+Content);

			}
		}

	}




}
