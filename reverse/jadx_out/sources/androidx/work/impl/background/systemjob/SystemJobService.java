package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import defpackage.aa1;
import defpackage.ba1;
import defpackage.gg0;
import defpackage.iw0;
import defpackage.kl0;
import defpackage.mo;
import defpackage.om;
import defpackage.s3;
import defpackage.s7;
import defpackage.sb;
import defpackage.tu;
import defpackage.v21;
import defpackage.zx0;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class SystemJobService extends JobService implements tu {
    public static final String h = sb.i("SystemJobService");
    public ba1 d;
    public final HashMap e = new HashMap();
    public final om f = new om(2);
    public mo g;

    public static void a(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        s7.q(gg0.s("Cannot invoke ", str, " on a background thread"));
    }

    public static aa1 b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new aa1(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.tu
    public final void d(aa1 aa1Var, boolean z) {
        a("onExecuted");
        sb.g().c(h, aa1Var.a + " executed on JobScheduler");
        JobParameters jobParameters = (JobParameters) this.e.remove(aa1Var);
        this.f.e(aa1Var);
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            ba1 ba1VarA = ba1.a(getApplicationContext());
            this.d = ba1VarA;
            kl0 kl0Var = ba1VarA.f;
            this.g = new mo(kl0Var, ba1VarA.d);
            kl0Var.a(this);
        } catch (IllegalStateException e) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
            }
            sb.g().k(h, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        ba1 ba1Var = this.d;
        if (ba1Var != null) {
            ba1Var.f.f(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        a("onStartJob");
        ba1 ba1Var = this.d;
        String str = h;
        if (ba1Var == null) {
            sb.g().c(str, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        aa1 aa1VarB = b(jobParameters);
        if (aa1VarB == null) {
            sb.g().e(str, "WorkSpec id not found!");
            return false;
        }
        HashMap map = this.e;
        if (map.containsKey(aa1VarB)) {
            sb.g().c(str, "Job is already being executed by SystemJobService: " + aa1VarB);
            return false;
        }
        sb.g().c(str, "onStartJob for " + aa1VarB);
        map.put(aa1VarB, jobParameters);
        v21 v21Var = new v21();
        if (jobParameters.getTriggeredContentUris() != null) {
            Arrays.asList(jobParameters.getTriggeredContentUris());
        }
        if (jobParameters.getTriggeredContentAuthorities() != null) {
            Arrays.asList(jobParameters.getTriggeredContentAuthorities());
        }
        if (Build.VERSION.SDK_INT >= 28) {
            s3.c(jobParameters);
        }
        this.g.n(this.f.g(aa1VarB), v21Var);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        a("onStopJob");
        if (this.d == null) {
            sb.g().c(h, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        aa1 aa1VarB = b(jobParameters);
        if (aa1VarB == null) {
            sb.g().e(h, "WorkSpec id not found!");
            return false;
        }
        sb.g().c(h, "onStopJob for " + aa1VarB);
        this.e.remove(aa1VarB);
        iw0 iw0VarE = this.f.e(aa1VarB);
        if (iw0VarE != null) {
            int iA = Build.VERSION.SDK_INT >= 31 ? zx0.a(jobParameters) : -512;
            mo moVar = this.g;
            moVar.getClass();
            moVar.o(iw0VarE, iA);
        }
        kl0 kl0Var = this.d.f;
        String str = aa1VarB.a;
        synchronized (kl0Var.k) {
            zContains = kl0Var.i.contains(str);
        }
        return !zContains;
    }
}
