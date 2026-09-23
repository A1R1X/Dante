package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class r8 extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ReentrantLock reentrantLock;
        u8 u8VarE;
        while (true) {
            try {
                reentrantLock = u8.h;
                reentrantLock.lock();
                try {
                    u8VarE = nf0.e();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused) {
                continue;
            }
            if (u8VarE == u8.l) {
                u8.l = null;
                reentrantLock.unlock();
                return;
            } else {
                reentrantLock.unlock();
                if (u8VarE != null) {
                    u8VarE.j();
                }
            }
        }
    }
}
