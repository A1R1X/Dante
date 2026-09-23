package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import go.kiberportal.gojni.R;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class tq extends ep0 {
    public final ImageView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final SwitchCompat x;
    public final ImageView y;

    public tq(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.iv_dns_rule_drag);
        viewFindViewById.getClass();
        this.t = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.tv_dns_rule_kind);
        viewFindViewById2.getClass();
        this.u = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.tv_dns_rule_value);
        viewFindViewById3.getClass();
        this.v = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.tv_dns_rule_bootstrap);
        viewFindViewById4.getClass();
        this.w = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.sw_dns_rule_enabled);
        viewFindViewById5.getClass();
        this.x = (SwitchCompat) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.btn_dns_rule_delete);
        viewFindViewById6.getClass();
        this.y = (ImageView) viewFindViewById6;
    }
}
