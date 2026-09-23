package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class t00 implements Iterable, f50 {
    public final String[] d;

    public t00(String[] strArr) {
        this.d = strArr;
    }

    public final String a(String str) {
        str.getClass();
        String[] strArr = this.d;
        int length = strArr.length - 2;
        int iR = nf0.r(length, 0, -2);
        if (iR > length) {
            return null;
        }
        while (!str.equalsIgnoreCase(strArr[length])) {
            if (length == iR) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final String b(int i) {
        return this.d[i * 2];
    }

    public final s00 c() {
        s00 s00Var = new s00();
        og.j0(s00Var.a, this.d);
        return s00Var;
    }

    public final String d(int i) {
        return this.d[(i * 2) + 1];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t00) {
            return Arrays.equals(this.d, ((t00) obj).d);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.d);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        ug0[] ug0VarArr = new ug0[size];
        for (int i = 0; i < size; i++) {
            ug0VarArr[i] = new ug0(b(i), d(i));
        }
        return new r(ug0VarArr);
    }

    public final int size() {
        return this.d.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String strB = b(i);
            String strD = d(i);
            sb.append(strB);
            sb.append(": ");
            if (j31.p(strB)) {
                strD = "██";
            }
            sb.append(strD);
            sb.append("\n");
        }
        return sb.toString();
    }
}
