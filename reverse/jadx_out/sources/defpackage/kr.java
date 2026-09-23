package defpackage;

import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.a;
import com.kiberportal.lite.DnsSettingsActivity;
import com.kiberportal.lite.WarpConfigsActivity;
import go.kiberportal.gojni.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kr extends mx0 implements gz {
    public final /* synthetic */ int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kr(Object obj, Object obj2, ok okVar, int i) {
        super(2, okVar);
        this.h = i;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) throws JSONException, IOException {
        int i = this.h;
        r21 r21Var = r21.a;
        jl jlVar = (jl) obj;
        ok okVar = (ok) obj2;
        switch (i) {
            case 0:
                ((kr) k(okVar, jlVar)).m(r21Var);
                break;
            case 1:
                ((kr) k(okVar, jlVar)).m(r21Var);
                break;
            case 2:
                ((kr) k(okVar, jlVar)).m(r21Var);
                break;
            default:
                ((kr) k(okVar, jlVar)).m(r21Var);
                break;
        }
        return r21Var;
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        int i = this.h;
        Object obj2 = this.j;
        switch (i) {
            case 0:
                return new kr((DnsSettingsActivity) this.i, (vq) obj2, okVar, 0);
            case 1:
                return new kr((DnsSettingsActivity) this.i, (String) obj2, okVar, 1);
            case 2:
                kr krVar = new kr((LifecycleCoroutineScopeImpl) obj2, okVar);
                krVar.i = obj;
                return krVar;
            default:
                return new kr((u71) this.i, (WarpConfigsActivity) obj2, okVar, 3);
        }
    }

    @Override // defpackage.pk
    public final Object m(Object obj) throws JSONException, IOException {
        int i;
        int i2 = this.h;
        r21 r21Var = r21.a;
        Object obj2 = this.j;
        switch (i2) {
            case 0:
                z11.R(obj);
                DnsSettingsActivity dnsSettingsActivity = (DnsSettingsActivity) this.i;
                vq vqVar = (vq) obj2;
                nq nqVar = vqVar.b;
                dnsSettingsActivity.a0 = nqVar;
                dnsSettingsActivity.X = true;
                RadioGroup radioGroup = dnsSettingsActivity.I;
                if (radioGroup == null) {
                    a40.H("rgRouteMode");
                    throw null;
                }
                int iOrdinal = nqVar.ordinal();
                if (iOrdinal == 0) {
                    i = R.id.rb_dns_route_direct;
                } else if (iOrdinal == 1) {
                    i = R.id.rb_dns_route_tunnel;
                } else {
                    if (iOrdinal != 2) {
                        s7.s();
                        return null;
                    }
                    i = R.id.rb_dns_route_fastest;
                }
                radioGroup.check(i);
                Switch r8 = dnsSettingsActivity.C;
                if (r8 == null) {
                    a40.H("swGlobalDns");
                    throw null;
                }
                r8.setChecked(vqVar.c);
                dnsSettingsActivity.X = false;
                uq uqVar = dnsSettingsActivity.G;
                if (uqVar == null) {
                    a40.H("dnsRuleAdapter");
                    throw null;
                }
                List list = vqVar.a;
                ArrayList arrayList = uqVar.g;
                arrayList.clear();
                arrayList.addAll(list);
                uqVar.a.b();
                dnsSettingsActivity.b0 = true;
                return r21Var;
            case 1:
                z11.R(obj);
                DnsSettingsActivity dnsSettingsActivity2 = (DnsSettingsActivity) this.i;
                if (!dnsSettingsActivity2.isFinishing() && !dnsSettingsActivity2.isDestroyed()) {
                    TextView textView = dnsSettingsActivity2.R;
                    if (textView == null) {
                        a40.H("tvSummary");
                        throw null;
                    }
                    textView.setText((String) obj2);
                }
                return r21Var;
            case 2:
                z11.R(obj);
                jl jlVar = (jl) this.i;
                LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl = (LifecycleCoroutineScopeImpl) obj2;
                a aVar = lifecycleCoroutineScopeImpl.d;
                if (aVar.d.compareTo(a60.e) >= 0) {
                    aVar.a(lifecycleCoroutineScopeImpl);
                } else {
                    a40.c(jlVar.b(), null);
                }
                return r21Var;
            default:
                WarpConfigsActivity warpConfigsActivity = (WarpConfigsActivity) obj2;
                z11.R(obj);
                u71 u71Var = (u71) this.i;
                String str = u71Var.d;
                int i3 = u71Var.a;
                if (i3 > 0) {
                    tf tfVar = warpConfigsActivity.B;
                    if (tfVar == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    tfVar.R4(true);
                    warpConfigsActivity.e0(WarpConfigsActivity.x(warpConfigsActivity, true));
                    warpConfigsActivity.X();
                    Toast.makeText(warpConfigsActivity, "Импортировано из архива: " + i3, 0).show();
                } else if (str == null || pw0.s0(str)) {
                    Toast.makeText(warpConfigsActivity, "Подходящих конфигураций не найдено", 0).show();
                } else {
                    Toast.makeText(warpConfigsActivity, str, 1).show();
                }
                return r21Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr(LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl, ok okVar) {
        super(2, okVar);
        this.h = 2;
        this.j = lifecycleCoroutineScopeImpl;
    }
}
