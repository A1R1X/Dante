package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.Serializable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class n6 implements Runnable {
    public final /* synthetic */ int d;
    public final int e;
    public final Object f;
    public final Object g;

    public n6(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        this.d = 1;
        this.g = bottomSheetBehavior;
        this.f = view;
        this.e = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        int i2 = this.e;
        Object obj = this.g;
        Object obj2 = this.f;
        switch (i) {
            case 0:
                ((TextView) obj2).setTypeface((Typeface) obj, i2);
                break;
            case 1:
                ((BottomSheetBehavior) obj).E((View) obj2, i2, false);
                break;
            case 2:
                hh hhVar = (hh) obj;
                Serializable serializable = (Serializable) ((g81) obj2).e;
                String str = (String) hhVar.a.get(Integer.valueOf(i2));
                if (str != null) {
                    o2 o2Var = (o2) hhVar.e.get(str);
                    if (o2Var == null) {
                        hhVar.g.remove(str);
                        hhVar.f.put(str, serializable);
                        break;
                    } else {
                        k2 k2Var = o2Var.a;
                        if (hhVar.d.remove(str)) {
                            k2Var.a(serializable);
                            break;
                        }
                    }
                }
                break;
            case 3:
                ((hh) obj).a(i2, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj2));
                break;
            default:
                ((qx0) obj2).a((Intent) obj, i2);
                break;
        }
    }

    public /* synthetic */ n6(Object obj, Object obj2, int i, int i2) {
        this.d = i2;
        this.f = obj;
        this.g = obj2;
        this.e = i;
    }

    public /* synthetic */ n6(hh hhVar, int i, Object obj, int i2) {
        this.d = i2;
        this.g = hhVar;
        this.e = i;
        this.f = obj;
    }
}
