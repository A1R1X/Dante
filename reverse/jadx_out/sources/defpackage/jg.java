package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class jg extends sn0 {
    public static int b0(List list) {
        return list.size() - 1;
    }

    public static List c0(Object... objArr) {
        if (objArr.length <= 0) {
            return au.d;
        }
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    public static ArrayList d0(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new g8(objArr, true));
    }

    public static final List e0(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : sn0.z(list.get(0)) : au.d;
    }

    public static void f0() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void g0() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
