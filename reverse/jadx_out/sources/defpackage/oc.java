package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class oc {
    public boolean a;
    public nc b;
    public boolean c;

    public final void a(nc ncVar) {
        synchronized (this) {
            while (this.c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } finally {
                }
            }
            if (this.b == ncVar) {
                return;
            }
            this.b = ncVar;
            if (this.a) {
                ncVar.onCancel();
            }
        }
    }
}
