package defpackage;

import com.kiberportal.lite.MainActivity;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class n90 implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;

    public /* synthetic */ n90(MainActivity mainActivity, int i) {
        this.d = i;
        this.e = mainActivity;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) throws IOException {
        int i = this.d;
        boolean z = false;
        MainActivity mainActivity = this.e;
        pm0 pm0Var = (pm0) obj;
        switch (i) {
            case 0:
                int i2 = MainActivity.J1;
                pm0Var.getClass();
                tf tfVar = mainActivity.T;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar.Y4(false);
                AtomicBoolean atomicBoolean = rm0.a;
                rm0.c();
                if (pm0Var.c) {
                    tf tfVar2 = mainActivity.T;
                    if (tfVar2 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    tfVar2.O4("proton");
                    z80 z80Var = z80.a;
                    z80.c("Proton: выпуск доведён до конца, профилей " + pm0Var.a.size() + '.');
                } else {
                    z80 z80Var2 = z80.a;
                    z80.c("Proton: продолжить выпуск не удалось — ".concat(pm0Var.b));
                }
                mainActivity.runOnUiThread(new d90(mainActivity, 9));
                return r21.a;
            default:
                int i3 = MainActivity.J1;
                r21 r21Var = r21.a;
                pm0Var.getClass();
                AtomicBoolean atomicBoolean2 = rm0.a;
                if (rm0.g.get()) {
                    tf tfVar3 = mainActivity.T;
                    if (tfVar3 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    tfVar3.Y4(false);
                    rm0.c();
                    hp0 hp0Var = new hp0();
                    if (pm0Var.c) {
                        tf tfVar4 = mainActivity.T;
                        if (tfVar4 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar4.O4("proton");
                        boolean z2 = os0.a;
                        tf tfVar5 = mainActivity.T;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        if (os0.j(mainActivity, tfVar5)) {
                            tf tfVar6 = mainActivity.T;
                            if (tfVar6 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            if (os0.b(mainActivity, tfVar6)) {
                                z = true;
                            }
                        }
                        hp0Var.d = z;
                        z80 z80Var3 = z80.a;
                        z80.c("Главный экран: выпуск Proton закончен, профилей " + pm0Var.a.size() + " — регион записан, переподключение=" + hp0Var.d + '.');
                    } else {
                        z80 z80Var4 = z80.a;
                        z80.c("Главный экран: выпуск Proton не удался — ".concat(pm0Var.b));
                    }
                    mainActivity.runOnUiThread(new ic(mainActivity, pm0Var, hp0Var, 6));
                } else {
                    z80 z80Var5 = z80.a;
                    z80.c("Главный экран: выпуск Proton закончился, но пользователь уже выбрал другой транспорт — итог не применяем.");
                }
                return r21Var;
        }
    }
}
