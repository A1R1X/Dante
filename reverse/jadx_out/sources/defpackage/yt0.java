package defpackage;

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class yt0 implements ToLongFunction {
    public final /* synthetic */ int a;

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((Integer) obj).longValue();
            default:
                return ((ky0) obj).a;
        }
    }
}
