package defpackage;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import go.kiberportal.gojni.R;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class lq extends ep0 {
    public final ImageView t;
    public final TextView u;
    public final CheckBox v;

    public lq(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.iv_icon);
        viewFindViewById.getClass();
        this.t = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.tv_name);
        viewFindViewById2.getClass();
        this.u = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.cb_select);
        viewFindViewById3.getClass();
        this.v = (CheckBox) viewFindViewById3;
    }
}
