package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qa1 implements Runnable {
    public final ra1 d;
    public final aa1 e;

    public qa1(ra1 ra1Var, aa1 aa1Var) {
        this.d = ra1Var;
        this.e = aa1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            try {
                if (((qa1) this.d.b.remove(this.e)) != null) {
                    co coVar = (co) this.d.c.remove(this.e);
                    if (coVar != null) {
                        aa1 aa1Var = this.e;
                        sb.g().c(co.r, "Exceeded time limits on execution for " + aa1Var);
                        coVar.k.execute(new bo(coVar, 0));
                    }
                } else {
                    sb.g().c("WrkTimerRunnable", "Timer with " + this.e + " is already marked as complete.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
