package defpackage;

import android.view.WindowInsetsAnimation;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a91 extends b91 {
    public final WindowInsetsAnimation e;

    public a91(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    @Override // defpackage.b91
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // defpackage.b91
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // defpackage.b91
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // defpackage.b91
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
