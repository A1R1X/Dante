package defpackage;

import android.os.Process;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class tp0 extends Thread {
    public final int d;

    public tp0(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.d = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(this.d);
        super.run();
    }
}
