package defpackage;

import java.util.Objects;
import java.util.stream.Stream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class eu0 {
    public final du0 a;
    public final Object b;

    public eu0(du0 du0Var, Object obj) {
        this.a = du0Var;
        this.b = obj;
        if (obj == null || Stream.of((Object[]) ((m) fg.a.get(du0Var)).a).anyMatch(new l(0, obj))) {
            return;
        }
        StringBuilder sb = new StringBuilder("The ");
        sb.append(du0Var);
        Class<?> cls = obj.getClass();
        sb.append(" method doesn't support options of type ");
        sb.append(cls);
        throw new IllegalArgumentException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && eu0.class == obj.getClass()) {
            eu0 eu0Var = (eu0) obj;
            if (Objects.equals(this.a, eu0Var.a) && Objects.equals(this.b, eu0Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        du0 du0Var = this.a;
        if (du0Var == null) {
            return 0;
        }
        return du0Var.hashCode();
    }
}
