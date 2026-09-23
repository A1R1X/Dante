package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class gs implements gs0, hs {
    public final /* synthetic */ int a;
    public final gs0 b;
    public final int c;

    public gs(gs0 gs0Var, int i, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = gs0Var;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                s7.i("count must be non-negative, but was ", i);
                throw null;
            default:
                gs0Var.getClass();
                this.b = gs0Var;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                s7.i("count must be non-negative, but was ", i);
                throw null;
        }
    }

    @Override // defpackage.hs
    public final gs0 a(int i) {
        int i2 = this.a;
        gs0 gs0Var = this.b;
        int i3 = this.c;
        switch (i2) {
            case 0:
                int i4 = i3 + i;
                return i4 < 0 ? new gs(this, i, 1) : new zw0(gs0Var, i3, i4);
            default:
                return i >= i3 ? this : new gs(gs0Var, i, 1);
        }
    }

    @Override // defpackage.hs
    public final gs0 b(int i) {
        int i2 = this.a;
        gs0 gs0Var = this.b;
        int i3 = this.c;
        switch (i2) {
            case 0:
                int i4 = i3 + i;
                return i4 < 0 ? new gs(this, i, 0) : new gs(gs0Var, i4, 0);
            default:
                return i >= i3 ? cu.a : new zw0(gs0Var, i, i3);
        }
    }

    @Override // defpackage.gs0
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new fs(this);
            default:
                return new fs(this, (byte) 0);
        }
    }
}
