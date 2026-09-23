package defpackage;

import android.content.Context;
import android.widget.TextView;
import com.kiberportal.lite.PortalVpnService;
import com.kiberportal.lite.SettingsActivity;
import com.kiberportal.lite.WarpConfigsActivity;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class k7 implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ k7(Object obj, Object obj2, Object obj3, int i) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) throws JSONException, IOException {
        o7 o7VarL;
        String str;
        String strS;
        switch (this.d) {
            case 0:
                c31 c31Var = (c31) this.e;
                String str2 = (String) this.f;
                Context context = (Context) this.g;
                File file = (File) obj;
                String name = file.getName();
                name.getClass();
                Matcher matcher = ((Pattern) c31Var.e).matcher(name);
                matcher.getClass();
                ra0 ra0Var = !matcher.matches() ? null : new ra0(matcher, name);
                if (ra0Var != null) {
                    String str3 = (String) ig.u0(ra0Var.a(), 1);
                    if (str3 == null) {
                        str3 = "";
                    }
                    String string = pw0.L0(str3).toString();
                    if (!pw0.s0(string) && q7.g(string, str2) > 0 && (o7VarL = q7.l(context, file)) != null && o7VarL.a.equals(context.getPackageName()) && o7VarL.b.equals(string)) {
                        break;
                    }
                }
                break;
            case 1:
                AtomicInteger atomicInteger = (AtomicInteger) this.e;
                AtomicInteger atomicInteger2 = (AtomicInteger) this.f;
                AtomicInteger atomicInteger3 = (AtomicInteger) this.g;
                int iIntValue = ((Integer) obj).intValue();
                boolean z = PortalVpnService.Y1;
                if (iIntValue == 2) {
                    atomicInteger.incrementAndGet();
                } else if (iIntValue != 3) {
                    atomicInteger3.incrementAndGet();
                } else {
                    atomicInteger2.incrementAndGet();
                }
                break;
            case 2:
                PortalVpnService portalVpnService = (PortalVpnService) this.e;
                ip0 ip0Var = (ip0) this.f;
                g71 g71Var = (g71) this.g;
                int iIntValue2 = ((Integer) obj).intValue();
                boolean z2 = PortalVpnService.Y1;
                int i = ip0Var.d;
                if (g71Var == null) {
                    str = "Регистрируем устройство для WARP: " + ym.m(iIntValue2, 0, 100) + '%';
                } else {
                    str = "Получаем полную WARP identity: " + ym.m(iIntValue2, 0, 100) + '%';
                }
                portalVpnService.B(i, str, true);
                break;
            case 3:
                PortalVpnService portalVpnService2 = (PortalVpnService) this.e;
                xj0 xj0Var = (xj0) this.f;
                tf tfVar = (tf) this.g;
                qj0 qj0Var = (qj0) obj;
                boolean z3 = PortalVpnService.Y1;
                qj0Var.getClass();
                break;
            case 4:
                PortalVpnService portalVpnService3 = (PortalVpnService) this.e;
                c31 c31Var2 = (c31) this.f;
                tf tfVar2 = (tf) this.g;
                boolean z4 = PortalVpnService.Y1;
                ((qj0) obj).getClass();
                xj0 xj0Var2 = (xj0) c31Var2.e;
                break;
            case 5:
                SettingsActivity settingsActivity = (SettingsActivity) this.e;
                TextView textView = (TextView) this.f;
                TextView textView2 = (TextView) this.g;
                pm0 pm0Var = (pm0) obj;
                int i2 = SettingsActivity.N0;
                pm0Var.getClass();
                String str4 = pm0Var.b;
                settingsActivity.w0 = str4;
                z80 z80Var = z80.a;
                if (pm0Var.c) {
                    strS = gg0.s("Proton: обновление закончено — ", str4, ". Новый порядок применится на ближайшем подключении.");
                } else {
                    strS = "Proton: обновление не удалось — " + str4 + '.';
                }
                z80.c(strS);
                settingsActivity.runOnUiThread(new k90(settingsActivity, textView, textView2, pm0Var, 5));
                break;
            default:
                ArrayList arrayList = (ArrayList) this.e;
                k70 k70Var = (k70) this.f;
                k61 k61Var = (k61) this.g;
                g61 g61Var = (g61) obj;
                g61Var.getClass();
                arrayList.add(g61Var);
                if (k70Var != null && arrayList.size() % 25 == 0) {
                    int size = arrayList.size();
                    long j = k61Var.g;
                    WarpConfigsActivity warpConfigsActivity = (WarpConfigsActivity) k70Var.b;
                    pa1 pa1Var = (pa1) k70Var.c;
                    List list = WarpConfigsActivity.c0;
                    warpConfigsActivity.runOnUiThread(new q71(pa1Var, size, j));
                }
                break;
        }
        return r21.a;
    }
}
