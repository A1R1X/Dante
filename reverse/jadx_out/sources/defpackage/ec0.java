package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import go.kiberportal.gojni.R;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class ec0 {
    public final Context a;
    public final tb0 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public jc0 h;
    public cc0 i;
    public PopupWindow.OnDismissListener j;
    public int f = 8388611;
    public final dc0 k = new dc0(this);

    public ec0(Context context, tb0 tb0Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = tb0Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final cc0 a() throws Resources.NotFoundException {
        cc0 fw0Var;
        if (this.i == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (iMin >= dimensionPixelSize) {
                fw0Var = new xc(context2, this.e, this.d, this.c);
            } else {
                fw0Var = new fw0(context2, this.b, this.e, this.d, this.c);
            }
            fw0Var.l(this.b);
            fw0Var.r(this.k);
            fw0Var.n(this.e);
            fw0Var.e(this.h);
            fw0Var.o(this.g);
            fw0Var.p(this.f);
            this.i = fw0Var;
        }
        return this.i;
    }

    public final boolean b() {
        cc0 cc0Var = this.i;
        return cc0Var != null && cc0Var.b();
    }

    public void c() {
        this.i = null;
        PopupWindow.OnDismissListener onDismissListener = this.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        cc0 cc0VarA = a();
        cc0VarA.s(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f, this.e.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            cc0VarA.q(i);
            cc0VarA.t(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            cc0VarA.d = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        cc0VarA.d();
    }
}
