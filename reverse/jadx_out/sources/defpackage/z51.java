package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class z51 extends z11 {
    public static boolean l = true;
    public static boolean m = true;
    public static boolean n = true;
    public static boolean o = true;

    public void X(View view, int i, int i2, int i3, int i4) {
        if (n) {
            try {
                x51.a(view, i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                n = false;
            }
        }
    }

    public void Y(View view, int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT != 28) {
            if (o) {
                try {
                    y51.a(view, i);
                    return;
                } catch (NoSuchMethodError unused) {
                    o = false;
                    return;
                }
            }
            return;
        }
        if (!z11.k) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                z11.j = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused2) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            z11.k = true;
        }
        Field field = z11.j;
        if (field != null) {
            try {
                z11.j.setInt(view, (field.getInt(view) & (-13)) | i);
            } catch (IllegalAccessException unused3) {
            }
        }
    }

    public void Z(View view, Matrix matrix) {
        if (l) {
            try {
                w51.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                l = false;
            }
        }
    }

    public void a0(ViewGroup viewGroup, Matrix matrix) {
        if (m) {
            try {
                w51.c(viewGroup, matrix);
            } catch (NoSuchMethodError unused) {
                m = false;
            }
        }
    }
}
