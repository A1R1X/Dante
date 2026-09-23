package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ga0 extends w {
    public final /* synthetic */ int d;
    public final fa0 e;

    public /* synthetic */ ga0(fa0 fa0Var, int i) {
        this.d = i;
        this.e = fa0Var;
    }

    @Override // defpackage.w
    public final int a() {
        switch (this.d) {
        }
        return this.e.l;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.d) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int i = this.d;
        collection.getClass();
        switch (i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.d) {
            case 0:
                this.e.clear();
                break;
            default:
                this.e.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.d;
        fa0 fa0Var = this.e;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                fa0Var.getClass();
                int iF = fa0Var.f(entry.getKey());
                if (iF < 0) {
                    return false;
                }
                Object[] objArr = fa0Var.e;
                objArr.getClass();
                return a40.a(objArr[iF], entry.getValue());
            default:
                return fa0Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.d) {
            case 0:
                collection.getClass();
                return this.e.d(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.d) {
        }
        return this.e.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.d;
        fa0 fa0Var = this.e;
        switch (i) {
            case 0:
                fa0Var.getClass();
                return new ca0(fa0Var, 0);
            default:
                fa0Var.getClass();
                return new ca0(fa0Var, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = this.d;
        fa0 fa0Var = this.e;
        switch (i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    fa0Var.getClass();
                    fa0Var.b();
                    int iF = fa0Var.f(entry.getKey());
                    if (iF >= 0) {
                        Object[] objArr = fa0Var.e;
                        objArr.getClass();
                        if (a40.a(objArr[iF], entry.getValue())) {
                            fa0Var.j(iF);
                            break;
                        }
                    }
                }
                break;
            default:
                fa0Var.b();
                int iF2 = fa0Var.f(obj);
                if (iF2 >= 0) {
                    fa0Var.j(iF2);
                    break;
                } else {
                    break;
                }
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        int i = this.d;
        fa0 fa0Var = this.e;
        collection.getClass();
        switch (i) {
            case 0:
                fa0Var.b();
                break;
            default:
                fa0Var.b();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        int i = this.d;
        fa0 fa0Var = this.e;
        collection.getClass();
        switch (i) {
            case 0:
                fa0Var.b();
                break;
            default:
                fa0Var.b();
                break;
        }
        return super.retainAll(collection);
    }
}
