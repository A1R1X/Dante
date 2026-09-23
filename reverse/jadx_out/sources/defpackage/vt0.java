package defpackage;

import java.nio.file.attribute.FileTime;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vt0 implements x7 {
    public static final vt0[] t = new vt0[0];
    public String d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public FileTime k;
    public FileTime l;
    public FileTime m;
    public boolean n;
    public int o;
    public boolean p;
    public long q;
    public long r;
    public List s;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && vt0.class == obj.getClass()) {
                vt0 vt0Var = (vt0) obj;
                if (Objects.equals(this.d, vt0Var.d) && this.e == vt0Var.e && this.f == vt0Var.f && this.g == vt0Var.g && this.h == vt0Var.h && this.i == vt0Var.i && this.j == vt0Var.j && Objects.equals(this.k, vt0Var.k) && Objects.equals(this.l, vt0Var.l) && Objects.equals(this.m, vt0Var.m) && this.n == vt0Var.n && this.o == vt0Var.o && this.p == vt0Var.p && this.q == vt0Var.q && this.r == vt0Var.r) {
                    List<eu0> list = this.s;
                    List list2 = vt0Var.s;
                    if (list == null) {
                        if (list2 != null) {
                            z = false;
                            break;
                        }
                        z = true;
                        if (z) {
                        }
                    } else {
                        if (list2 != null) {
                            Iterator it = list2.iterator();
                            for (eu0 eu0Var : list) {
                                if (it.hasNext() && eu0Var.equals(it.next())) {
                                }
                            }
                            z = !it.hasNext();
                            if (z) {
                            }
                        }
                        z = false;
                        if (z) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.x7
    public final String getName() {
        return this.d;
    }

    public final int hashCode() {
        String str = this.d;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @Override // defpackage.x7
    public final boolean isDirectory() {
        return this.f;
    }
}
