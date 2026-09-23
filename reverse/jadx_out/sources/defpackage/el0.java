package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class el0 extends m8 {
    public mv0[] f;
    public mv0[] g;
    public int h;
    public fa1 i;

    @Override // defpackage.m8
    public final mv0 d(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.h; i2++) {
            mv0[] mv0VarArr = this.f;
            mv0 mv0Var = mv0VarArr[i2];
            if (!zArr[mv0Var.e]) {
                fa1 fa1Var = this.i;
                fa1Var.b = mv0Var;
                int i3 = 8;
                if (i == -1) {
                    while (i3 >= 0) {
                        float f = ((mv0) fa1Var.b).k[i3];
                        if (f <= 0.0f) {
                            if (f < 0.0f) {
                                i = i2;
                                break;
                            }
                            i3--;
                        }
                    }
                } else {
                    mv0 mv0Var2 = mv0VarArr[i];
                    while (true) {
                        if (i3 >= 0) {
                            float f2 = mv0Var2.k[i3];
                            float f3 = ((mv0) fa1Var.b).k[i3];
                            if (f3 == f2) {
                                i3--;
                            } else if (f3 < f2) {
                            }
                        }
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f[i];
    }

    @Override // defpackage.m8
    public final boolean e() {
        return this.h == 0;
    }

    @Override // defpackage.m8
    public final void i(r60 r60Var, m8 m8Var, boolean z) {
        mv0 mv0Var = m8Var.a;
        if (mv0Var == null) {
            return;
        }
        float[] fArr = mv0Var.k;
        j8 j8Var = m8Var.d;
        int iD = j8Var.d();
        for (int i = 0; i < iD; i++) {
            mv0 mv0VarE = j8Var.e(i);
            float f = j8Var.f(i);
            fa1 fa1Var = this.i;
            fa1Var.b = mv0VarE;
            if (mv0VarE.d) {
                boolean z2 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = ((mv0) fa1Var.b).k;
                    float f2 = (fArr[i2] * f) + fArr2[i2];
                    fArr2[i2] = f2;
                    if (Math.abs(f2) < 1.0E-4f) {
                        ((mv0) fa1Var.b).k[i2] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((el0) fa1Var.c).k((mv0) fa1Var.b);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f3 = fArr[i3];
                    if (f3 != 0.0f) {
                        float f4 = f3 * f;
                        if (Math.abs(f4) < 1.0E-4f) {
                            f4 = 0.0f;
                        }
                        ((mv0) fa1Var.b).k[i3] = f4;
                    } else {
                        ((mv0) fa1Var.b).k[i3] = 0.0f;
                    }
                }
                j(mv0VarE);
            }
            this.b = (m8Var.b * f) + this.b;
        }
        k(mv0Var);
    }

    public final void j(mv0 mv0Var) {
        int i;
        mv0[] mv0VarArr;
        int i2 = this.h + 1;
        mv0[] mv0VarArr2 = this.f;
        int i3 = 2;
        if (i2 > mv0VarArr2.length) {
            mv0[] mv0VarArr3 = (mv0[]) Arrays.copyOf(mv0VarArr2, mv0VarArr2.length * 2);
            this.f = mv0VarArr3;
            this.g = (mv0[]) Arrays.copyOf(mv0VarArr3, mv0VarArr3.length * 2);
        }
        mv0[] mv0VarArr4 = this.f;
        int i4 = this.h;
        mv0VarArr4[i4] = mv0Var;
        int i5 = i4 + 1;
        this.h = i5;
        if (i5 > 1 && mv0VarArr4[i4].e > mv0Var.e) {
            int i6 = 0;
            while (true) {
                i = this.h;
                mv0VarArr = this.g;
                if (i6 >= i) {
                    break;
                }
                mv0VarArr[i6] = this.f[i6];
                i6++;
            }
            Arrays.sort(mv0VarArr, 0, i, new xk0(i3));
            for (int i7 = 0; i7 < this.h; i7++) {
                this.f[i7] = this.g[i7];
            }
        }
        mv0Var.d = true;
        mv0Var.a(this);
    }

    public final void k(mv0 mv0Var) {
        int i = 0;
        while (i < this.h) {
            if (this.f[i] == mv0Var) {
                while (true) {
                    int i2 = this.h;
                    if (i >= i2 - 1) {
                        this.h = i2 - 1;
                        mv0Var.d = false;
                        return;
                    } else {
                        mv0[] mv0VarArr = this.f;
                        int i3 = i + 1;
                        mv0VarArr[i] = mv0VarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.m8
    public final String toString() {
        fa1 fa1Var = this.i;
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.h; i++) {
            fa1Var.b = this.f[i];
            str = str + fa1Var + " ";
        }
        return str;
    }
}
