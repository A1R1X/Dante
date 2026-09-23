package defpackage;

import android.widget.TextView;
import com.kiberportal.lite.WarpConfigsActivity;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class q71 implements Runnable {
    public final /* synthetic */ pa1 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;

    public /* synthetic */ q71(pa1 pa1Var, int i, long j) {
        this.d = pa1Var;
        this.e = i;
        this.f = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        pa1 pa1Var = this.d;
        int i = this.e;
        long j = this.f;
        List list = WarpConfigsActivity.c0;
        if (((a3) pa1Var.c).isShowing()) {
            if (j >= 1048576) {
                str = String.format("%.1f МБ", Arrays.copyOf(new Object[]{Double.valueOf((j / 1024.0d) / 1024.0d)}, 1));
            } else {
                str = (j / 1024) + " КБ";
            }
            ((TextView) pa1Var.b).setText("Профилей: " + i + "\nПрочитано: " + str);
        }
    }
}
