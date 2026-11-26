package com.example.test261119;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Random;

public class CounterListener implements View.OnClickListener {
    private TextView tv;
    static int count;
    private boolean isInc;
    Button btn;

    public static void deposit(int depositValue, View v, TextView tv) {
        if (depositValue > 0) {
            Random random = new Random();
            count -= depositValue;
            tv.setText(count + "");
            boolean is_winner = random.nextBoolean();
            Toast.makeText(v.getContext(), "Rolling...", Toast.LENGTH_SHORT).show();
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            if (is_winner) {
                count += Math.abs(depositValue) * 2;
                tv.setText(count + "");
            }
            Toast.makeText(v.getContext(), is_winner ? "You won!" : "Looser hahaha", Toast.LENGTH_SHORT).show();
        } else Toast.makeText(v.getContext(), "Invalid bet! Click to have more", Toast.LENGTH_SHORT).show();
    }

    public CounterListener(TextView tv, boolean isInc, Button btn) {
        this.tv = tv;
        this.isInc = isInc;
        this.btn = btn;
    }

    @Override
    public void onClick(View v) {
        if (isInc) {
            count++;
        } else count--;
        Random random = new Random();
        this.btn.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(String.format("#%06X", random.nextInt(0xFFFFFF)))));
        tv.setText(count + "");

    }
}
