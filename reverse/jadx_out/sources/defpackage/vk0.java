package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import com.kiberportal.lite.SettingsActivity;
import com.kiberportal.lite.WarpConfigsActivity;
import java.util.Comparator;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vk0 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vk0(Object obj, int i, Object obj2) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (i) {
            case 0:
                tf tfVar = (tf) obj4;
                int iCompare = ((of) obj3).compare(obj, obj2);
                return iCompare != 0 ? iCompare : z11.h(Integer.valueOf(tf.G5(tfVar, (m81) obj2)), Integer.valueOf(tf.G5(tfVar, (m81) obj)));
            case 1:
                tf tfVar2 = (tf) obj4;
                int iCompare2 = ((vk0) obj3).compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                AtomicBoolean atomicBoolean = tf.B;
                return z11.h(Boolean.valueOf(tfVar2.b2((m81) obj2, System.currentTimeMillis())), Boolean.valueOf(tfVar2.b2((m81) obj, System.currentTimeMillis())));
            case 2:
                ConnectivityManager connectivityManager = (ConnectivityManager) obj3;
                Context context = (Context) obj4;
                return z11.h(Integer.valueOf(os0.a(connectivityManager, context, (Network) obj)), Integer.valueOf(os0.a(connectivityManager, context, (Network) obj2)));
            case 3:
                ConnectivityManager connectivityManager2 = (ConnectivityManager) obj3;
                SettingsActivity settingsActivity = (SettingsActivity) obj4;
                return z11.h(Integer.valueOf(SettingsActivity.s(connectivityManager2, settingsActivity, (Network) obj)), Integer.valueOf(SettingsActivity.s(connectivityManager2, settingsActivity, (Network) obj2)));
            case 4:
                WarpConfigsActivity warpConfigsActivity = (WarpConfigsActivity) obj4;
                int iCompare3 = ((vk0) obj3).compare(obj, obj2);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                m81 m81Var = (m81) obj;
                tf tfVar3 = warpConfigsActivity.B;
                if (tfVar3 == null) {
                    a40.H("clientData");
                    throw null;
                }
                m81Var.getClass();
                Integer numValueOf = Integer.valueOf(tfVar3.L(m81Var));
                m81 m81Var2 = (m81) obj2;
                tf tfVar4 = warpConfigsActivity.B;
                if (tfVar4 != null) {
                    m81Var2.getClass();
                    return z11.h(numValueOf, Integer.valueOf(tfVar4.L(m81Var2)));
                }
                a40.H("clientData");
                throw null;
            case 5:
                Double dValueOf = Double.valueOf(Double.MAX_VALUE);
                WarpConfigsActivity warpConfigsActivity2 = (WarpConfigsActivity) obj4;
                int iCompare4 = ((vk0) obj3).compare(obj, obj2);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                m81 m81Var3 = (m81) obj;
                tf tfVar5 = warpConfigsActivity2.B;
                if (tfVar5 == null) {
                    a40.H("clientData");
                    throw null;
                }
                m81Var3.getClass();
                double dK = tfVar5.K(m81Var3);
                Double dValueOf2 = Double.valueOf(dK);
                if (dK <= 0.0d) {
                    dValueOf2 = null;
                }
                if (dValueOf2 == null) {
                    dValueOf2 = dValueOf;
                }
                m81 m81Var4 = (m81) obj2;
                tf tfVar6 = warpConfigsActivity2.B;
                if (tfVar6 == null) {
                    a40.H("clientData");
                    throw null;
                }
                m81Var4.getClass();
                double dK2 = tfVar6.K(m81Var4);
                Double dValueOf3 = dK2 > 0.0d ? Double.valueOf(dK2) : null;
                if (dValueOf3 != null) {
                    dValueOf = dValueOf3;
                }
                return z11.h(dValueOf2, dValueOf);
            case 6:
                WarpConfigsActivity warpConfigsActivity3 = (WarpConfigsActivity) obj4;
                int iCompare5 = ((vk0) obj3).compare(obj, obj2);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                m81 m81Var5 = (m81) obj;
                tf tfVar7 = warpConfigsActivity3.B;
                if (tfVar7 == null) {
                    a40.H("clientData");
                    throw null;
                }
                m81Var5.getClass();
                Integer numValueOf2 = Integer.valueOf(tfVar7.L(m81Var5));
                m81 m81Var6 = (m81) obj2;
                tf tfVar8 = warpConfigsActivity3.B;
                if (tfVar8 != null) {
                    m81Var6.getClass();
                    return z11.h(numValueOf2, Integer.valueOf(tfVar8.L(m81Var6)));
                }
                a40.H("clientData");
                throw null;
            case 7:
                WarpConfigsActivity warpConfigsActivity4 = (WarpConfigsActivity) obj4;
                int iCompare6 = ((vk0) obj3).compare(obj, obj2);
                if (iCompare6 != 0) {
                    return iCompare6;
                }
                m81 m81Var7 = (m81) obj2;
                tf tfVar9 = warpConfigsActivity4.B;
                if (tfVar9 == null) {
                    a40.H("clientData");
                    throw null;
                }
                Double dValueOf4 = Double.valueOf(tf.J1(tfVar9, m81Var7));
                m81 m81Var8 = (m81) obj;
                tf tfVar10 = warpConfigsActivity4.B;
                if (tfVar10 != null) {
                    return z11.h(dValueOf4, Double.valueOf(tf.J1(tfVar10, m81Var8)));
                }
                a40.H("clientData");
                throw null;
            case 8:
                WarpConfigsActivity warpConfigsActivity5 = (WarpConfigsActivity) obj4;
                int iCompare7 = ((vk0) obj3).compare(obj, obj2);
                if (iCompare7 != 0) {
                    return iCompare7;
                }
                m81 m81Var9 = (m81) obj2;
                tf tfVar11 = warpConfigsActivity5.B;
                if (tfVar11 == null) {
                    a40.H("clientData");
                    throw null;
                }
                m81Var9.getClass();
                Integer numValueOf3 = Integer.valueOf(tfVar11.N(m81Var9));
                m81 m81Var10 = (m81) obj;
                tf tfVar12 = warpConfigsActivity5.B;
                if (tfVar12 != null) {
                    m81Var10.getClass();
                    return z11.h(numValueOf3, Integer.valueOf(tfVar12.N(m81Var10)));
                }
                a40.H("clientData");
                throw null;
            case 9:
                WarpConfigsActivity warpConfigsActivity6 = (WarpConfigsActivity) obj4;
                int iCompare8 = ((xk0) obj3).compare(obj, obj2);
                if (iCompare8 != 0) {
                    return iCompare8;
                }
                m81 m81Var11 = (m81) obj2;
                tf tfVar13 = warpConfigsActivity6.B;
                if (tfVar13 == null) {
                    a40.H("clientData");
                    throw null;
                }
                Integer numValueOf4 = Integer.valueOf(tfVar13.K1(m81Var11, System.currentTimeMillis()));
                m81 m81Var12 = (m81) obj;
                tf tfVar14 = warpConfigsActivity6.B;
                if (tfVar14 != null) {
                    return z11.h(numValueOf4, Integer.valueOf(tfVar14.K1(m81Var12, System.currentTimeMillis())));
                }
                a40.H("clientData");
                throw null;
            case 10:
                WarpConfigsActivity warpConfigsActivity7 = (WarpConfigsActivity) obj4;
                int iCompare9 = ((vk0) obj3).compare(obj, obj2);
                if (iCompare9 != 0) {
                    return iCompare9;
                }
                m81 m81Var13 = (m81) obj2;
                tf tfVar15 = warpConfigsActivity7.B;
                if (tfVar15 == null) {
                    a40.H("clientData");
                    throw null;
                }
                Integer numValueOf5 = Integer.valueOf(tf.G5(tfVar15, m81Var13));
                m81 m81Var14 = (m81) obj;
                tf tfVar16 = warpConfigsActivity7.B;
                if (tfVar16 != null) {
                    return z11.h(numValueOf5, Integer.valueOf(tf.G5(tfVar16, m81Var14)));
                }
                a40.H("clientData");
                throw null;
            case 11:
                WarpConfigsActivity warpConfigsActivity8 = (WarpConfigsActivity) obj4;
                int iCompare10 = ((vk0) obj3).compare(obj, obj2);
                if (iCompare10 != 0) {
                    return iCompare10;
                }
                m81 m81Var15 = (m81) obj2;
                tf tfVar17 = warpConfigsActivity8.B;
                if (tfVar17 == null) {
                    a40.H("clientData");
                    throw null;
                }
                Double dValueOf5 = Double.valueOf(tf.F1(tfVar17, m81Var15));
                m81 m81Var16 = (m81) obj;
                tf tfVar18 = warpConfigsActivity8.B;
                if (tfVar18 != null) {
                    return z11.h(dValueOf5, Double.valueOf(tf.F1(tfVar18, m81Var16)));
                }
                a40.H("clientData");
                throw null;
            case 12:
                WarpConfigsActivity warpConfigsActivity9 = (WarpConfigsActivity) obj4;
                int iCompare11 = ((vk0) obj3).compare(obj, obj2);
                if (iCompare11 != 0) {
                    return iCompare11;
                }
                m81 m81Var17 = (m81) obj2;
                tf tfVar19 = warpConfigsActivity9.B;
                if (tfVar19 == null) {
                    a40.H("clientData");
                    throw null;
                }
                Double dValueOf6 = Double.valueOf(tf.J1(tfVar19, m81Var17));
                m81 m81Var18 = (m81) obj;
                tf tfVar20 = warpConfigsActivity9.B;
                if (tfVar20 != null) {
                    return z11.h(dValueOf6, Double.valueOf(tf.J1(tfVar20, m81Var18)));
                }
                a40.H("clientData");
                throw null;
            case 13:
                WarpConfigsActivity warpConfigsActivity10 = (WarpConfigsActivity) obj4;
                int iCompare12 = ((vk0) obj3).compare(obj, obj2);
                if (iCompare12 != 0) {
                    return iCompare12;
                }
                m81 m81Var19 = (m81) obj2;
                tf tfVar21 = warpConfigsActivity10.B;
                if (tfVar21 == null) {
                    a40.H("clientData");
                    throw null;
                }
                m81Var19.getClass();
                Integer numValueOf6 = Integer.valueOf(tfVar21.N(m81Var19));
                m81 m81Var20 = (m81) obj;
                tf tfVar22 = warpConfigsActivity10.B;
                if (tfVar22 != null) {
                    m81Var20.getClass();
                    return z11.h(numValueOf6, Integer.valueOf(tfVar22.N(m81Var20)));
                }
                a40.H("clientData");
                throw null;
            case 14:
                WarpConfigsActivity warpConfigsActivity11 = (WarpConfigsActivity) obj4;
                int iCompare13 = ((xk0) obj3).compare(obj, obj2);
                if (iCompare13 != 0) {
                    return iCompare13;
                }
                m81 m81Var21 = (m81) obj2;
                tf tfVar23 = warpConfigsActivity11.B;
                if (tfVar23 == null) {
                    a40.H("clientData");
                    throw null;
                }
                Integer numValueOf7 = Integer.valueOf(tfVar23.K1(m81Var21, System.currentTimeMillis()));
                m81 m81Var22 = (m81) obj;
                tf tfVar24 = warpConfigsActivity11.B;
                if (tfVar24 != null) {
                    return z11.h(numValueOf7, Integer.valueOf(tfVar24.K1(m81Var22, System.currentTimeMillis())));
                }
                a40.H("clientData");
                throw null;
            case 15:
                WarpConfigsActivity warpConfigsActivity12 = (WarpConfigsActivity) obj4;
                int iCompare14 = ((vk0) obj3).compare(obj, obj2);
                if (iCompare14 != 0) {
                    return iCompare14;
                }
                m81 m81Var23 = (m81) obj2;
                tf tfVar25 = warpConfigsActivity12.B;
                if (tfVar25 == null) {
                    a40.H("clientData");
                    throw null;
                }
                Integer numValueOf8 = Integer.valueOf(tf.G5(tfVar25, m81Var23));
                m81 m81Var24 = (m81) obj;
                tf tfVar26 = warpConfigsActivity12.B;
                if (tfVar26 != null) {
                    return z11.h(numValueOf8, Integer.valueOf(tf.G5(tfVar26, m81Var24)));
                }
                a40.H("clientData");
                throw null;
            default:
                WarpConfigsActivity warpConfigsActivity13 = (WarpConfigsActivity) obj4;
                int iCompare15 = ((vk0) obj3).compare(obj, obj2);
                if (iCompare15 != 0) {
                    return iCompare15;
                }
                m81 m81Var25 = (m81) obj2;
                tf tfVar27 = warpConfigsActivity13.B;
                if (tfVar27 == null) {
                    a40.H("clientData");
                    throw null;
                }
                Double dValueOf7 = Double.valueOf(tf.F1(tfVar27, m81Var25));
                m81 m81Var26 = (m81) obj;
                tf tfVar28 = warpConfigsActivity13.B;
                if (tfVar28 != null) {
                    return z11.h(dValueOf7, Double.valueOf(tf.F1(tfVar28, m81Var26)));
                }
                a40.H("clientData");
                throw null;
        }
    }
}
