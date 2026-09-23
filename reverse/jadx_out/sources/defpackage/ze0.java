package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ze0 implements OnBackAnimationCallback {
    public final /* synthetic */ cz a;
    public final /* synthetic */ cz b;
    public final /* synthetic */ ry c;
    public final /* synthetic */ ry d;

    public ze0(cz czVar, cz czVar2, ry ryVar, ry ryVar2) {
        this.a = czVar;
        this.b = czVar2;
        this.c = ryVar;
        this.d = ryVar2;
    }

    public final void onBackCancelled() {
        this.d.b();
    }

    public final void onBackInvoked() {
        this.c.b();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.h(new g9(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.h(new g9(backEvent));
    }
}
