package defpackage;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class a11 implements Cloneable {
    public ArrayList n;
    public ArrayList o;
    public z01[] p;
    public static final Animator[] z = new Animator[0];
    public static final int[] A = {2, 1, 3, 4};
    public static final gq B = new gq(29);
    public static final ThreadLocal C = new ThreadLocal();
    public final String d = getClass().getName();
    public long e = -1;
    public long f = -1;
    public TimeInterpolator g = null;
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public vx0 j = new vx0(10);
    public vx0 k = new vx0(10);
    public a9 l = null;
    public final int[] m = A;
    public final ArrayList q = new ArrayList();
    public Animator[] r = z;
    public int s = 0;
    public boolean t = false;
    public boolean u = false;
    public a11 v = null;
    public ArrayList w = null;
    public ArrayList x = new ArrayList();
    public gq y = B;

    public static void b(vx0 vx0Var, View view, i11 i11Var) {
        l8 l8Var = (l8) vx0Var.e;
        l8 l8Var2 = (l8) vx0Var.h;
        SparseArray sparseArray = (SparseArray) vx0Var.f;
        c90 c90Var = (c90) vx0Var.g;
        l8Var.put(view, i11Var);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = w41.a;
        String strK = l41.k(view);
        if (strK != null) {
            if (l8Var2.containsKey(strK)) {
                l8Var2.put(strK, null);
            } else {
                l8Var2.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (c90Var.d) {
                    c90Var.b();
                }
                if (c.k(c90Var.e, c90Var.g, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    c90Var.d(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) c90Var.c(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    c90Var.d(itemIdAtPosition, null);
                }
            }
        }
    }

    public static l8 p() {
        ThreadLocal threadLocal = C;
        l8 l8Var = (l8) threadLocal.get();
        if (l8Var != null) {
            return l8Var;
        }
        l8 l8Var2 = new l8();
        threadLocal.set(l8Var2);
        return l8Var2;
    }

    public static boolean u(i11 i11Var, i11 i11Var2, String str) {
        Object obj = i11Var.a.get(str);
        Object obj2 = i11Var2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(long j) {
        this.f = j;
    }

    public void C(TimeInterpolator timeInterpolator) {
        this.g = timeInterpolator;
    }

    public void D(gq gqVar) {
        if (gqVar == null) {
            this.y = B;
        } else {
            this.y = gqVar;
        }
    }

    public void F(long j) {
        this.e = j;
    }

    public final void G() {
        if (this.s == 0) {
            v(this, xy0.b);
            this.u = false;
        }
        this.s++;
    }

    public String H(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.f != -1) {
            sb.append("dur(");
            sb.append(this.f);
            sb.append(") ");
        }
        if (this.e != -1) {
            sb.append("dly(");
            sb.append(this.e);
            sb.append(") ");
        }
        if (this.g != null) {
            sb.append("interp(");
            sb.append(this.g);
            sb.append(") ");
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        ArrayList arrayList2 = this.i;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(z01 z01Var) {
        if (this.w == null) {
            this.w = new ArrayList();
        }
        this.w.add(z01Var);
    }

    public void c() {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.r);
        this.r = z;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.r = animatorArr;
        v(this, xy0.d);
    }

    public abstract void d(i11 i11Var);

    public final void e(View view, boolean z2) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            i11 i11Var = new i11(view);
            if (z2) {
                g(i11Var);
            } else {
                d(i11Var);
            }
            i11Var.c.add(this);
            f(i11Var);
            if (z2) {
                b(this.j, view, i11Var);
            } else {
                b(this.k, view, i11Var);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i), z2);
            }
        }
    }

    public abstract void g(i11 i11Var);

    public final void h(ViewGroup viewGroup, boolean z2) {
        i(z2);
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        ArrayList arrayList2 = this.i;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z2);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (viewFindViewById != null) {
                i11 i11Var = new i11(viewFindViewById);
                if (z2) {
                    g(i11Var);
                } else {
                    d(i11Var);
                }
                i11Var.c.add(this);
                f(i11Var);
                if (z2) {
                    b(this.j, viewFindViewById, i11Var);
                } else {
                    b(this.k, viewFindViewById, i11Var);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            i11 i11Var2 = new i11(view);
            if (z2) {
                g(i11Var2);
            } else {
                d(i11Var2);
            }
            i11Var2.c.add(this);
            f(i11Var2);
            if (z2) {
                b(this.j, view, i11Var2);
            } else {
                b(this.k, view, i11Var2);
            }
        }
    }

    public final void i(boolean z2) {
        if (z2) {
            ((l8) this.j.e).clear();
            ((SparseArray) this.j.f).clear();
            ((c90) this.j.g).a();
        } else {
            ((l8) this.k.e).clear();
            ((SparseArray) this.k.f).clear();
            ((c90) this.k.g).a();
        }
    }

    @Override // 
    /* renamed from: j */
    public a11 clone() {
        try {
            a11 a11Var = (a11) super.clone();
            a11Var.x = new ArrayList();
            a11Var.j = new vx0(10);
            a11Var.k = new vx0(10);
            a11Var.n = null;
            a11Var.o = null;
            a11Var.v = this;
            a11Var.w = null;
            return a11Var;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public Animator k(ViewGroup viewGroup, i11 i11Var, i11 i11Var2) {
        return null;
    }

    public void l(ViewGroup viewGroup, vx0 vx0Var, vx0 vx0Var2, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int i2;
        View view;
        i11 i11Var;
        Animator animator;
        i11 i11Var2;
        l8 l8VarP = p();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        o().getClass();
        int i3 = 0;
        while (i3 < size) {
            i11 i11Var3 = (i11) arrayList.get(i3);
            i11 i11Var4 = (i11) arrayList2.get(i3);
            if (i11Var3 != null && !i11Var3.c.contains(this)) {
                i11Var3 = null;
            }
            if (i11Var4 != null && !i11Var4.c.contains(this)) {
                i11Var4 = null;
            }
            if ((i11Var3 != null || i11Var4 != null) && (i11Var3 == null || i11Var4 == null || s(i11Var3, i11Var4))) {
                Animator animatorK = k(viewGroup, i11Var3, i11Var4);
                if (animatorK != null) {
                    String str = this.d;
                    if (i11Var4 != null) {
                        view = i11Var4.b;
                        String[] strArrQ = q();
                        if (strArrQ != null && strArrQ.length > 0) {
                            i11Var2 = new i11(view);
                            i11 i11Var5 = (i11) ((l8) vx0Var2.e).getOrDefault(view, null);
                            i = size;
                            if (i11Var5 != null) {
                                int i4 = 0;
                                while (i4 < strArrQ.length) {
                                    String str2 = strArrQ[i4];
                                    i11Var2.a.put(str2, i11Var5.a.get(str2));
                                    i4++;
                                    i3 = i3;
                                    i11Var5 = i11Var5;
                                }
                            }
                            i2 = i3;
                            int i5 = l8VarP.f;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= i5) {
                                    animator = animatorK;
                                    break;
                                }
                                y01 y01Var = (y01) l8VarP.getOrDefault((Animator) l8VarP.h(i6), null);
                                if (y01Var.c != null && y01Var.a == view && y01Var.b.equals(str) && y01Var.c.equals(i11Var2)) {
                                    animator = null;
                                    break;
                                }
                                i6++;
                            }
                        } else {
                            i = size;
                            i2 = i3;
                            animator = animatorK;
                            i11Var2 = null;
                        }
                        animatorK = animator;
                        i11Var = i11Var2;
                    } else {
                        i = size;
                        i2 = i3;
                        view = i11Var3.b;
                        i11Var = null;
                    }
                    if (animatorK != null) {
                        WindowId windowId = viewGroup.getWindowId();
                        y01 y01Var2 = new y01();
                        y01Var2.a = view;
                        y01Var2.b = str;
                        y01Var2.c = i11Var;
                        y01Var2.d = windowId;
                        y01Var2.e = this;
                        y01Var2.f = animatorK;
                        l8VarP.put(animatorK, y01Var2);
                        this.x.add(animatorK);
                    }
                }
                i3 = i2 + 1;
                size = i;
            }
            i = size;
            i2 = i3;
            i3 = i2 + 1;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i7 = 0; i7 < sparseIntArray.size(); i7++) {
                y01 y01Var3 = (y01) l8VarP.getOrDefault((Animator) this.x.get(sparseIntArray.keyAt(i7)), null);
                y01Var3.f.setStartDelay(y01Var3.f.getStartDelay() + (sparseIntArray.valueAt(i7) - Long.MAX_VALUE));
            }
        }
    }

    public final void m() {
        int i = this.s - 1;
        this.s = i;
        if (i == 0) {
            v(this, xy0.c);
            for (int i2 = 0; i2 < ((c90) this.j.g).e(); i2++) {
                View view = (View) ((c90) this.j.g).f(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((c90) this.k.g).e(); i3++) {
                View view2 = (View) ((c90) this.k.g).f(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.u = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002c, code lost:
    
        if (r2 < 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002e, code lost:
    
        if (r6 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0030, code lost:
    
        r4 = r4.o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0033, code lost:
    
        r4 = r4.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003b, code lost:
    
        return (defpackage.i11) r4.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.i11 n(android.view.View r5, boolean r6) {
        /*
            r4 = this;
            a9 r0 = r4.l
            if (r0 == 0) goto L9
            i11 r4 = r0.n(r5, r6)
            return r4
        L9:
            if (r6 == 0) goto Le
            java.util.ArrayList r0 = r4.n
            goto L10
        Le:
            java.util.ArrayList r0 = r4.o
        L10:
            if (r0 != 0) goto L13
            goto L3c
        L13:
            int r1 = r0.size()
            r2 = 0
        L18:
            if (r2 >= r1) goto L2b
            java.lang.Object r3 = r0.get(r2)
            i11 r3 = (defpackage.i11) r3
            if (r3 != 0) goto L23
            goto L3c
        L23:
            android.view.View r3 = r3.b
            if (r3 != r5) goto L28
            goto L2c
        L28:
            int r2 = r2 + 1
            goto L18
        L2b:
            r2 = -1
        L2c:
            if (r2 < 0) goto L3c
            if (r6 == 0) goto L33
            java.util.ArrayList r4 = r4.o
            goto L35
        L33:
            java.util.ArrayList r4 = r4.n
        L35:
            java.lang.Object r4 = r4.get(r2)
            i11 r4 = (defpackage.i11) r4
            return r4
        L3c:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a11.n(android.view.View, boolean):i11");
    }

    public final a11 o() {
        a9 a9Var = this.l;
        return a9Var != null ? a9Var.o() : this;
    }

    public String[] q() {
        return null;
    }

    public final i11 r(View view, boolean z2) {
        a9 a9Var = this.l;
        if (a9Var != null) {
            return a9Var.r(view, z2);
        }
        return (i11) ((l8) (z2 ? this.j : this.k).e).getOrDefault(view, null);
    }

    public boolean s(i11 i11Var, i11 i11Var2) {
        if (i11Var != null && i11Var2 != null) {
            String[] strArrQ = q();
            if (strArrQ != null) {
                for (String str : strArrQ) {
                    if (u(i11Var, i11Var2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = i11Var.a.keySet().iterator();
                while (it.hasNext()) {
                    if (u(i11Var, i11Var2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean t(View view) {
        int id = view.getId();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        ArrayList arrayList2 = this.i;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final String toString() {
        return H("");
    }

    public final void v(a11 a11Var, xy0 xy0Var) {
        a11 a11Var2 = this.v;
        if (a11Var2 != null) {
            a11Var2.v(a11Var, xy0Var);
        }
        ArrayList arrayList = this.w;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.w.size();
        z01[] z01VarArr = this.p;
        if (z01VarArr == null) {
            z01VarArr = new z01[size];
        }
        this.p = null;
        z01[] z01VarArr2 = (z01[]) this.w.toArray(z01VarArr);
        for (int i = 0; i < size; i++) {
            z01 z01Var = z01VarArr2[i];
            switch (xy0Var.a) {
                case 1:
                    z01Var.e(a11Var);
                    break;
                case 2:
                    z01Var.d(a11Var);
                    break;
                case 3:
                    z01Var.f(a11Var);
                    break;
                case 4:
                    z01Var.b();
                    break;
                default:
                    z01Var.c();
                    break;
            }
            z01VarArr2[i] = null;
        }
        this.p = z01VarArr2;
    }

    public void w(View view) {
        if (this.u) {
            return;
        }
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.r);
        this.r = z;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.r = animatorArr;
        v(this, xy0.e);
        this.t = true;
    }

    public a11 x(z01 z01Var) {
        a11 a11Var;
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            if (!arrayList.remove(z01Var) && (a11Var = this.v) != null) {
                a11Var.x(z01Var);
            }
            if (this.w.size() == 0) {
                this.w = null;
            }
        }
        return this;
    }

    public void y(View view) {
        if (this.t) {
            if (!this.u) {
                ArrayList arrayList = this.q;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.r);
                this.r = z;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.r = animatorArr;
                v(this, xy0.f);
            }
            this.t = false;
        }
    }

    public void z() {
        G();
        l8 l8VarP = p();
        ArrayList arrayList = this.x;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Animator animator = (Animator) obj;
            if (l8VarP.containsKey(animator)) {
                G();
                if (animator != null) {
                    animator.addListener(new x01(this, l8VarP));
                    long j = this.f;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.e;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.g;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new m1(4, this));
                    animator.start();
                }
            }
        }
        this.x.clear();
        m();
    }

    public void E() {
    }

    public void B(a40 a40Var) {
    }

    public void f(i11 i11Var) {
    }
}
