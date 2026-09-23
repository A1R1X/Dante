package defpackage;

import java.io.FilterInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class dg extends FilterInputStream {
    public final Inflater d;

    public dg(InflaterInputStream inflaterInputStream, Inflater inflater) {
        super(inflaterInputStream);
        this.d = inflater;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Inflater inflater = this.d;
        try {
            super.close();
        } finally {
            inflater.end();
        }
    }
}
