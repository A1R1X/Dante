package defpackage;

import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class vb1 extends ZipEntry implements x7 {
    public int d;
    public long e;
    public int f;
    public dc1[] g;
    public u21 h;
    public String i;
    public zz j;
    public long k;
    public long l;
    public boolean m;
    public long n;

    static {
        new LinkedList();
    }

    public final dc1[] a() {
        dc1[] dc1VarArr = this.g;
        u21 u21Var = this.h;
        if (dc1VarArr == null) {
            return u21Var == null ? ev.b : new dc1[]{u21Var};
        }
        if (u21Var == null) {
            return dc1VarArr;
        }
        dc1[] dc1VarArr2 = (dc1[]) Arrays.copyOf(dc1VarArr, dc1VarArr.length + 1);
        dc1VarArr2[this.g.length] = this.h;
        return dc1VarArr2;
    }

    public final byte[] b() {
        byte[] bArrC;
        dc1[] dc1VarArrA = a();
        ConcurrentHashMap concurrentHashMap = ev.a;
        int length = dc1VarArrA.length;
        boolean z = length > 0 && (dc1VarArrA[length + (-1)] instanceof u21);
        int i = z ? length - 1 : length;
        int i2 = i * 4;
        for (dc1 dc1Var : dc1VarArrA) {
            i2 += dc1Var.d().d;
        }
        byte[] bArr = new byte[i2];
        int length2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            System.arraycopy(dc1VarArrA[i3].a().a(), 0, bArr, length2, 2);
            System.arraycopy(dc1VarArrA[i3].d().a(), 0, bArr, length2 + 2, 2);
            length2 += 4;
            byte[] bArrC2 = dc1VarArrA[i3].c();
            if (bArrC2 != null) {
                System.arraycopy(bArrC2, 0, bArr, length2, bArrC2.length);
                length2 += bArrC2.length;
            }
        }
        if (z && (bArrC = dc1VarArrA[length - 1].c()) != null) {
            System.arraycopy(bArrC, 0, bArr, length2, bArrC.length);
        }
        return bArr;
    }

    public final dc1 c(gc1 gc1Var) {
        dc1[] dc1VarArr = this.g;
        if (dc1VarArr == null) {
            return null;
        }
        for (dc1 dc1Var : dc1VarArr) {
            if (gc1Var.equals(dc1Var.a())) {
                return dc1Var;
            }
        }
        return null;
    }

    @Override // java.util.zip.ZipEntry
    public final Object clone() {
        vb1 vb1Var = (vb1) super.clone();
        vb1Var.getClass();
        vb1Var.h(a());
        return vb1Var;
    }

    public final void d(dc1 dc1Var) {
        if (dc1Var instanceof u21) {
            this.h = (u21) dc1Var;
            return;
        }
        if (this.g == null) {
            this.g = new dc1[]{dc1Var};
            return;
        }
        if (c(dc1Var.a()) != null) {
            e(dc1Var.a());
        }
        dc1[] dc1VarArr = this.g;
        dc1[] dc1VarArr2 = (dc1[]) Arrays.copyOf(dc1VarArr, dc1VarArr.length + 1);
        dc1VarArr2[dc1VarArr2.length - 1] = dc1Var;
        this.g = dc1VarArr2;
    }

    public final void e(gc1 gc1Var) {
        if (this.g == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (dc1 dc1Var : this.g) {
            if (!gc1Var.equals(dc1Var.a())) {
                arrayList.add(dc1Var);
            }
        }
        if (this.g.length == arrayList.size()) {
            return;
        }
        this.g = (dc1[]) arrayList.toArray(ev.b);
    }

    public final boolean equals(Object obj) {
        byte[] bArr = a40.a;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        vb1 vb1Var = (vb1) obj;
        if (!Objects.equals(getName(), vb1Var.getName())) {
            return false;
        }
        String comment = getComment();
        String comment2 = vb1Var.getComment();
        if (comment == null) {
            comment = "";
        }
        if (comment2 == null) {
            comment2 = "";
        }
        if (!Objects.equals(getLastModifiedTime(), vb1Var.getLastModifiedTime()) || !Objects.equals(getLastAccessTime(), vb1Var.getLastAccessTime()) || !Objects.equals(getCreationTime(), vb1Var.getCreationTime()) || !comment.equals(comment2) || this.f != vb1Var.f || this.d != vb1Var.d || this.e != vb1Var.e || getCrc() != vb1Var.getCrc() || getCompressedSize() != vb1Var.getCompressedSize() || !Arrays.equals(b(), vb1Var.b())) {
            return false;
        }
        byte[] extra = getExtra();
        if (extra == null) {
            extra = bArr;
        }
        byte[] extra2 = vb1Var.getExtra();
        if (extra2 != null) {
            bArr = extra2;
        }
        return Arrays.equals(extra, bArr) && this.k == vb1Var.k && this.l == vb1Var.l && this.j.equals(vb1Var.j);
    }

    public final void f(dc1[] dc1VarArr) {
        if (this.g == null) {
            h(dc1VarArr);
            return;
        }
        for (dc1 dc1Var : dc1VarArr) {
            dc1 dc1VarC = dc1Var instanceof u21 ? this.h : c(dc1Var.a());
            if (dc1VarC == null) {
                d(dc1Var);
            } else {
                byte[] bArrF = dc1Var.f();
                try {
                    dc1VarC.e(bArrF, 0, bArrF.length);
                } catch (ZipException unused) {
                    y21 y21Var = new y21();
                    y21Var.d = dc1VarC.a();
                    y21Var.e = ic1.a(bArrF);
                    y21Var.f = ic1.a(dc1VarC.c());
                    e(dc1VarC.a());
                    d(y21Var);
                }
            }
        }
        g();
    }

    public final void g() {
        FileTime fileTimeFrom;
        FileTime fileTimeFrom2;
        byte[] bArrF;
        dc1[] dc1VarArrA = a();
        ConcurrentHashMap concurrentHashMap = ev.a;
        int length = dc1VarArrA.length;
        boolean z = length > 0 && (dc1VarArrA[length + (-1)] instanceof u21);
        int i = z ? length - 1 : length;
        int i2 = i * 4;
        for (dc1 dc1Var : dc1VarArrA) {
            i2 += dc1Var.b().d;
        }
        byte[] bArr = new byte[i2];
        int length2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            System.arraycopy(dc1VarArrA[i3].a().a(), 0, bArr, length2, 2);
            System.arraycopy(dc1VarArrA[i3].b().a(), 0, bArr, length2 + 2, 2);
            length2 += 4;
            byte[] bArrF2 = dc1VarArrA[i3].f();
            if (bArrF2 != null) {
                System.arraycopy(bArrF2, 0, bArr, length2, bArrF2.length);
                length2 += bArrF2.length;
            }
        }
        if (z && (bArrF = dc1VarArrA[length - 1].f()) != null) {
            System.arraycopy(bArrF, 0, bArr, length2, bArrF.length);
        }
        super.setExtra(bArr);
        dc1 dc1VarC = c(kb1.k);
        if (dc1VarC instanceof kb1) {
            kb1 kb1Var = (kb1) dc1VarC;
            FileTime fileTimeFrom3 = null;
            if (kb1Var.e) {
                ec1 ec1Var = kb1Var.h;
                if (ec1Var != null) {
                    long j = (int) ec1Var.d;
                    int i4 = qv.b;
                    fileTimeFrom2 = FileTime.from(j, TimeUnit.SECONDS);
                } else {
                    fileTimeFrom2 = null;
                }
                if (fileTimeFrom2 != null) {
                    super.setLastModifiedTime(fileTimeFrom2);
                    this.n = fileTimeFrom2.toMillis();
                    this.m = true;
                }
            }
            if (kb1Var.f) {
                ec1 ec1Var2 = kb1Var.i;
                if (ec1Var2 != null) {
                    long j2 = (int) ec1Var2.d;
                    int i5 = qv.b;
                    fileTimeFrom = FileTime.from(j2, TimeUnit.SECONDS);
                } else {
                    fileTimeFrom = null;
                }
                if (fileTimeFrom != null) {
                    super.setLastAccessTime(fileTimeFrom);
                }
            }
            if (kb1Var.g) {
                ec1 ec1Var3 = kb1Var.j;
                if (ec1Var3 != null) {
                    long j3 = (int) ec1Var3.d;
                    int i6 = qv.b;
                    fileTimeFrom3 = FileTime.from(j3, TimeUnit.SECONDS);
                }
                if (fileTimeFrom3 != null) {
                    super.setCreationTime(fileTimeFrom3);
                }
            }
        }
        dc1 dc1VarC2 = c(hb1.g);
        if (dc1VarC2 instanceof hb1) {
            hb1 hb1Var = (hb1) dc1VarC2;
            FileTime fileTimeH = hb1.h(hb1Var.d);
            if (fileTimeH != null) {
                super.setLastModifiedTime(fileTimeH);
                this.n = fileTimeH.toMillis();
                this.m = true;
            }
            FileTime fileTimeH2 = hb1.h(hb1Var.e);
            if (fileTimeH2 != null) {
                super.setLastAccessTime(fileTimeH2);
            }
            FileTime fileTimeH3 = hb1.h(hb1Var.f);
            if (fileTimeH3 != null) {
                super.setCreationTime(fileTimeH3);
            }
        }
    }

    @Override // java.util.zip.ZipEntry
    public final int getMethod() {
        return this.d;
    }

    @Override // java.util.zip.ZipEntry, defpackage.x7
    public final String getName() {
        String str = this.i;
        return str == null ? super.getName() : str;
    }

    @Override // java.util.zip.ZipEntry
    public final long getSize() {
        return this.e;
    }

    @Override // java.util.zip.ZipEntry
    public final long getTime() {
        if (this.m) {
            return getLastModifiedTime().toMillis();
        }
        long j = this.n;
        return j != -1 ? j : super.getTime();
    }

    public final void h(dc1[] dc1VarArr) {
        this.h = null;
        ArrayList arrayList = new ArrayList();
        if (dc1VarArr != null) {
            for (dc1 dc1Var : dc1VarArr) {
                if (dc1Var instanceof u21) {
                    this.h = (u21) dc1Var;
                } else {
                    arrayList.add(dc1Var);
                }
            }
        }
        this.g = (dc1[]) arrayList.toArray(ev.b);
        g();
    }

    @Override // java.util.zip.ZipEntry
    public final int hashCode() {
        return getName().hashCode();
    }

    public final void i() {
        gc1 gc1Var = kb1.k;
        if (c(gc1Var) != null) {
            e(gc1Var);
        }
        gc1 gc1Var2 = hb1.g;
        if (c(gc1Var2) != null) {
            e(gc1Var2);
        }
        if ((getLastAccessTime() == null && getCreationTime() == null) ? this.m : true) {
            FileTime lastModifiedTime = getLastModifiedTime();
            FileTime lastAccessTime = getLastAccessTime();
            FileTime creationTime = getCreationTime();
            int i = qv.b;
            long j = lastModifiedTime != null ? lastModifiedTime.to(TimeUnit.SECONDS) : 0L;
            boolean z = false;
            if (-2147483648L <= j && j <= 2147483647L) {
                long j2 = lastAccessTime != null ? lastAccessTime.to(TimeUnit.SECONDS) : 0L;
                if (-2147483648L <= j2 && j2 <= 2147483647L) {
                    long j3 = creationTime != null ? creationTime.to(TimeUnit.SECONDS) : 0L;
                    if (-2147483648L <= j3 && j3 <= 2147483647L) {
                        z = true;
                    }
                }
            }
            if (z) {
                kb1 kb1Var = new kb1();
                if (lastModifiedTime != null) {
                    ec1 ec1VarG = kb1.g(lastModifiedTime);
                    kb1Var.e = true;
                    kb1Var.d = (byte) (kb1Var.d | 1);
                    kb1Var.h = ec1VarG;
                }
                if (lastAccessTime != null) {
                    ec1 ec1VarG2 = kb1.g(lastAccessTime);
                    kb1Var.f = true;
                    kb1Var.d = (byte) (kb1Var.d | 2);
                    kb1Var.i = ec1VarG2;
                }
                if (creationTime != null) {
                    ec1 ec1VarG3 = kb1.g(creationTime);
                    kb1Var.g = true;
                    kb1Var.d = (byte) (kb1Var.d | 4);
                    kb1Var.j = ec1VarG3;
                }
                d(kb1Var);
            }
            hb1 hb1Var = new hb1();
            if (lastModifiedTime != null) {
                hb1Var.d = hb1.g(lastModifiedTime);
            }
            if (lastAccessTime != null) {
                hb1Var.e = hb1.g(lastAccessTime);
            }
            if (creationTime != null) {
                hb1Var.f = hb1.g(creationTime);
            }
            d(hb1Var);
        }
        g();
    }

    @Override // java.util.zip.ZipEntry, defpackage.x7
    public final boolean isDirectory() {
        return getName().endsWith("/");
    }

    public final void j(String str) {
        if (str != null && this.f == 0 && !str.contains("/")) {
            str = str.replace('\\', '/');
        }
        this.i = str;
    }

    @Override // java.util.zip.ZipEntry
    public final ZipEntry setCreationTime(FileTime fileTime) {
        super.setCreationTime(fileTime);
        i();
        return this;
    }

    @Override // java.util.zip.ZipEntry
    public final void setExtra(byte[] bArr) {
        try {
            f(ev.b(bArr, ub1.e));
        } catch (ZipException e) {
            throw new IllegalArgumentException("Error parsing extra fields for entry: " + getName() + " - " + e.getMessage(), e);
        }
    }

    @Override // java.util.zip.ZipEntry
    public final ZipEntry setLastAccessTime(FileTime fileTime) {
        super.setLastAccessTime(fileTime);
        i();
        return this;
    }

    @Override // java.util.zip.ZipEntry
    public final ZipEntry setLastModifiedTime(FileTime fileTime) {
        super.setLastModifiedTime(fileTime);
        this.n = fileTime.toMillis();
        this.m = true;
        i();
        return this;
    }

    @Override // java.util.zip.ZipEntry
    public final void setMethod(int i) {
        if (i >= 0) {
            this.d = i;
        } else {
            s7.h(c40.k("ZIP compression method can not be negative: ", i));
        }
    }

    @Override // java.util.zip.ZipEntry
    public final void setSize(long j) {
        if (j >= 0) {
            this.e = j;
        } else {
            s7.h("Invalid entry size");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x005b, code lost:
    
        if (r0 != 2162688) goto L12;
     */
    @Override // java.util.zip.ZipEntry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTime(long r7) {
        /*
            r6 = this;
            r0 = 4036608000000(0x3abd8960000, double:1.994349338528E-311)
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 > 0) goto L69
            long r0 = defpackage.ic1.a
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 == 0) goto L5d
            java.time.Instant r0 = defpackage.hc1.b(r7)
            java.time.ZoneId r1 = defpackage.hc1.d()
            java.time.LocalDateTime r0 = defpackage.hc1.c(r0, r1)
            int r1 = defpackage.nh0.a(r0)
            r2 = 2162688(0x210000, double:1.06851E-317)
            r4 = 1980(0x7bc, float:2.775E-42)
            if (r1 >= r4) goto L28
            r0 = r2
            goto L59
        L28:
            int r1 = defpackage.nh0.x(r0)
            int r1 = r1 - r4
            int r1 = r1 << 25
            int r4 = defpackage.hc1.a(r0)
            int r4 = r4 << 21
            r1 = r1 | r4
            int r4 = defpackage.hc1.e(r0)
            int r4 = r4 << 16
            r1 = r1 | r4
            int r4 = defpackage.hc1.f(r0)
            int r4 = r4 << 11
            r1 = r1 | r4
            int r4 = defpackage.hc1.g(r0)
            int r4 = r4 << 5
            r1 = r1 | r4
            int r0 = defpackage.hc1.h(r0)
            int r0 = r0 >> 1
            r0 = r0 | r1
            long r0 = (long) r0
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
        L59:
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L6b
        L5d:
            super.setTime(r7)
            r6.n = r7
            r7 = 0
            r6.m = r7
            r6.i()
            return
        L69:
            int r0 = defpackage.ic1.b
        L6b:
            java.nio.file.attribute.FileTime r7 = defpackage.nh0.h(r7)
            r6.setLastModifiedTime(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vb1.setTime(long):void");
    }
}
