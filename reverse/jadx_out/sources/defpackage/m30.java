package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m30 extends InputConnectionWrapper {
    public final /* synthetic */ ls a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m30(InputConnection inputConnection, ls lsVar) {
        super(inputConnection, false);
        this.a = lsVar;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        g81 g81Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            g81Var = new g81(22, new o30(inputContentInfo));
        }
        if (this.a.b(g81Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
