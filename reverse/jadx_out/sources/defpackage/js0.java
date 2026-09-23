package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class js0 implements Executor {
    public final /* synthetic */ int d;
    public final Executor e;
    public final ArrayDeque f;
    public Runnable g;
    public final Object h;

    public js0(Executor executor, int i) {
        this.d = i;
        switch (i) {
            case 1:
                executor.getClass();
                this.e = executor;
                this.f = new ArrayDeque();
                this.h = new Object();
                break;
            default:
                this.e = executor;
                this.f = new ArrayDeque();
                this.h = new Object();
                break;
        }
    }

    public final void a() {
        switch (this.d) {
            case 0:
                Runnable runnable = (Runnable) this.f.poll();
                this.g = runnable;
                if (runnable != null) {
                    this.e.execute(runnable);
                    return;
                }
                return;
            case 1:
                synchronized (this.h) {
                    Object objPoll = this.f.poll();
                    Runnable runnable2 = (Runnable) objPoll;
                    this.g = runnable2;
                    if (objPoll != null) {
                        this.e.execute(runnable2);
                    }
                }
                return;
            default:
                synchronized (this.h) {
                    try {
                        Runnable runnable3 = (Runnable) this.f.poll();
                        this.g = runnable3;
                        if (runnable3 != null) {
                            ((u4) this.e).execute(runnable3);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = 0;
        Object[] objArr = 0;
        switch (this.d) {
            case 0:
                synchronized (this.h) {
                    try {
                        this.f.add(new w1(this, runnable, 12, objArr == true ? 1 : 0));
                        if (this.g == null) {
                            a();
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                runnable.getClass();
                synchronized (this.h) {
                    this.f.offer(new t4(runnable, this));
                    if (this.g == null) {
                        a();
                    }
                }
                return;
            default:
                synchronized (this.h) {
                    try {
                        this.f.add(new t4(this, i, runnable));
                        if (this.g == null) {
                            a();
                        }
                    } finally {
                    }
                }
                return;
        }
    }

    public js0(u4 u4Var) {
        this.d = 2;
        this.h = new Object();
        this.f = new ArrayDeque();
        this.e = u4Var;
    }
}
