package defpackage;

import android.os.Build;
import android.os.Trace;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class db1 extends p50 implements cz {
    public final /* synthetic */ r70 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ eb1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db1(r70 r70Var, boolean z, String str, eb1 eb1Var) {
        super(1);
        this.e = r70Var;
        this.f = z;
        this.g = str;
        this.h = eb1Var;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str;
        Throwable th = (Throwable) obj;
        if (th instanceof ua1) {
            this.e.c.compareAndSet(-256, ((ua1) th).d);
        }
        if (this.f && (str = this.g) != null) {
            eb1 eb1Var = this.h;
            vs vsVar = eb1Var.e.m;
            int iHashCode = eb1Var.a.hashCode();
            vsVar.getClass();
            if (Build.VERSION.SDK_INT >= 29) {
                r01.b(ym.O(str), iHashCode);
            } else {
                String strO = ym.O(str);
                try {
                    if (ym.m == null) {
                        ym.m = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                    }
                    ym.m.invoke(null, Long.valueOf(ym.j), strO, Integer.valueOf(iHashCode));
                } catch (Exception e) {
                    ym.u("asyncTraceEnd", e);
                }
            }
        }
        return r21.a;
    }
}
