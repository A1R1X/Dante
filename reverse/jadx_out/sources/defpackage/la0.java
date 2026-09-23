package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class la0 implements Collection {
    public final /* synthetic */ ma0 d;

    public la0(ma0 ma0Var) {
        this.d = ma0Var;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.d.b();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.g(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.d.e() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ia0(this.d, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        ma0 ma0Var = this.d;
        int iG = ma0Var.g(obj);
        if (iG < 0) {
            return false;
        }
        ma0Var.i(iG);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        ma0 ma0Var = this.d;
        int iE = ma0Var.e();
        int i = 0;
        boolean z = false;
        while (i < iE) {
            if (collection.contains(ma0Var.c(i, 1))) {
                ma0Var.i(i);
                i--;
                iE--;
                z = true;
            }
            i++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        ma0 ma0Var = this.d;
        int iE = ma0Var.e();
        int i = 0;
        boolean z = false;
        while (i < iE) {
            if (!collection.contains(ma0Var.c(i, 1))) {
                ma0Var.i(i);
                i--;
                iE--;
                z = true;
            }
            i++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.d.e();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        ma0 ma0Var = this.d;
        int iE = ma0Var.e();
        Object[] objArr = new Object[iE];
        for (int i = 0; i < iE; i++) {
            objArr[i] = ma0Var.c(i, 1);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.d.n(objArr, 1);
    }
}
