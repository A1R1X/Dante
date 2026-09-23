package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class lp implements Executor {
    public static final lp d;
    public static final /* synthetic */ lp[] e;

    static {
        lp lpVar = new lp("INSTANCE", 0);
        d = lpVar;
        e = new lp[]{lpVar};
    }

    public static lp valueOf(String str) {
        return (lp) Enum.valueOf(lp.class, str);
    }

    public static lp[] values() {
        return (lp[]) e.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
