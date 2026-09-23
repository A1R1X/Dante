package defpackage;

import com.kiberportal.lite.SettingsActivity;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qt0 extends mx0 implements gz {
    public final /* synthetic */ int h;
    public final /* synthetic */ SettingsActivity i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qt0(SettingsActivity settingsActivity, ok okVar, int i) {
        super(2, okVar);
        this.h = i;
        this.i = settingsActivity;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        int i = this.h;
        r21 r21Var = r21.a;
        jl jlVar = (jl) obj;
        ok okVar = (ok) obj2;
        switch (i) {
        }
        return ((qt0) k(okVar, jlVar)).m(r21Var);
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        int i = this.h;
        SettingsActivity settingsActivity = this.i;
        switch (i) {
            case 0:
                return new qt0(settingsActivity, okVar, 0);
            default:
                return new qt0(settingsActivity, okVar, 1);
        }
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        switch (this.h) {
            case 0:
                z11.R(obj);
                AtomicBoolean atomicBoolean = q7.a;
                return new ba0(0);
            default:
                z11.R(obj);
                SettingsActivity settingsActivity = this.i;
                tf tfVar = settingsActivity.B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                AtomicBoolean atomicBoolean2 = tf.B;
                List<m81> listD1 = tfVar.D1(null);
                if (settingsActivity.B == null) {
                    a40.H("clientData");
                    throw null;
                }
                if (listD1.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it = listD1.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (tf.Z1((m81) it.next()) && (i = i + 1) < 0) {
                            jg.f0();
                            throw null;
                        }
                    }
                }
                if (listD1.isEmpty()) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    for (m81 m81Var : listD1) {
                        if (m81Var.o && !m81Var.n && (i2 = i2 + 1) < 0) {
                            jg.f0();
                            throw null;
                        }
                    }
                }
                if (!listD1.isEmpty()) {
                    Iterator it2 = listD1.iterator();
                    while (it2.hasNext()) {
                        if (((m81) it2.next()).n && (i3 = i3 + 1) < 0) {
                            jg.f0();
                            throw null;
                        }
                    }
                }
                if (i <= 0 && i2 <= 0 && i3 <= 0) {
                    return "Открыть список встроенных, импортированных и ручных конфигураций";
                }
                StringBuilder sb = new StringBuilder("Встроенных: ");
                sb.append(i);
                if (i2 > 0) {
                    sb.append(" • импортировано: ");
                    sb.append(i2);
                }
                if (i3 > 0) {
                    sb.append(" • вручную: ");
                    sb.append(i3);
                }
                return sb.toString();
        }
    }
}
