package defpackage;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a9 extends a11 {
    public ArrayList D;
    public boolean E;
    public int F;
    public boolean G;
    public int H;

    @Override // defpackage.a11
    public final void A(long j) {
        ArrayList arrayList;
        this.f = j;
        if (j < 0 || (arrayList = this.D) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((a11) this.D.get(i)).A(j);
        }
    }

    @Override // defpackage.a11
    public final void B(a40 a40Var) {
        this.H |= 8;
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            ((a11) this.D.get(i)).B(a40Var);
        }
    }

    @Override // defpackage.a11
    public final void C(TimeInterpolator timeInterpolator) {
        this.H |= 1;
        ArrayList arrayList = this.D;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((a11) this.D.get(i)).C(timeInterpolator);
            }
        }
        this.g = timeInterpolator;
    }

    @Override // defpackage.a11
    public final void D(gq gqVar) {
        super.D(gqVar);
        this.H |= 4;
        if (this.D != null) {
            for (int i = 0; i < this.D.size(); i++) {
                ((a11) this.D.get(i)).D(gqVar);
            }
        }
    }

    @Override // defpackage.a11
    public final void E() {
        this.H |= 2;
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            ((a11) this.D.get(i)).E();
        }
    }

    @Override // defpackage.a11
    public final void F(long j) {
        this.e = j;
    }

    @Override // defpackage.a11
    public final String H(String str) {
        String strH = super.H(str);
        for (int i = 0; i < this.D.size(); i++) {
            StringBuilder sbO = c40.o(strH, "\n");
            sbO.append(((a11) this.D.get(i)).H(str.concat("  ")));
            strH = sbO.toString();
        }
        return strH;
    }

    public final void I(a11 a11Var) {
        this.D.add(a11Var);
        a11Var.l = this;
        long j = this.f;
        if (j >= 0) {
            a11Var.A(j);
        }
        if ((this.H & 1) != 0) {
            a11Var.C(this.g);
        }
        if ((this.H & 2) != 0) {
            a11Var.E();
        }
        if ((this.H & 4) != 0) {
            a11Var.D(this.y);
        }
        if ((this.H & 8) != 0) {
            a11Var.B(null);
        }
    }

    @Override // defpackage.a11
    public final void c() {
        super.c();
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            ((a11) this.D.get(i)).c();
        }
    }

    @Override // defpackage.a11
    public final void d(i11 i11Var) {
        View view = i11Var.b;
        if (t(view)) {
            ArrayList arrayList = this.D;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a11 a11Var = (a11) obj;
                if (a11Var.t(view)) {
                    a11Var.d(i11Var);
                    i11Var.c.add(a11Var);
                }
            }
        }
    }

    @Override // defpackage.a11
    public final void f(i11 i11Var) {
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            ((a11) this.D.get(i)).f(i11Var);
        }
    }

    @Override // defpackage.a11
    public final void g(i11 i11Var) {
        View view = i11Var.b;
        if (t(view)) {
            ArrayList arrayList = this.D;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a11 a11Var = (a11) obj;
                if (a11Var.t(view)) {
                    a11Var.g(i11Var);
                    i11Var.c.add(a11Var);
                }
            }
        }
    }

    @Override // defpackage.a11
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final a11 clone() {
        a9 a9Var = (a9) super.clone();
        a9Var.D = new ArrayList();
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            a11 a11VarClone = ((a11) this.D.get(i)).clone();
            a9Var.D.add(a11VarClone);
            a11VarClone.l = a9Var;
        }
        return a9Var;
    }

    @Override // defpackage.a11
    public final void l(ViewGroup viewGroup, vx0 vx0Var, vx0 vx0Var2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.e;
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            a11 a11Var = (a11) this.D.get(i);
            if (j > 0 && (this.E || i == 0)) {
                long j2 = a11Var.e;
                if (j2 > 0) {
                    a11Var.F(j2 + j);
                } else {
                    a11Var.F(j);
                }
            }
            a11Var.l(viewGroup, vx0Var, vx0Var2, arrayList, arrayList2);
        }
    }

    @Override // defpackage.a11
    public final void w(View view) {
        super.w(view);
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            ((a11) this.D.get(i)).w(view);
        }
    }

    @Override // defpackage.a11
    public final a11 x(z01 z01Var) {
        super.x(z01Var);
        return this;
    }

    @Override // defpackage.a11
    public final void y(View view) {
        super.y(view);
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            ((a11) this.D.get(i)).y(view);
        }
    }

    @Override // defpackage.a11
    public final void z() {
        ArrayList arrayList;
        if (this.D.isEmpty()) {
            G();
            m();
            return;
        }
        f11 f11Var = new f11();
        f11Var.b = this;
        ArrayList arrayList2 = this.D;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((a11) obj).a(f11Var);
        }
        this.F = this.D.size();
        if (this.E) {
            ArrayList arrayList3 = this.D;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                ((a11) obj2).z();
            }
            return;
        }
        int i3 = 1;
        while (true) {
            int size3 = this.D.size();
            arrayList = this.D;
            if (i3 >= size3) {
                break;
            }
            ((a11) arrayList.get(i3 - 1)).a(new f11((a11) this.D.get(i3)));
            i3++;
        }
        a11 a11Var = (a11) arrayList.get(0);
        if (a11Var != null) {
            a11Var.z();
        }
    }
}
