package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ja0 implements Set {
    public final /* synthetic */ int d;
    public final /* synthetic */ ma0 e;

    public /* synthetic */ ja0(ma0 ma0Var, int i) {
        this.d = i;
        this.e = ma0Var;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.d) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.d) {
            case 0:
                ma0 ma0Var = this.e;
                int iE = ma0Var.e();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    ma0Var.h(entry.getKey(), entry.getValue());
                }
                return iE != ma0Var.e();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        int i = this.d;
        ma0 ma0Var = this.e;
        switch (i) {
            case 0:
                ma0Var.b();
                break;
            default:
                ma0Var.b();
                break;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        int i = this.d;
        ma0 ma0Var = this.e;
        switch (i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iF = ma0Var.f(entry.getKey());
                    if (iF >= 0) {
                        Object objC = ma0Var.c(iF, 1);
                        Object value = entry.getValue();
                        if (objC == value || (objC != null && objC.equals(value))) {
                            break;
                        }
                    }
                }
                break;
            default:
                if (ma0Var.f(obj) >= 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.d) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        break;
                    }
                }
                break;
            default:
                Map mapD = this.e.d();
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!mapD.containsKey(it2.next())) {
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        switch (this.d) {
        }
        return ma0.l(this, obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        int i = this.d;
        ma0 ma0Var = this.e;
        switch (i) {
            case 0:
                int iHashCode = 0;
                for (int iE = ma0Var.e() - 1; iE >= 0; iE--) {
                    Object objC = ma0Var.c(iE, 0);
                    Object objC2 = ma0Var.c(iE, 1);
                    iHashCode += (objC == null ? 0 : objC.hashCode()) ^ (objC2 == null ? 0 : objC2.hashCode());
                }
                return iHashCode;
            default:
                int iHashCode2 = 0;
                for (int iE2 = ma0Var.e() - 1; iE2 >= 0; iE2--) {
                    Object objC3 = ma0Var.c(iE2, 0);
                    iHashCode2 += objC3 == null ? 0 : objC3.hashCode();
                }
                return iHashCode2;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        int i = this.d;
        ma0 ma0Var = this.e;
        switch (i) {
            case 0:
                if (ma0Var.e() == 0) {
                    break;
                }
                break;
            default:
                if (ma0Var.e() == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i = this.d;
        ma0 ma0Var = this.e;
        switch (i) {
            case 0:
                return new ka0(ma0Var);
            default:
                return new ia0(ma0Var, 0);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.d) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                ma0 ma0Var = this.e;
                int iF = ma0Var.f(obj);
                if (iF < 0) {
                    return false;
                }
                ma0Var.i(iF);
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.d) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Map mapD = this.e.d();
                int size = mapD.size();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    mapD.remove(it.next());
                }
                return size != mapD.size();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.d) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Map mapD = this.e.d();
                int size = mapD.size();
                Iterator it = mapD.keySet().iterator();
                while (it.hasNext()) {
                    if (!collection.contains(it.next())) {
                        it.remove();
                    }
                }
                return size != mapD.size();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        int i = this.d;
        ma0 ma0Var = this.e;
        switch (i) {
        }
        return ma0Var.e();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        switch (this.d) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                ma0 ma0Var = this.e;
                int iE = ma0Var.e();
                Object[] objArr = new Object[iE];
                for (int i = 0; i < iE; i++) {
                    objArr[i] = ma0Var.c(i, 0);
                }
                return objArr;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.d) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return this.e.n(objArr, 0);
        }
    }
}
