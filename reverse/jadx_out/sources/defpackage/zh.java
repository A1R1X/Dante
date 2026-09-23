package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kiberportal.lite.WarpConfigsActivity;
import go.kiberportal.gojni.R;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class zh extends go0 {
    public List c;
    public LinkedHashMap d;
    public Double e;
    public final tf f;
    public final WarpConfigsActivity g;
    public final h71 h;
    public final np i;
    public final LinkedHashSet j;

    public zh(List list, LinkedHashMap linkedHashMap, Double d, tf tfVar, WarpConfigsActivity warpConfigsActivity, h71 h71Var, np npVar) {
        tfVar.getClass();
        this.c = list;
        this.d = linkedHashMap;
        this.e = d;
        this.f = tfVar;
        this.g = warpConfigsActivity;
        this.h = h71Var;
        this.i = npVar;
        this.j = new LinkedHashSet();
    }

    @Override // defpackage.go0
    public final int a() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d5  */
    @Override // defpackage.go0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(defpackage.ep0 r27, int r28) {
        /*
            Method dump skipped, instructions count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh.c(ep0, int):void");
    }

    @Override // defpackage.go0
    public final ep0 d(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_warp_config, viewGroup, false);
        Set set = jh0.a;
        viewInflate.getClass();
        jh0.a(viewInflate);
        return new wh(this, viewInflate);
    }
}
