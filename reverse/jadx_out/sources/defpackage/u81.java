package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class u81 extends c2 implements rb0 {
    public final Context f;
    public final tb0 g;
    public bl0 h;
    public WeakReference i;
    public final /* synthetic */ v81 j;

    public u81(v81 v81Var, Context context, bl0 bl0Var) {
        this.j = v81Var;
        this.f = context;
        this.h = bl0Var;
        tb0 tb0Var = new tb0(context);
        tb0Var.l = 1;
        this.g = tb0Var;
        tb0Var.e = this;
    }

    @Override // defpackage.c2
    public final void a() {
        v81 v81Var = this.j;
        if (v81Var.i != this) {
            return;
        }
        if (v81Var.p) {
            v81Var.j = this;
            v81Var.k = this.h;
        } else {
            this.h.d(this);
        }
        this.h = null;
        v81Var.a(false);
        ActionBarContextView actionBarContextView = v81Var.f;
        if (actionBarContextView.n == null) {
            actionBarContextView.e();
        }
        v81Var.c.setHideOnContentScrollEnabled(v81Var.u);
        v81Var.i = null;
    }

    @Override // defpackage.c2
    public final View b() {
        WeakReference weakReference = this.i;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.c2
    public final tb0 c() {
        return this.g;
    }

    @Override // defpackage.c2
    public final MenuInflater d() {
        return new fx0(this.f);
    }

    @Override // defpackage.rb0
    public final boolean e(tb0 tb0Var, MenuItem menuItem) {
        bl0 bl0Var = this.h;
        if (bl0Var != null) {
            return ((vx0) bl0Var.d).p(this, menuItem);
        }
        return false;
    }

    @Override // defpackage.c2
    public final CharSequence f() {
        return this.j.f.getSubtitle();
    }

    @Override // defpackage.c2
    public final CharSequence g() {
        return this.j.f.getTitle();
    }

    @Override // defpackage.c2
    public final void h() {
        if (this.j.i != this) {
            return;
        }
        tb0 tb0Var = this.g;
        tb0Var.w();
        try {
            this.h.e(this, tb0Var);
        } finally {
            tb0Var.v();
        }
    }

    @Override // defpackage.c2
    public final boolean i() {
        return this.j.f.v;
    }

    @Override // defpackage.c2
    public final void j(View view) {
        this.j.f.setCustomView(view);
        this.i = new WeakReference(view);
    }

    @Override // defpackage.rb0
    public final void k(tb0 tb0Var) {
        if (this.h == null) {
            return;
        }
        h();
        y1 y1Var = this.j.f.g;
        if (y1Var != null) {
            y1Var.l();
        }
    }

    @Override // defpackage.c2
    public final void l(int i) {
        m(this.j.a.getResources().getString(i));
    }

    @Override // defpackage.c2
    public final void m(CharSequence charSequence) {
        this.j.f.setSubtitle(charSequence);
    }

    @Override // defpackage.c2
    public final void n(int i) {
        o(this.j.a.getResources().getString(i));
    }

    @Override // defpackage.c2
    public final void o(CharSequence charSequence) {
        this.j.f.setTitle(charSequence);
    }

    @Override // defpackage.c2
    public final void p(boolean z) {
        this.e = z;
        this.j.f.setTitleOptional(z);
    }
}
