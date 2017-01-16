package me.godard.grailed_app.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.support.design.widget.TabLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentStatePagerAdapter;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.squareup.okhttp.Call;
import com.squareup.okhttp.Callback;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;

import org.json.JSONException;

import java.io.IOException;
import java.text.ParseException;

import butterknife.ButterKnife;
import butterknife.InjectView;
import me.godard.grailed_app.AlertDialogFragment;
import me.godard.grailed_app.R;
import me.godard.grailed_app.adapters.PhotosAdapter;

/**
 * Created by alexgodard on 1/10/16.
 */
public class MainActivity extends AppCompatActivity {

    //private Toolbar mToolbar;
    private TabLayout mTabLayout;
    private ViewPager mPager;
    public static MyPagerAdapter mAdapter;
    public static String browseRequestURL = "http://app.godard.me/listings/page/1?sorting=defa";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //mToolbar = (Toolbar) findViewById(R.id.app_bar);
        mPager = (ViewPager) findViewById(R.id.pager);
        mTabLayout = (TabLayout) findViewById(R.id.tab_layout);
        //setSupportActionBar(mToolbar);
        mAdapter = new MyPagerAdapter(getSupportFragmentManager());



        mPager.setAdapter(mAdapter);
        mTabLayout.setTabsFromPagerAdapter(mAdapter);

        mTabLayout.setupWithViewPager(mPager);
        mPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(mTabLayout));

        if (isNetworkAvailable()) {

        }
        else {
            Toast.makeText(this, getString(R.string.network_unavailable_message), Toast.LENGTH_LONG).show();
        }
    }




    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    public static void sortListings(int sort) {
        String param;
        switch (sort){
            case 0: param = "defa";
                break;
            case 1: param = "date";
                break;
            case 2: param = "lowp";
                break;
            case 3: param = "high";
                break;
            case 4: param = "most";
                break;
            default: param = "defa";
        }
        BrowseFragment.currentPage = 1;
        MainActivity.browseRequestURL = browseRequestURL.replace(browseRequestURL.substring(37, 49), "sorting=" + param).replace(browseRequestURL.substring(0, browseRequestURL.indexOf("?")), "http://app.godard.me/listings/page/1");
    }

    public static class MyFragment extends Fragment {
        public static final String ARG_PAGE = "arg_page";
        public MyFragment(){

        }

        public static MyFragment newInstance(int pageNumber){
            MyFragment myFragment = new MyFragment();
            Bundle arguments = new Bundle();
            arguments.putInt(ARG_PAGE, pageNumber);
            myFragment.setArguments(arguments);
            return myFragment;
        }

        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState){
            Bundle arguments = getArguments();
            int pageNumber = arguments.getInt(ARG_PAGE);
            TextView myText = new TextView(getActivity());
            myText.setText("Hello I am the text in side this Fragment " + pageNumber);
            myText.setGravity(Gravity.CENTER);
            return myText;
            //return super.onCreateView(inflater, container, savedInstanceState);
        }
    }

    private boolean isNetworkAvailable() {
        ConnectivityManager manager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo networkInfo = manager.getActiveNetworkInfo();
        boolean isAvailable = false;
        if (networkInfo != null && networkInfo.isConnected()) {
            isAvailable = true;
        }

        return isAvailable;
    }

}
class MyPagerAdapter extends FragmentStatePagerAdapter{
    public MyPagerAdapter(FragmentManager fm) {
        super(fm);
    }

    @Override
    public Fragment getItem(int position) {

        // New instance is used because MyFragment needs to have an empty constructor, therefore can not be overridden
        MainActivity.MyFragment myFragment = MainActivity.MyFragment.newInstance(position);
        //MainActivity.MyFragment myFragment = new MainActivity.MyFragment();

        // First tab is BrowseFragment, second is Filters
        switch (position) {
            case 0: return new BrowseFragment();
            case 1: return new FiltersFragment();
            default: return myFragment;
        }
    }

    @Override
    public int getCount() {
        return 2;
    }

    @Override
    public CharSequence getPageTitle(int position) {
        //return super.getPageTitle(position);
        switch (position){
            case 0: return "Browse";
            case 1: return "Filters";
            default: return "Tab " + position;
        }

    }
}