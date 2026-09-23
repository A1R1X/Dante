package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fs implements Iterator, f50 {
    public final /* synthetic */ int d = 0;
    public final Iterator e;
    public int f;

    public fs(gs gsVar, byte b) {
        this.f = gsVar.c;
        this.e = gsVar.b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.d;
        Iterator it = this.e;
        switch (i) {
            case 0:
                break;
            case 1:
                return it.hasNext();
            default:
                return this.f > 0 && it.hasNext();
        }
        while (this.f > 0 && it.hasNext()) {
            it.next();
            this.f--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.d;
        Iterator it = this.e;
        switch (i) {
            case 0:
                break;
            case 1:
                int i2 = this.f;
                this.f = i2 + 1;
                if (i2 >= 0) {
                    return new d30(i2, it.next());
                }
                jg.g0();
                throw null;
            default:
                int i3 = this.f;
                if (i3 == 0) {
                    throw new NoSuchElementException();
                }
                this.f = i3 - 1;
                return it.next();
        }
        while (this.f > 0 && it.hasNext()) {
            it.next();
            this.f--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public fs(Iterator it) {
        it.getClass();
        this.e = it;
    }

    public fs(gs gsVar) {
        this.e = gsVar.b.iterator();
        this.f = gsVar.c;
    }
}
