package defpackage;

import android.content.ClipDescription;
import android.content.Context;
import android.database.Cursor;
import android.location.LocationManager;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.WorkDatabase_Impl;
import com.kiberportal.lite.WarpConfigsActivity;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pa1 implements p30 {
    public static pa1 e;
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final Object d;

    public pa1(WarpConfigsActivity warpConfigsActivity, String str) {
        this.a = 8;
        this.d = warpConfigsActivity;
        TextView textView = new TextView(warpConfigsActivity);
        textView.setPadding(48, 40, 48, 40);
        textView.setText(pw0.s0(str) ? "Загрузка подписки..." : gg0.s("Загрузка с ", str, "..."));
        this.b = textView;
        ir irVar = new ir(warpConfigsActivity);
        w2 w2Var = (w2) irVar.e;
        w2Var.d = "Импорт подписки";
        w2Var.q = textView;
        w2Var.l = false;
        a3 a3VarE = irVar.e();
        this.c = a3VarE;
        a3VarE.show();
    }

    @Override // defpackage.p30
    public ClipDescription a() {
        return (ClipDescription) this.c;
    }

    @Override // defpackage.p30
    public Object b() {
        return null;
    }

    @Override // defpackage.p30
    public Uri c() {
        return (Uri) this.b;
    }

    @Override // defpackage.p30
    public Uri e() {
        return (Uri) this.d;
    }

    public void f(View view, int i, boolean z) {
        RecyclerView recyclerView = ((fo0) this.b).a;
        int childCount = i < 0 ? recyclerView.getChildCount() : k(i);
        ((zd) this.c).e(childCount, z);
        if (z) {
            o(view);
        }
        recyclerView.addView(view, childCount);
        RecyclerView.J(view);
        ArrayList arrayList = recyclerView.D;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((m40) recyclerView.D.get(size)).getClass();
            }
        }
    }

    public void g(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = ((fo0) this.b).a;
        int childCount = i < 0 ? recyclerView.getChildCount() : k(i);
        ((zd) this.c).e(childCount, z);
        if (z) {
            o(view);
        }
        ep0 ep0VarJ = RecyclerView.J(view);
        if (ep0VarJ != null) {
            if (!ep0VarJ.k() && !ep0VarJ.p()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + ep0VarJ + recyclerView.z());
            }
            ep0VarJ.j &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public void h(int i) {
        ep0 ep0VarJ;
        int iK = k(i);
        ((zd) this.c).g(iK);
        RecyclerView recyclerView = ((fo0) this.b).a;
        View childAt = recyclerView.getChildAt(iK);
        if (childAt != null && (ep0VarJ = RecyclerView.J(childAt)) != null) {
            if (ep0VarJ.k() && !ep0VarJ.p()) {
                throw new IllegalArgumentException("called detach on an already detached child " + ep0VarJ + recyclerView.z());
            }
            ep0VarJ.a(256);
        }
        recyclerView.detachViewFromParent(iK);
    }

    public View i(int i) {
        return ((fo0) this.b).a.getChildAt(k(i));
    }

    public int j() {
        return ((fo0) this.b).a.getChildCount() - ((ArrayList) this.d).size();
    }

    public int k(int i) {
        zd zdVar = (zd) this.c;
        if (i < 0) {
            return -1;
        }
        int childCount = ((fo0) this.b).a.getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int iB = i - (i2 - zdVar.b(i2));
            if (iB == 0) {
                while (zdVar.d(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iB;
        }
        return -1;
    }

    public ArrayList l(String str) {
        vq0 vq0VarJ = vq0.j("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        vq0VarJ.r(str, 1);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(vq0VarJ);
        try {
            ArrayList arrayList = new ArrayList(cursorM.getCount());
            while (cursorM.moveToNext()) {
                arrayList.add(cursorM.getString(0));
            }
            return arrayList;
        } finally {
            cursorM.close();
            vq0VarJ.l();
        }
    }

    public View m(int i) {
        return ((fo0) this.b).a.getChildAt(i);
    }

    public int n() {
        return ((fo0) this.b).a.getChildCount();
    }

    public void o(View view) {
        ((ArrayList) this.d).add(view);
        fo0 fo0Var = (fo0) this.b;
        ep0 ep0VarJ = RecyclerView.J(view);
        if (ep0VarJ != null) {
            View view2 = ep0VarJ.a;
            RecyclerView recyclerView = fo0Var.a;
            int i = ep0VarJ.q;
            if (i != -1) {
                ep0VarJ.p = i;
            } else {
                WeakHashMap weakHashMap = w41.a;
                ep0VarJ.p = view2.getImportantForAccessibility();
            }
            if (recyclerView.M()) {
                ep0VarJ.q = 4;
                recyclerView.v0.add(ep0VarJ);
            } else {
                WeakHashMap weakHashMap2 = w41.a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    public void p(String str, Set set) {
        str.getClass();
        set.getClass();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            oa1 oa1Var = new oa1((String) it.next(), str);
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
            workDatabase_Impl.b();
            workDatabase_Impl.c();
            try {
                ((lo) this.c).p(oa1Var);
                workDatabase_Impl.p();
            } finally {
                workDatabase_Impl.k();
            }
        }
    }

    public boolean q(int i, vi viVar, sj sjVar) {
        ba baVar = (ba) this.c;
        int[] iArr = sjVar.p0;
        int[] iArr2 = sjVar.t;
        baVar.a = iArr[0];
        baVar.b = iArr[1];
        baVar.c = sjVar.q();
        baVar.d = sjVar.k();
        baVar.i = false;
        baVar.j = i;
        boolean z = baVar.a == 3;
        boolean z2 = baVar.b == 3;
        boolean z3 = z && sjVar.W > 0.0f;
        boolean z4 = z2 && sjVar.W > 0.0f;
        if (z3 && iArr2[0] == 4) {
            baVar.a = 1;
        }
        if (z4 && iArr2[1] == 4) {
            baVar.b = 1;
        }
        viVar.b(sjVar, baVar);
        sjVar.O(baVar.e);
        sjVar.L(baVar.f);
        sjVar.E = baVar.h;
        sjVar.I(baVar.g);
        baVar.j = 0;
        return baVar.i;
    }

    public void r(tj tjVar, int i, int i2, int i3) {
        tjVar.getClass();
        int i4 = tjVar.b0;
        int i5 = tjVar.c0;
        tjVar.b0 = 0;
        tjVar.c0 = 0;
        tjVar.O(i2);
        tjVar.L(i3);
        if (i4 < 0) {
            tjVar.b0 = 0;
        } else {
            tjVar.b0 = i4;
        }
        if (i5 < 0) {
            tjVar.c0 = 0;
        } else {
            tjVar.c0 = i5;
        }
        tj tjVar2 = (tj) this.d;
        tjVar2.t0 = i;
        tjVar2.U();
    }

    public void s(View view) {
        if (((ArrayList) this.d).remove(view)) {
            fo0 fo0Var = (fo0) this.b;
            ep0 ep0VarJ = RecyclerView.J(view);
            if (ep0VarJ != null) {
                RecyclerView recyclerView = fo0Var.a;
                int i = ep0VarJ.p;
                if (recyclerView.M()) {
                    ep0VarJ.q = i;
                    recyclerView.v0.add(ep0VarJ);
                } else {
                    View view2 = ep0VarJ.a;
                    WeakHashMap weakHashMap = w41.a;
                    view2.setImportantForAccessibility(i);
                }
                ep0VarJ.p = 0;
            }
        }
    }

    public void t(tj tjVar) {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        int size = tjVar.q0.size();
        for (int i = 0; i < size; i++) {
            sj sjVar = (sj) tjVar.q0.get(i);
            int[] iArr = sjVar.p0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(sjVar);
            }
        }
        tjVar.s0.b = true;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return ((zd) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.p30
    public void d() {
    }

    public /* synthetic */ pa1(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public pa1(WorkDatabase_Impl workDatabase_Impl) {
        this.a = 0;
        this.b = workDatabase_Impl;
        this.c = new lo(workDatabase_Impl, 6);
        this.d = new ux0(workDatabase_Impl, 20);
    }

    public pa1(int i) {
        this.a = 6;
        this.b = new long[i];
        this.c = new BitSet(i);
        this.d = new long[i];
    }

    public pa1(fo0 fo0Var) {
        this.a = 2;
        this.b = fo0Var;
        this.c = new zd();
        this.d = new ArrayList();
    }

    public pa1(Context context, LocationManager locationManager) {
        this.a = 7;
        this.d = new y11();
        this.b = context;
        this.c = locationManager;
    }

    public pa1(tj tjVar) {
        this.a = 1;
        this.b = new ArrayList();
        this.c = new ba();
        this.d = tjVar;
    }

    public pa1() {
        this.a = 3;
        this.b = new int[10];
        this.c = new int[10];
        this.d = new int[10];
    }
}
