package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class f extends CancellationException {
    public final transient oj d;

    public f(oj ojVar) {
        super("Flow was aborted, no more elements needed");
        this.d = ojVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
