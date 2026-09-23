package defpackage;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class d7 {
    public static final Class[] b = {Context.class, AttributeSet.class};
    public static final int[] c = {R.attr.onClick};
    public static final int[] d = {R.attr.accessibilityHeading};
    public static final int[] e = {R.attr.accessibilityPaneTitle};
    public static final int[] f = {R.attr.screenReaderFocusable};
    public static final String[] g = {"android.widget.", "android.view.", "android.webkit."};
    public static final zu0 h = new zu0();
    public final Object[] a = new Object[2];

    public k4 a(Context context, AttributeSet attributeSet) {
        return new k4(context, attributeSet);
    }

    public l4 b(Context context, AttributeSet attributeSet) {
        return new l4(context, attributeSet, go.kiberportal.gojni.R.attr.buttonStyle);
    }

    public n4 c(Context context, AttributeSet attributeSet) {
        return new n4(context, attributeSet, go.kiberportal.gojni.R.attr.checkboxStyle);
    }

    public v5 d(Context context, AttributeSet attributeSet) {
        return new v5(context, attributeSet);
    }

    public v6 e(Context context, AttributeSet attributeSet) {
        return new v6(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) throws NoSuchMethodException, SecurityException {
        String strConcat;
        zu0 zu0Var = h;
        Constructor constructor = (Constructor) zu0Var.getOrDefault(str, null);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(b);
            zu0Var.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.a);
    }
}
