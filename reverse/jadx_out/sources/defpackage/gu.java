package defpackage;

import android.content.res.TypedArray;
import android.util.SparseArray;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class gu {
    public final int a;
    public int b;
    public Object c;
    public Object d;

    public gu(n50 n50Var, int i, int i2) {
        this.d = n50Var;
        this.a = i;
        this.b = (1 << i2) - 1;
        this.c = new bl0[1 << (i + i2)];
        int i3 = 0;
        while (true) {
            bl0[] bl0VarArr = (bl0[]) this.c;
            if (i3 >= bl0VarArr.length) {
                return;
            }
            bl0 bl0Var = new bl0();
            bl0Var.e = this;
            bl0Var.d = new short[768];
            bl0VarArr[i3] = bl0Var;
            i3++;
        }
    }

    public gu(int i) {
        this.b = -1;
        this.a = i;
    }

    public gu(hu huVar, ga1 ga1Var) {
        this.c = new SparseArray();
        this.d = huVar;
        TypedArray typedArray = (TypedArray) ga1Var.b;
        this.a = typedArray.getResourceId(28, 0);
        this.b = typedArray.getResourceId(52, 0);
    }
}
