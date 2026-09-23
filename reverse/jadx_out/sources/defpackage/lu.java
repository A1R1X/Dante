package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class lu implements Runnable, Comparable, aq {
    private volatile Object _heap;
    public long d;
    public int e;

    public final int a(long j, mu muVar, nu nuVar) {
        synchronized (this) {
            if (this._heap == z11.b) {
                return 2;
            }
            synchronized (muVar) {
                try {
                    lu[] luVarArr = muVar.a;
                    lu luVar = luVarArr != null ? luVarArr[0] : null;
                    if (nu.k.get(nuVar) != 0) {
                        return 1;
                    }
                    if (luVar == null) {
                        muVar.c = j;
                    } else {
                        long j2 = luVar.d;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - muVar.c > 0) {
                            muVar.c = j;
                        }
                    }
                    long j3 = this.d;
                    long j4 = muVar.c;
                    if (j3 - j4 < 0) {
                        this.d = j4;
                    }
                    muVar.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void b(mu muVar) {
        if (this._heap != z11.b) {
            this._heap = muVar;
        } else {
            s7.h("Failed requirement.");
        }
    }

    @Override // defpackage.aq
    public final void c() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                pt ptVar = z11.b;
                if (obj == ptVar) {
                    return;
                }
                mu muVar = obj instanceof mu ? (mu) obj : null;
                if (muVar != null) {
                    synchronized (muVar) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof lz0 ? (lz0) obj2 : null) != null) {
                            muVar.b(this.e);
                        }
                    }
                }
                this._heap = ptVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.d - ((lu) obj).d;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public String toString() {
        return gg0.h(new StringBuilder("Delayed[nanos="), this.d, ']');
    }
}
