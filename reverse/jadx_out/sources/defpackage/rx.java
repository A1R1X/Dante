package defpackage;

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class rx {
    public static final zu0 b = new zu0();
    public final /* synthetic */ wx a;

    public rx(wx wxVar) {
        this.a = wxVar;
    }

    public static Class b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        zu0 zu0Var = b;
        zu0 zu0Var2 = (zu0) zu0Var.getOrDefault(classLoader, null);
        if (zu0Var2 == null) {
            zu0Var2 = new zu0();
            zu0Var.put(classLoader, zu0Var2);
        }
        Class cls = (Class) zu0Var2.getOrDefault(str, null);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        zu0Var2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new eh(gg0.s("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new eh(gg0.s("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final hx a(String str) {
        try {
            return (hx) c(this.a.t.v.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new eh(gg0.s("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new eh(gg0.s("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new eh(gg0.s("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new eh(gg0.s("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
