package defpackage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class u10 implements nv0 {
    public final pb d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    public u10(pb pbVar) {
        pbVar.getClass();
        this.d = pbVar;
    }

    @Override // defpackage.nv0
    public final qz0 a() {
        return this.d.a();
    }

    @Override // defpackage.nv0
    public final long b(long j, hb hbVar) throws IOException {
        int i;
        int i2;
        hbVar.getClass();
        do {
            int i3 = this.h;
            pb pbVar = this.d;
            if (i3 == 0) {
                pbVar.skip(this.i);
                this.i = 0;
                if ((this.f & 4) == 0) {
                    i = this.g;
                    int iS = j31.s(pbVar);
                    this.h = iS;
                    this.e = iS;
                    int i4 = pbVar.readByte() & 255;
                    this.f = pbVar.readByte() & 255;
                    Logger logger = v10.g;
                    if (logger.isLoggable(Level.FINE)) {
                        rb rbVar = i10.a;
                        logger.fine(i10.a(true, this.g, this.e, i4, this.f));
                    }
                    i2 = pbVar.readInt() & Integer.MAX_VALUE;
                    this.g = i2;
                    if (i4 != 9) {
                        throw new IOException(i4 + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long jB = pbVar.b(Math.min(8192L, i3), hbVar);
                if (jB != -1) {
                    this.h -= (int) jB;
                    return jB;
                }
            }
            return -1L;
        } while (i2 == i);
        s7.x("TYPE_CONTINUATION streamId changed");
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
