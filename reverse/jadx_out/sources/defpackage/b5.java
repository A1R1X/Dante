package defpackage;

import android.window.OnBackInvokedCallback;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class b5 implements OnBackInvokedCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final void onBackInvoked() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((j5) obj).C();
                break;
            case 1:
                ((ry) obj).b();
                break;
            default:
                ((Runnable) obj).run();
                break;
        }
    }
}
