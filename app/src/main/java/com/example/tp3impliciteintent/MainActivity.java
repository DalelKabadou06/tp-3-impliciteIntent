package com.example.tp3impliciteintent;

import android.content.Intent;import android.net.Uri;import android.os.Bundle;import android.util.Log;import android.view.View;import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ShareCompat;import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
       private EditText mWebsiteEditText;
        private EditText mLocationEditText;
        private EditText mShareTextEditText;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            mWebsiteEditText = findViewById(R.id.website_edittext);
            mLocationEditText = findViewById(R.id.location_edittext);
            mShareTextEditText = findViewById(R.id.share_edittext);
        }


        public void openWeb(View view) {
            String url = mWebsiteEditText.getText().toString();
            Uri webpage = Uri.parse(url);

            Intent intent = new Intent(Intent.ACTION_VIEW, webpage);

            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                Log.d("ImplicitIntents", "Can't handle this!");
            }
        }


        public void openLocation(View view) {
            String loc = mLocationEditText.getText().toString();
            Uri addressUri = Uri.parse("geo:0,0?q=" + loc);

            Intent intent = new Intent(Intent.ACTION_VIEW, addressUri);

            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                Log.d("ImplicitIntents", "Can't handle this!");
            }
        }


        public void shareText(View view) {
            String txt = mShareTextEditText.getText().toString();
            String mimeType = "text/plain";

            ShareCompat.IntentBuilder
                    .from(this)
                    .setType(mimeType)
                    .setChooserTitle("Share this text with:")
                    .setText(txt)
                    .startChooser();
        }
    }
