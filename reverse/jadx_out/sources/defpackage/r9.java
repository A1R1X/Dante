package defpackage;

import android.os.Handler;
import android.os.Message;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class r9 implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            message.obj.getClass();
            s7.m();
            return false;
        }
        if (i != 1) {
            return false;
        }
        message.obj.getClass();
        s7.m();
        return false;
    }
}
