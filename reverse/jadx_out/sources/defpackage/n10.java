package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class n10 implements ry {
    public final v10 d;
    public final /* synthetic */ s10 e;

    public n10(s10 s10Var, v10 v10Var) {
        this.e = s10Var;
        this.d = v10Var;
    }

    @Override // defpackage.ry
    public final Object b() throws IOException {
        s10 s10Var = this.e;
        v10 v10Var = this.d;
        try {
        } catch (IOException e) {
            s10Var.e(2, 2, e);
        } catch (Throwable th) {
            s10Var.e(3, 3, null);
            j31.d(v10Var);
            throw th;
        }
        if (!v10Var.e(true, this)) {
            throw new IOException("Required SETTINGS preface not received");
        }
        while (v10Var.e(false, this)) {
        }
        s10Var.e(1, 9, null);
        j31.d(v10Var);
        return r21.a;
    }
}
