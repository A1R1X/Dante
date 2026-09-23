package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m9 extends v00 {
    public int s0;
    public boolean t0;
    public int u0;
    public boolean v0;

    @Override // defpackage.sj
    public final boolean A() {
        return this.v0;
    }

    @Override // defpackage.sj
    public final boolean B() {
        return this.v0;
    }

    public final boolean T() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.r0;
            if (i4 >= i) {
                break;
            }
            sj sjVar = this.q0[i4];
            if ((this.t0 || sjVar.c()) && ((((i2 = this.s0) == 0 || i2 == 1) && !sjVar.A()) || (((i3 = this.s0) == 2 || i3 == 3) && !sjVar.B()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.r0; i5++) {
            sj sjVar2 = this.q0[i5];
            if (this.t0 || sjVar2.c()) {
                if (!z2) {
                    int i6 = this.s0;
                    if (i6 == 0) {
                        iMax = sjVar2.i(2).d();
                    } else if (i6 == 1) {
                        iMax = sjVar2.i(4).d();
                    } else if (i6 == 2) {
                        iMax = sjVar2.i(3).d();
                    } else if (i6 == 3) {
                        iMax = sjVar2.i(5).d();
                    }
                    z2 = true;
                }
                int i7 = this.s0;
                if (i7 == 0) {
                    iMax = Math.min(iMax, sjVar2.i(2).d());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, sjVar2.i(4).d());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, sjVar2.i(3).d());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, sjVar2.i(5).d());
                }
            }
        }
        int i8 = iMax + this.u0;
        int i9 = this.s0;
        if (i9 == 0 || i9 == 1) {
            J(i8, i8);
        } else {
            K(i8, i8);
        }
        this.v0 = true;
        return true;
    }

    public final int U() {
        int i = this.s0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // defpackage.sj
    public final void b(r60 r60Var, boolean z) {
        boolean z2;
        int i;
        int i2;
        pi[] piVarArr = this.Q;
        pi piVar = this.I;
        piVarArr[0] = piVar;
        int i3 = 2;
        pi piVar2 = this.J;
        piVarArr[2] = piVar2;
        pi piVar3 = this.K;
        piVarArr[1] = piVar3;
        pi piVar4 = this.L;
        piVarArr[3] = piVar4;
        for (pi piVar5 : piVarArr) {
            piVar5.i = r60Var.k(piVar5);
        }
        int i4 = this.s0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        pi piVar6 = piVarArr[i4];
        if (!this.v0) {
            T();
        }
        if (this.v0) {
            this.v0 = false;
            int i5 = this.s0;
            if (i5 == 0 || i5 == 1) {
                r60Var.d(piVar.i, this.Y);
                r60Var.d(piVar3.i, this.Y);
                return;
            } else {
                if (i5 == 2 || i5 == 3) {
                    r60Var.d(piVar2.i, this.Z);
                    r60Var.d(piVar4.i, this.Z);
                    return;
                }
                return;
            }
        }
        for (int i6 = 0; i6 < this.r0; i6++) {
            sj sjVar = this.q0[i6];
            if ((this.t0 || sjVar.c()) && ((((i2 = this.s0) == 0 || i2 == 1) && sjVar.p0[0] == 3 && sjVar.I.f != null && sjVar.K.f != null) || ((i2 == 2 || i2 == 3) && sjVar.p0[1] == 3 && sjVar.J.f != null && sjVar.L.f != null))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = piVar.g() || piVar3.g();
        boolean z4 = piVar2.g() || piVar4.g();
        int i7 = !(!z2 && (((i = this.s0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        int i8 = 0;
        while (i8 < this.r0) {
            sj sjVar2 = this.q0[i8];
            if (this.t0 || sjVar2.c()) {
                mv0 mv0VarK = r60Var.k(sjVar2.Q[this.s0]);
                pi[] piVarArr2 = sjVar2.Q;
                int i9 = this.s0;
                pi piVar7 = piVarArr2[i9];
                piVar7.i = mv0VarK;
                pi piVar8 = piVar7.f;
                int i10 = (piVar8 == null || piVar8.d != this) ? 0 : piVar7.g;
                if (i9 == 0 || i9 == i3) {
                    mv0 mv0Var = piVar6.i;
                    int i11 = this.u0 - i10;
                    m8 m8VarL = r60Var.l();
                    mv0 mv0VarM = r60Var.m();
                    mv0VarM.g = 0;
                    m8VarL.c(mv0Var, mv0VarK, mv0VarM, i11);
                    r60Var.c(m8VarL);
                } else {
                    mv0 mv0Var2 = piVar6.i;
                    int i12 = this.u0 + i10;
                    m8 m8VarL2 = r60Var.l();
                    mv0 mv0VarM2 = r60Var.m();
                    mv0VarM2.g = 0;
                    m8VarL2.b(mv0Var2, mv0VarK, mv0VarM2, i12);
                    r60Var.c(m8VarL2);
                }
                r60Var.e(piVar6.i, mv0VarK, this.u0 + i10, i7);
            }
            i8++;
            i3 = 2;
        }
        int i13 = this.s0;
        if (i13 == 0) {
            r60Var.e(piVar3.i, piVar.i, 0, 8);
            r60Var.e(piVar.i, this.T.K.i, 0, 4);
            r60Var.e(piVar.i, this.T.I.i, 0, 0);
            return;
        }
        if (i13 == 1) {
            r60Var.e(piVar.i, piVar3.i, 0, 8);
            r60Var.e(piVar.i, this.T.I.i, 0, 4);
            r60Var.e(piVar.i, this.T.K.i, 0, 0);
        } else if (i13 == 2) {
            r60Var.e(piVar4.i, piVar2.i, 0, 8);
            r60Var.e(piVar2.i, this.T.L.i, 0, 4);
            r60Var.e(piVar2.i, this.T.J.i, 0, 0);
        } else if (i13 == 3) {
            r60Var.e(piVar2.i, piVar4.i, 0, 8);
            r60Var.e(piVar2.i, this.T.J.i, 0, 4);
            r60Var.e(piVar2.i, this.T.L.i, 0, 0);
        }
    }

    @Override // defpackage.sj
    public final boolean c() {
        return true;
    }

    @Override // defpackage.sj
    public final String toString() {
        String strI = gg0.i(new StringBuilder("[Barrier] "), this.h0, " {");
        for (int i = 0; i < this.r0; i++) {
            sj sjVar = this.q0[i];
            if (i > 0) {
                strI = strI.concat(", ");
            }
            strI = strI + sjVar.h0;
        }
        return strI.concat("}");
    }
}
