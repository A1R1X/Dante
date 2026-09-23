package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class bo0 {
    public final xn0 a;
    public final ArrayList b;
    public final int c;
    public final qu d;
    public final l5 e;
    public final int f;
    public final int g;
    public final int h;
    public int i;

    public bo0(xn0 xn0Var, ArrayList arrayList, int i, qu quVar, l5 l5Var, int i2, int i3, int i4) {
        this.a = xn0Var;
        this.b = arrayList;
        this.c = i;
        this.d = quVar;
        this.e = l5Var;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public static bo0 a(bo0 bo0Var, int i, qu quVar, l5 l5Var, int i2) {
        if ((i2 & 1) != 0) {
            i = bo0Var.c;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            quVar = bo0Var.d;
        }
        qu quVar2 = quVar;
        if ((i2 & 4) != 0) {
            l5Var = bo0Var.e;
        }
        l5 l5Var2 = l5Var;
        int i4 = bo0Var.f;
        int i5 = bo0Var.g;
        int i6 = bo0Var.h;
        l5Var2.getClass();
        return new bo0(bo0Var.a, bo0Var.b, i3, quVar2, l5Var2, i4, i5, i6);
    }

    public final lq0 b(l5 l5Var) {
        l5Var.getClass();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = this.c;
        if (i >= size) {
            s7.q("Check failed.");
            return null;
        }
        this.i++;
        qu quVar = this.d;
        if (quVar != null) {
            su suVar = quVar.b;
            d20 d20Var = (d20) l5Var.b;
            suVar.getClass();
            d20Var.getClass();
            d20 d20Var2 = suVar.b.i;
            if (d20Var.e != d20Var2.e || !a40.a(d20Var.d, d20Var2.d)) {
                s7.o(arrayList.get(i - 1), " must retain the same host and port", "network interceptor ");
                return null;
            }
            if (this.i != 1) {
                s7.o(arrayList.get(i - 1), " must call proceed() exactly once", "network interceptor ");
                return null;
            }
        }
        int i2 = i + 1;
        bo0 bo0VarA = a(this, i2, null, l5Var, 58);
        y30 y30Var = (y30) arrayList.get(i);
        lq0 lq0VarA = y30Var.a(bo0VarA);
        if (lq0VarA == null) {
            throw new NullPointerException("interceptor " + y30Var + " returned null");
        }
        if (quVar != null && i2 < arrayList.size() && bo0VarA.i != 1) {
            s7.o(y30Var, " must call proceed() exactly once", "network interceptor ");
            return null;
        }
        if (lq0VarA.j != null) {
            return lq0VarA;
        }
        s7.o(y30Var, " returned a response with no body", "interceptor ");
        return null;
    }
}
