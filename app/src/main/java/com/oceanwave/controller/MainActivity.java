package com.oceanwave.controller;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.hardware.ConsumerIrManager;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Read-only IR hardware check. This app never calls transmit(). */
public class MainActivity extends Activity {
    private static final int NAVY = Color.rgb(7, 13, 31);
    private static final int CARD = Color.rgb(17, 28, 56);
    private static final int BLUE = Color.rgb(100, 181, 246);
    private static final int SOFT = Color.rgb(184, 197, 222);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(NAVY);
        getWindow().setNavigationBarColor(NAVY);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(24), dp(32), dp(24), dp(24));

        page.addView(text("OCEAN WAVE CONTROLLER", 22, Color.WHITE, true));
        page.addView(text("IR HARDWARE DIAGNOSTIC", 14, BLUE, false));

        ConsumerIrManager ir = null;
        String service;
        String emitter = "NOT DETECTED";
        String ranges;
        boolean hasEmitter = false;

        try {
            ir = (ConsumerIrManager) getSystemService(Context.CONSUMER_IR_SERVICE);
            service = ir != null ? "Available" : "Not available";
        } catch (Exception e) {
            service = "Error: " + e.getClass().getSimpleName();
        }

        if (ir != null) {
            try {
                hasEmitter = ir.hasIrEmitter();
                if (hasEmitter) emitter = "DETECTED";
            } catch (Exception e) {
                emitter = "NOT DETECTED (check failed: " + e.getClass().getSimpleName() + ")";
            }
        }

        if (!hasEmitter) {
            ranges = "No ranges to show because no IR emitter was detected.";
        } else {
            ranges = readRanges(ir);
        }

        addCard(page, "IR service", service, Color.WHITE);
        addCard(page, "IR emitter", emitter,
                hasEmitter ? Color.rgb(129, 230, 170) : Color.rgb(255, 171, 145));
        addCard(page, "Supported carrier ranges", ranges, Color.WHITE);

        page.addView(text("These ranges are what your phone can transmit. They are not "
                + "necessarily the exact frequency used by the lamp's original remote.",
                14, SOFT, false));
        page.addView(text("This application only checks IR hardware capability. "
                + "It does not transmit signals.", 13, BLUE, false));

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(NAVY);
        scroll.setFillViewport(true);
        scroll.addView(page);
        setContentView(scroll);
    }

    private String readRanges(ConsumerIrManager ir) {
        try {
            ConsumerIrManager.CarrierFrequencyRange[] list = ir.getCarrierFrequencies();
            if (list == null || list.length == 0) {
                return "Android did not report any ranges. This does not prove the "
                        + "emitter is faulty; the phone's software may not provide them.";
            }
            StringBuilder out = new StringBuilder();
            for (ConsumerIrManager.CarrierFrequencyRange r : list) {
                if (r == null) continue;
                if (out.length() > 0) out.append('\n');
                out.append(r.getMinFrequency()).append(" Hz to ")
                   .append(r.getMaxFrequency()).append(" Hz");
            }
            return out.length() > 0 ? out.toString() : "Android returned only empty entries.";
        } catch (Exception e) {
            return "Could not read ranges: " + e.getClass().getSimpleName();
        }
    }

    private void addCard(LinearLayout page, String title, String value, int color) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(16), dp(10), dp(16), dp(10));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(CARD);
        bg.setCornerRadius(dp(12));
        card.setBackground(bg);
        card.addView(text(title, 14, BLUE, false));
        card.addView(text(value, 18, color, true));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(0, dp(12), 0, dp(4));
        page.addView(card, lp);
    }

    private TextView text(String value, int sp, int color, boolean bold) {
        TextView v = new TextView(this);
        v.setText(value);
        v.setTextSize(sp);
        v.setTextColor(color);
        v.setPadding(0, dp(4), 0, dp(4));
        if (bold) v.setTypeface(Typeface.DEFAULT_BOLD);
        return v;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
