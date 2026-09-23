package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import defpackage.a40;
import defpackage.ba1;
import defpackage.h60;
import defpackage.js0;
import defpackage.n9;
import defpackage.rx0;
import defpackage.sb;
import defpackage.vs;
import defpackage.w1;
import java.util.UUID;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class SystemForegroundService extends h60 {
    public static final String h = sb.i("SystemFgService");
    public boolean e;
    public rx0 f;
    public NotificationManager g;

    public final void b() {
        this.g = (NotificationManager) getApplicationContext().getSystemService("notification");
        rx0 rx0Var = new rx0(getApplicationContext());
        this.f = rx0Var;
        if (rx0Var.l != null) {
            sb.g().e(rx0.m, "A callback already exists.");
        } else {
            rx0Var.l = this;
        }
    }

    @Override // defpackage.h60, android.app.Service
    public final void onCreate() {
        super.onCreate();
        b();
    }

    @Override // defpackage.h60, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f.e();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        boolean z = this.e;
        String str = h;
        if (z) {
            sb.g().h(str, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f.e();
            b();
            this.e = false;
        }
        if (intent == null) {
            return 3;
        }
        rx0 rx0Var = this.f;
        rx0Var.getClass();
        String str2 = rx0.m;
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            sb.g().h(str2, "Started foreground service " + intent);
            rx0Var.e.d(new w1(rx0Var, 14, intent.getStringExtra("KEY_WORKSPEC_ID")));
            rx0Var.c(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            rx0Var.c(intent);
            return 3;
        }
        int i3 = 1;
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            sb.g().h(str2, "Stopping foreground service");
            SystemForegroundService systemForegroundService = rx0Var.l;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.e = true;
            sb.g().c(str, "Shutting down.");
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf(i2);
            return 3;
        }
        sb.g().h(str2, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        ba1 ba1Var = rx0Var.d;
        UUID uuidFromString = UUID.fromString(stringExtra);
        ba1Var.getClass();
        uuidFromString.getClass();
        vs vsVar = ba1Var.b.m;
        js0 js0Var = (js0) ba1Var.d.e;
        js0Var.getClass();
        a40.v(vsVar, "CancelWorkById", js0Var, new n9(ba1Var, i3, uuidFromString));
        return 3;
    }

    @Override // android.app.Service
    public final void onTimeout(int i) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.f.f(i, 2048);
    }

    public final void onTimeout(int i, int i2) {
        this.f.f(i, i2);
    }
}
