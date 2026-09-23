package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class gj {
    public final vx0 a;
    public final Context b;
    public final Object c;
    public final LinkedHashSet d;
    public Object e;

    public gj(Context context, vx0 vx0Var) {
        this.a = vx0Var;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.b = applicationContext;
        this.c = new Object();
        this.d = new LinkedHashSet();
    }

    public abstract Object a();

    public final void b(Object obj) {
        synchronized (this.c) {
            Object obj2 = this.e;
            if (obj2 == null || !obj2.equals(obj)) {
                this.e = obj;
                ((da1) this.a.h).execute(new t4(ig.M0(this.d), 2, this));
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
