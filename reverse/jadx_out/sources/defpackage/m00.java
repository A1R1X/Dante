package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m00 extends fl implements ao {
    private volatile m00 _immediate;
    public final Handler f;
    public final boolean g;
    public final m00 h;

    public m00(Handler handler, boolean z) {
        this.f = handler;
        this.g = z;
        this._immediate = z ? this : null;
        m00 m00Var = this._immediate;
        if (m00Var == null) {
            m00Var = new m00(handler, true);
            this._immediate = m00Var;
        }
        this.h = m00Var;
    }

    @Override // defpackage.fl
    public final boolean B(bl blVar) {
        return (this.g && a40.a(Looper.myLooper(), this.f.getLooper())) ? false : true;
    }

    public final void C(bl blVar, Runnable runnable) {
        a40.c(blVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        xp.b.z(blVar, runnable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ao
    public final void e(long j, mc mcVar) {
        Object[] objArr = 0;
        w1 w1Var = new w1(mcVar, this, 7, false);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f.postDelayed(w1Var, j)) {
            mcVar.t(new l00(this, objArr == true ? 1 : 0, w1Var));
        } else {
            C(mcVar.h, w1Var);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof m00) && ((m00) obj).f == this.f;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f);
    }

    @Override // defpackage.fl
    public final String toString() {
        m00 m00Var;
        String str;
        pn pnVar = xp.a;
        m00 m00Var2 = y90.a;
        if (this == m00Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                m00Var = m00Var2.h;
            } catch (UnsupportedOperationException unused) {
                m00Var = null;
            }
            str = this == m00Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f.toString();
        if (!this.g) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // defpackage.fl
    public final void z(bl blVar, Runnable runnable) {
        if (this.f.post(runnable)) {
            return;
        }
        C(blVar, runnable);
    }
}
