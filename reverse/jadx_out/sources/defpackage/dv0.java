package defpackage;

import android.os.Handler;
import android.os.Message;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class dv0 implements Handler.Callback {
    public final /* synthetic */ mf0 a;

    public dv0(mf0 mf0Var) {
        this.a = mf0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        mf0 mf0Var = this.a;
        if (message.obj != null) {
            s7.m();
            return false;
        }
        synchronized (mf0Var.d) {
            throw null;
        }
    }
}
