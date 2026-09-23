package defpackage;

import java.util.regex.Pattern;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class co0 extends oq0 {
    public final String e;
    public final long f;
    public final un0 g;

    public co0(String str, long j, un0 un0Var) {
        this.e = str;
        this.f = j;
        this.g = un0Var;
    }

    @Override // defpackage.oq0
    public final long e() {
        return this.f;
    }

    @Override // defpackage.oq0
    public final pb0 h() {
        String str = this.e;
        if (str != null) {
            Pattern pattern = pb0.c;
            try {
                return z30.t(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    @Override // defpackage.oq0
    public final pb j() {
        return this.g;
    }
}
