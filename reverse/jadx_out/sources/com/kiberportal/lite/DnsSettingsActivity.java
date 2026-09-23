package com.kiberportal.lite;

import android.app.UiModeManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kiberportal.lite.DnsSettingsActivity;
import defpackage.a3;
import defpackage.a40;
import defpackage.au;
import defpackage.br;
import defpackage.bx0;
import defpackage.c;
import defpackage.cw0;
import defpackage.e7;
import defpackage.g81;
import defpackage.gg0;
import defpackage.gq;
import defpackage.gr;
import defpackage.hr;
import defpackage.i40;
import defpackage.ig;
import defpackage.iq;
import defpackage.ir;
import defpackage.j4;
import defpackage.j40;
import defpackage.jc1;
import defpackage.jg;
import defpackage.jh0;
import defpackage.jr;
import defpackage.kj;
import defpackage.kk;
import defpackage.ko0;
import defpackage.l40;
import defpackage.lr;
import defpackage.m40;
import defpackage.mk;
import defpackage.mn;
import defpackage.mq;
import defpackage.mr;
import defpackage.nf0;
import defpackage.np;
import defpackage.nq;
import defpackage.oq;
import defpackage.os0;
import defpackage.pq;
import defpackage.pw0;
import defpackage.r21;
import defpackage.rq0;
import defpackage.sq0;
import defpackage.tf;
import defpackage.uq;
import defpackage.vq;
import defpackage.w11;
import defpackage.w2;
import defpackage.xp;
import defpackage.y90;
import defpackage.ym;
import defpackage.z80;
import defpackage.zq;
import go.kiberportal.gojni.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class DnsSettingsActivity extends j4 {
    public static final mk d0 = c.c(nf0.C(new bx0(), xp.b));
    public tf B;
    public Switch C;
    public RecyclerView D;
    public TextView E;
    public TextView F;
    public uq G;
    public m40 H;
    public RadioGroup I;
    public Switch J;
    public TextView K;
    public TextView L;
    public EditText M;
    public RecyclerView N;
    public EditText O;
    public EditText P;
    public Switch Q;
    public TextView R;
    public mq S;
    public boolean U;
    public cw0 V;
    public boolean X;
    public boolean b0;
    public final mk T = c.c(nf0.C(new bx0(), y90.a));
    public List W = au.d;
    public String Y = "";
    public String Z = "";
    public nq a0 = nq.g;
    public mr c0 = new mr();

    public static final void s(DnsSettingsActivity dnsSettingsActivity, String str) {
        String lowerCase = pw0.L0(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        boolean zS0 = pw0.s0(lowerCase);
        List list = dnsSettingsActivity.W;
        if (!zS0) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                e7 e7Var = (e7) obj;
                String str2 = e7Var.b;
                Locale locale = Locale.ROOT;
                String lowerCase2 = str2.toLowerCase(locale);
                lowerCase2.getClass();
                if (!pw0.l0(lowerCase2, lowerCase, false)) {
                    String lowerCase3 = e7Var.a.toLowerCase(locale);
                    lowerCase3.getClass();
                    if (pw0.l0(lowerCase3, lowerCase, false)) {
                    }
                }
                arrayList.add(obj);
            }
            list = arrayList;
        }
        mq mqVar = dnsSettingsActivity.S;
        if (mqVar == null) {
            a40.H("dnsAppPickerAdapter");
            throw null;
        }
        String str3 = dnsSettingsActivity.Y;
        str3.getClass();
        mqVar.c = str3;
        mq mqVar2 = dnsSettingsActivity.S;
        if (mqVar2 == null) {
            a40.H("dnsAppPickerAdapter");
            throw null;
        }
        list.getClass();
        mqVar2.e = list;
        mqVar2.a.b();
    }

    public final void A() {
        Switch r0 = this.J;
        if (r0 == null) {
            a40.H("swAppOverride");
            throw null;
        }
        boolean zIsChecked = r0.isChecked();
        TextView textView = this.L;
        if (textView == null) {
            a40.H("btnPickApp");
            throw null;
        }
        EditText editText = this.M;
        if (editText == null) {
            a40.H("etAppSearch");
            throw null;
        }
        RecyclerView recyclerView = this.N;
        if (recyclerView == null) {
            a40.H("rvDnsApps");
            throw null;
        }
        EditText editText2 = this.O;
        if (editText2 == null) {
            a40.H("etAppPrimary");
            throw null;
        }
        EditText editText3 = this.P;
        if (editText3 == null) {
            a40.H("etAppFallback");
            throw null;
        }
        Switch r7 = this.Q;
        if (r7 == null) {
            a40.H("swAppPlainFallback");
            throw null;
        }
        Iterator it = jg.c0(textView, editText, recyclerView, editText2, editText3, r7).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            View view = (View) it.next();
            view.setEnabled(zIsChecked);
            if (zIsChecked) {
                f = 1.0f;
            }
            view.setAlpha(f);
        }
        TextView textView2 = this.K;
        if (textView2 == null) {
            a40.H("tvSelectedApp");
            throw null;
        }
        textView2.setAlpha(zIsChecked ? 1.0f : 0.55f);
        y();
    }

    public final void B(final Integer num) {
        final pq pqVar;
        if (t(num == null ? "добавление узла" : "правка узла")) {
            if (num != null) {
                int iIntValue = num.intValue();
                uq uqVar = this.G;
                if (uqVar == null) {
                    a40.H("dnsRuleAdapter");
                    throw null;
                }
                pqVar = (pq) ig.u0(uqVar.g, iIntValue);
            } else {
                pqVar = null;
            }
            if (num == null || pqVar != null) {
                ir irVar = new ir((Context) this);
                w2 w2Var = (w2) irVar.e;
                View viewInflate = LayoutInflater.from(w2Var.a).inflate(R.layout.dialog_dns_rule_edit, (ViewGroup) null, false);
                Set set = jh0.a;
                viewInflate.getClass();
                jh0.a(viewInflate);
                final RadioGroup radioGroup = (RadioGroup) viewInflate.findViewById(R.id.rg_dns_rule_kind);
                final EditText editText = (EditText) viewInflate.findViewById(R.id.et_dns_rule_value);
                final TextView textView = (TextView) viewInflate.findViewById(R.id.tv_dns_rule_value_error);
                oq oqVar = pqVar != null ? pqVar.b : null;
                radioGroup.check((oqVar == null ? -1 : hr.a[oqVar.ordinal()]) == 1 ? R.id.rb_dns_rule_dot : R.id.rb_dns_rule_doh);
                String str = pqVar != null ? pqVar.c : null;
                if (str == null) {
                    str = "";
                }
                editText.setText(str);
                editText.setHint(hr.a[(radioGroup.getCheckedRadioButtonId() == R.id.rb_dns_rule_dot ? oq.f : oq.e).ordinal()] == 1 ? "tls://dns.example.com" : "https://dns.example.com/dns-query");
                radioGroup.setOnCheckedChangeListener(new br(textView, editText, radioGroup));
                w2Var.d = pqVar == null ? "Новый узел" : "Правка узла";
                w2Var.q = viewInflate;
                irVar.i("Сохранить", null);
                w2Var.i = "Отмена";
                final a3 a3VarE = irVar.e();
                a3VarE.setOnShowListener(new DialogInterface.OnShowListener() { // from class: cr
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        mk mkVar = DnsSettingsActivity.d0;
                        final a3 a3Var = a3VarE;
                        Button button = a3Var.i.i;
                        final pq pqVar2 = pqVar;
                        final EditText editText2 = editText;
                        final RadioGroup radioGroup2 = radioGroup;
                        final TextView textView2 = textView;
                        final DnsSettingsActivity dnsSettingsActivity = this;
                        final Integer num2 = num;
                        button.setOnClickListener(new View.OnClickListener() { // from class: dr
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) throws NumberFormatException {
                                oq oqVar2;
                                pq pqVar3;
                                mk mkVar2 = DnsSettingsActivity.d0;
                                oq oqVar3 = radioGroup2.getCheckedRadioButtonId() == R.id.rb_dns_rule_dot ? oq.f : oq.e;
                                Editable text = editText2.getText();
                                String strU = jc1.U(oqVar3, text != null ? text.toString() : null);
                                TextView textView3 = textView2;
                                if (strU == null) {
                                    textView3.setText(hr.a[oqVar3.ordinal()] == 1 ? "Для DoT нужен адрес вида tls://dns.example.com" : "Для DoH нужен адрес вида https://host/dns-query");
                                    textView3.setVisibility(0);
                                    return;
                                }
                                textView3.setVisibility(8);
                                pq pqVar4 = pqVar2;
                                List list = (pqVar4 == null || !xw0.d0(pqVar4.c, strU)) ? au.d : pqVar4.d;
                                DnsSettingsActivity dnsSettingsActivity2 = dnsSettingsActivity;
                                uq uqVar2 = dnsSettingsActivity2.G;
                                if (uqVar2 == null) {
                                    a40.H("dnsRuleAdapter");
                                    throw null;
                                }
                                Iterable iterableQ0 = ig.Q0(ig.M0(uqVar2.g));
                                boolean z = iterableQ0 instanceof Collection;
                                Integer num3 = num2;
                                if (!z || !((Collection) iterableQ0).isEmpty()) {
                                    Iterator it = iterableQ0.iterator();
                                    while (true) {
                                        fs fsVar = (fs) it;
                                        if (!fsVar.e.hasNext()) {
                                            break;
                                        }
                                        d30 d30Var = (d30) fsVar.next();
                                        int i = d30Var.a;
                                        pq pqVar5 = (pq) d30Var.b;
                                        if (num3 == null || i != num3.intValue()) {
                                            if (xw0.d0(pqVar5.c, strU)) {
                                                textView3.setText("Такой узел в списке уже есть.");
                                                textView3.setVisibility(0);
                                                return;
                                            }
                                        }
                                    }
                                }
                                String str2 = "Обычный";
                                if (pqVar4 == null) {
                                    list.getClass();
                                    String strU2 = jc1.U(oqVar3, strU);
                                    if (strU2 == null) {
                                        pqVar3 = null;
                                        oqVar2 = oqVar3;
                                    } else {
                                        String string = UUID.randomUUID().toString();
                                        string.getClass();
                                        ArrayList arrayList = new ArrayList();
                                        Iterator it2 = list.iterator();
                                        while (it2.hasNext()) {
                                            String strT = jc1.T((String) it2.next());
                                            if (strT != null) {
                                                arrayList.add(strT);
                                            }
                                        }
                                        oqVar2 = oqVar3;
                                        pqVar3 = new pq(string, oqVar2, strU2, ig.M0(ig.O0(arrayList)), 16);
                                    }
                                    if (pqVar3 == null) {
                                        textView3.setText("Не удалось разобрать адрес — проверьте написание.");
                                        textView3.setVisibility(0);
                                        return;
                                    }
                                    uq uqVar3 = dnsSettingsActivity2.G;
                                    if (uqVar3 == null) {
                                        a40.H("dnsRuleAdapter");
                                        throw null;
                                    }
                                    ArrayList arrayList2 = uqVar3.g;
                                    arrayList2.add(pqVar3);
                                    uqVar3.a.e(arrayList2.size() - 1, 1);
                                    RecyclerView recyclerView = dnsSettingsActivity2.D;
                                    if (recyclerView == null) {
                                        a40.H("rvDnsRules");
                                        throw null;
                                    }
                                    recyclerView.post(new e2(8, dnsSettingsActivity2));
                                    StringBuilder sb = new StringBuilder("добавлено ");
                                    int iOrdinal = oqVar2.ordinal();
                                    if (iOrdinal != 0) {
                                        if (iOrdinal == 1) {
                                            str2 = "DoH";
                                        } else if (iOrdinal == 2) {
                                            str2 = "DoT";
                                        } else if (iOrdinal == 3) {
                                            str2 = "DoH/DoT";
                                        } else {
                                            if (iOrdinal != 4) {
                                                s7.s();
                                                return;
                                            }
                                            str2 = "Оператор";
                                        }
                                    }
                                    sb.append(str2);
                                    sb.append(' ');
                                    sb.append(strU);
                                    dnsSettingsActivity2.w(sb.toString());
                                } else {
                                    uq uqVar4 = dnsSettingsActivity2.G;
                                    if (uqVar4 == null) {
                                        a40.H("dnsRuleAdapter");
                                        throw null;
                                    }
                                    int iIntValue2 = num3.intValue();
                                    pq pqVarA = pq.a(pqVar4, oqVar3, strU, list, false, 17);
                                    ArrayList arrayList3 = uqVar4.g;
                                    if (iIntValue2 >= 0 && iIntValue2 < arrayList3.size()) {
                                        arrayList3.set(iIntValue2, pqVarA);
                                        uqVar4.a.d(iIntValue2, 1);
                                    }
                                    StringBuilder sb2 = new StringBuilder("изменено ");
                                    int iOrdinal2 = oqVar3.ordinal();
                                    if (iOrdinal2 != 0) {
                                        if (iOrdinal2 == 1) {
                                            str2 = "DoH";
                                        } else if (iOrdinal2 == 2) {
                                            str2 = "DoT";
                                        } else if (iOrdinal2 == 3) {
                                            str2 = "DoH/DoT";
                                        } else {
                                            if (iOrdinal2 != 4) {
                                                s7.s();
                                                return;
                                            }
                                            str2 = "Оператор";
                                        }
                                    }
                                    sb2.append(str2);
                                    sb2.append(' ');
                                    sb2.append(strU);
                                    dnsSettingsActivity2.w(sb2.toString());
                                }
                                a3Var.dismiss();
                            }
                        });
                    }
                });
                a3VarE.show();
            }
        }
    }

    public final void C() {
        y();
        c.C(jc1.F(this), xp.b, 0, new lr(this, null, 3), 2);
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(1, 0, 0);
        } else {
            overridePendingTransition(0, 0);
        }
    }

    @Override // defpackage.j4, androidx.activity.a, defpackage.lh, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final int i = 0;
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(0, 0, 0);
        } else {
            overridePendingTransition(0, 0);
        }
        setContentView(R.layout.activity_dns_settings);
        Set set = jh0.a;
        View viewFindViewById = findViewById(android.R.id.content);
        viewFindViewById.getClass();
        jh0.a(viewFindViewById);
        this.B = new tf(this);
        View viewFindViewById2 = findViewById(R.id.sw_global_dns);
        viewFindViewById2.getClass();
        this.C = (Switch) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.rv_dns_rules);
        viewFindViewById3.getClass();
        this.D = (RecyclerView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.btn_add_dns_rule);
        viewFindViewById4.getClass();
        this.E = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.btn_reset_dns_rules);
        viewFindViewById5.getClass();
        this.F = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.rg_dns_route_mode);
        viewFindViewById6.getClass();
        this.I = (RadioGroup) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.sw_app_override_dns);
        viewFindViewById7.getClass();
        this.J = (Switch) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.tv_selected_dns_app);
        viewFindViewById8.getClass();
        this.K = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.btn_pick_dns_app);
        viewFindViewById9.getClass();
        this.L = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.et_dns_app_search);
        viewFindViewById10.getClass();
        this.M = (EditText) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.rv_dns_apps);
        viewFindViewById11.getClass();
        this.N = (RecyclerView) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.et_app_primary_dns);
        viewFindViewById12.getClass();
        this.O = (EditText) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.et_app_fallback_dns);
        viewFindViewById13.getClass();
        this.P = (EditText) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.sw_app_plain_fallback);
        viewFindViewById14.getClass();
        this.Q = (Switch) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.tv_dns_runtime_summary);
        viewFindViewById15.getClass();
        this.R = (TextView) viewFindViewById15;
        final int i2 = 1;
        final int i3 = 2;
        this.G = new uq(new zq(this, i), new np(i2, this), new zq(this, i2), new zq(this, i3));
        RecyclerView recyclerView = this.D;
        if (recyclerView == null) {
            a40.H("rvDnsRules");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        RecyclerView recyclerView2 = this.D;
        if (recyclerView2 == null) {
            a40.H("rvDnsRules");
            throw null;
        }
        uq uqVar = this.G;
        if (uqVar == null) {
            a40.H("dnsRuleAdapter");
            throw null;
        }
        recyclerView2.setAdapter(uqVar);
        RecyclerView recyclerView3 = this.D;
        if (recyclerView3 == null) {
            a40.H("rvDnsRules");
            throw null;
        }
        recyclerView3.setNestedScrollingEnabled(true);
        RecyclerView recyclerView4 = this.D;
        if (recyclerView4 == null) {
            a40.H("rvDnsRules");
            throw null;
        }
        ko0 itemAnimator = recyclerView4.getItemAnimator();
        mn mnVar = itemAnimator instanceof mn ? (mn) itemAnimator : null;
        if (mnVar != null) {
            mnVar.g = false;
        }
        RecyclerView recyclerView5 = this.D;
        if (recyclerView5 == null) {
            a40.H("rvDnsRules");
            throw null;
        }
        recyclerView5.setOnTouchListener(new View.OnTouchListener() { // from class: yq
            /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onTouch(android.view.View r5, android.view.MotionEvent r6) {
                /*
                    r4 = this;
                    int r4 = r1
                    r0 = 3
                    r1 = 2
                    r2 = 1
                    r3 = 0
                    switch(r4) {
                        case 0: goto L2c;
                        default: goto L9;
                    }
                L9:
                    mk r4 = com.kiberportal.lite.DnsSettingsActivity.d0
                    int r4 = r6.getActionMasked()
                    if (r4 == 0) goto L22
                    if (r4 == r2) goto L18
                    if (r4 == r1) goto L22
                    if (r4 == r0) goto L18
                    goto L2b
                L18:
                    android.view.ViewParent r4 = r5.getParent()
                    if (r4 == 0) goto L2b
                    r4.requestDisallowInterceptTouchEvent(r3)
                    goto L2b
                L22:
                    android.view.ViewParent r4 = r5.getParent()
                    if (r4 == 0) goto L2b
                    r4.requestDisallowInterceptTouchEvent(r2)
                L2b:
                    return r3
                L2c:
                    mk r4 = com.kiberportal.lite.DnsSettingsActivity.d0
                    int r4 = r6.getActionMasked()
                    if (r4 == 0) goto L45
                    if (r4 == r2) goto L3b
                    if (r4 == r1) goto L45
                    if (r4 == r0) goto L3b
                    goto L4e
                L3b:
                    android.view.ViewParent r4 = r5.getParent()
                    if (r4 == 0) goto L4e
                    r4.requestDisallowInterceptTouchEvent(r3)
                    goto L4e
                L45:
                    android.view.ViewParent r4 = r5.getParent()
                    if (r4 == 0) goto L4e
                    r4.requestDisallowInterceptTouchEvent(r2)
                L4e:
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.yq.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        m40 m40Var = new m40(new ir(this));
        this.H = m40Var;
        RecyclerView recyclerView6 = this.D;
        if (recyclerView6 == null) {
            a40.H("rvDnsRules");
            throw null;
        }
        RecyclerView recyclerView7 = m40Var.r;
        if (recyclerView7 != recyclerView6) {
            i40 i40Var = m40Var.z;
            if (recyclerView7 != null) {
                recyclerView7.X(m40Var);
                RecyclerView recyclerView8 = m40Var.r;
                recyclerView8.r.remove(i40Var);
                if (recyclerView8.s == i40Var) {
                    recyclerView8.s = null;
                }
                ArrayList arrayList = m40Var.r.D;
                if (arrayList != null) {
                    arrayList.remove(m40Var);
                }
                ArrayList arrayList2 = m40Var.p;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    m40Var.m.b(m40Var.r, ((j40) arrayList2.get(0)).e);
                }
                arrayList2.clear();
                m40Var.w = null;
                VelocityTracker velocityTracker = m40Var.t;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    m40Var.t = null;
                }
                l40 l40Var = m40Var.y;
                if (l40Var != null) {
                    l40Var.a = false;
                    m40Var.y = null;
                }
                if (m40Var.x != null) {
                    m40Var.x = null;
                }
            }
            m40Var.r = recyclerView6;
            Resources resources = recyclerView6.getResources();
            m40Var.f = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_velocity);
            m40Var.g = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_max_velocity);
            m40Var.q = ViewConfiguration.get(m40Var.r.getContext()).getScaledTouchSlop();
            m40Var.r.g(m40Var);
            m40Var.r.r.add(i40Var);
            RecyclerView recyclerView9 = m40Var.r;
            if (recyclerView9.D == null) {
                recyclerView9.D = new ArrayList();
            }
            recyclerView9.D.add(m40Var);
            m40Var.y = new l40(m40Var);
            m40Var.x = new g81(m40Var.r.getContext(), m40Var.y);
        }
        this.S = new mq(this.Y, new zq(this, 3));
        RecyclerView recyclerView10 = this.N;
        if (recyclerView10 == null) {
            a40.H("rvDnsApps");
            throw null;
        }
        recyclerView10.setLayoutManager(new LinearLayoutManager(1));
        RecyclerView recyclerView11 = this.N;
        if (recyclerView11 == null) {
            a40.H("rvDnsApps");
            throw null;
        }
        mq mqVar = this.S;
        if (mqVar == null) {
            a40.H("dnsAppPickerAdapter");
            throw null;
        }
        recyclerView11.setAdapter(mqVar);
        RecyclerView recyclerView12 = this.N;
        if (recyclerView12 == null) {
            a40.H("rvDnsApps");
            throw null;
        }
        recyclerView12.setNestedScrollingEnabled(true);
        RecyclerView recyclerView13 = this.N;
        if (recyclerView13 == null) {
            a40.H("rvDnsApps");
            throw null;
        }
        recyclerView13.setOnTouchListener(new View.OnTouchListener() { // from class: yq
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View v, MotionEvent v2) {
                /*
                    this = this;
                    int r4 = r1
                    r0 = 3
                    r1 = 2
                    r2 = 1
                    r3 = 0
                    switch(r4) {
                        case 0: goto L2c;
                        default: goto L9;
                    }
                L9:
                    mk r4 = com.kiberportal.lite.DnsSettingsActivity.d0
                    int r4 = r6.getActionMasked()
                    if (r4 == 0) goto L22
                    if (r4 == r2) goto L18
                    if (r4 == r1) goto L22
                    if (r4 == r0) goto L18
                    goto L2b
                L18:
                    android.view.ViewParent r4 = r5.getParent()
                    if (r4 == 0) goto L2b
                    r4.requestDisallowInterceptTouchEvent(r3)
                    goto L2b
                L22:
                    android.view.ViewParent r4 = r5.getParent()
                    if (r4 == 0) goto L2b
                    r4.requestDisallowInterceptTouchEvent(r2)
                L2b:
                    return r3
                L2c:
                    mk r4 = com.kiberportal.lite.DnsSettingsActivity.d0
                    int r4 = r6.getActionMasked()
                    if (r4 == 0) goto L45
                    if (r4 == r2) goto L3b
                    if (r4 == r1) goto L45
                    if (r4 == r0) goto L3b
                    goto L4e
                L3b:
                    android.view.ViewParent r4 = r5.getParent()
                    if (r4 == 0) goto L4e
                    r4.requestDisallowInterceptTouchEvent(r3)
                    goto L4e
                L45:
                    android.view.ViewParent r4 = r5.getParent()
                    if (r4 == 0) goto L4e
                    r4.requestDisallowInterceptTouchEvent(r2)
                L4e:
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.yq.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        Switch r1 = this.C;
        if (r1 == null) {
            a40.H("swGlobalDns");
            throw null;
        }
        TextView textView = this.E;
        if (textView == null) {
            a40.H("btnAddDnsRule");
            throw null;
        }
        TextView textView2 = this.F;
        if (textView2 == null) {
            a40.H("btnResetDnsRules");
            throw null;
        }
        TextView textView3 = this.L;
        if (textView3 == null) {
            a40.H("btnPickApp");
            throw null;
        }
        Switch r14 = this.J;
        if (r14 == null) {
            a40.H("swAppOverride");
            throw null;
        }
        View[] viewArr = {r1, textView, textView2, textView3, r14};
        UiModeManager uiModeManager = (UiModeManager) kk.b(this, UiModeManager.class);
        if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
            for (int i4 = 0; i4 < 5; i4++) {
                View view = viewArr[i4];
                view.setFocusable(true);
                view.setFocusableInTouchMode(false);
                if (Build.VERSION.SDK_INT >= 26) {
                    view.setDefaultFocusHighlightEnabled(false);
                }
                view.setOnFocusChangeListener(new w11());
            }
        }
        Switch r12 = this.C;
        if (r12 == null) {
            a40.H("swGlobalDns");
            throw null;
        }
        r12.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: er
            public final /* synthetic */ DnsSettingsActivity b;

            {
                this.b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i5 = i;
                DnsSettingsActivity dnsSettingsActivity = this.b;
                switch (i5) {
                    case 0:
                        if (!dnsSettingsActivity.X && dnsSettingsActivity.t("переключатель цепочки имён")) {
                            dnsSettingsActivity.A();
                            dnsSettingsActivity.v();
                            dnsSettingsActivity.w(z ? "цепочка имён включена" : "цепочка имён выключена");
                            break;
                        }
                        break;
                    case 1:
                        if (!dnsSettingsActivity.X) {
                            dnsSettingsActivity.A();
                            dnsSettingsActivity.v();
                            break;
                        }
                        break;
                    default:
                        if (!dnsSettingsActivity.X) {
                            dnsSettingsActivity.v();
                            break;
                        }
                        break;
                }
            }
        });
        TextView textView4 = this.E;
        if (textView4 == null) {
            a40.H("btnAddDnsRule");
            throw null;
        }
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: fr
            public final /* synthetic */ DnsSettingsActivity e;

            {
                this.e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i5 = i;
                ok okVar = null;
                int i6 = 0;
                DnsSettingsActivity dnsSettingsActivity = this.e;
                switch (i5) {
                    case 0:
                        mk mkVar = DnsSettingsActivity.d0;
                        dnsSettingsActivity.B(null);
                        return;
                    case 1:
                        mk mkVar2 = DnsSettingsActivity.d0;
                        if (dnsSettingsActivity.t("сброс к умолчаниям")) {
                            ir irVar = new ir((Context) dnsSettingsActivity);
                            w2 w2Var = (w2) irVar.e;
                            w2Var.d = "Вернуть исходный список?";
                            w2Var.f = "Цепочка заменится штатной: наш узел, затем Comss, GeoHide, Xbox, Cloudflare и Google — все шифрованные, — и последней ступенью открытый узел оператора. Ваши строки и их порядок пропадут.";
                            irVar.i("Вернуть", new ar(dnsSettingsActivity, i6));
                            w2Var.i = "Отмена";
                            irVar.j();
                            return;
                        }
                        return;
                    default:
                        if (!pw0.s0(dnsSettingsActivity.Y)) {
                            tf tfVar = dnsSettingsActivity.B;
                            if (tfVar == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tv0 tv0VarN0 = tfVar.n0();
                            if (tv0VarN0 != null) {
                                tf tfVar2 = dnsSettingsActivity.B;
                                if (tfVar2 == null) {
                                    a40.H("clientData");
                                    throw null;
                                }
                                tfVar2.b5(tv0VarN0.a);
                                tf tfVar3 = dnsSettingsActivity.B;
                                if (tfVar3 == null) {
                                    a40.H("clientData");
                                    throw null;
                                }
                                tfVar3.a5(tv0VarN0.b);
                                tf tfVar4 = dnsSettingsActivity.B;
                                if (tfVar4 == null) {
                                    a40.H("clientData");
                                    throw null;
                                }
                                tfVar4.b.edit().remove("dns_exclusive_restore_mode").remove("dns_exclusive_restore_apps").remove("dns_exclusive_restore_target").commit();
                            }
                            dnsSettingsActivity.Y = "";
                            dnsSettingsActivity.Z = "";
                            dnsSettingsActivity.u();
                            dnsSettingsActivity.z();
                            dnsSettingsActivity.v();
                            dnsSettingsActivity.C();
                            Toast.makeText(dnsSettingsActivity, "Имена для пакета сняты.", 1).show();
                            dnsSettingsActivity.x();
                            return;
                        }
                        RecyclerView recyclerView14 = dnsSettingsActivity.N;
                        if (recyclerView14 == null) {
                            a40.H("rvDnsApps");
                            throw null;
                        }
                        if (recyclerView14.getVisibility() == 0) {
                            dnsSettingsActivity.u();
                            return;
                        }
                        cw0 cw0Var = dnsSettingsActivity.V;
                        if (cw0Var != null) {
                            cw0Var.i(null);
                        }
                        TextView textView5 = dnsSettingsActivity.L;
                        if (textView5 == null) {
                            a40.H("btnPickApp");
                            throw null;
                        }
                        textView5.setEnabled(false);
                        TextView textView6 = dnsSettingsActivity.L;
                        if (textView6 == null) {
                            a40.H("btnPickApp");
                            throw null;
                        }
                        textView6.setText("Загружаем пакеты...");
                        EditText editText = dnsSettingsActivity.M;
                        if (editText == null) {
                            a40.H("etAppSearch");
                            throw null;
                        }
                        editText.setVisibility(0);
                        RecyclerView recyclerView15 = dnsSettingsActivity.N;
                        if (recyclerView15 == null) {
                            a40.H("rvDnsApps");
                            throw null;
                        }
                        recyclerView15.setVisibility(0);
                        dnsSettingsActivity.V = c.C(dnsSettingsActivity.T, null, 0, new lr(dnsSettingsActivity, okVar, 2), 3);
                        return;
                }
            }
        });
        TextView textView5 = this.F;
        if (textView5 == null) {
            a40.H("btnResetDnsRules");
            throw null;
        }
        textView5.setOnClickListener(new View.OnClickListener(this) { // from class: fr
            public final /* synthetic */ DnsSettingsActivity e;

            {
                this.e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i5 = i2;
                ok okVar = null;
                int i6 = 0;
                DnsSettingsActivity dnsSettingsActivity = this.e;
                switch (i5) {
                    case 0:
                        mk mkVar = DnsSettingsActivity.d0;
                        dnsSettingsActivity.B(null);
                        return;
                    case 1:
                        mk mkVar2 = DnsSettingsActivity.d0;
                        if (dnsSettingsActivity.t("сброс к умолчаниям")) {
                            ir irVar = new ir((Context) dnsSettingsActivity);
                            w2 w2Var = (w2) irVar.e;
                            w2Var.d = "Вернуть исходный список?";
                            w2Var.f = "Цепочка заменится штатной: наш узел, затем Comss, GeoHide, Xbox, Cloudflare и Google — все шифрованные, — и последней ступенью открытый узел оператора. Ваши строки и их порядок пропадут.";
                            irVar.i("Вернуть", new ar(dnsSettingsActivity, i6));
                            w2Var.i = "Отмена";
                            irVar.j();
                            return;
                        }
                        return;
                    default:
                        if (!pw0.s0(dnsSettingsActivity.Y)) {
                            tf tfVar = dnsSettingsActivity.B;
                            if (tfVar == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tv0 tv0VarN0 = tfVar.n0();
                            if (tv0VarN0 != null) {
                                tf tfVar2 = dnsSettingsActivity.B;
                                if (tfVar2 == null) {
                                    a40.H("clientData");
                                    throw null;
                                }
                                tfVar2.b5(tv0VarN0.a);
                                tf tfVar3 = dnsSettingsActivity.B;
                                if (tfVar3 == null) {
                                    a40.H("clientData");
                                    throw null;
                                }
                                tfVar3.a5(tv0VarN0.b);
                                tf tfVar4 = dnsSettingsActivity.B;
                                if (tfVar4 == null) {
                                    a40.H("clientData");
                                    throw null;
                                }
                                tfVar4.b.edit().remove("dns_exclusive_restore_mode").remove("dns_exclusive_restore_apps").remove("dns_exclusive_restore_target").commit();
                            }
                            dnsSettingsActivity.Y = "";
                            dnsSettingsActivity.Z = "";
                            dnsSettingsActivity.u();
                            dnsSettingsActivity.z();
                            dnsSettingsActivity.v();
                            dnsSettingsActivity.C();
                            Toast.makeText(dnsSettingsActivity, "Имена для пакета сняты.", 1).show();
                            dnsSettingsActivity.x();
                            return;
                        }
                        RecyclerView recyclerView14 = dnsSettingsActivity.N;
                        if (recyclerView14 == null) {
                            a40.H("rvDnsApps");
                            throw null;
                        }
                        if (recyclerView14.getVisibility() == 0) {
                            dnsSettingsActivity.u();
                            return;
                        }
                        cw0 cw0Var = dnsSettingsActivity.V;
                        if (cw0Var != null) {
                            cw0Var.i(null);
                        }
                        TextView textView52 = dnsSettingsActivity.L;
                        if (textView52 == null) {
                            a40.H("btnPickApp");
                            throw null;
                        }
                        textView52.setEnabled(false);
                        TextView textView6 = dnsSettingsActivity.L;
                        if (textView6 == null) {
                            a40.H("btnPickApp");
                            throw null;
                        }
                        textView6.setText("Загружаем пакеты...");
                        EditText editText = dnsSettingsActivity.M;
                        if (editText == null) {
                            a40.H("etAppSearch");
                            throw null;
                        }
                        editText.setVisibility(0);
                        RecyclerView recyclerView15 = dnsSettingsActivity.N;
                        if (recyclerView15 == null) {
                            a40.H("rvDnsApps");
                            throw null;
                        }
                        recyclerView15.setVisibility(0);
                        dnsSettingsActivity.V = c.C(dnsSettingsActivity.T, null, 0, new lr(dnsSettingsActivity, okVar, 2), 3);
                        return;
                }
            }
        });
        Switch r13 = this.J;
        if (r13 == null) {
            a40.H("swAppOverride");
            throw null;
        }
        r13.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: er
            public final /* synthetic */ DnsSettingsActivity b;

            {
                this.b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i5 = i2;
                DnsSettingsActivity dnsSettingsActivity = this.b;
                switch (i5) {
                    case 0:
                        if (!dnsSettingsActivity.X && dnsSettingsActivity.t("переключатель цепочки имён")) {
                            dnsSettingsActivity.A();
                            dnsSettingsActivity.v();
                            dnsSettingsActivity.w(z ? "цепочка имён включена" : "цепочка имён выключена");
                            break;
                        }
                        break;
                    case 1:
                        if (!dnsSettingsActivity.X) {
                            dnsSettingsActivity.A();
                            dnsSettingsActivity.v();
                            break;
                        }
                        break;
                    default:
                        if (!dnsSettingsActivity.X) {
                            dnsSettingsActivity.v();
                            break;
                        }
                        break;
                }
            }
        });
        Switch r15 = this.Q;
        if (r15 == null) {
            a40.H("swAppPlainFallback");
            throw null;
        }
        r15.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: er
            public final /* synthetic */ DnsSettingsActivity b;

            {
                this.b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i5 = i3;
                DnsSettingsActivity dnsSettingsActivity = this.b;
                switch (i5) {
                    case 0:
                        if (!dnsSettingsActivity.X && dnsSettingsActivity.t("переключатель цепочки имён")) {
                            dnsSettingsActivity.A();
                            dnsSettingsActivity.v();
                            dnsSettingsActivity.w(z ? "цепочка имён включена" : "цепочка имён выключена");
                            break;
                        }
                        break;
                    case 1:
                        if (!dnsSettingsActivity.X) {
                            dnsSettingsActivity.A();
                            dnsSettingsActivity.v();
                            break;
                        }
                        break;
                    default:
                        if (!dnsSettingsActivity.X) {
                            dnsSettingsActivity.v();
                            break;
                        }
                        break;
                }
            }
        });
        RadioGroup radioGroup = this.I;
        if (radioGroup == null) {
            a40.H("rgRouteMode");
            throw null;
        }
        radioGroup.setOnCheckedChangeListener(new gr(this, i));
        TextView textView6 = this.L;
        if (textView6 == null) {
            a40.H("btnPickApp");
            throw null;
        }
        textView6.setOnClickListener(new View.OnClickListener(this) { // from class: fr
            public final /* synthetic */ DnsSettingsActivity e;

            {
                this.e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i5 = i3;
                ok okVar = null;
                int i6 = 0;
                DnsSettingsActivity dnsSettingsActivity = this.e;
                switch (i5) {
                    case 0:
                        mk mkVar = DnsSettingsActivity.d0;
                        dnsSettingsActivity.B(null);
                        return;
                    case 1:
                        mk mkVar2 = DnsSettingsActivity.d0;
                        if (dnsSettingsActivity.t("сброс к умолчаниям")) {
                            ir irVar = new ir((Context) dnsSettingsActivity);
                            w2 w2Var = (w2) irVar.e;
                            w2Var.d = "Вернуть исходный список?";
                            w2Var.f = "Цепочка заменится штатной: наш узел, затем Comss, GeoHide, Xbox, Cloudflare и Google — все шифрованные, — и последней ступенью открытый узел оператора. Ваши строки и их порядок пропадут.";
                            irVar.i("Вернуть", new ar(dnsSettingsActivity, i6));
                            w2Var.i = "Отмена";
                            irVar.j();
                            return;
                        }
                        return;
                    default:
                        if (!pw0.s0(dnsSettingsActivity.Y)) {
                            tf tfVar = dnsSettingsActivity.B;
                            if (tfVar == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tv0 tv0VarN0 = tfVar.n0();
                            if (tv0VarN0 != null) {
                                tf tfVar2 = dnsSettingsActivity.B;
                                if (tfVar2 == null) {
                                    a40.H("clientData");
                                    throw null;
                                }
                                tfVar2.b5(tv0VarN0.a);
                                tf tfVar3 = dnsSettingsActivity.B;
                                if (tfVar3 == null) {
                                    a40.H("clientData");
                                    throw null;
                                }
                                tfVar3.a5(tv0VarN0.b);
                                tf tfVar4 = dnsSettingsActivity.B;
                                if (tfVar4 == null) {
                                    a40.H("clientData");
                                    throw null;
                                }
                                tfVar4.b.edit().remove("dns_exclusive_restore_mode").remove("dns_exclusive_restore_apps").remove("dns_exclusive_restore_target").commit();
                            }
                            dnsSettingsActivity.Y = "";
                            dnsSettingsActivity.Z = "";
                            dnsSettingsActivity.u();
                            dnsSettingsActivity.z();
                            dnsSettingsActivity.v();
                            dnsSettingsActivity.C();
                            Toast.makeText(dnsSettingsActivity, "Имена для пакета сняты.", 1).show();
                            dnsSettingsActivity.x();
                            return;
                        }
                        RecyclerView recyclerView14 = dnsSettingsActivity.N;
                        if (recyclerView14 == null) {
                            a40.H("rvDnsApps");
                            throw null;
                        }
                        if (recyclerView14.getVisibility() == 0) {
                            dnsSettingsActivity.u();
                            return;
                        }
                        cw0 cw0Var = dnsSettingsActivity.V;
                        if (cw0Var != null) {
                            cw0Var.i(null);
                        }
                        TextView textView52 = dnsSettingsActivity.L;
                        if (textView52 == null) {
                            a40.H("btnPickApp");
                            throw null;
                        }
                        textView52.setEnabled(false);
                        TextView textView62 = dnsSettingsActivity.L;
                        if (textView62 == null) {
                            a40.H("btnPickApp");
                            throw null;
                        }
                        textView62.setText("Загружаем пакеты...");
                        EditText editText = dnsSettingsActivity.M;
                        if (editText == null) {
                            a40.H("etAppSearch");
                            throw null;
                        }
                        editText.setVisibility(0);
                        RecyclerView recyclerView15 = dnsSettingsActivity.N;
                        if (recyclerView15 == null) {
                            a40.H("rvDnsApps");
                            throw null;
                        }
                        recyclerView15.setVisibility(0);
                        dnsSettingsActivity.V = c.C(dnsSettingsActivity.T, null, 0, new lr(dnsSettingsActivity, okVar, 2), 3);
                        return;
                }
            }
        });
        EditText editText = this.M;
        if (editText == null) {
            a40.H("etAppSearch");
            throw null;
        }
        editText.addTextChangedListener(new jr(this, 0));
        EditText editText2 = this.O;
        if (editText2 == null) {
            a40.H("etAppPrimary");
            throw null;
        }
        EditText editText3 = this.P;
        if (editText3 == null) {
            a40.H("etAppFallback");
            throw null;
        }
        Iterator it = jg.c0(editText2, editText3).iterator();
        while (it.hasNext()) {
            ((EditText) it.next()).addTextChangedListener(new jr(this, 1));
        }
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        mr mrVarO0 = tfVar.o0();
        iq iqVar = mrVarO0.g;
        this.c0 = mrVarO0;
        this.X = true;
        Switch r5 = this.C;
        if (r5 == null) {
            a40.H("swGlobalDns");
            throw null;
        }
        r5.setChecked(mrVarO0.a);
        String str = mrVarO0.f;
        nq.d.getClass();
        this.a0 = gq.p(str);
        Switch r16 = this.J;
        if (r16 == null) {
            a40.H("swAppOverride");
            throw null;
        }
        r16.setChecked(iqVar.a);
        this.Y = iqVar.b;
        this.Z = iqVar.c;
        EditText editText4 = this.P;
        if (editText4 == null) {
            a40.H("etAppFallback");
            throw null;
        }
        editText4.setText(iqVar.f);
        EditText editText5 = this.O;
        if (editText5 == null) {
            a40.H("etAppPrimary");
            throw null;
        }
        editText5.setText(iqVar.d);
        Switch r17 = this.Q;
        if (r17 == null) {
            a40.H("swAppPlainFallback");
            throw null;
        }
        r17.setChecked(iqVar.g);
        this.X = false;
        z();
        A();
        C();
        c.C(jc1.F(this), xp.b, 0, new lr(this, null, i), 2);
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        cw0 cw0Var = this.V;
        if (cw0Var != null) {
            cw0Var.i(null);
        }
        c.m(this.T);
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.U) {
            this.U = false;
            boolean z = os0.a;
            tf tfVar = this.B;
            if (tfVar == null) {
                a40.H("clientData");
                throw null;
            }
            if (!os0.j(this, tfVar)) {
                z80 z80Var = z80.a;
                z80.c("DNS-правила: сеанса нет — настройки применятся при подключении.");
                return;
            }
            tf tfVar2 = this.B;
            if (tfVar2 == null) {
                a40.H("clientData");
                throw null;
            }
            if (os0.b(this, tfVar2)) {
                return;
            }
            z80 z80Var2 = z80.a;
            z80.c("DNS-правила: применить к идущему сеансу не удалось — нужно переподключение.");
            Toast.makeText(this, "Цепочка имён записана, но к текущему сеансу не доехала — переподключите туннель.", 1).show();
        }
    }

    public final boolean t(String str) {
        if (this.b0) {
            return true;
        }
        z80 z80Var = z80.a;
        gg0.o("DNS-правила: список ещё читается, «", str, "» пропущено.");
        return false;
    }

    public final void u() {
        EditText editText = this.M;
        if (editText == null) {
            a40.H("etAppSearch");
            throw null;
        }
        editText.setVisibility(8);
        RecyclerView recyclerView = this.N;
        if (recyclerView == null) {
            a40.H("rvDnsApps");
            throw null;
        }
        recyclerView.setVisibility(8);
        EditText editText2 = this.M;
        if (editText2 == null) {
            a40.H("etAppSearch");
            throw null;
        }
        editText2.setText("");
        y();
    }

    public final void v() {
        mr mrVar = this.c0;
        Switch r2 = this.C;
        if (r2 == null) {
            a40.H("swGlobalDns");
            throw null;
        }
        boolean zIsChecked = r2.isChecked();
        String lowerCase = this.a0.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        Switch r3 = this.J;
        if (r3 == null) {
            a40.H("swAppOverride");
            throw null;
        }
        boolean zIsChecked2 = r3.isChecked();
        String str = this.Y;
        String str2 = this.Z;
        EditText editText = this.O;
        if (editText == null) {
            a40.H("etAppPrimary");
            throw null;
        }
        Editable text = editText.getText();
        String string = text != null ? text.toString() : null;
        String str3 = string == null ? "" : string;
        EditText editText2 = this.P;
        if (editText2 == null) {
            a40.H("etAppFallback");
            throw null;
        }
        Editable text2 = editText2.getText();
        String string2 = text2 != null ? text2.toString() : null;
        String str4 = string2 == null ? "" : string2;
        Switch r32 = this.Q;
        if (r32 == null) {
            a40.H("swAppPlainFallback");
            throw null;
        }
        mr mrVarA = mr.a(mrVar, zIsChecked, null, null, false, lowerCase, new iq(zIsChecked2, str, str2, str3, "", str4, r32.isChecked()), 30);
        this.c0 = mrVarA;
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        String strQ2 = tf.Q2(mrVarA.b, mrVarA.c);
        String strR2 = tf.R2(mrVarA.d);
        boolean z = mrVarA.e;
        String strS2 = tf.S2(mrVarA.f);
        iq iqVar = mrVarA.g;
        String string3 = pw0.L0(iqVar.b).toString();
        String string4 = pw0.L0(iqVar.c).toString();
        String strQ22 = tf.Q2(iqVar.d, iqVar.e);
        String strR22 = tf.R2(iqVar.f);
        boolean z2 = iqVar.g;
        boolean z3 = iqVar.a;
        string3.getClass();
        string4.getClass();
        mr mrVarA2 = mr.a(mrVarA, false, strQ2, strR2, z, strS2, new iq(z3, string3, string4, strQ22, "", strR22, z2), 1);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("global_enabled", mrVarA2.a);
        jSONObject.put("global_primary_dns", mrVarA2.b);
        jSONObject.put("global_secondary_dns", mrVarA2.c);
        jSONObject.put("global_encrypted_fallback", mrVarA2.d);
        jSONObject.put("allow_plain_fallback", mrVarA2.e);
        jSONObject.put("route_mode", mrVarA2.f);
        JSONObject jSONObject2 = new JSONObject();
        iq iqVar2 = mrVarA2.g;
        jSONObject2.put("enabled", iqVar2.a);
        jSONObject2.put("package_name", iqVar2.b);
        jSONObject2.put("app_label", iqVar2.c);
        jSONObject2.put("primary_dns", iqVar2.d);
        jSONObject2.put("secondary_dns", iqVar2.e);
        jSONObject2.put("encrypted_fallback", iqVar2.f);
        jSONObject2.put("allow_plain_fallback", iqVar2.g);
        jSONObject.put("app_override", jSONObject2);
        String string5 = jSONObject.toString();
        string5.getClass();
        tfVar.b.edit().putString("dns_settings_json", string5).apply();
        this.U = true;
        C();
    }

    public final void w(String str) {
        if (this.b0) {
            uq uqVar = this.G;
            if (uqVar == null) {
                a40.H("dnsRuleAdapter");
                throw null;
            }
            List listM0 = ig.M0(uqVar.g);
            nq nqVar = this.a0;
            Switch r2 = this.C;
            if (r2 == null) {
                a40.H("swGlobalDns");
                throw null;
            }
            vq vqVar = new vq(listM0, nqVar, r2.isChecked());
            this.U = true;
            c.C(d0, null, 0, new kj(getApplicationContext(), vqVar, str, this, null, 3), 3);
        }
    }

    public final void x() {
        Object rq0Var;
        tf tfVar;
        this.U = false;
        try {
            boolean z = os0.a;
            tfVar = this.B;
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        ym.K(this, os0.d(this, tfVar));
        rq0Var = r21.a;
        if (sq0.a(rq0Var) != null) {
            Toast.makeText(this, "Параметры сохранены. Переподключите туннель, если режим не применился сразу.", 1).show();
        }
    }

    public final void y() {
        String str;
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        tfVar.m0();
        Switch r0 = this.J;
        if (r0 == null) {
            a40.H("swAppOverride");
            throw null;
        }
        boolean zIsChecked = r0.isChecked();
        boolean zS0 = pw0.s0(this.Y);
        TextView textView = this.L;
        if (textView == null) {
            a40.H("btnPickApp");
            throw null;
        }
        textView.setEnabled(zIsChecked || !zS0);
        TextView textView2 = this.L;
        if (textView2 == null) {
            a40.H("btnPickApp");
            throw null;
        }
        if (textView2 == null) {
            a40.H("btnPickApp");
            throw null;
        }
        textView2.setAlpha(textView2.isEnabled() ? 1.0f : 0.55f);
        TextView textView3 = this.L;
        if (textView3 == null) {
            a40.H("btnPickApp");
            throw null;
        }
        if (!zS0) {
            str = "Снять пакет";
        } else if (zIsChecked) {
            RecyclerView recyclerView = this.N;
            if (recyclerView == null) {
                a40.H("rvDnsApps");
                throw null;
            }
            str = recyclerView.getVisibility() == 0 ? "Скрыть список" : "Указать пакет";
        } else {
            str = "Включите имена для пакета";
        }
        textView3.setText(str);
    }

    public final void z() {
        String string;
        TextView textView = this.K;
        if (textView == null) {
            a40.H("tvSelectedApp");
            throw null;
        }
        if (pw0.s0(this.Y)) {
            string = "Пакет не указан";
        } else {
            StringBuilder sb = new StringBuilder("Пакет: ");
            String str = this.Z;
            if (pw0.s0(str)) {
                str = this.Y;
            }
            sb.append(str);
            string = sb.toString();
        }
        textView.setText(string);
    }
}
