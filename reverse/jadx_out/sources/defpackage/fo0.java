package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fo0 {
    public final /* synthetic */ RecyclerView a;

    public /* synthetic */ fo0(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    public void a(q2 q2Var) {
        int i = q2Var.a;
        RecyclerView recyclerView = this.a;
        if (i == 1) {
            recyclerView.p.a0(q2Var.b, q2Var.d);
            return;
        }
        if (i == 2) {
            recyclerView.p.d0(q2Var.b, q2Var.d);
        } else if (i == 4) {
            recyclerView.p.e0(q2Var.b, q2Var.d);
        } else {
            if (i != 8) {
                return;
            }
            recyclerView.p.c0(q2Var.b, q2Var.d);
        }
    }

    public ep0 b(int i) {
        RecyclerView recyclerView = this.a;
        int iN = recyclerView.h.n();
        int i2 = 0;
        ep0 ep0Var = null;
        while (true) {
            if (i2 >= iN) {
                break;
            }
            ep0 ep0VarJ = RecyclerView.J(recyclerView.h.m(i2));
            if (ep0VarJ != null && !ep0VarJ.i() && ep0VarJ.c == i) {
                if (!((ArrayList) recyclerView.h.d).contains(ep0VarJ.a)) {
                    ep0Var = ep0VarJ;
                    break;
                }
                ep0Var = ep0VarJ;
            }
            i2++;
        }
        if (ep0Var != null) {
            if (!((ArrayList) recyclerView.h.d).contains(ep0Var.a)) {
                return ep0Var;
            }
        }
        return null;
    }

    public void c(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = this.a;
        int iN = recyclerView.h.n();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < iN; i6++) {
            View viewM = recyclerView.h.m(i6);
            ep0 ep0VarJ = RecyclerView.J(viewM);
            if (ep0VarJ != null && !ep0VarJ.p() && (i4 = ep0VarJ.c) >= i && i4 < i5) {
                ep0VarJ.a(2);
                if (obj == null) {
                    ep0VarJ.a(1024);
                } else if ((1024 & ep0VarJ.j) == 0) {
                    if (ep0VarJ.k == null) {
                        ArrayList arrayList = new ArrayList();
                        ep0VarJ.k = arrayList;
                        ep0VarJ.l = Collections.unmodifiableList(arrayList);
                    }
                    ep0VarJ.k.add(obj);
                }
                ((po0) viewM.getLayoutParams()).c = true;
            }
        }
        vo0 vo0Var = recyclerView.e;
        ArrayList arrayList2 = vo0Var.c;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ep0 ep0Var = (ep0) arrayList2.get(size);
            if (ep0Var != null && (i3 = ep0Var.c) >= i && i3 < i5) {
                ep0Var.a(2);
                vo0Var.e(size);
            }
        }
        recyclerView.m0 = true;
    }

    public void d(int i, int i2) {
        RecyclerView recyclerView = this.a;
        int iN = recyclerView.h.n();
        for (int i3 = 0; i3 < iN; i3++) {
            ep0 ep0VarJ = RecyclerView.J(recyclerView.h.m(i3));
            if (ep0VarJ != null && !ep0VarJ.p() && ep0VarJ.c >= i) {
                ep0VarJ.m(i2, false);
                recyclerView.i0.f = true;
            }
        }
        ArrayList arrayList = recyclerView.e.c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ep0 ep0Var = (ep0) arrayList.get(i4);
            if (ep0Var != null && ep0Var.c >= i) {
                ep0Var.m(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.l0 = true;
    }

    public void e(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = this.a;
        int iN = recyclerView.h.n();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < iN; i11++) {
            ep0 ep0VarJ = RecyclerView.J(recyclerView.h.m(i11));
            if (ep0VarJ != null && (i9 = ep0VarJ.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    ep0VarJ.m(i2 - i, false);
                } else {
                    ep0VarJ.m(i5, false);
                }
                recyclerView.i0.f = true;
            }
        }
        ArrayList arrayList = recyclerView.e.c;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            ep0 ep0Var = (ep0) arrayList.get(i12);
            if (ep0Var != null && (i8 = ep0Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    ep0Var.m(i2 - i, false);
                } else {
                    ep0Var.m(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.l0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f(defpackage.ep0 r8, defpackage.mb1 r9, defpackage.mb1 r10) {
        /*
            r7 = this;
            r0 = 0
            r8.o(r0)
            androidx.recyclerview.widget.RecyclerView r7 = r7.a
            ko0 r0 = r7.N
            r1 = r0
            mn r1 = (defpackage.mn) r1
            if (r9 == 0) goto L1d
            r1.getClass()
            int r3 = r9.d
            int r5 = r10.d
            if (r3 != r5) goto L1f
            int r0 = r9.e
            int r2 = r10.e
            if (r0 == r2) goto L1d
            goto L1f
        L1d:
            r2 = r8
            goto L29
        L1f:
            int r4 = r9.e
            int r6 = r10.e
            r2 = r8
            boolean r8 = r1.g(r2, r3, r4, r5, r6)
            goto L38
        L29:
            r1.l(r2)
            android.view.View r8 = r2.a
            r9 = 0
            r8.setAlpha(r9)
            java.util.ArrayList r8 = r1.i
            r8.add(r2)
            r8 = 1
        L38:
            if (r8 == 0) goto L3d
            r7.T()
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo0.f(ep0, mb1, mb1):void");
    }

    public void g(ep0 ep0Var, mb1 mb1Var, mb1 mb1Var2) {
        boolean zG;
        RecyclerView recyclerView = this.a;
        recyclerView.e.j(ep0Var);
        recyclerView.f(ep0Var);
        ep0Var.o(false);
        mn mnVar = (mn) recyclerView.N;
        mnVar.getClass();
        int i = mb1Var.d;
        int i2 = mb1Var.e;
        View view = ep0Var.a;
        int left = mb1Var2 == null ? view.getLeft() : mb1Var2.d;
        int top = mb1Var2 == null ? view.getTop() : mb1Var2.e;
        if (ep0Var.i() || (i == left && i2 == top)) {
            mnVar.l(ep0Var);
            mnVar.h.add(ep0Var);
            zG = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zG = mnVar.g(ep0Var, i, i2, left, top);
        }
        if (zG) {
            recyclerView.T();
        }
    }

    public void h(int i) {
        RecyclerView recyclerView = this.a;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.o(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }
}
