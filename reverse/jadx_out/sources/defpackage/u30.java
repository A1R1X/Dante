package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class u30 implements Iterable, f50 {
    public final int d;
    public final int e;
    public final int f;

    public u30(int i, int i2, int i3) {
        if (i3 == 0) {
            s7.h("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            s7.h("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.d = i;
        this.e = nf0.r(i, i2, i3);
        this.f = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u30)) {
            return false;
        }
        if (isEmpty() && ((u30) obj).isEmpty()) {
            return true;
        }
        u30 u30Var = (u30) obj;
        return this.d == u30Var.d && this.e == u30Var.e && this.f == u30Var.f;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.d * 31) + this.e) * 31) + this.f;
    }

    public boolean isEmpty() {
        int i = this.e;
        int i2 = this.f;
        int i3 = this.d;
        return i2 > 0 ? i3 > i : i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new v30(this.d, this.e, this.f);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.e;
        int i2 = this.f;
        int i3 = this.d;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
