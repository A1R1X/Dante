package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ic0 extends g70 implements wb0 {
    public static final Method G;
    public g81 F;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                G = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // defpackage.g70
    public final es a(Context context, boolean z) {
        hc0 hc0Var = new hc0(context, z);
        hc0Var.setHoverListener(this);
        return hc0Var;
    }

    @Override // defpackage.wb0
    public final void f(tb0 tb0Var, MenuItem menuItem) {
        g81 g81Var = this.F;
        if (g81Var != null) {
            g81Var.f(tb0Var, menuItem);
        }
    }

    @Override // defpackage.wb0
    public final void j(tb0 tb0Var, xb0 xb0Var) {
        g81 g81Var = this.F;
        if (g81Var != null) {
            g81Var.j(tb0Var, xb0Var);
        }
    }
}
