package defpackage;

import com.google.android.material.internal.CheckableImageButton;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class cm extends iu {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cm(hu huVar, int i) {
        super(huVar);
        this.e = i;
    }

    @Override // defpackage.iu
    public void q() {
        switch (this.e) {
            case 0:
                hu huVar = this.b;
                huVar.r = null;
                CheckableImageButton checkableImageButton = huVar.j;
                checkableImageButton.setOnLongClickListener(null);
                jc1.i0(checkableImageButton, null);
                break;
        }
    }
}
