package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kp implements Executor {
    public static final kp d;
    public static final /* synthetic */ kp[] e;

    static {
        kp kpVar = new kp("INSTANCE", 0);
        d = kpVar;
        e = new kp[]{kpVar};
    }

    public static kp valueOf(String str) {
        return (kp) Enum.valueOf(kp.class, str);
    }

    public static kp[] values() {
        return (kp[]) e.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
