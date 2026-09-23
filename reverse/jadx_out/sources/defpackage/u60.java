package defpackage;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class u60 implements ListIterator, f50 {
    public int e;
    public int g;
    public final v h;
    public final /* synthetic */ int d = 0;
    public int f = -1;

    public u60(w60 w60Var, int i) {
        this.h = w60Var;
        this.e = i;
        this.g = ((AbstractList) w60Var).modCount;
    }

    public void a() {
        if (((AbstractList) ((v60) this.h).h).modCount != this.g) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i = this.d;
        v vVar = this.h;
        switch (i) {
            case 0:
                a();
                v60 v60Var = (v60) vVar;
                int i2 = this.e;
                this.e = i2 + 1;
                v60Var.add(i2, obj);
                this.f = -1;
                this.g = ((AbstractList) v60Var).modCount;
                break;
            default:
                b();
                w60 w60Var = (w60) vVar;
                int i3 = this.e;
                this.e = i3 + 1;
                w60Var.add(i3, obj);
                this.f = -1;
                this.g = ((AbstractList) w60Var).modCount;
                break;
        }
    }

    public void b() {
        if (((AbstractList) ((w60) this.h)).modCount != this.g) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i = this.d;
        v vVar = this.h;
        switch (i) {
            case 0:
                if (this.e < ((v60) vVar).f) {
                    break;
                }
                break;
            default:
                if (this.e < ((w60) vVar).e) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.d) {
            case 0:
                if (this.e > 0) {
                }
                break;
            default:
                if (this.e > 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.d;
        v vVar = this.h;
        switch (i) {
            case 0:
                a();
                int i2 = this.e;
                v60 v60Var = (v60) vVar;
                if (i2 >= v60Var.f) {
                    throw new NoSuchElementException();
                }
                this.e = i2 + 1;
                this.f = i2;
                return v60Var.d[v60Var.e + i2];
            default:
                b();
                int i3 = this.e;
                w60 w60Var = (w60) vVar;
                if (i3 >= w60Var.e) {
                    throw new NoSuchElementException();
                }
                this.e = i3 + 1;
                this.f = i3;
                return w60Var.d[i3];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.d) {
        }
        return this.e;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.d;
        v vVar = this.h;
        switch (i) {
            case 0:
                a();
                int i2 = this.e;
                if (i2 <= 0) {
                    throw new NoSuchElementException();
                }
                int i3 = i2 - 1;
                this.e = i3;
                this.f = i3;
                v60 v60Var = (v60) vVar;
                return v60Var.d[v60Var.e + i3];
            default:
                b();
                int i4 = this.e;
                if (i4 <= 0) {
                    throw new NoSuchElementException();
                }
                int i5 = i4 - 1;
                this.e = i5;
                this.f = i5;
                return ((w60) vVar).d[i5];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.d) {
            case 0:
                i = this.e;
                break;
            default:
                i = this.e;
                break;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i = this.d;
        v vVar = this.h;
        switch (i) {
            case 0:
                v60 v60Var = (v60) vVar;
                a();
                int i2 = this.f;
                if (i2 == -1) {
                    s7.q("Call next() or previous() before removing element from the iterator.");
                    break;
                } else {
                    v60Var.b(i2);
                    this.e = this.f;
                    this.f = -1;
                    this.g = ((AbstractList) v60Var).modCount;
                    break;
                }
            default:
                w60 w60Var = (w60) vVar;
                b();
                int i3 = this.f;
                if (i3 == -1) {
                    s7.q("Call next() or previous() before removing element from the iterator.");
                    break;
                } else {
                    w60Var.b(i3);
                    this.e = this.f;
                    this.f = -1;
                    this.g = ((AbstractList) w60Var).modCount;
                    break;
                }
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        int i = this.d;
        v vVar = this.h;
        switch (i) {
            case 0:
                a();
                int i2 = this.f;
                if (i2 == -1) {
                    s7.q("Call next() or previous() before replacing element from the iterator.");
                    break;
                } else {
                    ((v60) vVar).set(i2, obj);
                    break;
                }
            default:
                b();
                int i3 = this.f;
                if (i3 == -1) {
                    s7.q("Call next() or previous() before replacing element from the iterator.");
                    break;
                } else {
                    ((w60) vVar).set(i3, obj);
                    break;
                }
        }
    }

    public u60(v60 v60Var, int i) {
        this.h = v60Var;
        this.e = i;
        this.g = ((AbstractList) v60Var).modCount;
    }
}
