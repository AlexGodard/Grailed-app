package me.godard.grailed_app.ui;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import me.godard.grailed_app.R;


/**
 * Created by alexgodard on 5/1/16.
 */
public class WebViewActivity extends Activity {

    private WebView webView;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_webview);

        webView = (WebView) findViewById(R.id.webview);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.loadUrl("http://grailed.com/listings/" + getIntent().getIntExtra("ID", 0));
        webView.setWebViewClient(new WebViewClient());

    }


}
