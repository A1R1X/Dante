package defpackage;

import java.nio.file.attribute.FileTime;
import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hb1 implements dc1 {
    public static final gc1 g = new gc1(10);
    public static final gc1 h = new gc1(1);
    public static final gc1 i = new gc1(24);
    public ac1 d;
    public ac1 e;
    public ac1 f;

    public hb1() {
        ac1 ac1Var = ac1.e;
        this.d = ac1Var;
        this.e = ac1Var;
        this.f = ac1Var;
    }

    public static ac1 g(FileTime fileTime) {
        int i2 = qv.b;
        return new ac1(Math.subtractExact((fileTime.toInstant().getEpochSecond() * qv.a) + (r5.getNano() / 100), -116444736000000000L));
    }

    public static FileTime h(ac1 ac1Var) {
        if (ac1Var == null || ac1.e.equals(ac1Var)) {
            return null;
        }
        return qv.a(ac1Var.d.longValue());
    }

    @Override // defpackage.dc1
    public final gc1 a() {
        return g;
    }

    @Override // defpackage.dc1
    public final gc1 b() {
        return new gc1(32);
    }

    @Override // defpackage.dc1
    public final byte[] c() {
        return f();
    }

    @Override // defpackage.dc1
    public final gc1 d() {
        return b();
    }

    @Override // defpackage.dc1
    public final void e(byte[] bArr, int i2, int i3) {
        int i4 = i3 + i2;
        int i5 = i2 + 4;
        while (i5 + 4 <= i4) {
            int i6 = i5 + 2;
            if (new gc1(i5, bArr).equals(h)) {
                if (i4 - i6 >= 26) {
                    if (i.equals(new gc1(i6, bArr))) {
                        this.d = new ac1(i5 + 4, bArr);
                        this.e = new ac1(i5 + 12, bArr);
                        this.f = new ac1(i5 + 20, bArr);
                        return;
                    }
                    return;
                }
                return;
            }
            i5 = new gc1(i6, bArr).d + 2 + i6;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hb1) {
            hb1 hb1Var = (hb1) obj;
            if (Objects.equals(this.d, hb1Var.d) && Objects.equals(this.e, hb1Var.e) && Objects.equals(this.f, hb1Var.f)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.dc1
    public final byte[] f() {
        byte[] bArr = new byte[32];
        System.arraycopy(h.a(), 0, bArr, 4, 2);
        System.arraycopy(i.a(), 0, bArr, 6, 2);
        System.arraycopy(this.d.a(), 0, bArr, 8, 8);
        System.arraycopy(this.e.a(), 0, bArr, 16, 8);
        System.arraycopy(this.f.a(), 0, bArr, 24, 8);
        return bArr;
    }

    public final int hashCode() {
        ac1 ac1Var = this.d;
        int iHashCode = ac1Var != null ? (-123) ^ ac1Var.d.hashCode() : -123;
        ac1 ac1Var2 = this.e;
        if (ac1Var2 != null) {
            iHashCode ^= Integer.rotateLeft(ac1Var2.d.hashCode(), 11);
        }
        ac1 ac1Var3 = this.f;
        return ac1Var3 != null ? Integer.rotateLeft(ac1Var3.d.hashCode(), 22) ^ iHashCode : iHashCode;
    }

    public final String toString() {
        return "0x000A Zip Extra Field: Modify:[" + h(this.d) + "]  Access:[" + h(this.e) + "]  Create:[" + h(this.f) + "] ";
    }
}
