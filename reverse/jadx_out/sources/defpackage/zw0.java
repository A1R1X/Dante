package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class zw0 implements gs0, hs {
    public final gs0 a;
    public final int b;
    public final int c;

    public zw0(gs0 gs0Var, int i, int i2) {
        gs0Var.getClass();
        this.a = gs0Var;
        this.b = i;
        this.c = i2;
        if (i < 0) {
            s7.c(c40.k("startIndex should be non-negative, but is ", i));
            throw null;
        }
        if (i2 < 0) {
            s7.c(c40.k("endIndex should be non-negative, but is ", i2));
            throw null;
        }
        if (i2 >= i) {
            return;
        }
        s7.c(c40.j(i2, i, "endIndex should be not less than startIndex, but was ", " < "));
        throw null;
    }

    @Override // defpackage.hs
    public final gs0 a(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? this : new zw0(this.a, i3, i + i3);
    }

    @Override // defpackage.hs
    public final gs0 b(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? cu.a : new zw0(this.a, i3 + i, i2);
    }

    @Override // defpackage.gs0
    public final Iterator iterator() {
        return new b00(this);
    }
}
