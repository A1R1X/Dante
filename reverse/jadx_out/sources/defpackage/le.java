package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class le {
    public static final le c = new le();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap map, ke keVar, z50 z50Var, Class cls) {
        z50 z50Var2 = (z50) map.get(keVar);
        if (z50Var2 == null || z50Var == z50Var2) {
            if (z50Var2 == null) {
                map.put(keVar, z50Var);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + keVar.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + z50Var2 + ", new value " + z50Var);
    }

    public final je a(Class cls, Method[] methodArr) throws SecurityException {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            je jeVarA = (je) map2.get(superclass);
            if (jeVarA == null) {
                jeVarA = a(superclass, null);
            }
            map.putAll(jeVarA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            je jeVarA2 = (je) map2.get(cls2);
            if (jeVarA2 == null) {
                jeVarA2 = a(cls2, null);
            }
            for (Map.Entry entry : jeVarA2.b.entrySet()) {
                b(map, (ke) entry.getKey(), (z50) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            ff0 ff0Var = (ff0) method.getAnnotation(ff0.class);
            if (ff0Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!f60.class.isAssignableFrom(parameterTypes[0])) {
                        s7.h("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                z50 z50VarValue = ff0Var.value();
                if (parameterTypes.length > 1) {
                    if (!z50.class.isAssignableFrom(parameterTypes[1])) {
                        s7.h("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (z50VarValue != z50.ON_ANY) {
                        s7.h("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    s7.h("cannot have more than 2 params");
                    return null;
                }
                b(map, new ke(i, method), z50VarValue, cls);
                z = true;
            }
        }
        je jeVar = new je(map);
        map2.put(cls, jeVar);
        this.b.put(cls, Boolean.valueOf(z));
        return jeVar;
    }
}
