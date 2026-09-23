package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class rv0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ sv0 e;
    public final /* synthetic */ un f;

    public /* synthetic */ rv0(un unVar, sv0 sv0Var, int i) {
        this.d = i;
        this.f = unVar;
        this.e = sv0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        sv0 sv0Var = this.e;
        un unVar = this.f;
        switch (i) {
            case 0:
                if (unVar.b.contains(sv0Var)) {
                    c40.a(sv0Var.c.H, sv0Var.a);
                    break;
                }
                break;
            default:
                unVar.b.remove(sv0Var);
                unVar.c.remove(sv0Var);
                break;
        }
    }
}
