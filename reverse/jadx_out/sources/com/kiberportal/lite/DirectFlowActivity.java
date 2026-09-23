package com.kiberportal.lite;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kiberportal.lite.DirectFlowActivity;
import defpackage.a40;
import defpackage.au;
import defpackage.b4;
import defpackage.br0;
import defpackage.bx0;
import defpackage.c;
import defpackage.c4;
import defpackage.e2;
import defpackage.e7;
import defpackage.e9;
import defpackage.g4;
import defpackage.ig;
import defpackage.j4;
import defpackage.jg;
import defpackage.jh0;
import defpackage.mk;
import defpackage.nf0;
import defpackage.np;
import defpackage.op;
import defpackage.os0;
import defpackage.pn;
import defpackage.pw0;
import defpackage.qp;
import defpackage.tf;
import defpackage.xp;
import defpackage.y90;
import defpackage.z80;
import go.kiberportal.gojni.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class DirectFlowActivity extends j4 {
    public static final /* synthetic */ int Q = 0;
    public tf B;
    public Switch C;
    public Switch D;
    public EditText E;
    public TextView F;
    public RecyclerView G;
    public qp H;
    public List I = au.d;
    public final LinkedHashSet J = new LinkedHashSet();
    public final LinkedHashSet K = new LinkedHashSet();
    public boolean L;
    public final mk M;
    public final Handler N;
    public boolean O;
    public final e2 P;

    public DirectFlowActivity() {
        bx0 bx0Var = new bx0();
        pn pnVar = xp.a;
        this.M = c.c(nf0.C(bx0Var, y90.a));
        this.N = new Handler(Looper.getMainLooper());
        this.P = new e2(7, this);
    }

    public static /* synthetic */ void w(DirectFlowActivity directFlowActivity) {
        EditText editText = directFlowActivity.E;
        if (editText == null) {
            a40.H("etSearch");
            throw null;
        }
        Editable text = editText.getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        directFlowActivity.v(string);
    }

    @Override // defpackage.j4, androidx.activity.a, defpackage.lh, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        z80 z80Var = z80.a;
        z80.g(this);
        setContentView(R.layout.activity_direct_flow);
        Set set = jh0.a;
        View viewFindViewById = findViewById(android.R.id.content);
        viewFindViewById.getClass();
        jh0.a(viewFindViewById);
        tf tfVar = new tf(this);
        this.B = tfVar;
        Set setJ0 = tfVar.j0();
        LinkedHashSet linkedHashSet = this.J;
        linkedHashSet.addAll(setJ0);
        tf tfVar2 = this.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        this.K.addAll(tfVar2.k0());
        View viewFindViewById2 = findViewById(R.id.sw_direct_russian);
        viewFindViewById2.getClass();
        this.C = (Switch) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.sw_direct_show_system);
        viewFindViewById3.getClass();
        this.D = (Switch) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.et_direct_search);
        viewFindViewById4.getClass();
        this.E = (EditText) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.tv_direct_summary);
        viewFindViewById5.getClass();
        this.F = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.rv_direct_apps);
        viewFindViewById6.getClass();
        this.G = (RecyclerView) viewFindViewById6;
        final int i = 1;
        this.L = true;
        final int i2 = 0;
        this.H = new qp(new np(i2, this));
        RecyclerView recyclerView = this.G;
        if (recyclerView == null) {
            a40.H("rvApps");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        RecyclerView recyclerView2 = this.G;
        if (recyclerView2 == null) {
            a40.H("rvApps");
            throw null;
        }
        recyclerView2.setHasFixedSize(true);
        RecyclerView recyclerView3 = this.G;
        if (recyclerView3 == null) {
            a40.H("rvApps");
            throw null;
        }
        qp qpVar = this.H;
        if (qpVar == null) {
            a40.H("adapter");
            throw null;
        }
        recyclerView3.setAdapter(qpVar);
        tf tfVar3 = this.B;
        if (tfVar3 == null) {
            a40.H("clientData");
            throw null;
        }
        boolean zQ2 = tfVar3.q2();
        Switch r4 = this.C;
        if (r4 == null) {
            a40.H("swRussian");
            throw null;
        }
        r4.setChecked(zQ2);
        Switch r42 = this.D;
        if (r42 == null) {
            a40.H("swShowSystem");
            throw null;
        }
        tf tfVar4 = this.B;
        if (tfVar4 == null) {
            a40.H("clientData");
            throw null;
        }
        r42.setChecked(tfVar4.b.getBoolean("show_system_apps", false));
        s(zQ2);
        x();
        this.L = false;
        Switch r1 = this.C;
        if (r1 == null) {
            a40.H("swRussian");
            throw null;
        }
        r1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: mp
            public final /* synthetic */ DirectFlowActivity b;

            {
                this.b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i3 = i2;
                DirectFlowActivity directFlowActivity = this.b;
                switch (i3) {
                    case 0:
                        if (directFlowActivity.L) {
                            return;
                        }
                        tf tfVar5 = directFlowActivity.B;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        gg0.l(tfVar5.b, "russian_direct_apps_enabled", z);
                        Set set2 = jp.a;
                        du duVar = du.d;
                        jp.a = duVar;
                        jp.c = duVar;
                        jp.e = duVar;
                        jp.d = false;
                        jp.b = 0L;
                        directFlowActivity.s(z);
                        z80 z80Var2 = z80.a;
                        z80.c("DirectFlow: российский список → " + z);
                        directFlowActivity.u();
                        return;
                    default:
                        if (directFlowActivity.L) {
                            return;
                        }
                        tf tfVar6 = directFlowActivity.B;
                        if (tfVar6 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar6.b.edit().putBoolean("show_system_apps", z).commit();
                        DirectFlowActivity.w(directFlowActivity);
                        return;
                }
            }
        });
        Switch r12 = this.D;
        if (r12 == null) {
            a40.H("swShowSystem");
            throw null;
        }
        r12.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: mp
            public final /* synthetic */ DirectFlowActivity b;

            {
                this.b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i3 = i;
                DirectFlowActivity directFlowActivity = this.b;
                switch (i3) {
                    case 0:
                        if (directFlowActivity.L) {
                            return;
                        }
                        tf tfVar5 = directFlowActivity.B;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        gg0.l(tfVar5.b, "russian_direct_apps_enabled", z);
                        Set set2 = jp.a;
                        du duVar = du.d;
                        jp.a = duVar;
                        jp.c = duVar;
                        jp.e = duVar;
                        jp.d = false;
                        jp.b = 0L;
                        directFlowActivity.s(z);
                        z80 z80Var2 = z80.a;
                        z80.c("DirectFlow: российский список → " + z);
                        directFlowActivity.u();
                        return;
                    default:
                        if (directFlowActivity.L) {
                            return;
                        }
                        tf tfVar6 = directFlowActivity.B;
                        if (tfVar6 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar6.b.edit().putBoolean("show_system_apps", z).commit();
                        DirectFlowActivity.w(directFlowActivity);
                        return;
                }
            }
        });
        EditText editText = this.E;
        if (editText == null) {
            a40.H("etSearch");
            throw null;
        }
        editText.addTextChangedListener(new op(this, i2));
        g4 g4Var = g4.a;
        g4.f(this);
        List listE = g4.e(this, linkedHashSet);
        if (!listE.isEmpty()) {
            t(listE);
            this.I = listE;
            w(this);
            x();
        }
        c.C(this.M, null, 0, new b4(this, null), 3);
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.N.removeCallbacks(this.P);
        c.m(this.M);
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.O) {
            this.N.removeCallbacks(this.P);
            this.O = false;
            boolean z = os0.a;
            tf tfVar = this.B;
            if (tfVar == null) {
                a40.H("clientData");
                throw null;
            }
            if (os0.b(this, tfVar)) {
                return;
            }
            Toast.makeText(this, "Не удалось применить изменения к текущему сеансу", 1).show();
        }
    }

    public final void s(boolean z) {
        qp qpVar = this.H;
        if (qpVar == null) {
            a40.H("adapter");
            throw null;
        }
        if (qpVar.e != z) {
            qpVar.e = z;
            qpVar.a.b();
        }
        TextView textView = this.F;
        if (textView != null) {
            textView.setAlpha(z ? 1.0f : 0.45f);
        } else {
            a40.H("tvSummary");
            throw null;
        }
    }

    public final void t(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e7 e7Var = (e7) it.next();
            Set set = br0.a;
            String str = e7Var.a;
            boolean z = br0.a.contains(str) || br0.b.contains(str);
            e7Var.f = z;
            if (z) {
                e7Var.d = !this.K.contains(e7Var.a);
            }
        }
    }

    public final void u() {
        e2 e2Var = this.P;
        Handler handler = this.N;
        boolean z = os0.a;
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        if (os0.j(this, tfVar)) {
            handler.removeCallbacks(e2Var);
            this.O = true;
            handler.postDelayed(e2Var, 650L);
        }
    }

    public final void v(String str) {
        if (this.H == null) {
            return;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        boolean z = tfVar.b.getBoolean("show_system_apps", false);
        boolean zS0 = pw0.s0(lowerCase);
        List list = this.I;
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
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            e7 e7Var2 = (e7) obj2;
            if (z || !e7Var2.e || e7Var2.d || e7Var2.f) {
                arrayList2.add(obj2);
            }
        }
        List listG0 = ig.G0(arrayList2, new e9(20, new e9(21, new c4(12))));
        qp qpVar = this.H;
        if (qpVar == null) {
            a40.H("adapter");
            throw null;
        }
        qpVar.d = listG0;
        qpVar.a.b();
    }

    public final void x() {
        int i;
        List<e7> list = this.I;
        LinkedHashSet linkedHashSet = this.K;
        int i2 = 0;
        if (list == null || !list.isEmpty()) {
            i = 0;
            for (e7 e7Var : list) {
                if (e7Var.f && !linkedHashSet.contains(e7Var.a) && (i = i + 1) < 0) {
                    jg.f0();
                    throw null;
                }
            }
        } else {
            i = 0;
        }
        List<e7> list2 = this.I;
        if (list2 == null || !list2.isEmpty()) {
            for (e7 e7Var2 : list2) {
                if (e7Var2.f && linkedHashSet.contains(e7Var2.a) && (i2 = i2 + 1) < 0) {
                    jg.f0();
                    throw null;
                }
            }
        }
        String str = "Из списка: " + i + " · своих: " + this.J.size();
        TextView textView = this.F;
        if (textView == null) {
            a40.H("tvSummary");
            throw null;
        }
        if (i2 > 0) {
            str = str + " · снято: " + i2;
        }
        textView.setText(str);
    }
}
