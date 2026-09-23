package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class uv implements Iterator, f50 {
    public final Iterator d;
    public int e = -1;
    public Object f;
    public final /* synthetic */ vv g;

    public uv(vv vvVar) {
        this.g = vvVar;
        this.d = vvVar.a.iterator();
    }

    public final void a() {
        Object next;
        vv vvVar;
        do {
            Iterator it = this.d;
            if (!it.hasNext()) {
                this.e = 0;
                return;
            } else {
                next = it.next();
                vvVar = this.g;
            }
        } while (((Boolean) vvVar.c.h(next)).booleanValue() != vvVar.b);
        this.f = next;
        this.e = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.e == -1) {
            a();
        }
        return this.e == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.e == -1) {
            a();
        }
        if (this.e == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f;
        this.f = null;
        this.e = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
