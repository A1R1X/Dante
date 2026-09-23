package defpackage;

import android.util.Log;
import android.view.VelocityTracker;
import android.widget.Switch;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.kiberportal.lite.DnsSettingsActivity;
import java.util.ArrayList;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class zq implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ DnsSettingsActivity e;

    public /* synthetic */ zq(DnsSettingsActivity dnsSettingsActivity, int i) {
        this.d = i;
        this.e = dnsSettingsActivity;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        pq pqVar;
        String str;
        int i = this.d;
        r21 r21Var = r21.a;
        DnsSettingsActivity dnsSettingsActivity = this.e;
        switch (i) {
            case 0:
                Integer num = (Integer) obj;
                num.getClass();
                mk mkVar = DnsSettingsActivity.d0;
                dnsSettingsActivity.B(num);
                return r21Var;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                uq uqVar = dnsSettingsActivity.G;
                if (uqVar == null) {
                    a40.H("dnsRuleAdapter");
                    throw null;
                }
                if (uqVar.g.size() <= 1) {
                    Toast.makeText(dnsSettingsActivity, "Нужен хотя бы один узел: пустой список некому опрашивать.", 1).show();
                    return r21Var;
                }
                uq uqVar2 = dnsSettingsActivity.G;
                if (uqVar2 == null) {
                    a40.H("dnsRuleAdapter");
                    throw null;
                }
                ArrayList arrayList = uqVar2.g;
                if (iIntValue < 0 || iIntValue >= arrayList.size()) {
                    pqVar = null;
                } else {
                    pqVar = (pq) arrayList.remove(iIntValue);
                    uqVar2.a.f(iIntValue, 1);
                }
                if (pqVar == null) {
                    return r21Var;
                }
                StringBuilder sb = new StringBuilder("удалено ");
                oq oqVar = pqVar.b;
                oqVar.getClass();
                int iOrdinal = oqVar.ordinal();
                if (iOrdinal == 0) {
                    str = "Обычный";
                } else if (iOrdinal == 1) {
                    str = "DoH";
                } else if (iOrdinal == 2) {
                    str = "DoT";
                } else if (iOrdinal == 3) {
                    str = "DoH/DoT";
                } else {
                    if (iOrdinal != 4) {
                        s7.s();
                        return null;
                    }
                    str = "Оператор";
                }
                sb.append(str);
                sb.append(' ');
                sb.append(pqVar.c);
                dnsSettingsActivity.w(sb.toString());
                return r21Var;
            case 2:
                ep0 ep0Var = (ep0) obj;
                mk mkVar2 = DnsSettingsActivity.d0;
                ep0Var.getClass();
                m40 m40Var = dnsSettingsActivity.H;
                if (m40Var == null) {
                    a40.H("dnsRuleTouchHelper");
                    throw null;
                }
                ir irVar = m40Var.m;
                RecyclerView recyclerView = m40Var.r;
                irVar.getClass();
                WeakHashMap weakHashMap = w41.a;
                if ((ir.c(196611, recyclerView.getLayoutDirection()) & 16711680) == 0) {
                    Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
                } else if (ep0Var.a.getParent() != m40Var.r) {
                    Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
                } else {
                    VelocityTracker velocityTracker = m40Var.t;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                    }
                    m40Var.t = VelocityTracker.obtain();
                    m40Var.i = 0.0f;
                    m40Var.h = 0.0f;
                    m40Var.o(ep0Var, 2);
                }
                return r21Var;
            default:
                e7 e7Var = (e7) obj;
                mk mkVar3 = DnsSettingsActivity.d0;
                e7Var.getClass();
                dnsSettingsActivity.Y = e7Var.a;
                dnsSettingsActivity.Z = e7Var.b;
                dnsSettingsActivity.z();
                dnsSettingsActivity.u();
                Switch r10 = dnsSettingsActivity.J;
                if (r10 == null) {
                    a40.H("swAppOverride");
                    throw null;
                }
                if (!r10.isChecked()) {
                    Toast.makeText(dnsSettingsActivity, "Сначала включите имена для пакета.", 0).show();
                } else if (pw0.s0(dnsSettingsActivity.Y)) {
                    Toast.makeText(dnsSettingsActivity, "Сначала укажите пакет.", 0).show();
                } else {
                    tf tfVar = dnsSettingsActivity.B;
                    if (tfVar == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    int iL1 = tfVar.l1();
                    tf tfVar2 = dnsSettingsActivity.B;
                    if (tfVar2 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    Set<String> setK1 = tfVar2.k1();
                    Set setE = ym.E(dnsSettingsActivity.Y);
                    if (iL1 != 1 || !setK1.equals(setE)) {
                        tf tfVar3 = dnsSettingsActivity.B;
                        if (tfVar3 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tv0 tv0VarN0 = tfVar3.n0();
                        if (tv0VarN0 == null || !tv0VarN0.c.equals(dnsSettingsActivity.Y)) {
                            tf tfVar4 = dnsSettingsActivity.B;
                            if (tfVar4 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            String str2 = dnsSettingsActivity.Y;
                            str2.getClass();
                            tfVar4.b.edit().putInt("dns_exclusive_restore_mode", iL1).putStringSet("dns_exclusive_restore_apps", setK1).putString("dns_exclusive_restore_target", str2).commit();
                        }
                    }
                    tf tfVar5 = dnsSettingsActivity.B;
                    if (tfVar5 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    tfVar5.b5(1);
                    tf tfVar6 = dnsSettingsActivity.B;
                    if (tfVar6 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    tfVar6.a5(setE);
                    dnsSettingsActivity.v();
                    dnsSettingsActivity.C();
                    StringBuilder sb2 = new StringBuilder("Туннель ограничен пакетом: ");
                    String str3 = dnsSettingsActivity.Z;
                    if (pw0.s0(str3)) {
                        str3 = dnsSettingsActivity.Y;
                    }
                    sb2.append(str3);
                    Toast.makeText(dnsSettingsActivity, sb2.toString(), 1).show();
                    dnsSettingsActivity.x();
                }
                return r21Var;
        }
    }
}
