
package com.yaso.photoenhancer;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.JavascriptInterface;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import android.os.Build;
import android.webkit.MimeTypeMap;
import android.widget.Toast;
import java.io.OutputStream;
import java.io.File;
import java.io.FileOutputStream;
import android.util.Base64;

public class MainActivity extends Activity {

    private WebView webView;

    public class DownloadBridge {
        @JavascriptInterface
        public void saveImage(String base64, String filename) {
            runOnUiThread(() -> {
                try {
                    String cleanBase64 = base64.substring(base64.indexOf(",") + 1);
                    byte[] bytes = Base64.decode(cleanBase64, Base64.DEFAULT);

                    String name = filename.replaceAll("[^a-zA-Z0-9._-]", "_");
                    if (!name.toLowerCase().endsWith(".jpg")) {
                        name += ".jpg";
                    }

                    OutputStream output;

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        ContentValues values = new ContentValues();
                        values.put(MediaStore.Images.Media.DISPLAY_NAME, name);
                        values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");
                        values.put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/YASO");

                        Uri uri = getContentResolver().insert(
                            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                            values
                        );

                        if (uri == null) {
                            throw new Exception("تعذر إنشاء ملف الصورة");
                        }

                        output = getContentResolver().openOutputStream(uri);
                    } else {
                        File folder = new File(
                            android.os.Environment.getExternalStoragePublicDirectory(
                                android.os.Environment.DIRECTORY_PICTURES
                            ),
                            "YASO"
                        );

                        if (!folder.exists()) folder.mkdirs();

                        File file = new File(folder, name);
                        output = new FileOutputStream(file);
                    }

                    if (output == null) throw new Exception("تعذر حفظ الصورة");

                    output.write(bytes);
                    output.close();

                    Toast.makeText(MainActivity.this,
                        "تم حفظ الصورة في Pictures/YASO",
                        Toast.LENGTH_LONG).show();

                } catch (Exception e) {
                    Toast.makeText(MainActivity.this,
                        "فشل حفظ الصورة: " + e.getMessage(),
                        Toast.LENGTH_LONG).show();
                }
            });
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        webView = new WebView(this);
        setContentView(webView);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);

        webView.addJavascriptInterface(new DownloadBridge(), "YASODownload");

        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient());

        webView.loadUrl("file:///android_asset/index.html");
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
    }
}
