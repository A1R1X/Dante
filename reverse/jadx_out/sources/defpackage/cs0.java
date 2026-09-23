package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class cs0 {
    public static final as0 a = new as0(new byte[0], 0, 0, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(as0 as0Var) {
        as0Var.getClass();
        if (as0Var.f != null || as0Var.g != null) {
            s7.h("Failed requirement.");
            return;
        }
        if (as0Var.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (b - 1))];
        as0 as0Var2 = a;
        as0 as0Var3 = (as0) atomicReference.getAndSet(as0Var2);
        if (as0Var3 == as0Var2) {
            return;
        }
        int i = as0Var3 != null ? as0Var3.c : 0;
        if (i >= 65536) {
            atomicReference.set(as0Var3);
            return;
        }
        as0Var.f = as0Var3;
        as0Var.b = 0;
        as0Var.c = i + 8192;
        atomicReference.set(as0Var);
    }

    public static final as0 b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (b - 1))];
        as0 as0Var = a;
        as0 as0Var2 = (as0) atomicReference.getAndSet(as0Var);
        if (as0Var2 == as0Var) {
            return new as0();
        }
        if (as0Var2 == null) {
            atomicReference.set(null);
            return new as0();
        }
        atomicReference.set(as0Var2.f);
        as0Var2.f = null;
        as0Var2.c = 0;
        return as0Var2;
    }
}
