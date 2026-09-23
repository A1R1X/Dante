package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class k8 extends ma0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ k8(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.ma0
    public final void b() {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                ((l8) obj).clear();
                break;
            default:
                ((n8) obj).clear();
                break;
        }
    }

    @Override // defpackage.ma0
    public final Object c(int i, int i2) {
        int i3 = this.d;
        Object obj = this.e;
        switch (i3) {
            case 0:
                return ((l8) obj).e[(i << 1) + i2];
            default:
                return ((n8) obj).e[i];
        }
    }

    @Override // defpackage.ma0
    public final Map d() {
        switch (this.d) {
            case 0:
                return (l8) this.e;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    @Override // defpackage.ma0
    public final int e() {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                return ((l8) obj).f;
            default:
                return ((n8) obj).f;
        }
    }

    @Override // defpackage.ma0
    public final int f(Object obj) {
        int i = this.d;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                return ((l8) obj2).e(obj);
            default:
                n8 n8Var = (n8) obj2;
                return obj == null ? n8Var.d() : n8Var.c(obj.hashCode(), obj);
        }
    }

    @Override // defpackage.ma0
    public final int g(Object obj) {
        int i = this.d;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                return ((l8) obj2).g(obj);
            default:
                n8 n8Var = (n8) obj2;
                return obj == null ? n8Var.d() : n8Var.c(obj.hashCode(), obj);
        }
    }

    @Override // defpackage.ma0
    public final void h(Object obj, Object obj2) {
        int i = this.d;
        Object obj3 = this.e;
        switch (i) {
            case 0:
                ((l8) obj3).put(obj, obj2);
                break;
            default:
                ((n8) obj3).add(obj);
                break;
        }
    }

    @Override // defpackage.ma0
    public final void i(int i) {
        int i2 = this.d;
        Object obj = this.e;
        switch (i2) {
            case 0:
                ((l8) obj).i(i);
                break;
            default:
                ((n8) obj).e(i);
                break;
        }
    }

    @Override // defpackage.ma0
    public final Object j(int i, Object obj) {
        switch (this.d) {
            case 0:
                int i2 = (i << 1) + 1;
                Object[] objArr = ((l8) this.e).e;
                Object obj2 = objArr[i2];
                objArr[i2] = obj;
                return obj2;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }
}
