package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class rx0 implements df0, tu {
    public static final String m = sb.i("SystemFgDispatcher");
    public final ba1 d;
    public final vx0 e;
    public final Object f = new Object();
    public aa1 g;
    public final LinkedHashMap h;
    public final HashMap i;
    public final HashMap j;
    public final s00 k;
    public SystemForegroundService l;

    public rx0(Context context) {
        ba1 ba1VarA = ba1.a(context);
        this.d = ba1VarA;
        this.e = ba1VarA.d;
        this.g = null;
        this.h = new LinkedHashMap();
        this.j = new HashMap();
        this.i = new HashMap();
        this.k = new s00(ba1VarA.j);
        ba1VarA.f.a(this);
    }

    public static Intent a(Context context, aa1 aa1Var, zw zwVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", aa1Var.a);
        intent.putExtra("KEY_GENERATION", aa1Var.b);
        intent.putExtra("KEY_NOTIFICATION_ID", zwVar.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", zwVar.b);
        intent.putExtra("KEY_NOTIFICATION", zwVar.c);
        return intent;
    }

    @Override // defpackage.df0
    public final void b(la1 la1Var, ak akVar) {
        if (akVar instanceof zj) {
            String str = la1Var.a;
            sb.g().c(m, "Constraints unmet for WorkSpec " + str);
            aa1 aa1VarB = jc1.B(la1Var);
            int i = ((zj) akVar).a;
            ba1 ba1Var = this.d;
            ba1Var.d.d(new jw0(ba1Var.f, new iw0(aa1VarB), true, i));
        }
    }

    public final void c(Intent intent) {
        if (this.l == null) {
            s7.q("handleNotify was called on the destroyed dispatcher");
            return;
        }
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        aa1 aa1Var = new aa1(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        sb.g().c(m, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null) {
            s7.h("Notification passed in the intent was null.");
            return;
        }
        zw zwVar = new zw(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.h;
        linkedHashMap.put(aa1Var, zwVar);
        zw zwVar2 = (zw) linkedHashMap.get(this.g);
        if (zwVar2 == null) {
            this.g = aa1Var;
        } else {
            this.l.g.notify(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    i |= ((zw) ((Map.Entry) it.next()).getValue()).b;
                }
                zwVar = new zw(zwVar2.a, zwVar2.c, i);
            } else {
                zwVar = zwVar2;
            }
        }
        SystemForegroundService systemForegroundService = this.l;
        int i2 = zwVar.a;
        int i3 = zwVar.b;
        Notification notification2 = zwVar.c;
        systemForegroundService.getClass();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 31) {
            sx0.b(systemForegroundService, i2, notification2, i3);
        } else if (i4 >= 29) {
            sx0.a(systemForegroundService, i2, notification2, i3);
        } else {
            systemForegroundService.startForeground(i2, notification2);
        }
    }

    @Override // defpackage.tu
    public final void d(aa1 aa1Var, boolean z) {
        Map.Entry entry;
        synchronized (this.f) {
            try {
                d50 d50Var = ((la1) this.i.remove(aa1Var)) != null ? (d50) this.j.remove(aa1Var) : null;
                if (d50Var != null) {
                    d50Var.i(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zw zwVar = (zw) this.h.remove(aa1Var);
        if (aa1Var.equals(this.g)) {
            if (this.h.size() > 0) {
                Iterator it = this.h.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.g = (aa1) entry.getKey();
                if (this.l != null) {
                    zw zwVar2 = (zw) entry.getValue();
                    SystemForegroundService systemForegroundService = this.l;
                    int i = zwVar2.a;
                    int i2 = zwVar2.b;
                    Notification notification = zwVar2.c;
                    systemForegroundService.getClass();
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 31) {
                        sx0.b(systemForegroundService, i, notification, i2);
                    } else if (i3 >= 29) {
                        sx0.a(systemForegroundService, i, notification, i2);
                    } else {
                        systemForegroundService.startForeground(i, notification);
                    }
                    this.l.g.cancel(zwVar2.a);
                }
            } else {
                this.g = null;
            }
        }
        SystemForegroundService systemForegroundService2 = this.l;
        if (zwVar == null || systemForegroundService2 == null) {
            return;
        }
        sb.g().c(m, "Removing Notification (id: " + zwVar.a + ", workSpecId: " + aa1Var + ", notificationType: " + zwVar.b);
        systemForegroundService2.g.cancel(zwVar.a);
    }

    public final void e() {
        this.l = null;
        synchronized (this.f) {
            try {
                Iterator it = this.j.values().iterator();
                while (it.hasNext()) {
                    ((d50) it.next()).i(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.d.f.f(this);
    }

    public final void f(int i, int i2) {
        sb.g().h(m, "Foreground service timed out, FGS type: " + i2);
        for (Map.Entry entry : this.h.entrySet()) {
            if (((zw) entry.getValue()).b == i2) {
                aa1 aa1Var = (aa1) entry.getKey();
                ba1 ba1Var = this.d;
                ba1Var.d.d(new jw0(ba1Var.f, new iw0(aa1Var), true, -128));
            }
        }
        SystemForegroundService systemForegroundService = this.l;
        if (systemForegroundService != null) {
            systemForegroundService.e = true;
            sb.g().c(SystemForegroundService.h, "Shutting down.");
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf(i);
        }
    }
}
