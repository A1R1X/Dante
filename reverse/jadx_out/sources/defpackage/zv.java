package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class zv extends v00 {
    public int A0;
    public ba B0;
    public vi C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public int I0;
    public float J0;
    public float K0;
    public float L0;
    public float M0;
    public float N0;
    public float O0;
    public int P0;
    public int Q0;
    public int R0;
    public int S0;
    public int T0;
    public int U0;
    public int V0;
    public ArrayList W0;
    public sj[] X0;
    public sj[] Y0;
    public int[] Z0;
    public sj[] a1;
    public int b1;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public boolean y0;
    public int z0;

    @Override // defpackage.v00
    public final void S() {
        for (int i = 0; i < this.r0; i++) {
            sj sjVar = this.q0[i];
            if (sjVar != null) {
                sjVar.F = true;
            }
        }
    }

    public final int T(sj sjVar, int i) {
        sj sjVar2;
        if (sjVar != null) {
            int[] iArr = sjVar.p0;
            if (iArr[1] == 3) {
                int i2 = sjVar.s;
                if (i2 != 0) {
                    if (i2 == 2) {
                        int i3 = (int) (sjVar.z * i);
                        if (i3 != sjVar.k()) {
                            sjVar.g = true;
                            V(iArr[0], sjVar.q(), 1, i3, sjVar);
                        }
                        return i3;
                    }
                    sjVar2 = sjVar;
                    if (i2 == 1) {
                        return sjVar2.k();
                    }
                    if (i2 == 3) {
                        return (int) ((sjVar2.q() * sjVar2.W) + 0.5f);
                    }
                }
            } else {
                sjVar2 = sjVar;
            }
            return sjVar2.k();
        }
        return 0;
    }

    public final int U(sj sjVar, int i) {
        sj sjVar2;
        if (sjVar != null) {
            int[] iArr = sjVar.p0;
            if (iArr[0] == 3) {
                int i2 = sjVar.r;
                if (i2 != 0) {
                    if (i2 == 2) {
                        int i3 = (int) (sjVar.w * i);
                        if (i3 != sjVar.q()) {
                            sjVar.g = true;
                            V(1, i3, iArr[1], sjVar.k(), sjVar);
                        }
                        return i3;
                    }
                    sjVar2 = sjVar;
                    if (i2 == 1) {
                        return sjVar2.q();
                    }
                    if (i2 == 3) {
                        return (int) ((sjVar2.k() * sjVar2.W) + 0.5f);
                    }
                }
            } else {
                sjVar2 = sjVar;
            }
            return sjVar2.q();
        }
        return 0;
    }

    public final void V(int i, int i2, int i3, int i4, sj sjVar) {
        vi viVar;
        sj sjVar2;
        ba baVar = this.B0;
        while (true) {
            viVar = this.C0;
            if (viVar != null || (sjVar2 = this.T) == null) {
                break;
            } else {
                this.C0 = ((tj) sjVar2).u0;
            }
        }
        baVar.a = i;
        baVar.b = i3;
        baVar.c = i2;
        baVar.d = i4;
        viVar.b(sjVar, baVar);
        sjVar.O(baVar.e);
        sjVar.L(baVar.f);
        sjVar.E = baVar.h;
        sjVar.I(baVar.g);
    }

    @Override // defpackage.sj
    public final void b(r60 r60Var, boolean z) {
        sj sjVar;
        float f;
        int i;
        ArrayList arrayList = this.W0;
        super.b(r60Var, z);
        sj sjVar2 = this.T;
        boolean z2 = sjVar2 != null && ((tj) sjVar2).v0;
        int i2 = this.T0;
        if (i2 != 0) {
            if (i2 == 1) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    ((xv) arrayList.get(i3)).b(i3, z2, i3 == size + (-1));
                    i3++;
                }
            } else if (i2 != 2) {
                if (i2 == 3) {
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        ((xv) arrayList.get(i4)).b(i4, z2, i4 == size2 + (-1));
                        i4++;
                    }
                }
            } else if (this.Z0 != null && this.Y0 != null && this.X0 != null) {
                for (int i5 = 0; i5 < this.b1; i5++) {
                    this.a1[i5].D();
                }
                int[] iArr = this.Z0;
                int i6 = iArr[0];
                int i7 = iArr[1];
                float f2 = this.J0;
                sj sjVar3 = null;
                int i8 = 0;
                while (i8 < i6) {
                    if (z2) {
                        i = (i6 - i8) - 1;
                        f = 1.0f - this.J0;
                    } else {
                        f = f2;
                        i = i8;
                    }
                    sj sjVar4 = this.Y0[i];
                    if (sjVar4 != null) {
                        pi piVar = sjVar4.I;
                        if (sjVar4.g0 != 8) {
                            if (i8 == 0) {
                                sjVar4.f(piVar, this.I, this.w0);
                                sjVar4.i0 = this.D0;
                                sjVar4.d0 = f;
                            }
                            if (i8 == i6 - 1) {
                                sjVar4.f(sjVar4.K, this.K, this.x0);
                            }
                            if (i8 > 0 && sjVar3 != null) {
                                pi piVar2 = sjVar3.K;
                                sjVar4.f(piVar, piVar2, this.P0);
                                sjVar3.f(piVar2, piVar, 0);
                            }
                            sjVar3 = sjVar4;
                        }
                    }
                    i8++;
                    f2 = f;
                }
                for (int i9 = 0; i9 < i7; i9++) {
                    sj sjVar5 = this.X0[i9];
                    if (sjVar5 != null) {
                        pi piVar3 = sjVar5.J;
                        if (sjVar5.g0 != 8) {
                            if (i9 == 0) {
                                sjVar5.f(piVar3, this.J, this.s0);
                                sjVar5.j0 = this.E0;
                                sjVar5.e0 = this.K0;
                            }
                            if (i9 == i7 - 1) {
                                sjVar5.f(sjVar5.L, this.L, this.t0);
                            }
                            if (i9 > 0 && sjVar3 != null) {
                                pi piVar4 = sjVar3.L;
                                sjVar5.f(piVar3, piVar4, this.Q0);
                                sjVar3.f(piVar4, piVar3, 0);
                            }
                            sjVar3 = sjVar5;
                        }
                    }
                }
                for (int i10 = 0; i10 < i6; i10++) {
                    for (int i11 = 0; i11 < i7; i11++) {
                        int i12 = (i11 * i6) + i10;
                        if (this.V0 == 1) {
                            i12 = (i10 * i7) + i11;
                        }
                        sj[] sjVarArr = this.a1;
                        if (i12 < sjVarArr.length && (sjVar = sjVarArr[i12]) != null && sjVar.g0 != 8) {
                            sj sjVar6 = this.Y0[i10];
                            sj sjVar7 = this.X0[i11];
                            if (sjVar != sjVar6) {
                                sjVar.f(sjVar.I, sjVar6.I, 0);
                                sjVar.f(sjVar.K, sjVar6.K, 0);
                            }
                            if (sjVar != sjVar7) {
                                sjVar.f(sjVar.J, sjVar7.J, 0);
                                sjVar.f(sjVar.L, sjVar7.L, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((xv) arrayList.get(0)).b(0, z2, true);
        }
        this.y0 = false;
    }
}
