package defpackage;

import android.widget.TextView;
import com.kiberportal.lite.SettingsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class zs0 implements qm0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SettingsActivity b;
    public final /* synthetic */ TextView c;

    public /* synthetic */ zs0(SettingsActivity settingsActivity, TextView textView, int i) {
        this.a = i;
        this.b = settingsActivity;
        this.c = textView;
    }

    @Override // defpackage.qm0
    public final void a(final String str) {
        int i = this.a;
        final TextView textView = this.c;
        SettingsActivity settingsActivity = this.b;
        switch (i) {
            case 0:
                int i2 = SettingsActivity.N0;
                settingsActivity.w0 = str;
                final int i3 = 0;
                textView.post(new Runnable() { // from class: dt0
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i4 = i3;
                        String str2 = str;
                        TextView textView2 = textView;
                        switch (i4) {
                            case 0:
                                int i5 = SettingsActivity.N0;
                                textView2.setText(str2);
                                break;
                            default:
                                int i6 = SettingsActivity.N0;
                                textView2.setText(str2);
                                break;
                        }
                    }
                });
                break;
            default:
                int i4 = SettingsActivity.N0;
                settingsActivity.w0 = str;
                final int i5 = 1;
                textView.post(new Runnable() { // from class: dt0
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i42 = i5;
                        String str2 = str;
                        TextView textView2 = textView;
                        switch (i42) {
                            case 0:
                                int i52 = SettingsActivity.N0;
                                textView2.setText(str2);
                                break;
                            default:
                                int i6 = SettingsActivity.N0;
                                textView2.setText(str2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
