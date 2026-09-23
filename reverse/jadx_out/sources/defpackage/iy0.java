package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class iy0 extends z7 {
    public static final /* synthetic */ int s = 0;
    public final byte[] g;
    public final byte[] h;
    public final int i;
    public boolean j;
    public long k;
    public long l;
    public ArrayList m;
    public int n;
    public hy0 o;
    public final td0 p;
    public HashMap q;
    public final ArrayList r;

    public iy0(InputStream inputStream, int i) {
        super(inputStream, null);
        this.g = new byte[256];
        this.q = new HashMap();
        this.r = new ArrayList();
        this.p = cc1.a(null);
        this.h = new byte[512];
        this.i = 10240;
    }

    public final byte[] A() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            byte[] bArr = this.g;
            int i = read(bArr);
            if (i < 0) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
        B();
        if (this.o == null) {
            return null;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length;
        while (length > 0 && byteArray[length - 1] == 0) {
            length--;
        }
        return length != byteArray.length ? Arrays.copyOf(byteArray, length) : byteArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0106 A[Catch: NumberFormatException -> 0x010a, TryCatch #1 {NumberFormatException -> 0x010a, blocks: (B:49:0x00f2, B:57:0x0106, B:60:0x010c, B:62:0x0114), top: B:88:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010c A[Catch: NumberFormatException -> 0x010a, TryCatch #1 {NumberFormatException -> 0x010a, blocks: (B:49:0x00f2, B:57:0x0106, B:60:0x010c, B:62:0x0114), top: B:88:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.hy0 B() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy0.B():hy0");
    }

    public final byte[] C() throws IOException {
        boolean z;
        InputStream inputStream = ((FilterInputStream) this).in;
        byte[] bArr = this.h;
        int i = s20.a;
        boolean z2 = false;
        int iA = s20.a(inputStream, bArr, 0, bArr.length);
        h(iA);
        byte[] bArr2 = this.h;
        byte[] bArr3 = iA != bArr2.length ? null : bArr2;
        if (bArr3 != null) {
            int length = bArr2.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (bArr3[i2] != 0) {
                    z = false;
                    break;
                }
            }
            z = true;
        } else {
            z = true;
        }
        this.j = z;
        if (!z || bArr3 == null) {
            return bArr3;
        }
        boolean zMarkSupported = ((FilterInputStream) this).in.markSupported();
        if (zMarkSupported) {
            ((FilterInputStream) this).in.mark(this.h.length);
        }
        try {
            InputStream inputStream2 = ((FilterInputStream) this).in;
            byte[] bArr4 = this.h;
            int i3 = s20.a;
            int iA2 = s20.a(inputStream2, bArr4, 0, bArr4.length);
            h(iA2);
            byte[] bArr5 = this.h;
            byte[] bArr6 = iA2 != bArr5.length ? null : bArr5;
            if (bArr6 != null) {
                int length2 = bArr5.length;
                for (int i4 = 0; i4 < length2; i4++) {
                    if (bArr6[i4] != 0) {
                        break;
                    }
                }
                z2 = true;
            } else {
                z2 = true;
            }
            if (!z2 && zMarkSupported) {
            }
            long j = this.e % this.i;
            if (j > 0) {
                h(r20.a(((FilterInputStream) this).in, this.i - j, new dv(17)));
            }
            return null;
        } finally {
            if (zMarkSupported) {
                l(this.h.length);
                ((FilterInputStream) this).in.reset();
            }
        }
    }

    public final boolean D() {
        hy0 hy0Var = this.o;
        return hy0Var != null && hy0Var.isDirectory();
    }

    public final void E() throws IOException {
        ArrayList arrayList = new ArrayList();
        HashMap mapE = ly0.e(this, arrayList, this.q, this.k);
        char c = 0;
        char c2 = 1;
        if (mapE.containsKey("GNU.sparse.map")) {
            String str = (String) mapE.get("GNU.sparse.map");
            ArrayList arrayList2 = new ArrayList();
            String[] strArrSplit = str.split(",");
            if (strArrSplit.length % 2 == 1) {
                s7.x("Corrupted TAR archive. Bad format in GNU.sparse.map PAX Header");
                return;
            }
            for (int i = 0; i < strArrSplit.length; i += 2) {
                long jB = z11.B(strArrSplit[i], 10);
                if (jB < 0) {
                    s7.x("Corrupted TAR archive. Sparse struct offset contains negative value");
                    return;
                }
                long jB2 = z11.B(strArrSplit[i + 1], 10);
                if (jB2 < 0) {
                    s7.x("Corrupted TAR archive. Sparse struct numbytes contains negative value");
                    return;
                }
                arrayList2.add(new ky0(jB, jB2));
            }
            arrayList = new ArrayList(Collections.unmodifiableList(arrayList2));
        }
        B();
        if (this.o == null) {
            s7.x("premature end of tar archive. Didn't find any entry after PAX header.");
            return;
        }
        p(mapE, arrayList);
        if (this.o.l) {
            InputStream inputStream = ((FilterInputStream) this).in;
            int length = this.h.length;
            ArrayList arrayList3 = new ArrayList();
            long[] jArrF = ly0.f(inputStream);
            long j = jArrF[0];
            if (j < 0) {
                s7.x("Corrupted TAR archive. Negative value in sparse headers block");
                return;
            }
            long j2 = jArrF[1];
            while (true) {
                long j3 = j - 1;
                if (j <= 0) {
                    long j4 = length;
                    r20.a(inputStream, j4 - (j2 % j4), new dv(14));
                    this.o.h = arrayList3;
                    break;
                }
                long[] jArrF2 = ly0.f(inputStream);
                long j5 = jArrF2[c];
                if (j5 < 0) {
                    s7.x("Corrupted TAR archive. Sparse header block offset contains negative value");
                    return;
                }
                long j6 = j2 + jArrF2[c2];
                long[] jArrF3 = ly0.f(inputStream);
                char c3 = c;
                char c4 = c2;
                long j7 = jArrF3[c3];
                if (j7 < 0) {
                    s7.x("Corrupted TAR archive. Sparse header block numbytes contains negative value");
                    return;
                }
                j2 = j6 + jArrF3[c4];
                arrayList3.add(new ky0(j5, j7));
                j = j3;
                c = c3;
                c2 = c4;
            }
        }
        z();
    }

    public final int F(byte[] bArr, int i, int i2) throws IOException {
        ArrayList arrayList = this.m;
        if (arrayList == null || arrayList.isEmpty()) {
            return ((FilterInputStream) this).in.read(bArr, i, i2);
        }
        if (this.n >= this.m.size()) {
            return -1;
        }
        int i3 = ((InputStream) this.m.get(this.n)).read(bArr, i, i2);
        if (this.n == this.m.size() - 1) {
            return i3;
        }
        if (i3 == -1) {
            this.n++;
            return F(bArr, i, i2);
        }
        if (i3 >= i2) {
            return i3;
        }
        this.n++;
        int iF = F(bArr, i + i3, i2 - i3);
        return iF == -1 ? i3 : i3 + iF;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        if (D()) {
            return 0;
        }
        hy0 hy0Var = this.o;
        long j = (!hy0Var.c() ? hy0Var.e : hy0Var.j) - this.l;
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ArrayList arrayList = this.m;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((InputStream) obj).close();
            }
        }
        ((FilterInputStream) this).in.close();
    }

    @Override // defpackage.z7
    public final boolean e(x7 x7Var) {
        return x7Var instanceof hy0;
    }

    @Override // defpackage.z7
    public final x7 j() {
        return B();
    }

    @Override // defpackage.z7, java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
    }

    public final void p(HashMap map, ArrayList arrayList) throws IOException {
        String str;
        String str2;
        hy0 hy0Var = this.o;
        hy0Var.getClass();
        for (Map.Entry entry : map.entrySet()) {
            str = (String) entry.getKey();
            str2 = (String) entry.getValue();
            str.getClass();
            switch (str) {
                case "SCHILY.devmajor":
                    int iA = z11.A(str2, 10);
                    if (iA >= 0) {
                        if (iA < 0) {
                            s7.h(c40.k("Major device number is out of range: ", iA));
                            return;
                        }
                        break;
                    } else {
                        s7.x("Corrupted TAR archive. Dev-Major is negative");
                        return;
                    }
                case "SCHILY.devminor":
                    int iA2 = z11.A(str2, 10);
                    if (iA2 >= 0) {
                        if (iA2 < 0) {
                            s7.h(c40.k("Minor device number is out of range: ", iA2));
                            return;
                        }
                        break;
                    } else {
                        s7.x("Corrupted TAR archive. Dev-Minor is negative");
                        return;
                    }
                case "GNU.sparse.realsize":
                    hy0Var.k = true;
                    hy0Var.l = true;
                    if (map.containsKey("GNU.sparse.name")) {
                        hy0Var.d = (String) map.get("GNU.sparse.name");
                    }
                    if (map.containsKey("GNU.sparse.realsize")) {
                        hy0Var.j = z11.A((String) map.get("GNU.sparse.realsize"), 10);
                        break;
                    } else {
                        break;
                    }
                case "GNU.sparse.size":
                    hy0Var.k = true;
                    hy0Var.j = z11.A((String) map.get("GNU.sparse.size"), 10);
                    if (map.containsKey("GNU.sparse.name")) {
                        hy0Var.d = (String) map.get("GNU.sparse.name");
                        break;
                    } else {
                        break;
                    }
                case "gid":
                    z11.B(str2, 10);
                    break;
                case "uid":
                    z11.B(str2, 10);
                    break;
                case "path":
                    hy0Var.f(str2);
                    break;
                case "size":
                    long jB = z11.B(str2, 10);
                    if (jB >= 0) {
                        if (jB < 0) {
                            throw new IllegalArgumentException("Size is out of range: " + jB);
                        }
                        hy0Var.e = jB;
                        break;
                    } else {
                        s7.x("Corrupted TAR archive. Entry size is negative");
                        return;
                    }
                case "atime":
                    FileTime.from(hy0.d(str2));
                    break;
                case "ctime":
                    FileTime.from(hy0.d(str2));
                    break;
                case "gname":
                case "uname":
                case "linkpath":
                    break;
                case "mtime":
                    FileTime fileTimeFrom = FileTime.from(hy0.d(str2));
                    Objects.requireNonNull(fileTimeFrom, "time");
                    nh0.r(fileTimeFrom);
                    break;
                case "LIBARCHIVE.creationtime":
                    FileTime.from(hy0.d(str2));
                    break;
                case "SCHILY.filetype":
                    if ("sparse".equals(str2)) {
                        hy0Var.m = true;
                        if (map.containsKey("SCHILY.realsize")) {
                            hy0Var.j = z11.B((String) map.get("SCHILY.realsize"), 10);
                            break;
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                default:
                    hy0Var.n.put(str, str2);
                    break;
            }
        }
        this.o.h = arrayList;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (!this.j && !D()) {
            hy0 hy0Var = this.o;
            if (hy0Var == null) {
                s7.q("No current tar entry");
                return 0;
            }
            if (this.l < (!hy0Var.c() ? hy0Var.e : hy0Var.j)) {
                int iMin = Math.min(i2, available());
                int iF = this.o.c() ? F(bArr, i, iMin) : ((FilterInputStream) this).in.read(bArr, i, iMin);
                if (iF != -1) {
                    long j = iF;
                    h(j);
                    this.l += j;
                    return iF;
                }
                if (iMin <= 0) {
                    this.j = true;
                    return iF;
                }
                s7.x("Truncated TAR archive");
                return 0;
            }
        }
        return -1;
    }

    @Override // defpackage.z7, java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip;
        long jSkip2 = 0;
        if (j <= 0 || D()) {
            return 0L;
        }
        long jAvailable = ((FilterInputStream) this).in.available();
        hy0 hy0Var = this.o;
        long jMin = Math.min(j, (!hy0Var.c() ? hy0Var.e : hy0Var.j) - this.l);
        if (this.o.c()) {
            ArrayList arrayList = this.m;
            if (arrayList == null || arrayList.isEmpty()) {
                jSkip = ((FilterInputStream) this).in.skip(jMin);
            } else {
                while (jSkip2 < jMin && this.n < this.m.size()) {
                    jSkip2 += ((InputStream) this.m.get(this.n)).skip(jMin - jSkip2);
                    if (jSkip2 < jMin) {
                        this.n++;
                    }
                }
                jSkip = jSkip2;
            }
        } else {
            InputStream inputStream = ((FilterInputStream) this).in;
            int i = s20.a;
            jSkip = r20.a(inputStream, jMin, new dv(17));
            if (((FilterInputStream) this).in instanceof FileInputStream) {
                jSkip = Math.min(jSkip, jAvailable);
            }
            if (jSkip != jMin) {
                s7.x("Truncated TAR archive");
                return 0L;
            }
        }
        h(jSkip);
        this.l += jSkip;
        return jSkip;
    }

    public final void z() throws IOException {
        List<ky0> list;
        this.n = -1;
        this.m = new ArrayList();
        hy0 hy0Var = this.o;
        List list2 = hy0Var.h;
        if (list2 == null || list2.isEmpty()) {
            list = Collections.EMPTY_LIST;
        } else {
            list = (List) hy0Var.h.stream().filter(new wt0(1)).sorted(Comparator.comparingLong(new yt0(1))).collect(Collectors.toList());
            int size = list.size();
            int i = 0;
            while (i < size) {
                ky0 ky0Var = (ky0) list.get(i);
                i++;
                if (i < size && ky0Var.a + ky0Var.b > ((ky0) list.get(i)).a) {
                    s7.x(gg0.i(new StringBuilder("Corrupted TAR archive. Sparse blocks for "), hy0Var.d, " overlap each other."));
                    return;
                } else if (ky0Var.a + ky0Var.b < 0) {
                    s7.x(gg0.i(new StringBuilder("Unreadable TAR archive. Offset and numbytes for sparse block in "), hy0Var.d, " too large."));
                    return;
                }
            }
            if (!list.isEmpty()) {
                ky0 ky0Var2 = (ky0) list.get(size - 1);
                if (ky0Var2.a + ky0Var2.b > (!hy0Var.c() ? hy0Var.e : hy0Var.j)) {
                    s7.x("Corrupted TAR archive. Sparse block extends beyond real size of the entry");
                    return;
                }
            }
        }
        jy0 jy0Var = new jy0();
        long j = 0;
        for (ky0 ky0Var3 : list) {
            long j2 = ky0Var3.a - j;
            if (j2 < 0) {
                s7.x("Corrupted struct sparse detected");
                return;
            }
            if (j2 > 0) {
                this.m.add(new cb(jy0Var, j2));
            }
            if (ky0Var3.b > 0) {
                this.m.add(new cb(((FilterInputStream) this).in, ky0Var3.b));
            }
            j = ky0Var3.a + ky0Var3.b;
        }
        if (this.m.isEmpty()) {
            return;
        }
        this.n = 0;
    }
}
