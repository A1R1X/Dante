package defpackage;

import com.kiberportal.lite.MainActivity;
import kiberportal.Kiberportal;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class h90 implements Runnable {
    public final /* synthetic */ int d;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                int i = MainActivity.J1;
                try {
                    Kiberportal.cancelRegisterWarp();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            default:
                try {
                    Kiberportal.cancelRegisterWarp();
                    break;
                } catch (Throwable unused2) {
                    return;
                }
        }
    }
}
