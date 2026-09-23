package defpackage;

import java.io.File;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class e8 implements x7 {
    public final l80 d;

    public e8(l80 l80Var) {
        this.d = l80Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e8.class != obj.getClass()) {
            return false;
        }
        return this.d.equals(((e8) obj).d);
    }

    @Override // defpackage.x7
    public final String getName() {
        l80 l80Var = this.d;
        return (l80Var.d & 16) != 0 ? l80Var.t.replace("/", File.separator) : l80Var.t;
    }

    public final int hashCode() {
        l80 l80Var = this.d;
        int i = l80Var.d & 16;
        String strReplace = l80Var.t;
        if (i != 0) {
            strReplace = strReplace.replace("/", File.separator);
        }
        if (strReplace == null) {
            return 0;
        }
        return strReplace.hashCode();
    }

    @Override // defpackage.x7
    public final boolean isDirectory() {
        return this.d.f == 3;
    }
}
