package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class j31 {
    public static final byte[] a;
    public static final t00 b = z30.O(new String[0]);
    public static final nq0 c;
    public static final ig0 d;
    public static final TimeZone e;
    public static final c31 f;
    public static final String g;

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0153, code lost:
    
        continue;
     */
    static {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j31.<clinit>():void");
    }

    public static final boolean a(d20 d20Var, d20 d20Var2) {
        d20Var.getClass();
        d20Var2.getClass();
        return a40.a(d20Var.d, d20Var2.d) && d20Var.e == d20Var2.e && a40.a(d20Var.a, d20Var2.a);
    }

    public static final int b(long j, TimeUnit timeUnit) {
        if (j < 0) {
            xy0.a("timeout".concat(" < 0"));
            return 0;
        }
        if (timeUnit == null) {
            s7.q("unit == null");
            return 0;
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            s7.c("timeout".concat(" too large."));
            return 0;
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        s7.c("timeout".concat(" too small."));
        return 0;
    }

    public static final void c(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void d(Closeable closeable) throws IOException {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void e(Socket socket) throws IOException {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!a40.a(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final int f(int i, int i2, String str, String str2) {
        while (i < i2) {
            if (pw0.m0(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int g(String str, char c2, int i, int i2) {
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final String h(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0036, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean i(java.lang.String[] r7, java.lang.String[] r8, java.util.Comparator r9) {
        /*
            r7.getClass()
            int r0 = r7.length
            r1 = 0
            if (r0 != 0) goto L8
            goto L39
        L8:
            if (r8 == 0) goto L39
            int r0 = r8.length
            if (r0 != 0) goto Le
            goto L39
        Le:
            int r0 = r7.length
            r2 = r1
        L10:
            if (r2 >= r0) goto L39
            r3 = r7[r2]
            r4 = r1
        L15:
            int r5 = r8.length
            r6 = 1
            if (r4 >= r5) goto L1b
            r5 = r6
            goto L1c
        L1b:
            r5 = r1
        L1c:
            if (r5 == 0) goto L36
            int r5 = r4 + 1
            r4 = r8[r4]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L2b
            int r4 = r9.compare(r3, r4)
            if (r4 != 0) goto L29
            return r6
        L29:
            r4 = r5
            goto L15
        L2b:
            r7 = move-exception
            java.util.NoSuchElementException r8 = new java.util.NoSuchElementException
            java.lang.String r7 = r7.getMessage()
            r8.<init>(r7)
            throw r8
        L36:
            int r2 = r2 + 1
            goto L10
        L39:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j31.i(java.lang.String[], java.lang.String[], java.util.Comparator):boolean");
    }

    public static final long j(lq0 lq0Var) {
        String strA = lq0Var.i.a("Content-Length");
        if (strA == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List k(Object... objArr) {
        Object[] objArr2 = (Object[]) objArr.clone();
        List listUnmodifiableList = Collections.unmodifiableList(jg.c0(Arrays.copyOf(objArr2, objArr2.length)));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final int l(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (a40.j(cCharAt, 31) <= 0 || a40.j(cCharAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int m(int i, int i2, String str) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int n(int i, int i2, String str) {
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3--;
            }
        }
        return i;
    }

    public static final String[] o(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr2.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean p(String str) {
        str.getClass();
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int q(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final Charset r(pb pbVar, Charset charset) {
        pbVar.getClass();
        charset.getClass();
        int iO = pbVar.o(d);
        if (iO == -1) {
            return charset;
        }
        if (iO == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            charset2.getClass();
            return charset2;
        }
        if (iO == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            charset3.getClass();
            return charset3;
        }
        if (iO == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            charset4.getClass();
            return charset4;
        }
        if (iO == 3) {
            Charset charset5 = rd.a;
            Charset charset6 = rd.e;
            if (charset6 != null) {
                return charset6;
            }
            Charset charsetForName = Charset.forName("UTF-32BE");
            charsetForName.getClass();
            rd.e = charsetForName;
            return charsetForName;
        }
        if (iO != 4) {
            throw new AssertionError();
        }
        Charset charset7 = rd.a;
        Charset charset8 = rd.d;
        if (charset8 != null) {
            return charset8;
        }
        Charset charsetForName2 = Charset.forName("UTF-32LE");
        charsetForName2.getClass();
        rd.d = charsetForName2;
        return charsetForName2;
    }

    public static final int s(pb pbVar) {
        pbVar.getClass();
        return (pbVar.readByte() & 255) | ((pbVar.readByte() & 255) << 16) | ((pbVar.readByte() & 255) << 8);
    }

    public static final boolean t(nv0 nv0Var, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        long jNanoTime = System.nanoTime();
        long jC = nv0Var.a().e() ? nv0Var.a().c() - jNanoTime : Long.MAX_VALUE;
        nv0Var.a().d(Math.min(jC, timeUnit.toNanos(i)) + jNanoTime);
        try {
            hb hbVar = new hb();
            while (nv0Var.b(8192L, hbVar) != -1) {
                hbVar.skip(hbVar.e);
            }
            if (jC == Long.MAX_VALUE) {
                nv0Var.a().a();
                return true;
            }
            nv0Var.a().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                nv0Var.a().a();
                return false;
            }
            nv0Var.a().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                nv0Var.a().a();
            } else {
                nv0Var.a().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final t00 u(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r00 r00Var = (r00) it.next();
            rb rbVar = r00Var.a;
            rb rbVar2 = r00Var.b;
            String strI = rbVar.i();
            String strI2 = rbVar2.i();
            arrayList.add(strI);
            arrayList.add(pw0.L0(strI2).toString());
        }
        return new t00((String[]) arrayList.toArray(new String[0]));
    }

    public static final String v(d20 d20Var, boolean z) {
        d20Var.getClass();
        int i = d20Var.e;
        String str = d20Var.d;
        if (pw0.l0(str, ":", false)) {
            str = "[" + str + ']';
        }
        if (!z) {
            String str2 = d20Var.a;
            str2.getClass();
            if (i == (str2.equals("http") ? 80 : str2.equals("https") ? 443 : -1)) {
                return str;
            }
        }
        return str + ':' + i;
    }

    public static final List w(List list) {
        list.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final int x(String str, int i) throws NumberFormatException {
        if (str != null) {
            try {
                long j = Long.parseLong(str);
                if (j > 2147483647L) {
                    return Integer.MAX_VALUE;
                }
                if (j < 0) {
                    return 0;
                }
                return (int) j;
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }
}
