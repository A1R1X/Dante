package defpackage;

import android.widget.FrameLayout;
import go.kiberportal.gojni.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class e11 {
    public static final a9 a;
    public static final ThreadLocal b;
    public static final ArrayList c;

    static {
        a9 a9Var = new a9();
        a9Var.D = new ArrayList();
        a9Var.G = false;
        a9Var.H = 0;
        a9Var.E = false;
        a9Var.I(new gv(2));
        a9Var.I(new hd());
        a9Var.I(new gv(1));
        a = a9Var;
        b = new ThreadLocal();
        c = new ArrayList();
    }

    public static void a(FrameLayout frameLayout, a11 a11Var) {
        ArrayList arrayList = c;
        if (arrayList.contains(frameLayout) || !frameLayout.isLaidOut()) {
            return;
        }
        arrayList.add(frameLayout);
        if (a11Var == null) {
            a11Var = a;
        }
        a11 a11VarClone = a11Var.clone();
        ArrayList arrayList2 = (ArrayList) b().getOrDefault(frameLayout, null);
        if (arrayList2 != null && arrayList2.size() > 0) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ((a11) obj).w(frameLayout);
            }
        }
        a11VarClone.h(frameLayout, true);
        if (frameLayout.getTag(R.id.transition_current_scene) != null) {
            s7.m();
            return;
        }
        frameLayout.setTag(R.id.transition_current_scene, null);
        d11 d11Var = new d11();
        d11Var.d = a11VarClone;
        d11Var.e = frameLayout;
        frameLayout.addOnAttachStateChangeListener(d11Var);
        frameLayout.getViewTreeObserver().addOnPreDrawListener(d11Var);
    }

    public static l8 b() {
        l8 l8Var;
        ThreadLocal threadLocal = b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (l8Var = (l8) weakReference.get()) != null) {
            return l8Var;
        }
        l8 l8Var2 = new l8();
        threadLocal.set(new WeakReference(l8Var2));
        return l8Var2;
    }
}
