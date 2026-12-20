package com.whatsappcrm.local;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private static final String STATUS_MESSAGE =
            "WhatsApp CRM — setup scaffold; WhatsApp not connected";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView statusView = new TextView(this);
        statusView.setText(STATUS_MESSAGE);
        statusView.setTextSize(18f);
        statusView.setTextColor(Color.rgb(17, 17, 17));
        statusView.setPadding(32, 32, 32, 32);
        statusView.setGravity(Gravity.CENTER);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.addView(statusView);

        setContentView(root);
    }
}
