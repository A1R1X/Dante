package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class m8 {
    public final j8 d;
    public mv0 a = null;
    public float b = 0.0f;
    public final ArrayList c = new ArrayList();
    public boolean e = false;

    public m8(ga1 ga1Var) {
        this.d = new j8(this, ga1Var);
    }

    public final void a(r60 r60Var, int i) {
        mv0 mv0VarJ = r60Var.j(i);
        j8 j8Var = this.d;
        j8Var.g(mv0VarJ, 1.0f);
        j8Var.g(r60Var.j(i), -1.0f);
    }

    public final void b(mv0 mv0Var, mv0 mv0Var2, mv0 mv0Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        j8 j8Var = this.d;
        if (z) {
            j8Var.g(mv0Var, 1.0f);
            j8Var.g(mv0Var2, -1.0f);
            j8Var.g(mv0Var3, -1.0f);
        } else {
            j8Var.g(mv0Var, -1.0f);
            j8Var.g(mv0Var2, 1.0f);
            j8Var.g(mv0Var3, 1.0f);
        }
    }

    public final void c(mv0 mv0Var, mv0 mv0Var2, mv0 mv0Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        j8 j8Var = this.d;
        if (z) {
            j8Var.g(mv0Var, 1.0f);
            j8Var.g(mv0Var2, -1.0f);
            j8Var.g(mv0Var3, 1.0f);
        } else {
            j8Var.g(mv0Var, -1.0f);
            j8Var.g(mv0Var2, 1.0f);
            j8Var.g(mv0Var3, -1.0f);
        }
    }

    public mv0 d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.a == null && this.b == 0.0f && this.d.d() == 0;
    }

    public final mv0 f(boolean[] zArr, mv0 mv0Var) {
        int i;
        j8 j8Var = this.d;
        int iD = j8Var.d();
        mv0 mv0Var2 = null;
        float f = 0.0f;
        for (int i2 = 0; i2 < iD; i2++) {
            float f2 = j8Var.f(i2);
            if (f2 < 0.0f) {
                mv0 mv0VarE = j8Var.e(i2);
                if ((zArr == null || !zArr[mv0VarE.e]) && mv0VarE != mv0Var && (((i = mv0VarE.o) == 3 || i == 4) && f2 < f)) {
                    f = f2;
                    mv0Var2 = mv0VarE;
                }
            }
        }
        return mv0Var2;
    }

    public final void g(mv0 mv0Var) {
        mv0 mv0Var2 = this.a;
        j8 j8Var = this.d;
        if (mv0Var2 != null) {
            j8Var.g(mv0Var2, -1.0f);
            this.a.f = -1;
            this.a = null;
        }
        float fH = j8Var.h(mv0Var, true) * (-1.0f);
        this.a = mv0Var;
        if (fH == 1.0f) {
            return;
        }
        this.b /= fH;
        int i = j8Var.h;
        for (int i2 = 0; i != -1 && i2 < j8Var.a; i2++) {
            float[] fArr = j8Var.g;
            fArr[i] = fArr[i] / fH;
            i = j8Var.f[i];
        }
    }

    public final void h(r60 r60Var, mv0 mv0Var, boolean z) {
        if (mv0Var.i) {
            j8 j8Var = this.d;
            float fC = j8Var.c(mv0Var);
            this.b = (mv0Var.h * fC) + this.b;
            j8Var.h(mv0Var, z);
            if (z) {
                mv0Var.b(this);
            }
            if (j8Var.d() == 0) {
                this.e = true;
                r60Var.b = true;
            }
        }
    }

    public void i(r60 r60Var, m8 m8Var, boolean z) {
        j8 j8Var = this.d;
        j8Var.getClass();
        float fC = j8Var.c(m8Var.a);
        j8Var.h(m8Var.a, z);
        j8 j8Var2 = m8Var.d;
        int iD = j8Var2.d();
        for (int i = 0; i < iD; i++) {
            mv0 mv0VarE = j8Var2.e(i);
            j8Var.a(mv0VarE, j8Var2.c(mv0VarE) * fC, z);
        }
        this.b = (m8Var.b * fC) + this.b;
        if (z) {
            m8Var.a.b(this);
        }
        if (this.a == null || j8Var.d() != 0) {
            return;
        }
        this.e = true;
        r60Var.b = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r10 = this;
            mv0 r0 = r10.a
            if (r0 != 0) goto L7
            java.lang.String r0 = "0"
            goto L17
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            mv0 r1 = r10.a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L17:
            java.lang.String r1 = " = "
            java.lang.String r0 = r0.concat(r1)
            float r1 = r10.b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L39
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            float r0 = r10.b
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = r4
            goto L3a
        L39:
            r1 = r3
        L3a:
            j8 r10 = r10.d
            int r5 = r10.d()
        L40:
            if (r3 >= r5) goto L9c
            mv0 r6 = r10.e(r3)
            if (r6 != 0) goto L49
            goto L99
        L49:
            float r7 = r10.f(r3)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L52
            goto L99
        L52:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L66
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L76
            java.lang.String r1 = "- "
            java.lang.String r0 = r0.concat(r1)
        L64:
            float r7 = r7 * r9
            goto L76
        L66:
            if (r8 <= 0) goto L6f
            java.lang.String r1 = " + "
            java.lang.String r0 = r0.concat(r1)
            goto L76
        L6f:
            java.lang.String r1 = " - "
            java.lang.String r0 = r0.concat(r1)
            goto L64
        L76:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L81
            java.lang.String r0 = r0.concat(r6)
            goto L98
        L81:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L98:
            r1 = r4
        L99:
            int r3 = r3 + 1
            goto L40
        L9c:
            if (r1 != 0) goto La5
            java.lang.String r10 = "0.0"
            java.lang.String r10 = r0.concat(r10)
            return r10
        La5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m8.toString():java.lang.String");
    }
}
