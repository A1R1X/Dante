package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pc extends ch {
    public static final AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(pc.class, "_resumed");
    private volatile int _resumed;

    public pc(mc mcVar, Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + mcVar + " was cancelled normally");
        }
        super(th, z);
        this._resumed = 0;
    }
}
