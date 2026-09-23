package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class j00 implements nv0 {
    public byte d;
    public final un0 e;
    public final Inflater f;
    public final k30 g;
    public final CRC32 h;

    public j00(nv0 nv0Var) {
        nv0Var.getClass();
        un0 un0Var = new un0(nv0Var);
        this.e = un0Var;
        Inflater inflater = new Inflater(true);
        this.f = inflater;
        this.g = new k30(un0Var, inflater);
        this.h = new CRC32();
    }

    public static void e(int i, int i2, String str) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3)));
        }
    }

    @Override // defpackage.nv0
    public final qz0 a() {
        return this.e.d.a();
    }

    @Override // defpackage.nv0
    public final long b(long j, hb hbVar) throws DataFormatException, IOException {
        long j2;
        j00 j00Var = this;
        hbVar.getClass();
        byte b = j00Var.d;
        CRC32 crc32 = j00Var.h;
        un0 un0Var = j00Var.e;
        if (b == 0) {
            un0Var.s(10L);
            hb hbVar2 = un0Var.e;
            byte bJ = hbVar2.j(3L);
            boolean z = ((bJ >> 1) & 1) == 1;
            if (z) {
                j00Var.h(hbVar2, 0L, 10L);
            }
            e(8075, un0Var.readShort(), "ID1ID2");
            un0Var.skip(8L);
            if (((bJ >> 2) & 1) == 1) {
                un0Var.s(2L);
                if (z) {
                    h(hbVar2, 0L, 2L);
                }
                short s = hbVar2.readShort();
                long j3 = ((short) (((s & 255) << 8) | ((s & 65280) >>> 8))) & 65535;
                un0Var.s(j3);
                if (z) {
                    h(hbVar2, 0L, j3);
                }
                un0Var.skip(j3);
            }
            if (((bJ >> 3) & 1) == 1) {
                long jH = un0Var.h((byte) 0, 0L, Long.MAX_VALUE);
                if (jH == -1) {
                    s7.a();
                    return 0L;
                }
                if (z) {
                    j2 = 2;
                    h(hbVar2, 0L, jH + 1);
                } else {
                    j2 = 2;
                }
                un0Var.skip(jH + 1);
            } else {
                j2 = 2;
            }
            if (((bJ >> 4) & 1) == 1) {
                long j4 = j2;
                long jH2 = un0Var.h((byte) 0, 0L, Long.MAX_VALUE);
                if (jH2 == -1) {
                    s7.a();
                    return 0L;
                }
                if (z) {
                    j2 = j4;
                    j00Var = this;
                    j00Var.h(hbVar2, 0L, jH2 + 1);
                } else {
                    j00Var = this;
                    j2 = j4;
                }
                un0Var.skip(jH2 + 1);
            } else {
                j00Var = this;
            }
            if (z) {
                un0Var.s(j2);
                short s2 = hbVar2.readShort();
                e((short) (((s2 & 255) << 8) | ((s2 & 65280) >>> 8)), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            j00Var.d = (byte) 1;
        }
        if (j00Var.d == 1) {
            long j5 = hbVar.e;
            long jB = j00Var.g.b(8192L, hbVar);
            if (jB != -1) {
                j00Var.h(hbVar, j5, jB);
                return jB;
            }
            j00Var.d = (byte) 2;
        }
        if (j00Var.d == 2) {
            e(un0Var.j(), (int) crc32.getValue(), "CRC");
            e(un0Var.j(), (int) j00Var.f.getBytesWritten(), "ISIZE");
            j00Var.d = (byte) 3;
            if (!un0Var.e()) {
                s7.x("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.g.close();
    }

    public final void h(hb hbVar, long j, long j2) {
        as0 as0Var = hbVar.d;
        as0Var.getClass();
        while (true) {
            int i = as0Var.c;
            int i2 = as0Var.b;
            if (j < i - i2) {
                break;
            }
            j -= i - i2;
            as0Var = as0Var.f;
            as0Var.getClass();
        }
        while (j2 > 0) {
            int iMin = (int) Math.min(as0Var.c - r6, j2);
            this.h.update(as0Var.a, (int) (as0Var.b + j), iMin);
            j2 -= iMin;
            as0Var = as0Var.f;
            as0Var.getClass();
            j = 0;
        }
    }
}
