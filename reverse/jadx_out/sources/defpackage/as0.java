package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class as0 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public as0 f;
    public as0 g;

    public as0(byte[] bArr, int i, int i2, boolean z) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = false;
    }

    public final as0 a() {
        as0 as0Var = this.f;
        if (as0Var == this) {
            as0Var = null;
        }
        as0 as0Var2 = this.g;
        as0Var2.getClass();
        as0Var2.f = this.f;
        as0 as0Var3 = this.f;
        as0Var3.getClass();
        as0Var3.g = this.g;
        this.f = null;
        this.g = null;
        return as0Var;
    }

    public final void b(as0 as0Var) {
        as0Var.getClass();
        as0Var.g = this;
        as0Var.f = this.f;
        as0 as0Var2 = this.f;
        as0Var2.getClass();
        as0Var2.g = as0Var;
        this.f = as0Var;
    }

    public final as0 c() {
        this.d = true;
        return new as0(this.a, this.b, this.c, true);
    }

    public final void d(as0 as0Var, int i) {
        as0Var.getClass();
        if (!as0Var.e) {
            s7.q("only owner can write");
            return;
        }
        int i2 = as0Var.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (as0Var.d) {
                throw new IllegalArgumentException();
            }
            int i4 = as0Var.b;
            if (i3 - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = as0Var.a;
            o8.O(bArr, bArr, 0, i4, i2, 2);
            as0Var.c -= as0Var.b;
            as0Var.b = 0;
        }
        byte[] bArr2 = as0Var.a;
        int i5 = as0Var.c;
        int i6 = this.b;
        o8.M(i5, i6, i6 + i, this.a, bArr2);
        as0Var.c += i;
        this.b += i;
    }

    public as0() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }
}
