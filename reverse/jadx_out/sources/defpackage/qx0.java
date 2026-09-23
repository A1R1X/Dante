package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qx0 implements tu {
    public static final String n = sb.i("SystemAlarmDispatcher");
    public final Context d;
    public final vx0 e;
    public final ra1 f;
    public final kl0 g;
    public final ba1 h;
    public final yg i;
    public final ArrayList j;
    public Intent k;
    public SystemAlarmService l;
    public final mo m;

    public qx0(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.d = applicationContext;
        bl0 bl0Var = new bl0(new om(2));
        ba1 ba1VarA = ba1.a(systemAlarmService);
        ai aiVar = ba1VarA.b;
        this.h = ba1VarA;
        this.i = new yg(applicationContext, aiVar.d, bl0Var);
        this.f = new ra1(aiVar.g);
        kl0 kl0Var = ba1VarA.f;
        this.g = kl0Var;
        vx0 vx0Var = ba1VarA.d;
        this.e = vx0Var;
        this.m = new mo(kl0Var, vx0Var);
        kl0Var.a(this);
        this.j = new ArrayList();
        this.k = null;
    }

    public static void b() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        s7.q("Needs to be invoked on the main thread.");
    }

    public final void a(Intent intent, int i) {
        sb sbVarG = sb.g();
        String str = n;
        sbVarG.c(str, "Adding command " + intent + " (" + i + ")");
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            sb.g().k(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            b();
            synchronized (this.j) {
                try {
                    ArrayList arrayList = this.j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) obj).getAction())) {
                            return;
                        }
                    }
                } finally {
                }
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.j) {
            try {
                boolean zIsEmpty = this.j.isEmpty();
                this.j.add(intent);
                if (zIsEmpty) {
                    c();
                }
            } finally {
            }
        }
    }

    public final void c() {
        b();
        PowerManager.WakeLock wakeLockA = x61.a(this.d, "ProcessCommand");
        try {
            wakeLockA.acquire();
            this.h.d.d(new px0(this, 0));
        } finally {
            wakeLockA.release();
        }
    }

    @Override // defpackage.tu
    public final void d(aa1 aa1Var, boolean z) {
        da1 da1Var = (da1) this.e.h;
        String str = yg.i;
        Intent intent = new Intent(this.d, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        yg.c(intent, aa1Var);
        da1Var.execute(new n6(this, intent, 0, 4));
    }
}
