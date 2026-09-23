package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class jp0 {
    public static final kp0 a;

    static {
        kp0 kp0Var = null;
        try {
            kp0Var = (kp0) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (kp0Var == null) {
            kp0Var = new kp0();
        }
        a = kp0Var;
    }

    public static ie a(Class cls) {
        a.getClass();
        return new ie(cls);
    }
}
