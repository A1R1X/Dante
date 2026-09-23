package defpackage;

import java.util.Objects;
import java.util.function.Predicate;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class wt0 implements Predicate {
    public final /* synthetic */ int a;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.a) {
            case 0:
                return Objects.nonNull((vt0) obj);
            default:
                ky0 ky0Var = (ky0) obj;
                return ky0Var.a > 0 || ky0Var.b > 0;
        }
    }
}
