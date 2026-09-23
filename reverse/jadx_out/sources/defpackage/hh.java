package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.activity.result.a;
import java.util.Arrays;
import java.util.HashSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hh extends a {
    public final /* synthetic */ j4 h;

    public hh(j4 j4Var) {
        this.h = j4Var;
    }

    @Override // androidx.activity.result.a
    public final void b(int i, sn0 sn0Var, Object obj) throws IntentSender.SendIntentException {
        Bundle bundleExtra;
        int i2;
        j4 j4Var = this.h;
        g81 g81VarP = sn0Var.p(j4Var, obj);
        if (g81VarP != null) {
            new Handler(Looper.getMainLooper()).post(new n6(this, i, g81VarP, 2));
            return;
        }
        Intent intentF = sn0Var.f(j4Var, obj);
        if (intentF.getExtras() != null && intentF.getExtras().getClassLoader() == null) {
            intentF.setExtrasClassLoader(j4Var.getClassLoader());
        }
        if (intentF.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentF.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentF.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if (!"androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentF.getAction())) {
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentF.getAction())) {
                j4Var.startActivityForResult(intentF, i, bundle);
                return;
            }
            x30 x30Var = (x30) intentF.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                i2 = i;
            } catch (IntentSender.SendIntentException e) {
                e = e;
                i2 = i;
            }
            try {
                j4Var.startIntentSenderForResult(x30Var.d, i2, x30Var.e, x30Var.f, x30Var.g, 0, bundle);
                return;
            } catch (IntentSender.SendIntentException e2) {
                e = e2;
                new Handler(Looper.getMainLooper()).post(new n6(this, i2, e, 3));
                return;
            }
        }
        String[] stringArrayExtra = intentF.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        if (stringArrayExtra == null) {
            stringArrayExtra = new String[0];
        }
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < stringArrayExtra.length; i3++) {
            if (TextUtils.isEmpty(stringArrayExtra[i3])) {
                s7.h(gg0.i(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
                return;
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i3], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i3));
            }
        }
        int size = hashSet.size();
        String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
        if (size > 0) {
            if (size == stringArrayExtra.length) {
                return;
            }
            int i4 = 0;
            for (int i5 = 0; i5 < stringArrayExtra.length; i5++) {
                if (!hashSet.contains(Integer.valueOf(i5))) {
                    strArr[i4] = stringArrayExtra[i5];
                    i4++;
                }
            }
        }
        f2.b(j4Var, stringArrayExtra, i);
    }
}
