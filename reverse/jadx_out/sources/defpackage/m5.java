package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m5 {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static m5 c;
    public bq0 a;

    public static synchronized m5 a() {
        try {
            if (c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized PorterDuffColorFilter c(int i, PorterDuff.Mode mode) {
        return bq0.e(i, mode);
    }

    public static synchronized void d() {
        if (c == null) {
            m5 m5Var = new m5();
            c = m5Var;
            m5Var.a = bq0.b();
            bq0 bq0Var = c.a;
            l5 l5Var = new l5();
            synchronized (bq0Var) {
                bq0Var.e = l5Var;
            }
        }
    }

    public static void e(Drawable drawable, gi giVar, int[] iArr) {
        PorterDuff.Mode mode = bq0.f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z = giVar.b;
        if (!z && !giVar.a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterE = null;
        ColorStateList colorStateList = z ? (ColorStateList) giVar.c : null;
        PorterDuff.Mode mode2 = giVar.a ? (PorterDuff.Mode) giVar.d : bq0.f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterE = bq0.e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterE);
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.c(context, i);
    }
}
