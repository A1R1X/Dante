package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class g01 extends nf0 {
    public final /* synthetic */ int s;
    public boolean t;
    public int u;
    public final /* synthetic */ Object v;

    public g01(m51 m51Var) {
        this.s = 1;
        this.v = m51Var;
        this.t = false;
        this.u = 0;
    }

    @Override // defpackage.n51
    public final void a() {
        int i = this.s;
        Object obj = this.v;
        switch (i) {
            case 0:
                if (!this.t) {
                    ((h01) obj).a.setVisibility(this.u);
                    break;
                }
                break;
            default:
                int i2 = this.u + 1;
                this.u = i2;
                m51 m51Var = (m51) obj;
                if (i2 == m51Var.a.size()) {
                    n51 n51Var = m51Var.d;
                    if (n51Var != null) {
                        n51Var.a();
                    }
                    this.u = 0;
                    this.t = false;
                    m51Var.e = false;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.nf0, defpackage.n51
    public void b() {
        switch (this.s) {
            case 0:
                this.t = true;
                break;
        }
    }

    @Override // defpackage.nf0, defpackage.n51
    public final void c() {
        int i = this.s;
        Object obj = this.v;
        switch (i) {
            case 0:
                ((h01) obj).a.setVisibility(0);
                break;
            default:
                if (!this.t) {
                    this.t = true;
                    n51 n51Var = ((m51) obj).d;
                    if (n51Var != null) {
                        n51Var.c();
                        break;
                    }
                }
                break;
        }
    }

    public g01(h01 h01Var, int i) {
        this.s = 0;
        this.v = h01Var;
        this.u = i;
        this.t = false;
    }
}
