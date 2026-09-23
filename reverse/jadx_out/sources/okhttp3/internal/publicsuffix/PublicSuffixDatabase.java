package okhttp3.internal.publicsuffix;

import defpackage.a40;
import defpackage.au;
import defpackage.ch0;
import defpackage.gg0;
import defpackage.gq;
import defpackage.gs;
import defpackage.gs0;
import defpackage.hs;
import defpackage.hs0;
import defpackage.ig;
import defpackage.j00;
import defpackage.p8;
import defpackage.pw0;
import defpackage.qz0;
import defpackage.s7;
import defpackage.sn0;
import defpackage.t8;
import defpackage.ue0;
import defpackage.un0;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class PublicSuffixDatabase {
    public static final byte[] e = {42};
    public static final List f = sn0.z("*");
    public static final PublicSuffixDatabase g = new PublicSuffixDatabase();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    public static List c(String str) {
        List listB0 = pw0.B0(str, new char[]{'.'}, 6);
        if (!a40.a(ig.y0(listB0), "")) {
            return listB0;
        }
        int size = listB0.size() - 1;
        return ig.H0(listB0, size >= 0 ? size : 0);
    }

    public final String a(String str) throws InterruptedException {
        String strF;
        String strF2;
        String strF3;
        List listB0;
        int size;
        int size2;
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List listC = c(unicode);
        List listB02 = au.d;
        int i = 1;
        if (this.a.get() || !this.a.compareAndSet(false, true)) {
            try {
                this.b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e2) {
                        ch0 ch0Var = ch0.a;
                        ch0.a.getClass();
                        ch0.i("Failed to read public suffix list", 5, e2);
                        if (z) {
                        }
                    }
                } finally {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        if (this.c == null) {
            s7.q("Unable to load publicsuffixes.gz resource from the classpath.");
            return null;
        }
        int size3 = listC.size();
        byte[][] bArr = new byte[size3][];
        for (int i2 = 0; i2 < size3; i2++) {
            String str2 = (String) listC.get(i2);
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            byte[] bytes = str2.getBytes(charset);
            bytes.getClass();
            bArr[i2] = bytes;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= size3) {
                strF = null;
                break;
            }
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                a40.H("publicSuffixListBytes");
                throw null;
            }
            strF = gq.f(bArr2, bArr, i3);
            if (strF != null) {
                break;
            }
            i3++;
        }
        if (size3 > 1) {
            byte[][] bArr3 = (byte[][]) bArr.clone();
            int length = bArr3.length - 1;
            for (int i4 = 0; i4 < length; i4++) {
                bArr3[i4] = e;
                byte[] bArr4 = this.c;
                if (bArr4 == null) {
                    a40.H("publicSuffixListBytes");
                    throw null;
                }
                strF2 = gq.f(bArr4, bArr3, i4);
                if (strF2 != null) {
                    break;
                }
            }
            strF2 = null;
        } else {
            strF2 = null;
        }
        if (strF2 != null) {
            int i5 = size3 - 1;
            for (int i6 = 0; i6 < i5; i6++) {
                byte[] bArr5 = this.d;
                if (bArr5 == null) {
                    a40.H("publicSuffixExceptionListBytes");
                    throw null;
                }
                strF3 = gq.f(bArr5, bArr, i6);
                if (strF3 != null) {
                    break;
                }
            }
            strF3 = null;
        } else {
            strF3 = null;
        }
        if (strF3 != null) {
            listB0 = pw0.B0("!".concat(strF3), new char[]{'.'}, 6);
        } else if (strF == null && strF2 == null) {
            listB0 = f;
        } else {
            List listB03 = strF != null ? pw0.B0(strF, new char[]{'.'}, 6) : listB02;
            if (strF2 != null) {
                listB02 = pw0.B0(strF2, new char[]{'.'}, 6);
            }
            listB0 = listB03.size() > listB02.size() ? listB03 : listB02;
        }
        if (listC.size() == listB0.size() && ((String) listB0.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listB0.get(0)).charAt(0) == '!') {
            size = listC.size();
            size2 = listB0.size();
        } else {
            size = listC.size();
            size2 = listB0.size() + 1;
        }
        int i7 = size - size2;
        gs0 p8Var = new p8(i, c(str));
        if (i7 < 0) {
            s7.c(gg0.b(i7, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i7 != 0) {
            p8Var = p8Var instanceof hs ? ((hs) p8Var).b(i7) : new gs(p8Var, i7, 0);
        }
        return hs0.C(p8Var, ".");
    }

    public final void b() {
        try {
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream != null) {
                Logger logger = ue0.a;
                un0 un0Var = new un0(new j00(new t8(resourceAsStream, 1, new qz0())));
                try {
                    long j = un0Var.readInt();
                    un0Var.s(j);
                    byte[] bArrP = un0Var.e.p(j);
                    long j2 = un0Var.readInt();
                    un0Var.s(j2);
                    byte[] bArrP2 = un0Var.e.p(j2);
                    un0Var.close();
                    synchronized (this) {
                        this.c = bArrP;
                        this.d = bArrP2;
                    }
                } finally {
                }
            }
        } finally {
            this.b.countDown();
        }
    }
}
