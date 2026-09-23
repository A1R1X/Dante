package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.a;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class gy implements q00, tr0, i51 {
    public final hx d;
    public final h51 e;
    public a f = null;
    public qy g = null;

    public gy(hx hxVar, h51 h51Var) {
        this.d = hxVar;
        this.e = h51Var;
    }

    @Override // defpackage.tr0
    public final p4 a() {
        f();
        return (p4) this.g.c;
    }

    public final void b(z50 z50Var) {
        this.f.d(z50Var);
    }

    @Override // defpackage.q00
    public final ed0 c() {
        Application application;
        hx hxVar = this.d;
        Context applicationContext = hxVar.B().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        ed0 ed0Var = new ed0();
        LinkedHashMap linkedHashMap = ed0Var.a;
        if (application != null) {
            linkedHashMap.put(vs.r, application);
        }
        linkedHashMap.put(nr0.a, this);
        linkedHashMap.put(nr0.b, this);
        Bundle bundle = hxVar.i;
        if (bundle != null) {
            linkedHashMap.put(nr0.c, bundle);
        }
        return ed0Var;
    }

    @Override // defpackage.i51
    public final h51 d() {
        f();
        return this.e;
    }

    @Override // defpackage.f60
    public final a e() {
        f();
        return this.f;
    }

    public final void f() {
        if (this.f == null) {
            this.f = new a(this);
            qy qyVar = new qy(this);
            this.g = qyVar;
            qyVar.a();
            nr0.a(this);
        }
    }
}
