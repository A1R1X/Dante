package defpackage;

import android.view.KeyEvent;
import android.widget.CompoundButton;
import com.google.android.material.chip.Chip;
import com.kiberportal.lite.DomainBypassActivity;
import com.kiberportal.lite.LogsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class ae implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ ae(KeyEvent.Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i = this.a;
        KeyEvent.Callback callback = this.b;
        switch (i) {
            case 0:
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = ((Chip) callback).l;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z);
                    return;
                }
                return;
            case 1:
                DomainBypassActivity domainBypassActivity = (DomainBypassActivity) callback;
                tf tfVar = domainBypassActivity.B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                gg0.l(tfVar.b, "domain_bypass_enabled", z);
                if (z) {
                    tf tfVar2 = domainBypassActivity.B;
                    if (tfVar2 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    if (tfVar2.q0().length() == 0) {
                        domainBypassActivity.x();
                    }
                }
                domainBypassActivity.s(z);
                domainBypassActivity.z();
                z80 z80Var = z80.a;
                z80.c("DomainBypass: мастер-переключатель → " + z);
                domainBypassActivity.y(650L);
                return;
            default:
                LogsActivity logsActivity = (LogsActivity) callback;
                if (logsActivity.L) {
                    return;
                }
                logsActivity.t();
                return;
        }
    }
}
