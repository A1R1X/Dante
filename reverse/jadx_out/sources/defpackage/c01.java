package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class c01 implements kc0 {
    public tb0 d;
    public xb0 e;
    public final /* synthetic */ Toolbar f;

    public c01(Toolbar toolbar) {
        this.f = toolbar;
    }

    @Override // defpackage.kc0
    public final boolean c(xb0 xb0Var) {
        Toolbar toolbar = this.f;
        KeyEvent.Callback callback = toolbar.l;
        if (callback instanceof gg) {
            ((zb0) ((gg) callback)).d.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.l);
        toolbar.removeView(toolbar.k);
        toolbar.l = null;
        ArrayList arrayList = toolbar.H;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.e = null;
        toolbar.requestLayout();
        xb0Var.C = false;
        xb0Var.n.p(false);
        toolbar.u();
        return true;
    }

    @Override // defpackage.kc0
    public final boolean f(xb0 xb0Var) {
        Toolbar toolbar = this.f;
        toolbar.c();
        ViewParent parent = toolbar.k.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.k);
            }
            toolbar.addView(toolbar.k);
        }
        View actionView = xb0Var.getActionView();
        toolbar.l = actionView;
        this.e = xb0Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.l);
            }
            d01 d01VarH = Toolbar.h();
            d01VarH.a = (toolbar.q & 112) | 8388611;
            d01VarH.b = 2;
            toolbar.l.setLayoutParams(d01VarH);
            toolbar.addView(toolbar.l);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((d01) childAt.getLayoutParams()).b != 2 && childAt != toolbar.d) {
                toolbar.removeViewAt(childCount);
                toolbar.H.add(childAt);
            }
        }
        toolbar.requestLayout();
        xb0Var.C = true;
        xb0Var.n.p(false);
        KeyEvent.Callback callback = toolbar.l;
        if (callback instanceof gg) {
            ((zb0) ((gg) callback)).d.onActionViewExpanded();
        }
        toolbar.u();
        return true;
    }

    @Override // defpackage.kc0
    public final void g() {
        if (this.e != null) {
            tb0 tb0Var = this.d;
            if (tb0Var != null) {
                int size = tb0Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.d.getItem(i) == this.e) {
                        return;
                    }
                }
            }
            c(this.e);
        }
    }

    @Override // defpackage.kc0
    public final void i(Context context, tb0 tb0Var) {
        xb0 xb0Var;
        tb0 tb0Var2 = this.d;
        if (tb0Var2 != null && (xb0Var = this.e) != null) {
            tb0Var2.d(xb0Var);
        }
        this.d = tb0Var;
    }

    @Override // defpackage.kc0
    public final boolean j(yw0 yw0Var) {
        return false;
    }

    @Override // defpackage.kc0
    public final boolean k() {
        return false;
    }

    @Override // defpackage.kc0
    public final void a(tb0 tb0Var, boolean z) {
    }
}
