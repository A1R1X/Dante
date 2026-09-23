package defpackage;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public interface pb extends nv0, ReadableByteChannel {
    rb d(long j);

    String g();

    String m(long j);

    int o(ig0 ig0Var);

    byte readByte();

    int readInt();

    short readShort();

    void s(long j);

    void skip(long j);

    long w();

    String x(Charset charset);

    InputStream y();
}
