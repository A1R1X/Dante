package defpackage;

import android.content.Context;
import go.kiberportal.gojni.R;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ys {
    public static final int f = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public ys(Context context) {
        boolean zK = z11.K(context, R.attr.elevationOverlayEnabled, false);
        int iC = jc1.C(context, R.attr.elevationOverlayColor, 0);
        int iC2 = jc1.C(context, R.attr.elevationOverlayAccentColor, 0);
        int iC3 = jc1.C(context, R.attr.colorSurface, 0);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.a = zK;
        this.b = iC;
        this.c = iC2;
        this.d = iC3;
        this.e = f2;
    }
}
