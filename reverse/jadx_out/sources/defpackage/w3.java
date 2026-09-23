package defpackage;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import go.kiberportal.gojni.R;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class w3 extends ep0 {
    public final ImageView t;
    public final TextView u;
    public final TextView v;
    public final CheckBox w;

    public w3(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.iv_icon);
        viewFindViewById.getClass();
        this.t = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.tv_name);
        viewFindViewById2.getClass();
        this.u = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.tv_app_direct);
        viewFindViewById3.getClass();
        this.v = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.cb_select);
        viewFindViewById4.getClass();
        this.w = (CheckBox) viewFindViewById4;
    }
}
