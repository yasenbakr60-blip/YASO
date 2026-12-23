package com.yaso.photoenhancer;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import android.util.Base64;

import java.io.OutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Locale;

public class MainActivity extends Activity {
    private static final int FILE_CHOOSER_REQUEST = 1001;
    private WebView webView;
    private ValueCallback<Uri[]> filePathCallback;

    public class DownloadBridge {
        @JavascriptInterface
        public void saveImage(String base64, String filename) {
            runOnUiThread(() -> {
                try {
                    if (base64 == null || base64.isEmpty()) {
                        throw new Exception("بيانات الصورة فارغة");
                    }

                    int comma = base64.indexOf(",");
                    String encoded = comma >= 0
                            ? base64.substring(comma + 1)
                            : base64;

                    byte[] bytes = Base64.decode(encoded, Base64.DEFAULT);

                    String safeName = filename == null
                            ? "YASO.jpg"
                            : filename.replaceAll("[^a-zA-Z0-9._-]", "_");

                    if (!safeName.toLowerCase(Locale.ROOT).endsWith(".jpg")) {
                        safeName += ".jpg";
                    }

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        ContentValues values = new ContentValues();
                        values.put(MediaStore.Images.Media.DISPLAY_NAME, safeName);
                        values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");
                        values.put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/YASO");
                        values.put(MediaStore.Images.Media.IS_PENDING, 1);

                        Uri uri = getContentResolver().insert(
                                MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                                values
                        );

                        if (uri == null) {
                            throw new Exception("تعذر إنشاء ملف الصورة");
                        }

                        try (OutputStream output =
                                     getContentResolver().openOutputStream(uri)) {
                            if (output == null) {
                                throw new Exception("تعذر فتح ملف الصورة");
                            }

                            output.write(bytes);
                            output.flush();
                        }

                        ContentValues complete = new ContentValues();
                        complete.put(MediaStore.Images.Media.IS_PENDING, 0);
                        getContentResolver().update(uri, complete, null, null);

                        Toast.makeText(
                                MainActivity.this,
                                "تم حفظ الصورة في المعرض داخل Pictures/YASO",
                                Toast.LENGTH_LONG
                        ).show();

                    } else {
                        File base = getExternalFilesDir(
                                android.os.Environment.DIRECTORY_PICTURES
                        );

                        if (base == null) {
                            throw new Exception("مساحة التخزين غير متاحة");
                        }

                        File folder = new File(base, "YASO");

                        if (!folder.exists() && !folder.mkdirs()) {
                            throw new Exception("تعذر إنشاء مجلد الحفظ");
                        }

                        File file = new File(folder, safeName);

                        try (FileOutputStream output = new FileOutputStream(file)) {
                            output.write(bytes);
                            output.flush();
                        }

                        Toast.makeText(
                                MainActivity.this,
                                "تم الحفظ داخل مجلد صور التطبيق YASO",
                                Toast.LENGTH_LONG
                        ).show();
                    }

                } catch (Exception e) {
                    Toast.makeText(
                            MainActivity.this,
                            "فشل حفظ الصورة: " + e.getMessage(),
                            Toast.LENGTH_LONG
                    ).show();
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

        webView.addJavascriptInterface(
                new DownloadBridge(),
                "YASODownload"
        );

        webView.setWebViewClient(new WebViewClient());

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onShowFileChooser(
                    WebView view,
                    ValueCallback<Uri[]> callback,
                    FileChooserParams params) {

                if (filePathCallback != null) {
                    filePathCallback.onReceiveValue(null);
                }

                filePathCallback = callback;

                Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
                intent.addCategory(Intent.CATEGORY_OPENABLE);
                intent.setType("image/*");

                try {
                    startActivityForResult(
                            Intent.createChooser(intent, "اختار صورة"),
                            FILE_CHOOSER_REQUEST
                    );
                    return true;

                } catch (Exception e) {
                    filePathCallback.onReceiveValue(null);
                    filePathCallback = null;

                    Toast.makeText(
                            MainActivity.this,
                            "تعذر فتح معرض الصور",
                            Toast.LENGTH_SHORT
                    ).show();

                    return false;
                }
            }
        });

        webView.loadUrl("file:///android_asset/index.html");
    }

    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == FILE_CHOOSER_REQUEST && filePathCallback != null) {
            Uri[] result = null;

            if (resultCode == Activity.RESULT_OK
                    && data != null
                    && data.getData() != null) {
                result = new Uri[]{data.getData()};
            }

            filePathCallback.onReceiveValue(result);
            filePathCallback = null;
        }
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
        if (filePathCallback != null) {
            filePathCallback.onReceiveValue(null);
            filePathCallback = null;
        }

        if (webView != null) {
            webView.destroy();
            webView = null;
        }

        super.onDestroy();
    }
}
