package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ca0 extends ea0 implements Iterator, f50 {
    public final /* synthetic */ int h;

    public ca0(fa0 fa0Var, int i) {
        this.h = i;
        fa0Var.getClass();
        this.g = fa0Var;
        this.e = -1;
        this.f = fa0Var.k;
        e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.h) {
            case 0:
                b();
                int i = this.d;
                fa0 fa0Var = (fa0) this.g;
                if (i >= fa0Var.i) {
                    throw new NoSuchElementException();
                }
                this.d = i + 1;
                this.e = i;
                da0 da0Var = new da0(fa0Var, i);
                e();
                return da0Var;
            case 1:
                b();
                int i2 = this.d;
                fa0 fa0Var2 = (fa0) this.g;
                if (i2 >= fa0Var2.i) {
                    throw new NoSuchElementException();
                }
                this.d = i2 + 1;
                this.e = i2;
                Object obj = fa0Var2.d[i2];
                e();
                return obj;
            default:
                b();
                int i3 = this.d;
                fa0 fa0Var3 = (fa0) this.g;
                if (i3 >= fa0Var3.i) {
                    throw new NoSuchElementException();
                }
                this.d = i3 + 1;
                this.e = i3;
                Object[] objArr = fa0Var3.e;
                objArr.getClass();
                Object obj2 = objArr[this.e];
                e();
                return obj2;
        }
    }
}
