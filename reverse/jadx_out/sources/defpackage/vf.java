package defpackage;

import java.io.FilterInputStream;
import java.io.InputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vf extends bn0 {
    public static vf h(InputStream inputStream) {
        return new vf(inputStream);
    }

    @Override // defpackage.bn0, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((FilterInputStream) this).in = wf.d;
    }
}
