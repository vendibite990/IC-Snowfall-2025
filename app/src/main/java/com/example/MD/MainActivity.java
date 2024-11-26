package com.example.MD;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
//import com.macroyau.blue2serial.BluetoothDeviceListDialog;
//import com.macroyau.blue2serial.BluetoothSerial;
//import com.macroyau.blue2serial.BluetoothSerialListener;

import java.util.ArrayList;
import java.util.Set;

import static com.example.MD.Admin.i;
import static com.example.MD.HandleServer.PREFS_NAME;
import static com.example.MD.HandleServer.WIFI_CALLED_KEY;
import static com.google.zxing.integration.android.IntentIntegrator.REQUEST_CODE;
//import static com.example.MD.TerminalActivity.bluetoothSerial;

public class MainActivity extends AppCompatActivity  {
    Button freemode,ordernow;
    Animation blink;
    MediaPlayer mMediaPlayer;
    RelativeLayout relativeLayout;

    String progress;
    Dialog dialogpick,dialogerror,dialogover;
    int cnt1=0;

    ImageView Clean;
    ImageView logo;
    LinearLayout lyt_progress;
    Handler handlermain = new Handler();
    Runnable runnablemain;
    String wifipassword,wifiname;
    private boolean crlf = false;
    Dialog dialogstock;
    Context context;
    TextView parameters,cowsnf,cowdensity,cowprotein,cowfat,buffalosnf,buffalodensity,buffaloprotein,buffalofat;
    // A static or instance variable to check if the code has already run
    private boolean isRunFirst = true;

   int cnt2=0;

    public static int t = 0;

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;
    private HandleServer handleServer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        //remove title bar  from window
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        //used for the full screen
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_main);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Ensure you have a corresponding layout
        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
        wifiname = sharedPreferences.getString("wifin","");
        wifipassword = sharedPreferences.getString("wifip","");
        String val = sharedPreferences.getString("valuee","");

        Log.d("wifi","this is wifi "+ wifiname+wifipassword);
        // Initialize HandleServer with context
        handleServer = new HandleServer(this);
        handleServer.turnonwifi(wifiname,wifipassword);


        context=this;

        //This method overrides the default transition  animation when starting a new ACTIVITY
        overridePendingTransition(0, 0);

        //these line loads an animation  resourse (defijned in animation blink.xml)these applied on UI element
        blink = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.anim_blink);
        ordernow = findViewById(R.id.order_now);
        freemode = findViewById(R.id.freemode);
        logo = findViewById(R.id.logomain);




        if (val.equals("free")) {
            freemode.setVisibility(View.VISIBLE);
            freemode.setAnimation(blink);
            ordernow.setVisibility(View.GONE);
        }
        if (val.equals("paid")) {
            freemode.setVisibility(View.GONE);
            freemode.clearAnimation();
            ordernow.setAnimation(blink);
        }




        freemode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(),Menu.class);
                startActivity(intent);
            }
        });

        ordernow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), Menu.class);
                startActivity(intent);
            }
        });

//-------------passcode----------
        logo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                i++;
                if (i == 5) {
                    i = 0;
                    Intent i = new Intent(getApplicationContext(), Passcode.class);
                    startActivity(i);
                    finish();
                }
            }
        });
    }
//-------------------------------------------------------------------
private void checkAndRequestPermissions() {
    // Check if ACCESS_FINE_LOCATION is granted
    if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                    != PackageManager.PERMISSION_GRANTED) {

        // Permissions are not granted, request them
        ActivityCompat.requestPermissions(this,
                new String[]{
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                },
                LOCATION_PERMISSION_REQUEST_CODE);
    } else {
        // Permissions are already granted, proceed with Wi-Fi operations
//        handleServer.scanNetworks();
        Log.d("permission","permission granted");
    }
}

    // Handle the permission request response
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            // If request is cancelled, the result arrays are empty
            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permission granted, proceed with Wi-Fi operations
                Toast.makeText(this, "Location Permission Granted", Toast.LENGTH_SHORT).show();
                Log.d("permission","permission granted");
            } else {
                // Permission denied, disable functionality that depends on this permission
                Toast.makeText(this, "Location Permission Denied. Unable to scan Wi-Fi networks.", Toast.LENGTH_LONG).show();
                // Optionally, you can guide the user to enable permissions in settings
            }
        }
    }
    @Override
    protected void onStart() {
        super.onStart();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }
    @Override
    public void onBackPressed() {
        showExitConfirmationDialog();
    }
//    -----------------------------------+--------

    private void showExitConfirmationDialog() {
        // Create an AlertDialog
        new AlertDialog.Builder(this)
                .setTitle("Exit Application")
                .setMessage("Are you sure you want to exit the application?")
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // User confirmed, exit the application
                        finishAffinity(); // Closes all activities in the app
                        System.exit(0);  // Optional: forcefully exit the application
                    }
                })
                .setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // User canceled, just dismiss the dialog
                        dialog.dismiss();
                    }
                })
                .show();
    }


    private void Errorfound() {
       dialogerror = new Dialog(this);
        dialogerror.requestWindowFeature(Window.FEATURE_NO_TITLE); // before
        dialogerror.setContentView(R.layout.errorfound);
        dialogerror.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        dialogerror.setCancelable(true);
        dialogerror.setCanceledOnTouchOutside(false);

        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(dialogerror.getWindow().getAttributes());
        lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
        lp.height = WindowManager.LayoutParams.WRAP_CONTENT;


        Button button = dialogerror.findViewById(R.id.okbtn);

        if(!((Activity) context).isFinishing())
        {
            //show dialog
            dialogerror.show();
        }
    }

    @SuppressLint("SuspiciousIndentation")
    private void stockrefiled() {
     dialogstock = new Dialog(this);
        dialogstock.requestWindowFeature(Window.FEATURE_NO_TITLE); // before
        dialogstock.setContentView(R.layout.stockrefailed);
        dialogstock.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        dialogstock.setCancelable(true);

        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(dialogstock.getWindow().getAttributes());
        lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
        lp.height = WindowManager.LayoutParams.WRAP_CONTENT;

        Button button = dialogstock.findViewById(R.id.okbtn);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                dialogstock.dismiss();

            }
        });
        if(!((Activity) context).isFinishing())
        {
            //show dialog
            dialogstock.show();
        }
    }



    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Reset the Wi-Fi called flag
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(WIFI_CALLED_KEY, false);
        editor.apply();
    }


}