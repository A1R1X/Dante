package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class k70 implements cc {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k70(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.cc
    public Object a(bc bcVar) {
        int i = this.a;
        kp kpVar = kp.d;
        Object obj = this.c;
        final int i2 = 0;
        Executor executor = (Executor) this.b;
        switch (i) {
            case 0:
                tf0 tf0Var = (tf0) obj;
                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                Runnable runnable = new Runnable() { // from class: l70
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = i2;
                        AtomicBoolean atomicBoolean2 = atomicBoolean;
                        switch (i3) {
                            case 0:
                                atomicBoolean2.set(true);
                                break;
                            default:
                                atomicBoolean2.set(true);
                                break;
                        }
                    }
                };
                xp0 xp0Var = bcVar.c;
                if (xp0Var != null) {
                    xp0Var.a(runnable, kpVar);
                }
                executor.execute(new ic(atomicBoolean, bcVar, tf0Var, 4));
                return "setForegroundAsync";
            default:
                ry ryVar = (ry) obj;
                final AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                final int i3 = 1;
                Runnable runnable2 = new Runnable() { // from class: l70
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i32 = i3;
                        AtomicBoolean atomicBoolean22 = atomicBoolean2;
                        switch (i32) {
                            case 0:
                                atomicBoolean22.set(true);
                                break;
                            default:
                                atomicBoolean22.set(true);
                                break;
                        }
                    }
                };
                xp0 xp0Var2 = bcVar.c;
                if (xp0Var2 != null) {
                    xp0Var2.a(runnable2, kpVar);
                }
                executor.execute(new ic(atomicBoolean2, bcVar, ryVar, 10));
                return r21.a;
        }
    }
}
