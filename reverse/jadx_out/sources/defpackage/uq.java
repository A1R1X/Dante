package defpackage;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import go.kiberportal.gojni.R;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class uq extends go0 {
    public final zq c;
    public final np d;
    public final zq e;
    public final zq f;
    public final ArrayList g = new ArrayList();

    public uq(zq zqVar, np npVar, zq zqVar2, zq zqVar3) {
        this.c = zqVar;
        this.d = npVar;
        this.e = zqVar2;
        this.f = zqVar3;
    }

    @Override // defpackage.go0
    public final int a() {
        return this.g.size();
    }

    @Override // defpackage.go0
    public final void c(ep0 ep0Var, int i) throws Resources.NotFoundException {
        String str;
        final tq tqVar = (tq) ep0Var;
        ImageView imageView = tqVar.y;
        View view = tqVar.a;
        SwitchCompat switchCompat = tqVar.x;
        TextView textView = tqVar.w;
        pq pqVar = (pq) this.g.get(i);
        TextView textView2 = tqVar.u;
        oq oqVar = pqVar.b;
        boolean z = pqVar.e;
        oqVar.getClass();
        int iOrdinal = oqVar.ordinal();
        int i2 = 2;
        if (iOrdinal == 0) {
            str = "Обычный";
        } else if (iOrdinal == 1) {
            str = "DoH";
        } else if (iOrdinal == 2) {
            str = "DoT";
        } else if (iOrdinal == 3) {
            str = "DoH/DoT";
        } else {
            if (iOrdinal != 4) {
                s7.s();
                return;
            }
            str = "Оператор";
        }
        textView2.setText(str);
        TextView textView3 = tqVar.v;
        oq oqVar2 = pqVar.b;
        textView3.setText(sq.a[oqVar2.ordinal()] == 5 ? "Узел оператора" : pqVar.c);
        int iOrdinal2 = oqVar2.ordinal();
        String str2 = iOrdinal2 != 3 ? iOrdinal2 != 4 ? "" : "без шифрования, только когда молчат защищённые выше" : "путь выбирается по скорости: DoH или DoT";
        final int i3 = 0;
        if (str2.length() == 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str2);
        }
        float f = z ? 1.0f : 0.45f;
        textView2.setAlpha(f);
        textView3.setAlpha(f);
        textView.setAlpha(f);
        View.OnClickListener onClickListener = null;
        switchCompat.setOnCheckedChangeListener(null);
        switchCompat.setChecked(z);
        switchCompat.setOnCheckedChangeListener(new v3(tqVar, i2, this));
        boolean z2 = (oqVar2 == oq.h || oqVar2 == oq.g) ? false : true;
        view.setClickable(z2);
        view.setOnClickListener(!z2 ? null : new View.OnClickListener() { // from class: qq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i4 = i3;
                uq uqVar = this;
                tq tqVar2 = tqVar;
                switch (i4) {
                    case 0:
                        int iB = tqVar2.b();
                        if (iB != -1) {
                            uqVar.c.h(Integer.valueOf(iB));
                            break;
                        }
                        break;
                    default:
                        int iB2 = tqVar2.b();
                        if (iB2 != -1) {
                            uqVar.e.h(Integer.valueOf(iB2));
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setVisibility(z2 ? 0 : 4);
        if (z2) {
            final int i4 = 1;
            onClickListener = new View.OnClickListener() { // from class: qq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i42 = i4;
                    uq uqVar = this;
                    tq tqVar2 = tqVar;
                    switch (i42) {
                        case 0:
                            int iB = tqVar2.b();
                            if (iB != -1) {
                                uqVar.c.h(Integer.valueOf(iB));
                                break;
                            }
                            break;
                        default:
                            int iB2 = tqVar2.b();
                            if (iB2 != -1) {
                                uqVar.e.h(Integer.valueOf(iB2));
                                break;
                            }
                            break;
                    }
                }
            };
        }
        imageView.setOnClickListener(onClickListener);
        tqVar.t.setOnTouchListener(new View.OnTouchListener() { // from class: rq
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() != 0) {
                    return false;
                }
                this.d.f.h(tqVar);
                return false;
            }
        });
    }

    @Override // defpackage.go0
    public final ep0 d(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_dns_rule, viewGroup, false);
        Set set = jh0.a;
        viewInflate.getClass();
        jh0.a(viewInflate);
        return new tq(viewInflate);
    }
}
