package defpackage;

import com.kiberportal.lite.WarpConfigsActivity;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class h71 implements ry {
    public final /* synthetic */ int d;
    public final /* synthetic */ WarpConfigsActivity e;

    public /* synthetic */ h71(WarpConfigsActivity warpConfigsActivity, u61 u61Var) {
        this.d = 3;
        this.e = warpConfigsActivity;
    }

    @Override // defpackage.ry
    public final Object b() {
        int i = this.d;
        WarpConfigsActivity warpConfigsActivity = this.e;
        switch (i) {
            case 0:
                warpConfigsActivity.Y.X(new String[]{"text/plain", "application/octet-stream", "*/*"});
                return r21.a;
            case 1:
                warpConfigsActivity.Z.X(new String[]{"application/zip", "application/x-7z-compressed", "application/vnd.rar", "application/x-rar-compressed", "application/octet-stream", "*/*"});
                return r21.a;
            case 2:
                List list = WarpConfigsActivity.c0;
                warpConfigsActivity.X();
                return r21.a;
            default:
                tf tfVar = warpConfigsActivity.B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                int size = tfVar.y1().size();
                ir irVar = new ir(warpConfigsActivity);
                w2 w2Var = (w2) irVar.e;
                w2Var.d = "Удалить подписку?";
                w2Var.f = gg0.b(size, "Автообновление прекратится. Загруженные профили (", ") можно оставить в списке — они продолжат работать, пока живы сами узлы.");
                irVar.i("Удалить с профилями", new m71(warpConfigsActivity, 1));
                m71 m71Var = new m71(warpConfigsActivity, 2);
                w2Var.j = "Оставить профили";
                w2Var.k = m71Var;
                w2Var.i = "Отмена";
                irVar.j();
                return r21.a;
        }
    }

    public /* synthetic */ h71(WarpConfigsActivity warpConfigsActivity, int i) {
        this.d = i;
        this.e = warpConfigsActivity;
    }
}
