package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class mv0 implements Comparable {
    public boolean d;
    public float h;
    public int o;
    public int e = -1;
    public int f = -1;
    public int g = 0;
    public boolean i = false;
    public final float[] j = new float[9];
    public final float[] k = new float[9];
    public m8[] l = new m8[16];
    public int m = 0;
    public int n = 0;

    public mv0(int i) {
        this.o = i;
    }

    public final void a(m8 m8Var) {
        int i = 0;
        while (true) {
            int i2 = this.m;
            m8[] m8VarArr = this.l;
            if (i >= i2) {
                if (i2 >= m8VarArr.length) {
                    this.l = (m8[]) Arrays.copyOf(m8VarArr, m8VarArr.length * 2);
                }
                m8[] m8VarArr2 = this.l;
                int i3 = this.m;
                m8VarArr2[i3] = m8Var;
                this.m = i3 + 1;
                return;
            }
            if (m8VarArr[i] == m8Var) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b(m8 m8Var) {
        int i = this.m;
        int i2 = 0;
        while (i2 < i) {
            if (this.l[i2] == m8Var) {
                while (i2 < i - 1) {
                    m8[] m8VarArr = this.l;
                    int i3 = i2 + 1;
                    m8VarArr[i2] = m8VarArr[i3];
                    i2 = i3;
                }
                this.m--;
                return;
            }
            i2++;
        }
    }

    public final void c() {
        this.o = 5;
        this.g = 0;
        this.e = -1;
        this.f = -1;
        this.h = 0.0f;
        this.i = false;
        int i = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            this.l[i2] = null;
        }
        this.m = 0;
        this.n = 0;
        this.d = false;
        Arrays.fill(this.k, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.e - ((mv0) obj).e;
    }

    public final void d(r60 r60Var, float f) {
        this.h = f;
        this.i = true;
        int i = this.m;
        this.f = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.l[i2].h(r60Var, this, false);
        }
        this.m = 0;
    }

    public final void e(r60 r60Var, m8 m8Var) {
        int i = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            this.l[i2].i(r60Var, m8Var, false);
        }
        this.m = 0;
    }

    public final String toString() {
        return "" + this.e;
    }
}
