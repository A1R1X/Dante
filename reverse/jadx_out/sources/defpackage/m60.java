package defpackage;

import android.view.View;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m60 {
    public bt a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public m60() {
        c();
    }

    public final void a() {
        boolean z = this.d;
        bt btVar = this.a;
        this.c = z ? btVar.g() : btVar.k();
    }

    public final void b(View view, int i) {
        bt btVar = this.a;
        int iL = Integer.MIN_VALUE == btVar.a ? 0 : btVar.l() - btVar.a;
        if (iL >= 0) {
            boolean z = this.d;
            bt btVar2 = this.a;
            if (z) {
                int iB = btVar2.b(view);
                bt btVar3 = this.a;
                this.c = (Integer.MIN_VALUE != btVar3.a ? btVar3.l() - btVar3.a : 0) + iB;
            } else {
                this.c = btVar2.e(view);
            }
            this.b = i;
            return;
        }
        this.b = i;
        boolean z2 = this.d;
        bt btVar4 = this.a;
        if (!z2) {
            int iE = btVar4.e(view);
            int iK = iE - this.a.k();
            this.c = iE;
            if (iK > 0) {
                int iG = (this.a.g() - Math.min(0, (this.a.g() - iL) - this.a.b(view))) - (this.a.c(view) + iE);
                if (iG < 0) {
                    this.c -= Math.min(iK, -iG);
                    return;
                }
                return;
            }
            return;
        }
        int iG2 = (btVar4.g() - iL) - this.a.b(view);
        this.c = this.a.g() - iG2;
        if (iG2 > 0) {
            int iC = this.c - this.a.c(view);
            int iK2 = this.a.k();
            int iMin = iC - (Math.min(this.a.e(view) - iK2, 0) + iK2);
            if (iMin < 0) {
                this.c = Math.min(iG2, -iMin) + this.c;
            }
        }
    }

    public final void c() {
        this.b = -1;
        this.c = Integer.MIN_VALUE;
        this.d = false;
        this.e = false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo{mPosition=");
        sb.append(this.b);
        sb.append(", mCoordinate=");
        sb.append(this.c);
        sb.append(", mLayoutFromEnd=");
        sb.append(this.d);
        sb.append(", mValid=");
        return c40.m(sb, this.e, '}');
    }
}
