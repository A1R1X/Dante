package defpackage;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class n91 {
    public static final q91 b;
    public final q91 a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 30 ? new g91() : i >= 29 ? new f91() : new e91()).b().a.a().a.b().a.c();
    }

    public n91(q91 q91Var) {
        this.a = q91Var;
    }

    public q91 a() {
        return this.a;
    }

    public q91 b() {
        return this.a;
    }

    public q91 c() {
        return this.a;
    }

    public zp e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n91)) {
            return false;
        }
        n91 n91Var = (n91) obj;
        return n() == n91Var.n() && m() == n91Var.m() && Objects.equals(j(), n91Var.j()) && Objects.equals(h(), n91Var.h()) && Objects.equals(e(), n91Var.e());
    }

    public t30 f(int i) {
        return t30.e;
    }

    public t30 g() {
        return j();
    }

    public t30 h() {
        return t30.e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), e());
    }

    public t30 i() {
        return j();
    }

    public t30 j() {
        return t30.e;
    }

    public t30 k() {
        return j();
    }

    public q91 l(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public void d(View view) {
    }

    public void o(t30[] t30VarArr) {
    }

    public void p(q91 q91Var) {
    }

    public void q(t30 t30Var) {
    }
}
