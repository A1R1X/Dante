package defpackage;

import android.app.Dialog;
import android.view.View;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class gm implements View.OnClickListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ gm(Object obj, Object obj2, Object obj3, int i) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.d;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (i) {
            case 0:
                ((hp0) obj3).d = true;
                ((tf) obj2).b.edit().putBoolean("support_dialog_hidden_forever", true).commit();
                ((Dialog) obj).dismiss();
                break;
            case 1:
                ((hp0) obj3).d = true;
                ((tf) obj2).G2();
                ((Dialog) obj).dismiss();
                break;
            default:
                zh zhVar = (zh) obj3;
                wh whVar = (wh) obj;
                LinkedHashSet linkedHashSet = zhVar.j;
                String str = ((m81) obj2).a;
                if (linkedHashSet.contains(str)) {
                    linkedHashSet.remove(str);
                } else {
                    linkedHashSet.add(str);
                }
                int iB = whVar.b();
                if (iB != -1) {
                    zhVar.a.d(iB, 1);
                    break;
                }
                break;
        }
    }
}
