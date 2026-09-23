package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class pk implements ok, ll, Serializable {
    public final ok d;
    public final bl e;
    public transient ok f;

    public pk(ok okVar) {
        this(okVar, okVar != null ? okVar.e() : null);
    }

    public ll c() {
        ok okVar = this.d;
        if (okVar instanceof ll) {
            return (ll) okVar;
        }
        return null;
    }

    @Override // defpackage.ok
    public bl e() {
        bl blVar = this.e;
        blVar.getClass();
        return blVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ok
    public final void f(Object obj) {
        while (true) {
            pk pkVar = this;
            ok okVar = pkVar.d;
            okVar.getClass();
            try {
                obj = pkVar.m(obj);
                if (obj == kl.d) {
                    return;
                }
            } catch (Throwable th) {
                obj = new rq0(th);
            }
            pkVar.n();
            if (!(okVar instanceof pk)) {
                okVar.f(obj);
                return;
            }
            this = okVar;
        }
    }

    public ok k(ok okVar, Object obj) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public StackTraceElement l() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int iIntValue;
        String strC;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        xm xmVar = (xm) getClass().getAnnotation(xm.class);
        String str = null;
        if (xmVar == null) {
            return null;
        }
        int iV = xmVar.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? xmVar.l()[iIntValue] : -1;
        pa1 pa1Var = z30.d;
        pa1 pa1Var2 = z30.e;
        if (pa1Var2 == null) {
            try {
                pa1 pa1Var3 = new pa1(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null), 5);
                z30.e = pa1Var3;
                pa1Var2 = pa1Var3;
            } catch (Exception unused2) {
                z30.e = pa1Var;
                pa1Var2 = pa1Var;
            }
        }
        if (pa1Var2 != pa1Var && (method = (Method) pa1Var2.b) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = (Method) pa1Var2.c) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = (Method) pa1Var2.d;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strC = xmVar.c();
        } else {
            strC = str + '/' + xmVar.c();
        }
        return new StackTraceElement(strC, xmVar.m(), xmVar.f(), i);
    }

    public abstract Object m(Object obj);

    public void n() {
        ok okVar = this.f;
        if (okVar != null && okVar != this) {
            zk zkVarL = e().l(vs.d);
            zkVarL.getClass();
            tp tpVar = (tp) okVar;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = tp.k;
            while (atomicReferenceFieldUpdater.get(tpVar) == z30.c) {
            }
            Object obj = atomicReferenceFieldUpdater.get(tpVar);
            mc mcVar = obj instanceof mc ? (mc) obj : null;
            if (mcVar != null) {
                mcVar.o();
            }
        }
        this.f = bh.e;
    }

    public String toString() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objL = l();
        if (objL == null) {
            objL = getClass().getName();
        }
        sb.append(objL);
        return sb.toString();
    }

    public pk(ok okVar, bl blVar) {
        this.d = okVar;
        this.e = blVar;
    }
}
