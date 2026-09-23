package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class eg extends m {
    public static final byte[] c = new byte[1];
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eg(Class[] clsArr, int i) {
        super(clsArr);
        this.b = i;
    }

    public static int c(ag agVar) throws IOException {
        byte[] bArr = agVar.d;
        if (bArr == null) {
            s7.x("Missing LZMA2 properties");
            return 0;
        }
        if (bArr.length < 1) {
            s7.x("LZMA2 properties too short");
            return 0;
        }
        byte b = bArr[0];
        int i = b & 255;
        if ((b & 192) != 0) {
            s7.x("Unsupported LZMA2 property bits");
            return 0;
        }
        if (i > 40) {
            s7.x("Dictionary larger than 4GiB maximum size");
            return 0;
        }
        if (i == 40) {
            return -1;
        }
        return ((b & 1) | 2) << ((i / 2) + 11);
    }

    @Override // defpackage.m
    public final InputStream a(String str, InputStream inputStream, long j, ag agVar, byte[] bArr, int i) throws IOException {
        switch (this.b) {
            case 0:
                Inflater inflater = new Inflater(true);
                return new dg(new InflaterInputStream(new SequenceInputStream(inputStream, new ByteArrayInputStream(c)), inflater), inflater);
            case 1:
                return new d(inputStream, agVar, str, bArr);
            case 2:
                return new f9(inputStream);
            case 3:
                return inputStream;
            case 4:
                return new zn(inputStream);
            case 5:
                byte[] bArr2 = agVar.d;
                int i2 = (bArr2 == null || bArr2.length == 0) ? 1 : (bArr2[0] & 255) + 1;
                if (i2 < 1 || i2 > 256) {
                    throw new b31(c40.k("Delta distance must be in the range [1, 256]: ", i2));
                }
                h8 h8Var = h8.a;
                return new io(inputStream, i2);
            case 6:
                try {
                    int iC = c(agVar);
                    int iH = (l50.h(iC) / 1024) + 104;
                    if (iH <= i) {
                        return new l50(inputStream, iC, h8.a);
                    }
                    throw new qs(i, iH);
                } catch (IllegalArgumentException e) {
                    throw new IOException(e);
                }
            default:
                byte[] bArr3 = agVar.d;
                if (bArr3 == null) {
                    s7.x("Missing LZMA properties");
                    return null;
                }
                if (bArr3.length < 1) {
                    s7.x("LZMA properties too short");
                    return null;
                }
                byte b = bArr3[0];
                int iR = (int) a40.r(bArr3, 1, 4);
                if (iR > 2147483632) {
                    s7.y(str, "Dictionary larger than 4GiB maximum size used in ");
                    return null;
                }
                int i3 = o50.n;
                if (iR < 0 || iR > 2147483632) {
                    throw new b31("LZMA dictionary is too big for this implementation");
                }
                int i4 = b & 255;
                if (i4 > 224) {
                    throw new ql("Invalid LZMA properties byte");
                }
                int i5 = i4 % 45;
                int i6 = i5 / 9;
                int i7 = i5 - (i6 * 9);
                if (i7 < 0 || i7 > 8 || i6 < 0 || i6 > 4) {
                    s7.h("Invalid lc or lp");
                    return null;
                }
                int iE = ((1536 << (i7 + i6)) / 1024) + (o50.e(iR) / 1024) + 10;
                if (iE > i) {
                    throw new qs(i, iE);
                }
                o50 o50Var = new o50(inputStream, j, b, iR);
                o50Var.j = true;
                return o50Var;
        }
    }

    @Override // defpackage.m
    public Object b(ag agVar) throws IOException {
        int i = 1;
        switch (this.b) {
            case 5:
                byte[] bArr = agVar.d;
                if (bArr != null && bArr.length != 0) {
                    i = 1 + (bArr[0] & 255);
                }
                return Integer.valueOf(i);
            case 6:
                return Integer.valueOf(c(agVar));
            case 7:
                byte[] bArr2 = agVar.d;
                if (bArr2 == null) {
                    s7.x("Missing LZMA properties");
                    return null;
                }
                if (bArr2.length < 1) {
                    s7.x("LZMA properties too short");
                    return null;
                }
                int i2 = bArr2[0] & 255;
                int i3 = i2 / 45;
                int i4 = i2 - (i3 * 45);
                int i5 = i4 / 9;
                int i6 = i4 - (i5 * 9);
                m50 m50Var = new m50();
                try {
                    m50Var.d = m50.e[6];
                    if (i3 < 0 || i3 > 4) {
                        throw new b31(c40.k("pb must not exceed 4: ", i3));
                    }
                    if (i6 < 0 || i5 < 0 || i6 > 4 || i5 > 4 || i6 + i5 > 4) {
                        throw new b31(c40.j(i6, i5, "lc + lp must not exceed 4: ", " + "));
                    }
                    int iR = (int) a40.r(bArr2, 1, 4);
                    if (iR < 4096) {
                        throw new b31(gg0.b(iR, "LZMA2 dictionary size must be at least 4 KiB: ", " B"));
                    }
                    if (iR > 805306368) {
                        throw new b31(gg0.b(iR, "LZMA2 dictionary size must not exceed 768 MiB: ", " B"));
                    }
                    m50Var.d = iR;
                    return m50Var;
                } catch (b31 unused) {
                    throw new RuntimeException();
                }
            default:
                return super.b(agVar);
        }
    }
}
