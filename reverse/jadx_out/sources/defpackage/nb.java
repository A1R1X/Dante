package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class nb {
    public static final pd a = new pd(-1, null, null, 0);
    public static final int b = jc1.n0(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");
    public static final int c = jc1.n0(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");
    public static final pt d = new pt("BUFFERED", 3);
    public static final pt e = new pt("SHOULD_BUFFER", 3);
    public static final pt f = new pt("S_RESUMING_BY_RCV", 3);
    public static final pt g = new pt("RESUMING_BY_EB", 3);
    public static final pt h = new pt("POISONED", 3);
    public static final pt i = new pt("DONE_RCV", 3);
    public static final pt j = new pt("INTERRUPTED_SEND", 3);
    public static final pt k = new pt("INTERRUPTED_RCV", 3);
    public static final pt l = new pt("CHANNEL_CLOSED", 3);
    public static final pt m = new pt("SUSPEND", 3);
    public static final pt n = new pt("SUSPEND_NO_WAITER", 3);
    public static final pt o = new pt("FAILED", 3);
    public static final pt p = new pt("NO_RECEIVE_RESULT", 3);
    public static final pt q = new pt("CLOSE_HANDLER_CLOSED", 3);
    public static final pt r = new pt("CLOSE_HANDLER_INVOKED", 3);
    public static final pt s = new pt("NO_CLOSE_CAUSE", 3);

    public static final boolean a(mc mcVar, Object obj, if0 if0Var) {
        mcVar.getClass();
        pt ptVar = sn0.a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = mc.j;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(mcVar);
            if (!(obj2 instanceof xd0)) {
                ptVar = null;
                break;
            }
            Object objA = mc.A((xd0) obj2, obj, mcVar.f, if0Var);
            while (!atomicReferenceFieldUpdater.compareAndSet(mcVar, obj2, objA)) {
                if (atomicReferenceFieldUpdater.get(mcVar) != obj2) {
                    break;
                }
            }
            if (!mcVar.v()) {
                mcVar.o();
            }
        }
        if (ptVar == null) {
            return false;
        }
        mcVar.p(mcVar.f);
        return true;
    }
}
