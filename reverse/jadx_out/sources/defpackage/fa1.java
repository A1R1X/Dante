package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.work.impl.WorkDatabase_Impl;
import go.kiberportal.gojni.R;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fa1 {
    public final /* synthetic */ int a;
    public Object b;
    public final Object c;

    public fa1(Context context) throws Resources.NotFoundException {
        this.a = 2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(z11.L(R.attr.materialCalendarStyle, context, db0.class.getCanonicalName()).data, kn0.l);
        vs.h(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        vs.h(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        vs.h(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        vs.h(context, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        ColorStateList colorStateListT = c.t(context, typedArrayObtainStyledAttributes, 7);
        this.b = vs.h(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        vs.h(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.c = vs.h(context, typedArrayObtainStyledAttributes.getResourceId(10, 0));
        new Paint().setColor(colorStateListT.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }

    public static int q(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            i3++;
            if (i3 == i2) {
                i4++;
                i3 = 0;
            } else if (i3 > i2) {
                i4++;
                i3 = 1;
            }
        }
        return i3 + 1 > i2 ? i4 + 1 : i4;
    }

    public void a(boolean z) {
        hx hxVar = ((wx) this.c).v;
        if (hxVar != null) {
            hxVar.j().l.a(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                s7.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void b(boolean z) {
        wx wxVar = (wx) this.c;
        j4 j4Var = wxVar.t.v;
        hx hxVar = wxVar.v;
        if (hxVar != null) {
            hxVar.j().l.b(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                s7.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void c(boolean z) {
        hx hxVar = ((wx) this.c).v;
        if (hxVar != null) {
            hxVar.j().l.c(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                s7.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void d(boolean z) {
        hx hxVar = ((wx) this.c).v;
        if (hxVar != null) {
            hxVar.j().l.d(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                s7.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void e(boolean z) {
        hx hxVar = ((wx) this.c).v;
        if (hxVar != null) {
            hxVar.j().l.e(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                s7.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void f(boolean z) {
        hx hxVar = ((wx) this.c).v;
        if (hxVar != null) {
            hxVar.j().l.f(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                s7.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void g(boolean z) {
        wx wxVar = (wx) this.c;
        j4 j4Var = wxVar.t.v;
        hx hxVar = wxVar.v;
        if (hxVar != null) {
            hxVar.j().l.g(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                s7.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void h(boolean z) {
        hx hxVar = ((wx) this.c).v;
        if (hxVar != null) {
            hxVar.j().l.h(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                s7.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void i(boolean z) {
        hx hxVar = ((wx) this.c).v;
        if (hxVar != null) {
            hxVar.j().l.i(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                s7.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void j(boolean z) {
        hx hxVar = ((wx) this.c).v;
        if (hxVar != null) {
            hxVar.j().l.j(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                s7.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void k(boolean z) {
        hx hxVar = ((wx) this.c).v;
        if (hxVar != null) {
            hxVar.j().l.k(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                s7.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void l(boolean z) {
        hx hxVar = ((wx) this.c).v;
        if (hxVar != null) {
            hxVar.j().l.l(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                s7.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void m(boolean z) {
        hx hxVar = ((wx) this.c).v;
        if (hxVar != null) {
            hxVar.j().l.m(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                s7.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void n(boolean z) {
        hx hxVar = ((wx) this.c).v;
        if (hxVar != null) {
            hxVar.j().l.n(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                s7.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public View o(int i, int i2, int i3, int i4) {
        View viewU;
        f41 f41Var = (f41) this.c;
        mo0 mo0Var = (mo0) this.b;
        int iD = mo0Var.d();
        int iC = mo0Var.c();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            switch (mo0Var.a) {
                case 0:
                    viewU = mo0Var.b.u(i);
                    break;
                default:
                    viewU = mo0Var.b.u(i);
                    break;
            }
            int iB = mo0Var.b(viewU);
            int iA = mo0Var.a(viewU);
            f41Var.b = iD;
            f41Var.c = iC;
            f41Var.d = iB;
            f41Var.e = iA;
            if (i3 != 0) {
                f41Var.a = i3;
                if (f41Var.a()) {
                    return viewU;
                }
            }
            if (i4 != 0) {
                f41Var.a = i4;
                if (f41Var.a()) {
                    view = viewU;
                }
            }
            i += i5;
        }
        return view;
    }

    public KeyListener p(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((fa1) ((g81) this.c).e).getClass();
        if (keyListener instanceof nt) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new nt(keyListener);
    }

    public void r() {
        ((SparseIntArray) this.b).clear();
    }

    public boolean s(View view) {
        f41 f41Var = (f41) this.c;
        mo0 mo0Var = (mo0) this.b;
        int iD = mo0Var.d();
        int iC = mo0Var.c();
        int iB = mo0Var.b(view);
        int iA = mo0Var.a(view);
        f41Var.b = iD;
        f41Var.c = iC;
        f41Var.d = iB;
        f41Var.e = iA;
        f41Var.a = 24579;
        return f41Var.a();
    }

    public void t(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, ln0.i, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            v(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public String toString() {
        switch (this.a) {
            case 7:
                String str = "[ ";
                if (((mv0) this.b) != null) {
                    for (int i = 0; i < 9; i++) {
                        str = str + ((mv0) this.b).k[i] + " ";
                    }
                }
                StringBuilder sbO = c40.o(str, "] ");
                sbO.append((mv0) this.b);
                return sbO.toString();
            case 8:
            default:
                return super.toString();
            case 9:
                return "Bounds{lower=" + ((t30) this.b) + " upper=" + ((t30) this.c) + "}";
        }
    }

    public kt u(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        g81 g81Var = (g81) this.c;
        if (inputConnection == null) {
            g81Var.getClass();
            inputConnection2 = null;
        } else {
            fa1 fa1Var = (fa1) g81Var.e;
            fa1Var.getClass();
            if (!(inputConnection instanceof kt)) {
                inputConnection = new kt(editorInfo, inputConnection, (EditText) fa1Var.b);
            }
            inputConnection2 = inputConnection;
        }
        return (kt) inputConnection2;
    }

    public void v(boolean z) {
        ut utVar = (ut) ((fa1) ((g81) this.c).e).c;
        if (utVar.f != z) {
            if (utVar.e != null) {
                et etVarA = et.a();
                tt ttVar = utVar.e;
                etVarA.getClass();
                ym.g(ttVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = etVarA.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    etVarA.b.remove(ttVar);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            utVar.f = z;
            if (z) {
                ut.a(utVar.d, et.a().b());
            }
        }
    }

    public fa1(el0 el0Var) {
        this.a = 7;
        this.c = el0Var;
    }

    public fa1(EditText editText, int i) {
        this.a = i;
        switch (i) {
            case 4:
                this.b = editText;
                ut utVar = new ut(editText);
                this.c = utVar;
                editText.addTextChangedListener(utVar);
                if (ht.b == null) {
                    synchronized (ht.a) {
                        try {
                            if (ht.b == null) {
                                ht htVar = new ht();
                                try {
                                    ht.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, ht.class.getClassLoader());
                                } catch (Throwable unused) {
                                }
                                ht.b = htVar;
                            }
                        } finally {
                        }
                    }
                }
                editText.setEditableFactory(ht.b);
                return;
            default:
                this.b = editText;
                this.c = new g81(editText);
                return;
        }
    }

    public fa1(wx wxVar) {
        this.a = 5;
        this.b = new CopyOnWriteArrayList();
        this.c = wxVar;
    }

    public fa1(WorkDatabase_Impl workDatabase_Impl) {
        this.a = 0;
        this.b = workDatabase_Impl;
        this.c = new lo(workDatabase_Impl, 3);
    }

    public fa1(String[] strArr, lb lbVar) {
        this.a = 3;
        this.c = lbVar;
        this.a = 3;
        strArr.getClass();
        this.b = strArr;
    }

    public fa1(mo0 mo0Var) {
        this.a = 8;
        this.b = mo0Var;
        f41 f41Var = new f41();
        f41Var.a = 0;
        this.c = f41Var;
    }

    public fa1(t30 t30Var, t30 t30Var2) {
        this.a = 9;
        this.b = t30Var;
        this.c = t30Var2;
    }

    public fa1() {
        this.a = 6;
        this.b = new SparseIntArray();
        this.c = new SparseIntArray();
    }
}
