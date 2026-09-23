package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class mx implements LayoutInflater.Factory2 {
    public final wx d;

    public mx(wx wxVar) {
        this.d = wxVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        ?? r18;
        a aVarF;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        wx wxVar = this.d;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, wxVar);
        }
        Object obj = null;
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, in0.a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = hx.class.isAssignableFrom(rx.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    hx hxVarA = resourceId != -1 ? wxVar.A(resourceId) : null;
                    if (hxVarA == null && string != null) {
                        vx0 vx0Var = wxVar.c;
                        ArrayList arrayList = (ArrayList) vx0Var.e;
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size < 0) {
                                r18 = obj;
                                Iterator it = ((HashMap) vx0Var.f).values().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        hxVarA = r18;
                                        break;
                                    }
                                    a aVar = (a) it.next();
                                    if (aVar != null) {
                                        hxVarA = aVar.c;
                                        if (string.equals(hxVarA.A)) {
                                            break;
                                        }
                                    }
                                }
                            } else {
                                hx hxVar = (hx) arrayList.get(size);
                                r18 = obj;
                                if (hxVar != null && string.equals(hxVar.A)) {
                                    hxVarA = hxVar;
                                    break;
                                }
                                size--;
                                obj = r18;
                            }
                        }
                    } else {
                        r18 = 0;
                    }
                    if (hxVarA == null && id != -1) {
                        hxVarA = wxVar.A(id);
                    }
                    if (hxVarA == null) {
                        rx rxVarC = wxVar.C();
                        context.getClassLoader();
                        hxVarA = rxVarC.a(attributeValue);
                        hxVarA.p = true;
                        hxVarA.y = resourceId != 0 ? resourceId : id;
                        hxVarA.z = id;
                        hxVarA.A = string;
                        hxVarA.q = true;
                        hxVarA.u = wxVar;
                        jx jxVar = wxVar.t;
                        hxVarA.v = jxVar;
                        j4 j4Var = jxVar.v;
                        hxVarA.F = true;
                        if ((jxVar == null ? r18 : jxVar.u) != null) {
                            hxVarA.F = true;
                        }
                        aVarF = wxVar.a(hxVarA);
                        if (wx.F(2)) {
                            Log.v("FragmentManager", "Fragment " + hxVarA + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (hxVarA.q) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        hxVarA.q = true;
                        hxVarA.u = wxVar;
                        jx jxVar2 = wxVar.t;
                        hxVarA.v = jxVar2;
                        j4 j4Var2 = jxVar2.v;
                        hxVarA.F = true;
                        if ((jxVar2 == null ? r18 : jxVar2.u) != null) {
                            hxVarA.F = true;
                        }
                        aVarF = wxVar.f(hxVarA);
                        if (wx.F(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + hxVarA + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    dy dyVar = ey.a;
                    ey.b(new ay(hxVarA, "Attempting to use <fragment> tag to add fragment " + hxVarA + " to container " + viewGroup));
                    ey.a(hxVarA).getClass();
                    hxVarA.G = viewGroup;
                    aVarF.k();
                    aVarF.j();
                    View view2 = hxVarA.H;
                    if (view2 == null) {
                        s7.q(gg0.s("Fragment ", attributeValue, " did not create a view."));
                        return r18;
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (hxVarA.H.getTag() == null) {
                        hxVarA.H.setTag(string);
                    }
                    hxVarA.H.addOnAttachStateChangeListener(new lx(this, aVarF));
                    return hxVarA.H;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
