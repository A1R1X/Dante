package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import java.util.HashSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class g5 {
    public Object a;
    public Object b;

    public g5(sv0 sv0Var, oc ocVar) {
        this.a = sv0Var;
        this.b = ocVar;
    }

    public void c() {
        f5 f5Var = (f5) this.a;
        if (f5Var != null) {
            try {
                ((j5) this.b).n.unregisterReceiver(f5Var);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public void d() {
        sv0 sv0Var = (sv0) this.a;
        oc ocVar = (oc) this.b;
        HashSet hashSet = sv0Var.e;
        if (hashSet.remove(ocVar) && hashSet.isEmpty()) {
            sv0Var.b();
        }
    }

    public abstract IntentFilter e();

    public abstract int f();

    public MenuItem g(MenuItem menuItem) {
        if (!(menuItem instanceof gx0)) {
            return menuItem;
        }
        gx0 gx0Var = (gx0) menuItem;
        if (((zu0) this.b) == null) {
            this.b = new zu0();
        }
        MenuItem menuItem2 = (MenuItem) ((zu0) this.b).getOrDefault(gx0Var, null);
        if (menuItem2 != null) {
            return menuItem2;
        }
        bc0 bc0Var = new bc0((Context) this.a, gx0Var);
        ((zu0) this.b).put(gx0Var, bc0Var);
        return bc0Var;
    }

    public abstract void h();

    public void i() {
        c();
        IntentFilter intentFilterE = e();
        if (intentFilterE.countActions() == 0) {
            return;
        }
        if (((f5) this.a) == null) {
            this.a = new f5(0, this);
        }
        ((j5) this.b).n.registerReceiver((f5) this.a, intentFilterE);
    }

    public g5(Context context) {
        this.a = context;
    }

    public g5(j5 j5Var) {
        this.b = j5Var;
    }
}
