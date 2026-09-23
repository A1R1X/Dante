package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import go.kiberportal.gojni.R;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fw0 extends cc0 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context e;
    public final tb0 f;
    public final qb0 g;
    public final boolean h;
    public final int i;
    public final int j;
    public final ic0 k;
    public final b6 l;
    public final uc m;
    public PopupWindow.OnDismissListener n;
    public View o;
    public View p;
    public jc0 q;
    public ViewTreeObserver r;
    public boolean s;
    public boolean t;
    public int u;
    public int v = 0;
    public boolean w;

    public fw0(Context context, tb0 tb0Var, View view, int i, boolean z) {
        int i2 = 3;
        this.l = new b6(i2, this);
        this.m = new uc(i2, this);
        this.e = context;
        this.f = tb0Var;
        this.h = z;
        this.g = new qb0(tb0Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.j = i;
        Resources resources = context.getResources();
        this.i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.o = view;
        this.k = new ic0(context, null, i, 0);
        tb0Var.b(this, context);
    }

    @Override // defpackage.kc0
    public final void a(tb0 tb0Var, boolean z) {
        if (tb0Var != this.f) {
            return;
        }
        dismiss();
        jc0 jc0Var = this.q;
        if (jc0Var != null) {
            jc0Var.a(tb0Var, z);
        }
    }

    @Override // defpackage.wu0
    public final boolean b() {
        return !this.s && this.k.C.isShowing();
    }

    @Override // defpackage.wu0
    public final void d() {
        View view;
        if (b()) {
            return;
        }
        if (this.s || (view = this.o) == null) {
            s7.q("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.p = view;
        ic0 ic0Var = this.k;
        u5 u5Var = ic0Var.C;
        u5 u5Var2 = ic0Var.C;
        u5Var.setOnDismissListener(this);
        ic0Var.s = this;
        ic0Var.B = true;
        u5Var2.setFocusable(true);
        View view2 = this.p;
        boolean z = this.r == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.r = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.l);
        }
        view2.addOnAttachStateChangeListener(this.m);
        ic0Var.r = view2;
        ic0Var.o = this.v;
        boolean z2 = this.t;
        Context context = this.e;
        qb0 qb0Var = this.g;
        if (!z2) {
            this.u = cc0.m(qb0Var, context, this.i);
            this.t = true;
        }
        ic0Var.r(this.u);
        u5Var2.setInputMethodMode(2);
        Rect rect = this.d;
        ic0Var.A = rect != null ? new Rect(rect) : null;
        ic0Var.d();
        es esVar = ic0Var.f;
        esVar.setOnKeyListener(this);
        if (this.w) {
            tb0 tb0Var = this.f;
            if (tb0Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) esVar, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(tb0Var.m);
                }
                frameLayout.setEnabled(false);
                esVar.addHeaderView(frameLayout, null, false);
            }
        }
        ic0Var.q(qb0Var);
        ic0Var.d();
    }

    @Override // defpackage.wu0
    public final void dismiss() {
        if (b()) {
            this.k.dismiss();
        }
    }

    @Override // defpackage.kc0
    public final void e(jc0 jc0Var) {
        this.q = jc0Var;
    }

    @Override // defpackage.kc0
    public final void g() {
        this.t = false;
        qb0 qb0Var = this.g;
        if (qb0Var != null) {
            qb0Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.wu0
    public final es h() {
        return this.k.f;
    }

    @Override // defpackage.kc0
    public final boolean j(yw0 yw0Var) {
        boolean z;
        if (yw0Var.hasVisibleItems()) {
            ec0 ec0Var = new ec0(this.e, yw0Var, this.p, this.h, this.j, 0);
            jc0 jc0Var = this.q;
            ec0Var.h = jc0Var;
            cc0 cc0Var = ec0Var.i;
            if (cc0Var != null) {
                cc0Var.e(jc0Var);
            }
            int size = yw0Var.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = yw0Var.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            ec0Var.g = z;
            cc0 cc0Var2 = ec0Var.i;
            if (cc0Var2 != null) {
                cc0Var2.o(z);
            }
            ec0Var.j = this.n;
            this.n = null;
            this.f.c(false);
            ic0 ic0Var = this.k;
            int width = ic0Var.i;
            int iO = ic0Var.o();
            if ((Gravity.getAbsoluteGravity(this.v, this.o.getLayoutDirection()) & 7) == 5) {
                width += this.o.getWidth();
            }
            if (!ec0Var.b()) {
                if (ec0Var.e != null) {
                    ec0Var.d(width, iO, true, true);
                }
            }
            jc0 jc0Var2 = this.q;
            if (jc0Var2 != null) {
                jc0Var2.p(yw0Var);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.kc0
    public final boolean k() {
        return false;
    }

    @Override // defpackage.cc0
    public final void n(View view) {
        this.o = view;
    }

    @Override // defpackage.cc0
    public final void o(boolean z) {
        this.g.c = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.s = true;
        this.f.c(true);
        ViewTreeObserver viewTreeObserver = this.r;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.r = this.p.getViewTreeObserver();
            }
            this.r.removeGlobalOnLayoutListener(this.l);
            this.r = null;
        }
        this.p.removeOnAttachStateChangeListener(this.m);
        PopupWindow.OnDismissListener onDismissListener = this.n;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.cc0
    public final void p(int i) {
        this.v = i;
    }

    @Override // defpackage.cc0
    public final void q(int i) {
        this.k.i = i;
    }

    @Override // defpackage.cc0
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.n = onDismissListener;
    }

    @Override // defpackage.cc0
    public final void s(boolean z) {
        this.w = z;
    }

    @Override // defpackage.cc0
    public final void t(int i) {
        this.k.k(i);
    }

    @Override // defpackage.cc0
    public final void l(tb0 tb0Var) {
    }
}
