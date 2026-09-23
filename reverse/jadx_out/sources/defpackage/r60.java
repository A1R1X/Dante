package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class r60 {
    public static boolean q = false;
    public final el0 d;
    public final ga1 m;
    public m8 p;
    public int a = 1000;
    public boolean b = false;
    public int c = 0;
    public int e = 32;
    public int f = 32;
    public boolean h = false;
    public boolean[] i = new boolean[32];
    public int j = 1;
    public int k = 0;
    public int l = 32;
    public mv0[] n = new mv0[1000];
    public int o = 0;
    public m8[] g = new m8[32];

    public r60() {
        s();
        ga1 ga1Var = new ga1();
        ga1Var.a = new gh0();
        ga1Var.b = new gh0();
        ga1Var.c = new mv0[32];
        this.m = ga1Var;
        el0 el0Var = new el0(ga1Var);
        el0Var.f = new mv0[128];
        el0Var.g = new mv0[128];
        el0Var.h = 0;
        el0Var.i = new fa1(el0Var);
        this.d = el0Var;
        this.p = new m8(ga1Var);
    }

    public static int n(Object obj) {
        mv0 mv0Var = ((pi) obj).i;
        if (mv0Var != null) {
            return (int) (mv0Var.h + 0.5f);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v0 */
    public final mv0 a(int i) {
        gh0 gh0Var = (gh0) this.m.b;
        int i2 = gh0Var.b;
        mv0 mv0Var = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            ?? r3 = gh0Var.a;
            ?? r4 = r3[i3];
            r3[i3] = 0;
            gh0Var.b = i3;
            mv0Var = r4;
        }
        mv0 mv0Var2 = mv0Var;
        if (mv0Var2 == null) {
            mv0Var2 = new mv0(i);
            mv0Var2.o = i;
        } else {
            mv0Var2.c();
            mv0Var2.o = i;
        }
        int i4 = this.o;
        int i5 = this.a;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            this.a = i6;
            this.n = (mv0[]) Arrays.copyOf(this.n, i6);
        }
        mv0[] mv0VarArr = this.n;
        int i7 = this.o;
        this.o = i7 + 1;
        mv0VarArr[i7] = mv0Var2;
        return mv0Var2;
    }

    public final void b(mv0 mv0Var, mv0 mv0Var2, int i, float f, mv0 mv0Var3, mv0 mv0Var4, int i2, int i3) {
        m8 m8VarL = l();
        if (mv0Var2 == mv0Var3) {
            m8VarL.d.g(mv0Var, 1.0f);
            m8VarL.d.g(mv0Var4, 1.0f);
            m8VarL.d.g(mv0Var2, -2.0f);
        } else {
            j8 j8Var = m8VarL.d;
            if (f == 0.5f) {
                j8Var.g(mv0Var, 1.0f);
                m8VarL.d.g(mv0Var2, -1.0f);
                m8VarL.d.g(mv0Var3, -1.0f);
                m8VarL.d.g(mv0Var4, 1.0f);
                if (i > 0 || i2 > 0) {
                    m8VarL.b = (-i) + i2;
                }
            } else if (f <= 0.0f) {
                j8Var.g(mv0Var, -1.0f);
                m8VarL.d.g(mv0Var2, 1.0f);
                m8VarL.b = i;
            } else if (f >= 1.0f) {
                j8Var.g(mv0Var4, -1.0f);
                m8VarL.d.g(mv0Var3, 1.0f);
                m8VarL.b = -i2;
            } else {
                float f2 = 1.0f - f;
                j8Var.g(mv0Var, f2 * 1.0f);
                m8VarL.d.g(mv0Var2, f2 * (-1.0f));
                m8VarL.d.g(mv0Var3, (-1.0f) * f);
                m8VarL.d.g(mv0Var4, 1.0f * f);
                if (i > 0 || i2 > 0) {
                    m8VarL.b = (i2 * f) + ((-i) * f2);
                }
            }
        }
        if (i3 != 8) {
            m8VarL.a(this, i3);
        }
        c(m8VarL);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(defpackage.m8 r18) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r60.c(m8):void");
    }

    public final void d(mv0 mv0Var, int i) {
        int i2 = mv0Var.f;
        if (i2 == -1) {
            mv0Var.d(this, i);
            for (int i3 = 0; i3 < this.c + 1; i3++) {
                mv0 mv0Var2 = ((mv0[]) this.m.c)[i3];
            }
            return;
        }
        if (i2 == -1) {
            m8 m8VarL = l();
            m8VarL.a = mv0Var;
            float f = i;
            mv0Var.h = f;
            m8VarL.b = f;
            m8VarL.e = true;
            c(m8VarL);
            return;
        }
        m8 m8Var = this.g[i2];
        if (m8Var.e) {
            m8Var.b = i;
            return;
        }
        if (m8Var.d.d() == 0) {
            m8Var.e = true;
            m8Var.b = i;
            return;
        }
        m8 m8VarL2 = l();
        if (i < 0) {
            m8VarL2.b = i * (-1);
            m8VarL2.d.g(mv0Var, 1.0f);
        } else {
            m8VarL2.b = i;
            m8VarL2.d.g(mv0Var, -1.0f);
        }
        c(m8VarL2);
    }

    public final void e(mv0 mv0Var, mv0 mv0Var2, int i, int i2) {
        if (i2 == 8 && mv0Var2.i && mv0Var.f == -1) {
            mv0Var.d(this, mv0Var2.h + i);
            return;
        }
        m8 m8VarL = l();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            m8VarL.b = i;
        }
        j8 j8Var = m8VarL.d;
        if (z) {
            j8Var.g(mv0Var, 1.0f);
            m8VarL.d.g(mv0Var2, -1.0f);
        } else {
            j8Var.g(mv0Var, -1.0f);
            m8VarL.d.g(mv0Var2, 1.0f);
        }
        if (i2 != 8) {
            m8VarL.a(this, i2);
        }
        c(m8VarL);
    }

    public final void f(mv0 mv0Var, mv0 mv0Var2, int i, int i2) {
        m8 m8VarL = l();
        mv0 mv0VarM = m();
        mv0VarM.g = 0;
        m8VarL.b(mv0Var, mv0Var2, mv0VarM, i);
        if (i2 != 8) {
            m8VarL.d.g(j(i2), (int) (m8VarL.d.c(mv0VarM) * (-1.0f)));
        }
        c(m8VarL);
    }

    public final void g(mv0 mv0Var, mv0 mv0Var2, int i, int i2) {
        m8 m8VarL = l();
        mv0 mv0VarM = m();
        mv0VarM.g = 0;
        m8VarL.c(mv0Var, mv0Var2, mv0VarM, i);
        if (i2 != 8) {
            m8VarL.d.g(j(i2), (int) (m8VarL.d.c(mv0VarM) * (-1.0f)));
        }
        c(m8VarL);
    }

    public final void h(m8 m8Var) {
        int i;
        if (m8Var.e) {
            m8Var.a.d(this, m8Var.b);
        } else {
            m8[] m8VarArr = this.g;
            int i2 = this.k;
            m8VarArr[i2] = m8Var;
            mv0 mv0Var = m8Var.a;
            mv0Var.f = i2;
            this.k = i2 + 1;
            mv0Var.e(this, m8Var);
        }
        if (this.b) {
            int i3 = 0;
            while (i3 < this.k) {
                if (this.g[i3] == null) {
                    System.out.println("WTF");
                }
                m8 m8Var2 = this.g[i3];
                if (m8Var2 != null && m8Var2.e) {
                    m8Var2.a.d(this, m8Var2.b);
                    ((gh0) this.m.a).b(m8Var2);
                    this.g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.k;
                        if (i4 >= i) {
                            break;
                        }
                        m8[] m8VarArr2 = this.g;
                        int i6 = i4 - 1;
                        m8 m8Var3 = m8VarArr2[i4];
                        m8VarArr2[i6] = m8Var3;
                        mv0 mv0Var2 = m8Var3.a;
                        if (mv0Var2.f == i4) {
                            mv0Var2.f = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.g[i5] = null;
                    }
                    this.k = i - 1;
                    i3--;
                }
                i3++;
            }
            this.b = false;
        }
    }

    public final void i() {
        for (int i = 0; i < this.k; i++) {
            m8 m8Var = this.g[i];
            m8Var.a.h = m8Var.b;
        }
    }

    public final mv0 j(int i) {
        if (this.j + 1 >= this.f) {
            o();
        }
        mv0 mv0VarA = a(4);
        float[] fArr = mv0VarA.k;
        int i2 = this.c + 1;
        this.c = i2;
        this.j++;
        mv0VarA.e = i2;
        mv0VarA.g = i;
        ((mv0[]) this.m.c)[i2] = mv0VarA;
        el0 el0Var = this.d;
        el0Var.i.b = mv0VarA;
        Arrays.fill(fArr, 0.0f);
        fArr[mv0VarA.g] = 1.0f;
        el0Var.j(mv0VarA);
        return mv0VarA;
    }

    public final mv0 k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.j + 1 >= this.f) {
            o();
        }
        if (!(obj instanceof pi)) {
            return null;
        }
        pi piVar = (pi) obj;
        mv0 mv0Var = piVar.i;
        if (mv0Var == null) {
            piVar.k();
            mv0Var = piVar.i;
        }
        int i = mv0Var.e;
        ga1 ga1Var = this.m;
        if (i != -1 && i <= this.c && ((mv0[]) ga1Var.c)[i] != null) {
            return mv0Var;
        }
        if (i != -1) {
            mv0Var.c();
        }
        int i2 = this.c + 1;
        this.c = i2;
        this.j++;
        mv0Var.e = i2;
        mv0Var.o = 1;
        ((mv0[]) ga1Var.c)[i2] = mv0Var;
        return mv0Var;
    }

    public final m8 l() {
        Object obj;
        ga1 ga1Var = this.m;
        gh0 gh0Var = (gh0) ga1Var.a;
        int i = gh0Var.b;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = gh0Var.a;
            obj = objArr[i2];
            objArr[i2] = null;
            gh0Var.b = i2;
        } else {
            obj = null;
        }
        m8 m8Var = (m8) obj;
        if (m8Var == null) {
            return new m8(ga1Var);
        }
        m8Var.a = null;
        m8Var.d.b();
        m8Var.b = 0.0f;
        m8Var.e = false;
        return m8Var;
    }

    public final mv0 m() {
        if (this.j + 1 >= this.f) {
            o();
        }
        mv0 mv0VarA = a(3);
        int i = this.c + 1;
        this.c = i;
        this.j++;
        mv0VarA.e = i;
        ((mv0[]) this.m.c)[i] = mv0VarA;
        return mv0VarA;
    }

    public final void o() {
        int i = this.e * 2;
        this.e = i;
        this.g = (m8[]) Arrays.copyOf(this.g, i);
        ga1 ga1Var = this.m;
        ga1Var.c = (mv0[]) Arrays.copyOf((mv0[]) ga1Var.c, this.e);
        int i2 = this.e;
        this.i = new boolean[i2];
        this.f = i2;
        this.l = i2;
    }

    public final void p() {
        el0 el0Var = this.d;
        if (el0Var.e()) {
            i();
            return;
        }
        if (!this.h) {
            q(el0Var);
            return;
        }
        for (int i = 0; i < this.k; i++) {
            if (!this.g[i].e) {
                q(el0Var);
                return;
            }
        }
        i();
    }

    public final void q(el0 el0Var) {
        int i = 0;
        while (true) {
            if (i >= this.k) {
                break;
            }
            m8 m8Var = this.g[i];
            int i2 = 1;
            if (m8Var.a.o != 1) {
                float f = 0.0f;
                if (m8Var.b < 0.0f) {
                    boolean z = false;
                    int i3 = 0;
                    while (!z) {
                        i3 += i2;
                        float f2 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < this.k) {
                            m8 m8Var2 = this.g[i6];
                            if (m8Var2.a.o != i2 && !m8Var2.e && m8Var2.b < f) {
                                int iD = m8Var2.d.d();
                                int i8 = 0;
                                while (i8 < iD) {
                                    mv0 mv0VarE = m8Var2.d.e(i8);
                                    float fC = m8Var2.d.c(mv0VarE);
                                    if (fC > f) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f3 = mv0VarE.j[i9] / fC;
                                            if ((f3 < f2 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i5 = mv0VarE.e;
                                                i4 = i6;
                                                f2 = f3;
                                            }
                                        }
                                    }
                                    i8++;
                                    f = 0.0f;
                                }
                            }
                            i6++;
                            f = 0.0f;
                            i2 = 1;
                        }
                        if (i4 != -1) {
                            m8 m8Var3 = this.g[i4];
                            m8Var3.a.f = -1;
                            m8Var3.g(((mv0[]) this.m.c)[i5]);
                            mv0 mv0Var = m8Var3.a;
                            mv0Var.f = i4;
                            mv0Var.e(this, m8Var3);
                        } else {
                            z = true;
                        }
                        if (i3 > this.j / 2) {
                            z = true;
                        }
                        f = 0.0f;
                        i2 = 1;
                    }
                }
            }
            i++;
        }
        r(el0Var);
        i();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0091 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(defpackage.m8 r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = 0
            r3 = r2
        L6:
            int r4 = r0.j
            if (r3 >= r4) goto L11
            boolean[] r4 = r0.i
            r4[r3] = r2
            int r3 = r3 + 1
            goto L6
        L11:
            r3 = r2
            r4 = r3
        L13:
            if (r3 != 0) goto Lae
            r5 = 1
            int r4 = r4 + r5
            int r6 = r0.j
            int r6 = r6 * 2
            if (r4 < r6) goto L1f
            goto Lae
        L1f:
            mv0 r6 = r1.a
            if (r6 == 0) goto L29
            boolean[] r7 = r0.i
            int r6 = r6.e
            r7[r6] = r5
        L29:
            boolean[] r6 = r0.i
            mv0 r6 = r1.d(r6)
            if (r6 == 0) goto L3d
            boolean[] r7 = r0.i
            int r8 = r6.e
            boolean r9 = r7[r8]
            if (r9 == 0) goto L3b
            goto Lae
        L3b:
            r7[r8] = r5
        L3d:
            if (r6 == 0) goto Laa
            r7 = -1
            r8 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r9 = r2
            r10 = r7
        L45:
            int r11 = r0.k
            if (r9 >= r11) goto L95
            m8[] r11 = r0.g
            r11 = r11[r9]
            mv0 r12 = r11.a
            int r12 = r12.o
            if (r12 != r5) goto L54
            goto L91
        L54:
            boolean r12 = r11.e
            if (r12 == 0) goto L59
            goto L91
        L59:
            j8 r12 = r11.d
            int r13 = r12.h
            if (r13 != r7) goto L60
            goto L79
        L60:
            r14 = r2
        L61:
            if (r13 == r7) goto L79
            int r15 = r12.a
            if (r14 >= r15) goto L79
            int[] r15 = r12.e
            r15 = r15[r13]
            int r2 = r6.e
            if (r15 != r2) goto L71
            r2 = r5
            goto L7a
        L71:
            int[] r2 = r12.f
            r13 = r2[r13]
            int r14 = r14 + 1
            r2 = 0
            goto L61
        L79:
            r2 = 0
        L7a:
            if (r2 == 0) goto L91
            j8 r2 = r11.d
            float r2 = r2.c(r6)
            r12 = 0
            int r12 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r12 >= 0) goto L91
            float r11 = r11.b
            float r11 = -r11
            float r11 = r11 / r2
            int r2 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r2 >= 0) goto L91
            r10 = r9
            r8 = r11
        L91:
            int r9 = r9 + 1
            r2 = 0
            goto L45
        L95:
            if (r10 <= r7) goto Lab
            m8[] r2 = r0.g
            r2 = r2[r10]
            mv0 r5 = r2.a
            r5.f = r7
            r2.g(r6)
            mv0 r5 = r2.a
            r5.f = r10
            r5.e(r0, r2)
            goto Lab
        Laa:
            r3 = r5
        Lab:
            r2 = 0
            goto L13
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r60.r(m8):void");
    }

    public final void s() {
        for (int i = 0; i < this.k; i++) {
            m8 m8Var = this.g[i];
            if (m8Var != null) {
                ((gh0) this.m.a).b(m8Var);
            }
            this.g[i] = null;
        }
    }

    public final void t() {
        ga1 ga1Var;
        int i = 0;
        while (true) {
            ga1Var = this.m;
            mv0[] mv0VarArr = (mv0[]) ga1Var.c;
            if (i >= mv0VarArr.length) {
                break;
            }
            mv0 mv0Var = mv0VarArr[i];
            if (mv0Var != null) {
                mv0Var.c();
            }
            i++;
        }
        gh0 gh0Var = (gh0) ga1Var.b;
        mv0[] mv0VarArr2 = this.n;
        int length = this.o;
        gh0Var.getClass();
        if (length > mv0VarArr2.length) {
            length = mv0VarArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            mv0 mv0Var2 = mv0VarArr2[i2];
            int i3 = gh0Var.b;
            Object[] objArr = gh0Var.a;
            if (i3 < objArr.length) {
                objArr[i3] = mv0Var2;
                gh0Var.b = i3 + 1;
            }
        }
        this.o = 0;
        Arrays.fill((mv0[]) ga1Var.c, (Object) null);
        this.c = 0;
        el0 el0Var = this.d;
        el0Var.h = 0;
        el0Var.b = 0.0f;
        this.j = 1;
        for (int i4 = 0; i4 < this.k; i4++) {
            m8 m8Var = this.g[i4];
        }
        s();
        this.k = 0;
        this.p = new m8(ga1Var);
    }
}
