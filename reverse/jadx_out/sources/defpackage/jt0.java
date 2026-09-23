package defpackage;

import android.widget.TextView;
import com.kiberportal.lite.SettingsActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class jt0 extends mx0 implements gz {
    public final /* synthetic */ int h;
    public int i;
    public final /* synthetic */ SettingsActivity j;
    public final /* synthetic */ TextView k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt0(TextView textView, SettingsActivity settingsActivity, ok okVar) {
        super(2, okVar);
        this.h = 2;
        this.k = textView;
        this.j = settingsActivity;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        int i = this.h;
        r21 r21Var = r21.a;
        jl jlVar = (jl) obj;
        ok okVar = (ok) obj2;
        switch (i) {
        }
        return ((jt0) k(okVar, jlVar)).m(r21Var);
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        int i = this.h;
        SettingsActivity settingsActivity = this.j;
        TextView textView = this.k;
        switch (i) {
            case 0:
                return new jt0(settingsActivity, textView, okVar, 0);
            case 1:
                return new jt0(settingsActivity, textView, okVar, 1);
            default:
                return new jt0(textView, settingsActivity, okVar);
        }
    }

    @Override // defpackage.pk
    public final Object m(Object obj) throws Throwable {
        String strL;
        int i = this.h;
        r21 r21Var = r21.a;
        kl klVar = kl.d;
        int i2 = 1;
        ok okVar = null;
        switch (i) {
            case 0:
                int i3 = this.i;
                if (i3 != 0) {
                    if (i3 == 1) {
                        z11.R(obj);
                        return r21Var;
                    }
                    s7.q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z11.R(obj);
                List list = p01.a;
                SettingsActivity settingsActivity = this.j;
                boolean zF = p01.f(settingsActivity, "выбор TOR в настройках");
                int size = z11.E(settingsActivity).a.size();
                pn pnVar = xp.a;
                m00 m00Var = y90.a;
                it0 it0Var = new it0(settingsActivity, size, this.k, zF, null);
                this.i = 1;
                return c.U(m00Var, it0Var, this) == klVar ? klVar : r21Var;
            case 1:
                int i4 = this.i;
                if (i4 != 0) {
                    if (i4 == 1) {
                        z11.R(obj);
                        return r21Var;
                    }
                    s7.q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z11.R(obj);
                boolean z = p01.d.get();
                SettingsActivity settingsActivity2 = this.j;
                if (z) {
                    strL = "TOR: обновляем список мостов…";
                } else {
                    q01 q01VarE = z11.E(settingsActivity2);
                    String str = q01VarE.d;
                    List list2 = q01VarE.a;
                    if (list2.isEmpty()) {
                        strL = !pw0.s0(str) ? "TOR: мостов пока нет — ".concat(str) : "TOR: мосты ещё не загружались";
                    } else {
                        List<String> listC0 = jg.c0("obfs4", "webtunnel", "snowflake", "vanilla");
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : listC0) {
                            str2.getClass();
                            int i5 = 0;
                            if (!list2.isEmpty()) {
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    if (((m01) it.next()).a.equals(str2) && (i5 = i5 + 1) < 0) {
                                        jg.f0();
                                        throw null;
                                    }
                                }
                            }
                            Integer numValueOf = Integer.valueOf(i5);
                            if (i5 <= 0) {
                                numValueOf = null;
                            }
                            String str3 = numValueOf != null ? str2 + ' ' + numValueOf.intValue() : null;
                            if (str3 != null) {
                                arrayList.add(str3);
                            }
                        }
                        StringBuilder sb = new StringBuilder("TOR: живых мостов ");
                        sb.append(list2.size());
                        sb.append(" (");
                        strL = c40.l(sb, ig.x0(arrayList, ", ", null, 62), ')');
                    }
                }
                String str4 = strL;
                List list3 = p01.a;
                int size2 = z11.E(settingsActivity2).a.size();
                pn pnVar2 = xp.a;
                m00 m00Var2 = y90.a;
                b4 b4Var = new b4(settingsActivity2, size2, this.k, str4, (ok) null);
                this.i = 1;
                return c.U(m00Var2, b4Var, this) == klVar ? klVar : r21Var;
            default:
                int i6 = this.i;
                if (i6 == 0) {
                    z11.R(obj);
                    fn fnVar = xp.b;
                    qt0 qt0Var = new qt0(this.j, okVar, i2);
                    this.i = 1;
                    obj = c.U(fnVar, qt0Var, this);
                    if (obj == klVar) {
                        return klVar;
                    }
                } else {
                    if (i6 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                this.k.setText((String) obj);
                return r21Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jt0(SettingsActivity settingsActivity, TextView textView, ok okVar, int i) {
        super(2, okVar);
        this.h = i;
        this.j = settingsActivity;
        this.k = textView;
    }
}
