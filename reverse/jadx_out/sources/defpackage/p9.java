package defpackage;

import androidx.appcompat.widget.SwitchCompat;
import com.kiberportal.lite.SettingsActivity;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class p9 extends mx0 implements gz {
    public final /* synthetic */ int h;
    public int i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p9(Object obj, Object obj2, ok okVar, int i) {
        super(2, okVar);
        this.h = i;
        this.j = obj;
        this.k = obj2;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        int i = this.h;
        r21 r21Var = r21.a;
        switch (i) {
            case 0:
                return ((p9) k((ok) obj2, (ml0) obj)).m(r21Var);
            case 1:
                return ((p9) k((ok) obj2, (ml0) obj)).m(r21Var);
            case 2:
                return ((p9) k((ok) obj2, (aw) obj)).m(r21Var);
            case 3:
                return ((p9) k((ok) obj2, (jl) obj)).m(r21Var);
            case 4:
                return ((p9) k((ok) obj2, (jl) obj)).m(r21Var);
            case 5:
                return ((p9) k((ok) obj2, (jl) obj)).m(r21Var);
            case 6:
                return ((p9) k((ok) obj2, (jl) obj)).m(r21Var);
            case 7:
                return ((p9) k((ok) obj2, (jl) obj)).m(r21Var);
            default:
                return ((p9) k((ok) obj2, obj)).m(r21Var);
        }
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        int i = this.h;
        Object obj2 = this.k;
        switch (i) {
            case 0:
                p9 p9Var = new p9((q9) obj2, okVar, 0);
                p9Var.j = obj;
                return p9Var;
            case 1:
                p9 p9Var2 = new p9((kd) obj2, okVar, 1);
                p9Var2.j = obj;
                return p9Var2;
            case 2:
                p9 p9Var3 = new p9((ld) obj2, okVar, 2);
                p9Var3.j = obj;
                return p9Var3;
            case 3:
                return new p9((pd0) this.j, (ml0) obj2, okVar, 3);
            case 4:
                return new p9((SettingsActivity) obj2, okVar, 4);
            case 5:
                return new p9((SettingsActivity) this.j, (List) obj2, okVar, 5);
            case 6:
                p9 p9Var4 = new p9((SettingsActivity) obj2, okVar, 6);
                p9Var4.j = obj;
                return p9Var4;
            case 7:
                return new p9((SettingsActivity) this.j, (SwitchCompat) obj2, okVar, 7);
            default:
                p9 p9Var5 = new p9((aw) obj2, okVar, 8);
                p9Var5.j = obj;
                return p9Var5;
        }
    }

    @Override // defpackage.pk
    public final Object m(Object obj) throws Throwable {
        SettingsActivity settingsActivity;
        Object rq0Var;
        Object rq0Var2;
        boolean z = false;
        z = false;
        int i = 1;
        ok okVar = null;
        switch (this.h) {
            case 0:
                kl klVar = kl.d;
                int i2 = this.i;
                if (i2 == 0) {
                    z11.R(obj);
                    ml0 ml0Var = (ml0) this.j;
                    q9 q9Var = (q9) this.k;
                    o9 o9Var = new o9(q9Var, ml0Var);
                    gj gjVar = q9Var.a;
                    gjVar.getClass();
                    synchronized (gjVar.c) {
                        try {
                            if (gjVar.d.add(o9Var)) {
                                if (gjVar.d.size() == 1) {
                                    gjVar.e = gjVar.a();
                                    sb.g().c(hj.a, gjVar.getClass().getSimpleName() + ": initial state = " + gjVar.e);
                                    gjVar.c();
                                }
                                Object zjVar = q9Var.e(gjVar.e) ? new zj(q9Var.d()) : yj.a;
                                ml0Var.getClass();
                                ml0Var.g(zjVar);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    n9 n9Var = new n9((q9) this.k, z ? 1 : 0, o9Var);
                    this.i = 1;
                    if (z30.c(ml0Var, n9Var, this) == klVar) {
                        return klVar;
                    }
                } else {
                    if (i2 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                return r21.a;
            case 1:
                kl klVar2 = kl.d;
                int i3 = this.i;
                if (i3 == 0) {
                    z11.R(obj);
                    ml0 ml0Var2 = (ml0) this.j;
                    kd kdVar = (kd) this.k;
                    this.i = 1;
                    if (kdVar.b(ml0Var2, this) == klVar2) {
                        return klVar2;
                    }
                } else {
                    if (i3 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                return r21.a;
            case 2:
                r21 r21Var = r21.a;
                kl klVar3 = kl.d;
                int i4 = this.i;
                if (i4 == 0) {
                    z11.R(obj);
                    aw awVar = (aw) this.j;
                    ld ldVar = (ld) this.k;
                    this.i = 1;
                    Object objA = ldVar.d.a(awVar, this);
                    if (objA != klVar3) {
                        objA = r21Var;
                    }
                    if (objA == klVar3) {
                        return klVar3;
                    }
                } else {
                    if (i4 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                return r21Var;
            case 3:
                kl klVar4 = kl.d;
                int i5 = this.i;
                if (i5 == 0) {
                    z11.R(obj);
                    this.i = 1;
                    if (nf0.j(1000L, this) == klVar4) {
                        return klVar4;
                    }
                } else {
                    if (i5 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                sb.g().c(v91.a, "NetworkRequestConstraintController didn't receive neither onCapabilitiesChanged/onLost callback, sending `ConstraintsNotMet` after 1000 ms");
                ((ml0) this.k).g(new zj(7));
                return r21.a;
            case 4:
                SettingsActivity settingsActivity2 = (SettingsActivity) this.k;
                kl klVar5 = kl.d;
                int i6 = this.i;
                if (i6 == 0) {
                    z11.R(obj);
                    tf tfVar = settingsActivity2.B;
                    if (tfVar == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    Set setK1 = tfVar.k1();
                    g4 g4Var = g4.a;
                    this.i = 1;
                    obj = g4Var.d(settingsActivity2, setK1, this);
                    if (obj != klVar5) {
                    }
                    return klVar5;
                }
                if (i6 != 1) {
                    if (i6 != 2) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    settingsActivity = (SettingsActivity) this.j;
                    z11.R(obj);
                    settingsActivity.V = (List) obj;
                    SettingsActivity.Q(settingsActivity2);
                    return r21.a;
                }
                z11.R(obj);
                fn fnVar = xp.b;
                kt0 kt0Var = new kt0(settingsActivity2, (List) obj, okVar, z ? 1 : 0);
                this.j = settingsActivity2;
                this.i = 2;
                obj = c.U(fnVar, kt0Var, this);
                if (obj != klVar5) {
                    settingsActivity = settingsActivity2;
                    settingsActivity.V = (List) obj;
                    SettingsActivity.Q(settingsActivity2);
                    return r21.a;
                }
                return klVar5;
            case 5:
                r21 r21Var2 = r21.a;
                SettingsActivity settingsActivity3 = (SettingsActivity) this.j;
                kl klVar6 = kl.d;
                int i7 = this.i;
                if (i7 == 0) {
                    z11.R(obj);
                    fn fnVar2 = xp.b;
                    kt0 kt0Var2 = new kt0(settingsActivity3, (List) this.k, okVar, i);
                    this.i = 1;
                    obj = c.U(fnVar2, kt0Var2, this);
                    if (obj == klVar6) {
                        return klVar6;
                    }
                } else {
                    if (i7 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                List list = (List) obj;
                if (!settingsActivity3.isFinishing() && !settingsActivity3.isDestroyed()) {
                    settingsActivity3.V = list;
                    SettingsActivity.Q(settingsActivity3);
                }
                return r21Var2;
            case 6:
                SettingsActivity settingsActivity4 = (SettingsActivity) this.k;
                kl klVar7 = kl.d;
                int i8 = this.i;
                if (i8 == 0) {
                    z11.R(obj);
                    try {
                        f81 f81VarC = new g81(settingsActivity4, 0).C();
                        if (f81VarC.a != null && !f81VarC.b.isEmpty()) {
                            z = true;
                        }
                        rq0Var = Boolean.valueOf(z);
                    } catch (Throwable th2) {
                        rq0Var = new rq0(th2);
                    }
                    Boolean bool = Boolean.FALSE;
                    boolean z2 = rq0Var instanceof rq0;
                    Object obj2 = rq0Var;
                    if (z2) {
                        obj2 = bool;
                    }
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    try {
                        vm0 vm0Var = new vm0(settingsActivity4);
                        rq0Var2 = Boolean.valueOf(!vm0Var.f(vm0Var.b).isEmpty());
                    } catch (Throwable th3) {
                        rq0Var2 = new rq0(th3);
                    }
                    Boolean bool2 = Boolean.FALSE;
                    boolean z3 = rq0Var2 instanceof rq0;
                    Object obj3 = rq0Var2;
                    if (z3) {
                        obj3 = bool2;
                    }
                    boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                    pn pnVar = xp.a;
                    m00 m00Var = y90.a;
                    ot0 ot0Var = new ot0(settingsActivity4, zBooleanValue, zBooleanValue2, null);
                    this.j = null;
                    this.i = 1;
                    if (c.U(m00Var, ot0Var, this) == klVar7) {
                        return klVar7;
                    }
                } else {
                    if (i8 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                return r21.a;
            case 7:
                SettingsActivity settingsActivity5 = (SettingsActivity) this.j;
                kl klVar8 = kl.d;
                int i9 = this.i;
                if (i9 == 0) {
                    z11.R(obj);
                    tf tfVar2 = settingsActivity5.B;
                    if (tfVar2 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    boolean zX1 = tfVar2.X1();
                    pn pnVar2 = xp.a;
                    m00 m00Var2 = y90.a;
                    ut0 ut0Var = new ut0(settingsActivity5, (SwitchCompat) this.k, zX1, null);
                    this.i = 1;
                    if (c.U(m00Var2, ut0Var, this) == klVar8) {
                        return klVar8;
                    }
                } else {
                    if (i9 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                return r21.a;
            default:
                kl klVar9 = kl.d;
                int i10 = this.i;
                if (i10 == 0) {
                    z11.R(obj);
                    Object obj4 = this.j;
                    aw awVar2 = (aw) this.k;
                    this.i = 1;
                    if (awVar2.i(obj4, this) == klVar9) {
                        return klVar9;
                    }
                } else {
                    if (i10 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                return r21.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p9(Object obj, ok okVar, int i) {
        super(2, okVar);
        this.h = i;
        this.k = obj;
    }
}
