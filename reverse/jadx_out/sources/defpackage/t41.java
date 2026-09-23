package defpackage;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class t41 implements OnReceiveContentListener {
    public final gf0 a;

    public t41(gf0 gf0Var) {
        this.a = gf0Var;
    }

    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        hk hkVar = new hk(new g81(contentInfo));
        hk hkVarA = ((hz0) this.a).a(view, hkVar);
        if (hkVarA == null) {
            return null;
        }
        if (hkVarA == hkVar) {
            return contentInfo;
        }
        ContentInfo contentInfoI = hkVarA.a.i();
        Objects.requireNonNull(contentInfoI);
        return qa.g(contentInfoI);
    }
}
