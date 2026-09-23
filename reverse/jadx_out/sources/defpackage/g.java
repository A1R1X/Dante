package defpackage;

import androidx.appcompat.widget.ActionBarContextView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class g implements n51 {
    public int a;
    public boolean b;
    public final Object c;

    public g() {
        this.c = new byte[65536];
    }

    @Override // defpackage.n51
    public void a() {
        if (this.b) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.i = null;
        super/*android.view.View*/.setVisibility(this.a);
    }

    @Override // defpackage.n51
    public void b() {
        this.b = true;
    }

    @Override // defpackage.n51
    public void c() {
        super/*android.view.View*/.setVisibility(0);
        this.b = false;
    }

    public g(ActionBarContextView actionBarContextView) {
        this.c = actionBarContextView;
        this.b = false;
    }
}
