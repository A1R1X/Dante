package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import com.kiberportal.lite.DirectFlowActivity;
import com.kiberportal.lite.DomainBypassActivity;
import com.kiberportal.lite.SniMaskSettingsActivity;
import com.kiberportal.lite.WarpConfigsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class op implements TextWatcher {
    public final /* synthetic */ int d;
    public final /* synthetic */ j4 e;

    public /* synthetic */ op(j4 j4Var, int i) {
        this.d = i;
        this.e = j4Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String string;
        String str;
        int i = this.d;
        j4 j4Var = this.e;
        switch (i) {
            case 0:
                DirectFlowActivity directFlowActivity = (DirectFlowActivity) j4Var;
                string = editable != null ? editable.toString() : null;
                str = string != null ? string : "";
                int i2 = DirectFlowActivity.Q;
                directFlowActivity.v(str);
                return;
            case 1:
                DomainBypassActivity domainBypassActivity = (DomainBypassActivity) j4Var;
                if (domainBypassActivity.I) {
                    return;
                }
                domainBypassActivity.z();
                domainBypassActivity.y(1800L);
                return;
            case 2:
                SniMaskSettingsActivity sniMaskSettingsActivity = (SniMaskSettingsActivity) j4Var;
                tf tfVar = sniMaskSettingsActivity.B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                string = editable != null ? editable.toString() : null;
                tfVar.b.edit().putString("sni_mask_custom_list", pw0.L0(string != null ? string : "").toString()).commit();
                sniMaskSettingsActivity.t();
                return;
            default:
                WarpConfigsActivity warpConfigsActivity = (WarpConfigsActivity) j4Var;
                string = editable != null ? editable.toString() : null;
                str = string != null ? string : "";
                if (str.equals(warpConfigsActivity.U)) {
                    return;
                }
                warpConfigsActivity.U = str;
                warpConfigsActivity.T();
                return;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.d;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.d;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }
}
