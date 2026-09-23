package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class om {
    public final LinkedHashMap a;

    public om(int i) {
        switch (i) {
            case 1:
                this.a = new LinkedHashMap();
                break;
            case 2:
                this.a = new LinkedHashMap();
                break;
            default:
                this.a = new LinkedHashMap();
                break;
        }
    }

    public void a(tc0... tc0VarArr) {
        for (tc0 tc0Var : tc0VarArr) {
            int i = tc0Var.a;
            int i2 = tc0Var.b;
            Integer numValueOf = Integer.valueOf(i);
            LinkedHashMap linkedHashMap = this.a;
            Object treeMap = linkedHashMap.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                linkedHashMap.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i2))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i2)) + " with " + tc0Var);
            }
            treeMap2.put(Integer.valueOf(i2), tc0Var);
        }
    }

    public pm b() {
        pm pmVar = new pm(this.a);
        z30.b0(pmVar);
        return pmVar;
    }

    public void c(Object obj, String str) {
        Object[] objArr;
        str.getClass();
        if (obj == null) {
            obj = null;
        } else {
            ie ieVarA = jp0.a(obj.getClass());
            if (!(ieVarA.equals(jp0.a(Boolean.TYPE)) ? true : ieVarA.equals(jp0.a(Byte.TYPE)) ? true : ieVarA.equals(jp0.a(Integer.TYPE)) ? true : ieVarA.equals(jp0.a(Long.TYPE)) ? true : ieVarA.equals(jp0.a(Float.TYPE)) ? true : ieVarA.equals(jp0.a(Double.TYPE)) ? true : ieVarA.equals(jp0.a(String.class)) ? true : ieVarA.equals(jp0.a(Boolean[].class)) ? true : ieVarA.equals(jp0.a(Byte[].class)) ? true : ieVarA.equals(jp0.a(Integer[].class)) ? true : ieVarA.equals(jp0.a(Long[].class)) ? true : ieVarA.equals(jp0.a(Float[].class)) ? true : ieVarA.equals(jp0.a(Double[].class)) ? true : ieVarA.equals(jp0.a(String[].class)))) {
                int i = 0;
                if (ieVarA.equals(jp0.a(boolean[].class))) {
                    boolean[] zArr = (boolean[]) obj;
                    String str2 = rm.a;
                    int length = zArr.length;
                    objArr = new Boolean[length];
                    while (i < length) {
                        objArr[i] = Boolean.valueOf(zArr[i]);
                        i++;
                    }
                } else if (ieVarA.equals(jp0.a(byte[].class))) {
                    byte[] bArr = (byte[]) obj;
                    String str3 = rm.a;
                    int length2 = bArr.length;
                    objArr = new Byte[length2];
                    while (i < length2) {
                        objArr[i] = Byte.valueOf(bArr[i]);
                        i++;
                    }
                } else if (ieVarA.equals(jp0.a(int[].class))) {
                    int[] iArr = (int[]) obj;
                    String str4 = rm.a;
                    int length3 = iArr.length;
                    objArr = new Integer[length3];
                    while (i < length3) {
                        objArr[i] = Integer.valueOf(iArr[i]);
                        i++;
                    }
                } else if (ieVarA.equals(jp0.a(long[].class))) {
                    long[] jArr = (long[]) obj;
                    String str5 = rm.a;
                    int length4 = jArr.length;
                    objArr = new Long[length4];
                    while (i < length4) {
                        objArr[i] = Long.valueOf(jArr[i]);
                        i++;
                    }
                } else if (ieVarA.equals(jp0.a(float[].class))) {
                    float[] fArr = (float[]) obj;
                    String str6 = rm.a;
                    int length5 = fArr.length;
                    objArr = new Float[length5];
                    while (i < length5) {
                        objArr[i] = Float.valueOf(fArr[i]);
                        i++;
                    }
                } else {
                    if (!ieVarA.equals(jp0.a(double[].class))) {
                        s7.l("Key ", str, " has invalid type ", ieVarA);
                        return;
                    }
                    double[] dArr = (double[]) obj;
                    String str7 = rm.a;
                    int length6 = dArr.length;
                    objArr = new Double[length6];
                    while (i < length6) {
                        objArr[i] = Double.valueOf(dArr[i]);
                        i++;
                    }
                }
                obj = objArr;
            }
        }
        this.a.put(str, obj);
    }

    public void d(HashMap map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            c(entry.getValue(), (String) entry.getKey());
        }
    }

    public iw0 e(aa1 aa1Var) {
        aa1Var.getClass();
        return (iw0) this.a.remove(aa1Var);
    }

    public List f(String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = this.a;
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            if (a40.a(((aa1) entry.getKey()).a, str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            linkedHashMap2.remove((aa1) it.next());
        }
        return ig.M0(linkedHashMap.values());
    }

    public iw0 g(aa1 aa1Var) {
        LinkedHashMap linkedHashMap = this.a;
        Object iw0Var = linkedHashMap.get(aa1Var);
        if (iw0Var == null) {
            iw0Var = new iw0(aa1Var);
            linkedHashMap.put(aa1Var, iw0Var);
        }
        return (iw0) iw0Var;
    }
}
