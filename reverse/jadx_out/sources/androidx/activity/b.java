package androidx.activity;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import defpackage.a60;
import defpackage.af0;
import defpackage.cf0;
import defpackage.f60;
import defpackage.i8;
import defpackage.px;
import defpackage.we0;
import defpackage.wx;
import defpackage.xe0;
import defpackage.ye0;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class b {
    public final Runnable a;
    public final i8 b = new i8();
    public px c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public b(Runnable runnable) {
        OnBackInvokedCallback onBackInvokedCallbackA;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                onBackInvokedCallbackA = af0.a.a(new we0(this, 0), new we0(this, 1), new xe0(this, 0), new xe0(this, 1));
            } else {
                onBackInvokedCallbackA = ye0.a.a(new xe0(this, 2));
            }
            this.d = onBackInvokedCallbackA;
        }
    }

    public final void a(f60 f60Var, px pxVar) {
        pxVar.getClass();
        androidx.lifecycle.a aVarE = f60Var.e();
        if (aVarE.d == a60.d) {
            return;
        }
        pxVar.b.add(new OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(this, aVarE, pxVar));
        d();
        pxVar.c = new cf0(0, this, b.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0, 0);
    }

    public final void b() {
        Object objPrevious;
        i8 i8Var = this.b;
        ListIterator listIterator = i8Var.listIterator(i8Var.a());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                if (((px) objPrevious).a) {
                    break;
                }
            }
        }
        px pxVar = (px) objPrevious;
        this.c = null;
        if (pxVar == null) {
            this.a.run();
            return;
        }
        wx wxVar = pxVar.d;
        wxVar.y(true);
        if (wxVar.h.a) {
            wxVar.M();
        } else {
            wxVar.g.b();
        }
    }

    public final void c(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        ye0 ye0Var = ye0.a;
        if (z && !this.f) {
            ye0Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
        } else {
            if (z || !this.f) {
                return;
            }
            ye0Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void d() {
        boolean z = this.g;
        boolean z2 = false;
        i8 i8Var = this.b;
        if (i8Var == null || !i8Var.isEmpty()) {
            Iterator<E> it = i8Var.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((px) it.next()).a) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        c(z2);
    }
}
