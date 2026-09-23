package defpackage;

import com.kiberportal.lite.WarpConfigsActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class x71 extends mx0 implements gz {
    public final /* synthetic */ int h;
    public final /* synthetic */ WarpConfigsActivity i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x71(WarpConfigsActivity warpConfigsActivity, ok okVar, int i) {
        super(2, okVar);
        this.h = i;
        this.i = warpConfigsActivity;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        int i = this.h;
        r21 r21Var = r21.a;
        jl jlVar = (jl) obj;
        ok okVar = (ok) obj2;
        switch (i) {
        }
        return ((x71) k(okVar, jlVar)).m(r21Var);
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        int i = this.h;
        WarpConfigsActivity warpConfigsActivity = this.i;
        switch (i) {
            case 0:
                return new x71(warpConfigsActivity, okVar, 0);
            default:
                return new x71(warpConfigsActivity, okVar, 1);
        }
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        int i;
        m81 m81Var;
        int i2 = this.h;
        WarpConfigsActivity warpConfigsActivity = this.i;
        switch (i2) {
            case 0:
                z11.R(obj);
                tf tfVar = warpConfigsActivity.B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                List listY1 = tfVar.y1();
                ArrayList arrayList = new ArrayList();
                int i3 = 0;
                for (Object obj2 : listY1) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        jg.g0();
                        throw null;
                    }
                    String str = (String) obj2;
                    Set set = g61.v;
                    g61 g61VarG = v21.g(str);
                    if (g61VarG == null) {
                        m81Var = null;
                    } else {
                        String strConcat = "vless|".concat(g61VarG.c());
                        String str2 = g61VarG.m;
                        if (pw0.s0(str2)) {
                            str2 = "tcp";
                        }
                        Locale locale = Locale.US;
                        locale.getClass();
                        String upperCase = str2.toUpperCase(locale);
                        upperCase.getClass();
                        String strConcat2 = "VLESS-".concat(upperCase);
                        String str3 = g61VarG.b;
                        int i5 = g61VarG.c;
                        String strB = g61VarG.b();
                        m81Var = new m81(strConcat, "vless", strConcat2, str3, i5, pw0.s0(strB) ? "vless" : strB, str, 0L, 0L, i3, 0, null, true, 0, 0, 0.0d, 0L, 0, null, null, 268407296);
                    }
                    if (m81Var != null) {
                        arrayList.add(m81Var);
                    }
                    i3 = i4;
                }
                tf tfVar2 = warpConfigsActivity.B;
                if (tfVar2 == null) {
                    a40.H("clientData");
                    throw null;
                }
                ArrayList arrayListC0 = ig.C0(tf.H1(tfVar2), arrayList);
                if (arrayListC0.isEmpty()) {
                    i = 0;
                } else {
                    int size = arrayListC0.size();
                    int i6 = 0;
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayListC0.get(i7);
                        i7++;
                        m81 m81Var2 = (m81) obj3;
                        if (!m81Var2.n && m81Var2.o && (i6 = i6 + 1) < 0) {
                            jg.f0();
                            throw null;
                        }
                    }
                    i = i6;
                }
                List listB0 = warpConfigsActivity.b0(arrayListC0, false);
                List listB02 = warpConfigsActivity.b0(arrayListC0, true);
                if (!listB02.isEmpty()) {
                    listB02 = ig.G0(listB02, new wk0(16, jg.c0("wireguard", "awg", "masque", "vless")));
                }
                List list = listB02;
                return new w71(arrayListC0, i, listB0, list, WarpConfigsActivity.s(warpConfigsActivity, listB0), WarpConfigsActivity.s(warpConfigsActivity, list));
            default:
                z11.R(obj);
                tf tfVar3 = warpConfigsActivity.B;
                if (tfVar3 != null) {
                    return tfVar3.A1();
                }
                a40.H("clientData");
                throw null;
        }
    }
}
