package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class b41 {
    public final l8 a;
    public final l8 b;
    public final l8 c;

    public b41(l8 l8Var, l8 l8Var2, l8 l8Var3) {
        this.a = l8Var;
        this.b = l8Var2;
        this.c = l8Var3;
    }

    public abstract c41 a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        l8 l8Var = this.c;
        Class cls2 = (Class) l8Var.getOrDefault(name, null);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        l8Var.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException, SecurityException {
        l8 l8Var = this.a;
        Method method = (Method) l8Var.getOrDefault(str, null);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, b41.class.getClassLoader()).getDeclaredMethod("read", b41.class);
        l8Var.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        String name = cls.getName();
        l8 l8Var = this.b;
        Method method = (Method) l8Var.getOrDefault(name, null);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, b41.class);
        l8Var.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final Parcelable f(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((c41) this).e.readParcelable(c41.class.getClassLoader());
    }

    public final d41 g() {
        String string = ((c41) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (d41) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public abstract void h(int i);

    public final void i(d41 d41Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (d41Var == null) {
            ((c41) this).e.writeString(null);
            return;
        }
        try {
            ((c41) this).e.writeString(b(d41Var.getClass()).getName());
            c41 c41VarA = a();
            try {
                d(d41Var.getClass()).invoke(null, d41Var, c41VarA);
                Parcel parcel = c41VarA.e;
                int i = c41VarA.i;
                if (i >= 0) {
                    int i2 = c41VarA.d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(d41Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
