package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class gb extends InputStream {
    public final /* synthetic */ int d;
    public final /* synthetic */ pb e;

    public /* synthetic */ gb(pb pbVar, int i) {
        this.d = i;
        this.e = pbVar;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        int i = this.d;
        pb pbVar = this.e;
        switch (i) {
            case 0:
                return (int) Math.min(((hb) pbVar).e, 2147483647L);
            default:
                un0 un0Var = (un0) pbVar;
                if (!un0Var.f) {
                    return (int) Math.min(un0Var.e.e, 2147483647L);
                }
                s7.x("closed");
                return 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.d) {
            case 0:
                break;
            default:
                ((un0) this.e).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.d;
        pb pbVar = this.e;
        switch (i) {
            case 0:
                hb hbVar = (hb) pbVar;
                if (hbVar.e > 0) {
                    return hbVar.readByte() & 255;
                }
                return -1;
            default:
                un0 un0Var = (un0) pbVar;
                hb hbVar2 = un0Var.e;
                if (un0Var.f) {
                    s7.x("closed");
                    return 0;
                }
                if (hbVar2.e == 0 && un0Var.d.b(8192L, hbVar2) == -1) {
                    return -1;
                }
                return hbVar2.readByte() & 255;
        }
    }

    public final String toString() {
        int i = this.d;
        pb pbVar = this.e;
        switch (i) {
            case 0:
                return ((hb) pbVar) + ".inputStream()";
            default:
                return ((un0) pbVar) + ".inputStream()";
        }
    }

    private final void e() {
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.d;
        pb pbVar = this.e;
        bArr.getClass();
        switch (i3) {
            case 0:
                return ((hb) pbVar).read(bArr, i, i2);
            default:
                un0 un0Var = (un0) pbVar;
                hb hbVar = un0Var.e;
                if (!un0Var.f) {
                    wa.d(bArr.length, i, i2);
                    if (hbVar.e == 0 && un0Var.d.b(8192L, hbVar) == -1) {
                        return -1;
                    }
                    return hbVar.read(bArr, i, i2);
                }
                s7.x("closed");
                return 0;
        }
    }
}
