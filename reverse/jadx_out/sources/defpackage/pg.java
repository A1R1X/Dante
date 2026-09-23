package defpackage;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.kiberportal.lite.MainActivity;
import com.kiberportal.lite.PortalVpnService;
import com.kiberportal.lite.SlidingDotsIndicatorView;
import com.kiberportal.lite.XrayBridge;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class pg implements ry {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pg(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.ry
    public final Object b() throws bm0 {
        int i = this.d;
        int i2 = 0;
        r21 r21Var = r21.a;
        Object obj = this.e;
        switch (i) {
            case 0:
                return ((Iterable) obj).iterator();
            case 1:
                ((j4) obj).reportFullyDrawn();
                return null;
            case 2:
                int i3 = MainActivity.J1;
                ActivityManager activityManager = (ActivityManager) ((MainActivity) obj).getSystemService(ActivityManager.class);
                return Boolean.valueOf((activityManager != null ? activityManager.isLowRamDevice() : false) || Build.VERSION.SDK_INT <= 28 || Runtime.getRuntime().availableProcessors() <= 4 || !Process.is64Bit());
            case 3:
                return Long.valueOf(((AtomicLong) obj).get());
            case 4:
                boolean z = PortalVpnService.Y1;
                ((hp0) obj).d = true;
                return r21Var;
            case 5:
                im0 im0Var = (im0) obj;
                try {
                    return gm0.c(im0Var);
                } catch (bm0 e) {
                    String message = e.getMessage();
                    if (message == null || !pw0.l0(message, "already tied", true)) {
                        throw e;
                    }
                    z80 z80Var = z80.a;
                    z80.c("Proton: сессия уже привязана — значит ответ на предыдущую попытку потерялся, а запрос дошёл. Берём новую сессию и повторяем один раз.");
                    return gm0.c(im0Var);
                }
            case 6:
                int i4 = SlidingDotsIndicatorView.k;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(1450L);
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.addUpdateListener(new is(2, (SlidingDotsIndicatorView) obj));
                return valueAnimatorOfFloat;
            case 7:
                return Boolean.valueOf(!((Boolean) ((wh0) obj).b()).booleanValue());
            case 8:
                ju.a((w91) obj);
                return r21Var;
            case 9:
                ba1 ba1Var = (ba1) obj;
                WorkDatabase workDatabase = ba1Var.c;
                Context context = ba1Var.a;
                String str = yx0.i;
                if (Build.VERSION.SDK_INT >= 34) {
                    z40.a(context).cancelAll();
                }
                JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                ArrayList arrayListD = yx0.d(context, jobScheduler);
                if (arrayListD != null && !arrayListD.isEmpty()) {
                    int size = arrayListD.size();
                    while (i2 < size) {
                        Object obj2 = arrayListD.get(i2);
                        i2++;
                        yx0.b(jobScheduler, ((JobInfo) obj2).getId());
                    }
                }
                na1 na1VarU = workDatabase.u();
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) na1VarU.a;
                workDatabase_Impl.b();
                ux0 ux0Var = (ux0) na1VarU.n;
                py pyVarA = ux0Var.a();
                try {
                    workDatabase_Impl.c();
                    try {
                        pyVarA.e();
                        workDatabase_Impl.p();
                        ux0Var.m(pyVarA);
                        wr0.b(ba1Var.b, workDatabase, ba1Var.e);
                        return r21Var;
                    } finally {
                        workDatabase_Impl.k();
                    }
                } catch (Throwable th) {
                    ux0Var.m(pyVarA);
                    throw th;
                }
            default:
                return XrayBridge.b((String) obj);
        }
    }
}
