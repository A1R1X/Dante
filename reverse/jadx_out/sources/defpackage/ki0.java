package defpackage;

import androidx.work.impl.WorkDatabase;
import com.kiberportal.lite.PortalVpnService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import kiberportal.Kiberportal;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class ki0 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ki0(kl0 kl0Var, ArrayList arrayList, String str) {
        this.a = 1;
        this.c = kl0Var;
        this.d = arrayList;
        this.b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        int i = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        String str2 = this.b;
        switch (i) {
            case 0:
                boolean z = PortalVpnService.Y1;
                String strEnsureMasqueConfig = Kiberportal.ensureMasqueConfig(str2, (String) ((c31) obj2).e, (String) ((c31) obj).e, "Киберпортал Android");
                str = strEnsureMasqueConfig != null ? strEnsureMasqueConfig : "";
                if (pw0.s0(str)) {
                    return null;
                }
                return str;
            case 1:
                WorkDatabase workDatabase = ((kl0) obj2).e;
                ((ArrayList) obj).addAll(workDatabase.v().l(str2));
                return workDatabase.u().h(str2);
            case 2:
                String str3 = str2 + ((String) obj2);
                yh yhVar = new yh(4);
                yhVar.g(str3);
                yhVar.d("User-Agent", "Киберпортал");
                lq0 lq0VarD = new xn0((te0) obj, yhVar.b()).d();
                try {
                    if (!lq0VarD.h()) {
                        throw new IllegalStateException(("HTTP " + lq0VarD.g).toString());
                    }
                    oq0 oq0Var = lq0VarD.j;
                    String strL = oq0Var != null ? oq0Var.l() : null;
                    str = strL != null ? strL : "";
                    lq0VarD.close();
                    if (!pw0.s0(str)) {
                        return new ug0(str3, str);
                    }
                    s7.q("пустой ответ");
                    return null;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        nf0.h(lq0VarD, th);
                        throw th2;
                    }
                }
            default:
                String strRegisterWarp = Kiberportal.registerWarp(str2, (String) obj2, (String) obj);
                str = strRegisterWarp != null ? strRegisterWarp : "";
                if (pw0.s0(str)) {
                    return null;
                }
                return str;
        }
    }

    public /* synthetic */ ki0(String str, Serializable serializable, Object obj, int i) {
        this.a = i;
        this.b = str;
        this.c = serializable;
        this.d = obj;
    }
}
