package defpackage;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.attribute.FileTime;
import java.time.DateTimeException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hy0 implements x7 {
    public static final Pattern o = Pattern.compile("-?\\d{1,19}(?:\\.\\d{1,19})?");
    public long e;
    public boolean f;
    public byte g;
    public List h;
    public boolean i;
    public long j;
    public boolean k;
    public boolean l;
    public boolean m;
    public String d = "";
    public final HashMap n = new HashMap();

    public hy0(HashMap map, byte[] bArr, td0 td0Var) throws IOException {
        String property = System.getProperty("user.name", "");
        if (property.length() > 31) {
            property.substring(0, 31);
        }
        int i = s20.a;
        try {
            e(map, bArr, td0Var);
        } catch (IllegalArgumentException e) {
            throw new IOException("Corrupted TAR archive.", e);
        }
    }

    public static void a(long j) {
        if (j <= 0) {
            return;
        }
        int i = qv.b;
        FileTime.from(j, TimeUnit.SECONDS);
    }

    public static boolean b(int i, byte[] bArr) {
        if ((bArr[i] & 128) == 0) {
            for (int i2 = 0; i2 < 11; i2++) {
                byte b = bArr[i + i2];
                if (b < 48 || b > 55) {
                    return true;
                }
            }
            byte b2 = bArr[i + 11];
            if (b2 != 32 && b2 != 0) {
                return true;
            }
        }
        return false;
    }

    public static Instant d(String str) throws IOException {
        if (!o.matcher(str).matches()) {
            s7.x(gg0.s("Corrupted PAX header. Time field value is invalid '", str, "'"));
            return null;
        }
        BigDecimal bigDecimal = new BigDecimal(str);
        try {
            return Instant.ofEpochSecond(bigDecimal.longValue(), bigDecimal.remainder(BigDecimal.ONE).movePointRight(9).longValue());
        } catch (ArithmeticException | DateTimeException e) {
            throw new IOException(gg0.s("Corrupted PAX header. Time field value is invalid '", str, "'"), e);
        }
    }

    public final boolean c() {
        return this.g == 83 || this.k || this.m;
    }

    public final void e(Map map, byte[] bArr, bc1 bc1Var) throws IOException {
        String str;
        byte b;
        this.d = ly0.b(bArr, 0, 100, bc1Var);
        ly0.d(bArr, 100, 8);
        ly0.d(bArr, 108, 8);
        ly0.d(bArr, 116, 8);
        long jD = ly0.d(bArr, 124, 12);
        this.e = jD;
        long j = 0;
        if (jD < 0) {
            s7.x("broken archive, entry with negative size");
            return;
        }
        long jD2 = ly0.d(bArr, 136, 12);
        int i = qv.b;
        FileTime.from(jD2, TimeUnit.SECONDS);
        int i2 = 148;
        long jC = ly0.c(bArr, 148, 8);
        int i3 = 0;
        long j2 = 0;
        while (true) {
            byte b2 = 32;
            if (i3 >= bArr.length) {
                break;
            }
            byte b3 = bArr[i3];
            if (i2 > i3 || i3 >= 156) {
                b2 = b3;
            }
            j += b2 & 255;
            j2 += b2;
            i3++;
            i2 = 148;
        }
        this.f = jC == j || jC == j2;
        this.g = bArr[156];
        ly0.b(bArr, 157, 100, bc1Var);
        ly0.a(bArr, 257, 6);
        ly0.a(bArr, 263, 2);
        ly0.b(bArr, 265, 32, bc1Var);
        ly0.b(bArr, 297, 32, bc1Var);
        byte b4 = this.g;
        if (b4 == 51 || b4 == 52) {
            ly0.d(bArr, 329, 8);
            ly0.d(bArr, 337, 8);
        }
        if (ym.x("ustar ", bArr, 257, 6)) {
            a(ly0.d(bArr, 345, 12));
            a(ly0.d(bArr, 357, 12));
            this.h = new ArrayList(ly0.g(bArr, 386, 4));
            this.i = bArr[482] == 1;
            this.j = ly0.c(bArr, 483, 12);
            return;
        }
        if (ym.x("ustar\u0000", bArr, 257, 6) && (ym.x("tar\u0000", bArr, 508, 4) || ((str = (String) map.get("SCHILY.archtype")) == null ? !(((b = bArr[475]) != 0 && (bArr[156] != 77 || ((bArr[464] & 128) == 0 && b != 32))) || b(476, bArr) || b(488, bArr)) : "xustar".equals(str) || "exustar".equals(str)))) {
            String strB = ly0.b(bArr, 345, 131, bc1Var);
            if (!strB.isEmpty()) {
                StringBuilder sbO = c40.o(strB, "/");
                sbO.append(this.d);
                this.d = sbO.toString();
            }
            a(ly0.d(bArr, 476, 12));
            a(ly0.d(bArr, 488, 12));
            return;
        }
        String strB2 = ly0.b(bArr, 345, 155, bc1Var);
        if (isDirectory() && !this.d.endsWith("/")) {
            this.d = gg0.i(new StringBuilder(), this.d, "/");
        }
        if (strB2.isEmpty()) {
            return;
        }
        StringBuilder sbO2 = c40.o(strB2, "/");
        sbO2.append(this.d);
        this.d = sbO2.toString();
    }

    public final boolean equals(Object obj) {
        return obj != null && hy0.class == obj.getClass() && this.d.equals(((hy0) obj).d);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "os.name"
            r1 = 0
            r2 = 0
            r3 = 1
            int r4 = defpackage.nw0.a     // Catch: java.lang.SecurityException -> L27
            int r4 = r0.length()     // Catch: java.lang.SecurityException -> L27
            if (r4 != 0) goto Lf
            r4 = r3
            goto L10
        Lf:
            r4 = r2
        L10:
            if (r4 == 0) goto L13
            goto L27
        L13:
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.SecurityException -> L27
            if (r0 == 0) goto L22
            int r4 = r0.length()     // Catch: java.lang.SecurityException -> L27
            if (r4 != 0) goto L20
            goto L22
        L20:
            r4 = r2
            goto L23
        L22:
            r4 = r3
        L23:
            if (r4 == 0) goto L26
            goto L27
        L26:
            r1 = r0
        L27:
            if (r1 == 0) goto L73
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r0 = r1.toLowerCase(r0)
            java.lang.String r1 = "windows"
            boolean r1 = r0.startsWith(r1)
            r4 = 58
            if (r1 == 0) goto L5f
            int r0 = r6.length()
            r1 = 2
            if (r0 <= r1) goto L73
            char r0 = r6.charAt(r2)
            char r2 = r6.charAt(r3)
            if (r2 != r4) goto L73
            r2 = 97
            if (r0 < r2) goto L52
            r2 = 122(0x7a, float:1.71E-43)
            if (r0 <= r2) goto L5a
        L52:
            r2 = 65
            if (r0 < r2) goto L73
            r2 = 90
            if (r0 > r2) goto L73
        L5a:
            java.lang.String r6 = r6.substring(r1)
            goto L73
        L5f:
            java.lang.String r1 = "netware"
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L73
            int r0 = r6.indexOf(r4)
            r1 = -1
            if (r0 == r1) goto L73
            int r0 = r0 + r3
            java.lang.String r6 = r6.substring(r0)
        L73:
            char r0 = java.io.File.separatorChar
            r1 = 47
            java.lang.String r6 = r6.replace(r0, r1)
        L7b:
            java.lang.String r0 = "/"
            boolean r0 = r6.startsWith(r0)
            if (r0 == 0) goto L88
            java.lang.String r6 = r6.substring(r3)
            goto L7b
        L88:
            r5.d = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy0.f(java.lang.String):void");
    }

    @Override // defpackage.x7
    public final String getName() {
        return this.d;
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override // defpackage.x7
    public final boolean isDirectory() {
        byte b = this.g;
        if (b == 53) {
            return true;
        }
        return (b == 120 || b == 88 || b == 103 || !this.d.endsWith("/")) ? false : true;
    }
}
