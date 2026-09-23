package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class b00 implements Iterator, f50 {
    public final /* synthetic */ int d;
    public int e;
    public Object f;
    public final /* synthetic */ gs0 g;

    public b00(zw0 zw0Var) {
        this.d = 1;
        this.g = zw0Var;
        this.f = zw0Var.a.iterator();
    }

    public void a() {
        Object objH;
        int i = this.e;
        p8 p8Var = (p8) this.g;
        if (i == -2) {
            objH = ((wz) p8Var.b).b();
        } else {
            lp0 lp0Var = lp0.l;
            Object obj = this.f;
            obj.getClass();
            objH = lp0Var.h(obj);
        }
        this.f = objH;
        this.e = objH == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.d) {
            case 0:
                if (this.e < 0) {
                    a();
                }
                if (this.e == 1) {
                    break;
                }
                break;
            default:
                zw0 zw0Var = (zw0) this.g;
                Iterator it = (Iterator) this.f;
                while (this.e < zw0Var.b && it.hasNext()) {
                    it.next();
                    this.e++;
                }
                if (this.e < zw0Var.c && it.hasNext()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.d) {
            case 0:
                if (this.e < 0) {
                    a();
                }
                if (this.e == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f;
                obj.getClass();
                this.e = -1;
                return obj;
            default:
                zw0 zw0Var = (zw0) this.g;
                Iterator it = (Iterator) this.f;
                while (this.e < zw0Var.b && it.hasNext()) {
                    it.next();
                    this.e++;
                }
                int i = this.e;
                if (i >= zw0Var.c) {
                    throw new NoSuchElementException();
                }
                this.e = i + 1;
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b00(p8 p8Var) {
        this.d = 0;
        this.g = p8Var;
        this.e = -2;
    }
}
