package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class zd {
    public final /* synthetic */ int a;
    public long b;
    public Object c;

    public zd(pb pbVar) {
        this.a = 1;
        pbVar.getClass();
        this.c = pbVar;
        this.b = 262144L;
    }

    public void a(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        zd zdVar = (zd) this.c;
        if (zdVar != null) {
            zdVar.a(i - 64);
        }
    }

    public int b(int i) {
        zd zdVar = (zd) this.c;
        if (zdVar == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(((1 << i) - 1) & j);
        }
        if (i < 64) {
            return Long.bitCount(((1 << i) - 1) & this.b);
        }
        return Long.bitCount(this.b) + zdVar.b(i - 64);
    }

    public void c() {
        if (((zd) this.c) == null) {
            this.c = new zd();
        }
    }

    public boolean d(int i) {
        if (i < 64) {
            return ((1 << i) & this.b) != 0;
        }
        c();
        return ((zd) this.c).d(i - 64);
    }

    public void e(int i, boolean z) {
        if (i >= 64) {
            c();
            ((zd) this.c).e(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            i(i);
        } else {
            a(i);
        }
        if (z2 || ((zd) this.c) != null) {
            c();
            ((zd) this.c).e(0, z2);
        }
    }

    public t00 f() {
        ArrayList arrayList = new ArrayList(20);
        while (true) {
            String strM = ((pb) this.c).m(this.b);
            this.b -= strM.length();
            if (strM.length() == 0) {
                return new t00((String[]) arrayList.toArray(new String[0]));
            }
            int iP0 = pw0.p0(strM, ':', 1, 4);
            if (iP0 != -1) {
                String strSubstring = strM.substring(0, iP0);
                String strSubstring2 = strM.substring(iP0 + 1);
                arrayList.add(strSubstring);
                arrayList.add(pw0.L0(strSubstring2).toString());
            } else if (strM.charAt(0) == ':') {
                String strSubstring3 = strM.substring(1);
                arrayList.add("");
                arrayList.add(pw0.L0(strSubstring3).toString());
            } else {
                arrayList.add("");
                arrayList.add(pw0.L0(strM).toString());
            }
        }
    }

    public boolean g(int i) {
        if (i >= 64) {
            c();
            return ((zd) this.c).g(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        zd zdVar = (zd) this.c;
        if (zdVar != null) {
            if (zdVar.d(0)) {
                i(63);
            }
            ((zd) this.c).g(0);
        }
        return z;
    }

    public void h() {
        this.b = 0L;
        zd zdVar = (zd) this.c;
        if (zdVar != null) {
            zdVar.h();
        }
    }

    public void i(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            c();
            ((zd) this.c).i(i - 64);
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                if (((zd) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((zd) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    public zd() {
        this.a = 0;
        this.b = 0L;
    }
}
