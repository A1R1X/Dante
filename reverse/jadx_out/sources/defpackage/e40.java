package defpackage;

import java.util.Collection;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class e40 {
    public final fa1 a;
    public final int[] b;
    public final String[] c;
    public final Set d;

    public e40(fa1 fa1Var, int[] iArr, String[] strArr) {
        this.a = fa1Var;
        this.b = iArr;
        this.c = strArr;
        this.d = strArr.length == 0 ? du.d : ym.E(strArr[0]);
        if (iArr.length == strArr.length) {
            return;
        }
        s7.q("Check failed.");
        throw null;
    }

    public final void a(Set set) {
        set.getClass();
        int[] iArr = this.b;
        int length = iArr.length;
        Collection collectionC = du.d;
        if (length != 0) {
            int i = 0;
            if (length != 1) {
                ps0 ps0Var = new ps0();
                int length2 = iArr.length;
                int i2 = 0;
                while (i < length2) {
                    int i3 = i2 + 1;
                    if (set.contains(Integer.valueOf(iArr[i]))) {
                        ps0Var.add(this.c[i2]);
                    }
                    i++;
                    i2 = i3;
                }
                collectionC = ym.c(ps0Var);
            } else if (set.contains(Integer.valueOf(iArr[0]))) {
                collectionC = this.d;
            }
        }
        if (collectionC.isEmpty()) {
            return;
        }
        ((lb) this.a.c).g(r21.a);
    }
}
