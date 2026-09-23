package defpackage;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class s41 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static hk b(View view, hk hkVar) {
        ContentInfo contentInfoI = hkVar.a.i();
        Objects.requireNonNull(contentInfoI);
        ContentInfo contentInfoG = qa.g(contentInfoI);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoG);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoG ? hkVar : new hk(new g81(contentInfoPerformReceiveContent));
    }

    public static void c(View view, String[] strArr, gf0 gf0Var) {
        if (gf0Var == null) {
            view.setOnReceiveContentListener(strArr, null);
        } else {
            view.setOnReceiveContentListener(strArr, new t41(gf0Var));
        }
    }
}
