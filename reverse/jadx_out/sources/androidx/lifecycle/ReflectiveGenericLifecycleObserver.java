package androidx.lifecycle;

import defpackage.d60;
import defpackage.e60;
import defpackage.f60;
import defpackage.je;
import defpackage.le;
import defpackage.z50;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
@Deprecated
/* loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements d60 {
    public final e60 d;
    public final je e;

    public ReflectiveGenericLifecycleObserver(e60 e60Var) {
        this.d = e60Var;
        le leVar = le.c;
        Class<?> cls = e60Var.getClass();
        je jeVar = (je) leVar.a.get(cls);
        this.e = jeVar == null ? leVar.a(cls, null) : jeVar;
    }

    @Override // defpackage.d60
    public final void c(f60 f60Var, z50 z50Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        HashMap map = this.e.a;
        List list = (List) map.get(z50Var);
        e60 e60Var = this.d;
        je.a(list, f60Var, z50Var, e60Var);
        je.a((List) map.get(z50.ON_ANY), f60Var, z50Var, e60Var);
    }
}
