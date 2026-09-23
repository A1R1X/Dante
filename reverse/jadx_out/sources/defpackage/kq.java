package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.Switch;
import com.kiberportal.lite.LocalProxyActivity;
import com.kiberportal.lite.SettingsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class kq implements View.OnClickListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kq(Object obj, int i, Object obj2) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                ((mq) obj2).d.h((e7) obj);
                break;
            case 1:
                int i2 = LocalProxyActivity.a0;
                ((LocalProxyActivity) obj2).s("Адрес прокси", ((tz) obj).a + ":1370");
                break;
            default:
                Switch r0 = (Switch) obj;
                int i3 = SettingsActivity.N0;
                if (((LinearLayout) obj2).getVisibility() == 0) {
                    r0.toggle();
                    break;
                }
                break;
        }
    }
}
