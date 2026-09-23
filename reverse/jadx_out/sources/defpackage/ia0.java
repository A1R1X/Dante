package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ia0 implements Iterator {
    public final int d;
    public int e;
    public int f;
    public boolean g = false;
    public final /* synthetic */ ma0 h;

    public ia0(ma0 ma0Var, int i) {
        this.h = ma0Var;
        this.d = i;
        this.e = ma0Var.e();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f < this.e;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objC = this.h.c(this.f, this.d);
        this.f++;
        this.g = true;
        return objC;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.g) {
            throw new IllegalStateException();
        }
        int i = this.f - 1;
        this.f = i;
        this.e--;
        this.g = false;
        this.h.i(i);
    }
}
