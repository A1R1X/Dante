package defpackage;

import android.text.Editable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class eu extends iz0 {
    public final /* synthetic */ hu d;

    public eu(hu huVar) {
        this.d = huVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.d.b().a();
    }

    @Override // defpackage.iz0, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.d.b().b();
    }
}
