package defpackage;

import java.io.InputStream;
import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class x extends a40 {
    public final InputStream g;

    public x(InputStream inputStream) {
        Objects.requireNonNull(inputStream, "origin");
        this.g = inputStream;
    }

    public final String toString() {
        return x.class.getSimpleName() + "[" + this.g.toString() + "]";
    }
}
