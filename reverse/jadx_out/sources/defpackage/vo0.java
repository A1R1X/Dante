package defpackage;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vo0 {
    public final ArrayList a;
    public ArrayList b;
    public final ArrayList c;
    public final List d;
    public int e;
    public int f;
    public uo0 g;
    public final /* synthetic */ RecyclerView h;

    public vo0(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = null;
        this.c = new ArrayList();
        this.d = Collections.unmodifiableList(arrayList);
        this.e = 2;
        this.f = 2;
    }

    public final void a(ep0 ep0Var, boolean z) {
        RecyclerView.j(ep0Var);
        View view = ep0Var.a;
        RecyclerView recyclerView = this.h;
        gp0 gp0Var = recyclerView.p0;
        if (gp0Var != null) {
            fp0 fp0Var = gp0Var.e;
            w41.l(view, fp0Var != null ? (m0) fp0Var.e.remove(view) : null);
        }
        if (z && recyclerView.i0 != null) {
            recyclerView.i.m(ep0Var);
        }
        ep0Var.r = null;
        uo0 uo0VarC = c();
        uo0VarC.getClass();
        int i = ep0Var.f;
        ArrayList arrayList = uo0VarC.a(i).a;
        if (((to0) uo0VarC.a.get(i)).b <= arrayList.size()) {
            return;
        }
        ep0Var.n();
        arrayList.add(ep0Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = this.h;
        bp0 bp0Var = recyclerView.i0;
        if (i >= 0 && i < bp0Var.b()) {
            return !bp0Var.g ? i : recyclerView.g.g(i, 0);
        }
        throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + bp0Var.b() + recyclerView.z());
    }

    public final uo0 c() {
        if (this.g == null) {
            uo0 uo0Var = new uo0();
            uo0Var.a = new SparseArray();
            uo0Var.b = 0;
            this.g = uo0Var;
        }
        return this.g;
    }

    public final void d() {
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.y0;
        qz qzVar = this.h.h0;
        int[] iArr2 = qzVar.c;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        qzVar.d = 0;
    }

    public final void e(int i) {
        ArrayList arrayList = this.c;
        a((ep0) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void f(View view) {
        ep0 ep0VarJ = RecyclerView.J(view);
        boolean zK = ep0VarJ.k();
        RecyclerView recyclerView = this.h;
        if (zK) {
            recyclerView.removeDetachedView(view, false);
        }
        if (ep0VarJ.j()) {
            ep0VarJ.n.j(ep0VarJ);
        } else if (ep0VarJ.q()) {
            ep0VarJ.j &= -33;
        }
        g(ep0VarJ);
        if (recyclerView.N == null || ep0VarJ.h()) {
            return;
        }
        recyclerView.N.d(ep0VarJ);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
    
        r6 = r6 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(defpackage.ep0 r12) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vo0.g(ep0):void");
    }

    public final void h(View view) {
        ko0 ko0Var;
        ep0 ep0VarJ = RecyclerView.J(view);
        int i = ep0VarJ.j & 12;
        RecyclerView recyclerView = this.h;
        if (i == 0 && ep0VarJ.l() && (ko0Var = recyclerView.N) != null) {
            mn mnVar = (mn) ko0Var;
            if (ep0VarJ.d().isEmpty() && mnVar.g && !ep0VarJ.g()) {
                if (this.b == null) {
                    this.b = new ArrayList();
                }
                ep0VarJ.n = this;
                ep0VarJ.o = true;
                this.b.add(ep0VarJ);
                return;
            }
        }
        if (ep0VarJ.g() && !ep0VarJ.i() && !recyclerView.o.b) {
            s7.h("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.z()));
            return;
        }
        ep0VarJ.n = this;
        ep0VarJ.o = false;
        this.a.add(ep0VarJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0530 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ep0 i(int r28, long r29) {
        /*
            Method dump skipped, instructions count: 1382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vo0.i(int, long):ep0");
    }

    public final void j(ep0 ep0Var) {
        if (ep0Var.o) {
            this.b.remove(ep0Var);
        } else {
            this.a.remove(ep0Var);
        }
        ep0Var.n = null;
        ep0Var.o = false;
        ep0Var.j &= -33;
    }

    public final void k() {
        oo0 oo0Var = this.h.p;
        this.f = this.e + (oo0Var != null ? oo0Var.j : 0);
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f; size--) {
            e(size);
        }
    }
}
