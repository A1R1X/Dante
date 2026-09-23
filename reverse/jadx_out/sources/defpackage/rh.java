package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class rh {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
