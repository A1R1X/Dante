package com.kiberportal.lite;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import defpackage.a40;
import defpackage.c31;
import defpackage.e2;
import defpackage.gg0;
import defpackage.ic;
import defpackage.ig;
import defpackage.j7;
import defpackage.ne;
import defpackage.o8;
import defpackage.pw0;
import defpackage.ry;
import defpackage.t4;
import defpackage.xw0;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class DiagnosticsActivity extends Activity {
    public static final /* synthetic */ int k = 0;
    public final Handler d = new Handler(Looper.getMainLooper());
    public final LinkedHashMap e = new LinkedHashMap();
    public FrameLayout f;
    public TextView g;
    public TextView h;
    public FrameLayout i;
    public boolean j;

    public static Object b(Class cls, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objInvoke = cls.getMethod("valueOf", String.class).invoke(null, str);
        objInvoke.getClass();
        return objInvoke;
    }

    public static String f(Throwable th) {
        String string;
        StackTraceElement stackTraceElement;
        StackTraceElement[] stackTrace = th.getStackTrace();
        stackTrace.getClass();
        int length = stackTrace.length;
        int i = 0;
        while (true) {
            string = null;
            if (i >= length) {
                stackTraceElement = null;
                break;
            }
            stackTraceElement = stackTrace[i];
            String className = stackTraceElement.getClassName();
            className.getClass();
            if (xw0.j0(className, "com.kiberportal.lite", false)) {
                break;
            }
            i++;
        }
        if (stackTraceElement == null) {
            StackTraceElement[] stackTrace2 = th.getStackTrace();
            stackTrace2.getClass();
            stackTraceElement = (StackTraceElement) o8.T(stackTrace2);
        }
        if (stackTraceElement != null) {
            StringBuilder sb = new StringBuilder(" @");
            String className2 = stackTraceElement.getClassName();
            className2.getClass();
            sb.append(pw0.F0(className2, '.', className2));
            sb.append('.');
            sb.append(stackTraceElement.getMethodName());
            sb.append(':');
            sb.append(stackTraceElement.getLineNumber());
            string = sb.toString();
        }
        if (string == null) {
            string = "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(th.getClass().getSimpleName());
        sb2.append(": ");
        String message = th.getMessage();
        if (message == null) {
            message = "-";
        }
        return gg0.i(sb2, message, string);
    }

    public final int a(int i) {
        return (int) (i * getResources().getDisplayMetrics().density);
    }

    public final void c(long j, ry ryVar, String str) {
        String str2;
        this.e.put(str, "...");
        e();
        c31 c31Var = new c31(false);
        c31Var.e = "ЗАВИС (>" + (j / 1000) + " с)";
        Thread thread = new Thread(new ic(ryVar, this, c31Var, 2));
        thread.setDaemon(true);
        thread.start();
        thread.join(j);
        LinkedHashMap linkedHashMap = this.e;
        synchronized (linkedHashMap) {
            str2 = (String) c31Var.e;
        }
        linkedHashMap.put(str, str2);
        e();
    }

    public final void d(long j, ry ryVar, String str) {
        LinkedHashMap linkedHashMap = this.e;
        linkedHashMap.put(str, "...");
        e();
        c31 c31Var = new c31(false);
        c31Var.e = "ЗАВИС — главный поток занят (>" + (j / 1000) + " с)";
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.d.post(new ic(c31Var, ryVar, countDownLatch, this));
        countDownLatch.await(j, TimeUnit.MILLISECONDS);
        linkedHashMap.put(str, c31Var.e);
        e();
    }

    public final void e() {
        Set setEntrySet = this.e.entrySet();
        setEntrySet.getClass();
        this.d.post(new t4(this, 4, ig.x0(setEntrySet, "\n", new j7(20), 30)));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFocusable(true);
        frameLayout.setFocusableInTouchMode(true);
        frameLayout.setOnClickListener(new ne(2, this));
        this.f = frameLayout;
        setContentView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(a(18), a(14), a(18), a(14));
        TextView textView = new TextView(this);
        textView.setText("NOVA — ДИАГНОСТИКА  1.0.0");
        textView.setTextColor(Color.parseColor("#7CFF7C"));
        textView.setTextSize(2, 22.0f);
        Typeface typeface = Typeface.MONOSPACE;
        textView.setTypeface(typeface);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText("собираю данные...");
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 18.0f);
        textView2.setTypeface(typeface);
        textView2.setLineSpacing(0.0f, 1.1f);
        this.g = textView2;
        linearLayout.addView(textView2);
        TextView textView3 = new TextView(this);
        textView3.setText("");
        textView3.setTextColor(Color.parseColor("#FFD166"));
        textView3.setTextSize(2, 16.0f);
        textView3.setTypeface(typeface);
        this.h = textView3;
        linearLayout.addView(textView3);
        FrameLayout frameLayout2 = this.f;
        if (frameLayout2 == null) {
            a40.H("root");
            throw null;
        }
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.addView(linearLayout);
        frameLayout2.addView(scrollView);
        FrameLayout frameLayout3 = this.f;
        if (frameLayout3 == null) {
            a40.H("root");
            throw null;
        }
        frameLayout3.requestFocus();
        Thread thread = new Thread(new e2(6, this));
        thread.setDaemon(true);
        thread.start();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            return super.onKeyDown(i, keyEvent);
        }
        FrameLayout frameLayout = this.i;
        if (frameLayout == null) {
            return true;
        }
        boolean z = this.j;
        this.j = !z;
        frameLayout.setVisibility(!z ? 0 : 8);
        return true;
    }
}
