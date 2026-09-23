package defpackage;

import android.app.Application;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class w1 implements Runnable {
    public final /* synthetic */ int d;
    public Object e;
    public final Object f;

    public w1(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z) {
        this.d = 13;
        this.f = swipeDismissBehavior;
        this.e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rb0 rb0Var;
        la1 la1Var = null;
        int i = 0;
        switch (this.d) {
            case 0:
                u1 u1Var = (u1) this.e;
                y1 y1Var = (y1) this.f;
                tb0 tb0Var = y1Var.f;
                if (tb0Var != null && (rb0Var = tb0Var.e) != null) {
                    rb0Var.k(tb0Var);
                }
                View view = (View) y1Var.k;
                if (view != null && view.getWindowToken() != null) {
                    if (u1Var.b()) {
                        y1Var.v = u1Var;
                    } else if (u1Var.e != null) {
                        u1Var.d(0, 0, false, false);
                        y1Var.v = u1Var;
                    }
                }
                y1Var.x = null;
                return;
            case 1:
                ((g2) this.e).a = this.f;
                return;
            case 2:
                ((Application) this.e).unregisterActivityLifecycleCallbacks((g2) this.f);
                return;
            case 3:
                Object obj = this.f;
                Object obj2 = this.e;
                try {
                    Method method = h2.d;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        h2.e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e) {
                    if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                        throw e;
                    }
                    return;
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                    return;
                }
            case 4:
                mf0 mf0Var = (mf0) this.e;
                Typeface typeface = (Typeface) this.f;
                nf0 nf0Var = (nf0) mf0Var.d;
                if (nf0Var != null) {
                    nf0Var.A(typeface);
                    return;
                }
                return;
            case 5:
                ArrayList arrayList = (ArrayList) this.e;
                sv0 sv0Var = (sv0) this.f;
                if (arrayList.contains(sv0Var)) {
                    arrayList.remove(sv0Var);
                    c40.a(sv0Var.c.H, sv0Var.a);
                    return;
                }
                return;
            case 6:
                sb sbVarG = sb.g();
                String str = eo.e;
                StringBuilder sb = new StringBuilder("Scheduling work ");
                la1 la1Var2 = (la1) this.e;
                sb.append(la1Var2.a);
                sbVarG.c(str, sb.toString());
                ((eo) this.f).a.c(la1Var2);
                return;
            case 7:
                ((mc) this.e).z((m00) this.f);
                return;
            case 8:
                j40 j40Var = (j40) this.e;
                ep0 ep0Var = j40Var.e;
                m40 m40Var = (m40) this.f;
                RecyclerView recyclerView = m40Var.r;
                if (recyclerView == null || !recyclerView.t || j40Var.k || ep0Var.b() == -1) {
                    return;
                }
                ko0 itemAnimator = m40Var.r.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.f()) {
                    ArrayList arrayList2 = m40Var.p;
                    int size = arrayList2.size();
                    while (i < size) {
                        if (((j40) arrayList2.get(i)).l) {
                            i++;
                        }
                    }
                    m40Var.m.getClass();
                    ep0Var.getClass();
                    return;
                }
                m40Var.r.post(this);
                return;
            case 9:
                j60 j60Var = (j60) this.f;
                fl flVar = j60Var.f;
                while (true) {
                    try {
                        ((Runnable) this.e).run();
                    } catch (Throwable th2) {
                        jc1.I(yt.d, th2);
                    }
                    Runnable runnableC = j60Var.C();
                    if (runnableC == null) {
                        return;
                    }
                    this.e = runnableC;
                    i++;
                    if (i >= 16 && flVar.B(j60Var)) {
                        flVar.z(j60Var, this);
                        return;
                    }
                }
                break;
            case 10:
                ((pw) this.e).accept(this.f);
                return;
            case 11:
                ((mc) this.f).z((vu) this.e);
                return;
            case 12:
                try {
                    ((Runnable) this.f).run();
                    synchronized (((js0) this.e).h) {
                        ((js0) this.e).a();
                    }
                    return;
                } catch (Throwable th3) {
                    synchronized (((js0) this.e).h) {
                        ((js0) this.e).a();
                        throw th3;
                    }
                }
            case 13:
                b51 b51Var = ((SwipeDismissBehavior) this.f).a;
                if (b51Var == null || !b51Var.f()) {
                    return;
                }
                View view2 = (View) this.e;
                WeakHashMap weakHashMap = w41.a;
                view2.postOnAnimation(this);
                return;
            default:
                kl0 kl0Var = ((rx0) this.f).d.f;
                String str2 = (String) this.e;
                synchronized (kl0Var.k) {
                    try {
                        eb1 eb1VarC = kl0Var.c(str2);
                        if (eb1VarC != null) {
                            la1Var = eb1VarC.a;
                        }
                    } finally {
                    }
                }
                if (la1Var == null || !la1Var.c()) {
                    return;
                }
                synchronized (((rx0) this.f).f) {
                    ((rx0) this.f).i.put(jc1.B(la1Var), la1Var);
                    rx0 rx0Var = (rx0) this.f;
                    ((rx0) this.f).j.put(jc1.B(la1Var), v91.a(rx0Var.k, la1Var, (fl) rx0Var.e.f, rx0Var));
                }
                return;
        }
    }

    public /* synthetic */ w1(Object obj, Object obj2, int i, boolean z) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
    }

    public w1(un unVar, ArrayList arrayList, sv0 sv0Var) {
        this.d = 5;
        this.e = arrayList;
        this.f = sv0Var;
    }

    public /* synthetic */ w1(Object obj, int i, Object obj2) {
        this.d = i;
        this.f = obj;
        this.e = obj2;
    }

    public w1(m40 m40Var, j40 j40Var, int i) {
        this.d = 8;
        this.f = m40Var;
        this.e = j40Var;
    }
}
