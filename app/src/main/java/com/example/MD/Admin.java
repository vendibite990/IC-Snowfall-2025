package com.example.MD;



import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;

//import static com.example.MD.MainActivity.bluetoothSerialmain;


public class Admin extends AppCompatActivity {
    private int clickCount = 0;
    private final int resetTime = 2000; // 2 seconds to reset the counter
    private Handler handler = new Handler();
    EditText owner_email,password,mobile_no,targetSSID,targetpassword,merchant_data,cowsnf,cowdensity,cowprotein,cowfat,buffalosnf,buffalodensity,buffaloprotein,buffalofat,phone1;
    Button home,free,paid;
    TextView dish1status,dish2status,dish3status,dish4status,dish5status,dish6status,dish7status,dish8status,dish9status,dish10status,dish11status,dish12status,dish13status,dish14status,dish15status,dish16status,dish17status,dish18status,dish19status,dish20status,ID1,ID2,ID3,ID4,ID5,ID6,ID7, ID8,ID9,ID10,ID11,ID12,ID13,ID14,ID15,ID16,ID17,ID18,ID19,ID20,value;
    EditText dish1,dish2,dish3,dish4,dish5,dish6,dish7,dish8,dish9,dish10,dish11,dish12,dish13,dish14,dish15,dish16,dish17,dish18,dish19,dish20;
    public static int Retrytime = 200000;
    EditText dish1_rate, dish2_rate, dish3_rate, dish4_rate, dish5_rate,
            dish6_rate, dish7_rate, dish8_rate, dish9_rate, dish10_rate,
            dish11_rate, dish12_rate, dish13_rate, dish14_rate, dish15_rate,
            dish16_rate, dish17_rate, dish18_rate, dish19_rate, dish20_rate;
    Button save,set, dish1_enable,dish1_disable,dish2_enable,dish2_disable,dish3_enable,dish3_disable,dish4_enable,dish4_disable,dish5_enable,dish5_disable,dish6_enable,dish6_disable,dish7_enable,dish7_disable,dish8_enable,dish8_disable,dish9_enable,dish9_disable,dish10_enable,dish10_disable,dish11_enable,dish11_disable,dish12_enable,dish12_disable,dish13_enable,dish13_disable,dish14_enable,dish14_disable,dish15_enable,dish15_disable,dish16_enable,dish16_disable,dish17_enable,dish17_disable,dish18_enable,dish18_disable,dish19_enable,dish19_disable,dish20_enable,dish20_disable;
    String pattern = "^\\s*(?:\\+?(\\d{1,3}))?[-. (]*(\\d{3})[-. )]*(\\d{3})[-. ]*(\\d{4})(?: *x(\\d+))?\\s*$";
    Matcher m;
    ImageView stock,clean;
    Context context;
    String B="B";
    static int y = 0;
    String Modelno,dish1name,dish2name,dish3name,dish4name,dish5name,dish6name,dish7name,dish8name,dish9name,dish10name,dish11name,dish12name,dish13name,dish14name,dish15name,dish16name,dish17name,dish18name,dish19name,dish20name;
    private boolean crlf = false;
    private AlertDialog SSIDIncorrect;
    private AlertDialog showSSIDDialog;
    private AlertDialog showConnectedDialog;
    private  AlertDialog   showRetryDialog;
    private static Admin instance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_admin);
        context=this;

        findViewById(android.R.id.content).setFocusableInTouchMode(true);
        overridePendingTransition(R.anim.enter_activity, R.anim.exit_activity);
        init();
        ImageView imageView3 = findViewById(R.id.imageView3);
        Button setup = findViewById(R.id.set); // Initialize the button
        setup.setOnClickListener(view -> showSSIDDialog()); // Now set the listener


        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                y++;
                if (y == 5) {
                    y = 0;
                    Intent y = new Intent(getApplicationContext(),password.class);
                    startActivity(y);
                    finish();
                }
            }
        });


        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to the main screen
                Intent intent = new Intent(Admin.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish(); // This will finish the current activity and remove it from the back stack
            }
        });




        stock.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stockdialog();
            }
        });




        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);


        String phone1 = sharedPreferences.getString("phone","");
        mobile_no.setText(phone1);
        String mid = sharedPreferences.getString("merchant", "");
        merchant_data.setText(mid);

        //dish rate
        String dish1rate = sharedPreferences.getString("dish1rate","");
        dish1_rate.setText(dish1rate);
        String dish2rate = sharedPreferences.getString("dish2rate", "");
        dish2_rate.setText(dish2rate);
        String dish3rate = sharedPreferences.getString("dish3rate", "");
        dish3_rate.setText(dish3rate);
        String dish4rate = sharedPreferences.getString("dish4rate", "");
        dish4_rate.setText(dish4rate);
        String dish5rate = sharedPreferences.getString("dish5rate", "");
        dish5_rate.setText(dish5rate);
        String dish6rate = sharedPreferences.getString("dish6rate", "");
        dish6_rate.setText(dish6rate);
        String dish7rate = sharedPreferences.getString("dish7rate", "");
        dish7_rate.setText(dish7rate);
        String dish8rate = sharedPreferences.getString("dish8rate", "");
        dish8_rate.setText(dish8rate);
        String dish9rate = sharedPreferences.getString("dish9rate", "");
        dish9_rate.setText(dish9rate);
        String dish10rate = sharedPreferences.getString("dish10rate", "");
        dish10_rate.setText(dish10rate);
        String dish11rate = sharedPreferences.getString("dish11rate", "");
        dish11_rate.setText(dish1rate);
        String dish12rate = sharedPreferences.getString("dish12rate", "");
        dish12_rate.setText(dish12rate);
        String dish13rate = sharedPreferences.getString("dish13rate", "");
        dish13_rate.setText(dish13rate);
        String dish14rate = sharedPreferences.getString("dish14rate", "");
        dish14_rate.setText(dish14rate);
        String dish15rate = sharedPreferences.getString("dish15rate", "");
        dish15_rate.setText(dish15rate);
        String dish16rate= sharedPreferences.getString("dish16rate", "");
        dish16_rate.setText(dish16rate);
        String dish17rate = sharedPreferences.getString("dish17rate", "");
        dish17_rate.setText(dish17rate);
        String dish18rate = sharedPreferences.getString("dish18rate", "");
        dish18_rate.setText(dish18rate);
        String dish19rate = sharedPreferences.getString("dish19rate", "");
        dish19_rate.setText(dish19rate);
        String dish20rate = sharedPreferences.getString("dish20rate", "");
        dish20_rate.setText(dish20rate);


        dish1name = sharedPreferences.getString("dish1","");
        dish1.setText(dish1name);
        dish2name = sharedPreferences.getString("dish2", "");
        dish2.setText(dish2name);
        dish3name = sharedPreferences.getString("dish3", "");
        dish3.setText(dish3name);
        dish4name = sharedPreferences.getString("dish4", "");
        dish4.setText(dish4name);
        dish5name = sharedPreferences.getString("dish5", "");
        dish5.setText(dish5name);
        dish6name = sharedPreferences.getString("dish6", "");
        dish6.setText(dish6name);
        dish7name = sharedPreferences.getString("dish7","");
        dish7.setText(dish7name);
        dish8name = sharedPreferences.getString("dish8","");
        dish8.setText(dish8name);
        dish9name = sharedPreferences.getString("dish9","");
        dish9.setText(dish9name);
        dish10name = sharedPreferences.getString("dish10","");
        dish10.setText(dish10name);
        dish11name = sharedPreferences.getString("dish11","");
        dish11.setText(dish11name);
        dish12name =sharedPreferences.getString("dish12", "");
        dish12.setText(dish12name);
        dish13name = sharedPreferences.getString("dish13","");
        dish13.setText(dish13name);
        dish14name = sharedPreferences.getString("dish14","");
        dish14.setText(dish14name);
        dish15name = sharedPreferences.getString("dish15","");
        dish15.setText(dish15name);
        dish16name = sharedPreferences.getString("dish16","");
        dish16.setText(dish16name);
        dish17name = sharedPreferences.getString("dish17","");
        dish17.setText(dish17name);
        dish18name = sharedPreferences.getString("dish18","");
        dish18.setText(dish18name);
        dish19name = sharedPreferences.getString("dish19","");
        dish19.setText(dish19name);
        dish20name = sharedPreferences.getString("dish20","");
        dish20.setText(dish20name);
        String val = sharedPreferences.getString("valuee","");
        value.setText(val);
        if (val.equals("free")){
            free.setVisibility(View.GONE);
            paid.setVisibility(View.VISIBLE);
        }

        if (val.equals("paid")){
            paid.setVisibility(View.GONE);
            free.setVisibility(View.VISIBLE);
        }


        String dish1stts = sharedPreferences.getString("dishstatus1","");
        dish1status.setText(dish1stts);

        String dish2stts = sharedPreferences.getString("dishstatus2","");
        dish2status.setText(dish2stts);

        String dish3stts = sharedPreferences.getString("dishstatus3","");
        dish3status.setText(dish3stts);

        String dish4stts = sharedPreferences.getString("dishstatus4","");
        dish4status.setText(dish4stts);

        String dish5stts = sharedPreferences.getString("dishstatus5","");
        dish5status.setText(dish5stts);

        String dish6stts = sharedPreferences.getString("dishstatus6","");
        dish6status.setText(dish6stts);

        String dish7stts = sharedPreferences.getString("dishstatus7","");
        dish7status.setText(dish7stts);

        String dish8stts = sharedPreferences.getString("dishstatus8","");
        dish8status.setText(dish8stts);

        String dish9stts = sharedPreferences.getString("dishstatus9","");
        dish9status.setText(dish9stts);

        String dish10stts = sharedPreferences.getString("dishstatus10","");
        dish10status.setText(dish10stts);

        String dish11stts = sharedPreferences.getString("dishstatus11","");
        dish11status.setText(dish11stts);

        String dish12stts = sharedPreferences.getString("dishstatus12","");
        dish11status.setText(dish12stts);
        String dish13stts = sharedPreferences.getString("dishstatus13","");
        dish11status.setText(dish13stts);
        String dish14stts = sharedPreferences.getString("dishstatus14","");
        dish11status.setText(dish14stts);
        String dish15stts = sharedPreferences.getString("dishstatus15","");
        dish11status.setText(dish15stts);
        String dish16stts = sharedPreferences.getString("dishstatus16","");
        dish11status.setText(dish16stts);
        String dish17stts = sharedPreferences.getString("dishstatus17","");
        dish11status.setText(dish17stts);
        String dish18stts = sharedPreferences.getString("dishstatus18","");
        dish11status.setText(dish18stts);
        String dish19stts = sharedPreferences.getString("dishstatus19","");
        dish11status.setText(dish19stts);
        String dish20stts = sharedPreferences.getString("dishstatus20","");
        dish11status.setText(dish20stts);


        if (dish1stts.equals("enable"))
        {
            dish1_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish1_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));

        }if (dish1stts.equals("disable"))
        {
            dish1_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish1_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }

        if (dish2stts.equals("enable"))
        {
            dish2_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish2_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));

        }if (dish2stts.equals("disable"))
        {
            dish2_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish2_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish3stts.equals("enable"))
        {
            dish3_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish3_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));

        }if (dish3stts.equals("disable"))
        {
            dish3_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish3_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish4stts.equals("enable"))
        {
            dish4_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish4_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));

        }if (dish4stts.equals("disable"))
        {
            dish4_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish4_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }

        if (dish5stts.equals("enable"))
        {
            dish5_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish5_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));

        }if (dish5stts.equals("disable"))
        {
            dish5_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish5_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish6stts.equals("enable"))
        {
            dish6_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish6_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish6stts.equals("disable"))
        {
            dish6_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish6_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish7stts.equals("enable"))
        {
            dish7_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish7_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish7stts.equals("disable"))
        {
            dish7_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish7_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish8stts.equals("enable"))
        {
            dish8_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish8_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish8stts.equals("disable"))
        {
            dish8_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish9_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish9stts.equals("enable"))
        {
            dish9_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish9_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish9stts.equals("disable"))
        {
            dish9_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish9_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish10stts.equals("enable"))
        {
            dish10_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish10_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish10stts.equals("disable"))
        {
            dish10_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish10_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish11stts.equals("enable"))
        {
            dish11_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish11_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish11stts.equals("disable"))
        {
            dish11_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish11_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish12stts.equals("enable"))
        {
            dish12_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish12_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish12stts.equals("disable"))
        {
            dish12_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish12_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish13stts.equals("enable"))
        {
            dish13_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish13_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish13stts.equals("disable"))
        {
            dish13_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish13_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish14stts.equals("enable"))
        {
            dish14_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish14_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish14stts.equals("disable"))
        {
            dish14_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish14_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish15stts.equals("enable"))
        {
            dish15_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish15_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish15stts.equals("disable"))
        {
            dish15_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish15_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish16stts.equals("enable"))
        {
            dish16_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish16_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish16stts.equals("disable"))
        {
            dish16_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish16_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish17stts.equals("enable"))
        {
            dish17_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish17_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish17stts.equals("disable"))
        {
            dish17_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish17_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish18stts.equals("enable"))
        {
            dish18_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish18_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish18stts.equals("disable"))
        {
            dish18_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish18_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish19stts.equals("enable"))
        {
            dish19_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish19_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish19stts.equals("disable"))
        {
            dish19_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish19_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish20stts.equals("enable"))
        {
            dish20_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish20_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish20stts.equals("disable"))
        {
            dish20_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish20_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }





        dish1_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish1status.setText("enable");
                dish1_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish1_disable.setBackgroundColor(Color.parseColor("#708090"));

            }
        });

        dish1_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish1status.setText("disable");
                dish1_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish1_enable.setBackgroundColor(Color.parseColor("#708090"));



            }
        });



        dish2_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish2status.setText("enable");
                dish2_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish2_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish2_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish2status.setText("disable");
                dish2_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish2_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });


        dish3_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish3status.setText("enable");
                dish3_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish3_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish3_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish3status.setText("disable");
                dish3_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish3_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });


        dish4_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish4status.setText("enable");
                dish4_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish4_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish4_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish4status.setText("disable");
                dish4_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish4_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish5_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish5status.setText("enable");
                dish5_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish5_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish5_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish5status.setText("disable");
                dish5_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish5_enable.setBackgroundColor(Color.parseColor("#708090"));
            }

        });
        dish6_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish6status.setText("enable");
                dish6_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish6_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish6_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish6status.setText("disable");
                dish6_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish6_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish7_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish7status.setText("enable");
                dish7_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish7_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish7_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish7status.setText("disable");
                dish7_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish7_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish8_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish8status.setText("enable");
                dish8_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish8_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish8_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish8status.setText("disable");
                dish8_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish8_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish9_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish9status.setText("enable");
                dish9_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish9_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish9_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish9status.setText("disable");
                dish9_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish9_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish10_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish10status.setText("enable");
                dish10_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish10_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish10_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish10status.setText("disable");
                dish10_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish10_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });
        dish11_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish11status.setText("enable");
                dish11_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish11_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish11_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish11status.setText("disable");
                dish11_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish11_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish12_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish12status.setText("enable");
                dish12_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish12_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish12_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish12status.setText("disable");
                dish12_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish12_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });
        dish13_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish13status.setText("enable");
                dish13_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish13_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish13_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish13status.setText("disable");
                dish13_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish13_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });
        dish14_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish14status.setText("enable");
                dish14_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish14_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish14_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish14status.setText("disable");
                dish14_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish14_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });
        dish15_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish15status.setText("enable");
                dish15_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish15_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish15_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish15status.setText("disable");
                dish15_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish15_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });
        dish16_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish16status.setText("enable");
                dish16_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish16_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish16_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish16status.setText("disable");
                dish16_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish16_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish17_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish17status.setText("enable");
                dish17_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish17_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish17_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish17status.setText("disable");
                dish17_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish17_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish18_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish18status.setText("enable");
                dish18_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish18_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish18_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish18status.setText("disable");
                dish18_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish18_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish19_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish19status.setText("enable");
                dish19_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish19_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish19_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish19status.setText("disable");
                dish19_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish19_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish20_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish20status.setText("enable");
                dish20_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish20_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish20_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish20status.setText("disable");
                dish20_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish20_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });








        free.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                value.setText("free");
                free.setVisibility(View.GONE);
                paid.setVisibility(View.VISIBLE);

            }
        });

        paid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                value.setText("paid");
                paid.setVisibility(View.GONE);
                free.setVisibility(View.VISIBLE);

            }
        });
        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();


                editor.putString("phone", mobile_no.getText().toString().trim());
                editor.putString("merchant",merchant_data.getText().toString().trim());

                //editor.putString("password",password.getText().toString().trim());
                editor.putString("dish1rate",dish1_rate.getText().toString().trim());
                editor.putString("dish2rate",dish2_rate.getText().toString().trim());
                editor.putString("dish3rate",dish3_rate.getText().toString().trim());
                editor.putString("dish4rate",dish4_rate.getText().toString().trim());
                editor.putString("dish5rate",dish5_rate.getText().toString().trim());
                editor.putString("dish6rate",dish6_rate.getText().toString().trim());
                editor.putString("dish7rate",dish7_rate.getText().toString().trim());
                editor.putString("dish8rate",dish8_rate.getText().toString().trim());
                editor.putString("dish9rate",dish9_rate.getText().toString().trim());
                editor.putString("dish10rate",dish10_rate.getText().toString().trim());
                editor.putString("dish11rate",dish11_rate.getText().toString().trim());
                editor.putString("dish12rate",dish12_rate.getText().toString().trim());
                editor.putString("dish13rate",dish13_rate.getText().toString().trim());
                editor.putString("dish14rate",dish14_rate.getText().toString().trim());
                editor.putString("dish15rate",dish15_rate.getText().toString().trim());
                editor.putString("dish16rate",dish16_rate.getText().toString().trim());
                editor.putString("dish17rate",dish17_rate.getText().toString().trim());
                editor.putString("dish18rate",dish18_rate.getText().toString().trim());
                editor.putString("dish19rate",dish19_rate.getText().toString().trim());
                editor.putString("dish20rate",dish20_rate.getText().toString().trim());


                //Dish name
                editor.putString("dish1",dish1.getText().toString().trim());
                editor.putString("dish2",dish2.getText().toString().trim());
                editor.putString("dish3",dish3.getText().toString().trim());
                editor.putString("dish4",dish4.getText().toString().trim());
                editor.putString("dish5",dish5.getText().toString().trim());
                editor.putString("dish6",dish6.getText().toString().trim());
                editor.putString("dish7",dish7.getText().toString().trim());
                editor.putString("dish8",dish8.getText().toString().trim());
                editor.putString("dish9",dish9.getText().toString().trim());
                editor.putString("dish10",dish10.getText().toString().trim());
                editor.putString("dish11",dish11.getText().toString().trim());
                editor.putString("dish12",dish12.getText().toString().trim());
                editor.putString("dish13",dish13.getText().toString().trim());
                editor.putString("dish14",dish14.getText().toString().trim());
                editor.putString("dish15",dish15.getText().toString().trim());
                editor.putString("dish16",dish16.getText().toString().trim());
                editor.putString("dish17",dish17.getText().toString().trim());
                editor.putString("dish18",dish18.getText().toString().trim());
                editor.putString("dish19",dish19.getText().toString().trim());
                editor.putString("dish20",dish20.getText().toString().trim());
                //Dish status
                editor.putString("dishstatus1",dish1status.getText().toString().trim());
                editor.putString("dishstatus2",dish2status.getText().toString().trim());
                editor.putString("dishstatus3",dish3status.getText().toString().trim());
                editor.putString("dishstatus4",dish4status.getText().toString().trim());
                editor.putString("dishstatus5",dish5status.getText().toString().trim());
                editor.putString("dishstatus6",dish6status.getText().toString().trim());
                editor.putString("dishstatus7",dish7status.getText().toString().trim());
                editor.putString("dishstatus8",dish8status.getText().toString().trim());
                editor.putString("dishstatus9",dish9status.getText().toString().trim());
                editor.putString("dishstatus10",dish10status.getText().toString().trim());
                editor.putString("dishstatus11",dish11status.getText().toString().trim());
                editor.putString("dishstatus12",dish12status.getText().toString().trim());
                editor.putString("dishstatus13",dish13status.getText().toString().trim());
                editor.putString("dishstatus14",dish14status.getText().toString().trim());
                editor.putString("dishstatus15",dish15status.getText().toString().trim());
                editor.putString("dishstatus16",dish16status.getText().toString().trim());
                editor.putString("dishstatus17",dish17status.getText().toString().trim());
                editor.putString("dishstatus18",dish18status.getText().toString().trim());
                editor.putString("dishstatus19",dish19status.getText().toString().trim());
                editor.putString("dishstatus20",dish20status.getText().toString().trim());

                editor.putString("valuee",value.getText().toString().trim());

                editor.apply();
                Toast.makeText(getApplicationContext(),"Saved Successfully",Toast.LENGTH_SHORT).show();
            }
        });

    }
    public static Admin getInstance() {
        return instance;
    }
    public void showSSIDDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter Wi-Fi Credentials");

        // Inflate the custom dialog layout
        View dialogView = LayoutInflater.from(this).inflate(R.layout.ssid_pass_popup, null);
        builder.setView(dialogView);

        // Get references to the input fields
        EditText ssidInput = dialogView.findViewById(R.id.ssid_input);
        EditText passwordInput = dialogView.findViewById(R.id.password_input);
        Button connectButton = dialogView.findViewById(R.id.pair1);

        showSSIDDialog = builder.create();
        //showSSIDDialog.setCancelable(false); // Disable touching outside to dismiss

        // Set the button click listener
        connectButton.setOnClickListener(v -> {
            String ssid = ssidInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();

            Log.d("showSSIDDialog", "SSID: " + ssid + ", Password: " + password); // Log input values

            if (ssid.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "SSID and Password cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            // Send SSID and Password to the server
            sendSSIDAndPasswordToServer(ssid, password);
        });

        // Show the dialog
        showSSIDDialog.show();
    }
    @Override
    public void onBackPressed() {
        if (showSSIDDialog != null && showSSIDDialog.isShowing()) {
            showSSIDDialog.dismiss(); // Dismiss the dialog when back button is pressed
        } else {
            super.onBackPressed(); // Otherwise, proceed with the default back action
        }
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {  // Handle back arrow click
            if (showSSIDDialog != null && showSSIDDialog.isShowing()) {
                showSSIDDialog.dismiss(); // Dismiss the dialog when back arrow is pressed
            } else {
                super.onBackPressed(); // Proceed with the default back action
            }
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    public void sendSSIDAndPasswordToServer(final String ssid, final String password) {
        ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Processing...");
        progressDialog.setCancelable(false);
        progressDialog.show();

        ExecutorService executorService = Executors.newSingleThreadExecutor();

        executorService.execute(() -> {
            String result = null;
            try {
                // Check if SSID or password is empty
                if (ssid == null || ssid.isEmpty() || password == null || password.isEmpty()) {
                    result = "SSID or Password is empty!";
                    throw new IllegalArgumentException(result);
                }

                // Ensure that SSID and password are properly URL encoded
                String encodedSSID = URLEncoder.encode(ssid, "UTF-8");
                String encodedPassword = URLEncoder.encode(password, "UTF-8");

                Log.d("sendSSIDAndPassword", "Encoded SSID: " + encodedSSID);
                Log.d("sendSSIDAndPassword", "Encoded Password: " + encodedPassword);

                String serverip = "10.42.0.1:5000";
                String endpoint = "/config";

                String urlString = "http://" + serverip + endpoint
                        + "?ssid=" + encodedSSID
                        + "&password=" + encodedPassword;

                Log.d("sendSSIDAndPassword", "URL: " + urlString);

                // Open a connection to the server
                URL url = new URL(urlString);
                HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();
                urlConnection.setRequestMethod("GET");

                // Set timeouts
                urlConnection.setConnectTimeout(60000); // Increased timeout for connection
                urlConnection.setReadTimeout(60000);    // Increased timeout for reading

                int responseCode = urlConnection.getResponseCode();
                Log.d("sendSSIDAndPassword", "Response Code: " + responseCode);

                if (responseCode == HttpURLConnection.HTTP_OK) {
                    BufferedReader in = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));
                    StringBuilder response = new StringBuilder();
                    String inputLine;
                    while ((inputLine = in.readLine()) != null) {
                        response.append(inputLine);
                    }
                    in.close();

                    result = response.toString();
                } else {
                    result = "Error: Server returned response code " + responseCode;
                }

            } catch (Exception e) {
                e.printStackTrace();
                result = "Error sending SSID and Password: " + e.getMessage();
            }

            final String finalResult = result;

            runOnUiThread(() -> {
                progressDialog.dismiss();
                Log.d("sendSSIDAndPassword", "Server Response: " + finalResult);

                // Check if the response contains "B2" (success)
                if (finalResult.contains("B2")) {
                    // Set the flag in SharedPreferences to indicate successful connection
                    SharedPreferences sharedPreferences = getSharedPreferences("poo2", MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putBoolean("connection_successful", true);  // Set the flag
                    editor.apply();

                    // Show connected dialog
                    showConnectedDialog();
                } else {
                    // Handle other responses (e.g., show retry dialog)
                    showRetryDialog();
                }
            });
        });
    }
    public void saveConnectionStatus(boolean isB2Received) {
        SharedPreferences sharedPreferences = getSharedPreferences("connectionPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("connection_successful", isB2Received);
        editor.apply();
    }
    public void showConnectedDialog() {
        // Ensure showRetryDialog is not null and is showing before dismissing
        if (showRetryDialog != null && showRetryDialog.isShowing()) {
            showRetryDialog.dismiss(); // Dismiss only if it's not null and showing
        }

        // Ensure showSSIDDialog is not null and is showing before dismissing
        if (showSSIDDialog != null && showSSIDDialog.isShowing()) {
            showSSIDDialog.dismiss();
        }

        // Inflate the custom dialog layout
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.connect, null);
        builder.setView(dialogView);

        // Create the dialog
        AlertDialog connect = builder.create();
        connect.setCancelable(true);

        // Show the dialog
        connect.show();

        // Automatically dismiss the dialog after 2 seconds
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (connect.isShowing()) {
                connect.dismiss();
            }
        }, 2000); // 2000 milliseconds = 2 seconds
    }

    public void showRetryDialog() {
        // Dismiss the SSID dialog if it's currently showing
        if (showSSIDDialog != null && showSSIDDialog.isShowing()) {
            showSSIDDialog.dismiss();
        }

        // Inflate the custom layout (retrypopup.xml)
        View dialogView = getLayoutInflater().inflate(R.layout.retrypopup, null);

        // Create the dialog using the custom layout
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);

        // Find the Retry button and set the onClickListener
        Button retryButton = dialogView.findViewById(R.id.Retry);
        retryButton.setOnClickListener(v -> {
            // Retry the connection by reopening SSID dialog
            showSSIDDialog();
        });

        // Create and show the dialog
        AlertDialog retryDialog = builder.create();
        retryDialog.setCancelable(false);  // Prevent dismissal by tapping outside the dialog
        retryDialog.show();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        View v = getCurrentFocus();

        if (v != null && (ev.getAction() == MotionEvent.ACTION_UP || ev.getAction() == MotionEvent.ACTION_MOVE) &&
                v instanceof EditText &&
                !v.getClass().getName().startsWith("android.webkit.")) {
            int[] sourceCoordinates = new int[2];
            v.getLocationOnScreen(sourceCoordinates);
            float x = ev.getRawX() + v.getLeft() - sourceCoordinates[0];
            float y = ev.getRawY() + v.getTop() - sourceCoordinates[1];

            if (x < v.getLeft() || x > v.getRight() || y < v.getTop() || y > v.getBottom()) {
                hideKeyboard(Admin.this);
            }

        }
        return super.dispatchTouchEvent(ev);
    }

    private void hideKeyboard(Activity activity) {
        findViewById(android.R.id.content).clearFocus();
        if (activity != null && activity.getWindow() != null) {
            activity.getWindow().getDecorView();
            InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.hideSoftInputFromWindow(activity.getWindow().getDecorView().getWindowToken(), 0);
            }
        }
    }


    private void stockdialog() {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE); // before
        dialog.setContentView(R.layout.stockr);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setCancelable(true);

        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(dialog.getWindow().getAttributes());
        lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
        lp.height = WindowManager.LayoutParams.WRAP_CONTENT;

        Button button = dialog.findViewById(R.id.savestock);
        EditText stock1 = dialog.findViewById(R.id.dish1stock);
        EditText stock2 = dialog.findViewById(R.id.dish2stock);
        EditText stock3 = dialog.findViewById(R.id.dish3stock);
        EditText stock4 = dialog.findViewById(R.id.dish4stock);
        EditText stock5 = dialog.findViewById(R.id.dish5stock);
        EditText stock6 = dialog.findViewById(R.id.dish6stock);
        EditText stock7 = dialog.findViewById(R.id.dish7stock);
        EditText stock8 = dialog.findViewById(R.id.dish8stock);
        EditText stock9 = dialog.findViewById(R.id.dish9stock);
        EditText stock10 = dialog.findViewById(R.id.dish10stock);
        EditText stock11 = dialog.findViewById(R.id.dish11stock);
        EditText stock12 = dialog.findViewById(R.id.dish12stock);
        EditText stock13 = dialog.findViewById(R.id.dish13stock);
        EditText stock14 = dialog.findViewById(R.id.dish14stock);
        EditText stock15 = dialog.findViewById(R.id.dish15stock);
        EditText stock16 = dialog.findViewById(R.id.dish16stock);
        EditText stock17 = dialog.findViewById(R.id.dish17stock);
        EditText stock18 = dialog.findViewById(R.id.dish18stock);
        EditText stock19 = dialog.findViewById(R.id.dish19stock);
        EditText stock20 = dialog.findViewById(R.id.dish20stock);

        TextView stock1name = dialog.findViewById(R.id.dish1stockname);
        TextView stock2name = dialog.findViewById(R.id.dish2stockname);
        TextView stock3name = dialog.findViewById(R.id.dish3stockname);
        TextView stock4name = dialog.findViewById(R.id.dish4stockname);
        TextView stock5name = dialog.findViewById(R.id.dish5stockname);
        TextView stock6name = dialog.findViewById(R.id.dish6stockname);
        TextView stock7name = dialog.findViewById(R.id.dish7stockname);
        TextView stock8name = dialog.findViewById(R.id.dish8stockname);
        TextView stock9name = dialog.findViewById(R.id.dish9stockname);
        TextView stock10name = dialog.findViewById(R.id.dish10stockname);
        TextView stock11name = dialog.findViewById(R.id.dish11stockname);
        TextView stock12name = dialog.findViewById(R.id.dish12stockname);
        TextView stock13name = dialog.findViewById(R.id.dish13stockname);
        TextView stock14name = dialog.findViewById(R.id.dish14stockname);
        TextView stock15name = dialog.findViewById(R.id.dish15stockname);
        TextView stock16name = dialog.findViewById(R.id.dish16stockname);
        TextView stock17name = dialog.findViewById(R.id.dish17stockname);
        TextView stock18name = dialog.findViewById(R.id.dish18stockname);
        TextView stock19name = dialog.findViewById(R.id.dish19stockname);
        TextView stock20name = dialog.findViewById(R.id.dish20stockname);



        SharedPreferences sharedPreferences = getSharedPreferences("jc", MODE_PRIVATE);
        //owner info
        String dishstock1 = sharedPreferences.getString("stock1", "");
        stock1.setText(dishstock1);
        String dishstock2 = sharedPreferences.getString("stock2", "");
        stock2.setText(dishstock2);
        String dishstock3 = sharedPreferences.getString("stock3", "");
        stock3.setText(dishstock3);
        String dishstock4 = sharedPreferences.getString("stock4", "");
        stock4.setText(dishstock4);
        String dishstock5 = sharedPreferences.getString("stock5", "");
        stock5.setText(dishstock5);
        String dishstock6 = sharedPreferences.getString("stock6", "");
        stock6.setText(dishstock6);
        String dishstock7 = sharedPreferences.getString("stock7", "");
        stock7.setText(dishstock7);
        String dishstock8 = sharedPreferences.getString("stock8", "");
        stock8.setText(dishstock8);
        String dishstock9 = sharedPreferences.getString("stock9", "");
        stock9.setText(dishstock9);
        String dishstock10 = sharedPreferences.getString("stock10", "");
        stock10.setText(dishstock10);
        String dishstock11 = sharedPreferences.getString("stock11", "");
        stock11.setText(dishstock11);

        String dishstock12 = sharedPreferences.getString("stock12", "");
        stock12.setText(dishstock12);

        String dishstock13 = sharedPreferences.getString("stock13", "");
        stock13.setText(dishstock13);

        String dishstock14 = sharedPreferences.getString("stock14", "");
        stock14.setText(dishstock14);

        String dishstock15 = sharedPreferences.getString("stock15", "");
        stock15.setText(dishstock15);

        String dishstock16 = sharedPreferences.getString("stock16", "");
        stock16.setText(dishstock16);

        String dishstock17 = sharedPreferences.getString("stock17", "");
        stock17.setText(dishstock17);

        String dishstock18 = sharedPreferences.getString("stock18", "");
        stock18.setText(dishstock18);

        String dishstock19 = sharedPreferences.getString("stock19", "");
        stock19.setText(dishstock19);

        String dishstock20 = sharedPreferences.getString("stock20", "");
        stock20.setText(dishstock20);



        stock1name.setText(dish1name);
        stock2name.setText(dish2name);
        stock3name.setText(dish3name);
        stock4name.setText(dish4name);
        stock5name.setText(dish5name);
        stock6name.setText(dish6name);
        stock7name.setText(dish7name);
        stock8name.setText(dish8name);
        stock9name.setText(dish9name);
        stock10name.setText(dish10name);
        stock11name.setText(dish11name);
        stock12name.setText(dish12name);
        stock13name.setText(dish13name);
        stock14name.setText(dish14name);
        stock15name.setText(dish15name);
        stock16name.setText(dish16name);
        stock17name.setText(dish17name);
        stock18name.setText(dish18name);
        stock19name.setText(dish19name);
        stock20name.setText(dish20name);



        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                SharedPreferences sharedPreferences = getSharedPreferences("jc", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();

                //owner info.
                editor.putString("stock1", stock1.getText().toString().trim());
                editor.putString("stock2", stock2.getText().toString().trim());
                editor.putString("stock3",stock3.getText().toString().trim());
                editor.putString("stock4",stock4.getText().toString().trim());
                editor.putString("stock5",stock5.getText().toString().trim());
                editor.putString("stock6",stock6.getText().toString().trim());
                editor.putString("stock7",stock7.getText().toString().trim());
                editor.putString("stock8",stock8.getText().toString().trim());
                editor.putString("stock9",stock9.getText().toString().trim());
                editor.putString("stock10",stock10.getText().toString().trim());
                editor.putString("stock11", stock11.getText().toString().trim());
                editor.putString("stock12", stock12.getText().toString().trim());
                editor.putString("stock13", stock13.getText().toString().trim());
                editor.putString("stock14", stock14.getText().toString().trim());
                editor.putString("stock15", stock15.getText().toString().trim());
                editor.putString("stock16", stock16.getText().toString().trim());
                editor.putString("stock17", stock17.getText().toString().trim());
                editor.putString("stock18", stock18.getText().toString().trim());
                editor.putString("stock19", stock19.getText().toString().trim());
                editor.putString("stock20", stock20.getText().toString().trim());

                Toast.makeText(getApplicationContext(),"Stock Saved Successfully",Toast.LENGTH_SHORT).show();
                editor.apply();
                dialog.dismiss();

            }
        });
        if(!((Activity) context).isFinishing())
        {
            //show dialog
            dialog.show();
        }

    }

    private void init(){
        merchant_data = findViewById(R.id.editmid);
        mobile_no = findViewById(R.id.editno);
        home = findViewById(R.id.home);
        stock=findViewById(R.id.stock);
        dish1 = findViewById(R.id.admin_optn1_name);
        dish2 = findViewById(R.id.admin_optn2_name);
        dish3 = findViewById(R.id.admin_optn3_name);
        dish4 = findViewById(R.id.admin_optn4_name);
        dish5 = findViewById(R.id.admin_optn5_name);
        dish6 = findViewById(R.id.admin_optn6_name);
        dish7 = findViewById(R.id.admin_optn7_name);
        dish8 = findViewById(R.id.admin_optn8_name);
        dish9 = findViewById(R.id.admin_optn9_name);
        dish10 = findViewById(R.id.admin_optn10_name);
        dish11 = findViewById(R.id.admin_optn11_name);
        dish12 = findViewById(R.id.admin_optn12_name);
        dish13 = findViewById(R.id.admin_optn13_name);
        dish14 = findViewById(R.id.admin_optn14_name);
        dish15 = findViewById(R.id.admin_optn15_name);
        dish16 = findViewById(R.id.admin_optn16_name);
        dish17 = findViewById(R.id.admin_optn17_name);
        dish18 = findViewById(R.id.admin_optn18_name);
        dish19 = findViewById(R.id.admin_optn19_name);
        dish20 = findViewById(R.id.admin_optn20_name);

        dish1_rate = findViewById(R.id.admin_optn1_rate);
        dish2_rate = findViewById(R.id.admin_optn2_rate);
        dish3_rate = findViewById(R.id.admin_optn3_rate);
        dish4_rate = findViewById(R.id.admin_optn4_rate);
        dish5_rate = findViewById(R.id.admin_optn5_rate);
        dish6_rate = findViewById(R.id.admin_optn6_rate);
        dish7_rate = findViewById(R.id.admin_optn7_rate);
        dish8_rate = findViewById(R.id.admin_optn8_rate);
        dish9_rate = findViewById(R.id.admin_optn9_rate);
        dish10_rate = findViewById(R.id.admin_optn10_rate);
        dish11_rate = findViewById(R.id.admin_optn11_rate);
        dish12_rate = findViewById(R.id.admin_optn12_rate);
        dish13_rate = findViewById(R.id.admin_optn13_rate);
        dish14_rate = findViewById(R.id.admin_optn14_rate);
        dish15_rate = findViewById(R.id.admin_optn15_rate);
        dish16_rate = findViewById(R.id.admin_optn16_rate);
        dish17_rate = findViewById(R.id.admin_optn17_rate);
        dish18_rate = findViewById(R.id.admin_optn18_rate);
        dish19_rate = findViewById(R.id.admin_optn19_rate);
        dish20_rate = findViewById(R.id.admin_optn20_rate);

        dish1status = findViewById(R.id.optn1_status);
        dish2status = findViewById(R.id.optn2_status);
        dish3status = findViewById(R.id.optn3_status);
        dish4status = findViewById(R.id.optn4_status);
        dish5status = findViewById(R.id.optn5_status);
        dish6status = findViewById(R.id.optn6_status);
        dish7status = findViewById(R.id.optn7_status);
        dish8status = findViewById(R.id.optn8_status);
        dish9status = findViewById(R.id.optn9_status);
        dish10status = findViewById(R.id.optn10_status);
        dish11status = findViewById(R.id.optn11_status);
        dish12status = findViewById(R.id.optn12_status);
        dish13status = findViewById(R.id.optn13_status);
        dish14status = findViewById(R.id.optn14_status);
        dish15status = findViewById(R.id.optn15_status);
        dish16status = findViewById(R.id.optn16_status);
        dish17status = findViewById(R.id.optn17_status);
        dish18status = findViewById(R.id.optn18_status);
        dish19status = findViewById(R.id.optn19_status);
        dish20status = findViewById(R.id.optn20_status);

        dish1_enable = findViewById(R.id.dish1_enable);
        dish1_disable = findViewById(R.id.dish1_disable);
        dish2_enable = findViewById(R.id.dish2_enable);
        dish2_disable = findViewById(R.id.dish2_disable);
        dish3_enable = findViewById(R.id.dish3_enable);
        dish3_disable = findViewById(R.id.dish3_disable);
        dish4_enable = findViewById(R.id.dish4_enable);
        dish4_disable = findViewById(R.id.dish4_disable);
        dish5_enable = findViewById(R.id.dish5_enable);
        dish5_disable = findViewById(R.id.dish5_disable);
        dish6_enable = findViewById(R.id.dish6_enable);
        dish6_disable = findViewById(R.id.dish6_disable);
        dish7_enable = findViewById(R.id.dish7_enable);
        dish7_disable = findViewById(R.id.dish7_disable);
        dish8_enable = findViewById(R.id.dish8_enable);
        dish8_disable = findViewById(R.id.dish8_disable);
        dish9_enable = findViewById(R.id.dish9_enable);
        dish9_disable = findViewById(R.id.dish9_disable);
        dish10_enable = findViewById(R.id.dish10_enable);
        dish10_disable = findViewById(R.id.dish10_disable);
        dish11_enable = findViewById(R.id.dish11_enable);
        dish11_disable = findViewById(R.id.dish11_disable);
        dish12_enable = findViewById(R.id.dish12_enable);
        dish12_disable = findViewById(R.id.dish12_disable);
        dish13_enable = findViewById(R.id.dish13_enable);
        dish13_disable = findViewById(R.id.dish13_disable);
        dish14_enable = findViewById(R.id.dish14_enable);
        dish14_disable = findViewById(R.id.dish14_disable);
        dish15_enable = findViewById(R.id.dish15_enable);
        dish15_disable = findViewById(R.id.dish15_disable);
        dish16_enable = findViewById(R.id.dish16_enable);
        dish16_disable = findViewById(R.id.dish16_disable);
        dish17_enable = findViewById(R.id.dish17_enable);
        dish17_disable = findViewById(R.id.dish17_disable);
        dish18_enable = findViewById(R.id.dish18_enable);
        dish18_disable = findViewById(R.id.dish18_disable);
        dish19_enable = findViewById(R.id.dish19_enable);
        dish19_disable = findViewById(R.id.dish19_disable);
        dish20_enable = findViewById(R.id.dish20_enable);
        dish20_disable = findViewById(R.id.dish20_disable);

        save = findViewById(R.id.save);
        ID1=findViewById(R.id.sr1);
        ID2=findViewById(R.id.sr2);
        ID3=findViewById(R.id.sr3);
        ID4=findViewById(R.id.sr4);
        ID5=findViewById(R.id.sr5);
        ID6=findViewById(R.id.sr6);
        ID7=findViewById(R.id.sr7);
        ID8=findViewById(R.id.sr8);
        ID9=findViewById(R.id.sr9);
        ID10=findViewById(R.id.sr10);
        ID11=findViewById(R.id.sr11);
        ID12=findViewById(R.id.sr12);
        ID13=findViewById(R.id.sr13);
        ID14=findViewById(R.id.sr14);
        ID15=findViewById(R.id.sr15);
        ID16=findViewById(R.id.sr16);
        ID17=findViewById(R.id.sr17);
        ID18=findViewById(R.id.sr18);
        ID19=findViewById(R.id.sr19);
        ID20=findViewById(R.id.sr20);

        free = findViewById(R.id.free);
        paid = findViewById(R.id.paid);
        value = findViewById(R.id.value);
    }
}