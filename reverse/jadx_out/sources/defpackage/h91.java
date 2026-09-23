package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class h91 {
    public final q91 a;
    public t30[] b;

    public h91() {
        this(new q91());
    }

    public final void a() {
        t30[] t30VarArr = this.b;
        if (t30VarArr != null) {
            t30 t30VarF = t30VarArr[0];
            t30 t30VarF2 = t30VarArr[1];
            q91 q91Var = this.a;
            if (t30VarF2 == null) {
                t30VarF2 = q91Var.a.f(2);
            }
            if (t30VarF == null) {
                t30VarF = q91Var.a.f(1);
            }
            g(t30.a(t30VarF, t30VarF2));
            t30 t30Var = this.b[a40.t(16)];
            if (t30Var != null) {
                f(t30Var);
            }
            t30 t30Var2 = this.b[a40.t(32)];
            if (t30Var2 != null) {
                d(t30Var2);
            }
            t30 t30Var3 = this.b[a40.t(64)];
            if (t30Var3 != null) {
                h(t30Var3);
            }
        }
    }

    public abstract q91 b();

    public void c(int i, t30 t30Var) {
        if (this.b == null) {
            this.b = new t30[9];
        }
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[a40.t(i2)] = t30Var;
            }
        }
    }

    public abstract void e(t30 t30Var);

    public abstract void g(t30 t30Var);

    public h91(q91 q91Var) {
        this.a = q91Var;
    }

    public void d(t30 t30Var) {
    }

    public void f(t30 t30Var) {
    }

    public void h(t30 t30Var) {
    }
}
