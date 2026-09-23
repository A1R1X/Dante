package defpackage;

import android.content.DialogInterface;
import com.kiberportal.lite.WarpConfigsActivity;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class j71 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ List e;

    public /* synthetic */ j71(List list, int i) {
        this.d = i;
        this.e = list;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ry ryVar;
        ry ryVar2;
        int i2 = this.d;
        List list = this.e;
        switch (i2) {
            case 0:
                List list2 = WarpConfigsActivity.c0;
                ug0 ug0Var = (ug0) ig.u0(list, i);
                if (ug0Var != null && (ryVar = (ry) ug0Var.e) != null) {
                    ryVar.b();
                    break;
                }
                break;
            default:
                List list3 = WarpConfigsActivity.c0;
                ug0 ug0Var2 = (ug0) ig.u0(list, i);
                if (ug0Var2 != null && (ryVar2 = (ry) ug0Var2.e) != null) {
                    ryVar2.b();
                    break;
                }
                break;
        }
    }
}
