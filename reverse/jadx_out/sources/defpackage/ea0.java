package defpackage;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class ea0 {
    public int d;
    public int e;
    public int f;
    public Object g;

    public ea0() {
        if (v21.d == null) {
            v21.d = new v21();
        }
    }

    public int a(int i) {
        if (i < this.f) {
            return ((ByteBuffer) this.g).getShort(this.e + i);
        }
        return 0;
    }

    public void b() {
        if (((fa0) this.g).k != this.f) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object c(View view);

    public abstract void d(View view, Object obj);

    public void e() {
        while (true) {
            int i = this.d;
            fa0 fa0Var = (fa0) this.g;
            if (i >= fa0Var.i || fa0Var.f[i] >= 0) {
                return;
            } else {
                this.d = i + 1;
            }
        }
    }

    public void f(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.e) {
            d(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.e) {
            tag = c(view);
        } else {
            tag = view.getTag(this.d);
            if (!((Class) this.g).isInstance(tag)) {
                tag = null;
            }
        }
        if (g(tag, obj)) {
            View.AccessibilityDelegate accessibilityDelegateC = w41.c(view);
            m0 m0Var = accessibilityDelegateC != null ? accessibilityDelegateC instanceof l0 ? ((l0) accessibilityDelegateC).a : new m0(accessibilityDelegateC) : null;
            if (m0Var == null) {
                m0Var = new m0();
            }
            w41.l(view, m0Var);
            view.setTag(this.d, obj);
            w41.g(view, this.f);
        }
    }

    public abstract boolean g(Object obj, Object obj2);

    public boolean hasNext() {
        return this.d < ((fa0) this.g).i;
    }

    public void remove() {
        fa0 fa0Var = (fa0) this.g;
        b();
        if (this.e == -1) {
            s7.q("Call next() before removing element from the iterator.");
            return;
        }
        fa0Var.b();
        fa0Var.j(this.e);
        this.e = -1;
        this.f = fa0Var.k;
    }
}
