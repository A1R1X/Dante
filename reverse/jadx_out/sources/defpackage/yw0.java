package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class yw0 extends tb0 implements SubMenu {
    public final xb0 A;
    public final tb0 z;

    public yw0(Context context, tb0 tb0Var, xb0 xb0Var) {
        super(context);
        this.z = tb0Var;
        this.A = xb0Var;
    }

    @Override // defpackage.tb0
    public final boolean d(xb0 xb0Var) {
        return this.z.d(xb0Var);
    }

    @Override // defpackage.tb0
    public final boolean e(tb0 tb0Var, MenuItem menuItem) {
        return super.e(tb0Var, menuItem) || this.z.e(tb0Var, menuItem);
    }

    @Override // defpackage.tb0
    public final boolean f(xb0 xb0Var) {
        return this.z.f(xb0Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // defpackage.tb0
    public final String j() {
        xb0 xb0Var = this.A;
        int i = xb0Var != null ? xb0Var.a : 0;
        if (i == 0) {
            return null;
        }
        return c40.k("android:menu:actionviewstates:", i);
    }

    @Override // defpackage.tb0
    public final tb0 k() {
        return this.z.k();
    }

    @Override // defpackage.tb0
    public final boolean m() {
        return this.z.m();
    }

    @Override // defpackage.tb0
    public final boolean n() {
        return this.z.n();
    }

    @Override // defpackage.tb0
    public final boolean o() {
        return this.z.o();
    }

    @Override // defpackage.tb0, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // defpackage.tb0, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }
}
