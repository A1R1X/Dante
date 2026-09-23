package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class r2 {
    public int a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;

    public r2(s2 s2Var, mf0 mf0Var, xn0 xn0Var) {
        List listK;
        mf0Var.getClass();
        this.b = s2Var;
        this.d = mf0Var;
        au auVar = au.d;
        this.e = auVar;
        this.f = auVar;
        this.c = new ArrayList();
        d20 d20Var = s2Var.i;
        Proxy proxy = s2Var.g;
        d20Var.getClass();
        if (proxy != null) {
            listK = sn0.z(proxy);
        } else {
            URI uriF = d20Var.f();
            if (uriF.getHost() == null) {
                listK = j31.k(Proxy.NO_PROXY);
            } else {
                List<Proxy> listSelect = s2Var.h.select(uriF);
                listK = (listSelect == null || listSelect.isEmpty()) ? j31.k(Proxy.NO_PROXY) : j31.w(listSelect);
            }
        }
        this.e = listK;
        this.a = 0;
    }

    public void a() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((gi) this.d) != null) {
                if (((gi) this.f) == null) {
                    this.f = new gi();
                }
                gi giVar = (gi) this.f;
                giVar.c = null;
                giVar.b = false;
                giVar.d = null;
                giVar.a = false;
                WeakHashMap weakHashMap = w41.a;
                ColorStateList colorStateListG = l41.g(view);
                if (colorStateListG != null) {
                    giVar.b = true;
                    giVar.c = colorStateListG;
                }
                PorterDuff.Mode modeH = l41.h(view);
                if (modeH != null) {
                    giVar.a = true;
                    giVar.d = modeH;
                }
                if (giVar.b || giVar.a) {
                    m5.e(background, giVar, view.getDrawableState());
                    return;
                }
            }
            gi giVar2 = (gi) this.e;
            if (giVar2 != null) {
                m5.e(background, giVar2, view.getDrawableState());
                return;
            }
            gi giVar3 = (gi) this.d;
            if (giVar3 != null) {
                m5.e(background, giVar3, view.getDrawableState());
            }
        }
    }

    public boolean b(int i) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            q2 q2Var = (q2) arrayList.get(i2);
            int i3 = q2Var.a;
            if (i3 != 8) {
                if (i3 == 1) {
                    int i4 = q2Var.b;
                    int i5 = q2Var.d + i4;
                    while (i4 < i5) {
                        if (g(i4, i2 + 1) == i) {
                            return true;
                        }
                        i4++;
                    }
                } else {
                    continue;
                }
            } else {
                if (g(q2Var.d, i2 + 1) == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public void c() {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((fo0) this.e).a((q2) arrayList.get(i));
        }
        r(arrayList);
        this.a = 0;
    }

    public void d() {
        fo0 fo0Var = (fo0) this.e;
        c();
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            q2 q2Var = (q2) arrayList.get(i);
            int i2 = q2Var.a;
            if (i2 == 1) {
                fo0Var.a(q2Var);
                fo0Var.d(q2Var.b, q2Var.d);
            } else if (i2 == 2) {
                fo0Var.a(q2Var);
                int i3 = q2Var.b;
                int i4 = q2Var.d;
                RecyclerView recyclerView = fo0Var.a;
                recyclerView.P(i3, i4, true);
                recyclerView.l0 = true;
                recyclerView.i0.c += i4;
            } else if (i2 == 4) {
                fo0Var.a(q2Var);
                fo0Var.c(q2Var.b, q2Var.d, q2Var.c);
            } else if (i2 == 8) {
                fo0Var.a(q2Var);
                fo0Var.e(q2Var.b, q2Var.d);
            }
        }
        r(arrayList);
        this.a = 0;
    }

    public void e(q2 q2Var) {
        int i;
        gh0 gh0Var = (gh0) this.b;
        int i2 = q2Var.a;
        if (i2 == 1 || i2 == 8) {
            s7.h("should not dispatch add or move for pre layout");
            return;
        }
        int iV = v(q2Var.b, i2);
        int i3 = q2Var.b;
        int i4 = q2Var.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                s7.g(q2Var, "op should be remove or update.");
                return;
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < q2Var.d; i6++) {
            int iV2 = v((i * i6) + q2Var.b, q2Var.a);
            int i7 = q2Var.a;
            if (i7 == 2 ? iV2 != iV : !(i7 == 4 && iV2 == iV + 1)) {
                q2 q2VarM = m(q2Var.c, i7, iV, i5);
                f(q2VarM, i3);
                q2VarM.c = null;
                gh0Var.c(q2VarM);
                if (q2Var.a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                iV = iV2;
            } else {
                i5++;
            }
        }
        Object obj = q2Var.c;
        q2Var.c = null;
        gh0Var.c(q2Var);
        if (i5 > 0) {
            q2 q2VarM2 = m(obj, q2Var.a, iV, i5);
            f(q2VarM2, i3);
            q2VarM2.c = null;
            gh0Var.c(q2VarM2);
        }
    }

    public void f(q2 q2Var, int i) {
        fo0 fo0Var = (fo0) this.e;
        fo0Var.a(q2Var);
        int i2 = q2Var.a;
        if (i2 != 2) {
            if (i2 == 4) {
                fo0Var.c(i, q2Var.d, q2Var.c);
                return;
            } else {
                s7.h("only remove and update ops can be dispatched in first pass");
                return;
            }
        }
        int i3 = q2Var.d;
        RecyclerView recyclerView = fo0Var.a;
        recyclerView.P(i, i3, true);
        recyclerView.l0 = true;
        recyclerView.i0.c += i3;
    }

    public int g(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (i2 < size) {
            q2 q2Var = (q2) arrayList.get(i2);
            int i3 = q2Var.a;
            int i4 = q2Var.b;
            if (i3 == 8) {
                if (i4 == i) {
                    i = q2Var.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (q2Var.d <= i) {
                        i++;
                    }
                }
            } else if (i4 > i) {
                continue;
            } else if (i3 == 2) {
                int i5 = q2Var.d;
                if (i < i4 + i5) {
                    return -1;
                }
                i -= i5;
            } else if (i3 == 1) {
                i += q2Var.d;
            }
            i2++;
        }
        return i;
    }

    public ColorStateList h() {
        gi giVar = (gi) this.e;
        if (giVar != null) {
            return (ColorStateList) giVar.c;
        }
        return null;
    }

    public PorterDuff.Mode i() {
        gi giVar = (gi) this.e;
        if (giVar != null) {
            return (PorterDuff.Mode) giVar.d;
        }
        return null;
    }

    public boolean j() {
        return this.a < ((List) this.e).size() || !((ArrayList) this.c).isEmpty();
    }

    public boolean k() {
        return ((ArrayList) this.c).size() > 0;
    }

    public void l(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListF;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = ln0.z;
        ga1 ga1VarV = ga1.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) ga1VarV.b;
        View view2 = (View) this.b;
        w41.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) ga1VarV.b, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                m5 m5Var = (m5) this.c;
                Context context2 = view.getContext();
                int i2 = this.a;
                synchronized (m5Var) {
                    colorStateListF = m5Var.a.f(context2, i2);
                }
                if (colorStateListF != null) {
                    s(colorStateListF);
                }
            }
            if (typedArray.hasValue(1)) {
                l41.q(view, ga1VarV.n(1));
            }
            if (typedArray.hasValue(2)) {
                l41.r(view, yr.c(typedArray.getInt(2, -1), null));
            }
            ga1VarV.z();
        } catch (Throwable th) {
            ga1VarV.z();
            throw th;
        }
    }

    public q2 m(Object obj, int i, int i2, int i3) {
        q2 q2Var = (q2) ((gh0) this.b).a();
        if (q2Var != null) {
            q2Var.a = i;
            q2Var.b = i2;
            q2Var.d = i3;
            q2Var.c = obj;
            return q2Var;
        }
        q2 q2Var2 = new q2();
        q2Var2.a = i;
        q2Var2.b = i2;
        q2Var2.d = i3;
        q2Var2.c = obj;
        return q2Var2;
    }

    public void n() {
        this.a = -1;
        s(null);
        a();
    }

    public void o(int i) {
        ColorStateList colorStateListF;
        this.a = i;
        m5 m5Var = (m5) this.c;
        if (m5Var != null) {
            Context context = ((View) this.b).getContext();
            synchronized (m5Var) {
                colorStateListF = m5Var.a.f(context, i);
            }
        } else {
            colorStateListF = null;
        }
        s(colorStateListF);
        a();
    }

    public void p(q2 q2Var) {
        fo0 fo0Var = (fo0) this.e;
        ((ArrayList) this.d).add(q2Var);
        int i = q2Var.a;
        if (i == 1) {
            fo0Var.d(q2Var.b, q2Var.d);
            return;
        }
        if (i == 2) {
            int i2 = q2Var.b;
            int i3 = q2Var.d;
            RecyclerView recyclerView = fo0Var.a;
            recyclerView.P(i2, i3, false);
            recyclerView.l0 = true;
            return;
        }
        if (i == 4) {
            fo0Var.c(q2Var.b, q2Var.d, q2Var.c);
        } else if (i == 8) {
            fo0Var.e(q2Var.b, q2Var.d);
        } else {
            s7.g(q2Var, "Unknown update op type for ");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void q() {
        /*
            Method dump skipped, instructions count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r2.q():void");
    }

    public void r(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            q2 q2Var = (q2) arrayList.get(i);
            q2Var.c = null;
            ((gh0) this.b).c(q2Var);
        }
        arrayList.clear();
    }

    public void s(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((gi) this.d) == null) {
                this.d = new gi();
            }
            gi giVar = (gi) this.d;
            giVar.c = colorStateList;
            giVar.b = true;
        } else {
            this.d = null;
        }
        a();
    }

    public void t(ColorStateList colorStateList) {
        if (((gi) this.e) == null) {
            this.e = new gi();
        }
        gi giVar = (gi) this.e;
        giVar.c = colorStateList;
        giVar.b = true;
        a();
    }

    public void u(PorterDuff.Mode mode) {
        if (((gi) this.e) == null) {
            this.e = new gi();
        }
        gi giVar = (gi) this.e;
        giVar.d = mode;
        giVar.a = true;
        a();
    }

    public int v(int i, int i2) {
        int i3;
        int i4;
        gh0 gh0Var = (gh0) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            q2 q2Var = (q2) arrayList.get(size);
            int i5 = q2Var.a;
            int i6 = q2Var.b;
            if (i5 == 8) {
                int i7 = q2Var.d;
                if (i6 < i7) {
                    i4 = i7;
                    i3 = i6;
                } else {
                    i3 = i7;
                    i4 = i6;
                }
                if (i < i3 || i > i4) {
                    if (i < i6) {
                        if (i2 == 1) {
                            q2Var.b = i6 + 1;
                            q2Var.d = i7 + 1;
                        } else if (i2 == 2) {
                            q2Var.b = i6 - 1;
                            q2Var.d = i7 - 1;
                        }
                    }
                } else if (i3 == i6) {
                    if (i2 == 1) {
                        q2Var.d = i7 + 1;
                    } else if (i2 == 2) {
                        q2Var.d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        q2Var.b = i6 + 1;
                    } else if (i2 == 2) {
                        q2Var.b = i6 - 1;
                    }
                    i--;
                }
            } else if (i6 <= i) {
                if (i5 == 1) {
                    i -= q2Var.d;
                } else if (i5 == 2) {
                    i += q2Var.d;
                }
            } else if (i2 == 1) {
                q2Var.b = i6 + 1;
            } else if (i2 == 2) {
                q2Var.b = i6 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            q2 q2Var2 = (q2) arrayList.get(size2);
            int i8 = q2Var2.a;
            int i9 = q2Var2.d;
            if (i8 == 8) {
                if (i9 == q2Var2.b || i9 < 0) {
                    arrayList.remove(size2);
                    q2Var2.c = null;
                    gh0Var.c(q2Var2);
                }
            } else if (i9 <= 0) {
                arrayList.remove(size2);
                q2Var2.c = null;
                gh0Var.c(q2Var2);
            }
        }
        return i;
    }

    public r2(View view) {
        this.a = -1;
        this.b = view;
        this.c = m5.a();
    }

    public r2(fo0 fo0Var) {
        this.b = new gh0(30);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.a = 0;
        this.e = fo0Var;
        this.f = new mf0(this);
    }
}
