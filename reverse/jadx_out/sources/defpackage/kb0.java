package defpackage;

import android.R;
import android.content.res.ColorStateList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kb0 extends v5 {
    public static final int[][] j = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList h;
    public boolean i;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.h == null) {
            int iD = jc1.D(this, go.kiberportal.gojni.R.attr.colorControlActivated);
            int iD2 = jc1.D(this, go.kiberportal.gojni.R.attr.colorOnSurface);
            int iD3 = jc1.D(this, go.kiberportal.gojni.R.attr.colorSurface);
            this.h = new ColorStateList(j, new int[]{jc1.N(iD3, iD, 1.0f), jc1.N(iD3, iD2, 0.54f), jc1.N(iD3, iD2, 0.38f), jc1.N(iD3, iD2, 0.38f)});
        }
        return this.h;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.i && nh.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.i = z;
        if (z) {
            nh.c(this, getMaterialThemeColorsTintList());
        } else {
            nh.c(this, null);
        }
    }
}
