package com.example.IC;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Menu extends AppCompatActivity {

    TextView menu_dish1, menu_dish2,  menu_dish3, menu_dish4, menu_dish5,menu_dish6,menu_dish7,menu_dish8,menu_dish9,menu_dish10,menu_dish11,menu_dish12,menu_dish13,menu_dish14,menu_dish15,menu_dish16,menu_dish17,menu_dish18,menu_dish19,menu_dish20,
            menu_dish1_rate, menu_dish2_rate,  menu_dish3_rate, menu_dish4_rate,menu_dish5_rate,  menu_dish6_rate,menu_dish7_rate,menu_dish8_rate,menu_dish9_rate,menu_dish10_rate,menu_dish11_rate,menu_dish12_rate,menu_dish13_rate,menu_dish14_rate,menu_dish15_rate,menu_dish16_rate,menu_dish17_rate,menu_dish18_rate,menu_dish19_rate,menu_dish20_rate,
            dish1_quant, dish2_quant, dish3_quant, dish4_quant,dish5_quant, dish6_quant,dish7_quant,dish8_quant,dish9_quant,dish10_quant,dish11_quant,dish12_quant,dish13_quant,dish14_quant,dish15_quant,dish16_quant,dish17_quant,dish18_quant,dish19_quant,dish20_quant, menu_total;
    Button   dish1_addbtn, dish2_addbtn, dish3_addbtn,dish4_addbtn,dish5_addbtn,dish6_addbtn,dish7_addbtn,dish8_addbtn,dish9_addbtn,dish10_addbtn,
            dish11_addbtn,dish12_addbtn,dish13_addbtn,dish14_addbtn,dish15_addbtn,dish16_addbtn,dish17_addbtn,dish18_addbtn,dish19_addbtn,dish20_addbtn, dish1_miunsbtn,dish2_miunsbtn,dish3_miunsbtn, dish4_miunsbtn,dish5_miunsbtn,dish6_miunsbtn,dish7_miunsbtn,dish8_miunsbtn,dish9_miunsbtn,dish10_miunsbtn,dish11_miunsbtn,dish12_miunsbtn,dish13_miunsbtn,dish14_miunsbtn,dish15_miunsbtn,
    dish16_miunsbtn,dish17_miunsbtn,dish18_miunsbtn,dish19_miunsbtn,dish20_miunsbtn;
    public static ArrayList<Orderitem> arrayList=new ArrayList();
    List<Orderitem> orderItems = new ArrayList<>();
    TextView home,save;
    Animation blink;
    TextView dish1quantity,dish2quantity,dish3quantity,dish4quantity,dish5quantity,dish6quantity,dish7quantity,dish8quantity,dish9quantity,dish10quantity
            ,dish1stock,dish2stock,dish3stock,dish4stock,dish5stock,dish6stock,dish7stock,dish8stock,dish9stock,dish10stock,dish11stock,dish12stock,dish13stock,dish14stock,dish15stock,dish16stock,dish17stock,dish18stock,dish19stock,dish20stock;
    ImageView img1,img2,img3,img4,img5,img6,img7,img8,img9,img10,img11,img12,img13,img14,img15,img16,img17,img18,img19,img20;
    String dish1stts,dish2stts,dish3stts,dish4stts,dish5stts,dish6stts,dish7stts,dish8stts,dish9stts,dish10stts,dish11stts,dish12stts,dish13stts,dish14stts,dish15stts,dish16stts,dish17stts,dish18stts,dish19stts,dish20stts;
    LinearLayout  menu_linear1, menu_linear2, menu_linear3, menu_linear4, menu_linear5,menu_linear6,menu_linear7,menu_linear8,menu_linear9,menu_linear10,menu_linear11,menu_linear12,menu_linear13,menu_linear14,menu_linear15,menu_linear16,menu_linear17,menu_linear18,menu_linear19,menu_linear20,
            linear1,linear2,linear3,linear4,linear5,linear6,linear7,linear8,linear9,linear10,linear11,linear12,linear13,linear14,linear15,linear16,linear17,linear18,linear19,linear20;
    int count1 = 0, count2 = 0, count3 = 0, count4 = 0, count5 = 0,count6 = 0,count7=0,count8=0,count9=0,count10=0,count11=0,count12=0,count13=0,count14=0,count15=0,count16=0,count17=0,count18=0,count19=0,count20=0;
    double cart;
    double dish1_total, dish2_total, dish3_total, dish4_total, dish5_total, dish6_total,dish7_total,dish8_total,dish9_total,dish10_total,dish11_total,dish12_total,dish13_total,dish14_total,dish15_total,dish16_total,dish17_total,dish18_total,dish19_total,dish20_total;

    String dish1rate,dish2rate,dish3rate,dish4rate,dish5rate,dish6rate,dish7rate,dish8rate,dish9rate,dish10rate,
            dish11rate,dish12rate,dish13rate,dish14rate,dish15rate,dish16rate,dish17rate,dish18rate,dish19rate,dish20rate,quant1,quant2,quant3,quant4,quant5,quant6,quant7,quant8,quant9,quant10;
    String  dish_1,dish_2,dish_3,dish_4,dish_5,dish_6,dish_7,dish_8,dish_9,dish_10,dish_11,dish_12,dish_13,dish_14,dish_15,dish_16,dish_17,dish_18,dish_19,dish_20;
    MediaPlayer mMediaPlayer;
    Context context;
    String dishstock1,dishstock2,dishstock3,dishstock4,dishstock5,dishstock6,dishstock7,dishstock8,dishstock9,dishstock10,dishstock11,dishstock12,dishstock13,dishstock14,dishstock15,dishstock16,dishstock17,dishstock18,dishstock19,dishstock20;
    int dishstock1new,dishstock2new,dishstock3new,dishstock4new,dishstock5new,dishstock6new,dishstock7new,dishstock8new,dishstock9new,dishstock10new,dishstock11new,dishstock12new,dishstock13new,dishstock14new,dishstock15new,dishstock16new,dishstock17new,dishstock18new,dishstock19new,dishstock20new;
    SharedPreferences sharedPreferencesnew;
    public static HashMap<String, String> hasordecode = new HashMap<>();
    public static HashMap<String, Integer> hasordecodelist = new HashMap<>();
    public static HashMap<String, Integer> hasordecodeliststock = new HashMap<>();
    private HorizontalScrollView horizontalScrollView;
    private LinearLayout menuContainer;
    private ImageView arrowLeft, arrowRight;
    private int totalMenuItems = 10;  // Total menu items
    private int visibleItemsCount = 5; // Items visible at a time
    private int currentStartIndex = 0; // Current position of the first visible item
    int menuItemWidth = 230; // Example value; adjust based on your layout


    String mailid, password;
    IdleCountDownTimer idleCountDownTimer;
    int i=0;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void manageNetworkConnections(Boolean isEthernet) {
        Log.d("Network", "inside the Managing network connections");
        // Get the connectivity manager
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (isEthernet){
            // Check if Ethernet is available
            NetworkRequest ethernetRequest = new NetworkRequest.Builder()
                    .addTransportType(NetworkCapabilities.TRANSPORT_ETHERNET)
                    .build();

            connectivityManager.requestNetwork(ethernetRequest, new ConnectivityManager.NetworkCallback() {
                @Override
                public void onAvailable(Network network) {
                    Log.d("Network", "Ethernet is available");

                    // Bind Ethernet network only if it's not bound already
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        Network activeNetwork = connectivityManager.getBoundNetworkForProcess();
                        if (activeNetwork != null) {
                            Log.d("Network", "Releasing currently bound network before binding Ethernet");
                            connectivityManager.bindProcessToNetwork(null); // Unbind the current network
                        }
                    }
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        connectivityManager.bindProcessToNetwork(network); // Bind Ethernet
                        Log.d("network Log:"," Ethernet Succesfully Bind");
                    }
                    Log.d("Network", "Bound to Ethernet");
                }

                @Override
                public void onUnavailable() {
                    Log.d("Network", "Ethernet is unavailable");
                }
            });

        }
        else {
            // Check if Wi-Fi is available
            NetworkRequest wifiRequest = new NetworkRequest.Builder()
                    .addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
                    .build();

            connectivityManager.requestNetwork(wifiRequest, new ConnectivityManager.NetworkCallback() {
                @Override
                public void onAvailable(Network network) {
                    Log.d("Network", "Wi-Fi is available");

                    // Check if Ethernet is bound and unbind it if necessary
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        Network activeNetwork = connectivityManager.getBoundNetworkForProcess();
                        if (activeNetwork != null) {
                            Log.d("Network", "Releasing currently bound network before binding Wi-Fi");
                            connectivityManager.bindProcessToNetwork(null); // Unbind the current network
                        }
                    }
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        connectivityManager.bindProcessToNetwork(network); // Bind Wi-Fi
                        Log.d("network Log:","wifi Succesfully Bind");
                    }
                    Log.d("Network", "Bound to Wi-Fi");
                }

                @Override
                public void onUnavailable() {
                    Log.d("Network", "Wi-Fi is unavailable");
                }
            });

        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_menu);
        if (getSupportActionBar()!=null){
            getSupportActionBar().hide();
        }
        overridePendingTransition(R.anim.enter_activity, R.anim.exit_activity);
        idleCountDownTimer = new IdleCountDownTimer(30000, 30000);
        idleCountDownTimer.start();
        context=this;
        init();


        hasordecode.clear();
        hasordecodelist.clear();
        hasordecodeliststock.clear();
        blink = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.anim_blink);
        try {
            mMediaPlayer = new MediaPlayer();
            mMediaPlayer = MediaPlayer.create(this, R.raw.selectmenu);
            mMediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mMediaPlayer.setLooping(false);
            mMediaPlayer.start();
        }catch (Exception e){}


        sharedPreferencesnew = getSharedPreferences("jc", MODE_PRIVATE);
        //owner info
        try {
            dishstock1 = sharedPreferencesnew.getString("stock1","");
            dish1stock.setText("Qty" + ": "  + dishstock1);
        }catch (Exception e){}
        try {
            dishstock2 = sharedPreferencesnew.getString("stock2","");
            dish2stock.setText("Stock Qty" + ": "  + dishstock2);
        }catch (Exception e){}
        try {
            dishstock3 = sharedPreferencesnew.getString("stock3","");
            dish3stock.setText("Stock Qty" + ": "  + dishstock3);
        }catch (Exception e){}


        try {
            dishstock4 = sharedPreferencesnew.getString("stock4","");
            dish4stock.setText("Stock Qty" + ": "  + dishstock4);
        }catch (Exception e){}
        try {
            dishstock5 = sharedPreferencesnew.getString("stock5","");
            dish5stock.setText("Stock Qty" + ": "  + dishstock5);
        }catch (Exception e){}
        try {
            dishstock5 = sharedPreferencesnew.getString("stock5","");
            dish5stock.setText("Qty" + ": "  + dishstock5);
        }catch (Exception e){}
        try {
            dishstock6 = sharedPreferencesnew.getString("stock6","");
            dish6stock.setText("Qty" + ": "  + dishstock6);
        }catch (Exception e){}
        try {
            dishstock7 = sharedPreferencesnew.getString("stock7","");
            dish7stock.setText("Qty" + ": "  + dishstock7);
        }catch (Exception e){}
        try {
            dishstock8 = sharedPreferencesnew.getString("stock8","");
            dish8stock.setText("Qty" + ": "  + dishstock8);
        }catch (Exception e){}
        try {
            dishstock9 = sharedPreferencesnew.getString("stock9","");
            dish9stock.setText("Qty" + ": "  + dishstock9);
        }catch (Exception e){}
        try {
            dishstock10 = sharedPreferencesnew.getString("stock10","");
            dish10stock.setText("Qty" + ": "  + dishstock10);
        }catch (Exception e){}
        try {
            dishstock11 = sharedPreferencesnew.getString("stock11","");
            dish11stock.setText("Qty" + ": "  + dishstock11);
        }catch (Exception e){}
        try {
            dishstock12 = sharedPreferencesnew.getString("stock12","");
            dish12stock.setText("Qty" + ": "  + dishstock12);
        }catch (Exception e){}
        try {
            dishstock13 = sharedPreferencesnew.getString("stock13", "");
            dish13stock.setText("Qty" + ": " + dishstock13);
        } catch (Exception e) {}

        try {
            dishstock14 = sharedPreferencesnew.getString("stock14", "");
            dish14stock.setText("Qty" + ": " + dishstock14);
        } catch (Exception e) {}

        try {
            dishstock15 = sharedPreferencesnew.getString("stock15", "");
            dish15stock.setText("Qty" + ": " + dishstock15);
        } catch (Exception e) {}

        try {
            dishstock16 = sharedPreferencesnew.getString("stock16", "");
            dish16stock.setText("Qty" + ": " + dishstock16);
        } catch (Exception e) {}

        try {
            dishstock17 = sharedPreferencesnew.getString("stock17", "");
            dish17stock.setText("Qty" + ": " + dishstock17);
        } catch (Exception e) {}

        try {
            dishstock18 = sharedPreferencesnew.getString("stock18", "");
            dish18stock.setText("Qty" + ": " + dishstock18);
        } catch (Exception e) {}

        try {
            dishstock19 = sharedPreferencesnew.getString("stock19", "");
            dish19stock.setText("Qty" + ": " + dishstock19);
        } catch (Exception e) {}

        try {
            dishstock20 = sharedPreferencesnew.getString("stock20", "");
            dish20stock.setText("Qty" + ": " + dishstock20);
        } catch (Exception e) {}




        try {
            dishstock1new= Integer.parseInt(dishstock1);
            dishstock2new= Integer.parseInt(dishstock2);
            dishstock3new= Integer.parseInt(dishstock3);
            dishstock4new= Integer.parseInt(dishstock4);
            dishstock5new= Integer.parseInt(dishstock5);
            dishstock6new= Integer.parseInt(dishstock6);
            dishstock7new= Integer.parseInt(dishstock7);
            dishstock8new= Integer.parseInt(dishstock8);
            dishstock9new= Integer.parseInt(dishstock9);
            dishstock10new= Integer.parseInt(dishstock10);
            dishstock11new = Integer.parseInt(dishstock11);
            dishstock12new = Integer.parseInt(dishstock12);
            dishstock13new = Integer.parseInt(dishstock13);
            dishstock14new = Integer.parseInt(dishstock14);
            dishstock15new = Integer.parseInt(dishstock15);
            dishstock16new = Integer.parseInt(dishstock16);
            dishstock17new = Integer.parseInt(dishstock17);
            dishstock18new = Integer.parseInt(dishstock18);
            dishstock19new = Integer.parseInt(dishstock19);
            dishstock20new = Integer.parseInt(dishstock20);


        }catch (Exception e){}
        // Dish 1
        if (dishstock1new <= 0) {
            img1.setImageResource(R.drawable.outofstock);
            img1.setEnabled(false);
            img1.clearAnimation();
            linear1.setVisibility(View.INVISIBLE);
        } else {
            img1.setImageResource(R.drawable.icmenu1);
            img1.setEnabled(true);
            linear1.setVisibility(View.VISIBLE);
        }

// Dish 2
        if (dishstock2new <= 0) {
            img2.setImageResource(R.drawable.outofstock);
            img2.setEnabled(false);
            img2.clearAnimation();
            linear2.setVisibility(View.INVISIBLE);
        } else {
            img2.setImageResource(R.drawable.icmenu2);
            img2.setEnabled(true);
            linear2.setVisibility(View.VISIBLE);
        }

// Dish 3
        if (dishstock3new <= 0) {
            img3.setImageResource(R.drawable.outofstock);
            img3.setEnabled(false);
            img3.clearAnimation();
            linear3.setVisibility(View.INVISIBLE);
        } else {
            img3.setImageResource(R.drawable.icmenu3);
            img3.setEnabled(true);
            linear3.setVisibility(View.VISIBLE);
        }

// Dish 4
        if (dishstock4new <= 0) {
            img4.setImageResource(R.drawable.outofstock);
            img4.setEnabled(false);
            img4.clearAnimation();
            linear4.setVisibility(View.INVISIBLE);
        } else {
            img4.setImageResource(R.drawable.icmenu4);
            img4.setEnabled(true);
            linear4.setVisibility(View.VISIBLE);
        }

// Dish 5
        if (dishstock5new <= 0) {
            img5.setImageResource(R.drawable.outofstock);
            img5.setEnabled(false);
            img5.clearAnimation();
            linear5.setVisibility(View.INVISIBLE);
        } else {
            img5.setImageResource(R.drawable.icmenu5);
            img5.setEnabled(true);
            linear5.setVisibility(View.VISIBLE);
        }

// Dish 6
        if (dishstock6new <= 0) {
            img6.setImageResource(R.drawable.outofstock);
            img6.setEnabled(false);
            img6.clearAnimation();
            linear6.setVisibility(View.INVISIBLE);
        } else {
            img6.setImageResource(R.drawable.icmenu6);
            img6.setEnabled(true);
            linear6.setVisibility(View.VISIBLE);
        }

// Dish 7
        if (dishstock7new <= 0) {
            img7.setImageResource(R.drawable.outofstock);
            img7.setEnabled(false);
            img7.clearAnimation();
            linear7.setVisibility(View.INVISIBLE);
        } else {
            img7.setImageResource(R.drawable.icmenu7);
            img7.setEnabled(true);
            linear7.setVisibility(View.VISIBLE);
        }

// Dish 8
        if (dishstock8new <= 0) {
            img8.setImageResource(R.drawable.outofstock);
            img8.setEnabled(false);
            img8.clearAnimation();
            linear8.setVisibility(View.INVISIBLE);
        } else {
            img8.setImageResource(R.drawable.icmenu8);
            img8.setEnabled(true);
            linear8.setVisibility(View.VISIBLE);
        }

// Dish 9
        if (dishstock9new <= 0) {
            img9.setImageResource(R.drawable.outofstock);
            img9.setEnabled(false);
            img9.clearAnimation();
            linear9.setVisibility(View.INVISIBLE);
        } else {
            img9.setImageResource(R.drawable.icmenu9);
            img9.setEnabled(true);
            linear9.setVisibility(View.VISIBLE);
        }

// Dish 10
        if (dishstock10new <= 0) {
            img10.setImageResource(R.drawable.outofstock);
            img10.setEnabled(false);
            img10.clearAnimation();
            linear10.setVisibility(View.INVISIBLE);
        } else {
            img10.setImageResource(R.drawable.icmenu10);
            img10.setEnabled(true);
            linear10.setVisibility(View.VISIBLE);
        }
        if (dishstock11new <= 0) {
            img11.setImageResource(R.drawable.outofstock);
            img11.setEnabled(false);
            img11.clearAnimation();
            linear11.setVisibility(View.INVISIBLE);
        } else {
            img11.setImageResource(R.drawable.icmenu11);
            img11.setEnabled(true);
            linear11.setVisibility(View.VISIBLE);
        }

        if (dishstock12new <= 0) {
            img12.setImageResource(R.drawable.outofstock);
            img12.setEnabled(false);
            img12.clearAnimation();
            linear12.setVisibility(View.INVISIBLE);
        } else {
            img12.setImageResource(R.drawable.icmenu12);
            img12.setEnabled(true);
            linear12.setVisibility(View.VISIBLE);
        }

        if (dishstock13new <= 0) {
            img13.setImageResource(R.drawable.outofstock);
            img13.setEnabled(false);
            img13.clearAnimation();
            linear13.setVisibility(View.INVISIBLE);
        } else {
            img13.setImageResource(R.drawable.icmenu13);
            img13.setEnabled(true);
            linear13.setVisibility(View.VISIBLE);
        }

        if (dishstock14new <= 0) {
            img14.setImageResource(R.drawable.outofstock);
            img14.setEnabled(false);
            img14.clearAnimation();
            linear14.setVisibility(View.INVISIBLE);
        } else {
            img14.setImageResource(R.drawable.icmenu14);
            img14.setEnabled(true);
            linear14.setVisibility(View.VISIBLE);
        }

        if (dishstock15new <= 0) {
            img15.setImageResource(R.drawable.outofstock);
            img15.setEnabled(false);
            img15.clearAnimation();
            linear15.setVisibility(View.INVISIBLE);
        } else {
            img15.setImageResource(R.drawable.icmenu15);
            img15.setEnabled(true);
            linear15.setVisibility(View.VISIBLE);
        }

        if (dishstock16new <= 0) {
            img16.setImageResource(R.drawable.outofstock);
            img16.setEnabled(false);
            img16.clearAnimation();
            linear16.setVisibility(View.INVISIBLE);
        } else {
            img16.setImageResource(R.drawable.icmenu16);
            img16.setEnabled(true);
            linear16.setVisibility(View.VISIBLE);
        }

        if (dishstock17new <= 0) {
            img17.setImageResource(R.drawable.outofstock);
            img17.setEnabled(false);
            img17.clearAnimation();
            linear17.setVisibility(View.INVISIBLE);
        } else {
            img17.setImageResource(R.drawable.icmenu1);
            img17.setEnabled(true);
            linear17.setVisibility(View.VISIBLE);
        }

        if (dishstock18new <= 0) {
            img18.setImageResource(R.drawable.outofstock);
            img18.setEnabled(false);
            img18.clearAnimation();
            linear18.setVisibility(View.INVISIBLE);
        } else {
            img18.setImageResource(R.drawable.icmenu1);
            img18.setEnabled(true);
            linear18.setVisibility(View.VISIBLE);
        }

        if (dishstock19new <= 0) {
            img19.setImageResource(R.drawable.outofstock);
            img19.setEnabled(false);
            img19.clearAnimation();
            linear19.setVisibility(View.INVISIBLE);
        } else {
            img19.setImageResource(R.drawable.icmenu1);
            img19.setEnabled(true);
            linear19.setVisibility(View.VISIBLE);
        }

        if (dishstock20new <= 0) {
            img20.setImageResource(R.drawable.outofstock);
            img20.setEnabled(false);
            img20.clearAnimation();
            linear20.setVisibility(View.INVISIBLE);
        } else {
            img20.setImageResource(R.drawable.icmenu1);
            img20.setEnabled(true);
            linear20.setVisibility(View.VISIBLE);
        }



        arrowLeft = findViewById(R.id.arrowLeft);  // Reference to the left arrow (arrow1)
        arrowRight = findViewById(R.id.arrowRight); // Reference to the right arrow (arrow2)




        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
        password = sharedPreferences.getString("password", "");
        //dish rate
        dish1rate = sharedPreferences.getString("dish1rate", "");
        menu_dish1_rate.setText("Rs " + dish1rate+".00");
        dish2rate = sharedPreferences.getString("dish2rate", "");
        menu_dish2_rate.setText("Rs " + dish2rate+".00");
        dish3rate = sharedPreferences.getString("dish3rate", "");
        menu_dish3_rate.setText("Rs " + dish3rate+".00");
        dish4rate = sharedPreferences.getString("dish4rate", "");
        menu_dish4_rate.setText("Rs " + dish4rate+".00");
        dish5rate = sharedPreferences.getString("dish5rate", "");
        menu_dish5_rate.setText("Rs " + dish5rate+".00");
        dish6rate = sharedPreferences.getString("dish6rate", "");
        menu_dish6_rate.setText("Rs " + dish6rate+".00");
        dish7rate = sharedPreferences.getString("dish7rate", "");
        menu_dish7_rate.setText("Rs " + dish7rate+".00");
        dish8rate = sharedPreferences.getString("dish8rate", "");
        menu_dish8_rate.setText("Rs " + dish8rate+".00");
        dish9rate = sharedPreferences.getString("dish9rate", "");
        menu_dish9_rate.setText("Rs " + dish9rate+".00");
        dish10rate = sharedPreferences.getString("dish10rate", "");
        menu_dish10_rate.setText("Rs " + dish10rate+".00");
        dish11rate = sharedPreferences.getString("dish11rate", "");
        menu_dish11_rate.setText("Rs " + dish11rate + ".00");
        dish12rate = sharedPreferences.getString("dish12rate", "");
        menu_dish12_rate.setText("Rs " + dish12rate + ".00");
        dish13rate = sharedPreferences.getString("dish13rate", "");
        menu_dish13_rate.setText("Rs " + dish13rate + ".00");
        dish14rate = sharedPreferences.getString("dish14rate", "");
        menu_dish14_rate.setText("Rs " + dish14rate + ".00");
        dish15rate = sharedPreferences.getString("dish15rate", "");
        menu_dish15_rate.setText("Rs " + dish15rate + ".00");
        dish16rate = sharedPreferences.getString("dish16rate", "");
        menu_dish16_rate.setText("Rs " + dish16rate + ".00");
        dish17rate = sharedPreferences.getString("dish17rate", "");
        menu_dish17_rate.setText("Rs " + dish17rate + ".00");
        dish18rate = sharedPreferences.getString("dish18rate", "");
        menu_dish18_rate.setText("Rs " + dish18rate + ".00");
        dish19rate = sharedPreferences.getString("dish19rate", "");
        menu_dish19_rate.setText("Rs " + dish19rate + ".00");
        dish20rate = sharedPreferences.getString("dish20rate", "");
        menu_dish20_rate.setText("Rs " + dish20rate + ".00");


        //Dish Name

        dish_1 = sharedPreferences.getString("dish1", "");
        menu_dish1.setText(dish_1);
        dish_2 = sharedPreferences.getString("dish2", "");
        menu_dish2.setText(dish_2);
        dish_3 = sharedPreferences.getString("dish3", "");
        menu_dish3.setText(dish_3);
        dish_4 = sharedPreferences.getString("dish4", "");
        menu_dish4.setText(dish_4);
        dish_5 = sharedPreferences.getString("dish5", "");
        menu_dish5.setText(dish_5);
        dish_6 = sharedPreferences.getString("dish6", "");
        menu_dish6.setText(dish_6);
        dish_7 = sharedPreferences.getString("dish7", "");
        menu_dish7.setText(dish_7);
        dish_8 = sharedPreferences.getString("dish8", "");
        menu_dish8.setText(dish_8);
        dish_9 = sharedPreferences.getString("dish9", "");
        menu_dish9.setText(dish_9);
        dish_10 = sharedPreferences.getString("dish10", "");
        menu_dish10.setText(dish_10);
        dish_11 = sharedPreferences.getString("dish11", "");
        menu_dish11.setText(dish_11);
        dish_12 = sharedPreferences.getString("dish12", "");
        menu_dish12.setText(dish_12);
        dish_13 = sharedPreferences.getString("dish13", "");
        menu_dish13.setText(dish_13);
        dish_14 = sharedPreferences.getString("dish14", "");
        menu_dish14.setText(dish_14);
        dish_15 = sharedPreferences.getString("dish15", "");
        menu_dish15.setText(dish_15);
        dish_16 = sharedPreferences.getString("dish16", "");
        menu_dish16.setText(dish_16);
        dish_17 = sharedPreferences.getString("dish17", "");
        menu_dish17.setText(dish_17);
        dish_18 = sharedPreferences.getString("dish18", "");
        menu_dish18.setText(dish_18);
        dish_19 = sharedPreferences.getString("dish19", "");
        menu_dish19.setText(dish_19);
        dish_20 = sharedPreferences.getString("dish20", "");
        menu_dish20.setText(dish_20);


        //dish status

        dish1stts = sharedPreferences.getString("dishstatus1", "");
        dish2stts = sharedPreferences.getString("dishstatus2", "");
        dish3stts = sharedPreferences.getString("dishstatus3", "");
        dish4stts = sharedPreferences.getString("dishstatus4", "");
        dish5stts = sharedPreferences.getString("dishstatus5", "");
        dish6stts = sharedPreferences.getString("dishstatus6", "");
        dish7stts = sharedPreferences.getString("dishstatus7", "");
        dish8stts = sharedPreferences.getString("dishstatus8", "");
        dish9stts = sharedPreferences.getString("dishstatus9", "");
        dish10stts = sharedPreferences.getString("dishstatus10", "");
        dish11stts = sharedPreferences.getString("dishstatus11", "");
        dish12stts = sharedPreferences.getString("dishstatus12", "");
        dish13stts = sharedPreferences.getString("dishstatus13", "");
        dish14stts = sharedPreferences.getString("dishstatus14", "");
        dish15stts = sharedPreferences.getString("dishstatus15", "");
        dish16stts = sharedPreferences.getString("dishstatus16", "");
        dish17stts = sharedPreferences.getString("dishstatus17", "");
        dish18stts = sharedPreferences.getString("dishstatus18", "");
        dish19stts = sharedPreferences.getString("dishstatus19", "");
        dish20stts = sharedPreferences.getString("dishstatus20", "");


        if (dish1stts.contains("disable")) {
            menu_linear1.setVisibility(View.GONE);
        }
        if (dish2stts.contains("disable")) {
            menu_linear2.setVisibility(View.GONE);
        }
        if (dish3stts.contains("disable")) {
            menu_linear3.setVisibility(View.GONE);
        }
        if (dish4stts.contains("disable")) {
            menu_linear4.setVisibility(View.GONE);
        }
        if (dish5stts.contains("disable")) {
            menu_linear5.setVisibility(View.GONE);
        }
        if (dish6stts.contains("disable")) {
            menu_linear6.setVisibility(View.GONE);
        }
        if (dish7stts.contains("disable")) {
            menu_linear7.setVisibility(View.GONE);
        }
        if (dish8stts.contains("disable")) {
            menu_linear8.setVisibility(View.GONE);
        }
        if (dish9stts.contains("disable")) {
            menu_linear9.setVisibility(View.GONE);

        }
        if (dish10stts.contains("disable")) {
            menu_linear10.setVisibility(View.GONE);
        }
        if (dish11stts.contains("disable")) {
            menu_linear11.setVisibility(View.GONE);
        }

        if (dish12stts.contains("disable")) {
            menu_linear12.setVisibility(View.GONE);
        }

        if (dish13stts.contains("disable")) {
            menu_linear13.setVisibility(View.GONE);
        }

        if (dish14stts.contains("disable")) {
            menu_linear14.setVisibility(View.GONE);
        }

        if (dish15stts.contains("disable")) {
            menu_linear15.setVisibility(View.GONE);
        }

        if (dish16stts.contains("disable")) {
            menu_linear16.setVisibility(View.GONE);
        }

        if (dish17stts.contains("disable")) {
            menu_linear17.setVisibility(View.GONE);
        }

        if (dish18stts.contains("disable")) {
            menu_linear18.setVisibility(View.GONE);
        }

        if (dish19stts.contains("disable")) {
            menu_linear19.setVisibility(View.GONE);
        }

        if (dish20stts.contains("disable")) {
            menu_linear20.setVisibility(View.GONE);
        }


        // Dish 1 TextWatcher
        // Assuming dishstock1new, dishstock2new, ... hold the available stock for each dish

        dish1_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    // Get quantity from the user input for dish 1
                    double quantity = Double.parseDouble(dish1_quant.getText().toString());

                    // Fetch the dish name from SharedPreferences (this is dynamic)

                    dish_1 = sharedPreferences.getString("dish1", "");
                    menu_dish1.setText(dish_1);

                    // Update dish1 total (price * quantity)
                    dish1_total = quantity * Double.parseDouble(dish1rate);

                    // Create a JSONObject to store dish name, quantity, and total price
                    JSONObject dish1Details = new JSONObject();
                    dish1Details.put("name", dish_1);  // Use the fetched dish name
                    dish1Details.put("quantity", quantity);
                    dish1Details.put("rate", dish1rate);
                    dish1Details.put("total", dish1_total);

                    // Optionally, store this data in a larger JSONObject or any variable
                    JSONObject menuDetailsJson = new JSONObject();
                    menuDetailsJson.put("dish1", dish1Details);

                    // Log the details to see in the Logcat
                    Log.d("Dish1Details", dish1Details.toString());  // This will log dish1 details every time the quantity changes

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(),
                            "Please ensure the quantity is valid.",
                            Toast.LENGTH_SHORT).show();
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Calculate total of all dishes after the text is changed
                double total1 = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total1));
            }
        });



// Dish 2 TextWatcher
        dish2_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    // Get quantity from user input for dish 2
                    double quantity = Double.parseDouble(dish2_quant.getText().toString());

                    // Update dish2 total (price * quantity)
                    dish2_total = quantity * Double.parseDouble(dish2rate);

                    // Update cart total based on available stock
                    double cartTotal = 0;
                    cartTotal += (quantity <= dishstock1new) ? Double.parseDouble(dish1_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock2new) ? Double.parseDouble(dish2_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock3new) ? Double.parseDouble(dish3_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock4new) ? Double.parseDouble(dish4_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock5new) ? Double.parseDouble(dish5_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock6new) ? Double.parseDouble(dish6_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock7new) ? Double.parseDouble(dish7_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock8new) ? Double.parseDouble(dish8_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock9new) ? Double.parseDouble(dish9_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock10new) ? Double.parseDouble(dish10_quant.getText().toString()) : 0;

                    // Disable or enable buttons based on stock and cart total
                    if (quantity >= dishstock2new) {
                        dish2_addbtn.setEnabled(false);  // Disable add button if stock is exceeded
                    } else {
                        dish2_addbtn.setEnabled(true);   // Enable add button if stock is available
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(),
                            "Please ensure product Name and Price are added in the admin screen.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Update the total after text change
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });

// Dish 3 TextWatcher
        dish3_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    // Get quantity from user input for dish 3
                    double quantity = Double.parseDouble(dish3_quant.getText().toString());

                    // Update dish3 total (price * quantity)
                    dish3_total = quantity * Double.parseDouble(dish3rate);

                    // Update cart total based on available stock
                    double cartTotal = 0;
                    cartTotal += (quantity <= dishstock1new) ? Double.parseDouble(dish1_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock2new) ? Double.parseDouble(dish2_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock3new) ? Double.parseDouble(dish3_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock4new) ? Double.parseDouble(dish4_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock5new) ? Double.parseDouble(dish5_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock6new) ? Double.parseDouble(dish6_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock7new) ? Double.parseDouble(dish7_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock8new) ? Double.parseDouble(dish8_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock9new) ? Double.parseDouble(dish9_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock10new) ? Double.parseDouble(dish10_quant.getText().toString()) : 0;

                    // Disable or enable buttons based on stock and cart total
                    if (quantity >= dishstock3new) {
                        dish3_addbtn.setEnabled(false);  // Disable add button if stock is exceeded
                    } else {
                        dish3_addbtn.setEnabled(true);   // Enable add button if stock is available
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(),
                            "Please ensure product Name and Price are added in the admin screen.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Update the total after text change
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });


// Dish 4 TextWatcher
        dish4_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    // Get quantity from user input for dish 4
                    double quantity = Double.parseDouble(dish4_quant.getText().toString());

                    // Update dish4 total (price * quantity)
                    dish4_total = quantity * Double.parseDouble(dish4rate);

                    // Update cart total based on available stock
                    double cartTotal = 0;
                    cartTotal += (quantity <= dishstock1new) ? Double.parseDouble(dish1_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock2new) ? Double.parseDouble(dish2_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock3new) ? Double.parseDouble(dish3_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock4new) ? Double.parseDouble(dish4_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock5new) ? Double.parseDouble(dish5_quant.getText().toString()) : 0;

                    // Disable or enable buttons based on stock and cart total
                    if (quantity >= dishstock4new) {
                        dish4_addbtn.setEnabled(false);  // Disable add button if stock is exceeded
                    } else {
                        dish4_addbtn.setEnabled(true);   // Enable add button if stock is available
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(),
                            "Please ensure product Name and Price are added in the admin screen.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Update the total after text change
                double total =dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });

// Dish 5 TextWatcher
        dish5_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    // Get quantity from user input for dish 5
                    double quantity = Double.parseDouble(dish5_quant.getText().toString());

                    // Update dish5 total (price * quantity)
                    dish5_total = quantity * Double.parseDouble(dish5rate);

                    // Update cart total based on available stock
                    double cartTotal = 0;
                    cartTotal += (quantity <= dishstock1new) ? Double.parseDouble(dish1_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock2new) ? Double.parseDouble(dish2_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock3new) ? Double.parseDouble(dish3_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock4new) ? Double.parseDouble(dish4_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock5new) ? Double.parseDouble(dish5_quant.getText().toString()) : 0;

                    // Disable or enable buttons based on stock and cart total
                    if (quantity >= dishstock5new) {
                        dish5_addbtn.setEnabled(false);  // Disable add button if stock is exceeded
                    } else {
                        dish5_addbtn.setEnabled(true);   // Enable add button if stock is available
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(),
                            "Please ensure product Name and Price are added in the admin screen.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Update the total after text change
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });


        dish6_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    // Get quantity from user input for dish 6
                    double quantity = Double.parseDouble(dish6_quant.getText().toString());

                    // Update dish6 total (price * quantity)
                    dish6_total = quantity * Double.parseDouble(dish6rate);

                    // Update cart total based on available stock
                    double cartTotal = 0;
                    cartTotal += (quantity <= dishstock1new) ? Double.parseDouble(dish1_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock2new) ? Double.parseDouble(dish2_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock3new) ? Double.parseDouble(dish3_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock4new) ? Double.parseDouble(dish4_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock5new) ? Double.parseDouble(dish5_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock6new) ? Double.parseDouble(dish6_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock7new) ? Double.parseDouble(dish7_quant.getText().toString()) : 0;

                    cartTotal += (quantity <= dishstock8new) ? Double.parseDouble(dish8_quant.getText().toString()) : 0;

                    cartTotal += (quantity <= dishstock9new) ? Double.parseDouble(dish9_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock10new) ? Double.parseDouble(dish10_quant.getText().toString()) : 0;


                    // Disable or enable buttons based on stock and cart total
                    if (quantity >= dishstock6new) {
                        dish6_addbtn.setEnabled(false);  // Disable add button if stock is exceeded
                    } else {
                        dish6_addbtn.setEnabled(true);   // Enable add button if stock is available
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(),
                            "Please ensure product Name and Price are added in the admin screen.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Update the total after text change
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });

        dish7_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    // Get quantity from user input for dish 7
                    double quantity = Double.parseDouble(dish7_quant.getText().toString());

                    // Update dish7 total (price * quantity)
                    dish7_total = quantity * Double.parseDouble(dish7rate);

                    // Update cart total based on available stock
                    double cartTotal = 0;
                    cartTotal += (quantity <= dishstock1new) ? Double.parseDouble(dish1_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock2new) ? Double.parseDouble(dish2_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock3new) ? Double.parseDouble(dish3_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock4new) ? Double.parseDouble(dish4_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock5new) ? Double.parseDouble(dish5_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock6new) ? Double.parseDouble(dish6_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock7new) ? Double.parseDouble(dish7_quant.getText().toString()) : 0;

                    // Disable or enable buttons based on stock and cart total
                    if (quantity >= dishstock7new) {
                        dish7_addbtn.setEnabled(false);  // Disable add button if stock is exceeded
                    } else {
                        dish7_addbtn.setEnabled(true);   // Enable add button if stock is available
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(),
                            "Please ensure product Name and Price are added in the admin screen.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Update the total after text change
                double total =dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });


        dish8_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    // Get quantity from user input for dish 8
                    double quantity = Double.parseDouble(dish8_quant.getText().toString());

                    // Update dish8 total (price * quantity)
                    dish8_total = quantity * Double.parseDouble(dish8rate);

                    // Update cart total based on available stock
                    double cartTotal = 0;
                    cartTotal += (quantity <= dishstock1new) ? Double.parseDouble(dish1_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock2new) ? Double.parseDouble(dish2_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock3new) ? Double.parseDouble(dish3_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock4new) ? Double.parseDouble(dish4_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock5new) ? Double.parseDouble(dish5_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock6new) ? Double.parseDouble(dish6_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock7new) ? Double.parseDouble(dish7_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock8new) ? Double.parseDouble(dish8_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock9new) ? Double.parseDouble(dish9_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock10new) ? Double.parseDouble(dish10_quant.getText().toString()) : 0;

                    // Disable or enable buttons based on stock and cart total
                    if (quantity >= dishstock8new) {
                        dish8_addbtn.setEnabled(false);  // Disable add button if stock is exceeded
                    } else {
                        dish8_addbtn.setEnabled(true);   // Enable add button if stock is available
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(),
                            "Please ensure product Name and Price are added in the admin screen.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Update the total after text change
                double total =dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });

        dish9_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    // Get quantity from user input for dish 9
                    double quantity = Double.parseDouble(dish9_quant.getText().toString());

                    // Update dish9 total (price * quantity)
                    dish9_total = quantity * Double.parseDouble(dish9rate);

                    // Update cart total based on available stock
                    double cartTotal = 0;
                    cartTotal += (quantity <= dishstock1new) ? Double.parseDouble(dish1_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock2new) ? Double.parseDouble(dish2_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock3new) ? Double.parseDouble(dish3_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock4new) ? Double.parseDouble(dish4_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock5new) ? Double.parseDouble(dish5_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock6new) ? Double.parseDouble(dish6_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock7new) ? Double.parseDouble(dish7_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock8new) ? Double.parseDouble(dish8_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock9new) ? Double.parseDouble(dish9_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock10new) ? Double.parseDouble(dish10_quant.getText().toString()) : 0;

                    // Disable or enable buttons based on stock and cart total
                    if (quantity >= dishstock9new) {
                        dish9_addbtn.setEnabled(false);  // Disable add button if stock is exceeded
                    } else {
                        dish9_addbtn.setEnabled(true);   // Enable add button if stock is available
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(),
                            "Please ensure product Name and Price are added in the admin screen.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Update the total after text change
                double total =dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });


        dish10_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    // Get quantity from user input for dish 10
                    double quantity = Double.parseDouble(dish10_quant.getText().toString());

                    // Update dish10 total (price * quantity)
                    dish10_total = quantity * Double.parseDouble(dish10rate);

                    // Update cart total based on available stock
                    double cartTotal = 0;
                    cartTotal += (quantity <= dishstock1new) ? Double.parseDouble(dish1_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock2new) ? Double.parseDouble(dish2_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock3new) ? Double.parseDouble(dish3_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock4new) ? Double.parseDouble(dish4_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock5new) ? Double.parseDouble(dish5_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock6new) ? Double.parseDouble(dish6_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock7new) ? Double.parseDouble(dish7_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock8new) ? Double.parseDouble(dish8_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock9new) ? Double.parseDouble(dish9_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock10new) ? Double.parseDouble(dish10_quant.getText().toString()) : 0;

                    // Disable or enable buttons based on stock and cart total
                    if (quantity >= dishstock10new) {
                        dish10_addbtn.setEnabled(false);  // Disable add button if stock is exceeded
                    } else {
                        dish10_addbtn.setEnabled(true);   // Enable add button if stock is available
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(),
                            "Please ensure product Name and Price are added in the admin screen.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Update the total after text change
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });

        dish11_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    String inputText = dish11_quant.getText().toString().trim();
                    if (inputText.isEmpty()) {
                        dish11_total = 0;
                        return;
                    }

                    double quantity = Double.parseDouble(inputText);
                    dish11_total = quantity * Double.parseDouble(dish11rate);

                    dish11_addbtn.setEnabled(quantity < dishstock11new);
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please ensure product Name and Price are added in the admin screen.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });
        dish12_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    String inputText = dish12_quant.getText().toString().trim();
                    if (inputText.isEmpty()) {
                        dish12_total = 0;
                        return;
                    }

                    double quantity = Double.parseDouble(inputText);
                    dish12_total = quantity * Double.parseDouble(dish12rate);

                    dish12_addbtn.setEnabled(quantity < dishstock12new);
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please ensure product Name and Price are added in the admin screen.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });

        dish13_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    String inputText = dish13_quant.getText().toString().trim();
                    if (inputText.isEmpty()) {
                        dish13_total = 0;
                        return;
                    }

                    double quantity = Double.parseDouble(inputText);
                    dish13_total = quantity * Double.parseDouble(dish13rate);

                    dish13_addbtn.setEnabled(quantity < dishstock13new);
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please ensure product Name and Price are added in the admin screen.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });

        dish14_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    String inputText = dish14_quant.getText().toString().trim();
                    if (inputText.isEmpty()) {
                        dish14_total = 0;
                        return;
                    }

                    double quantity = Double.parseDouble(inputText);
                    dish14_total = quantity * Double.parseDouble(dish14rate);

                    dish14_addbtn.setEnabled(quantity < dishstock14new);
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please ensure product Name and Price are added in the admin screen.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });

        dish15_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    String inputText = dish15_quant.getText().toString().trim();
                    if (inputText.isEmpty()) {
                        dish15_total = 0;
                        return;
                    }

                    double quantity = Double.parseDouble(inputText);
                    dish15_total = quantity * Double.parseDouble(dish15rate);

                    dish15_addbtn.setEnabled(quantity < dishstock15new);
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please ensure product Name and Price are added in the admin screen.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });

        dish16_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    String inputText = dish16_quant.getText().toString().trim();
                    if (inputText.isEmpty()) {
                        dish16_total = 0;
                        return;
                    }

                    double quantity = Double.parseDouble(inputText);
                    dish16_total = quantity * Double.parseDouble(dish16rate);

                    dish16_addbtn.setEnabled(quantity < dishstock16new);
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please ensure product Name and Price are added in the admin screen.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                double total =dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });
        dish17_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    String inputText = dish17_quant.getText().toString().trim();
                    if (inputText.isEmpty()) {
                        dish17_total = 0;
                        return;
                    }

                    double quantity = Double.parseDouble(inputText);
                    dish17_total = quantity * Double.parseDouble(dish17rate);

                    dish17_addbtn.setEnabled(quantity < dishstock17new);
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please ensure product Name and Price are added in the admin screen.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });

        dish18_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    String inputText = dish18_quant.getText().toString().trim();
                    if (inputText.isEmpty()) {
                        dish18_total = 0;
                        return;
                    }

                    double quantity = Double.parseDouble(inputText);
                    dish18_total = quantity * Double.parseDouble(dish18rate);

                    dish18_addbtn.setEnabled(quantity < dishstock18new);
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please ensure product Name and Price are added in the admin screen.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                double total =dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });

        dish19_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    String inputText = dish19_quant.getText().toString().trim();
                    if (inputText.isEmpty()) {
                        dish19_total = 0;
                        return;
                    }

                    double quantity = Double.parseDouble(inputText);
                    dish19_total = quantity * Double.parseDouble(dish19rate);

                    dish19_addbtn.setEnabled(quantity < dishstock19new);
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please ensure product Name and Price are added in the admin screen.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });

        dish20_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    String inputText = dish20_quant.getText().toString().trim();
                    if (inputText.isEmpty()) {
                        dish20_total = 0;
                        return;
                    }

                    double quantity = Double.parseDouble(inputText);
                    dish20_total = quantity * Double.parseDouble(dish20rate);

                    dish20_addbtn.setEnabled(quantity < dishstock20new);
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please ensure product Name and Price are added in the admin screen.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total+ dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total
                        + dish11_total+ dish12_total+ dish13_total+ dish14_total+ dish15_total+ dish16_total+ dish17_total+ dish18_total+ dish19_total+ dish20_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });


        img1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start animation for img1 and clear animations for other images
                img1.startAnimation(blink);
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count1 < dishstock1new) { // Ensure order does not exceed stock
                    count1++;
                    dish1display(count1);
                    hasordecodelist.put("1", count1);
                    hasordecodeliststock.put("1", count1);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock1new - count1 <= 0) {
                    img1.setImageResource(R.drawable.outofstock);
                    img1.setEnabled(false);
                } else {
                    img1.setImageResource(R.drawable.icmenu1);
                    img1.setEnabled(true);
                }
            }
        });

        img2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start animation for img2 and clear animations for other images
                img2.startAnimation(blink);
                img1.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count2 < dishstock2new) { // Ensure order does not exceed stock
                    count2++;
                    dish2display(count2);
                    hasordecodelist.put("2", count2);
                    hasordecodeliststock.put("2", count2);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock2new - count2 <= 0) {
                    img2.setImageResource(R.drawable.outofstock);
                    img2.setEnabled(false);
                } else {
                    img2.setImageResource(R.drawable.icmenu2); // Replace with actual image
                    img2.setEnabled(true);
                }
            }
        });

        img3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start animation for img3 and clear animations for other images
                img3.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count3 < dishstock3new) { // Ensure order does not exceed stock
                    count3++;
                    dish3display(count3);
                    hasordecodelist.put("3", count3);
                    hasordecodeliststock.put("3", count3);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock3new - count3 <= 0) {
                    img3.setImageResource(R.drawable.outofstock);
                    img3.setEnabled(false);
                } else {
                    img3.setImageResource(R.drawable.icmenu3); // Replace with actual image
                    img3.setEnabled(true);
                }
            }
        });

        img4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start animation for img4 and clear animations for other images
                img4.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count4 < dishstock4new) { // Ensure order does not exceed stock
                    count4++;

                    dish4display(count4);
                    hasordecodelist.put("4", count4);
                    hasordecodeliststock.put("4", count4);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock4new - count4 <= 0) {
                    img4.setImageResource(R.drawable.outofstock);
                    img4.setEnabled(false);
                } else {
                    img4.setImageResource(R.drawable.icmenu4); // Replace with actual image
                    img4.setEnabled(true);
                }
            }
        });

        img5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start animation for img5 and clear animations for other images
                img5.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                }

                // Increment count and update dish count display
                if (count5 < dishstock5new) {
                    count5++;
                    dish5display(count5);
                    hasordecodelist.put("5", count5);
                    hasordecodeliststock.put("5", count5);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock5new - count5 <= 0) {
                    img5.setImageResource(R.drawable.outofstock);
                    img5.setEnabled(false);
                } else {
                    img5.setImageResource(R.drawable.icmenu5); // Replace with actual image
                    img5.setEnabled(true);
                }
            }
        });

        img6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start animation for img6 and clear animations for other images
                img6.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();

                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }
                // Increment count and update dish count display
                if (count6 < dishstock6new) { // Ensure order does not exceed stock
                    count6++;
                    dish6display(count6);
                    hasordecodelist.put("6", count6);
                    hasordecodeliststock.put("6", count6);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock6new - count6 <= 0) {
                    img6.setImageResource(R.drawable.outofstock);
                    img6.setEnabled(false);
                } else {
                    img6.setImageResource(R.drawable.icmenu6); // Replace with actual image
                    img6.setEnabled(true);
                }
            }
        });

        img7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start animation for img7 and clear animations for other images
                img7.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();
                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count7 < dishstock7new) { // Ensure order does not exceed stock
                    count7++;
                    dish7display(count7);
                    hasordecodelist.put("7", count7);
                    hasordecodeliststock.put("7", count7);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock7new - count7 <= 0) {
                    img7.setImageResource(R.drawable.outofstock);
                    img7.setEnabled(false);
                } else {
                    img7.setImageResource(R.drawable.icmenu7); // Replace with actual image
                    img7.setEnabled(true);
                }
            }
        });

        img8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start animation for img8 and clear animations for other images
                img8.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count8 < dishstock8new) { // Ensure order does not exceed stock
                    count8++;
                    dish8display(count8);
                    hasordecodelist.put("8", count8);
                    hasordecodeliststock.put("8", count8);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock8new - count8 <= 0) {
                    img8.setImageResource(R.drawable.outofstock);
                    img8.setEnabled(false);
                } else {
                    img8.setImageResource(R.drawable.icmenu8); // Replace with actual image
                    img8.setEnabled(true);
                }
            }
        });

        img9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start animation for img9 and clear animations for other images
                img9.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count9 < dishstock9new) { // Ensure order does not exceed stock
                    count9++;
                    dish9display(count9);
                    hasordecodelist.put("9", count9);
                    hasordecodeliststock.put("9", count9);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock9new - count9 <= 0) {
                    img9.setImageResource(R.drawable.outofstock);
                    img9.setEnabled(false);
                } else {
                    img9.setImageResource(R.drawable.icmenu9); // Replace with actual image
                    img9.setEnabled(true);
                }
            }
        });

        img10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start animation for img10 and clear animations for other images
                img10.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count10 < dishstock10new) { // Ensure order does not exceed stock
                    count10++;
                    dish10display(count10);
                    hasordecodelist.put("10", count10);
                    hasordecodeliststock.put("10", count10);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock10new - count10 <= 0) {
                    img10.setImageResource(R.drawable.outofstock);
                    img10.setEnabled(false);
                } else {
                    img10.setImageResource(R.drawable.icmenu10); // Replace with actual image
                    img10.setEnabled(true);
                }
            }
        });
        img11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img11.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count11 < dishstock11new) {
                    count11++;
                    dish11display(count11);
                    hasordecodelist.put("11", count11);
                    hasordecodeliststock.put("11", count11);
                } else {
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                if (dishstock11new - count11 <= 0) {
                    img11.setImageResource(R.drawable.outofstock);
                    img11.setEnabled(false);
                } else {
                    img11.setImageResource(R.drawable.icmenu11);
                    img11.setEnabled(true);
                }
            }
        });

        img12.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img12.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();

                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count12 < dishstock12new) {
                    count12++;
                    dish12display(count12);
                    hasordecodelist.put("12", count12);
                    hasordecodeliststock.put("12", count12);
                } else {
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                if (dishstock12new - count12 <= 0) {
                    img12.setImageResource(R.drawable.outofstock);
                    img12.setEnabled(false);
                } else {
                    img12.setImageResource(R.drawable.icmenu12);
                    img12.setEnabled(true);
                }
            }
        });

// Repeat the same logic for img13 to img20

        img13.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img13.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();

                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count13 < dishstock13new) {
                    count13++;
                    dish13display(count13);
                    hasordecodelist.put("13", count13);
                    hasordecodeliststock.put("13", count13);
                } else {
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                if (dishstock13new - count13 <= 0) {
                    img13.setImageResource(R.drawable.outofstock);
                    img13.setEnabled(false);
                } else {
                    img13.setImageResource(R.drawable.icmenu13);
                    img13.setEnabled(true);
                }
            }
        });

        img14.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img14.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();

                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count14 < dishstock14new) {
                    count14++;
                    dish14display(count14);
                    hasordecodelist.put("14", count14);
                    hasordecodeliststock.put("14", count14);
                } else {
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                if (dishstock14new - count14 <= 0) {
                    img14.setImageResource(R.drawable.outofstock);
                    img14.setEnabled(false);
                } else {
                    img14.setImageResource(R.drawable.icmenu14);
                    img14.setEnabled(true);
                }
            }
        });
        img15.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img15.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();

                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count15 < dishstock15new) {
                    count15++;
                    dish15display(count15);
                    hasordecodelist.put("15", count15);
                    hasordecodeliststock.put("15", count15);
                } else {
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                if (dishstock15new - count15 <= 0) {
                    img15.setImageResource(R.drawable.outofstock);
                    img15.setEnabled(false);
                } else {
                    img15.setImageResource(R.drawable.icmenu15);
                    img15.setEnabled(true);
                }
            }
        });

        img16.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img16.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();

                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count16 < dishstock16new) {
                    count16++;
                    dish16display(count16);
                    hasordecodelist.put("16", count16);
                    hasordecodeliststock.put("16", count16);
                } else {
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                if (dishstock16new - count16 <= 0) {
                    img16.setImageResource(R.drawable.outofstock);
                    img16.setEnabled(false);
                } else {
                    img16.setImageResource(R.drawable.icmenu16);
                    img16.setEnabled(true);
                }
            }
        });

        img17.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img17.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();

                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count17 < dishstock17new) {
                    count17++;
                    dish17display(count17);
                    hasordecodelist.put("17", count17);
                    hasordecodeliststock.put("17", count17);
                } else {
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                if (dishstock17new - count17 <= 0) {
                    img17.setImageResource(R.drawable.outofstock);
                    img17.setEnabled(false);
                } else {
                    img17.setImageResource(R.drawable.icmenu1);
                    img17.setEnabled(true);
                }
            }
        });

        img18.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img18.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img19.clearAnimation();
                img20.clearAnimation();

                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count18 < dishstock18new) {
                    count18++;
                    dish18display(count18);
                    hasordecodelist.put("18", count18);
                    hasordecodeliststock.put("18", count18);
                } else {
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                if (dishstock18new - count18 <= 0) {
                    img18.setImageResource(R.drawable.outofstock);
                    img18.setEnabled(false);
                } else {
                    img18.setImageResource(R.drawable.icmenu1);
                    img18.setEnabled(true);
                }
            }
        });

        img19.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img19.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img20.clearAnimation();
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count19 < dishstock19new) {
                    count19++;
                    dish19display(count19);
                    hasordecodelist.put("19", count19);
                    hasordecodeliststock.put("19", count19);
                } else {
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                if (dishstock19new - count19 <= 0) {
                    img19.setImageResource(R.drawable.outofstock);
                    img19.setEnabled(false);
                } else {
                    img19.setImageResource(R.drawable.icmenu1);
                    img19.setEnabled(true);
                }
            }
        });

        img20.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img20.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();
                img11.clearAnimation();
                img12.clearAnimation();
                img13.clearAnimation();
                img14.clearAnimation();
                img15.clearAnimation();
                img16.clearAnimation();
                img17.clearAnimation();
                img18.clearAnimation();
                img19.clearAnimation();

                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count20 < dishstock20new) {
                    count20++;
                    dish20display(count20);
                    hasordecodelist.put("20", count20);
                    hasordecodeliststock.put("20", count20);
                } else {
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                if (dishstock20new - count20 <= 0) {
                    img20.setImageResource(R.drawable.outofstock);
                    img20.setEnabled(false);
                } else {
                    img20.setImageResource(R.drawable.icmenu1);
                    img20.setEnabled(true);
                }
            }
        });


// Continue adding img15 to img20 following the same pattern.



        dish1_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count1 < dishstock1new) { // Check if current order is within the available stock
                    count1++;
                    dish1display(count1);
                    hasordecodelist.put("1", count1);
                    hasordecodeliststock.put("1", count1);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock1new - count1 <= 0) {
                    img1.setImageResource(R.drawable.outofstock);
                    img1.setEnabled(false);
                    img1.clearAnimation();
                    linear1.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish minus button logic
        dish1_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count1 > 0) {
                    count1--;
                    dish1display(count1);
                    hasordecodelist.put("1", count1);
                }

                // Update stock status dynamically
                if (dishstock1new - count1 > 0) {
                    img1.setImageResource(R.drawable.icmenu1);
                    img1.setEnabled(true);
                    linear1.setVisibility(View.VISIBLE);
                }
            }
        });


        // Dish 2 - Add button logic
        dish2_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count2 < dishstock2new) { // Check if the current order is within the available stock
                    count2++;
                    dish2display(count2);
                    hasordecodelist.put("2", count2);
                    hasordecodeliststock.put("2", count2);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock2new - count2 <= 0) {
                    img2.setImageResource(R.drawable.outofstock);
                    img2.setEnabled(false);
                    img2.clearAnimation();
                    linear2.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 2 - Minus button logic
        dish2_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count2 > 0) {
                    count2--;
                    dish2display(count2);
                    hasordecodelist.put("2", count2);
                }

                // Update stock status dynamically
                if (dishstock2new - count2 > 0) {
                    img2.setImageResource(R.drawable.icmenu2);
                    img2.setEnabled(true);
                    linear2.setVisibility(View.VISIBLE);
                }
            }
        });

// Dish 3 - Add button logic
        dish3_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count3 < dishstock3new) { // Check if the current order is within the available stock
                    count3++;
                    dish3display(count3);
                    hasordecodelist.put("3", count3);
                    hasordecodeliststock.put("3", count3);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock3new - count3 <= 0) {
                    img3.setImageResource(R.drawable.outofstock);
                    img3.setEnabled(false);
                    img3.clearAnimation();
                    linear3.setVisibility(View.INVISIBLE);
                }
            }
        });
        dish3_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count3 > 0) {
                    count3--;
                    dish3display(count3);
                    hasordecodelist.put("3", count3);
                }

                // Update stock status dynamically
                if (dishstock3new - count3 > 0) {
                    img3.setImageResource(R.drawable.icmenu3);
                    img3.setEnabled(true);
                    linear3.setVisibility(View.VISIBLE);
                }
            }
        });



// Dish 4 - Add button logic
        dish4_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count4 < dishstock4new) { // Check if the current order is within the available stock
                    count4++;
                    dish4display(count4);
                    hasordecodelist.put("4", count4);
                    hasordecodeliststock.put("4", count4);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock4new - count4 <= 0) {
                    img4.setImageResource(R.drawable.outofstock);
                    img4.setEnabled(false);
                    img4.clearAnimation();
                    linear4.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 4 - Minus button logic
        dish4_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count4 > 0) {
                    count4--;
                    dish4display(count4);
                    hasordecodelist.put("4", count4);
                }

                // Update stock status dynamically
                if (dishstock4new - count4 > 0) {
                    img4.setImageResource(R.drawable.icmenu4);
                    img4.setEnabled(true);
                    linear4.setVisibility(View.VISIBLE);
                }
            }
        });


        // Dish 5 - Add button logic
        dish5_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count5 < dishstock5new) { // Check if the current order is within the available stock
                    count5++;
                    dish5display(count5);
                    hasordecodelist.put("5", count5);
                    hasordecodeliststock.put("5", count5);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock5new - count5 <= 0) {
                    img5.setImageResource(R.drawable.outofstock);
                    img5.setEnabled(false);
                    img5.clearAnimation();
                    linear5.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 5 - Minus button logic
        dish5_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count5 > 0) {
                    count5--;
                    dish5display(count5);
                    hasordecodelist.put("5", count5);
                }

                // Update stock status dynamically
                if (dishstock5new - count5 > 0) {
                    img5.setImageResource(R.drawable.icmenu5);
                    img5.setEnabled(true);
                    linear5.setVisibility(View.VISIBLE);
                }
            }
        });

// Dish 6 - Add button logic
        dish6_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count6 < dishstock6new) { // Check if the current order is within the available stock
                    count6++;
                    dish6display(count6);
                    hasordecodelist.put("6", count6);
                    hasordecodeliststock.put("6", count6);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock6new - count6 <= 0) {
                    img6.setImageResource(R.drawable.outofstock);
                    img6.setEnabled(false);
                    img6.clearAnimation();
                    linear6.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 6 - Minus button logic
        dish6_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count6 > 0) {
                    count6--;
                    dish6display(count6);
                    hasordecodelist.put("6", count6);
                }

                // Update stock status dynamically
                if (dishstock6new - count6 > 0) {
                    img6.setImageResource(R.drawable.icmenu6);
                    img6.setEnabled(true);
                    linear6.setVisibility(View.VISIBLE);
                }
            }
        });

// Dish 7 - Add button logic
        dish7_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count7 < dishstock7new) { // Check if the current order is within the available stock
                    count7++;
                    dish7display(count7);
                    hasordecodelist.put("7", count7);
                    hasordecodeliststock.put("7", count7);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock7new - count7 <= 0) {
                    img7.setImageResource(R.drawable.outofstock);
                    img7.setEnabled(false);
                    img7.clearAnimation();
                    linear7.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 7 - Minus button logic
        dish7_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count7 > 0) {
                    count7--;
                    dish7display(count7);
                    hasordecodelist.put("7", count7);
                }

                // Update stock status dynamically
                if (dishstock7new - count7 > 0) {
                    img7.setImageResource(R.drawable.icmenu7);
                    img7.setEnabled(true);
                    linear7.setVisibility(View.VISIBLE);
                }
            }
        });

// Dish 8 - Add button logic
        dish8_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count8 < dishstock8new) { // Check if the current order is within the available stock
                    count8++;
                    dish8display(count8);
                    hasordecodelist.put("8", count8);
                    hasordecodeliststock.put("8", count8);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock8new - count8 <= 0) {
                    img8.setImageResource(R.drawable.outofstock);
                    img8.setEnabled(false);
                    img8.clearAnimation();
                    linear8.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 8 - Minus button logic
        dish8_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count8 > 0) {
                    count8--;
                    dish8display(count8);
                    hasordecodelist.put("8", count8);
                }

                // Update stock status dynamically
                if (dishstock8new - count8 > 0) {
                    img8.setImageResource(R.drawable.icmenu8);
                    img8.setEnabled(true);
                    linear8.setVisibility(View.VISIBLE);
                }
            }
        });

// Dish 9 - Add button logic
        dish9_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count9 < dishstock9new) { // Check if the current order is within the available stock
                    count9++;
                    dish9display(count9);
                    hasordecodelist.put("9", count9);
                    hasordecodeliststock.put("9", count9);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock9new - count9 <= 0) {
                    img9.setImageResource(R.drawable.outofstock);
                    img9.setEnabled(false);
                    img9.clearAnimation();
                    linear9.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 9 - Minus button logic
        dish9_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count9 > 0) {
                    count9--;
                    dish9display(count9);
                    hasordecodelist.put("9", count9);
                }

                // Update stock status dynamically
                if (dishstock9new - count9 > 0) {
                    img9.setImageResource(R.drawable.icmenu9);
                    img9.setEnabled(true);
                    linear9.setVisibility(View.VISIBLE);
                }
            }
        });

// Dish 10 - Add button logic
        dish10_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count10 < dishstock10new) { // Check if the current order is within the available stock
                    count10++;
                    dish10display(count10);
                    hasordecodelist.put("10", count10);
                    hasordecodeliststock.put("10", count10);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock10new - count10 <= 0) {
                    img10.setImageResource(R.drawable.outofstock);
                    img10.setEnabled(false);
                    img10.clearAnimation();
                    linear10.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 10 - Minus button logic
        dish10_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count10 > 0) {
                    count10--;
                    dish10display(count10);
                    hasordecodelist.put("10", count10);
                }

                // Update stock status dynamically
                if (dishstock10new - count10 > 0) {
                    img10.setImageResource(R.drawable.icmenu10);
                    img10.setEnabled(true);
                    linear10.setVisibility(View.VISIBLE);
                }
            }
        });
        // Dish 11 - Add button logic
        dish11_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count11 < dishstock11new) {
                    count11++;
                    dish11display(count11);
                    hasordecodelist.put("11", count11);
                    hasordecodeliststock.put("11", count11);
                } else {
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                if (dishstock11new - count11 <= 0) {
                    img11.setImageResource(R.drawable.outofstock);
                    img11.setEnabled(false);
                    img11.clearAnimation();
                    linear11.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 11 - Minus button logic
        dish11_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count11 > 0) {
                    count11--;
                    dish11display(count11);
                    hasordecodelist.put("11", count11);
                }

                if (dishstock11new - count11 > 0) {
                    img11.setImageResource(R.drawable.icmenu11);
                    img11.setEnabled(true);
                    linear11.setVisibility(View.VISIBLE);
                }
            }
        });

// Repeat for dishes 12 to 20

        dish12_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count12 < dishstock12new) {
                    count12++;
                    dish12display(count12);
                    hasordecodelist.put("12", count12);
                    hasordecodeliststock.put("12", count12);
                } else {
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                if (dishstock12new - count12 <= 0) {
                    img12.setImageResource(R.drawable.outofstock);
                    img12.setEnabled(false);
                    img12.clearAnimation();
                    linear12.setVisibility(View.INVISIBLE);
                }
            }
        });

        dish12_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count12 > 0) {
                    count12--;
                    dish12display(count12);
                    hasordecodelist.put("12", count12);
                }

                if (dishstock12new - count12 > 0) {
                    img12.setImageResource(R.drawable.icmenu12);
                    img12.setEnabled(true);
                    linear12.setVisibility(View.VISIBLE);
                }
            }
        });
        // Dish 13 - Add button logic
        dish13_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count13 < dishstock13new) {
                    count13++;
                    dish13display(count13);
                    hasordecodelist.put("13", count13);
                    hasordecodeliststock.put("13", count13);
                } else {
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                if (dishstock13new - count13 <= 0) {
                    img13.setImageResource(R.drawable.outofstock);
                    img13.setEnabled(false);
                    img13.clearAnimation();
                    linear13.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 13 - Minus button logic
        dish13_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count13 > 0) {
                    count13--;
                    dish13display(count13);
                    hasordecodelist.put("13", count13);
                }

                if (dishstock13new - count13 > 0) {
                    img13.setImageResource(R.drawable.icmenu13);
                    img13.setEnabled(true);
                    linear13.setVisibility(View.VISIBLE);
                }
            }
        });

// Repeat for dishes 14 to 20

        dish14_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count14 < dishstock14new) {
                    count14++;
                    dish14display(count14);
                    hasordecodelist.put("14", count14);
                    hasordecodeliststock.put("14", count14);
                } else {
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                if (dishstock14new - count14 <= 0) {
                    img14.setImageResource(R.drawable.outofstock);
                    img14.setEnabled(false);
                    img14.clearAnimation();
                    linear14.setVisibility(View.INVISIBLE);
                }
            }
        });

        dish14_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count14 > 0) {
                    count14--;
                    dish14display(count14);
                    hasordecodelist.put("14", count14);
                }

                if (dishstock14new - count14 > 0) {
                    img14.setImageResource(R.drawable.icmenu14);
                    img14.setEnabled(true);
                    linear14.setVisibility(View.VISIBLE);
                }
            }
        });

// Dish 15 - Add button logic
        dish15_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count15 < dishstock15new) {
                    count15++;
                    dish15display(count15);
                    hasordecodelist.put("15", count15);
                    hasordecodeliststock.put("15", count15);
                } else {
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                if (dishstock15new - count15 <= 0) {
                    img15.setImageResource(R.drawable.outofstock);
                    img15.setEnabled(false);
                    img15.clearAnimation();
                    linear15.setVisibility(View.INVISIBLE);
                }
            }
        });

        dish15_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {}

                if (count15 > 0) {
                    count15--;
                    dish15display(count15);
                    hasordecodelist.put("15", count15);
                }

                if (dishstock15new - count15 > 0) {
                    img15.setImageResource(R.drawable.icmenu15);
                    img15.setEnabled(true);
                    linear15.setVisibility(View.VISIBLE);
                }
            }
        });

// Repeat the pattern for dishes 16 to 20

// Dish 16
        dish16_addbtn.setOnClickListener(v -> {
            if (count16 < dishstock16new) {
                count16++;
                dish16display(count16);
                hasordecodelist.put("16", count16);
                hasordecodeliststock.put("16", count16);
            } else {
                Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
            }
            if (dishstock16new - count16 <= 0) {
                img16.setImageResource(R.drawable.outofstock);
                img16.setEnabled(false);
                img16.clearAnimation();
                linear16.setVisibility(View.INVISIBLE);
            }
        });

        dish16_miunsbtn.setOnClickListener(v -> {
            if (count16 > 0) {
                count16--;
                dish16display(count16);
                hasordecodelist.put("16", count16);
            }
            if (dishstock16new - count16 > 0) {
                img16.setImageResource(R.drawable.icmenu16);
                img16.setEnabled(true);
                linear16.setVisibility(View.VISIBLE);
            }
        });

// Dish 17 - 20 (Same pattern)

        dish17_addbtn.setOnClickListener(v -> {
            if (count17 < dishstock17new) {
                count17++;
                dish17display(count17);
                hasordecodelist.put("17", count17);
                hasordecodeliststock.put("17", count17);
            } else {
                Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
            }
            if (dishstock17new - count17 <= 0) {
                img17.setImageResource(R.drawable.outofstock);
                img17.setEnabled(false);
                img17.clearAnimation();
                linear17.setVisibility(View.INVISIBLE);
            }
        });

        dish17_miunsbtn.setOnClickListener(v -> {
            if (count17 > 0) {
                count17--;
                dish17display(count17);
                hasordecodelist.put("17", count17);
            }
            if (dishstock17new - count17 > 0) {
                img17.setImageResource(R.drawable.icmenu1);
                img17.setEnabled(true);
                linear17.setVisibility(View.VISIBLE);
            }
        });
        // Dish 18 - Add button logic
        dish18_addbtn.setOnClickListener(v -> {
            if (count18 < dishstock18new) {
                count18++;
                dish18display(count18);
                hasordecodelist.put("18", count18);
                hasordecodeliststock.put("18", count18);
            } else {
                Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
            }
            if (dishstock18new - count18 <= 0) {
                img18.setImageResource(R.drawable.outofstock);
                img18.setEnabled(false);
                img18.clearAnimation();
                linear18.setVisibility(View.INVISIBLE);
            }
        });

// Dish 18 - Minus button logic
        dish18_miunsbtn.setOnClickListener(v -> {
            if (count18 > 0) {
                count18--;
                dish18display(count18);
                hasordecodelist.put("18", count18);
            }
            if (dishstock18new - count18 > 0) {
                img18.setImageResource(R.drawable.icmenu1);
                img18.setEnabled(true);
                linear18.setVisibility(View.VISIBLE);
            }
        });

// Dish 19 - Add button logic
        dish19_addbtn.setOnClickListener(v -> {
            if (count19 < dishstock19new) {
                count19++;
                dish19display(count19);
                hasordecodelist.put("19", count19);
                hasordecodeliststock.put("19", count19);
            } else {
                Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
            }
            if (dishstock19new - count19 <= 0) {
                img19.setImageResource(R.drawable.outofstock);
                img19.setEnabled(false);
                img19.clearAnimation();
                linear19.setVisibility(View.INVISIBLE);
            }
        });

// Dish 19 - Minus button logic
        dish19_miunsbtn.setOnClickListener(v -> {
            if (count19 > 0) {
                count19--;
                dish19display(count19);
                hasordecodelist.put("19", count19);
            }
            if (dishstock19new - count19 > 0) {
                img19.setImageResource(R.drawable.icmenu1);
                img19.setEnabled(true);
                linear19.setVisibility(View.VISIBLE);
            }
        });

// Dish 20 - Add button logic
        dish20_addbtn.setOnClickListener(v -> {
            if (count20 < dishstock20new) {
                count20++;
                dish20display(count20);
                hasordecodelist.put("20", count20);
                hasordecodeliststock.put("20", count20);
            } else {
                Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
            }
            if (dishstock20new - count20 <= 0) {
                img20.setImageResource(R.drawable.outofstock);
                img20.setEnabled(false);
                img20.clearAnimation();
                linear20.setVisibility(View.INVISIBLE);
            }
        });

// Dish 20 - Minus button logic
        dish20_miunsbtn.setOnClickListener(v -> {
            if (count20 > 0) {
                count20--;
                dish20display(count20);
                hasordecodelist.put("20", count20);
            }
            if (dishstock20new - count20 > 0) {
                img20.setImageResource(R.drawable.icmenu1);
                img20.setEnabled(true);
                linear20.setVisibility(View.VISIBLE);
            }
        });




        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                onBackPressed();
                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(intent);

                finish();
            }
        });

        SharedPreferences sharedPreferencess = getSharedPreferences("p006", MODE_PRIVATE);
        String val = sharedPreferencess.getString("valuee","");
//---------------------------------------------------------------------------

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (val.equals("free")) {
                    try {
                        Log.d("Message", "We stopped");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    if (menu_total.getText().toString().equals("0.00") ||
                            menu_total.getText().toString().equals("00") ||
                            menu_total.getText().toString().equals("add")) {
                        showCustomDialog();
                    } else {
                        SharedPreferences s1 = getSharedPreferences("BillData", MODE_PRIVATE);
                        SharedPreferences.Editor editor = s1.edit();
                        editor.putString("totalAmount", menu_total.getText().toString());

                        Intent i = new Intent(getApplicationContext(), TerminalActivity.class);
                        JSONObject menuDetailsJson = new JSONObject();

                        // Check each dish's quantity and add only selected dishes to JSON
                        try {
                            double quantityDish1 = Double.parseDouble(dish1_quant.getText().toString());
                            if (quantityDish1 > 0) {
                                menuDetailsJson.put("dish1", new JSONObject()
                                        .put("name", dish_1) // dynamically fetched name
                                        .put("quantity", quantityDish1)
                                        .put("rate", dish1rate)
                                        .put("total", dish1_total));
                            }

                            double quantityDish2 = Double.parseDouble(dish2_quant.getText().toString());
                            if (quantityDish2 > 0) {
                                menuDetailsJson.put("dish2", new JSONObject()
                                        .put("name", dish_2)
                                        .put("quantity", quantityDish2)
                                        .put("rate", dish2rate)
                                        .put("total", dish2_total));

                            }

                            double quantityDish3 = Double.parseDouble(dish3_quant.getText().toString());
                            if (quantityDish3 > 0) {
                                menuDetailsJson.put("dish3", new JSONObject()
                                        .put("name", dish_3)
                                        .put("quantity", quantityDish3)
                                        .put("rate", dish3rate)
                                        .put("total", dish3_total));

                            }
                            double quantityDish4 = Double.parseDouble(dish4_quant.getText().toString());
                            if (quantityDish4 > 0) {
                                menuDetailsJson.put("dish4", new JSONObject()
                                        .put("name", dish_4)
                                        .put("quantity", quantityDish4)
                                        .put("rate", dish4rate)
                                        .put("total", dish4_total));

                            }
                            double quantityDish5 = Double.parseDouble(dish5_quant.getText().toString());
                            if (quantityDish5 > 0) {
                                menuDetailsJson.put("dish5", new JSONObject()
                                        .put("name", dish_5)
                                        .put("quantity", quantityDish5)
                                        .put("rate", dish5rate)
                                        .put("total", dish5_total));

                            }
                            double quantityDish6 = Double.parseDouble(dish6_quant.getText().toString());
                            if (quantityDish6 > 0) {
                                menuDetailsJson.put("dish6", new JSONObject()
                                        .put("name", dish_6)
                                        .put("quantity", quantityDish6)
                                        .put("rate", dish6rate)
                                        .put("total", dish6_total));

                            }
                            double quantityDish7 = Double.parseDouble(dish7_quant.getText().toString());
                            if (quantityDish7 > 0) {
                                menuDetailsJson.put("dish7", new JSONObject()
                                        .put("name", dish_7)
                                        .put("quantity", quantityDish7)
                                        .put("rate", dish7rate)
                                        .put("total", dish7_total));

                            }
                            double quantityDish8 = Double.parseDouble(dish8_quant.getText().toString());
                            if (quantityDish8 > 0) {
                                menuDetailsJson.put("dish8", new JSONObject()
                                        .put("name", dish_8)
                                        .put("quantity", quantityDish8)
                                        .put("rate", dish8rate)
                                        .put("total", dish8_total));

                            }
                            double quantityDish9 = Double.parseDouble(dish9_quant.getText().toString());
                            if (quantityDish9 > 0) {
                                menuDetailsJson.put("dish9", new JSONObject()
                                        .put("name", dish_9)
                                        .put("quantity", quantityDish9)
                                        .put("rate", dish9rate)
                                        .put("total", dish9_total));

                            }
                            double quantityDish10 = Double.parseDouble(dish10_quant.getText().toString());
                            if (quantityDish10 > 0) {
                                menuDetailsJson.put("dish10", new JSONObject()
                                        .put("name", dish_10)
                                        .put("quantity", quantityDish10)
                                        .put("rate", dish10rate)
                                        .put("total", dish10_total));

                            }
                            double quantityDish11 = Double.parseDouble(dish11_quant.getText().toString());
                            if (quantityDish11 > 0) {
                                menuDetailsJson.put("dish11", new JSONObject()
                                        .put("name", dish_11)
                                        .put("quantity", quantityDish11)
                                        .put("rate", dish11rate)
                                        .put("total", dish11_total));
                            }

                            double quantityDish12 = Double.parseDouble(dish12_quant.getText().toString());
                            if (quantityDish12 > 0) {
                                menuDetailsJson.put("dish12", new JSONObject()
                                        .put("name", dish_12)
                                        .put("quantity", quantityDish12)
                                        .put("rate", dish12rate)
                                        .put("total", dish12_total));
                            }

                            double quantityDish13 = Double.parseDouble(dish13_quant.getText().toString());
                            if (quantityDish13 > 0) {
                                menuDetailsJson.put("dish13", new JSONObject()
                                        .put("name", dish_13)
                                        .put("quantity", quantityDish13)
                                        .put("rate", dish13rate)
                                        .put("total", dish13_total));
                            }

                            double quantityDish14 = Double.parseDouble(dish14_quant.getText().toString());
                            if (quantityDish14 > 0) {
                                menuDetailsJson.put("dish14", new JSONObject()
                                        .put("name", dish_14)
                                        .put("quantity", quantityDish14)
                                        .put("rate", dish14rate)
                                        .put("total", dish14_total));
                            }

                            double quantityDish15 = Double.parseDouble(dish15_quant.getText().toString());
                            if (quantityDish15 > 0) {
                                menuDetailsJson.put("dish15", new JSONObject()
                                        .put("name", dish_15)
                                        .put("quantity", quantityDish15)
                                        .put("rate", dish15rate)
                                        .put("total", dish15_total));
                            }

                            double quantityDish16 = Double.parseDouble(dish16_quant.getText().toString());
                            if (quantityDish16 > 0) {
                                menuDetailsJson.put("dish16", new JSONObject()
                                        .put("name", dish_16)
                                        .put("quantity", quantityDish16)
                                        .put("rate", dish16rate)
                                        .put("total", dish16_total));
                            }

                            double quantityDish17 = Double.parseDouble(dish17_quant.getText().toString());
                            if (quantityDish17 > 0) {
                                menuDetailsJson.put("dish17", new JSONObject()
                                        .put("name", dish_17)
                                        .put("quantity", quantityDish17)
                                        .put("rate", dish17rate)
                                        .put("total", dish17_total));
                            }

                            double quantityDish18 = Double.parseDouble(dish18_quant.getText().toString());
                            if (quantityDish18 > 0) {
                                menuDetailsJson.put("dish18", new JSONObject()
                                        .put("name", dish_18)
                                        .put("quantity", quantityDish18)
                                        .put("rate", dish18rate)
                                        .put("total", dish18_total));
                            }

                            double quantityDish19 = Double.parseDouble(dish19_quant.getText().toString());
                            if (quantityDish19 > 0) {
                                menuDetailsJson.put("dish19", new JSONObject()
                                        .put("name", dish_19)
                                        .put("quantity", quantityDish19)
                                        .put("rate", dish19rate)
                                        .put("total", dish19_total));
                            }

                            double quantityDish20 = Double.parseDouble(dish20_quant.getText().toString());
                            if (quantityDish20 > 0) {
                                menuDetailsJson.put("dish20", new JSONObject()
                                        .put("name", dish_20)
                                        .put("quantity", quantityDish20)
                                        .put("rate", dish20rate)
                                        .put("total", dish20_total));
                            }


                            // Repeat for other dishes if applicable...
                        } catch (JSONException | NumberFormatException e) {
                            e.printStackTrace();
                        }

                        // Log the selected menu details for debugging
                        Log.d("SelectedMenuDetails", menuDetailsJson.toString());
                        i.putExtra("totalAmount", menu_total.getText().toString());


                        // Pass the selected menu details to the next activity
                        i.putExtra("menuDetails", menuDetailsJson.toString());

                        // Update the hasordecode map dynamically
                              hasordecode.put("D", "(" + count1 + "," + count2 + "," + count3 + "," +
                                        count4 + "," + count5 + "," + count6 + "," + count7 + "," +
                                count8 + "," + count9 + "," + count10 + "," + count11 + "," +
                                count12 + "," + count13 + "," + count14 + "," + count15 + "," +
                                count16 + "," + count17 + "," + count18 + "," + count19 + "," +
                                count20 + ")");

                        // Log for debugging
                        Log.d("HasOrDecode", hasordecode.toString());

                        // Start the next activity
                        startActivity(i);
                        finish();
                    }
                }else if (val.equals("paid")){
                    try {
//                        bluetoothSerialmain.stop();
                        Log.d("messgae", "we stopped");
                    }catch (Exception e){}

                    if (menu_total.getText().toString().equals("0.00") ||
                            menu_total.getText().toString().equals("00") ||
                            menu_total.getText().toString().equals("add")) {
                        showCustomDialog();
                    } else {
                        SharedPreferences s1 = getSharedPreferences("BillData", MODE_PRIVATE);
                        SharedPreferences.Editor editor = s1.edit();
                        editor.putString("totalAmount", menu_total.getText().toString());

                        // Handle Wi-Fi and Ethernet connections
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                            manageNetworkConnections(false);
                        }
                        Intent intent = new Intent(getApplicationContext(), Payment.class);
                        String t1 = menu_total.getText().toString().trim();
                        JSONObject menuDetailsJson = new JSONObject();
                        // Check each dish's quantity and add only selected dishes to JSON
                        try {
                            double quantityDish1 = Double.parseDouble(dish1_quant.getText().toString());
                            if (quantityDish1 > 0) {
                                menuDetailsJson.put("dish1", new JSONObject()
                                        .put("name", dish_1) // dynamically fetched name
                                        .put("quantity", quantityDish1)
                                        .put("rate", dish1rate)
                                        .put("total", dish1_total));
                            }

                            double quantityDish2 = Double.parseDouble(dish2_quant.getText().toString());
                            if (quantityDish2 > 0) {
                                menuDetailsJson.put("dish2", new JSONObject()
                                        .put("name", dish_2)
                                        .put("quantity", quantityDish2)
                                        .put("rate", dish2rate)
                                        .put("total", dish2_total));

                            }

                            double quantityDish3 = Double.parseDouble(dish3_quant.getText().toString());
                            if (quantityDish3 > 0) {
                                menuDetailsJson.put("dish3", new JSONObject()
                                        .put("name", dish_3)
                                        .put("quantity", quantityDish3)
                                        .put("rate", dish3rate)
                                        .put("total", dish3_total));

                            }
                            double quantityDish4 = Double.parseDouble(dish4_quant.getText().toString());
                            if (quantityDish4 > 0) {
                                menuDetailsJson.put("dish4", new JSONObject()
                                        .put("name", dish_4)
                                        .put("quantity", quantityDish4)
                                        .put("rate", dish4rate)
                                        .put("total", dish4_total));

                            }
                            double quantityDish5 = Double.parseDouble(dish5_quant.getText().toString());
                            if (quantityDish5 > 0) {
                                menuDetailsJson.put("dish5", new JSONObject()
                                        .put("name", dish_5)
                                        .put("quantity", quantityDish5)
                                        .put("rate", dish5rate)
                                        .put("total", dish5_total));

                            }
                            double quantityDish6 = Double.parseDouble(dish6_quant.getText().toString());
                            if (quantityDish6 > 0) {
                                menuDetailsJson.put("dish6", new JSONObject()
                                        .put("name", dish_6)
                                        .put("quantity", quantityDish6)
                                        .put("rate", dish6rate)
                                        .put("total", dish6_total));

                            }
                            double quantityDish7 = Double.parseDouble(dish7_quant.getText().toString());
                            if (quantityDish7 > 0) {
                                menuDetailsJson.put("dish7", new JSONObject()
                                        .put("name", dish_7)
                                        .put("quantity", quantityDish7)
                                        .put("rate", dish7rate)
                                        .put("total", dish7_total));

                            }
                            double quantityDish8 = Double.parseDouble(dish8_quant.getText().toString());
                            if (quantityDish8 > 0) {
                                menuDetailsJson.put("dish8", new JSONObject()
                                        .put("name", dish_8)
                                        .put("quantity", quantityDish8)
                                        .put("rate", dish8rate)
                                        .put("total", dish8_total));

                            }
                            double quantityDish9 = Double.parseDouble(dish9_quant.getText().toString());
                            if (quantityDish9 > 0) {
                                menuDetailsJson.put("dish9", new JSONObject()
                                        .put("name", dish_9)
                                        .put("quantity", quantityDish9)
                                        .put("rate", dish9rate)
                                        .put("total", dish9_total));

                            }
                            double quantityDish10 = Double.parseDouble(dish10_quant.getText().toString());
                            if (quantityDish10 > 0) {
                                menuDetailsJson.put("dish10", new JSONObject()
                                        .put("name", dish_10)
                                        .put("quantity", quantityDish10)
                                        .put("rate", dish10rate)
                                        .put("total", dish10_total));

                            }
                            double quantityDish11 = Double.parseDouble(dish11_quant.getText().toString());
                            if (quantityDish11 > 0) {
                                menuDetailsJson.put("dish11", new JSONObject()
                                        .put("name", dish_11)
                                        .put("quantity", quantityDish11)
                                        .put("rate", dish11rate)
                                        .put("total", dish11_total));
                            }

                            double quantityDish12 = Double.parseDouble(dish12_quant.getText().toString());
                            if (quantityDish12 > 0) {
                                menuDetailsJson.put("dish12", new JSONObject()
                                        .put("name", dish_12)
                                        .put("quantity", quantityDish12)
                                        .put("rate", dish12rate)
                                        .put("total", dish12_total));
                            }

                            double quantityDish13 = Double.parseDouble(dish13_quant.getText().toString());
                            if (quantityDish13 > 0) {
                                menuDetailsJson.put("dish13", new JSONObject()
                                        .put("name", dish_13)
                                        .put("quantity", quantityDish13)
                                        .put("rate", dish13rate)
                                        .put("total", dish13_total));
                            }

                            double quantityDish14 = Double.parseDouble(dish14_quant.getText().toString());
                            if (quantityDish14 > 0) {
                                menuDetailsJson.put("dish14", new JSONObject()
                                        .put("name", dish_14)
                                        .put("quantity", quantityDish14)
                                        .put("rate", dish14rate)
                                        .put("total", dish14_total));
                            }

                            double quantityDish15 = Double.parseDouble(dish15_quant.getText().toString());
                            if (quantityDish15 > 0) {
                                menuDetailsJson.put("dish15", new JSONObject()
                                        .put("name", dish_15)
                                        .put("quantity", quantityDish15)
                                        .put("rate", dish15rate)
                                        .put("total", dish15_total));
                            }

                            double quantityDish16 = Double.parseDouble(dish16_quant.getText().toString());
                            if (quantityDish16 > 0) {
                                menuDetailsJson.put("dish16", new JSONObject()
                                        .put("name", dish_16)
                                        .put("quantity", quantityDish16)
                                        .put("rate", dish16rate)
                                        .put("total", dish16_total));
                            }

                            double quantityDish17 = Double.parseDouble(dish17_quant.getText().toString());
                            if (quantityDish17 > 0) {
                                menuDetailsJson.put("dish17", new JSONObject()
                                        .put("name", dish_17)
                                        .put("quantity", quantityDish17)
                                        .put("rate", dish17rate)
                                        .put("total", dish17_total));
                            }

                            double quantityDish18 = Double.parseDouble(dish18_quant.getText().toString());
                            if (quantityDish18 > 0) {
                                menuDetailsJson.put("dish18", new JSONObject()
                                        .put("name", dish_18)
                                        .put("quantity", quantityDish18)
                                        .put("rate", dish18rate)
                                        .put("total", dish18_total));
                            }

                            double quantityDish19 = Double.parseDouble(dish19_quant.getText().toString());
                            if (quantityDish19 > 0) {
                                menuDetailsJson.put("dish19", new JSONObject()
                                        .put("name", dish_19)
                                        .put("quantity", quantityDish19)
                                        .put("rate", dish19rate)
                                        .put("total", dish19_total));
                            }

                            double quantityDish20 = Double.parseDouble(dish20_quant.getText().toString());
                            if (quantityDish20 > 0) {
                                menuDetailsJson.put("dish20", new JSONObject()
                                        .put("name", dish_20)
                                        .put("quantity", quantityDish20)
                                        .put("rate", dish20rate)
                                        .put("total", dish20_total));
                            }


                            // Repeat for other dishes if applicable...
                        } catch (JSONException | NumberFormatException e) {
                            e.printStackTrace();
                        }

                        // Log the selected menu details for debugging
                        Log.d("SelectedMenuDetails", menuDetailsJson.toString());
                        intent.putExtra("totalAmount", menu_total.getText().toString());


                        // Pass the selected menu details to the next activity
                        intent.putExtra("menuDetails", menuDetailsJson.toString());


                        intent.putExtra("total" , t1);
                        hasordecode.size();
                        //hasordecode.put("D","("+count1+","+count2+","+count3+","+count4+","+count5+",0)");
                        hasordecode.put("D", "(" + count1 + "," + count2 + "," + count3 + "," + count4 + "," + count5 + "," + count6 + "," + count7 + "," + count8 + "," + count9 + "," + count10 + ","
                                + count11 + "," + count12 + "," + count13 + "," + count14 + "," + count15 + "," + count16 + "," + count17 + "," + count18 + "," + count19 + "," + count20 + ")");

                        startActivity(intent);
                        finish();
                    }
                }

            }
        });
    }





    @Override
    public void onBackPressed() {
//       super.onBackPressed();
        super.onBackPressed();
        try {
            Log.d("messgae", "we stopped");
        }catch (Exception e){}

    }
    private void dish1display(int number) {
        dish1_quant.setText("" + number);
    }
    private void dish2display(int number) {
        dish2_quant.setText("" + number);
    }
    private void dish3display(int number) {
        dish3_quant.setText("" + number);
    }
    private void dish4display(int number) {
        dish4_quant.setText("" + number);
    }
    private void dish5display(int number) {
        dish5_quant.setText("" + number);
    }
    private void dish6display(int number) {
        dish6_quant.setText("" + number);
    }
    private void dish7display(int number) {
        dish7_quant.setText("" + number);
    }
    private void dish8display(int number) {
        dish8_quant.setText("" + number);
    }
    private void dish9display(int number) {
        dish9_quant.setText("" + number);
    }
    private void dish10display(int number) {
        dish10_quant.setText("" + number);
    }
    private void dish11display(int number) {
        dish11_quant.setText("" + number);
    }
    private void dish12display(int number) {
        dish12_quant.setText("" + number);
    }
    private void dish13display(int number) {
        dish13_quant.setText("" + number);
    }
    private void dish14display(int number) {
        dish14_quant.setText("" + number);
    }
    private void dish15display(int number) {
        dish15_quant.setText("" + number);
    }
    private void dish16display(int number) {
        dish16_quant.setText("" + number);
    }
    private void dish17display(int number) {
        dish17_quant.setText("" + number);
    }
    private void dish18display(int number) {
        dish18_quant.setText("" + number);
    }
    private void dish19display(int number) {
        dish19_quant.setText("" + number);
    }
    private void dish20display(int number) {
        dish20_quant.setText("" + number);
    }



    private void showCustomDialog() {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE); // before
        dialog.setContentView(R.layout.dialog_warning);
        dialog.setCancelable(false);

        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(dialog.getWindow().getAttributes());
        lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
        lp.height = WindowManager.LayoutParams.WRAP_CONTENT;


        (dialog.findViewById(R.id.bt_close)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        dialog.show();
        dialog.getWindow().setAttributes(lp);
    }

    public void Enable() {

        dish1_addbtn.setEnabled(true);
        dish2_addbtn.setEnabled(true);
        dish3_addbtn.setEnabled(true);
        dish4_addbtn.setEnabled(true);
        dish5_addbtn.setEnabled(true);
        dish6_addbtn.setEnabled(true);
        dish7_addbtn.setEnabled(true);
        dish8_addbtn.setEnabled(true);
        dish9_addbtn.setEnabled(true);
        dish10_addbtn.setEnabled(true);
        dish11_addbtn.setEnabled(true);
        dish12_addbtn.setEnabled(true);
        dish13_addbtn.setEnabled(true);
        dish14_addbtn.setEnabled(true);
        dish15_addbtn.setEnabled(true);
        dish16_addbtn.setEnabled(true);
        dish17_addbtn.setEnabled(true);
        dish18_addbtn.setEnabled(true);
        dish19_addbtn.setEnabled(true);
        dish20_addbtn.setEnabled(true);


        img1.setEnabled(true);
        img2.setEnabled(true);
        img3.setEnabled(true);
        img4.setEnabled(true);
        img5.setEnabled(true);
        img6.setEnabled(true);
        img7.setEnabled(true);
        img8.setEnabled(true);
        img9.setEnabled(true);
        img10.setEnabled(true);
        img11.setEnabled(true);
        img12.setEnabled(true);
        img13.setEnabled(true);
        img14.setEnabled(true);
        img15.setEnabled(true);
        img16.setEnabled(true);
        img17.setEnabled(true);
        img18.setEnabled(true);
        img19.setEnabled(true);
        img20.setEnabled(true);

    }
    public void Disable() {

        dish1_addbtn.setEnabled(false);
        dish2_addbtn.setEnabled(false);
        dish3_addbtn.setEnabled(false);
        dish4_addbtn.setEnabled(false);
        dish5_addbtn.setEnabled(false);
        dish6_addbtn.setEnabled(false);
        dish7_addbtn.setEnabled(false);
        dish8_addbtn.setEnabled(false);
        dish9_addbtn.setEnabled(false);
        dish10_addbtn.setEnabled(false);
        dish11_addbtn.setEnabled(false);
        dish12_addbtn.setEnabled(false);
        dish13_addbtn.setEnabled(false);
        dish14_addbtn.setEnabled(false);
        dish15_addbtn.setEnabled(false);
        dish16_addbtn.setEnabled(false);
        dish17_addbtn.setEnabled(false);
        dish18_addbtn.setEnabled(false);
        dish19_addbtn.setEnabled(false);
        dish20_addbtn.setEnabled(false);


        img1.setEnabled(false);
        img2.setEnabled(false);
        img3.setEnabled(false);
        img4.setEnabled(false);
        img5.setEnabled(false);
        img6.setEnabled(false);
        img7.setEnabled(false);
        img8.setEnabled(false);
        img9.setEnabled(false);
        img10.setEnabled(false);
        img10.setEnabled(false);
        img11.setEnabled(false);
        img12.setEnabled(false);
        img13.setEnabled(false);
        img14.setEnabled(false);
        img15.setEnabled(false);
        img16.setEnabled(false);
        img17.setEnabled(false);
        img18.setEnabled(false);
        img19.setEnabled(false);
        img20.setEnabled(false);


    }

    private void rate(){
        dish1_quant.setText("0");
        dish2_quant.setText("0");
        dish3_quant.setText("0");
        dish4_quant.setText("0");
        dish5_quant.setText("0");
        dish6_quant.setText("0");
        dish7_quant.setText("0");
        dish8_quant.setText("0");
        dish9_quant.setText("0");
        dish10_quant.setText("0");
        dish11_quant.setText("0");
        dish12_quant.setText("0");
        dish13_quant.setText("0");
        dish14_quant.setText("0");
        dish15_quant.setText("0");
        dish16_quant.setText("0");
        dish17_quant.setText("0");
        dish18_quant.setText("0");
        dish19_quant.setText("0");
        dish20_quant.setText("0");

        count1 = 0;
        count2 = 0;
        count3 = 0;
        count4 = 0;
        count5 = 0;
        count6 =0;
        count7 =0;
        count8 =0;
        count9 =0;
        count10 = 0;
        count11 = 0;
        count12 = 0;
        count13 = 0;
        count14 = 0;
        count15 = 0;
        count16 = 0;
        count17 = 0;
        count18 = 0;
        count19 = 0;
        count20 = 0;


    }
    private void updateArrowVisibility() {
        arrowLeft.setVisibility(currentStartIndex > 0 ? View.VISIBLE : View.GONE);
        arrowRight.setVisibility((currentStartIndex + visibleItemsCount < totalMenuItems) ? View.VISIBLE : View.GONE);
    }


    // Method to scroll left
    private void scrollLeft() {
        if (currentStartIndex > 0) {
            currentStartIndex -= visibleItemsCount; // Move by visibleItemsCount
            horizontalScrollView.smoothScrollTo(currentStartIndex * menuItemWidth, 0); // Scroll to the new position
            updateMenuDisplay();
        }
    }

    private void scrollRight() {
        // Ensure we don't scroll past the end
        if (currentStartIndex + visibleItemsCount < totalMenuItems) {
            currentStartIndex += visibleItemsCount; // Move by visibleItemsCount to scroll right
            horizontalScrollView.smoothScrollTo(currentStartIndex * menuItemWidth, 0); // Scroll to the new position
            updateMenuDisplay(); // Update the menu display and arrow visibility
        }
    }

    private void updateMenuDisplay() {
        // Loop through the menu container and apply effects dynamically
        for (int i = 0; i < totalMenuItems; i++) {
            View menuItemView = menuContainer.getChildAt(i);

            // Check if the view is a LinearLayout or the expected parent layout
            if (menuItemView instanceof LinearLayout) {
                LinearLayout menuLayout = (LinearLayout) menuItemView;


            } else {
                Log.e("MenuError", "Item at index " + i + " is not a LinearLayout: " + menuItemView.getClass().getSimpleName());
            }
        }

        // Scroll the HorizontalScrollView to show the first visible item
        horizontalScrollView.smoothScrollTo((currentStartIndex * 630), 0); // Adjust 230 to the actual width of each item
        updateArrowVisibility();
    }


    private void init(){
        menu_dish1 = findViewById(R.id.menu1_name);
        menu_dish2 = findViewById(R.id.menu2_name);
        menu_dish3 = findViewById(R.id.menu3_name);
        menu_dish4 = findViewById(R.id.menu4_name);
        menu_dish5 = findViewById(R.id.menu5_name);
        menu_dish6 = findViewById(R.id.menu6_name);
        menu_dish7 = findViewById(R.id.menu7_name);
        menu_dish8 = findViewById(R.id.menu8_name);
        menu_dish9 = findViewById(R.id.menu9_name);
        menu_dish10 = findViewById(R.id.menu10_name);
        menu_dish11 = findViewById(R.id.menu11_name);
        menu_dish12 = findViewById(R.id.menu12_name);
        menu_dish13 = findViewById(R.id.menu13_name);
        menu_dish14 = findViewById(R.id.menu14_name);
        menu_dish15 = findViewById(R.id.menu15_name);
        menu_dish16 = findViewById(R.id.menu16_name);
        menu_dish17 = findViewById(R.id.menu17_name);
        menu_dish18 = findViewById(R.id.menu18_name);
        menu_dish19 = findViewById(R.id.menu19_name);
        menu_dish20 = findViewById(R.id.menu20_name);


        menu_dish1_rate = findViewById(R.id.menu1_rate);
        menu_dish2_rate = findViewById(R.id.menu2_rate);
        menu_dish3_rate = findViewById(R.id.menu3_rate);
        menu_dish4_rate = findViewById(R.id.menu4_rate);
        menu_dish5_rate = findViewById(R.id.menu5_rate);
        menu_dish6_rate = findViewById(R.id.menu6_rate);
        menu_dish7_rate = findViewById(R.id.menu7_rate);
        menu_dish8_rate = findViewById(R.id.menu8_rate);
        menu_dish9_rate = findViewById(R.id.menu9_rate);
        menu_dish10_rate = findViewById(R.id.menu10_rate);
        menu_dish11_rate = findViewById(R.id.menu11_rate);
        menu_dish12_rate = findViewById(R.id.menu12_rate);
        menu_dish13_rate = findViewById(R.id.menu13_rate);
        menu_dish14_rate = findViewById(R.id.menu14_rate);
        menu_dish15_rate = findViewById(R.id.menu15_rate);
        menu_dish16_rate = findViewById(R.id.menu16_rate);
        menu_dish17_rate = findViewById(R.id.menu17_rate);
        menu_dish18_rate = findViewById(R.id.menu18_rate);
        menu_dish19_rate = findViewById(R.id.menu19_rate);
        menu_dish20_rate = findViewById(R.id.menu20_rate);


        dish1_quant = findViewById(R.id.dish1_quant);
        dish2_quant = findViewById(R.id.dish2_quant);
        dish3_quant = findViewById(R.id.dish3_quant);
        dish4_quant = findViewById(R.id.dish4_quant);
        dish5_quant = findViewById(R.id.dish5_quant);
        dish6_quant = findViewById(R.id.dish6_quant);
        dish7_quant = findViewById(R.id.dish7_quant);
        dish8_quant = findViewById(R.id.dish8_quant);
        dish9_quant = findViewById(R.id.dish9_quant);
        dish10_quant = findViewById(R.id.dish10_quant);
        dish11_quant = findViewById(R.id.dish11_quant);
        dish12_quant = findViewById(R.id.dish12_quant);
        dish13_quant = findViewById(R.id.dish13_quant);
        dish14_quant = findViewById(R.id.dish14_quant);
        dish15_quant = findViewById(R.id.dish15_quant);
        dish16_quant = findViewById(R.id.dish16_quant);
        dish17_quant = findViewById(R.id.dish17_quant);
        dish18_quant = findViewById(R.id.dish18_quant);
        dish19_quant = findViewById(R.id.dish19_quant);
        dish20_quant = findViewById(R.id.dish20_quant);



        menu_total = findViewById(R.id.menutotal);
        home = findViewById(R.id.menu_home);
        save = findViewById(R.id.confirm);

        img1 = findViewById(R.id.dish1_img);
        img2 = findViewById(R.id.dish2_img);
        img3 = findViewById(R.id.dish3_img);
        img4 = findViewById(R.id.dish4_img);
        img5= findViewById(R.id.dish5_img);
        img6 = findViewById(R.id.dish6_img);
        img7 = findViewById(R.id.dish7_img);
        img8 = findViewById(R.id.dish8_img);
        img9 = findViewById(R.id.dish9_img);
        img10 = findViewById(R.id.dish10_img);
        img11 = findViewById(R.id.dish11_img);
        img12 = findViewById(R.id.dish12_img);
        img13 = findViewById(R.id.dish13_img);
        img14 = findViewById(R.id.dish14_img);
        img15 = findViewById(R.id.dish15_img);
        img16 = findViewById(R.id.dish16_img);
        img17 = findViewById(R.id.dish17_img);
        img18 = findViewById(R.id.dish18_img);
        img19 = findViewById(R.id.dish19_img);
        img20 = findViewById(R.id.dish20_img);



        menu_linear1 = findViewById(R.id.linear1);
        menu_linear2 = findViewById(R.id.linear2);
        menu_linear3 = findViewById(R.id.linear3);
        menu_linear4 = findViewById(R.id.linear4);
        menu_linear5=  findViewById(R.id.linear5);
        menu_linear6 = findViewById(R.id.linear6);
        menu_linear7 = findViewById(R.id.linear7);
        menu_linear8 = findViewById(R.id.linear8);
        menu_linear9 = findViewById(R.id.linear9);
        menu_linear10 = findViewById(R.id.linear10);
        menu_linear11 = findViewById(R.id.linear11);
        menu_linear12 = findViewById(R.id.linear12);
        menu_linear13 = findViewById(R.id.linear13);
        menu_linear14 = findViewById(R.id.linear14);
        menu_linear15 = findViewById(R.id.linear15);
        menu_linear16 = findViewById(R.id.linear16);
        menu_linear17 = findViewById(R.id.linear17);
        menu_linear18 = findViewById(R.id.linear18);
        menu_linear19 = findViewById(R.id.linear19);
        menu_linear20 = findViewById(R.id.linear20);


        linear1 = findViewById(R.id.hori_linear1);
        linear2 = findViewById(R.id.hori_linear2);
        linear3 = findViewById(R.id.hori_linear3);
        linear4 = findViewById(R.id.hori_linear4);
        linear5 = findViewById(R.id.hori_linear5);
        linear6 = findViewById(R.id.hori_linear6);
        linear7 = findViewById(R.id.hori_linear7);
        linear8 = findViewById(R.id.hori_linear8);
        linear9 = findViewById(R.id.hori_linear9);
        linear10 = findViewById(R.id.hori_linear10);
        linear11 = findViewById(R.id.hori_linear11);
        linear12 = findViewById(R.id.hori_linear12);
        linear13 = findViewById(R.id.hori_linear13);
        linear14 = findViewById(R.id.hori_linear14);
        linear15 = findViewById(R.id.hori_linear15);
        linear16 = findViewById(R.id.hori_linear16);
        linear17 = findViewById(R.id.hori_linear17);
        linear18 = findViewById(R.id.hori_linear18);
        linear19 = findViewById(R.id.hori_linear19);
        linear20 = findViewById(R.id.hori_linear20);


        dish1_addbtn = findViewById(R.id.dish1_addbtn);
        dish1_miunsbtn = findViewById(R.id.dish1_miunsbtn);
        dish2_addbtn = findViewById(R.id.dish2_addbtn);
        dish2_miunsbtn = findViewById(R.id.dish2_miunsbtn);
        dish3_addbtn = findViewById(R.id.dish3_addbtn);
        dish3_miunsbtn = findViewById(R.id.dish3_miunsbtn);
        dish4_addbtn = findViewById(R.id.dish4_addbtn);
        dish4_miunsbtn = findViewById(R.id.dish4_miunsbtn);
        dish5_addbtn = findViewById(R.id.dish5_addbtn);
        dish5_miunsbtn = findViewById(R.id.dish5_miunsbtn);
        dish6_addbtn = findViewById(R.id.dish6_addbtn);
        dish6_miunsbtn = findViewById(R.id.dish6_miunsbtn);
        dish7_addbtn = findViewById(R.id.dish7_addbtn);
        dish7_miunsbtn = findViewById(R.id.dish7_miunsbtn);
        dish8_addbtn = findViewById(R.id.dish8_addbtn);
        dish8_miunsbtn = findViewById(R.id.dish8_miunsbtn);
        dish9_addbtn = findViewById(R.id.dish9_addbtn);
        dish9_miunsbtn = findViewById(R.id.dish9_miunsbtn);
        dish10_addbtn = findViewById(R.id.dish10_addbtn);
        dish10_miunsbtn = findViewById(R.id.dish10_miunsbtn);
        dish11_addbtn = findViewById(R.id.dish11_addbtn);
        dish11_miunsbtn = findViewById(R.id.dish11_miunsbtn);
        dish12_addbtn = findViewById(R.id.dish12_addbtn);
        dish12_miunsbtn = findViewById(R.id.dish12_miunsbtn);
        dish13_addbtn = findViewById(R.id.dish13_addbtn);
        dish13_miunsbtn = findViewById(R.id.dish13_miunsbtn);
        dish14_addbtn = findViewById(R.id.dish14_addbtn);
        dish14_miunsbtn = findViewById(R.id.dish14_miunsbtn);
        dish15_addbtn = findViewById(R.id.dish15_addbtn);
        dish15_miunsbtn = findViewById(R.id.dish15_miunsbtn);
        dish16_addbtn = findViewById(R.id.dish16_addbtn);
        dish16_miunsbtn = findViewById(R.id.dish16_miunsbtn);
        dish17_addbtn = findViewById(R.id.dish17_addbtn);
        dish17_miunsbtn = findViewById(R.id.dish17_miunsbtn);
        dish18_addbtn = findViewById(R.id.dish18_addbtn);
        dish18_miunsbtn = findViewById(R.id.dish18_miunsbtn);
        dish19_addbtn = findViewById(R.id.dish19_addbtn);
        dish19_miunsbtn = findViewById(R.id.dish19_miunsbtn);
        dish20_addbtn = findViewById(R.id.dish20_addbtn);
        dish20_miunsbtn = findViewById(R.id.dish20_miunsbtn);



        dish1stock = findViewById(R.id.dish1stock);
        dish2stock = findViewById(R.id.dish2stock);
        dish3stock = findViewById(R.id.dish3stock);
        dish4stock = findViewById(R.id.dish4stock);
        dish5stock = findViewById(R.id.dish5stock);
        dish6stock = findViewById(R.id.dish6stock);
        dish7stock = findViewById(R.id.dish7stock);
        dish8stock = findViewById(R.id.dish8stock);
        dish9stock = findViewById(R.id.dish9stock);
        dish10stock = findViewById(R.id.dish10stock);
        dish11stock = findViewById(R.id.dish11stock);
        dish12stock = findViewById(R.id.dish12stock);
        dish13stock = findViewById(R.id.dish13stock);
        dish14stock = findViewById(R.id.dish14stock);
        dish15stock = findViewById(R.id.dish15stock);
        dish16stock = findViewById(R.id.dish16stock);
        dish17stock = findViewById(R.id.dish17stock);
        dish18stock = findViewById(R.id.dish18stock);
        dish19stock = findViewById(R.id.dish19stock);
        dish20stock = findViewById(R.id.dish20stock);


        LinearLayout menuLinearLayout = findViewById(R.id.menu_mainlinear);

    }
    public class IdleCountDownTimer extends CountDownTimer {
        public IdleCountDownTimer(long startTime, long interval) {
            super(startTime, interval);
        }

        @Override
        public void onFinish() {
            //Time lapsed
//            bluetoothSerialmain.stop();
            Intent i = new Intent(getApplicationContext(), MainActivity.class);
            startActivity(i);

        }

        @Override
        public void onTick(long millisUntilFinished) {
        }
    }
    @Override
    public void onUserInteraction(){
        super.onUserInteraction();

        //Reset the count down
        idleCountDownTimer.cancel();

    }
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        //Reset the count down
        idleCountDownTimer.cancel();

        // Let the event flow
        return false;
    }
}