package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ir0 extends lr0 implements Iterator {
    public jr0 d;
    public jr0 e;
    public final /* synthetic */ int f;

    public ir0(jr0 jr0Var, jr0 jr0Var2, int i) {
        this.f = i;
        this.d = jr0Var2;
        this.e = jr0Var;
    }

    @Override // defpackage.lr0
    public final void a(jr0 jr0Var) {
        jr0 jr0Var2;
        jr0 jr0VarB = null;
        if (this.d == jr0Var && jr0Var == this.e) {
            this.e = null;
            this.d = null;
        }
        jr0 jr0Var3 = this.d;
        if (jr0Var3 == jr0Var) {
            switch (this.f) {
                case 0:
                    jr0Var2 = jr0Var3.g;
                    break;
                default:
                    jr0Var2 = jr0Var3.f;
                    break;
            }
            this.d = jr0Var2;
        }
        jr0 jr0Var4 = this.e;
        if (jr0Var4 == jr0Var) {
            jr0 jr0Var5 = this.d;
            if (jr0Var4 != jr0Var5 && jr0Var5 != null) {
                jr0VarB = b(jr0Var4);
            }
            this.e = jr0VarB;
        }
    }

    public final jr0 b(jr0 jr0Var) {
        switch (this.f) {
            case 0:
                return jr0Var.f;
            default:
                return jr0Var.g;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.e != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        jr0 jr0Var = this.e;
        jr0 jr0Var2 = this.d;
        this.e = (jr0Var == jr0Var2 || jr0Var2 == null) ? null : b(jr0Var);
        return jr0Var;
    }
}
