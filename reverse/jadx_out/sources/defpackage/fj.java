package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fj {
    public static final int[] d = {0, 4, 8};
    public static final SparseIntArray e;
    public static final SparseIntArray f;
    public final HashMap a = new HashMap();
    public final boolean b = true;
    public final HashMap c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    public static int[] c(l9 l9Var, String str) throws IllegalAccessException, IllegalArgumentException {
        int iIntValue;
        String[] strArrSplit = str.split(",");
        Context context = l9Var.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            Object obj = null;
            try {
                iIntValue = en0.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && l9Var.isInEditMode() && (l9Var.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) l9Var.getParent();
                if (strTrim != null) {
                    HashMap map = constraintLayout.p;
                    if (map != null && map.containsKey(strTrim)) {
                        obj = constraintLayout.p.get(strTrim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    public static aj d(Context context, AttributeSet attributeSet, boolean z) {
        int i;
        int i2;
        aj ajVar = new aj();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? fn0.c : fn0.a);
        String[] strArr = a40.b;
        dj djVar = ajVar.b;
        ej ejVar = ajVar.e;
        cj cjVar = ajVar.c;
        bj bjVar = ajVar.d;
        int[] iArr = d;
        SparseIntArray sparseIntArray = e;
        if (z) {
            zi ziVar = new zi();
            ziVar.a = new int[10];
            ziVar.b = new int[10];
            ziVar.c = 0;
            ziVar.d = new int[10];
            ziVar.e = new float[10];
            ziVar.f = 0;
            ziVar.g = new int[5];
            ziVar.h = new String[5];
            ziVar.i = 0;
            ziVar.j = new int[4];
            ziVar.k = new boolean[4];
            ziVar.l = 0;
            cjVar.getClass();
            bjVar.getClass();
            ejVar.getClass();
            int i3 = 0;
            for (int indexCount = typedArrayObtainStyledAttributes.getIndexCount(); i3 < indexCount; indexCount = i2) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                int i4 = i3;
                switch (f.get(index)) {
                    case 2:
                        i2 = indexCount;
                        ziVar.b(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.I));
                        continue;
                        i3 = i4 + 1;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case 61:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        StringBuilder sb = new StringBuilder("Unknown attribute 0x");
                        i2 = indexCount;
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(sparseIntArray.get(index));
                        Log.w("ConstraintSet", sb.toString());
                        break;
                    case 5:
                        i2 = indexCount;
                        ziVar.d(typedArrayObtainStyledAttributes.getString(index), 5);
                        continue;
                        i3 = i4 + 1;
                    case 6:
                        i2 = indexCount;
                        ziVar.b(6, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bjVar.C));
                        break;
                    case 7:
                        i2 = indexCount;
                        ziVar.b(7, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bjVar.D));
                        break;
                    case 8:
                        i2 = indexCount;
                        ziVar.b(8, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.J));
                        break;
                    case 11:
                        i2 = indexCount;
                        ziVar.b(11, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.P));
                        break;
                    case 12:
                        i2 = indexCount;
                        ziVar.b(12, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.Q));
                        break;
                    case 13:
                        i2 = indexCount;
                        ziVar.b(13, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.M));
                        break;
                    case 14:
                        i2 = indexCount;
                        ziVar.b(14, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.O));
                        break;
                    case 15:
                        i2 = indexCount;
                        ziVar.b(15, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.R));
                        break;
                    case 16:
                        i2 = indexCount;
                        ziVar.b(16, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.N));
                        break;
                    case 17:
                        i2 = indexCount;
                        ziVar.b(17, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bjVar.d));
                        break;
                    case 18:
                        i2 = indexCount;
                        ziVar.b(18, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bjVar.e));
                        break;
                    case 19:
                        i2 = indexCount;
                        ziVar.a(19, typedArrayObtainStyledAttributes.getFloat(index, bjVar.f));
                        break;
                    case 20:
                        i2 = indexCount;
                        ziVar.a(20, typedArrayObtainStyledAttributes.getFloat(index, bjVar.w));
                        break;
                    case 21:
                        i2 = indexCount;
                        ziVar.b(21, typedArrayObtainStyledAttributes.getLayoutDimension(index, bjVar.c));
                        break;
                    case 22:
                        i2 = indexCount;
                        ziVar.b(22, iArr[typedArrayObtainStyledAttributes.getInt(index, djVar.a)]);
                        break;
                    case 23:
                        i2 = indexCount;
                        ziVar.b(23, typedArrayObtainStyledAttributes.getLayoutDimension(index, bjVar.b));
                        break;
                    case 24:
                        i2 = indexCount;
                        ziVar.b(24, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.F));
                        break;
                    case 27:
                        i2 = indexCount;
                        ziVar.b(27, typedArrayObtainStyledAttributes.getInt(index, bjVar.E));
                        break;
                    case 28:
                        i2 = indexCount;
                        ziVar.b(28, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.G));
                        break;
                    case 31:
                        i2 = indexCount;
                        ziVar.b(31, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.K));
                        break;
                    case 34:
                        i2 = indexCount;
                        ziVar.b(34, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.H));
                        break;
                    case 37:
                        i2 = indexCount;
                        ziVar.a(37, typedArrayObtainStyledAttributes.getFloat(index, bjVar.x));
                        break;
                    case 38:
                        i2 = indexCount;
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, ajVar.a);
                        ajVar.a = resourceId;
                        ziVar.b(38, resourceId);
                        break;
                    case 39:
                        i2 = indexCount;
                        ziVar.a(39, typedArrayObtainStyledAttributes.getFloat(index, bjVar.U));
                        break;
                    case 40:
                        i2 = indexCount;
                        ziVar.a(40, typedArrayObtainStyledAttributes.getFloat(index, bjVar.T));
                        break;
                    case 41:
                        i2 = indexCount;
                        ziVar.b(41, typedArrayObtainStyledAttributes.getInt(index, bjVar.V));
                        break;
                    case 42:
                        i2 = indexCount;
                        ziVar.b(42, typedArrayObtainStyledAttributes.getInt(index, bjVar.W));
                        break;
                    case 43:
                        i2 = indexCount;
                        ziVar.a(43, typedArrayObtainStyledAttributes.getFloat(index, djVar.c));
                        break;
                    case 44:
                        i2 = indexCount;
                        ziVar.c(44, true);
                        ziVar.a(44, typedArrayObtainStyledAttributes.getDimension(index, ejVar.m));
                        break;
                    case 45:
                        i2 = indexCount;
                        ziVar.a(45, typedArrayObtainStyledAttributes.getFloat(index, ejVar.b));
                        break;
                    case 46:
                        i2 = indexCount;
                        ziVar.a(46, typedArrayObtainStyledAttributes.getFloat(index, ejVar.c));
                        break;
                    case 47:
                        i2 = indexCount;
                        ziVar.a(47, typedArrayObtainStyledAttributes.getFloat(index, ejVar.d));
                        break;
                    case 48:
                        i2 = indexCount;
                        ziVar.a(48, typedArrayObtainStyledAttributes.getFloat(index, ejVar.e));
                        break;
                    case 49:
                        i2 = indexCount;
                        ziVar.a(49, typedArrayObtainStyledAttributes.getDimension(index, ejVar.f));
                        break;
                    case 50:
                        i2 = indexCount;
                        ziVar.a(50, typedArrayObtainStyledAttributes.getDimension(index, ejVar.g));
                        break;
                    case 51:
                        i2 = indexCount;
                        ziVar.a(51, typedArrayObtainStyledAttributes.getDimension(index, ejVar.i));
                        break;
                    case 52:
                        i2 = indexCount;
                        ziVar.a(52, typedArrayObtainStyledAttributes.getDimension(index, ejVar.j));
                        break;
                    case 53:
                        i2 = indexCount;
                        ziVar.a(53, typedArrayObtainStyledAttributes.getDimension(index, ejVar.k));
                        break;
                    case 54:
                        i2 = indexCount;
                        ziVar.b(54, typedArrayObtainStyledAttributes.getInt(index, bjVar.X));
                        break;
                    case 55:
                        i2 = indexCount;
                        ziVar.b(55, typedArrayObtainStyledAttributes.getInt(index, bjVar.Y));
                        break;
                    case 56:
                        i2 = indexCount;
                        ziVar.b(56, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.Z));
                        break;
                    case 57:
                        i2 = indexCount;
                        ziVar.b(57, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.a0));
                        break;
                    case 58:
                        i2 = indexCount;
                        ziVar.b(58, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.b0));
                        break;
                    case 59:
                        i2 = indexCount;
                        ziVar.b(59, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.c0));
                        break;
                    case 60:
                        i2 = indexCount;
                        ziVar.a(60, typedArrayObtainStyledAttributes.getFloat(index, ejVar.a));
                        break;
                    case 62:
                        i2 = indexCount;
                        ziVar.b(62, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.A));
                        break;
                    case 63:
                        i2 = indexCount;
                        ziVar.a(63, typedArrayObtainStyledAttributes.getFloat(index, bjVar.B));
                        break;
                    case 64:
                        i2 = indexCount;
                        ziVar.b(64, f(typedArrayObtainStyledAttributes, index, cjVar.a));
                        break;
                    case 65:
                        i2 = indexCount;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            ziVar.d(typedArrayObtainStyledAttributes.getString(index), 65);
                            break;
                        } else {
                            ziVar.d(strArr[typedArrayObtainStyledAttributes.getInteger(index, 0)], 65);
                            break;
                        }
                    case 66:
                        i2 = indexCount;
                        ziVar.b(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        break;
                    case 67:
                        i2 = indexCount;
                        ziVar.a(67, typedArrayObtainStyledAttributes.getFloat(index, cjVar.e));
                        break;
                    case 68:
                        i2 = indexCount;
                        ziVar.a(68, typedArrayObtainStyledAttributes.getFloat(index, djVar.d));
                        break;
                    case 69:
                        i2 = indexCount;
                        ziVar.a(69, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 70:
                        i2 = indexCount;
                        ziVar.a(70, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 71:
                        i2 = indexCount;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i2 = indexCount;
                        ziVar.b(72, typedArrayObtainStyledAttributes.getInt(index, bjVar.f0));
                        break;
                    case 73:
                        i2 = indexCount;
                        ziVar.b(73, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.g0));
                        break;
                    case 74:
                        i2 = indexCount;
                        ziVar.d(typedArrayObtainStyledAttributes.getString(index), 74);
                        break;
                    case 75:
                        i2 = indexCount;
                        ziVar.c(75, typedArrayObtainStyledAttributes.getBoolean(index, bjVar.n0));
                        break;
                    case 76:
                        i2 = indexCount;
                        ziVar.b(76, typedArrayObtainStyledAttributes.getInt(index, cjVar.c));
                        break;
                    case 77:
                        i2 = indexCount;
                        ziVar.d(typedArrayObtainStyledAttributes.getString(index), 77);
                        break;
                    case 78:
                        i2 = indexCount;
                        ziVar.b(78, typedArrayObtainStyledAttributes.getInt(index, djVar.b));
                        break;
                    case 79:
                        i2 = indexCount;
                        ziVar.a(79, typedArrayObtainStyledAttributes.getFloat(index, cjVar.d));
                        break;
                    case 80:
                        i2 = indexCount;
                        ziVar.c(80, typedArrayObtainStyledAttributes.getBoolean(index, bjVar.l0));
                        break;
                    case 81:
                        i2 = indexCount;
                        ziVar.c(81, typedArrayObtainStyledAttributes.getBoolean(index, bjVar.m0));
                        break;
                    case 82:
                        i2 = indexCount;
                        ziVar.b(82, typedArrayObtainStyledAttributes.getInteger(index, cjVar.b));
                        break;
                    case 83:
                        i2 = indexCount;
                        ziVar.b(83, f(typedArrayObtainStyledAttributes, index, ejVar.h));
                        break;
                    case 84:
                        i2 = indexCount;
                        ziVar.b(84, typedArrayObtainStyledAttributes.getInteger(index, cjVar.g));
                        break;
                    case 85:
                        i2 = indexCount;
                        ziVar.a(85, typedArrayObtainStyledAttributes.getFloat(index, cjVar.f));
                        break;
                    case 86:
                        i2 = indexCount;
                        int i5 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i5 == 1) {
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            cjVar.i = resourceId2;
                            ziVar.b(89, resourceId2);
                            if (cjVar.i != -1) {
                                ziVar.b(88, -2);
                                break;
                            }
                        } else if (i5 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            cjVar.h = string;
                            ziVar.d(string, 90);
                            if (cjVar.h.indexOf("/") > 0) {
                                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                cjVar.i = resourceId3;
                                ziVar.b(89, resourceId3);
                                ziVar.b(88, -2);
                                break;
                            } else {
                                ziVar.b(88, -1);
                                break;
                            }
                        } else {
                            ziVar.b(88, typedArrayObtainStyledAttributes.getInteger(index, cjVar.i));
                            break;
                        }
                        break;
                    case 87:
                        i2 = indexCount;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                        break;
                    case 93:
                        i2 = indexCount;
                        ziVar.b(93, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.L));
                        break;
                    case 94:
                        i2 = indexCount;
                        ziVar.b(94, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bjVar.S));
                        break;
                    case 95:
                        i2 = indexCount;
                        g(ziVar, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 96:
                        i2 = indexCount;
                        g(ziVar, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    case 97:
                        i2 = indexCount;
                        ziVar.b(97, typedArrayObtainStyledAttributes.getInt(index, bjVar.o0));
                        break;
                    case 98:
                        i2 = indexCount;
                        int i6 = xc0.t;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index);
                            break;
                        } else {
                            ajVar.a = typedArrayObtainStyledAttributes.getResourceId(index, ajVar.a);
                            break;
                        }
                    case 99:
                        i2 = indexCount;
                        ziVar.c(99, typedArrayObtainStyledAttributes.getBoolean(index, bjVar.g));
                        break;
                }
                i3 = i4 + 1;
            }
        } else {
            int i7 = 0;
            for (int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount(); i7 < indexCount2; indexCount2 = i) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index2 != 1 && 23 != index2) {
                    if (24 != index2) {
                        cjVar.getClass();
                        bjVar.getClass();
                        ejVar.getClass();
                    }
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        i = indexCount2;
                        bjVar.p = f(typedArrayObtainStyledAttributes, index2, bjVar.p);
                        continue;
                        i7++;
                    case 2:
                        i = indexCount2;
                        bjVar.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.I);
                        continue;
                        i7++;
                    case 3:
                        i = indexCount2;
                        bjVar.o = f(typedArrayObtainStyledAttributes, index2, bjVar.o);
                        continue;
                        i7++;
                    case 4:
                        i = indexCount2;
                        bjVar.n = f(typedArrayObtainStyledAttributes, index2, bjVar.n);
                        continue;
                        i7++;
                    case 5:
                        i = indexCount2;
                        bjVar.y = typedArrayObtainStyledAttributes.getString(index2);
                        continue;
                        i7++;
                    case 6:
                        i = indexCount2;
                        bjVar.C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, bjVar.C);
                        continue;
                        i7++;
                    case 7:
                        i = indexCount2;
                        bjVar.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, bjVar.D);
                        continue;
                        i7++;
                    case 8:
                        i = indexCount2;
                        bjVar.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.J);
                        continue;
                        i7++;
                    case 9:
                        i = indexCount2;
                        bjVar.v = f(typedArrayObtainStyledAttributes, index2, bjVar.v);
                        continue;
                        i7++;
                    case 10:
                        i = indexCount2;
                        bjVar.u = f(typedArrayObtainStyledAttributes, index2, bjVar.u);
                        continue;
                        i7++;
                    case 11:
                        i = indexCount2;
                        bjVar.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.P);
                        continue;
                        i7++;
                    case 12:
                        i = indexCount2;
                        bjVar.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.Q);
                        continue;
                        i7++;
                    case 13:
                        i = indexCount2;
                        bjVar.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.M);
                        continue;
                        i7++;
                    case 14:
                        i = indexCount2;
                        bjVar.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.O);
                        continue;
                        i7++;
                    case 15:
                        i = indexCount2;
                        bjVar.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.R);
                        continue;
                        i7++;
                    case 16:
                        i = indexCount2;
                        bjVar.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.N);
                        continue;
                        i7++;
                    case 17:
                        i = indexCount2;
                        bjVar.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, bjVar.d);
                        continue;
                        i7++;
                    case 18:
                        i = indexCount2;
                        bjVar.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, bjVar.e);
                        continue;
                        i7++;
                    case 19:
                        i = indexCount2;
                        bjVar.f = typedArrayObtainStyledAttributes.getFloat(index2, bjVar.f);
                        continue;
                        i7++;
                    case 20:
                        i = indexCount2;
                        bjVar.w = typedArrayObtainStyledAttributes.getFloat(index2, bjVar.w);
                        continue;
                        i7++;
                    case 21:
                        i = indexCount2;
                        bjVar.c = typedArrayObtainStyledAttributes.getLayoutDimension(index2, bjVar.c);
                        continue;
                        i7++;
                    case 22:
                        i = indexCount2;
                        int i8 = typedArrayObtainStyledAttributes.getInt(index2, djVar.a);
                        djVar.a = i8;
                        djVar.a = iArr[i8];
                        continue;
                        i7++;
                    case 23:
                        i = indexCount2;
                        bjVar.b = typedArrayObtainStyledAttributes.getLayoutDimension(index2, bjVar.b);
                        continue;
                        i7++;
                    case 24:
                        i = indexCount2;
                        bjVar.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.F);
                        continue;
                        i7++;
                    case 25:
                        i = indexCount2;
                        bjVar.h = f(typedArrayObtainStyledAttributes, index2, bjVar.h);
                        continue;
                        i7++;
                    case 26:
                        i = indexCount2;
                        bjVar.i = f(typedArrayObtainStyledAttributes, index2, bjVar.i);
                        continue;
                        i7++;
                    case 27:
                        i = indexCount2;
                        bjVar.E = typedArrayObtainStyledAttributes.getInt(index2, bjVar.E);
                        continue;
                        i7++;
                    case 28:
                        i = indexCount2;
                        bjVar.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.G);
                        continue;
                        i7++;
                    case 29:
                        i = indexCount2;
                        bjVar.j = f(typedArrayObtainStyledAttributes, index2, bjVar.j);
                        continue;
                        i7++;
                    case 30:
                        i = indexCount2;
                        bjVar.k = f(typedArrayObtainStyledAttributes, index2, bjVar.k);
                        continue;
                        i7++;
                    case 31:
                        i = indexCount2;
                        bjVar.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.K);
                        continue;
                        i7++;
                    case 32:
                        i = indexCount2;
                        bjVar.s = f(typedArrayObtainStyledAttributes, index2, bjVar.s);
                        continue;
                        i7++;
                    case 33:
                        i = indexCount2;
                        bjVar.t = f(typedArrayObtainStyledAttributes, index2, bjVar.t);
                        continue;
                        i7++;
                    case 34:
                        i = indexCount2;
                        bjVar.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.H);
                        continue;
                        i7++;
                    case 35:
                        i = indexCount2;
                        bjVar.m = f(typedArrayObtainStyledAttributes, index2, bjVar.m);
                        continue;
                        i7++;
                    case 36:
                        i = indexCount2;
                        bjVar.l = f(typedArrayObtainStyledAttributes, index2, bjVar.l);
                        continue;
                        i7++;
                    case 37:
                        i = indexCount2;
                        bjVar.x = typedArrayObtainStyledAttributes.getFloat(index2, bjVar.x);
                        continue;
                        i7++;
                    case 38:
                        i = indexCount2;
                        ajVar.a = typedArrayObtainStyledAttributes.getResourceId(index2, ajVar.a);
                        continue;
                        i7++;
                    case 39:
                        i = indexCount2;
                        bjVar.U = typedArrayObtainStyledAttributes.getFloat(index2, bjVar.U);
                        continue;
                        i7++;
                    case 40:
                        i = indexCount2;
                        bjVar.T = typedArrayObtainStyledAttributes.getFloat(index2, bjVar.T);
                        continue;
                        i7++;
                    case 41:
                        i = indexCount2;
                        bjVar.V = typedArrayObtainStyledAttributes.getInt(index2, bjVar.V);
                        continue;
                        i7++;
                    case 42:
                        i = indexCount2;
                        bjVar.W = typedArrayObtainStyledAttributes.getInt(index2, bjVar.W);
                        continue;
                        i7++;
                    case 43:
                        i = indexCount2;
                        djVar.c = typedArrayObtainStyledAttributes.getFloat(index2, djVar.c);
                        continue;
                        i7++;
                    case 44:
                        i = indexCount2;
                        ejVar.l = true;
                        ejVar.m = typedArrayObtainStyledAttributes.getDimension(index2, ejVar.m);
                        continue;
                        i7++;
                    case 45:
                        i = indexCount2;
                        ejVar.b = typedArrayObtainStyledAttributes.getFloat(index2, ejVar.b);
                        continue;
                        i7++;
                    case 46:
                        i = indexCount2;
                        ejVar.c = typedArrayObtainStyledAttributes.getFloat(index2, ejVar.c);
                        continue;
                        i7++;
                    case 47:
                        i = indexCount2;
                        ejVar.d = typedArrayObtainStyledAttributes.getFloat(index2, ejVar.d);
                        continue;
                        i7++;
                    case 48:
                        i = indexCount2;
                        ejVar.e = typedArrayObtainStyledAttributes.getFloat(index2, ejVar.e);
                        continue;
                        i7++;
                    case 49:
                        i = indexCount2;
                        ejVar.f = typedArrayObtainStyledAttributes.getDimension(index2, ejVar.f);
                        continue;
                        i7++;
                    case 50:
                        i = indexCount2;
                        ejVar.g = typedArrayObtainStyledAttributes.getDimension(index2, ejVar.g);
                        continue;
                        i7++;
                    case 51:
                        i = indexCount2;
                        ejVar.i = typedArrayObtainStyledAttributes.getDimension(index2, ejVar.i);
                        continue;
                        i7++;
                    case 52:
                        i = indexCount2;
                        ejVar.j = typedArrayObtainStyledAttributes.getDimension(index2, ejVar.j);
                        continue;
                        i7++;
                    case 53:
                        i = indexCount2;
                        ejVar.k = typedArrayObtainStyledAttributes.getDimension(index2, ejVar.k);
                        continue;
                        i7++;
                    case 54:
                        i = indexCount2;
                        bjVar.X = typedArrayObtainStyledAttributes.getInt(index2, bjVar.X);
                        continue;
                        i7++;
                    case 55:
                        i = indexCount2;
                        bjVar.Y = typedArrayObtainStyledAttributes.getInt(index2, bjVar.Y);
                        continue;
                        i7++;
                    case 56:
                        i = indexCount2;
                        bjVar.Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.Z);
                        continue;
                        i7++;
                    case 57:
                        i = indexCount2;
                        bjVar.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.a0);
                        continue;
                        i7++;
                    case 58:
                        i = indexCount2;
                        bjVar.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.b0);
                        continue;
                        i7++;
                    case 59:
                        i = indexCount2;
                        bjVar.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.c0);
                        continue;
                        i7++;
                    case 60:
                        i = indexCount2;
                        ejVar.a = typedArrayObtainStyledAttributes.getFloat(index2, ejVar.a);
                        continue;
                        i7++;
                    case 61:
                        i = indexCount2;
                        bjVar.z = f(typedArrayObtainStyledAttributes, index2, bjVar.z);
                        continue;
                        i7++;
                    case 62:
                        i = indexCount2;
                        bjVar.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.A);
                        continue;
                        i7++;
                    case 63:
                        i = indexCount2;
                        bjVar.B = typedArrayObtainStyledAttributes.getFloat(index2, bjVar.B);
                        continue;
                        i7++;
                    case 64:
                        i = indexCount2;
                        cjVar.a = f(typedArrayObtainStyledAttributes, index2, cjVar.a);
                        continue;
                        i7++;
                    case 65:
                        i = indexCount2;
                        if (typedArrayObtainStyledAttributes.peekValue(index2).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index2);
                            cjVar.getClass();
                            break;
                        } else {
                            String str = strArr[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                            cjVar.getClass();
                            i7++;
                        }
                    case 66:
                        i = indexCount2;
                        typedArrayObtainStyledAttributes.getInt(index2, 0);
                        cjVar.getClass();
                        continue;
                        i7++;
                    case 67:
                        i = indexCount2;
                        cjVar.e = typedArrayObtainStyledAttributes.getFloat(index2, cjVar.e);
                        break;
                    case 68:
                        i = indexCount2;
                        djVar.d = typedArrayObtainStyledAttributes.getFloat(index2, djVar.d);
                        break;
                    case 69:
                        i = indexCount2;
                        bjVar.d0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 70:
                        i = indexCount2;
                        bjVar.e0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 71:
                        i = indexCount2;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i = indexCount2;
                        bjVar.f0 = typedArrayObtainStyledAttributes.getInt(index2, bjVar.f0);
                        break;
                    case 73:
                        i = indexCount2;
                        bjVar.g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.g0);
                        break;
                    case 74:
                        i = indexCount2;
                        bjVar.j0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 75:
                        i = indexCount2;
                        bjVar.n0 = typedArrayObtainStyledAttributes.getBoolean(index2, bjVar.n0);
                        break;
                    case 76:
                        i = indexCount2;
                        cjVar.c = typedArrayObtainStyledAttributes.getInt(index2, cjVar.c);
                        break;
                    case 77:
                        i = indexCount2;
                        bjVar.k0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 78:
                        i = indexCount2;
                        djVar.b = typedArrayObtainStyledAttributes.getInt(index2, djVar.b);
                        break;
                    case 79:
                        i = indexCount2;
                        cjVar.d = typedArrayObtainStyledAttributes.getFloat(index2, cjVar.d);
                        break;
                    case 80:
                        i = indexCount2;
                        bjVar.l0 = typedArrayObtainStyledAttributes.getBoolean(index2, bjVar.l0);
                        break;
                    case 81:
                        i = indexCount2;
                        bjVar.m0 = typedArrayObtainStyledAttributes.getBoolean(index2, bjVar.m0);
                        break;
                    case 82:
                        i = indexCount2;
                        cjVar.b = typedArrayObtainStyledAttributes.getInteger(index2, cjVar.b);
                        break;
                    case 83:
                        i = indexCount2;
                        ejVar.h = f(typedArrayObtainStyledAttributes, index2, ejVar.h);
                        break;
                    case 84:
                        i = indexCount2;
                        cjVar.g = typedArrayObtainStyledAttributes.getInteger(index2, cjVar.g);
                        break;
                    case 85:
                        i = indexCount2;
                        cjVar.f = typedArrayObtainStyledAttributes.getFloat(index2, cjVar.f);
                        break;
                    case 86:
                        i = indexCount2;
                        int i9 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        if (i9 == 1) {
                            cjVar.i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                            break;
                        } else if (i9 == 3) {
                            String string2 = typedArrayObtainStyledAttributes.getString(index2);
                            cjVar.h = string2;
                            if (string2.indexOf("/") > 0) {
                                cjVar.i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                                break;
                            }
                        } else {
                            typedArrayObtainStyledAttributes.getInteger(index2, cjVar.i);
                            break;
                        }
                        break;
                    case 87:
                        i = indexCount2;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index2) + "   " + sparseIntArray.get(index2));
                        break;
                    case 88:
                    case 89:
                    case 90:
                    default:
                        StringBuilder sb2 = new StringBuilder("Unknown attribute 0x");
                        i = indexCount2;
                        sb2.append(Integer.toHexString(index2));
                        sb2.append("   ");
                        sb2.append(sparseIntArray.get(index2));
                        Log.w("ConstraintSet", sb2.toString());
                        break;
                    case 91:
                        i = indexCount2;
                        bjVar.q = f(typedArrayObtainStyledAttributes, index2, bjVar.q);
                        break;
                    case 92:
                        i = indexCount2;
                        bjVar.r = f(typedArrayObtainStyledAttributes, index2, bjVar.r);
                        break;
                    case 93:
                        i = indexCount2;
                        bjVar.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.L);
                        break;
                    case 94:
                        i = indexCount2;
                        bjVar.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, bjVar.S);
                        break;
                    case 95:
                        i = indexCount2;
                        g(bjVar, typedArrayObtainStyledAttributes, index2, 0);
                        continue;
                        i7++;
                    case 96:
                        i = indexCount2;
                        g(bjVar, typedArrayObtainStyledAttributes, index2, 1);
                        break;
                    case 97:
                        i = indexCount2;
                        bjVar.o0 = typedArrayObtainStyledAttributes.getInt(index2, bjVar.o0);
                        break;
                }
                i7++;
            }
            if (bjVar.j0 != null) {
                bjVar.i0 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return ajVar;
    }

    public static int f(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void g(java.lang.Object r7, android.content.res.TypedArray r8, int r9, int r10) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj.g(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    public static void h(ui uiVar, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                i = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                i = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f2 = Float.parseFloat(strSubstring3);
                        float f3 = Float.parseFloat(strSubstring4);
                        if (f2 > 0.0f && f3 > 0.0f) {
                            if (i == 1) {
                                Math.abs(f3 / f2);
                            } else {
                                Math.abs(f2 / f3);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        uiVar.G = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(ConstraintLayout constraintLayout) {
        HashSet hashSet;
        int i;
        int i2;
        String str;
        HashMap map;
        String resourceEntryName;
        fj fjVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map2 = fjVar.c;
        HashSet hashSet2 = new HashSet(map2.keySet());
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = constraintLayout.getChildAt(i3);
            int id = childAt.getId();
            if (!map2.containsKey(Integer.valueOf(id))) {
                StringBuilder sb = new StringBuilder("id unknown ");
                try {
                    resourceEntryName = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    resourceEntryName = "UNKNOWN";
                }
                sb.append(resourceEntryName);
                Log.w("ConstraintSet", sb.toString());
            } else {
                if (fjVar.b && id == -1) {
                    s7.z("All children of ConstraintLayout must have ids to use ConstraintSet");
                    return;
                }
                if (id != -1) {
                    if (map2.containsKey(Integer.valueOf(id))) {
                        hashSet2.remove(Integer.valueOf(id));
                        aj ajVar = (aj) map2.get(Integer.valueOf(id));
                        if (ajVar != null) {
                            dj djVar = ajVar.b;
                            bj bjVar = ajVar.d;
                            ej ejVar = ajVar.e;
                            if (childAt instanceof l9) {
                                bjVar.h0 = 1;
                                l9 l9Var = (l9) childAt;
                                l9Var.setId(id);
                                l9Var.setType(bjVar.f0);
                                l9Var.setMargin(bjVar.g0);
                                l9Var.setAllowsGoneWidget(bjVar.n0);
                                int[] iArr = bjVar.i0;
                                if (iArr != null) {
                                    l9Var.setReferencedIds(iArr);
                                } else {
                                    String str2 = bjVar.j0;
                                    if (str2 != null) {
                                        int[] iArrC = c(l9Var, str2);
                                        bjVar.i0 = iArrC;
                                        l9Var.setReferencedIds(iArrC);
                                    }
                                }
                            }
                            ui uiVar = (ui) childAt.getLayoutParams();
                            uiVar.a();
                            ajVar.a(uiVar);
                            HashMap map3 = ajVar.f;
                            Class<?> cls = childAt.getClass();
                            for (String str3 : map3.keySet()) {
                                qi qiVar = (qi) map3.get(str3);
                                HashSet hashSet3 = hashSet2;
                                if (qiVar.a) {
                                    i2 = i3;
                                    str = str3;
                                } else {
                                    i2 = i3;
                                    str = "set" + str3;
                                }
                                try {
                                    int iU = gg0.u(qiVar.b);
                                    Class cls2 = Float.TYPE;
                                    Class cls3 = Integer.TYPE;
                                    switch (iU) {
                                        case 0:
                                            map = map3;
                                            cls.getMethod(str, cls3).invoke(childAt, Integer.valueOf(qiVar.c));
                                            break;
                                        case 1:
                                            map = map3;
                                            cls.getMethod(str, cls2).invoke(childAt, Float.valueOf(qiVar.d));
                                            break;
                                        case 2:
                                            map = map3;
                                            cls.getMethod(str, cls3).invoke(childAt, Integer.valueOf(qiVar.g));
                                            break;
                                        case 3:
                                            Method method = cls.getMethod(str, Drawable.class);
                                            map = map3;
                                            try {
                                                ColorDrawable colorDrawable = new ColorDrawable();
                                                colorDrawable.setColor(qiVar.g);
                                                method.invoke(childAt, colorDrawable);
                                            } catch (IllegalAccessException e2) {
                                                e = e2;
                                                StringBuilder sbK = gg0.k(" Custom Attribute \"", str3, "\" not found on ");
                                                sbK.append(cls.getName());
                                                Log.e("TransitionLayout", sbK.toString(), e);
                                                hashSet2 = hashSet3;
                                                i3 = i2;
                                                map3 = map;
                                            } catch (NoSuchMethodException e3) {
                                                e = e3;
                                                Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e);
                                                hashSet2 = hashSet3;
                                                i3 = i2;
                                                map3 = map;
                                            } catch (InvocationTargetException e4) {
                                                e = e4;
                                                StringBuilder sbK2 = gg0.k(" Custom Attribute \"", str3, "\" not found on ");
                                                sbK2.append(cls.getName());
                                                Log.e("TransitionLayout", sbK2.toString(), e);
                                                hashSet2 = hashSet3;
                                                i3 = i2;
                                                map3 = map;
                                            }
                                        case 4:
                                            cls.getMethod(str, CharSequence.class).invoke(childAt, qiVar.e);
                                            map = map3;
                                            break;
                                        case 5:
                                            cls.getMethod(str, Boolean.TYPE).invoke(childAt, Boolean.valueOf(qiVar.f));
                                            map = map3;
                                            break;
                                        case 6:
                                            cls.getMethod(str, cls2).invoke(childAt, Float.valueOf(qiVar.d));
                                            map = map3;
                                            break;
                                        case 7:
                                            cls.getMethod(str, cls3).invoke(childAt, Integer.valueOf(qiVar.c));
                                            map = map3;
                                            break;
                                        default:
                                            map = map3;
                                            break;
                                    }
                                } catch (IllegalAccessException e5) {
                                    e = e5;
                                    map = map3;
                                } catch (NoSuchMethodException e6) {
                                    e = e6;
                                    map = map3;
                                } catch (InvocationTargetException e7) {
                                    e = e7;
                                    map = map3;
                                }
                                hashSet2 = hashSet3;
                                i3 = i2;
                                map3 = map;
                            }
                            hashSet = hashSet2;
                            i = i3;
                            childAt.setLayoutParams(uiVar);
                            if (djVar.b == 0) {
                                childAt.setVisibility(djVar.a);
                            }
                            childAt.setAlpha(djVar.c);
                            childAt.setRotation(ejVar.a);
                            childAt.setRotationX(ejVar.b);
                            childAt.setRotationY(ejVar.c);
                            childAt.setScaleX(ejVar.d);
                            childAt.setScaleY(ejVar.e);
                            if (ejVar.h != -1) {
                                if (((View) childAt.getParent()).findViewById(ejVar.h) != null) {
                                    float bottom = (r0.getBottom() + r0.getTop()) / 2.0f;
                                    float right = (r0.getRight() + r0.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(right - childAt.getLeft());
                                        childAt.setPivotY(bottom - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(ejVar.f)) {
                                    childAt.setPivotX(ejVar.f);
                                }
                                if (!Float.isNaN(ejVar.g)) {
                                    childAt.setPivotY(ejVar.g);
                                }
                            }
                            childAt.setTranslationX(ejVar.i);
                            childAt.setTranslationY(ejVar.j);
                            childAt.setTranslationZ(ejVar.k);
                            if (ejVar.l) {
                                childAt.setElevation(ejVar.m);
                            }
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
                i3 = i + 1;
                fjVar = this;
                hashSet2 = hashSet;
            }
            hashSet = hashSet2;
            i = i3;
            i3 = i + 1;
            fjVar = this;
            hashSet2 = hashSet;
        }
        Iterator it = hashSet2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            aj ajVar2 = (aj) map2.get(num);
            if (ajVar2 != null) {
                bj bjVar2 = ajVar2.d;
                if (bjVar2.h0 == 1) {
                    Context context = constraintLayout.getContext();
                    l9 l9Var2 = new l9(context);
                    l9Var2.d = new int[32];
                    l9Var2.j = new HashMap();
                    l9Var2.f = context;
                    m9 m9Var = new m9();
                    m9Var.s0 = 0;
                    m9Var.t0 = true;
                    m9Var.u0 = 0;
                    m9Var.v0 = false;
                    l9Var2.m = m9Var;
                    l9Var2.g = m9Var;
                    l9Var2.i();
                    l9Var2.setVisibility(8);
                    l9Var2.setId(num.intValue());
                    int[] iArr2 = bjVar2.i0;
                    if (iArr2 != null) {
                        l9Var2.setReferencedIds(iArr2);
                    } else {
                        String str4 = bjVar2.j0;
                        if (str4 != null) {
                            int[] iArrC2 = c(l9Var2, str4);
                            bjVar2.i0 = iArrC2;
                            l9Var2.setReferencedIds(iArrC2);
                        }
                    }
                    l9Var2.setType(bjVar2.f0);
                    l9Var2.setMargin(bjVar2.g0);
                    ui uiVarG = ConstraintLayout.g();
                    l9Var2.i();
                    ajVar2.a(uiVarG);
                    constraintLayout.addView(l9Var2, uiVarG);
                }
                if (bjVar2.a) {
                    View g00Var = new g00(constraintLayout.getContext());
                    g00Var.setId(num.intValue());
                    ui uiVarG2 = ConstraintLayout.g();
                    ajVar2.a(uiVarG2);
                    constraintLayout.addView(g00Var, uiVarG2);
                }
            }
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt2 = constraintLayout.getChildAt(i4);
            if (childAt2 instanceof si) {
                ((si) childAt2).e(constraintLayout);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        int i;
        HashMap map;
        int i2;
        fj fjVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map2 = fjVar.c;
        map2.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = constraintLayout.getChildAt(i3);
            ui uiVar = (ui) childAt.getLayoutParams();
            int id = childAt.getId();
            if (fjVar.b && id == -1) {
                s7.z("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            }
            if (!map2.containsKey(Integer.valueOf(id))) {
                map2.put(Integer.valueOf(id), new aj());
            }
            aj ajVar = (aj) map2.get(Integer.valueOf(id));
            if (ajVar == null) {
                i = childCount;
                map = map2;
                i2 = i3;
            } else {
                dj djVar = ajVar.b;
                bj bjVar = ajVar.d;
                ej ejVar = ajVar.e;
                i = childCount;
                HashMap map3 = new HashMap();
                map = map2;
                Class<?> cls = childAt.getClass();
                i2 = i3;
                HashMap map4 = fjVar.a;
                for (String str : map4.keySet()) {
                    qi qiVar = (qi) map4.get(str);
                    HashMap map5 = map4;
                    try {
                        if (str.equals("BackgroundColor")) {
                            map3.put(str, new qi(qiVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        } else {
                            map3.put(str, new qi(qiVar, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e2) {
                        StringBuilder sbK = gg0.k(" Custom Attribute \"", str, "\" not found on ");
                        sbK.append(cls.getName());
                        Log.e("TransitionLayout", sbK.toString(), e2);
                    } catch (NoSuchMethodException e3) {
                        Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e3);
                    } catch (InvocationTargetException e4) {
                        StringBuilder sbK2 = gg0.k(" Custom Attribute \"", str, "\" not found on ");
                        sbK2.append(cls.getName());
                        Log.e("TransitionLayout", sbK2.toString(), e4);
                    }
                    map4 = map5;
                }
                ajVar.f = map3;
                ajVar.a = id;
                bjVar.h = uiVar.e;
                bjVar.i = uiVar.f;
                bjVar.j = uiVar.g;
                bjVar.k = uiVar.h;
                bjVar.l = uiVar.i;
                bjVar.m = uiVar.j;
                bjVar.n = uiVar.k;
                bjVar.o = uiVar.l;
                bjVar.p = uiVar.m;
                bjVar.q = uiVar.n;
                bjVar.r = uiVar.o;
                bjVar.s = uiVar.s;
                bjVar.t = uiVar.t;
                bjVar.u = uiVar.u;
                bjVar.v = uiVar.v;
                bjVar.w = uiVar.E;
                bjVar.x = uiVar.F;
                bjVar.y = uiVar.G;
                bjVar.z = uiVar.p;
                bjVar.A = uiVar.q;
                bjVar.B = uiVar.r;
                bjVar.C = uiVar.T;
                bjVar.D = uiVar.U;
                bjVar.E = uiVar.V;
                bjVar.f = uiVar.c;
                bjVar.d = uiVar.a;
                bjVar.e = uiVar.b;
                bjVar.b = ((ViewGroup.MarginLayoutParams) uiVar).width;
                bjVar.c = ((ViewGroup.MarginLayoutParams) uiVar).height;
                bjVar.F = ((ViewGroup.MarginLayoutParams) uiVar).leftMargin;
                bjVar.G = ((ViewGroup.MarginLayoutParams) uiVar).rightMargin;
                bjVar.H = ((ViewGroup.MarginLayoutParams) uiVar).topMargin;
                bjVar.I = ((ViewGroup.MarginLayoutParams) uiVar).bottomMargin;
                bjVar.L = uiVar.D;
                bjVar.T = uiVar.I;
                bjVar.U = uiVar.H;
                bjVar.W = uiVar.K;
                bjVar.V = uiVar.J;
                bjVar.l0 = uiVar.W;
                bjVar.m0 = uiVar.X;
                bjVar.X = uiVar.L;
                bjVar.Y = uiVar.M;
                bjVar.Z = uiVar.P;
                bjVar.a0 = uiVar.Q;
                bjVar.b0 = uiVar.N;
                bjVar.c0 = uiVar.O;
                bjVar.d0 = uiVar.R;
                bjVar.e0 = uiVar.S;
                bjVar.k0 = uiVar.Y;
                bjVar.N = uiVar.x;
                bjVar.P = uiVar.z;
                bjVar.M = uiVar.w;
                bjVar.O = uiVar.y;
                bjVar.R = uiVar.A;
                bjVar.Q = uiVar.B;
                bjVar.S = uiVar.C;
                bjVar.o0 = uiVar.Z;
                bjVar.J = uiVar.getMarginEnd();
                bjVar.K = uiVar.getMarginStart();
                djVar.a = childAt.getVisibility();
                djVar.c = childAt.getAlpha();
                ejVar.a = childAt.getRotation();
                ejVar.b = childAt.getRotationX();
                ejVar.c = childAt.getRotationY();
                ejVar.d = childAt.getScaleX();
                ejVar.e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    ejVar.f = pivotX;
                    ejVar.g = pivotY;
                }
                ejVar.i = childAt.getTranslationX();
                ejVar.j = childAt.getTranslationY();
                ejVar.k = childAt.getTranslationZ();
                if (ejVar.l) {
                    ejVar.m = childAt.getElevation();
                }
                if (childAt instanceof l9) {
                    l9 l9Var = (l9) childAt;
                    bjVar.n0 = l9Var.getAllowsGoneWidget();
                    bjVar.i0 = l9Var.getReferencedIds();
                    bjVar.f0 = l9Var.getType();
                    bjVar.g0 = l9Var.getMargin();
                }
            }
            i3 = i2 + 1;
            fjVar = this;
            childCount = i;
            map2 = map;
        }
    }

    public final void e(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    aj ajVarD = d(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        ajVarD.d.a = true;
                    }
                    this.c.put(Integer.valueOf(ajVarD.a), ajVarD);
                }
            }
        } catch (IOException e2) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e2);
        } catch (XmlPullParserException e3) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e3);
        }
    }
}
