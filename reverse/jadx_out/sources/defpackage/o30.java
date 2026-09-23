package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class o30 implements p30 {
    public final InputContentInfo a;

    public o30(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // defpackage.p30
    public final ClipDescription a() {
        return this.a.getDescription();
    }

    @Override // defpackage.p30
    public final Object b() {
        return this.a;
    }

    @Override // defpackage.p30
    public final Uri c() {
        return this.a.getContentUri();
    }

    @Override // defpackage.p30
    public final void d() {
        this.a.requestPermission();
    }

    @Override // defpackage.p30
    public final Uri e() {
        return this.a.getLinkUri();
    }

    public o30(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
