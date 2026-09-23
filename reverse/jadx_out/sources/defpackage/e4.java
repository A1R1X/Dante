package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.kiberportal.lite.DnsSettingsActivity;
import com.kiberportal.lite.LogsActivity;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class e4 extends mx0 implements gz {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e4(Object obj, ok okVar, int i) {
        super(2, okVar);
        this.h = i;
        this.i = obj;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        int i = this.h;
        r21 r21Var = r21.a;
        switch (i) {
            case 0:
                return ((e4) k((ok) obj2, (jl) obj)).m(r21Var);
            case 1:
                ((e4) k((ok) obj2, (ak) obj)).m(r21Var);
                return r21Var;
            case 2:
                ((e4) k((ok) obj2, (jl) obj)).m(r21Var);
                return r21Var;
            default:
                return ((e4) k((ok) obj2, (jl) obj)).m(r21Var);
        }
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        int i = this.h;
        Object obj2 = this.i;
        switch (i) {
            case 0:
                return new e4((Context) obj2, okVar, 0);
            case 1:
                return new e4((la1) obj2, okVar, 1);
            case 2:
                return new e4((DnsSettingsActivity) obj2, okVar, 2);
            default:
                return new e4((LogsActivity) obj2, okVar, 3);
        }
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        List list;
        switch (this.h) {
            case 0:
                z11.R(obj);
                Object obj2 = g4.e;
                Context context = (Context) this.i;
                synchronized (obj2) {
                    try {
                        PackageManager packageManager = context.getPackageManager();
                        g4 g4Var = g4.a;
                        packageManager.getClass();
                        String strA = g4.a(packageManager);
                        if (g4.h.isEmpty() || !a40.a(g4.g, strA)) {
                            ug0 ug0VarG = g4.g(context);
                            if (ug0VarG == null || !a40.a(ug0VarG.d, strA)) {
                                List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(128);
                                installedApplications.getClass();
                                int i = 1;
                                List listH = hs0.H(new fq(hs0.E(new vv(new p8(1, installedApplications), true, new n(i, context)), new n(2, packageManager)), new c4(i), 2));
                                g4.g = strA;
                                g4.h = listH;
                                g4.b(context, strA, listH);
                                list = listH;
                            } else {
                                g4.g = strA;
                                g4.h = (List) ug0VarG.e;
                                list = g4.h;
                            }
                        } else {
                            list = g4.h;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return list;
            case 1:
                z11.R(obj);
                String str = rj.a;
                la1 la1Var = (la1) this.i;
                sb.g().c(str, "Constraints changed for " + la1Var);
                return r21.a;
            case 2:
                r21 r21Var = r21.a;
                z11.R(obj);
                DnsSettingsActivity dnsSettingsActivity = (DnsSettingsActivity) this.i;
                if (!dnsSettingsActivity.isFinishing() && !dnsSettingsActivity.isDestroyed()) {
                    dnsSettingsActivity.C();
                }
                return r21Var;
            default:
                z11.R(obj);
                LogsActivity logsActivity = (LogsActivity) this.i;
                int i2 = LogsActivity.N;
                return logsActivity.s();
        }
    }
}
