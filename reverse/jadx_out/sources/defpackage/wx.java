package defpackage;

import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.b;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.a;
import go.kiberportal.gojni.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class wx {
    public n2 A;
    public n2 B;
    public ArrayDeque C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public ArrayList I;
    public ArrayList J;
    public ArrayList K;
    public yx L;
    public final z8 M;
    public boolean b;
    public ArrayList d;
    public ArrayList e;
    public b g;
    public final fa1 l;
    public final CopyOnWriteArrayList m;
    public final nx n;
    public final nx o;
    public final nx p;
    public final nx q;
    public final qx r;
    public int s;
    public jx t;
    public c u;
    public hx v;
    public hx w;
    public final rx x;
    public final gq y;
    public n2 z;
    public final ArrayList a = new ArrayList();
    public final vx0 c = new vx0(5);
    public final mx f = new mx(this);
    public final px h = new px(this);
    public final AtomicInteger i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());
    public final Map k = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v12, types: [nx] */
    /* JADX WARN: Type inference failed for: r0v13, types: [nx] */
    /* JADX WARN: Type inference failed for: r0v14, types: [nx] */
    /* JADX WARN: Type inference failed for: r0v15, types: [nx] */
    public wx() {
        Collections.synchronizedMap(new HashMap());
        this.l = new fa1(this);
        this.m = new CopyOnWriteArrayList();
        final int i = 0;
        this.n = new bk(this) { // from class: nx
            public final /* synthetic */ wx b;

            {
                this.b = this;
            }

            @Override // defpackage.bk
            public final void accept(Object obj) {
                int i2 = i;
                wx wxVar = this.b;
                switch (i2) {
                    case 0:
                        if (wxVar.H()) {
                            wxVar.h(false);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (wxVar.H() && num.intValue() == 80) {
                            wxVar.l(false);
                            break;
                        }
                        break;
                    case 2:
                        dd0 dd0Var = (dd0) obj;
                        if (wxVar.H()) {
                            boolean z = dd0Var.a;
                            wxVar.m(false);
                            break;
                        }
                        break;
                    default:
                        bh0 bh0Var = (bh0) obj;
                        if (wxVar.H()) {
                            boolean z2 = bh0Var.a;
                            wxVar.r(false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.o = new bk(this) { // from class: nx
            public final /* synthetic */ wx b;

            {
                this.b = this;
            }

            @Override // defpackage.bk
            public final void accept(Object obj) {
                int i22 = i2;
                wx wxVar = this.b;
                switch (i22) {
                    case 0:
                        if (wxVar.H()) {
                            wxVar.h(false);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (wxVar.H() && num.intValue() == 80) {
                            wxVar.l(false);
                            break;
                        }
                        break;
                    case 2:
                        dd0 dd0Var = (dd0) obj;
                        if (wxVar.H()) {
                            boolean z = dd0Var.a;
                            wxVar.m(false);
                            break;
                        }
                        break;
                    default:
                        bh0 bh0Var = (bh0) obj;
                        if (wxVar.H()) {
                            boolean z2 = bh0Var.a;
                            wxVar.r(false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i3 = 2;
        this.p = new bk(this) { // from class: nx
            public final /* synthetic */ wx b;

            {
                this.b = this;
            }

            @Override // defpackage.bk
            public final void accept(Object obj) {
                int i22 = i3;
                wx wxVar = this.b;
                switch (i22) {
                    case 0:
                        if (wxVar.H()) {
                            wxVar.h(false);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (wxVar.H() && num.intValue() == 80) {
                            wxVar.l(false);
                            break;
                        }
                        break;
                    case 2:
                        dd0 dd0Var = (dd0) obj;
                        if (wxVar.H()) {
                            boolean z = dd0Var.a;
                            wxVar.m(false);
                            break;
                        }
                        break;
                    default:
                        bh0 bh0Var = (bh0) obj;
                        if (wxVar.H()) {
                            boolean z2 = bh0Var.a;
                            wxVar.r(false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i4 = 3;
        this.q = new bk(this) { // from class: nx
            public final /* synthetic */ wx b;

            {
                this.b = this;
            }

            @Override // defpackage.bk
            public final void accept(Object obj) {
                int i22 = i4;
                wx wxVar = this.b;
                switch (i22) {
                    case 0:
                        if (wxVar.H()) {
                            wxVar.h(false);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (wxVar.H() && num.intValue() == 80) {
                            wxVar.l(false);
                            break;
                        }
                        break;
                    case 2:
                        dd0 dd0Var = (dd0) obj;
                        if (wxVar.H()) {
                            boolean z = dd0Var.a;
                            wxVar.m(false);
                            break;
                        }
                        break;
                    default:
                        bh0 bh0Var = (bh0) obj;
                        if (wxVar.H()) {
                            boolean z2 = bh0Var.a;
                            wxVar.r(false);
                            break;
                        }
                        break;
                }
            }
        };
        this.r = new qx(this);
        this.s = -1;
        this.x = new rx(this);
        int i5 = 8;
        this.y = new gq(i5);
        this.C = new ArrayDeque();
        this.M = new z8(i5, this);
    }

    public static boolean F(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean G(hx hxVar) {
        hxVar.getClass();
        ArrayList arrayListJ = hxVar.w.c.j();
        int size = arrayListJ.size();
        boolean zG = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayListJ.get(i);
            i++;
            hx hxVar2 = (hx) obj;
            if (hxVar2 != null) {
                zG = G(hxVar2);
            }
            if (zG) {
                return true;
            }
        }
        return false;
    }

    public static boolean I(hx hxVar) {
        if (hxVar == null) {
            return true;
        }
        if (hxVar.E) {
            return hxVar.u == null || I(hxVar.x);
        }
        return false;
    }

    public static boolean J(hx hxVar) {
        if (hxVar == null) {
            return true;
        }
        wx wxVar = hxVar.u;
        return hxVar == wxVar.w && J(wxVar.v);
    }

    public static void Y(hx hxVar) {
        if (F(2)) {
            Log.v("FragmentManager", "show: " + hxVar);
        }
        if (hxVar.B) {
            hxVar.B = false;
            hxVar.L = !hxVar.L;
        }
    }

    public final hx A(int i) {
        vx0 vx0Var = this.c;
        ArrayList arrayList = (ArrayList) vx0Var.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            hx hxVar = (hx) arrayList.get(size);
            if (hxVar != null && hxVar.y == i) {
                return hxVar;
            }
        }
        for (a aVar : ((HashMap) vx0Var.f).values()) {
            if (aVar != null) {
                hx hxVar2 = aVar.c;
                if (hxVar2.y == i) {
                    return hxVar2;
                }
            }
        }
        return null;
    }

    public final ViewGroup B(hx hxVar) {
        ViewGroup viewGroup = hxVar.G;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (hxVar.z <= 0 || !this.u.I()) {
            return null;
        }
        View viewH = this.u.H(hxVar.z);
        if (viewH instanceof ViewGroup) {
            return (ViewGroup) viewH;
        }
        return null;
    }

    public final rx C() {
        hx hxVar = this.v;
        return hxVar != null ? hxVar.u.C() : this.x;
    }

    public final gq D() {
        hx hxVar = this.v;
        return hxVar != null ? hxVar.u.D() : this.y;
    }

    public final void E(hx hxVar) {
        if (F(2)) {
            Log.v("FragmentManager", "hide: " + hxVar);
        }
        if (hxVar.B) {
            return;
        }
        hxVar.B = true;
        hxVar.L = true ^ hxVar.L;
        X(hxVar);
    }

    public final boolean H() {
        hx hxVar = this.v;
        if (hxVar == null) {
            return true;
        }
        return hxVar.v != null && hxVar.n && hxVar.j().H();
    }

    public final void K(int i, boolean z) {
        jx jxVar;
        if (this.t == null && i != -1) {
            s7.q("No activity");
            return;
        }
        if (z || i != this.s) {
            this.s = i;
            vx0 vx0Var = this.c;
            HashMap map = (HashMap) vx0Var.f;
            ArrayList arrayList = (ArrayList) vx0Var.e;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                a aVar = (a) map.get(((hx) obj).h);
                if (aVar != null) {
                    aVar.k();
                }
            }
            for (a aVar2 : map.values()) {
                if (aVar2 != null) {
                    aVar2.k();
                    hx hxVar = aVar2.c;
                    if (hxVar.o && !hxVar.n()) {
                        vx0Var.o(aVar2);
                    }
                }
            }
            Z();
            if (this.D && (jxVar = this.t) != null && this.s == 7) {
                jxVar.y.invalidateOptionsMenu();
                this.D = false;
            }
        }
    }

    public final void L() {
        if (this.t == null) {
            return;
        }
        this.E = false;
        this.F = false;
        this.L.h = false;
        for (hx hxVar : this.c.k()) {
            if (hxVar != null) {
                hxVar.w.L();
            }
        }
    }

    public final boolean M() {
        return N(-1, 0);
    }

    public final boolean N(int i, int i2) {
        y(false);
        x(true);
        hx hxVar = this.w;
        if (hxVar != null && i < 0 && hxVar.g().M()) {
            return true;
        }
        boolean zO = O(this.I, this.J, i, i2);
        if (zO) {
            this.b = true;
            try {
                Q(this.I, this.J);
            } finally {
                d();
            }
        }
        b0();
        u();
        ((HashMap) this.c.f).values().removeAll(Collections.singleton(null));
        return zO;
    }

    public final boolean O(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        ArrayList arrayList3 = this.d;
        int size = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i < 0) {
                size = z ? 0 : this.d.size() - 1;
            } else {
                int size2 = this.d.size() - 1;
                while (size2 >= 0) {
                    h9 h9Var = (h9) this.d.get(size2);
                    if (i >= 0 && i == h9Var.r) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z) {
                    size = size2;
                    while (size > 0) {
                        h9 h9Var2 = (h9) this.d.get(size - 1);
                        if (i < 0 || i != h9Var2.r) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.d.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.d.size() - 1; size3 >= size; size3--) {
            arrayList.add((h9) this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void P(hx hxVar) {
        if (F(2)) {
            Log.v("FragmentManager", "remove: " + hxVar + " nesting=" + hxVar.t);
        }
        boolean zN = hxVar.n();
        if (hxVar.C && zN) {
            return;
        }
        vx0 vx0Var = this.c;
        synchronized (((ArrayList) vx0Var.e)) {
            ((ArrayList) vx0Var.e).remove(hxVar);
        }
        hxVar.n = false;
        if (G(hxVar)) {
            this.D = true;
        }
        hxVar.o = true;
        X(hxVar);
    }

    public final void Q(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            s7.q("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((h9) arrayList.get(i)).o) {
                if (i2 != i) {
                    z(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((h9) arrayList.get(i2)).o) {
                        i2++;
                    }
                }
                z(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            z(arrayList, arrayList2, i2, size);
        }
    }

    public final void R(Parcelable parcelable) {
        fa1 fa1Var;
        int i;
        boolean z;
        int i2;
        a aVar;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.t.v.getClassLoader());
                this.k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.t.v.getClassLoader());
                arrayList.add((cy) bundle.getParcelable("state"));
            }
        }
        vx0 vx0Var = this.c;
        HashMap map = (HashMap) vx0Var.g;
        HashMap map2 = (HashMap) vx0Var.f;
        map.clear();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            cy cyVar = (cy) obj;
            map.put(cyVar.e, cyVar);
        }
        xx xxVar = (xx) bundle3.getParcelable("state");
        if (xxVar == null) {
            return;
        }
        map2.clear();
        ArrayList arrayList2 = xxVar.d;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (true) {
            fa1Var = this.l;
            i = 2;
            if (i4 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i4);
            i4++;
            cy cyVar2 = (cy) ((HashMap) vx0Var.g).remove((String) obj2);
            if (cyVar2 != null) {
                hx hxVar = (hx) this.L.c.get(cyVar2.e);
                if (hxVar != null) {
                    if (F(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + hxVar);
                    }
                    aVar = new a(fa1Var, vx0Var, hxVar, cyVar2);
                } else {
                    aVar = new a(this.l, this.c, this.t.v.getClassLoader(), C(), cyVar2);
                }
                hx hxVar2 = aVar.c;
                hxVar2.u = this;
                if (F(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + hxVar2.h + "): " + hxVar2);
                }
                aVar.m(this.t.v.getClassLoader());
                vx0Var.n(aVar);
                aVar.e = this.s;
            }
        }
        yx yxVar = this.L;
        yxVar.getClass();
        ArrayList arrayList3 = new ArrayList(yxVar.c.values());
        int size3 = arrayList3.size();
        int i5 = 0;
        while (true) {
            z = true;
            if (i5 >= size3) {
                break;
            }
            Object obj3 = arrayList3.get(i5);
            i5++;
            hx hxVar3 = (hx) obj3;
            if (map2.get(hxVar3.h) == null) {
                if (F(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + hxVar3 + " that was not found in the set of active Fragments " + xxVar.d);
                }
                this.L.d(hxVar3);
                hxVar3.u = this;
                a aVar2 = new a(fa1Var, vx0Var, hxVar3);
                aVar2.e = 1;
                aVar2.k();
                hxVar3.o = true;
                aVar2.k();
            }
        }
        ArrayList arrayList4 = xxVar.e;
        ((ArrayList) vx0Var.e).clear();
        if (arrayList4 != null) {
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                String str3 = (String) obj4;
                hx hxVarE = vx0Var.e(str3);
                if (hxVarE == null) {
                    s7.q(gg0.s("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (F(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + hxVarE);
                }
                vx0Var.a(hxVarE);
            }
        }
        if (xxVar.f != null) {
            this.d = new ArrayList(xxVar.f.length);
            int i7 = 0;
            while (true) {
                i9[] i9VarArr = xxVar.f;
                if (i7 >= i9VarArr.length) {
                    break;
                }
                i9 i9Var = i9VarArr[i7];
                ArrayList arrayList5 = i9Var.e;
                h9 h9Var = new h9(this);
                int[] iArr = i9Var.d;
                int i8 = 0;
                int i9 = 0;
                while (i8 < iArr.length) {
                    fy fyVar = new fy();
                    int i10 = i8 + 1;
                    int i11 = i;
                    fyVar.a = iArr[i8];
                    if (F(i11)) {
                        Log.v("FragmentManager", "Instantiate " + h9Var + " op #" + i9 + " base fragment #" + iArr[i10]);
                    }
                    fyVar.h = a60.values()[i9Var.f[i9]];
                    fyVar.i = a60.values()[i9Var.g[i9]];
                    int i12 = i8 + 2;
                    fyVar.c = iArr[i10] != 0 ? z : false;
                    int i13 = iArr[i12];
                    fyVar.d = i13;
                    int i14 = iArr[i8 + 3];
                    fyVar.e = i14;
                    int i15 = i8 + 5;
                    int i16 = iArr[i8 + 4];
                    fyVar.f = i16;
                    i8 += 6;
                    int[] iArr2 = iArr;
                    int i17 = iArr2[i15];
                    fyVar.g = i17;
                    h9Var.b = i13;
                    h9Var.c = i14;
                    h9Var.d = i16;
                    h9Var.e = i17;
                    h9Var.b(fyVar);
                    i9++;
                    i = i11;
                    iArr = iArr2;
                    z = true;
                }
                int i18 = i;
                h9Var.f = i9Var.h;
                h9Var.h = i9Var.i;
                h9Var.g = true;
                h9Var.i = i9Var.k;
                h9Var.j = i9Var.l;
                h9Var.k = i9Var.m;
                h9Var.l = i9Var.n;
                h9Var.m = i9Var.o;
                h9Var.n = i9Var.p;
                h9Var.o = i9Var.q;
                h9Var.r = i9Var.j;
                for (int i19 = 0; i19 < arrayList5.size(); i19++) {
                    String str4 = (String) arrayList5.get(i19);
                    if (str4 != null) {
                        ((fy) h9Var.a.get(i19)).b = vx0Var.e(str4);
                    }
                }
                h9Var.c(1);
                if (F(i18)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i7 + " (index " + h9Var.r + "): " + h9Var);
                    PrintWriter printWriter = new PrintWriter(new a90());
                    h9Var.d("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(h9Var);
                i7++;
                i = i18;
                z = true;
            }
            i2 = 0;
        } else {
            i2 = 0;
            this.d = null;
        }
        this.i.set(xxVar.g);
        String str5 = xxVar.h;
        if (str5 != null) {
            hx hxVarE2 = vx0Var.e(str5);
            this.w = hxVarE2;
            q(hxVarE2);
        }
        ArrayList arrayList6 = xxVar.i;
        if (arrayList6 != null) {
            while (i2 < arrayList6.size()) {
                this.j.put((String) arrayList6.get(i2), (j9) xxVar.j.get(i2));
                i2++;
            }
        }
        this.C = new ArrayDeque(xxVar.k);
    }

    public final Bundle S() {
        int i;
        ArrayList arrayList;
        i9[] i9VarArr;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = e().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            un unVar = (un) it.next();
            if (unVar.e) {
                if (F(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                unVar.e = false;
                unVar.c();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((un) it2.next()).e();
        }
        y(true);
        this.E = true;
        this.L.h = true;
        vx0 vx0Var = this.c;
        vx0Var.getClass();
        HashMap map = (HashMap) vx0Var.f;
        ArrayList arrayList2 = new ArrayList(map.size());
        Iterator it3 = map.values().iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            a aVar = (a) it3.next();
            if (aVar != null) {
                hx hxVar = aVar.c;
                cy cyVar = new cy(hxVar);
                if (hxVar.d <= -1 || cyVar.p != null) {
                    cyVar.p = hxVar.e;
                } else {
                    Bundle bundle2 = new Bundle();
                    hxVar.w(bundle2);
                    hxVar.S.c(bundle2);
                    bundle2.putParcelable("android:support:fragments", hxVar.w.S());
                    aVar.a.j(false);
                    Bundle bundle3 = bundle2.isEmpty() ? null : bundle2;
                    if (hxVar.H != null) {
                        aVar.o();
                    }
                    if (hxVar.f != null) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putSparseParcelableArray("android:view_state", hxVar.f);
                    }
                    if (hxVar.g != null) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putBundle("android:view_registry_state", hxVar.g);
                    }
                    if (!hxVar.J) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putBoolean("android:user_visible_hint", hxVar.J);
                    }
                    cyVar.p = bundle3;
                    if (hxVar.k != null) {
                        if (bundle3 == null) {
                            cyVar.p = new Bundle();
                        }
                        cyVar.p.putString("android:target_state", hxVar.k);
                        int i2 = hxVar.l;
                        if (i2 != 0) {
                            cyVar.p.putInt("android:target_req_state", i2);
                        }
                    }
                }
                arrayList2.add(hxVar.h);
                if (F(2)) {
                    Log.v("FragmentManager", "Saved state of " + hxVar + ": " + hxVar.e);
                }
            }
        }
        vx0 vx0Var2 = this.c;
        vx0Var2.getClass();
        ArrayList arrayList3 = new ArrayList(((HashMap) vx0Var2.g).values());
        if (!arrayList3.isEmpty()) {
            vx0 vx0Var3 = this.c;
            synchronized (((ArrayList) vx0Var3.e)) {
                try {
                    if (((ArrayList) vx0Var3.e).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) vx0Var3.e).size());
                        ArrayList arrayList4 = (ArrayList) vx0Var3.e;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj = arrayList4.get(i3);
                            i3++;
                            hx hxVar2 = (hx) obj;
                            arrayList.add(hxVar2.h);
                            if (F(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + hxVar2.h + "): " + hxVar2);
                            }
                        }
                    }
                } finally {
                }
            }
            ArrayList arrayList5 = this.d;
            if (arrayList5 == null || (size = arrayList5.size()) <= 0) {
                i9VarArr = null;
            } else {
                i9VarArr = new i9[size];
                for (int i4 = 0; i4 < size; i4++) {
                    i9VarArr[i4] = new i9((h9) this.d.get(i4));
                    if (F(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i4 + ": " + this.d.get(i4));
                    }
                }
            }
            xx xxVar = new xx();
            xxVar.h = null;
            ArrayList arrayList6 = new ArrayList();
            xxVar.i = arrayList6;
            ArrayList arrayList7 = new ArrayList();
            xxVar.j = arrayList7;
            xxVar.d = arrayList2;
            xxVar.e = arrayList;
            xxVar.f = i9VarArr;
            xxVar.g = this.i.get();
            hx hxVar3 = this.w;
            if (hxVar3 != null) {
                xxVar.h = hxVar3.h;
            }
            arrayList6.addAll(this.j.keySet());
            arrayList7.addAll(this.j.values());
            xxVar.k = new ArrayList(this.C);
            bundle.putParcelable("state", xxVar);
            for (String str : this.k.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.k.get(str));
            }
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj2 = arrayList3.get(i);
                i++;
                cy cyVar2 = (cy) obj2;
                Bundle bundle4 = new Bundle();
                bundle4.putParcelable("state", cyVar2);
                bundle.putBundle("fragment_" + cyVar2.e, bundle4);
            }
        } else if (F(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void T() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.t.w.removeCallbacks(this.M);
                    this.t.w.post(this.M);
                    b0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void U(hx hxVar, boolean z) {
        ViewGroup viewGroupB = B(hxVar);
        if (viewGroupB == null || !(viewGroupB instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupB).setDrawDisappearingViewsLast(!z);
    }

    public final void V(hx hxVar, a60 a60Var) {
        if (hxVar == this.c.e(hxVar.h) && (hxVar.v == null || hxVar.u == this)) {
            hxVar.O = a60Var;
        } else {
            s7.l("Fragment ", hxVar, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void W(hx hxVar) {
        if (hxVar != null) {
            if (hxVar != this.c.e(hxVar.h) || (hxVar.v != null && hxVar.u != this)) {
                s7.l("Fragment ", hxVar, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        hx hxVar2 = this.w;
        this.w = hxVar;
        q(hxVar2);
        q(this.w);
    }

    public final void X(hx hxVar) {
        ViewGroup viewGroupB = B(hxVar);
        if (viewGroupB != null) {
            gx gxVar = hxVar.K;
            if ((gxVar == null ? 0 : gxVar.e) + (gxVar == null ? 0 : gxVar.d) + (gxVar == null ? 0 : gxVar.c) + (gxVar == null ? 0 : gxVar.b) > 0) {
                if (viewGroupB.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupB.setTag(R.id.visible_removing_fragment_view_tag, hxVar);
                }
                hx hxVar2 = (hx) viewGroupB.getTag(R.id.visible_removing_fragment_view_tag);
                gx gxVar2 = hxVar.K;
                boolean z = gxVar2 != null ? gxVar2.a : false;
                if (hxVar2.K == null) {
                    return;
                }
                hxVar2.f().a = z;
            }
        }
    }

    public final void Z() {
        ArrayList arrayListI = this.c.i();
        int size = arrayListI.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListI.get(i);
            i++;
            a aVar = (a) obj;
            hx hxVar = aVar.c;
            if (hxVar.I) {
                if (this.b) {
                    this.H = true;
                } else {
                    hxVar.I = false;
                    aVar.k();
                }
            }
        }
    }

    public final a a(hx hxVar) {
        String str = hxVar.N;
        if (str != null) {
            ey.c(hxVar, str);
        }
        if (F(2)) {
            Log.v("FragmentManager", "add: " + hxVar);
        }
        a aVarF = f(hxVar);
        hxVar.u = this;
        vx0 vx0Var = this.c;
        vx0Var.n(aVarF);
        if (!hxVar.C) {
            vx0Var.a(hxVar);
            hxVar.o = false;
            if (hxVar.H == null) {
                hxVar.L = false;
            }
            if (G(hxVar)) {
                this.D = true;
            }
        }
        return aVarF;
    }

    public final void a0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new a90());
        jx jxVar = this.t;
        if (jxVar == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            jxVar.y.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(jx jxVar, c cVar, hx hxVar) {
        yx yxVar;
        if (this.t != null) {
            s7.q("Already attached");
            return;
        }
        this.t = jxVar;
        this.u = cVar;
        this.v = hxVar;
        CopyOnWriteArrayList copyOnWriteArrayList = this.m;
        if (hxVar != 0) {
            copyOnWriteArrayList.add(new sx(hxVar));
        } else if (jxVar != null) {
            copyOnWriteArrayList.add(jxVar);
        }
        if (this.v != null) {
            b0();
        }
        if (jxVar != null) {
            b bVarI = jxVar.y.i();
            this.g = bVarI;
            bVarI.a(hxVar != 0 ? hxVar : jxVar, this.h);
        }
        int i = 0;
        int i2 = 1;
        if (hxVar != 0) {
            yx yxVar2 = hxVar.u.L;
            HashMap map = yxVar2.d;
            yx yxVar3 = (yx) map.get(hxVar.h);
            if (yxVar3 == null) {
                yxVar3 = new yx(yxVar2.f);
                map.put(hxVar.h, yxVar3);
            }
            this.L = yxVar3;
        } else if (jxVar != null) {
            h51 h51VarD = jxVar.y.d();
            h51VarD.getClass();
            wl wlVar = wl.b;
            wlVar.getClass();
            String canonicalName = yx.class.getCanonicalName();
            if (canonicalName == null) {
                s7.h("Local and anonymous classes can not be ViewModels");
                return;
            }
            String strConcat = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
            LinkedHashMap linkedHashMap = h51VarD.a;
            f51 f51Var = (f51) linkedHashMap.get(strConcat);
            if (yx.class.isInstance(f51Var)) {
                f51Var.getClass();
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.putAll(wlVar.a);
                linkedHashMap2.put(vs.s, strConcat);
                try {
                    yxVar = new yx(true);
                } catch (AbstractMethodError unused) {
                    yxVar = new yx(true);
                }
                f51Var = yxVar;
                f51 f51Var2 = (f51) linkedHashMap.put(strConcat, f51Var);
                if (f51Var2 != null) {
                    f51Var2.a();
                }
            }
            this.L = (yx) f51Var;
        } else {
            this.L = new yx(false);
        }
        yx yxVar4 = this.L;
        yxVar4.h = this.E || this.F;
        this.c.h = yxVar4;
        jx jxVar2 = this.t;
        int i3 = 2;
        if (jxVar2 != null && hxVar == 0) {
            p4 p4VarA = jxVar2.a();
            p4VarA.e("android:support:fragments", new fh(i3, this));
            Bundle bundleC = p4VarA.c("android:support:fragments");
            if (bundleC != null) {
                R(bundleC);
            }
        }
        jx jxVar3 = this.t;
        if (jxVar3 != null) {
            hh hhVar = jxVar3.y.n;
            String strConcat2 = "FragmentManager:".concat(hxVar != 0 ? gg0.i(new StringBuilder(), hxVar.h, ":") : "");
            this.z = hhVar.d(strConcat2.concat("StartActivityForResult"), new l2(3), new ox(this, i2));
            this.A = hhVar.d(strConcat2.concat("StartIntentSenderForResult"), new l2(4), new ox(this, i3));
            this.B = hhVar.d(strConcat2.concat("RequestPermissions"), new l2(i2), new ox(this, i));
        }
        jx jxVar4 = this.t;
        if (jxVar4 != null) {
            jxVar4.y.g(this.n);
        }
        jx jxVar5 = this.t;
        if (jxVar5 != null) {
            jxVar5.y.p.add(this.o);
        }
        jx jxVar6 = this.t;
        if (jxVar6 != null) {
            jxVar6.y.r.add(this.p);
        }
        jx jxVar7 = this.t;
        if (jxVar7 != null) {
            jxVar7.y.s.add(this.q);
        }
        jx jxVar8 = this.t;
        if (jxVar8 == null || hxVar != 0) {
            return;
        }
        ga1 ga1Var = jxVar8.y.f;
        ((CopyOnWriteArrayList) ga1Var.b).add(this.r);
        ((Runnable) ga1Var.a).run();
    }

    public final void b0() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    px pxVar = this.h;
                    pxVar.a = true;
                    ry ryVar = pxVar.c;
                    if (ryVar != null) {
                        ryVar.b();
                    }
                    return;
                }
                px pxVar2 = this.h;
                ArrayList arrayList = this.d;
                pxVar2.a = (arrayList != null ? arrayList.size() : 0) > 0 && J(this.v);
                ry ryVar2 = pxVar2.c;
                if (ryVar2 != null) {
                    ryVar2.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(hx hxVar) {
        if (F(2)) {
            Log.v("FragmentManager", "attach: " + hxVar);
        }
        if (hxVar.C) {
            hxVar.C = false;
            if (hxVar.n) {
                return;
            }
            this.c.a(hxVar);
            if (F(2)) {
                Log.v("FragmentManager", "add from attach: " + hxVar);
            }
            if (G(hxVar)) {
                this.D = true;
            }
        }
    }

    public final void d() {
        this.b = false;
        this.J.clear();
        this.I.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        ArrayList arrayListI = this.c.i();
        int size = arrayListI.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListI.get(i);
            i++;
            ViewGroup viewGroup = ((a) obj).c.G;
            if (viewGroup != null) {
                hashSet.add(un.f(viewGroup, D()));
            }
        }
        return hashSet;
    }

    public final a f(hx hxVar) {
        String str = hxVar.h;
        vx0 vx0Var = this.c;
        a aVar = (a) ((HashMap) vx0Var.f).get(str);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(this.l, vx0Var, hxVar);
        aVar2.m(this.t.v.getClassLoader());
        aVar2.e = this.s;
        return aVar2;
    }

    public final void g(hx hxVar) {
        if (F(2)) {
            Log.v("FragmentManager", "detach: " + hxVar);
        }
        if (hxVar.C) {
            return;
        }
        hxVar.C = true;
        if (hxVar.n) {
            if (F(2)) {
                Log.v("FragmentManager", "remove from detach: " + hxVar);
            }
            vx0 vx0Var = this.c;
            synchronized (((ArrayList) vx0Var.e)) {
                ((ArrayList) vx0Var.e).remove(hxVar);
            }
            hxVar.n = false;
            if (G(hxVar)) {
                this.D = true;
            }
            X(hxVar);
        }
    }

    public final void h(boolean z) {
        if (z && this.t != null) {
            a0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (hx hxVar : this.c.k()) {
            if (hxVar != null) {
                hxVar.F = true;
                if (z) {
                    hxVar.w.h(true);
                }
            }
        }
    }

    public final boolean i() {
        if (this.s >= 1) {
            for (hx hxVar : this.c.k()) {
                if (hxVar != null) {
                    if (!hxVar.B ? hxVar.w.i() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean j() {
        if (this.s < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (hx hxVar : this.c.k()) {
            if (hxVar != null && I(hxVar)) {
                if (!hxVar.B ? hxVar.w.j() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(hxVar);
                    z = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                hx hxVar2 = (hx) this.e.get(i);
                if (arrayList == null || !arrayList.contains(hxVar2)) {
                    hxVar2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void k() {
        boolean zIsChangingConfigurations = true;
        this.G = true;
        y(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((un) it.next()).e();
        }
        jx jxVar = this.t;
        vx0 vx0Var = this.c;
        if (jxVar != null) {
            zIsChangingConfigurations = ((yx) vx0Var.h).g;
        } else {
            j4 j4Var = jxVar.v;
            if (j4Var != null) {
                zIsChangingConfigurations = true ^ j4Var.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it2 = this.j.values().iterator();
            while (it2.hasNext()) {
                ArrayList arrayList = ((j9) it2.next()).d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str = (String) obj;
                    yx yxVar = (yx) vx0Var.h;
                    yxVar.getClass();
                    if (F(3)) {
                        Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
                    }
                    yxVar.c(str);
                }
            }
        }
        t(-1);
        jx jxVar2 = this.t;
        if (jxVar2 != null) {
            jxVar2.y.p.remove(this.o);
        }
        jx jxVar3 = this.t;
        if (jxVar3 != null) {
            jxVar3.y.o.remove(this.n);
        }
        jx jxVar4 = this.t;
        if (jxVar4 != null) {
            jxVar4.y.r.remove(this.p);
        }
        jx jxVar5 = this.t;
        if (jxVar5 != null) {
            jxVar5.y.s.remove(this.q);
        }
        jx jxVar6 = this.t;
        if (jxVar6 != null) {
            ga1 ga1Var = jxVar6.y.f;
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ga1Var.b;
            qx qxVar = this.r;
            copyOnWriteArrayList.remove(qxVar);
            if (((HashMap) ga1Var.c).remove(qxVar) == null) {
                ((Runnable) ga1Var.a).run();
            } else {
                s7.m();
            }
        }
        this.t = null;
        this.u = null;
        this.v = null;
        if (this.g != null) {
            Iterator it3 = this.h.b.iterator();
            while (it3.hasNext()) {
                ((lc) it3.next()).cancel();
            }
            this.g = null;
        }
        n2 n2Var = this.z;
        if (n2Var != null) {
            n2Var.m.f(n2Var.l);
            n2 n2Var2 = this.A;
            n2Var2.m.f(n2Var2.l);
            n2 n2Var3 = this.B;
            n2Var3.m.f(n2Var3.l);
        }
    }

    public final void l(boolean z) {
        if (z && this.t != null) {
            a0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (hx hxVar : this.c.k()) {
            if (hxVar != null) {
                hxVar.F = true;
                if (z) {
                    hxVar.w.l(true);
                }
            }
        }
    }

    public final void m(boolean z) {
        if (z && this.t != null) {
            a0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (hx hxVar : this.c.k()) {
            if (hxVar != null && z) {
                hxVar.w.m(true);
            }
        }
    }

    public final void n() {
        ArrayList arrayListJ = this.c.j();
        int size = arrayListJ.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListJ.get(i);
            i++;
            hx hxVar = (hx) obj;
            if (hxVar != null) {
                hxVar.m();
                hxVar.w.n();
            }
        }
    }

    public final boolean o() {
        if (this.s >= 1) {
            for (hx hxVar : this.c.k()) {
                if (hxVar != null) {
                    if (!hxVar.B ? hxVar.w.o() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void p() {
        if (this.s < 1) {
            return;
        }
        for (hx hxVar : this.c.k()) {
            if (hxVar != null && !hxVar.B) {
                hxVar.w.p();
            }
        }
    }

    public final void q(hx hxVar) {
        if (hxVar != null) {
            if (hxVar != this.c.e(hxVar.h)) {
                return;
            }
            hxVar.u.getClass();
            boolean zJ = J(hxVar);
            Boolean bool = hxVar.m;
            if (bool == null || bool.booleanValue() != zJ) {
                hxVar.m = Boolean.valueOf(zJ);
                wx wxVar = hxVar.w;
                wxVar.b0();
                wxVar.q(wxVar.w);
            }
        }
    }

    public final void r(boolean z) {
        if (z && this.t != null) {
            a0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (hx hxVar : this.c.k()) {
            if (hxVar != null && z) {
                hxVar.w.r(true);
            }
        }
    }

    public final boolean s() {
        if (this.s < 1) {
            return false;
        }
        boolean z = false;
        for (hx hxVar : this.c.k()) {
            if (hxVar != null && I(hxVar)) {
                if (!hxVar.B ? hxVar.w.s() : false) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void t(int i) {
        try {
            this.b = true;
            for (a aVar : ((HashMap) this.c.f).values()) {
                if (aVar != null) {
                    aVar.e = i;
                }
            }
            K(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((un) it.next()).e();
            }
            this.b = false;
            y(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        hx hxVar = this.v;
        if (hxVar != null) {
            sb.append(hxVar.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.v)));
            sb.append("}");
        } else {
            jx jxVar = this.t;
            if (jxVar != null) {
                sb.append(jxVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.t)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u() {
        if (this.H) {
            this.H = false;
            Z();
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        c80 c80Var;
        String str2;
        String str3 = str + "    ";
        vx0 vx0Var = this.c;
        ArrayList arrayList = (ArrayList) vx0Var.e;
        String str4 = str + "    ";
        HashMap map = (HashMap) vx0Var.f;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (a aVar : map.values()) {
                printWriter.print(str);
                if (aVar != null) {
                    hx hxVar = aVar.c;
                    printWriter.println(hxVar);
                    hxVar.getClass();
                    printWriter.print(str4);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(hxVar.y));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(hxVar.z));
                    printWriter.print(" mTag=");
                    printWriter.println(hxVar.A);
                    printWriter.print(str4);
                    printWriter.print("mState=");
                    printWriter.print(hxVar.d);
                    printWriter.print(" mWho=");
                    printWriter.print(hxVar.h);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(hxVar.t);
                    printWriter.print(str4);
                    printWriter.print("mAdded=");
                    printWriter.print(hxVar.n);
                    printWriter.print(" mRemoving=");
                    printWriter.print(hxVar.o);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(hxVar.p);
                    printWriter.print(" mInLayout=");
                    printWriter.println(hxVar.q);
                    printWriter.print(str4);
                    printWriter.print("mHidden=");
                    printWriter.print(hxVar.B);
                    printWriter.print(" mDetached=");
                    printWriter.print(hxVar.C);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(hxVar.E);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(str4);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(hxVar.D);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(hxVar.J);
                    if (hxVar.u != null) {
                        printWriter.print(str4);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(hxVar.u);
                    }
                    if (hxVar.v != null) {
                        printWriter.print(str4);
                        printWriter.print("mHost=");
                        printWriter.println(hxVar.v);
                    }
                    if (hxVar.x != null) {
                        printWriter.print(str4);
                        printWriter.print("mParentFragment=");
                        printWriter.println(hxVar.x);
                    }
                    if (hxVar.i != null) {
                        printWriter.print(str4);
                        printWriter.print("mArguments=");
                        printWriter.println(hxVar.i);
                    }
                    if (hxVar.e != null) {
                        printWriter.print(str4);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(hxVar.e);
                    }
                    if (hxVar.f != null) {
                        printWriter.print(str4);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(hxVar.f);
                    }
                    if (hxVar.g != null) {
                        printWriter.print(str4);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(hxVar.g);
                    }
                    Object objE = hxVar.j;
                    if (objE == null) {
                        wx wxVar = hxVar.u;
                        objE = (wxVar == null || (str2 = hxVar.k) == null) ? null : wxVar.c.e(str2);
                    }
                    if (objE != null) {
                        printWriter.print(str4);
                        printWriter.print("mTarget=");
                        printWriter.print(objE);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(hxVar.l);
                    }
                    printWriter.print(str4);
                    printWriter.print("mPopDirection=");
                    gx gxVar = hxVar.K;
                    printWriter.println(gxVar == null ? false : gxVar.a);
                    gx gxVar2 = hxVar.K;
                    if ((gxVar2 == null ? 0 : gxVar2.b) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getEnterAnim=");
                        gx gxVar3 = hxVar.K;
                        printWriter.println(gxVar3 == null ? 0 : gxVar3.b);
                    }
                    gx gxVar4 = hxVar.K;
                    if ((gxVar4 == null ? 0 : gxVar4.c) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getExitAnim=");
                        gx gxVar5 = hxVar.K;
                        printWriter.println(gxVar5 == null ? 0 : gxVar5.c);
                    }
                    gx gxVar6 = hxVar.K;
                    if ((gxVar6 == null ? 0 : gxVar6.d) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getPopEnterAnim=");
                        gx gxVar7 = hxVar.K;
                        printWriter.println(gxVar7 == null ? 0 : gxVar7.d);
                    }
                    gx gxVar8 = hxVar.K;
                    if ((gxVar8 == null ? 0 : gxVar8.e) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getPopExitAnim=");
                        gx gxVar9 = hxVar.K;
                        printWriter.println(gxVar9 == null ? 0 : gxVar9.e);
                    }
                    if (hxVar.G != null) {
                        printWriter.print(str4);
                        printWriter.print("mContainer=");
                        printWriter.println(hxVar.G);
                    }
                    if (hxVar.H != null) {
                        printWriter.print(str4);
                        printWriter.print("mView=");
                        printWriter.println(hxVar.H);
                    }
                    if (hxVar.h() != null) {
                        h51 h51VarD = hxVar.d();
                        h51VarD.getClass();
                        wl wlVar = wl.b;
                        wlVar.getClass();
                        String canonicalName = c80.class.getCanonicalName();
                        if (canonicalName == null) {
                            s7.h("Local and anonymous classes can not be ViewModels");
                            return;
                        }
                        String strConcat = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
                        LinkedHashMap linkedHashMap = h51VarD.a;
                        f51 f51Var = (f51) linkedHashMap.get(strConcat);
                        if (c80.class.isInstance(f51Var)) {
                            f51Var.getClass();
                        } else {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap2.putAll(wlVar.a);
                            linkedHashMap2.put(vs.s, strConcat);
                            try {
                                c80Var = new c80();
                            } catch (AbstractMethodError unused) {
                                c80Var = new c80();
                            }
                            f51Var = c80Var;
                            f51 f51Var2 = (f51) linkedHashMap.put(strConcat, f51Var);
                            if (f51Var2 != null) {
                                f51Var2.a();
                            }
                        }
                        qv0 qv0Var = ((c80) f51Var).c;
                        if (qv0Var.f > 0) {
                            printWriter.print(str4);
                            printWriter.println("Loaders:");
                            if (qv0Var.f > 0) {
                                if (qv0Var.e[0] != null) {
                                    s7.m();
                                    return;
                                }
                                printWriter.print(str4);
                                printWriter.print("  #");
                                printWriter.print(qv0Var.d[0]);
                                printWriter.print(": ");
                                throw null;
                            }
                        }
                    }
                    printWriter.print(str4);
                    printWriter.println("Child " + hxVar.w + ":");
                    hxVar.w.v(str4.concat("  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                hx hxVar2 = (hx) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(hxVar2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                hx hxVar3 = (hx) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(hxVar3.toString());
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                h9 h9Var = (h9) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(h9Var.toString());
                h9Var.d(str3, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (ux) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.u);
        if (this.v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.E);
        printWriter.print(" mStopped=");
        printWriter.print(this.F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.G);
        if (this.D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.D);
        }
    }

    public final void w(ux uxVar, boolean z) {
        if (!z) {
            if (this.t == null) {
                if (this.G) {
                    s7.q("FragmentManager has been destroyed");
                    return;
                } else {
                    s7.q("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (this.E || this.F) {
                s7.q("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            try {
                if (this.t == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(uxVar);
                    T();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(boolean z) {
        if (this.b) {
            s7.q("FragmentManager is already executing transactions");
            return;
        }
        if (this.t == null) {
            if (this.G) {
                s7.q("FragmentManager has been destroyed");
                return;
            } else {
                s7.q("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.t.w.getLooper()) {
            s7.q("Must be called from main thread of fragment host");
            return;
        }
        if (!z && (this.E || this.F)) {
            s7.q("Can not perform this action after onSaveInstanceState");
        } else if (this.I == null) {
            this.I = new ArrayList();
            this.J = new ArrayList();
        }
    }

    public final boolean y(boolean z) {
        boolean zA;
        ArrayList arrayList;
        x(z);
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.I;
            ArrayList arrayList3 = this.J;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.a.size();
                        int i = 0;
                        zA = false;
                        while (true) {
                            arrayList = this.a;
                            if (i >= size) {
                                break;
                            }
                            zA |= ((ux) arrayList.get(i)).a(arrayList2, arrayList3);
                            i++;
                        }
                        arrayList.clear();
                        this.t.w.removeCallbacks(this.M);
                    } finally {
                    }
                }
            }
            if (!zA) {
                b0();
                u();
                ((HashMap) this.c.f).values().removeAll(Collections.singleton(null));
                return z2;
            }
            z2 = true;
            this.b = true;
            try {
                Q(this.I, this.J);
            } finally {
                d();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0232 A[PHI: r14
      0x0232: PHI (r14v19 int) = (r14v18 int), (r14v20 int) binds: [B:103:0x0222, B:108:0x022e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(java.util.ArrayList r24, java.util.ArrayList r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 1284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx.z(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }
}
