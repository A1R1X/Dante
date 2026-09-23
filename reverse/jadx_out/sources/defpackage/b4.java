package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.widget.ImageView;
import android.widget.TextView;
import com.kiberportal.lite.DirectFlowActivity;
import com.kiberportal.lite.SettingsActivity;
import com.kiberportal.lite.WarpConfigsActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class b4 extends mx0 implements gz {
    public final /* synthetic */ int h;
    public int i;
    public Object j;
    public Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(SettingsActivity settingsActivity, int i, TextView textView, String str, ok okVar) {
        super(2, okVar);
        this.h = 5;
        this.j = settingsActivity;
        this.i = i;
        this.k = textView;
        this.l = str;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) throws Throwable {
        int i = this.h;
        r21 r21Var = r21.a;
        switch (i) {
            case 0:
                return ((b4) k((ok) obj2, (jl) obj)).m(r21Var);
            case 1:
                return ((b4) k((ok) obj2, (jl) obj)).m(r21Var);
            case 2:
                return ((b4) k((ok) obj2, (jl) obj)).m(r21Var);
            case 3:
                return ((b4) k((ok) obj2, (jl) obj)).m(r21Var);
            case 4:
                return ((b4) k((ok) obj2, (ml0) obj)).m(r21Var);
            case 5:
                ((b4) k((ok) obj2, (jl) obj)).m(r21Var);
                return r21Var;
            case 6:
                return ((b4) k((ok) obj2, (jl) obj)).m(r21Var);
            case 7:
                return ((b4) k((ok) obj2, (jl) obj)).m(r21Var);
            default:
                return ((b4) k((ok) obj2, (jl) obj)).m(r21Var);
        }
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        int i = this.h;
        Object obj2 = this.l;
        switch (i) {
            case 0:
                return new b4((Context) this.j, (e7) this.k, (ImageView) obj2, okVar, 0);
            case 1:
                b4 b4Var = new b4((aw) this.k, (kd) obj2, okVar, 1);
                b4Var.j = obj;
                return b4Var;
            case 2:
                return new b4((DirectFlowActivity) obj2, okVar);
            case 3:
                b4 b4Var2 = new b4((gz) this.k, (bc) obj2, okVar, 3);
                b4Var2.j = obj;
                return b4Var2;
            case 4:
                b4 b4Var3 = new b4((vj) this.k, (pd0) obj2, okVar, 4);
                b4Var3.j = obj;
                return b4Var3;
            case 5:
                return new b4((SettingsActivity) this.j, this.i, (TextView) this.k, (String) obj2, okVar);
            case 6:
                b4 b4Var4 = new b4((WarpConfigsActivity) this.k, (Uri) obj2, okVar, 6);
                b4Var4.j = obj;
                return b4Var4;
            case 7:
                return new b4((s00) this.j, (la1) this.k, (df0) obj2, okVar, 7);
            default:
                return new b4((eb1) this.j, (r70) this.k, (z91) obj2, okVar, 8);
        }
    }

    @Override // defpackage.pk
    public final Object m(Object obj) throws Throwable {
        Drawable applicationIcon;
        Drawable.ConstantState constantState;
        DirectFlowActivity directFlowActivity;
        DirectFlowActivity directFlowActivity2;
        i30 i30Var;
        NetworkCapabilities networkCapabilities;
        Object rq0Var;
        int i = 2;
        int i2 = 3;
        int i3 = 0;
        int i4 = 1;
        ok okVar = null;
        switch (this.h) {
            case 0:
                e7 e7Var = (e7) this.k;
                String str = e7Var.a;
                kl klVar = kl.d;
                int i5 = this.i;
                if (i5 == 0) {
                    z11.R(obj);
                    try {
                        applicationIcon = ((Context) this.j).getPackageManager().getApplicationIcon(str);
                    } catch (Exception unused) {
                        applicationIcon = null;
                    }
                    if (applicationIcon != null && (constantState = applicationIcon.getConstantState()) != null) {
                        g4.f.put(str, constantState);
                    }
                    pn pnVar = xp.a;
                    m00 m00Var = y90.a;
                    a4 a4Var = new a4((ImageView) this.l, e7Var, applicationIcon, null);
                    this.i = 1;
                    if (c.U(m00Var, a4Var, this) == klVar) {
                        return klVar;
                    }
                } else {
                    if (i5 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                return r21.a;
            case 1:
                r21 r21Var = r21.a;
                kl klVar2 = kl.d;
                int i6 = this.i;
                if (i6 == 0) {
                    z11.R(obj);
                    jl jlVar = (jl) this.j;
                    aw awVar = (aw) this.k;
                    kd kdVar = (kd) this.l;
                    bl blVar = kdVar.a;
                    int i7 = kdVar.b;
                    if (i7 == -3) {
                        i7 = -2;
                    }
                    int i8 = kdVar.c;
                    gz p9Var = new p9(kdVar, okVar, i4);
                    lb lbVarA = ym.a(i7, i8, 4);
                    bl blVarK = sn0.k(jlVar.b(), blVar, true);
                    pn pnVar2 = xp.a;
                    if (blVarK != pnVar2 && blVarK.l(vs.d) == null) {
                        blVarK = blVarK.j(pnVar2);
                    }
                    ml0 ml0Var = new ml0(blVarK, lbVarA);
                    ml0Var.U(3, ml0Var, p9Var);
                    this.i = 1;
                    Object objK = nf0.k(awVar, ml0Var, true, this);
                    if (objK != klVar2) {
                        objK = r21Var;
                    }
                    if (objK == klVar2) {
                        return klVar2;
                    }
                } else {
                    if (i6 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                return r21Var;
            case 2:
                DirectFlowActivity directFlowActivity3 = (DirectFlowActivity) this.l;
                kl klVar3 = kl.d;
                int i9 = this.i;
                if (i9 == 0) {
                    z11.R(obj);
                    g4 g4Var = g4.a;
                    LinkedHashSet linkedHashSet = directFlowActivity3.J;
                    this.j = directFlowActivity3;
                    this.k = directFlowActivity3;
                    this.i = 1;
                    obj = g4Var.d(directFlowActivity3, linkedHashSet, this);
                    if (obj == klVar3) {
                        return klVar3;
                    }
                    directFlowActivity = directFlowActivity3;
                    directFlowActivity2 = directFlowActivity;
                } else {
                    if (i9 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    directFlowActivity2 = (DirectFlowActivity) this.k;
                    directFlowActivity = (DirectFlowActivity) this.j;
                    z11.R(obj);
                }
                List list = (List) obj;
                int i10 = DirectFlowActivity.Q;
                directFlowActivity2.t(list);
                directFlowActivity.I = list;
                DirectFlowActivity.w(directFlowActivity3);
                directFlowActivity3.x();
                return r21.a;
            case 3:
                bc bcVar = (bc) this.l;
                kl klVar4 = kl.d;
                int i11 = this.i;
                try {
                    if (i11 == 0) {
                        z11.R(obj);
                        jl jlVar2 = (jl) this.j;
                        gz gzVar = (gz) this.k;
                        this.i = 1;
                        obj = gzVar.g(jlVar2, this);
                        if (obj == klVar4) {
                            return klVar4;
                        }
                    } else {
                        if (i11 != 1) {
                            s7.q("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z11.R(obj);
                    }
                    bcVar.a(obj);
                } catch (CancellationException unused2) {
                    bcVar.d = true;
                    ec ecVar = bcVar.b;
                    if (ecVar != null && ecVar.e.cancel(true)) {
                        bcVar.a = null;
                        bcVar.b = null;
                        bcVar.c = null;
                    }
                } catch (Throwable th) {
                    bcVar.b(th);
                }
                return r21.a;
            case 4:
                kl klVar5 = kl.d;
                int i12 = this.i;
                if (i12 == 0) {
                    z11.R(obj);
                    ml0 ml0Var2 = (ml0) this.j;
                    NetworkRequest networkRequestA = ((vj) this.k).a();
                    if (networkRequestA == null) {
                        ml0Var2.getClass();
                        ml0Var2.g.j(null, false);
                        return r21.a;
                    }
                    l00 l00Var = new l00(c.C(ml0Var2, null, 0, new p9((pd0) this.l, ml0Var2, okVar, i2), 3), i4, ml0Var2);
                    if (Build.VERSION.SDK_INT >= 30) {
                        tu0 tu0Var = tu0.a;
                        ConnectivityManager connectivityManager = ((pd0) this.l).a;
                        tu0Var.getClass();
                        synchronized (tu0.b) {
                            try {
                                LinkedHashMap linkedHashMap = tu0.c;
                                boolean zIsEmpty = linkedHashMap.isEmpty();
                                linkedHashMap.put(l00Var, networkRequestA);
                                if (zIsEmpty) {
                                    sb.g().c(v91.a, "NetworkRequestConstraintController register shared callback");
                                    connectivityManager.registerDefaultNetworkCallback(tu0Var);
                                }
                                sb.g().c(v91.a, "NetworkRequestConstraintController send initial capabilities");
                                if (tu0.e) {
                                    networkCapabilities = tu0.d;
                                } else {
                                    networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                                    tu0.d = networkCapabilities;
                                    tu0.e = true;
                                }
                                l00Var.h(networkRequestA.canBeSatisfiedBy(networkCapabilities) ? yj.a : new zj(7));
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        i30Var = new i30(l00Var, connectivityManager, tu0Var, i);
                    } else {
                        int i13 = j30.c;
                        ConnectivityManager connectivityManager2 = ((pd0) this.l).a;
                        j30 j30Var = new j30(l00Var);
                        hp0 hp0Var = new hp0();
                        try {
                            sb.g().c(v91.a, "NetworkRequestConstraintController register callback");
                            connectivityManager2.registerNetworkCallback(networkRequestA, j30Var);
                            hp0Var.d = true;
                        } catch (RuntimeException e) {
                            if (!xw0.c0(e.getClass().getName(), "TooManyRequestsException", false)) {
                                throw e;
                            }
                            sb.g().d(v91.a, "NetworkRequestConstraintController couldn't register callback", e);
                            l00Var.h(new zj(7));
                        }
                        i30Var = new i30(hp0Var, connectivityManager2, j30Var, i3);
                    }
                    o00 o00Var = new o00(1, i30Var);
                    this.i = 1;
                    if (z30.c(ml0Var2, o00Var, this) == klVar5) {
                        return klVar5;
                    }
                } else {
                    if (i12 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                return r21.a;
            case 5:
                r21 r21Var2 = r21.a;
                TextView textView = (TextView) this.k;
                z11.R(obj);
                SettingsActivity settingsActivity = (SettingsActivity) this.j;
                if (!settingsActivity.isFinishing() && !settingsActivity.isDestroyed()) {
                    textView.setVisibility(0);
                    textView.setText((String) this.l);
                }
                return r21Var2;
            case 6:
                WarpConfigsActivity warpConfigsActivity = (WarpConfigsActivity) this.k;
                kl klVar6 = kl.d;
                int i14 = this.i;
                if (i14 == 0) {
                    z11.R(obj);
                    int i15 = 22;
                    try {
                        List listT = WarpConfigsActivity.t(warpConfigsActivity, (Uri) this.l);
                        Iterator it = listT.iterator();
                        int i16 = 0;
                        String str2 = null;
                        while (it.hasNext()) {
                            u71 u71VarA = warpConfigsActivity.A(((t71) it.next()).b);
                            i16 += u71VarA.a;
                            if (str2 == null || pw0.s0(str2)) {
                                str2 = u71VarA.d;
                            }
                        }
                        if (str2 == null) {
                            str2 = listT.isEmpty() ? "Подходящих файлов конфигураций в архиве не найдено" : null;
                        }
                        rq0Var = new u71(i16, i15, str2);
                    } catch (Throwable th3) {
                        rq0Var = new rq0(th3);
                    }
                    Throwable thA = sq0.a(rq0Var);
                    if (thA != null) {
                        StringBuilder sb = new StringBuilder("Не удалось прочитать архив: ");
                        String message = thA.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        if (pw0.s0(message)) {
                            message = "неподдерживаемый или повреждённый файл";
                        }
                        sb.append(message);
                        rq0Var = new u71(i3, i15, sb.toString());
                    }
                    pn pnVar3 = xp.a;
                    m00 m00Var2 = y90.a;
                    kr krVar = new kr((u71) rq0Var, warpConfigsActivity, okVar, i2);
                    this.j = null;
                    this.i = 1;
                    if (c.U(m00Var2, krVar, this) == klVar6) {
                        return klVar6;
                    }
                } else {
                    if (i14 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                return r21.a;
            case 7:
                la1 la1Var = (la1) this.k;
                kl klVar7 = kl.d;
                int i17 = this.i;
                if (i17 == 0) {
                    z11.R(obj);
                    dq dqVarD = ((s00) this.j).d(la1Var);
                    jw jwVar = new jw((df0) this.l, i4, la1Var);
                    this.i = 1;
                    if (dqVarD.a(jwVar, this) == klVar7) {
                        return klVar7;
                    }
                } else {
                    if (i17 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                return r21.a;
            default:
                r70 r70Var = (r70) this.k;
                eb1 eb1Var = (eb1) this.j;
                la1 la1Var2 = eb1Var.a;
                Object obj2 = kl.d;
                int i18 = this.i;
                if (i18 == 0) {
                    z11.R(obj);
                    Context context = eb1Var.b;
                    z91 z91Var = (z91) this.l;
                    vx0 vx0Var = eb1Var.d;
                    this.i = 1;
                    String str3 = y91.a;
                    Object obj3 = r21.a;
                    if (la1Var2.q && Build.VERSION.SDK_INT < 31) {
                        da1 da1Var = (da1) vx0Var.h;
                        da1Var.getClass();
                        Object objU = c.U(ym.p(da1Var), new kj(r70Var, la1Var2, z91Var, context, null, 5), this);
                        if (objU == obj2) {
                            obj3 = objU;
                        }
                    }
                    if (obj3 != obj2) {
                    }
                    return obj2;
                }
                if (i18 != 1) {
                    if (i18 == 2) {
                        z11.R(obj);
                        return obj;
                    }
                    s7.q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z11.R(obj);
                String str4 = fb1.a;
                sb.g().c(str4, "Starting work for " + la1Var2.c);
                ec ecVarB = r70Var.b();
                this.i = 2;
                Object objA = fb1.a(ecVarB, r70Var, this);
                if (objA != obj2) {
                    return objA;
                }
                return obj2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(DirectFlowActivity directFlowActivity, ok okVar) {
        super(2, okVar);
        this.h = 2;
        this.l = directFlowActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b4(Object obj, Object obj2, ok okVar, int i) {
        super(2, okVar);
        this.h = i;
        this.k = obj;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b4(Object obj, Object obj2, Object obj3, ok okVar, int i) {
        super(2, okVar);
        this.h = i;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }
}
