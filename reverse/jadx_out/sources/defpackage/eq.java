package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class eq implements Iterator, f50 {
    public int d;
    public Object e;
    public final Iterator f;
    public final cz g;
    public final HashSet h;

    public eq(Iterator it, cz czVar) {
        it.getClass();
        this.f = it;
        this.g = czVar;
        this.h = new HashSet();
    }

    public final boolean a() {
        this.d = 3;
        while (true) {
            Iterator it = this.f;
            if (!it.hasNext()) {
                this.d = 2;
                break;
            }
            Object next = it.next();
            if (this.h.add(this.g.h(next))) {
                this.e = next;
                this.d = 1;
                break;
            }
        }
        return this.d == 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.d;
        if (i == 0) {
            return a();
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        s7.h("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.d;
        if (i == 1) {
            this.d = 0;
            return this.e;
        }
        if (i == 2 || !a()) {
            throw new NoSuchElementException();
        }
        this.d = 0;
        return this.e;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
