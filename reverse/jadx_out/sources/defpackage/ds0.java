package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ds0 extends rb {
    public final transient byte[][] h;
    public final transient int[] i;

    public ds0(byte[][] bArr, int[] iArr) {
        super(rb.g.d);
        this.h = bArr;
        this.i = iArr;
    }

    @Override // defpackage.rb
    public final String a() {
        throw null;
    }

    @Override // defpackage.rb
    public final int b() {
        return this.i[this.h.length - 1];
    }

    @Override // defpackage.rb
    public final String c() {
        return new rb(k()).c();
    }

    @Override // defpackage.rb
    public final byte[] d() {
        return k();
    }

    @Override // defpackage.rb
    public final byte e(int i) {
        byte[][] bArr = this.h;
        int length = bArr.length - 1;
        int[] iArr = this.i;
        wa.d(iArr[length], i, 1L);
        int iO = c.O(this, i);
        return bArr[iO][(i - (iO == 0 ? 0 : iArr[iO - 1])) + iArr[bArr.length + iO]];
    }

    @Override // defpackage.rb
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rb)) {
            return false;
        }
        rb rbVar = (rb) obj;
        return rbVar.b() == b() && g(rbVar, b());
    }

    @Override // defpackage.rb
    public final boolean f(int i, int i2, int i3, byte[] bArr) {
        bArr.getClass();
        if (i >= 0 && i <= b() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int i4 = i3 + i;
            int iO = c.O(this, i);
            while (i < i4) {
                int[] iArr = this.i;
                int i5 = iO == 0 ? 0 : iArr[iO - 1];
                int i6 = iArr[iO] - i5;
                byte[][] bArr2 = this.h;
                int i7 = iArr[bArr2.length + iO];
                int iMin = Math.min(i4, i6 + i5) - i;
                int i8 = (i - i5) + i7;
                byte[] bArr3 = bArr2[iO];
                bArr3.getClass();
                for (int i9 = 0; i9 < iMin; i9++) {
                    if (bArr3[i9 + i8] == bArr[i9 + i2]) {
                    }
                }
                i2 += iMin;
                i += iMin;
                iO++;
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.rb
    public final boolean g(rb rbVar, int i) {
        rbVar.getClass();
        if (b() - i >= 0) {
            int iO = c.O(this, 0);
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int[] iArr = this.i;
                int i4 = iO == 0 ? 0 : iArr[iO - 1];
                int i5 = iArr[iO] - i4;
                byte[][] bArr = this.h;
                int i6 = iArr[bArr.length + iO];
                int iMin = Math.min(i, i5 + i4) - i2;
                if (rbVar.f(i3, (i2 - i4) + i6, iMin, bArr[iO])) {
                    i3 += iMin;
                    i2 += iMin;
                    iO++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.rb
    public final rb h() {
        return new rb(k()).h();
    }

    @Override // defpackage.rb
    public final int hashCode() {
        int i = this.e;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.h;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.i;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.e = i3;
        return i3;
    }

    @Override // defpackage.rb
    public final void j(hb hbVar, int i) {
        int iO = c.O(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.i;
            int i3 = iO == 0 ? 0 : iArr[iO - 1];
            int i4 = iArr[iO] - i3;
            byte[][] bArr = this.h;
            int i5 = iArr[bArr.length + iO];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            as0 as0Var = new as0(bArr[iO], i6, i6 + iMin, true);
            as0 as0Var2 = hbVar.d;
            if (as0Var2 == null) {
                as0Var.g = as0Var;
                as0Var.f = as0Var;
                hbVar.d = as0Var;
            } else {
                as0 as0Var3 = as0Var2.g;
                as0Var3.getClass();
                as0Var3.b(as0Var);
            }
            i2 += iMin;
            iO++;
        }
        hbVar.e += i;
    }

    public final byte[] k() {
        byte[] bArr = new byte[b()];
        byte[][] bArr2 = this.h;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.i;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            o8.M(i3, i4, i4 + i6, bArr2[i], bArr);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // defpackage.rb
    public final String toString() {
        return new rb(k()).toString();
    }
}
