package defpackage;

import java.io.Closeable;
import java.io.Flushable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public interface cv0 extends Closeable, Flushable {
    qz0 a();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    void k(long j, hb hbVar);
}
