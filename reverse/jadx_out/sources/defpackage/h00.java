package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class h00 extends sj {
    public float q0 = -1.0f;
    public int r0 = -1;
    public int s0 = -1;
    public pi t0 = this.J;
    public int u0 = 0;
    public boolean v0;

    public h00() {
        this.R.clear();
        this.R.add(this.t0);
        int length = this.Q.length;
        for (int i = 0; i < length; i++) {
            this.Q[i] = this.t0;
        }
    }

    @Override // defpackage.sj
    public final boolean A() {
        return this.v0;
    }

    @Override // defpackage.sj
    public final boolean B() {
        return this.v0;
    }

    @Override // defpackage.sj
    public final void Q(r60 r60Var, boolean z) {
        if (this.T == null) {
            return;
        }
        pi piVar = this.t0;
        r60Var.getClass();
        int iN = r60.n(piVar);
        if (this.u0 == 1) {
            this.Y = iN;
            this.Z = 0;
            L(this.T.k());
            O(0);
            return;
        }
        this.Y = 0;
        this.Z = iN;
        O(this.T.q());
        L(0);
    }

    public final void R(int i) {
        this.t0.l(i);
        this.v0 = true;
    }

    public final void S(int i) {
        if (this.u0 == i) {
            return;
        }
        this.u0 = i;
        ArrayList arrayList = this.R;
        arrayList.clear();
        if (this.u0 == 1) {
            this.t0 = this.I;
        } else {
            this.t0 = this.J;
        }
        arrayList.add(this.t0);
        pi[] piVarArr = this.Q;
        int length = piVarArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            piVarArr[i2] = this.t0;
        }
    }

    @Override // defpackage.sj
    public final void b(r60 r60Var, boolean z) {
        tj tjVar = (tj) this.T;
        if (tjVar == null) {
            return;
        }
        Object objI = tjVar.i(2);
        Object objI2 = tjVar.i(4);
        sj sjVar = this.T;
        boolean z2 = sjVar != null && sjVar.p0[0] == 2;
        if (this.u0 == 0) {
            objI = tjVar.i(3);
            objI2 = tjVar.i(5);
            sj sjVar2 = this.T;
            z2 = sjVar2 != null && sjVar2.p0[1] == 2;
        }
        if (this.v0) {
            pi piVar = this.t0;
            if (piVar.c) {
                mv0 mv0VarK = r60Var.k(piVar);
                r60Var.d(mv0VarK, this.t0.d());
                if (this.r0 != -1) {
                    if (z2) {
                        r60Var.f(r60Var.k(objI2), mv0VarK, 0, 5);
                    }
                } else if (this.s0 != -1 && z2) {
                    mv0 mv0VarK2 = r60Var.k(objI2);
                    r60Var.f(mv0VarK, r60Var.k(objI), 0, 5);
                    r60Var.f(mv0VarK2, mv0VarK, 0, 5);
                }
                this.v0 = false;
                return;
            }
        }
        if (this.r0 != -1) {
            mv0 mv0VarK3 = r60Var.k(this.t0);
            r60Var.e(mv0VarK3, r60Var.k(objI), this.r0, 8);
            if (z2) {
                r60Var.f(r60Var.k(objI2), mv0VarK3, 0, 5);
                return;
            }
            return;
        }
        if (this.s0 != -1) {
            mv0 mv0VarK4 = r60Var.k(this.t0);
            mv0 mv0VarK5 = r60Var.k(objI2);
            r60Var.e(mv0VarK4, mv0VarK5, -this.s0, 8);
            if (z2) {
                r60Var.f(mv0VarK4, r60Var.k(objI), 0, 5);
                r60Var.f(mv0VarK5, mv0VarK4, 0, 5);
                return;
            }
            return;
        }
        if (this.q0 != -1.0f) {
            mv0 mv0VarK6 = r60Var.k(this.t0);
            mv0 mv0VarK7 = r60Var.k(objI2);
            float f = this.q0;
            m8 m8VarL = r60Var.l();
            m8VarL.d.g(mv0VarK6, -1.0f);
            m8VarL.d.g(mv0VarK7, f);
            r60Var.c(m8VarL);
        }
    }

    @Override // defpackage.sj
    public final boolean c() {
        return true;
    }

    @Override // defpackage.sj
    public final pi i(int i) {
        int iU = gg0.u(i);
        if (iU != 1) {
            if (iU != 2) {
                if (iU != 3) {
                    if (iU != 4) {
                        return null;
                    }
                }
            }
            if (this.u0 == 0) {
                return this.t0;
            }
            return null;
        }
        if (this.u0 == 1) {
            return this.t0;
        }
        return null;
    }
}
