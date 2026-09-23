package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class l9 extends si {
    public int k;
    public int l;
    public m9 m;

    public boolean getAllowsGoneWidget() {
        return this.m.t0;
    }

    public int getMargin() {
        return this.m.u0;
    }

    public int getType() {
        return this.k;
    }

    @Override // defpackage.si
    public final void h(sj sjVar, boolean z) {
        int i = this.k;
        this.l = i;
        if (z) {
            if (i == 5) {
                this.l = 1;
            } else if (i == 6) {
                this.l = 0;
            }
        } else if (i == 5) {
            this.l = 0;
        } else if (i == 6) {
            this.l = 1;
        }
        if (sjVar instanceof m9) {
            ((m9) sjVar).s0 = this.l;
        }
    }

    public void setAllowsGoneWidget(boolean z) {
        this.m.t0 = z;
    }

    public void setDpMargin(int i) {
        this.m.u0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.m.u0 = i;
    }

    public void setType(int i) {
        this.k = i;
    }
}
