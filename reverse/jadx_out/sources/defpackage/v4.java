package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class v4 {
    public static final js0 d = new js0(new u4());
    public static final int e = -100;
    public static s80 f = null;
    public static s80 g = null;
    public static Boolean h = null;
    public static boolean i = false;
    public static final n8 j = new n8(0);
    public static final Object k = new Object();
    public static final Object l = new Object();

    public static boolean b(Context context) {
        if (h == null) {
            try {
                int i2 = g7.d;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) g7.class), f7.a() | 128).metaData;
                if (bundle != null) {
                    h = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                h = Boolean.FALSE;
            }
        }
        return h.booleanValue();
    }

    public static void f(j5 j5Var) {
        synchronized (k) {
            try {
                Iterator it = j.iterator();
                while (true) {
                    ia0 ia0Var = (ia0) it;
                    if (ia0Var.hasNext()) {
                        v4 v4Var = (v4) ((WeakReference) ia0Var.next()).get();
                        if (v4Var == j5Var || v4Var == null) {
                            ia0Var.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void a();

    public abstract void c();

    public abstract void d();

    public abstract boolean g(int i2);

    public abstract void h(int i2);

    public abstract void i(View view);

    public abstract void j(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void l(CharSequence charSequence);
}
