package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qn0 extends pn0 {
    public final byte[] c;
    public int d;

    public qn0(h8 h8Var) {
        byte[] bArrA = h8Var.a(65531);
        this.c = bArrA;
        this.d = bArrA.length;
    }

    @Override // defpackage.pn0
    public final void d() throws ql {
        int i = this.a;
        if (((-16777216) & i) == 0) {
            try {
                int i2 = this.b << 8;
                byte[] bArr = this.c;
                int i3 = this.d;
                this.d = i3 + 1;
                this.b = i2 | (bArr[i3] & 255);
                this.a = i << 8;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ql();
            }
        }
    }
}
