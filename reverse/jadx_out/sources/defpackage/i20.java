package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class i20 implements Closeable {
    public static final short[] i = {96, 128, 160, 192, 224, 256, 288, 320, 353, 417, 481, 545, 610, 738, 866, 994, 1123, 1379, 1635, 1891, 2148, 2660, 3172, 3684, 4197, 5221, 6245, 7269, 112};
    public static final int[] j = {16, 32, 48, 64, 81, 113, 146, 210, 275, 403, 532, 788, 1045, 1557, 2070, 3094, 4119, 6167, 8216, 12312, 16409, 24601, 32794, 49178, 65563, 98331, 131100, 196636, 262173, 393245, 524318, 786462};
    public static final int[] k = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};
    public static final int[] l;
    public static final int[] m;
    public boolean d;
    public la f;
    public final InputStream g;
    public final g h = new g();
    public z11 e = new g20();

    static {
        int[] iArr = new int[288];
        l = iArr;
        Arrays.fill(iArr, 0, 144, 8);
        Arrays.fill(iArr, 144, 256, 9);
        Arrays.fill(iArr, 256, 280, 7);
        Arrays.fill(iArr, 280, 288, 8);
        int[] iArr2 = new int[32];
        Arrays.fill(iArr2, 5);
        m = iArr2;
    }

    public i20(InputStream inputStream) {
        this.f = new la(inputStream, ByteOrder.LITTLE_ENDIAN);
        this.g = inputStream;
    }

    public static gu e(int[] iArr) {
        int[] iArr2 = new int[65];
        int iMax = 0;
        for (int i2 : iArr) {
            if (i2 < 0 || i2 > 64) {
                s7.h(gg0.b(i2, "Invalid code ", " in literal table"));
                return null;
            }
            iMax = Math.max(iMax, i2);
            iArr2[i2] = iArr2[i2] + 1;
        }
        int i3 = iMax + 1;
        int[] iArrCopyOf = Arrays.copyOf(iArr2, i3);
        int[] iArr3 = new int[i3];
        int i4 = 0;
        for (int i5 = 0; i5 <= iMax; i5++) {
            i4 = (i4 + iArrCopyOf[i5]) << 1;
            iArr3[i5] = i4;
        }
        gu guVar = new gu(0);
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            if (i7 != 0) {
                int i8 = i7 - 1;
                int i9 = iArr3[i8];
                gu guVar2 = guVar;
                int i10 = i8;
                while (true) {
                    int i11 = guVar2.a;
                    if (i10 < 0) {
                        guVar2.b = i6;
                        guVar2.c = null;
                        guVar2.d = null;
                        iArr3[i8] = iArr3[i8] + 1;
                        break;
                    }
                    if (((1 << i10) & i9) == 0) {
                        if (((gu) guVar2.c) == null && guVar2.b == -1) {
                            guVar2.c = new gu(i11 + 1);
                        }
                        guVar2 = (gu) guVar2.c;
                    } else {
                        if (((gu) guVar2.d) == null && guVar2.b == -1) {
                            guVar2.d = new gu(i11 + 1);
                        }
                        guVar2 = (gu) guVar2.d;
                    }
                    if (guVar2 == null) {
                        s7.q("node doesn't exist in Huffman tree");
                        return null;
                    }
                    i10--;
                }
            }
        }
        return guVar;
    }

    public static int j(la laVar, gu guVar) {
        while (guVar != null && guVar.b == -1) {
            guVar = (gu) (l(laVar, 1) == 0 ? guVar.c : guVar.d);
        }
        if (guVar != null) {
            return guVar.b;
        }
        return -1;
    }

    public static long l(la laVar, int i2) throws IOException {
        long jE = laVar.e(i2);
        if (jE != -1) {
            return jE;
        }
        throw new EOFException("Truncated Deflate64 Stream");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.e = new g20();
        this.f = null;
    }

    public final int h(byte[] bArr, int i2, int i3) {
        la laVar;
        int iL;
        long jL;
        while (true) {
            if (this.d && !this.e.w()) {
                return -1;
            }
            boolean z = true;
            if (this.e.O() == 1) {
                this.d = l(this.f, 1) == 1;
                int i4 = 2;
                int iL2 = (int) l(this.f, 2);
                if (iL2 == 0) {
                    la laVar2 = this.f;
                    int i5 = laVar2.g % 8;
                    if (i5 > 0) {
                        laVar2.h(i5);
                    }
                    long jL2 = l(this.f, 16);
                    if ((65535 & (jL2 ^ 65535)) != l(this.f, 16)) {
                        s7.q("Illegal LEN / NLEN values");
                        return 0;
                    }
                    this.e = new h20(this, jL2);
                } else if (iL2 == 1) {
                    this.e = new f20(this, 4, l, m);
                } else {
                    if (iL2 != 2) {
                        s7.q(c40.k("Unsupported compression: ", iL2));
                        return 0;
                    }
                    int[][] iArr = {new int[(int) (l(this.f, 5) + 257)], new int[(int) (l(this.f, 5) + 1)]};
                    la laVar3 = this.f;
                    int[] iArr2 = iArr[0];
                    int[] iArr3 = iArr[1];
                    int iL3 = (int) (l(laVar3, 4) + 4);
                    int[] iArr4 = new int[19];
                    int i6 = 0;
                    while (i6 < iL3) {
                        iArr4[k[i6]] = (int) l(laVar3, 3);
                        i6++;
                        z = z;
                    }
                    boolean z2 = z;
                    gu guVarE = e(iArr4);
                    int length = iArr2.length + iArr3.length;
                    int[] iArr5 = new int[length];
                    int i7 = 0;
                    int i8 = 0;
                    int i9 = -1;
                    while (i7 < length) {
                        if (i8 > 0) {
                            iArr5[i7] = i9;
                            i8--;
                            i7++;
                        } else {
                            int iJ = j(laVar3, guVarE);
                            if (iJ >= 16) {
                                long j2 = 3;
                                switch (iJ) {
                                    case 16:
                                        laVar = laVar3;
                                        iL = (int) (l(laVar3, i4) + 3);
                                        break;
                                    case 17:
                                        jL = l(laVar3, 3);
                                        i8 = (int) (jL + j2);
                                        i9 = 0;
                                        laVar = laVar3;
                                        iL = i8;
                                        break;
                                    case 18:
                                        jL = l(laVar3, 7);
                                        j2 = 11;
                                        i8 = (int) (jL + j2);
                                        i9 = 0;
                                        laVar = laVar3;
                                        iL = i8;
                                        break;
                                    default:
                                        laVar = laVar3;
                                        iL = i8;
                                        break;
                                }
                            } else {
                                iArr5[i7] = iJ;
                                iL = i8;
                                i7++;
                                i9 = iJ;
                                laVar = laVar3;
                            }
                            i8 = iL;
                            laVar3 = laVar;
                            i4 = 2;
                        }
                    }
                    System.arraycopy(iArr5, 0, iArr2, 0, iArr2.length);
                    System.arraycopy(iArr5, iArr2.length, iArr3, 0, iArr3.length);
                    this.e = new f20(this, 3, iArr[0], iArr[z2 ? 1 : 0]);
                }
            } else {
                int iD = this.e.D(bArr, i2, i3);
                if (iD != 0) {
                    return iD;
                }
            }
        }
    }
}
