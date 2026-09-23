package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class l2 extends sn0 {
    public final /* synthetic */ int u;

    public /* synthetic */ l2(int i) {
        this.u = i;
    }

    @Override // defpackage.sn0
    public final Object I(Intent intent, int i) {
        boolean z = false;
        switch (this.u) {
            case 0:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    break;
                }
                break;
            case 1:
                if (i == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList = new ArrayList(intArrayExtra.length);
                        for (int i2 : intArrayExtra) {
                            arrayList.add(Boolean.valueOf(i2 == 0));
                        }
                        ArrayList arrayListS = o8.S(stringArrayExtra);
                        Iterator it = arrayListS.iterator();
                        Iterator it2 = arrayList.iterator();
                        ArrayList arrayList2 = new ArrayList(Math.min(kg.h0(arrayListS, 10), kg.h0(arrayList, 10)));
                        while (it.hasNext() && it2.hasNext()) {
                            arrayList2.add(new ug0(it.next(), it2.next()));
                        }
                        break;
                    }
                }
                break;
            case 2:
                if (intent == null || i != -1) {
                    break;
                } else {
                    int[] intArrayExtra2 = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra2 != null) {
                        int length = intArrayExtra2.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 < length) {
                                if (intArrayExtra2[i3] == 0) {
                                    z = true;
                                } else {
                                    i3++;
                                }
                            }
                        }
                    }
                    break;
                }
        }
        return new j2(intent, i);
    }

    @Override // defpackage.sn0
    public final Intent f(j4 j4Var, Object obj) {
        Bundle bundleExtra;
        switch (this.u) {
            case 0:
                Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", (String[]) obj).setType("*/*");
                type.getClass();
                return type;
            case 1:
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", (String[]) obj);
                intentPutExtra.getClass();
                return intentPutExtra;
            case 2:
                Intent intentPutExtra2 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{(String) obj});
                intentPutExtra2.getClass();
                return intentPutExtra2;
            case 3:
                return (Intent) obj;
            default:
                x30 x30Var = (x30) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = x30Var.e;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        x30Var = new x30(x30Var.d, null, x30Var.f, x30Var.g);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", x30Var);
                if (wx.F(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
        }
    }

    @Override // defpackage.sn0
    public g81 p(j4 j4Var, Object obj) {
        int i = 4;
        switch (this.u) {
            case 0:
                return null;
            case 1:
                String[] strArr = (String[]) obj;
                if (strArr.length == 0) {
                    return new g81(i, bu.d);
                }
                for (String str : strArr) {
                    if (ym.i(j4Var, str) != 0) {
                        return null;
                    }
                }
                int iU = na0.U(strArr.length);
                if (iU < 16) {
                    iU = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iU);
                for (String str2 : strArr) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new g81(i, linkedHashMap);
            case 2:
                if (ym.i(j4Var, (String) obj) == 0) {
                    return new g81(i, Boolean.TRUE);
                }
                return null;
            default:
                return super.p(j4Var, obj);
        }
    }
}
