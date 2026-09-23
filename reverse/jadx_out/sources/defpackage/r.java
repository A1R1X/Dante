package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class r implements Iterator, f50 {
    public final /* synthetic */ int d = 0;
    public int e;
    public final Object f;

    public r(Object[] objArr) {
        objArr.getClass();
        this.f = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.d;
        Object obj = this.f;
        switch (i) {
            case 0:
                if (this.e < ((u) obj).a()) {
                    break;
                }
                break;
            default:
                if (this.e < ((Object[]) obj).length) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.d;
        Object obj = this.f;
        switch (i) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i2 = this.e;
                this.e = i2 + 1;
                return ((u) obj).get(i2);
            default:
                try {
                    int i3 = this.e;
                    this.e = i3 + 1;
                    return ((Object[]) obj)[i3];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.e--;
                    throw new NoSuchElementException(e.getMessage());
                }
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

    public r(u uVar) {
        this.f = uVar;
    }
}
