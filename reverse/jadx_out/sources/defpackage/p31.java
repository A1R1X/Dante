package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class p31 extends o31 {
    public xg0[] a;
    public String b;
    public int c;

    public p31(p31 p31Var) {
        this.a = null;
        this.c = 0;
        this.b = p31Var.b;
        xg0[] xg0VarArr = p31Var.a;
        xg0[] xg0VarArr2 = new xg0[xg0VarArr.length];
        for (int i = 0; i < xg0VarArr.length; i++) {
            xg0VarArr2[i] = new xg0(xg0VarArr[i]);
        }
        this.a = xg0VarArr2;
    }

    public xg0[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(xg0[] xg0VarArr) {
        xg0[] xg0VarArr2 = this.a;
        if (xg0VarArr2 != null && xg0VarArr != null && xg0VarArr2.length == xg0VarArr.length) {
            for (int i = 0; i < xg0VarArr2.length; i++) {
                xg0 xg0Var = xg0VarArr2[i];
                char c = xg0Var.a;
                xg0 xg0Var2 = xg0VarArr[i];
                if (c == xg0Var2.a && xg0Var.b.length == xg0Var2.b.length) {
                }
            }
            xg0[] xg0VarArr3 = this.a;
            for (int i2 = 0; i2 < xg0VarArr.length; i2++) {
                xg0VarArr3[i2].a = xg0VarArr[i2].a;
                int i3 = 0;
                while (true) {
                    float[] fArr = xg0VarArr[i2].b;
                    if (i3 < fArr.length) {
                        xg0VarArr3[i2].b[i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            return;
        }
        xg0[] xg0VarArr4 = new xg0[xg0VarArr.length];
        for (int i4 = 0; i4 < xg0VarArr.length; i4++) {
            xg0VarArr4[i4] = new xg0(xg0VarArr[i4]);
        }
        this.a = xg0VarArr4;
    }

    public p31() {
        this.a = null;
        this.c = 0;
    }
}
