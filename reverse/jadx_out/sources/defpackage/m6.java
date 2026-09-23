package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m6 extends nf0 {
    public final /* synthetic */ int s;
    public final /* synthetic */ int t;
    public final /* synthetic */ WeakReference u;
    public final /* synthetic */ r6 v;

    public m6(r6 r6Var, int i, int i2, WeakReference weakReference) {
        this.v = r6Var;
        this.s = i;
        this.t = i2;
        this.u = weakReference;
    }

    @Override // defpackage.nf0
    public final void A(Typeface typeface) {
        int i;
        int i2 = 0;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.s) != -1) {
            typeface = q6.a(typeface, i, (this.t & 2) != 0);
        }
        r6 r6Var = this.v;
        if (r6Var.m) {
            r6Var.l = typeface;
            TextView textView = (TextView) this.u.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i3 = r6Var.j;
                if (zIsAttachedToWindow) {
                    textView.post(new n6(textView, typeface, i3, i2));
                } else {
                    textView.setTypeface(typeface, i3);
                }
            }
        }
    }

    @Override // defpackage.nf0
    public final void z(int i) {
    }
}
