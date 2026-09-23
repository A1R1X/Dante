package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ie implements he {
    public static final /* synthetic */ int b = 0;
    public final Class a;

    static {
        List listC0 = jg.c0(ry.class, cz.class, gz.class, hz.class, iz.class, jz.class, ca1.class, kz.class, lz.class, mz.class, sy.class, ty.class, uy.class, vy.class, wy.class, xy.class, yy.class, zy.class, az.class, bz.class, dz.class, ez.class, fz.class);
        ArrayList arrayList = new ArrayList(kg.h0(listC0, 10));
        int i = 0;
        for (Object obj : listC0) {
            int i2 = i + 1;
            if (i < 0) {
                jg.g0();
                throw null;
            }
            arrayList.add(new ug0((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        na0.X(arrayList);
    }

    public ie(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // defpackage.he
    public final Class a() {
        return this.a;
    }

    public final String b() {
        String strF;
        Class cls = this.a;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strF2 = a40.F(cls.getName());
                return strF2 == null ? cls.getSimpleName() : strF2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strF = a40.F(componentType.getName())) != null) {
                strConcat = strF.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return pw0.E0(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return pw0.D0(simpleName, '$', simpleName);
        }
        return pw0.E0(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ie) && nf0.p(this).equals(nf0.p((ie) obj));
    }

    public final int hashCode() {
        return nf0.p(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}
