package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class yx0 implements ur0 {
    public static final String i = sb.i("SystemJobScheduler");
    public final Context d;
    public final JobScheduler e;
    public final xx0 f;
    public final WorkDatabase g;
    public final ai h;

    public yx0(Context context, WorkDatabase workDatabase, ai aiVar) {
        JobScheduler jobSchedulerA = z40.a(context);
        xx0 xx0Var = new xx0(context, aiVar.d, aiVar.l);
        this.d = context;
        this.e = jobSchedulerA;
        this.f = xx0Var;
        this.g = workDatabase;
        this.h = aiVar;
    }

    public static void b(JobScheduler jobScheduler, int i2) {
        try {
            jobScheduler.cancel(i2);
        } catch (Throwable th) {
            sb.g().f(i, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i2)), th);
        }
    }

    public static ArrayList d(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        String str = z40.a;
        jobScheduler.getClass();
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
            allPendingJobs.getClass();
        } catch (Throwable th) {
            sb.g().f(z40.a, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static aa1 f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new aa1(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.ur0
    public final void a(String str) {
        ArrayList arrayList;
        Context context = this.d;
        JobScheduler jobScheduler = this.e;
        ArrayList arrayListD = d(context, jobScheduler);
        int i2 = 0;
        if (arrayListD == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            int size = arrayListD.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayListD.get(i3);
                i3++;
                JobInfo jobInfo = (JobInfo) obj;
                aa1 aa1VarF = f(jobInfo);
                if (aa1VarF != null && str.equals(aa1VarF.a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size2 = arrayList.size();
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            b(jobScheduler, ((Integer) obj2).intValue());
        }
        vx0 vx0VarQ = this.g.q();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) vx0VarQ.e;
        workDatabase_Impl.b();
        ux0 ux0Var = (ux0) vx0VarQ.h;
        py pyVarA = ux0Var.a();
        pyVarA.r(str, 1);
        try {
            workDatabase_Impl.c();
            try {
                pyVarA.e();
                workDatabase_Impl.p();
            } finally {
                workDatabase_Impl.k();
            }
        } finally {
            ux0Var.m(pyVarA);
        }
    }

    @Override // defpackage.ur0
    public final void c(la1... la1VarArr) {
        int iIntValue;
        ai aiVar = this.h;
        WorkDatabase workDatabase = this.g;
        y20 y20Var = new y20(workDatabase, 0);
        for (la1 la1Var : la1VarArr) {
            workDatabase.c();
            try {
                na1 na1VarU = workDatabase.u();
                String str = la1Var.a;
                la1 la1VarH = na1VarU.h(str);
                String str2 = i;
                if (la1VarH == null) {
                    sb.g().k(str2, "Skipping scheduling " + str + " because it's no longer in the DB");
                    workDatabase.p();
                } else if (la1VarH.b != 1) {
                    sb.g().k(str2, "Skipping scheduling " + str + " because it is no longer enqueued");
                    workDatabase.p();
                } else {
                    aa1 aa1VarB = jc1.B(la1Var);
                    tx0 tx0VarL = workDatabase.q().l(aa1VarB);
                    if (tx0VarL != null) {
                        iIntValue = tx0VarL.c;
                    } else {
                        aiVar.getClass();
                        Object objN = y20Var.a.n(new x20(y20Var, aiVar.i));
                        objN.getClass();
                        iIntValue = ((Number) objN).intValue();
                    }
                    if (tx0VarL == null) {
                        workDatabase.q().m(new tx0(aa1VarB.b, iIntValue, aa1VarB.a));
                    }
                    g(la1Var, iIntValue);
                    workDatabase.p();
                }
            } finally {
                workDatabase.k();
            }
        }
    }

    @Override // defpackage.ur0
    public final boolean e() {
        return true;
    }

    public final void g(la1 la1Var, int i2) {
        int i3;
        int i4;
        List<JobInfo> allPendingJobs;
        String str;
        xx0 xx0Var = this.f;
        xx0Var.getClass();
        vj vjVar = la1Var.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        String str2 = la1Var.a;
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", str2);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", la1Var.t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", la1Var.d());
        JobInfo.Builder builder = new JobInfo.Builder(i2, xx0Var.a);
        boolean z = vjVar.c;
        Set<uj> set = vjVar.i;
        JobInfo.Builder requiresCharging = builder.setRequiresCharging(z);
        boolean z2 = vjVar.d;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z2).setExtras(persistableBundle);
        NetworkRequest networkRequestA = vjVar.a();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 28 || networkRequestA == null) {
            int i6 = vjVar.a;
            if (i5 < 30 || i6 != 6) {
                int iU = gg0.u(i6);
                if (iU == 0) {
                    i3 = 0;
                } else if (iU == 1) {
                    i3 = 1;
                } else if (iU != 2) {
                    i3 = 3;
                    if (iU != 3) {
                        i3 = 4;
                        if (iU != 4 || i5 < 26) {
                            sb.g().c(xx0.d, "API version too low. Cannot convert network type value ".concat(c40.t(i6)));
                            i3 = 1;
                        }
                    }
                } else {
                    i3 = 2;
                }
                extras.setRequiredNetworkType(i3);
            } else {
                extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
            }
        } else {
            extras.getClass();
            extras.setRequiredNetwork(networkRequestA);
        }
        if (!z2) {
            extras.setBackoffCriteria(la1Var.m, la1Var.l == 2 ? 0 : 1);
        }
        long jA = la1Var.a();
        xx0Var.b.getClass();
        long jMax = Math.max(jA - System.currentTimeMillis(), 0L);
        if (i5 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!la1Var.q && xx0Var.c) {
            extras.setImportantWhileForeground(true);
        }
        if (!set.isEmpty()) {
            for (uj ujVar : set) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(ujVar.a, ujVar.b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(vjVar.g);
            extras.setTriggerContentMaxDelay(vjVar.h);
        }
        extras.setPersisted(false);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            extras.setRequiresBatteryNotLow(vjVar.e);
            extras.setRequiresStorageNotLow(vjVar.f);
        }
        boolean z3 = la1Var.k > 0;
        boolean z4 = jMax > 0;
        if (i7 >= 31 && la1Var.q && !z3 && !z4) {
            extras.setExpedited(true);
        }
        if (i7 >= 35 && (str = la1Var.x) != null) {
            extras.setTraceTag(str);
        }
        JobInfo jobInfoBuild = extras.build();
        String str3 = i;
        sb.g().c(str3, "Scheduling work ID " + str2 + "Job ID " + i2);
        try {
            try {
                if (this.e.schedule(jobInfoBuild) == 0) {
                    sb.g().k(str3, "Unable to schedule work ID " + str2);
                    if (la1Var.q) {
                        if (la1Var.r == 1) {
                            i4 = 0;
                            try {
                                la1Var.q = false;
                                sb.g().c(str3, "Scheduling a non-expedited job (work ID " + str2 + ")");
                                g(la1Var, i2);
                            } catch (IllegalStateException e) {
                                e = e;
                                IllegalStateException illegalStateException = e;
                                String str4 = z40.a;
                                Context context = this.d;
                                context.getClass();
                                WorkDatabase workDatabase = this.g;
                                workDatabase.getClass();
                                ai aiVar = this.h;
                                aiVar.getClass();
                                int i8 = Build.VERSION.SDK_INT;
                                int i9 = i8 >= 31 ? 150 : 100;
                                int size = workDatabase.u().f().size();
                                String strX0 = "<faulty JobScheduler failed to getPendingJobs>";
                                if (i8 >= 34) {
                                    JobScheduler jobSchedulerA = z40.a(context);
                                    try {
                                        allPendingJobs = jobSchedulerA.getAllPendingJobs();
                                        allPendingJobs.getClass();
                                    } catch (Throwable th) {
                                        sb.g().f(z40.a, "getAllPendingJobs() is not reliable on this device.", th);
                                        allPendingJobs = null;
                                    }
                                    if (allPendingJobs != null) {
                                        ArrayList arrayListD = d(context, jobSchedulerA);
                                        int size2 = arrayListD != null ? allPendingJobs.size() - arrayListD.size() : i4;
                                        String str5 = size2 == 0 ? null : size2 + " of which are not owned by WorkManager";
                                        Object systemService = context.getSystemService("jobscheduler");
                                        systemService.getClass();
                                        ArrayList arrayListD2 = d(context, (JobScheduler) systemService);
                                        int size3 = arrayListD2 != null ? arrayListD2.size() : i4;
                                        strX0 = ig.x0(o8.S(new String[]{allPendingJobs.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str5, size3 == 0 ? null : size3 + " from WorkManager in the default namespace"}), ",\n", null, 62);
                                    }
                                } else {
                                    ArrayList arrayListD3 = d(context, z40.a(context));
                                    if (arrayListD3 != null) {
                                        strX0 = arrayListD3.size() + " jobs from WorkManager";
                                    }
                                }
                                StringBuilder sb = new StringBuilder("JobScheduler ");
                                sb.append(i9);
                                sb.append(" job limit exceeded.\nIn JobScheduler there are ");
                                sb.append(strX0);
                                sb.append(".\nThere are ");
                                sb.append(size);
                                sb.append(" jobs tracked by WorkManager's database;\nthe Configuration limit is ");
                                String strF = gg0.f(sb, aiVar.k, '.');
                                sb.g().e(str3, strF);
                                throw new IllegalStateException(strF, illegalStateException);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                sb.g().f(str3, "Unable to schedule " + la1Var, th2);
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i4 = 0;
        }
    }
}
