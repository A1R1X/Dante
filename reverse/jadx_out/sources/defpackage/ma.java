package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ma extends la {
    public final long j(int i) throws IOException {
        if (i >= 0 && i <= 8) {
            return e(i);
        }
        s7.x(gg0.b(i, "Trying to read ", " bits, at most 8 are allowed"));
        return 0L;
    }
}
