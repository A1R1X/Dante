package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class s51 {
    public static final z51 a;
    public static final dd b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            a = new a61();
        } else {
            a = new z51();
        }
        b = new dd(Float.class, "translationAlpha", 6);
        new dd(Rect.class, "clipBounds", 7);
    }

    public static void a(View view, int i, int i2, int i3, int i4) {
        a.X(view, i, i2, i3, i4);
    }

    public static void b(View view, int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        a.Y(view, i);
    }
}
