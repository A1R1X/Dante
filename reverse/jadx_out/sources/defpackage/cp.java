package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class cp implements DialogInterface.OnDismissListener {
    public final /* synthetic */ ep d;

    public cp(ep epVar) {
        this.d = epVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ep epVar = this.d;
        Dialog dialog = epVar.f0;
        if (dialog != null) {
            epVar.onDismiss(dialog);
        }
    }
}
