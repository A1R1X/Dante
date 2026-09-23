package defpackage;

import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public interface ob extends cv0, WritableByteChannel {
    ob c(long j);

    @Override // defpackage.cv0, java.io.Flushable
    void flush();

    ob t(String str);

    ob v(rb rbVar);

    ob write(byte[] bArr);

    ob writeByte(int i);

    ob writeInt(int i);

    ob writeShort(int i);
}
