package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class y60 implements kc0, AdapterView.OnItemClickListener {
    public Context d;
    public LayoutInflater e;
    public tb0 f;
    public ExpandedMenuView g;
    public jc0 h;
    public x60 i;

    public y60(ContextWrapper contextWrapper) {
        this.d = contextWrapper;
        this.e = LayoutInflater.from(contextWrapper);
    }

    @Override // defpackage.kc0
    public final void a(tb0 tb0Var, boolean z) {
        jc0 jc0Var = this.h;
        if (jc0Var != null) {
            jc0Var.a(tb0Var, z);
        }
    }

    @Override // defpackage.kc0
    public final boolean c(xb0 xb0Var) {
        return false;
    }

    @Override // defpackage.kc0
    public final void e(jc0 jc0Var) {
        throw null;
    }

    @Override // defpackage.kc0
    public final boolean f(xb0 xb0Var) {
        return false;
    }

    @Override // defpackage.kc0
    public final void g() {
        x60 x60Var = this.i;
        if (x60Var != null) {
            x60Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.kc0
    public final void i(Context context, tb0 tb0Var) {
        if (this.d != null) {
            this.d = context;
            if (this.e == null) {
                this.e = LayoutInflater.from(context);
            }
        }
        this.f = tb0Var;
        x60 x60Var = this.i;
        if (x60Var != null) {
            x60Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.kc0
    public final boolean j(yw0 yw0Var) {
        boolean zHasVisibleItems = yw0Var.hasVisibleItems();
        Context context = yw0Var.a;
        if (!zHasVisibleItems) {
            return false;
        }
        ub0 ub0Var = new ub0();
        ub0Var.d = yw0Var;
        ir irVar = new ir(context);
        w2 w2Var = (w2) irVar.e;
        y60 y60Var = new y60(w2Var.a);
        ub0Var.f = y60Var;
        y60Var.h = ub0Var;
        yw0Var.b(y60Var, context);
        y60 y60Var2 = ub0Var.f;
        if (y60Var2.i == null) {
            y60Var2.i = new x60(y60Var2);
        }
        w2Var.o = y60Var2.i;
        w2Var.p = ub0Var;
        View view = yw0Var.o;
        if (view != null) {
            w2Var.e = view;
        } else {
            w2Var.c = yw0Var.n;
            w2Var.d = yw0Var.m;
        }
        w2Var.m = ub0Var;
        a3 a3VarE = irVar.e();
        ub0Var.e = a3VarE;
        a3VarE.setOnDismissListener(ub0Var);
        WindowManager.LayoutParams attributes = ub0Var.e.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        ub0Var.e.show();
        jc0 jc0Var = this.h;
        if (jc0Var == null) {
            return true;
        }
        jc0Var.p(yw0Var);
        return true;
    }

    @Override // defpackage.kc0
    public final boolean k() {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.f.q(this.i.getItem(i), this, 0);
    }
}
