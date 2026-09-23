package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class u80 extends yb implements ry, e50 {
    public final boolean j;

    public u80(v80 v80Var) {
        super(v80Var, ym.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", true);
        this.j = false;
    }

    @Override // defpackage.ry
    public final Object b() {
        return this.e.getClass().getSimpleName();
    }

    public final e50 e() {
        if (this.j) {
            return this;
        }
        e50 e50Var = this.d;
        if (e50Var != null) {
            return e50Var;
        }
        jp0.a.getClass();
        this.d = this;
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u80) {
            u80 u80Var = (u80) obj;
            return c().equals(u80Var.c()) && this.g.equals(u80Var.g) && this.h.equals(u80Var.h) && a40.a(this.e, u80Var.e);
        }
        if (obj instanceof u80) {
            return obj.equals(e());
        }
        return false;
    }

    public final int hashCode() {
        return this.h.hashCode() + c40.g(c().hashCode() * 31, 31, this.g);
    }

    public final String toString() {
        e50 e50VarE = e();
        return e50VarE != this ? e50VarE.toString() : gg0.i(new StringBuilder("property "), this.g, " (Kotlin reflection is not available)");
    }
}
