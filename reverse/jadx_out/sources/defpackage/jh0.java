package defpackage;

import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import go.kiberportal.gojni.R;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class jh0 {
    public static final Set a = ym.E(Integer.valueOf(R.id.btnConnect));
    public static final Set b = qs0.V(Integer.valueOf(R.id.btn_settings), Integer.valueOf(R.id.tvStatus), Integer.valueOf(R.id.tvAttemptProgress), Integer.valueOf(R.id.tv_version), Integer.valueOf(R.id.tv_title), Integer.valueOf(R.id.row_share_release), Integer.valueOf(R.id.btn_create_new), Integer.valueOf(R.id.btn_paste_config), Integer.valueOf(R.id.btn_imported_only), Integer.valueOf(R.id.tv_discovery_status), Integer.valueOf(R.id.tv_discovery_progress), Integer.valueOf(R.id.tv_empty), Integer.valueOf(R.id.tv_config_title), Integer.valueOf(R.id.tv_config_current), Integer.valueOf(R.id.btn_delete_config), Integer.valueOf(R.id.btn_copy_config), Integer.valueOf(R.id.tv_footer), Integer.valueOf(R.id.tv_qs_tile_note), Integer.valueOf(R.id.tv_exit_last), Integer.valueOf(R.id.tv_warp_configs_note), Integer.valueOf(R.id.tv_split_section_title), Integer.valueOf(R.id.tv_next_profile_caption), Integer.valueOf(R.id.tv_profile_issue_progress), Integer.valueOf(R.id.tv_exit_sub_region_label), Integer.valueOf(R.id.tv_tor_bridges_status));
    public static volatile Typeface c;
    public static volatile Typeface d;
    public static volatile Typeface e;
    public static volatile Typeface f;

    public static void a(View view) {
        Typeface typefaceA = c;
        if (typefaceA == null) {
            typefaceA = iq0.a(view.getContext(), R.font.roboto_regular);
            if (typefaceA == null) {
                typefaceA = Typeface.SANS_SERIF;
                typefaceA.getClass();
            }
            c = typefaceA;
        }
        Typeface typefaceA2 = d;
        if (typefaceA2 == null) {
            typefaceA2 = iq0.a(view.getContext(), R.font.roboto_medium);
            if (typefaceA2 == null) {
                typefaceA2 = typefaceA;
            }
            d = typefaceA2;
        }
        Typeface typefaceA3 = e;
        if (typefaceA3 == null) {
            typefaceA3 = iq0.a(view.getContext(), R.font.roboto_bold);
            if (typefaceA3 == null) {
                typefaceA3 = typefaceA;
            }
            e = typefaceA3;
        }
        Typeface typefaceA4 = f;
        if (typefaceA4 == null) {
            typefaceA4 = iq0.a(view.getContext(), R.font.roboto_black);
            if (typefaceA4 == null) {
                typefaceA4 = typefaceA3;
            }
            f = typefaceA4;
        }
        b(view, typefaceA, typefaceA2, typefaceA3, typefaceA4);
    }

    public static void b(View view, Typeface typeface, Typeface typeface2, Typeface typeface3, Typeface typeface4) {
        Typeface typeface5;
        if (view instanceof EditText) {
            ((EditText) view).setTypeface(typeface);
        } else if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (textView.getId() != R.id.tv_country_badge && textView.getId() != R.id.tv_config_body && !a40.a(textView.getTypeface(), Typeface.MONOSPACE)) {
                if (a.contains(Integer.valueOf(textView.getId()))) {
                    typeface5 = typeface4;
                } else if (b.contains(Integer.valueOf(textView.getId()))) {
                    typeface5 = typeface2;
                } else {
                    Typeface typeface6 = textView.getTypeface();
                    int style = typeface6 != null ? typeface6.getStyle() : 0;
                    typeface5 = (style == 1 || style == 3) ? typeface3 : typeface;
                }
                textView.setTypeface(typeface5);
            }
        }
        if (!(view instanceof RecyclerView) && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.getClass();
                b(childAt, typeface, typeface2, typeface3, typeface4);
            }
        }
    }
}
