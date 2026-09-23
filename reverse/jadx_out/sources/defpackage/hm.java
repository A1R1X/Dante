package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.Window;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class hm implements DialogInterface.OnShowListener {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ Dialog b;

    public /* synthetic */ hm(Activity activity, Dialog dialog) {
        this.a = activity;
        this.b = dialog;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i = (int) (r3.getResources().getDisplayMetrics().widthPixels * 0.92f);
        int i2 = (int) (400.0f * this.a.getResources().getDisplayMetrics().density);
        if (i > i2) {
            i = i2;
        }
        Window window = this.b.getWindow();
        if (window != null) {
            window.setLayout(i, -2);
        }
    }
}
