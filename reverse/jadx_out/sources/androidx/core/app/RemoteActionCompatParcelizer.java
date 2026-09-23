package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.b41;
import defpackage.c41;
import defpackage.d41;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(b41 b41Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        d41 d41VarG = remoteActionCompat.a;
        boolean z = true;
        if (b41Var.e(1)) {
            d41VarG = b41Var.g();
        }
        remoteActionCompat.a = (IconCompat) d41VarG;
        CharSequence charSequence = remoteActionCompat.b;
        if (b41Var.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((c41) b41Var).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (b41Var.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((c41) b41Var).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) b41Var.f(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (b41Var.e(5)) {
            z2 = ((c41) b41Var).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!b41Var.e(6)) {
            z = z3;
        } else if (((c41) b41Var).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, b41 b41Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        b41Var.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        b41Var.h(1);
        b41Var.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        b41Var.h(2);
        Parcel parcel = ((c41) b41Var).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        b41Var.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        b41Var.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.e;
        b41Var.h(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        b41Var.h(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
