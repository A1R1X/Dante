package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class c21 extends z11 {
    public static final Class l;
    public static final Constructor m;
    public static final Method n;
    public static final Method o;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method = null;
            method2 = null;
        }
        m = constructor;
        l = cls;
        n = method2;
        o = method;
    }

    public static boolean X(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) n.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface Y(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) l, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) o.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // defpackage.z11
    public final Typeface k(Context context, uw uwVar, Resources resources, int i) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        FileInputStream fileInputStream;
        try {
            objNewInstance = m.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            for (vw vwVar : uwVar.a) {
                int i2 = vwVar.f;
                File fileH = jc1.H(context);
                if (fileH != null) {
                    try {
                        if (jc1.n(fileH, resources, i2)) {
                            try {
                                fileInputStream = new FileInputStream(fileH);
                            } catch (IOException unused2) {
                                map = null;
                            }
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                                if (map != null && X(objNewInstance, map, vwVar.e, vwVar.b, vwVar.c)) {
                                }
                            } finally {
                            }
                        }
                    } finally {
                        fileH.delete();
                    }
                }
                map = null;
                if (map != null) {
                }
            }
            return Y(objNewInstance);
        }
        return null;
    }

    @Override // defpackage.z11
    public final Typeface l(Context context, xw[] xwVarArr, int i) throws IllegalAccessException, InstantiationException, IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException, NegativeArraySizeException {
        Object objNewInstance;
        try {
            objNewInstance = m.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            zu0 zu0Var = new zu0();
            int length = xwVarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    xw xwVar = xwVarArr[i2];
                    Uri uri = xwVar.a;
                    ByteBuffer byteBufferP = (ByteBuffer) zu0Var.getOrDefault(uri, null);
                    if (byteBufferP == null) {
                        byteBufferP = jc1.P(context, uri);
                        zu0Var.put(uri, byteBufferP);
                    }
                    if (byteBufferP == null || !X(objNewInstance, byteBufferP, xwVar.b, xwVar.c, xwVar.d)) {
                        break;
                    }
                    i2++;
                } else {
                    Typeface typefaceY = Y(objNewInstance);
                    if (typefaceY != null) {
                        return Typeface.create(typefaceY, i);
                    }
                }
            }
        }
        return null;
    }
}
