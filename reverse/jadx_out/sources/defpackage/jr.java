package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import com.kiberportal.lite.DnsSettingsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class jr implements TextWatcher {
    public final /* synthetic */ int d;
    public final /* synthetic */ DnsSettingsActivity e;

    public /* synthetic */ jr(DnsSettingsActivity dnsSettingsActivity, int i) {
        this.d = i;
        this.e = dnsSettingsActivity;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.d) {
            case 0:
                break;
            default:
                DnsSettingsActivity dnsSettingsActivity = this.e;
                if (!dnsSettingsActivity.X) {
                    dnsSettingsActivity.v();
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.d;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.d) {
            case 0:
                String string = charSequence != null ? charSequence.toString() : null;
                if (string == null) {
                    string = "";
                }
                DnsSettingsActivity.s(this.e, string);
                break;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
