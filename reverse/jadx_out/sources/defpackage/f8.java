package defpackage;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.zip.CRC32;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class f8 extends z7 {
    public static final /* synthetic */ int j = 0;
    public final DataInputStream g;
    public l80 h;
    public bn0 i;

    public f8(BufferedInputStream bufferedInputStream, String str) throws y7 {
        super(bufferedInputStream, str);
        DataInputStream dataInputStream = new DataInputStream(bufferedInputStream);
        this.g = dataInputStream;
        ((FilterInputStream) this).in = dataInputStream;
        try {
            int i = B().d;
            if ((i & 1) != 0) {
                throw new y7("Encrypted ARJ files are unsupported", 0);
            }
            if ((i & 4) != 0) {
                throw new y7("Multi-volume ARJ files are unsupported", 0);
            }
        } catch (IOException e) {
            throw new y7(e.getMessage(), e);
        }
    }

    public final byte[] A() throws IOException {
        boolean z = false;
        byte[] bArrC = null;
        do {
            DataInputStream dataInputStream = this.g;
            int unsignedByte = dataInputStream.readUnsignedByte();
            h(1L);
            while (true) {
                int unsignedByte2 = dataInputStream.readUnsignedByte();
                h(1L);
                if (unsignedByte == 96 || unsignedByte2 == 234) {
                    break;
                }
                unsignedByte = unsignedByte2;
            }
            int iP = p(dataInputStream);
            if (iP == 0) {
                return null;
            }
            if (iP <= 2600) {
                bArrC = C(dataInputStream, iP);
                long jZ = z(dataInputStream) & 4294967295L;
                CRC32 crc32 = new CRC32();
                crc32.update(bArrC);
                if (jZ == crc32.getValue()) {
                    z = true;
                }
            }
        } while (!z);
        return bArrC;
    }

    public final z90 B() throws IOException {
        byte[] bArrA = A();
        if (bArrA == null) {
            s7.x("Archive ends without any headers");
            return null;
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArrA));
        int unsignedByte = dataInputStream.readUnsignedByte();
        byte[] bArrC = C(dataInputStream, unsignedByte - 1);
        l(bArrC.length);
        DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream(bArrC));
        z90 z90Var = new z90();
        z90Var.a = dataInputStream2.readUnsignedByte();
        z90Var.b = dataInputStream2.readUnsignedByte();
        z90Var.c = dataInputStream2.readUnsignedByte();
        z90Var.d = dataInputStream2.readUnsignedByte();
        z90Var.e = dataInputStream2.readUnsignedByte();
        z90Var.f = dataInputStream2.readUnsignedByte();
        z90Var.g = dataInputStream2.readUnsignedByte();
        z90Var.h = z(dataInputStream2);
        z90Var.i = z(dataInputStream2);
        z90Var.j = z(dataInputStream2) & 4294967295L;
        z90Var.k = z(dataInputStream2);
        z90Var.l = p(dataInputStream2);
        z90Var.m = p(dataInputStream2);
        l(20L);
        z90Var.n = dataInputStream2.readUnsignedByte();
        z90Var.o = dataInputStream2.readUnsignedByte();
        if (unsignedByte >= 33) {
            z90Var.p = dataInputStream2.readUnsignedByte();
            z90Var.q = dataInputStream2.readUnsignedByte();
            dataInputStream2.readUnsignedByte();
            dataInputStream2.readUnsignedByte();
        }
        z90Var.r = D(dataInputStream);
        z90Var.s = D(dataInputStream);
        DataInputStream dataInputStream3 = this.g;
        int iP = p(dataInputStream3);
        if (iP > 0) {
            z90Var.t = C(dataInputStream3, iP);
            long jZ = z(dataInputStream3) & 4294967295L;
            CRC32 crc32 = new CRC32();
            crc32.update(z90Var.t);
            if (jZ != crc32.getValue()) {
                s7.x("Extended header CRC32 verification failure");
                return null;
            }
        }
        return z90Var;
    }

    public final byte[] C(DataInputStream dataInputStream, int i) throws EOFException {
        byte[] bArrB = s20.b(dataInputStream, i);
        h(bArrB.length);
        if (bArrB.length >= i) {
            return bArrB;
        }
        s7.a();
        return null;
    }

    public final String D(DataInputStream dataInputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int unsignedByte = dataInputStream.readUnsignedByte();
                if (unsignedByte == 0) {
                    String string = byteArrayOutputStream.toString(this.f.name());
                    byteArrayOutputStream.close();
                    return string;
                }
                byteArrayOutputStream.write(unsignedByte);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.g.close();
    }

    @Override // defpackage.z7
    public final boolean e(x7 x7Var) {
        return (x7Var instanceof e8) && ((e8) x7Var).d.e == 0;
    }

    @Override // defpackage.z7
    public final x7 j() throws IOException {
        l80 l80Var;
        bn0 bn0Var = this.i;
        if (bn0Var != null) {
            r20.a(bn0Var, Long.MAX_VALUE, new dv(14));
            this.i.close();
            this.h = null;
            this.i = null;
        }
        byte[] bArrA = A();
        DataInputStream dataInputStream = this.g;
        if (bArrA == null) {
            l80Var = null;
        } else {
            DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream(bArrA));
            try {
                int unsignedByte = dataInputStream2.readUnsignedByte();
                byte[] bArrC = C(dataInputStream2, unsignedByte - 1);
                l(bArrC.length);
                DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream(bArrC));
                try {
                    l80Var = new l80();
                    l80Var.a = dataInputStream3.readUnsignedByte();
                    l80Var.b = dataInputStream3.readUnsignedByte();
                    l80Var.c = dataInputStream3.readUnsignedByte();
                    l80Var.d = dataInputStream3.readUnsignedByte();
                    l80Var.e = dataInputStream3.readUnsignedByte();
                    l80Var.f = dataInputStream3.readUnsignedByte();
                    l80Var.g = dataInputStream3.readUnsignedByte();
                    l80Var.h = z(dataInputStream3);
                    l80Var.i = z(dataInputStream3) & 4294967295L;
                    l80Var.j = z(dataInputStream3) & 4294967295L;
                    l80Var.k = z(dataInputStream3) & 4294967295L;
                    l80Var.l = p(dataInputStream3);
                    l80Var.m = p(dataInputStream3);
                    l(20L);
                    l80Var.n = dataInputStream3.readUnsignedByte();
                    l80Var.o = dataInputStream3.readUnsignedByte();
                    if (unsignedByte >= 33) {
                        l80Var.p = z(dataInputStream3);
                        if (unsignedByte >= 45) {
                            l80Var.q = z(dataInputStream3);
                            l80Var.r = z(dataInputStream3);
                            l80Var.s = z(dataInputStream3);
                            l(12L);
                        }
                        l(4L);
                    }
                    l80Var.t = D(dataInputStream2);
                    l80Var.u = D(dataInputStream2);
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        int iP = p(dataInputStream);
                        if (iP <= 0) {
                            l80Var.v = (byte[][]) arrayList.toArray(new byte[0][]);
                            dataInputStream3.close();
                            dataInputStream2.close();
                            break;
                        }
                        byte[] bArrC2 = C(dataInputStream, iP);
                        long jZ = z(dataInputStream) & 4294967295L;
                        CRC32 crc32 = new CRC32();
                        crc32.update(bArrC2);
                        if (jZ != crc32.getValue()) {
                            throw new IOException("Extended header CRC32 verification failure");
                        }
                        arrayList.add(bArrC2);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    dataInputStream2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        this.h = l80Var;
        if (l80Var == null) {
            this.i = null;
            return null;
        }
        ab abVarH = bb.h();
        abVarH.K(dataInputStream);
        abVarH.h = Math.max(-1L, this.h.i);
        abVarH.i = false;
        this.i = abVarH.L();
        if (this.h.e == 0) {
            ud udVar = new ud();
            udVar.i = -1L;
            udVar.h = new CRC32();
            udVar.K(this.i);
            l80 l80Var2 = this.h;
            udVar.i = l80Var2.j;
            udVar.j = l80Var2.k;
            this.i = udVar.L();
        }
        return new e8(this.h);
    }

    public final int p(DataInputStream dataInputStream) throws IOException {
        int unsignedShort = dataInputStream.readUnsignedShort();
        h(2L);
        return Integer.reverseBytes(unsignedShort) >>> 16;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        l80 l80Var = this.h;
        if (l80Var == null) {
            s7.q("No current arj entry");
            return 0;
        }
        if (l80Var.e == 0) {
            return this.i.read(bArr, i, i2);
        }
        s7.r("Unsupported compression method ", this.h.e);
        return 0;
    }

    public final int z(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        h(4L);
        return Integer.reverseBytes(i);
    }
}
