package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class u7 implements Executor {
    public final /* synthetic */ int d;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.d) {
            case 0:
                v7.T().n.o.execute(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
