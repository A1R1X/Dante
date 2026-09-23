package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class bw0 extends c2 implements rb0 {
    public Context f;
    public ActionBarContextView g;
    public bl0 h;
    public WeakReference i;
    public boolean j;
    public tb0 k;

    @Override // defpackage.c2
    public final void a() {
        if (this.j) {
            return;
        }
        this.j = true;
        this.h.d(this);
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
        return this.k;
    }

    @Override // defpackage.c2
    public final MenuInflater d() {
        return new fx0(this.g.getContext());
    }

    @Override // defpackage.rb0
    public final boolean e(tb0 tb0Var, MenuItem menuItem) {
        return ((vx0) this.h.d).p(this, menuItem);
    }

    @Override // defpackage.c2
    public final CharSequence f() {
        return this.g.getSubtitle();
    }

    @Override // defpackage.c2
    public final CharSequence g() {
        return this.g.getTitle();
    }

    @Override // defpackage.c2
    public final void h() {
        this.h.e(this, this.k);
    }

    @Override // defpackage.c2
    public final boolean i() {
        return this.g.v;
    }

    @Override // defpackage.c2
    public final void j(View view) {
        this.g.setCustomView(view);
        this.i = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.rb0
    public final void k(tb0 tb0Var) {
        h();
        y1 y1Var = this.g.g;
        if (y1Var != null) {
            y1Var.l();
        }
    }

    @Override // defpackage.c2
    public final void l(int i) {
        m(this.f.getString(i));
    }

    @Override // defpackage.c2
    public final void m(CharSequence charSequence) {
        this.g.setSubtitle(charSequence);
    }

    @Override // defpackage.c2
    public final void n(int i) {
        o(this.f.getString(i));
    }

    @Override // defpackage.c2
    public final void o(CharSequence charSequence) {
        this.g.setTitle(charSequence);
    }

    @Override // defpackage.c2
    public final void p(boolean z) {
        this.e = z;
        this.g.setTitleOptional(z);
    }
}
