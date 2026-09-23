package defpackage;

import android.R;
import android.animation.Animator;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.AbsSeekBar;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class mo implements nc, ot {
    public static final int[] f = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public Object d;
    public Object e;

    public mo(int i) {
        switch (i) {
            case 9:
                this.d = new zu0();
                this.e = new c90();
                break;
            default:
                this.d = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
                byte[] bArr = new byte[128];
                this.e = bArr;
                int i2 = 0;
                for (int i3 = 0; i3 < 128; i3++) {
                    bArr[i3] = -1;
                }
                while (true) {
                    byte[] bArr2 = (byte[]) this.d;
                    if (i2 >= bArr2.length) {
                        bArr[65] = bArr[97];
                        bArr[66] = bArr[98];
                        bArr[67] = bArr[99];
                        bArr[68] = bArr[100];
                        bArr[69] = bArr[101];
                        bArr[70] = bArr[102];
                        break;
                    } else {
                        bArr[bArr2[i2]] = (byte) i2;
                        i2++;
                    }
                }
        }
    }

    @Override // defpackage.ot
    public Object a() {
        return (x21) this.d;
    }

    @Override // defpackage.ot
    public boolean b(CharSequence charSequence, int i, int i2, g21 g21Var) {
        if ((g21Var.c & 4) > 0) {
            return true;
        }
        if (((x21) this.d) == null) {
            this.d = new x21(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((gq) this.e).getClass();
        ((x21) this.d).setSpan(new h21(g21Var), i, i2, 33);
        return true;
    }

    public void c(ep0 ep0Var, mb1 mb1Var) {
        zu0 zu0Var = (zu0) this.d;
        e51 e51VarA = (e51) zu0Var.getOrDefault(ep0Var, null);
        if (e51VarA == null) {
            e51VarA = e51.a();
            zu0Var.put(ep0Var, e51VarA);
        }
        e51VarA.c = mb1Var;
        e51VarA.a |= 8;
    }

    public byte[] d(String str, int i) throws IOException {
        String str2;
        byte[] bArr = (byte[]) this.e;
        if (i < 0 || str.length() - i < 0) {
            throw new IndexOutOfBoundsException("invalid offset and/or length specified");
        }
        if ((i & 1) == 0) {
            int i2 = i >>> 1;
            byte[] bArr2 = new byte[i2];
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = i3 + 1;
                byte b = bArr[str.charAt(i3)];
                i3 += 2;
                int i6 = bArr[str.charAt(i5)] | (b << 4);
                if (i6 >= 0) {
                    bArr2[i4] = (byte) i6;
                } else {
                    str2 = "invalid characters encountered in Hex string";
                }
            }
            return bArr2;
        }
        str2 = "a hexadecimal encoding must have an even number of characters";
        s7.x(str2);
        return null;
    }

    public void e(int i) {
        int[] iArr = (int[]) this.d;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i, 10) + 1];
            this.d = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i >= iArr.length) {
            int length = iArr.length;
            while (length <= i) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.d = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.d;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public ArrayList f(String str) {
        vq0 vq0VarJ = vq0.j("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        vq0VarJ.r(str, 1);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.d;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(vq0VarJ);
        try {
            ArrayList arrayList = new ArrayList(cursorM.getCount());
            while (cursorM.moveToNext()) {
                arrayList.add(cursorM.getString(0));
            }
            return arrayList;
        } finally {
            cursorM.close();
            vq0VarJ.l();
        }
    }

    public void g(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.d;
        ga1 ga1VarV = ga1.v(absSeekBar.getContext(), attributeSet, f, i);
        Drawable drawableP = ga1VarV.p(0);
        if (drawableP != null) {
            if (drawableP instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawableP;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable drawableP2 = p(animationDrawable.getFrame(i2), true);
                    drawableP2.setLevel(10000);
                    animationDrawable2.addFrame(drawableP2, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                drawableP = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(drawableP);
        }
        Drawable drawableP3 = ga1VarV.p(1);
        if (drawableP3 != null) {
            absSeekBar.setProgressDrawable(p(drawableP3, false));
        }
        ga1VarV.z();
    }

    public void h(int i, int i2) {
        int[] iArr = (int[]) this.d;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        e(i3);
        int[] iArr2 = (int[]) this.d;
        System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
        Arrays.fill((int[]) this.d, i, i3, -1);
        ArrayList arrayList = (ArrayList) this.e;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            yv0 yv0Var = (yv0) ((ArrayList) this.e).get(size);
            int i4 = yv0Var.d;
            if (i4 >= i) {
                yv0Var.d = i4 + i2;
            }
        }
    }

    public void i(int i, int i2) {
        int[] iArr = (int[]) this.d;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        e(i3);
        int[] iArr2 = (int[]) this.d;
        System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
        int[] iArr3 = (int[]) this.d;
        Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.e;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            yv0 yv0Var = (yv0) ((ArrayList) this.e).get(size);
            int i4 = yv0Var.d;
            if (i4 >= i) {
                if (i4 < i3) {
                    ((ArrayList) this.e).remove(size);
                } else {
                    yv0Var.d = i4 - i2;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j(qw qwVar) {
        Handler handler = (Handler) this.e;
        mf0 mf0Var = (mf0) this.d;
        int i = qwVar.b;
        boolean z = false;
        Object[] objArr = 0;
        if (i == 0) {
            handler.post(new w1(mf0Var, qwVar.a, 4, z));
        } else {
            handler.post(new fc(i, (int) (objArr == true ? 1 : 0), (Object) mf0Var));
        }
    }

    public mb1 k(ep0 ep0Var, int i) {
        e51 e51Var;
        mb1 mb1Var;
        zu0 zu0Var = (zu0) this.d;
        int iE = zu0Var.e(ep0Var);
        if (iE >= 0 && (e51Var = (e51) zu0Var.j(iE)) != null) {
            int i2 = e51Var.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                e51Var.a = i3;
                if (i == 4) {
                    mb1Var = e51Var.b;
                } else if (i == 8) {
                    mb1Var = e51Var.c;
                } else {
                    s7.h("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    zu0Var.i(iE);
                    e51Var.a = 0;
                    e51Var.b = null;
                    e51Var.c = null;
                    e51.d.c(e51Var);
                }
                return mb1Var;
            }
        }
        return null;
    }

    public void l(ep0 ep0Var) {
        e51 e51Var = (e51) ((zu0) this.d).getOrDefault(ep0Var, null);
        if (e51Var == null) {
            return;
        }
        e51Var.a &= -2;
    }

    public void m(ep0 ep0Var) {
        c90 c90Var = (c90) this.e;
        int iE = c90Var.e() - 1;
        while (true) {
            if (iE < 0) {
                break;
            }
            if (ep0Var == c90Var.f(iE)) {
                Object[] objArr = c90Var.f;
                Object obj = objArr[iE];
                Object obj2 = c90.h;
                if (obj != obj2) {
                    objArr[iE] = obj2;
                    c90Var.d = true;
                }
            } else {
                iE--;
            }
        }
        e51 e51Var = (e51) ((zu0) this.d).remove(ep0Var);
        if (e51Var != null) {
            e51Var.a = 0;
            e51Var.b = null;
            e51Var.c = null;
            e51.d.c(e51Var);
        }
    }

    public void n(iw0 iw0Var, v21 v21Var) {
        iw0Var.getClass();
        ((vx0) this.e).d(new ic(this, iw0Var, v21Var, 9));
    }

    public void o(iw0 iw0Var, int i) {
        iw0Var.getClass();
        ((vx0) this.e).d(new jw0((kl0) this.d, iw0Var, false, i));
    }

    @Override // defpackage.nc
    public void onCancel() {
        ((Animator) this.d).end();
        if (wx.F(2)) {
            Log.v("FragmentManager", "Animator from operation " + ((sv0) this.e) + " has been canceled.");
        }
    }

    public Drawable p(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.e) == null) {
                this.e = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = p(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    public /* synthetic */ mo(Object obj, Object obj2) {
        this.d = obj;
        this.e = obj2;
    }

    public mo(kl0 kl0Var, vx0 vx0Var) {
        kl0Var.getClass();
        vx0Var.getClass();
        this.d = kl0Var;
        this.e = vx0Var;
    }

    public mo(AbsSeekBar absSeekBar) {
        this.d = absSeekBar;
    }
}
