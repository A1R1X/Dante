package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class ey {
    public static final dy a = dy.a;

    public static dy a(hx hxVar) {
        while (hxVar != null) {
            if (hxVar.v != null && hxVar.n) {
                hxVar.j();
            }
            hxVar = hxVar.x;
        }
        return a;
    }

    public static void b(ay ayVar) {
        if (wx.F(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(ayVar.d.getClass().getName()), ayVar);
        }
    }

    public static final void c(hx hxVar, String str) {
        str.getClass();
        b(new ay(hxVar, "Attempting to reuse fragment " + hxVar + " with previous ID " + str));
        a(hxVar).getClass();
    }
}
