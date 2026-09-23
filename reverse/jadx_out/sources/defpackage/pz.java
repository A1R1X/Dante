package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class pz extends yb implements oz, e50, nz {
    public final int j;
    public final int k;

    public pz(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.j = i;
        this.k = 0;
    }

    @Override // defpackage.oz
    public final int d() {
        return this.j;
    }

    public final e50 e() {
        jp0.a.getClass();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [e50] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pz) {
            pz pzVar = (pz) obj;
            return this.g.equals(pzVar.g) && this.h.equals(pzVar.h) && this.k == pzVar.k && this.j == pzVar.j && a40.a(this.e, pzVar.e) && c().equals(pzVar.c());
        }
        if (!(obj instanceof pz)) {
            return false;
        }
        ?? r0 = this.d;
        if (r0 == 0) {
            e();
            this.d = this;
        } else {
            this = r0;
        }
        return obj.equals(this);
    }

    public final int hashCode() {
        c();
        return this.h.hashCode() + c40.g(c().hashCode() * 31, 31, this.g);
    }

    public final String toString() {
        e50 e50Var = this.d;
        if (e50Var == null) {
            e();
            this.d = this;
            e50Var = this;
        }
        if (e50Var != this) {
            return e50Var.toString();
        }
        String str = this.g;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : gg0.s("function ", str, " (Kotlin reflection is not available)");
    }

    public pz(int i, Class cls, String str, String str2, int i2) {
        this(i, xb.d, cls, str, str2, i2, 0);
    }
}
