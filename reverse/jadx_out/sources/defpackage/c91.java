package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class c91 {
    public b91 a;

    public c91(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new a91(r0.m(i, interpolator, j));
        } else {
            this.a = new y81(i, interpolator, j);
        }
    }
}
