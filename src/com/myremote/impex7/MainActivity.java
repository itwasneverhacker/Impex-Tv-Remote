package com.myremote.impex7;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.HandlerThread;
import android.hardware.ConsumerIrManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Vibrator;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashMap;

public class MainActivity extends Activity {
    // Pronto hex codes for remote 7
    private static final String[][] CODES = {
        {"power", "0000 006D 0022 0002 0155 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0690 0155 004C 0015 0E29"},
        {"mute", "0000 006D 0022 0002 0155 00AB 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0016 0015 0040 0015 0040 0015 0040 0015 0695 0155 004D 0015 0E34"},
        {"one", "0000 006D 0022 0002 0155 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0690 0155 004C 0015 0E2A"},
        {"two", "0000 006D 0022 0002 0155 00AB 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0040 0015 0040 0015 0691 0155 004D 0015 0E2D"},
        {"three", "0000 006D 0022 0002 0155 00AB 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0692 0155 004D 0015 0E2D"},
        {"four", "0000 006D 0022 0002 0155 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0040 0015 0690 0155 004C 0015 0E2A"},
        {"five", "0000 006D 0022 0002 0155 00AB 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0694 0155 004D 0015 0E33"},
        {"six", "0000 006D 0022 0002 0155 00AB 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0040 0015 0040 0015 0692 0155 004D 0015 0E2F"},
        {"seven", "0000 006D 0022 0002 0155 00AB 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0695 0155 004D 0015 0E34"},
        {"eight", "0000 006D 0022 0002 0154 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0040 0015 0690 0154 004C 0015 0E27"},
        {"nine", "0000 006D 0022 0002 0155 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 068F 0154 004C 0015 0E28"},
        {"epg", "0000 006D 0022 0002 0155 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0690 0155 004C 0015 0E2A"},
        {"zero", "0000 006D 0022 0002 0154 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0016 0015 0040 0015 0040 0015 0040 0015 068F 0154 004C 0015 0E28"},
        {"source", "0000 006D 0022 0002 0155 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0016 0015 0040 0015 0690 0154 004C 0015 0E29"},
        {"volup", "0000 006D 0022 0002 0155 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0040 0015 0040 0015 0016 0015 0040 0015 068F 0154 004C 0015 0E28"},
        {"voldown", "0000 006D 0022 0002 0154 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0040 0015 0016 0015 0040 0015 068F 0154 004C 0015 0E27"},
        {"chup", "0000 006D 0022 0002 0154 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0040 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0690 0154 004C 0015 0E29"},
        {"chdown", "0000 006D 0022 0002 0155 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0690 0154 004C 0015 0E2A"},
        {"voice", "0000 006D 0022 0002 0155 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0690 0155 004C 0015 0E2A"},
        {"home", "0000 006D 0022 0002 0154 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0690 0154 004C 0015 0E29"},
        {"menu", "0000 006D 0022 0002 0155 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0016 0015 0040 0015 0694 0155 004C 0015 0E2E"},
        {"info", "0000 006D 0022 0002 0155 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0694 0155 004C 0015 0E2D"},
        {"up", "0000 006D 0022 0002 0154 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0693 0154 004C 0015 0E2A"},
        {"left", "0000 006D 0022 0002 0154 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0016 0015 0040 0015 068F 0154 004C 0015 0E27"},
        {"ok", "0000 006D 0022 0002 0154 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 068F 0154 004C 0015 0E26"},
        {"right", "0000 006D 0022 0002 0155 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0690 0154 004C 0015 0E29"},
        {"down", "0000 006D 0022 0002 0155 00AB 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0692 0155 004D 0015 0E2E"},
        {"back", "0000 006D 0022 0002 0155 00AB 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0692 0155 004D 0015 0E2F"},
        {"exit", "0000 006D 0022 0002 0155 00AB 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0694 0155 004D 0015 0E31"},
        {"b4", "0000 006D 0022 0002 0154 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 068F 0154 004C 0015 0E29"},
        {"b5", "0000 006D 0022 0002 0155 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 068F 0154 004C 0015 0E28"},
        {"b6", "0000 006D 0022 0002 0155 00AA 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0690 0155 004C 0015 0E2A"},
        {"b7", "0000 006D 0022 0002 0155 00AB 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0016 0015 0040 0015 0016 0015 0040 0015 0695 0155 004D 0015 0E34"},
        {"b8", "0000 006D 0022 0002 0156 00AB 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0016 0015 0040 0015 0696 0156 004D 0015 0E37"},
        {"b13", "0000 006C 0022 0002 0157 00AC 0015 0016 0015 0017 0015 0017 0015 0040 0015 0017 0015 0017 0015 0017 0015 0040 0015 0016 0015 0017 0015 0017 0015 0017 0015 0040 0015 0017 0015 0017 0015 0040 0015 0040 0015 0017 0015 0040 0015 0040 0015 0040 0015 0017 0015 0017 0015 0017 0015 0017 0015 0040 0015 0017 0015 0017 0015 0017 0015 0040 0015 0040 0015 0040 0015 069E 0157 004D 0015 0E46"},
        {"b14", "0000 006D 0022 0002 0156 00AC 0015 0016 0015 0017 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0017 0015 0017 0015 0017 0015 0017 0015 0040 0015 0017 0015 0017 0015 0040 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0016 0015 0017 0015 0017 0015 0040 0015 0016 0015 0017 0015 0017 0015 0017 0015 0040 0015 0040 0015 0040 0015 069C 0156 004D 0015 0E40"},
        {"b15", "0000 006D 0022 0002 0155 00AB 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0699 0155 004D 0015 0E38"},
        {"b16", "0000 006D 0022 0002 0156 00AB 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0040 0015 0016 0015 0016 0015 0016 0015 0040 0015 0040 0015 0040 0015 0699 0156 004D 0015 0E39"}
    };

    // Each key is "id:label"; "-" leaves an empty space
    private static final String[][] ROWS = {
        {"power:", "-", "mute:MUTE"},
        {"one:1", "two:2", "three:3"},
        {"four:4", "five:5", "six:6"},
        {"seven:7", "eight:8", "nine:9"},
        {"epg:EPG", "zero:0", "source:SOURCE"},
        {"volup:VOL +", "voice:MIC", "chup:CH +"},
        {"voldown:VOL \u2212", "home:HOME", "chdown:CH \u2212"},
        {"menu:MENU", "up:\u25B2", "info:INFO"},
        {"left:\u25C0", "ok:OK", "right:\u25B6"},
        {"back:BACK", "down:\u25BC", "exit:"},
        {"b4:MEDIA"},
        {"b5:AUDIO", "b6:SUB", "b7:ASPECT", "b8:TEXT"},
        {"b13:", "b14:", "b15:", "b16:"},
    };

    private static final int HOLD_MS = 1000;   // hold this long to start repeating
    private static final int REPEAT_MS = 100;  // pause between repeated signals

    private final HashMap<String, String> codes = new HashMap<String, String>();
    private final Handler ui = new Handler();
    private HandlerThread irThread;
    private Handler irHandler;
    private volatile Runnable active;
    private ConsumerIrManager ir;
    private Vibrator vibrator;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        ir = (ConsumerIrManager) getSystemService(Context.CONSUMER_IR_SERVICE);
        vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
        for (String[] c : CODES) codes.put(c[0], c[1]);
        irThread = new HandlerThread("ir");
        irThread.start();
        irHandler = new Handler(irThread.getLooper());

        LinearLayout remote = new LinearLayout(this);
        remote.setOrientation(LinearLayout.VERTICAL);
        for (String[] row : ROWS) {
            LinearLayout line = new LinearLayout(this);
            for (String spec : row) {
                View v = spec.equals("-") ? new View(this) : key(spec);
                line.addView(v, new LinearLayout.LayoutParams(0, -1, 1));
            }
            remote.addView(line, new LinearLayout.LayoutParams(-1, 0, 1));
        }
        LinearLayout root = new LinearLayout(this);
        root.setBackgroundColor(Color.BLACK);
        root.setGravity(Gravity.CENTER);
        root.setPadding(0, dp(4), 0, dp(4));
        int width = getResources().getDisplayMetrics().widthPixels - dp(24);
        root.addView(remote, new LinearLayout.LayoutParams(width, -1));
        getWindow().setStatusBarColor(Color.BLACK);
        getWindow().setNavigationBarColor(Color.BLACK);
        setContentView(root);
        // Keep the display on while the app is open
        getWindow().addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        // Stop Android / MIUI dark mode from recolouring the buttons (Android 10+)
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            try {
                View.class.getMethod("setForceDarkAllowed", boolean.class)
                        .invoke(getWindow().getDecorView(), false);
            } catch (Exception ignored) {
            }
        }
        if (ir == null || !ir.hasIrEmitter()) {
            new android.app.AlertDialog.Builder(this)
                    .setTitle("No IR blaster")
                    .setMessage("This app will not work without an IR blaster.")
                    .setPositiveButton("OK", null)
                    .show();
        }
    }

    private class Key extends View {
        private final String id, label;
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

        Key(String id, String label) {
            super(MainActivity.this);
            this.id = id;
            this.label = label;
            setClickable(true);
            setContentDescription(id.equals("exit") ? "screenshot" : label.length() > 0 ? label : id);
        }

        float radius() {
            float r = Math.min(Math.min(getWidth(), getHeight()) / 2f - dp(3), dp(36));
            return id.startsWith("b1") ? r * 0.75f : r;   // colour keys are smaller
        }

        float half() {
            return id.equals("b4") ? radius() * 2.2f : radius();   // MEDIA is a wide pill
        }

        // True only when the touch is on the drawn button (circle or pill)
        boolean hit(float px, float py) {
            float r = radius();
            float dx = Math.max(Math.abs(px - getWidth() / 2f) - (half() - r), 0);
            float dy = Math.abs(py - getHeight() / 2f);
            return dx * dx + dy * dy <= r * r;
        }

        @Override
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            invalidate();
        }

        @Override
        protected void onDraw(Canvas c) {
            float x = getWidth() / 2f, y = getHeight() / 2f;
            float r = radius();
            float half = half();
            RectF box = new RectF(x - half, y - r, x + half, y + r);

            int fill = 0xFF1E1E20;
            if (id.equals("power") || id.equals("b13")) fill = 0xFFC62828;
            else if (id.equals("b14")) fill = 0xFF2E7D32;
            else if (id.equals("b15")) fill = 0xFFF9A825;
            else if (id.equals("b16")) fill = 0xFF283593;
            else if (id.equals("ok")) fill = 0xFF333338;
            if (isPressed()) {
                // blend the button colour 35% towards gray
                fill = Color.rgb((Color.red(fill) * 65 + 128 * 35) / 100,
                        (Color.green(fill) * 65 + 128 * 35) / 100,
                        (Color.blue(fill) * 65 + 128 * 35) / 100);
            }
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(fill);
            c.drawRoundRect(box, r, r, paint);

            if (isPressed()) {
                // thin white ring just outside the button, with its own stroke-only paint
                Paint ring = new Paint(Paint.ANTI_ALIAS_FLAG);
                ring.setStyle(Paint.Style.STROKE);
                ring.setStrokeWidth(dp(1));
                ring.setColor(Color.WHITE);
                float gap = dp(2);
                c.drawRoundRect(new RectF(box.left - gap, box.top - gap, box.right + gap, box.bottom + gap),
                        r + gap, r + gap, ring);
            }

            paint.setColor(Color.WHITE);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(dp(2));
            if (id.equals("power")) {
                c.drawCircle(x, y, r * 0.42f, paint);
            } else if (id.equals("exit")) {       // camera icon
                float s = r * 0.5f;
                c.drawRoundRect(new RectF(x - s, y - s * 0.5f, x + s, y + s * 0.75f), dp(2), dp(2), paint);
                c.drawLine(x - s * 0.4f, y - s * 0.8f, x + s * 0.4f, y - s * 0.8f, paint);
                c.drawCircle(x, y + s * 0.12f, s * 0.33f, paint);
            } else {
                paint.setStyle(Paint.Style.FILL);
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setTextSize(r * (label.length() <= 2 ? 0.75f : 0.45f));
                float w = paint.measureText(label);
                if (w > half * 1.7f) paint.setTextSize(paint.getTextSize() * half * 1.7f / w);
                c.drawText(label, x, y - (paint.ascent() + paint.descent()) / 2, paint);
            }
        }
    }

    private View key(String spec) {
        int colon = spec.indexOf(':');
        final String id = spec.substring(0, colon);
        final Key key = new Key(id, spec.substring(colon + 1));
        final Runnable release = new Runnable() {
            public void run() { key.setPressed(false); }
        };
        // Used by accessibility services; normal touches are handled below
        key.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { press(id); }
        });
        key.setOnTouchListener(new View.OnTouchListener() {
            private Runnable mine;

            public boolean onTouch(View view, MotionEvent e) {
                int a = e.getActionMasked();
                // Ignore touches that start outside the drawn button
                if (a == MotionEvent.ACTION_DOWN && !key.hit(e.getX(), e.getY())) return true;
                if (a == MotionEvent.ACTION_DOWN) {
                    ui.removeCallbacks(release);
                    view.setPressed(true);
                    stopRepeat();
                    press(id);
                    // Power never repeats, so a long press cannot toggle the TV off and on
                    if (!id.equals("power")) {
                        mine = new Runnable() {
                            public void run() {
                                if (active != this) return;
                                send(id);
                                irHandler.postDelayed(this, REPEAT_MS);
                            }
                        };
                        active = mine;
                        irHandler.postDelayed(mine, HOLD_MS);
                    }
                } else if (a == MotionEvent.ACTION_UP || a == MotionEvent.ACTION_CANCEL) {
                    if (active == mine) stopRepeat();
                    ui.postDelayed(release, 120);   // keep the outline visible on quick taps
                }
                return true;
            }
        });
        return key;
    }

    private void press(final String id) {
        if (ir == null || !ir.hasIrEmitter()) {
            return;
        }
        vibrator.vibrate(40);
        irHandler.post(new Runnable() {
            public void run() { send(id); }
        });
    }

    private void stopRepeat() {
        Runnable r = active;
        active = null;
        if (r != null) irHandler.removeCallbacks(r);
    }

    @Override
    protected void onPause() {
        super.onPause();
        stopRepeat();
    }

    @Override
    protected void onDestroy() {
        irThread.quitSafely();
        super.onDestroy();
    }

    private void send(String id) {
        if (ir == null || !ir.hasIrEmitter()) return;
        String[] w = codes.get(id).split("\\s+");
        int frequency = (int) (1000000.0 / (Integer.parseInt(w[1], 16) * 0.241246));
        int unit = 1000000 / frequency;
        int[] pattern = new int[w.length - 4];
        for (int i = 4; i < w.length; i++) pattern[i - 4] = Integer.parseInt(w[i], 16) * unit;
        ir.transmit(frequency, pattern);
    }

    private int dp(int v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }
}
