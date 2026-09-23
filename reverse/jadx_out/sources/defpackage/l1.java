package defpackage;

import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class l1 implements View.OnClickListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ l1(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        int i = this.d;
        Message messageObtain = null;
        messageObtain = null;
        Object obj = this.e;
        switch (i) {
            case 0:
                ((c2) obj).a();
                break;
            case 1:
                z2 z2Var = (z2) obj;
                if (view == z2Var.i && (message3 = z2Var.k) != null) {
                    messageObtain = Message.obtain(message3);
                } else if (view == z2Var.l && (message2 = z2Var.n) != null) {
                    messageObtain = Message.obtain(message2);
                } else if (view == z2Var.o && (message = z2Var.q) != null) {
                    messageObtain = Message.obtain(message);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                z2Var.E.obtainMessage(1, z2Var.b).sendToTarget();
                break;
            case 2:
                db0 db0Var = (db0) obj;
                int i2 = db0Var.a0;
                if (i2 != 2) {
                    if (i2 == 1) {
                        db0Var.G(2);
                        break;
                    }
                } else {
                    db0Var.G(1);
                    break;
                }
                break;
            default:
                c01 c01Var = ((Toolbar) obj).O;
                xb0 xb0Var = c01Var != null ? c01Var.e : null;
                if (xb0Var != null) {
                    xb0Var.collapseActionView();
                    break;
                }
                break;
        }
    }
}
