package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import defpackage.h60;
import defpackage.qx0;
import defpackage.sb;
import defpackage.x61;
import defpackage.y61;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class SystemAlarmService extends h60 {
    public static final String g = sb.i("SystemAlarmService");
    public qx0 e;
    public boolean f;

    public final void b() {
        this.f = true;
        sb.g().c(g, "All commands completed in dispatcher");
        String str = x61.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (y61.a) {
            linkedHashMap.putAll(y61.b);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str2 = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                sb.g().k(x61.a, "WakeLock held for " + str2);
            }
        }
        stopSelf();
    }

    @Override // defpackage.h60, android.app.Service
    public final void onCreate() {
        super.onCreate();
        qx0 qx0Var = new qx0(this);
        this.e = qx0Var;
        if (qx0Var.l != null) {
            sb.g().e(qx0.n, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            qx0Var.l = this;
        }
        this.f = false;
    }

    @Override // defpackage.h60, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f = true;
        qx0 qx0Var = this.e;
        qx0Var.getClass();
        sb.g().c(qx0.n, "Destroying SystemAlarmDispatcher");
        qx0Var.g.f(qx0Var);
        qx0Var.l = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.f) {
            sb.g().h(g, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            qx0 qx0Var = this.e;
            qx0Var.getClass();
            sb sbVarG = sb.g();
            String str = qx0.n;
            sbVarG.c(str, "Destroying SystemAlarmDispatcher");
            qx0Var.g.f(qx0Var);
            qx0Var.l = null;
            qx0 qx0Var2 = new qx0(this);
            this.e = qx0Var2;
            if (qx0Var2.l != null) {
                sb.g().e(str, "A completion listener for SystemAlarmDispatcher already exists.");
            } else {
                qx0Var2.l = this;
            }
            this.f = false;
        }
        if (intent == null) {
            return 3;
        }
        this.e.a(intent, i2);
        return 3;
    }
}
