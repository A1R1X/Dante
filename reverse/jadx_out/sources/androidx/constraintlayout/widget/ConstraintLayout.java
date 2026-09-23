package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import defpackage.bl0;
import defpackage.fj;
import defpackage.fn0;
import defpackage.g00;
import defpackage.ge;
import defpackage.h00;
import defpackage.r60;
import defpackage.si;
import defpackage.sj;
import defpackage.ti;
import defpackage.tj;
import defpackage.ui;
import defpackage.uu0;
import defpackage.vi;
import defpackage.wi;
import defpackage.wj;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static uu0 s;
    public final SparseArray d;
    public final ArrayList e;
    public final tj f;
    public int g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public int l;
    public fj m;
    public bl0 n;
    public int o;
    public HashMap p;
    public final SparseArray q;
    public final vi r;

    public ConstraintLayout(Context context, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        super(context, attributeSet);
        this.d = new SparseArray();
        this.e = new ArrayList(4);
        this.f = new tj();
        this.g = 0;
        this.h = 0;
        this.i = Integer.MAX_VALUE;
        this.j = Integer.MAX_VALUE;
        this.k = true;
        this.l = 257;
        this.m = null;
        this.n = null;
        this.o = -1;
        this.p = new HashMap();
        this.q = new SparseArray();
        this.r = new vi(this, this);
        i(attributeSet, 0);
    }

    public static ui g() {
        ui uiVar = new ui(-2, -2);
        uiVar.a = -1;
        uiVar.b = -1;
        uiVar.c = -1.0f;
        uiVar.d = true;
        uiVar.e = -1;
        uiVar.f = -1;
        uiVar.g = -1;
        uiVar.h = -1;
        uiVar.i = -1;
        uiVar.j = -1;
        uiVar.k = -1;
        uiVar.l = -1;
        uiVar.m = -1;
        uiVar.n = -1;
        uiVar.o = -1;
        uiVar.p = -1;
        uiVar.q = 0;
        uiVar.r = 0.0f;
        uiVar.s = -1;
        uiVar.t = -1;
        uiVar.u = -1;
        uiVar.v = -1;
        uiVar.w = Integer.MIN_VALUE;
        uiVar.x = Integer.MIN_VALUE;
        uiVar.y = Integer.MIN_VALUE;
        uiVar.z = Integer.MIN_VALUE;
        uiVar.A = Integer.MIN_VALUE;
        uiVar.B = Integer.MIN_VALUE;
        uiVar.C = Integer.MIN_VALUE;
        uiVar.D = 0;
        uiVar.E = 0.5f;
        uiVar.F = 0.5f;
        uiVar.G = null;
        uiVar.H = -1.0f;
        uiVar.I = -1.0f;
        uiVar.J = 0;
        uiVar.K = 0;
        uiVar.L = 0;
        uiVar.M = 0;
        uiVar.N = 0;
        uiVar.O = 0;
        uiVar.P = 0;
        uiVar.Q = 0;
        uiVar.R = 1.0f;
        uiVar.S = 1.0f;
        uiVar.T = -1;
        uiVar.U = -1;
        uiVar.V = -1;
        uiVar.W = false;
        uiVar.X = false;
        uiVar.Y = null;
        uiVar.Z = 0;
        uiVar.a0 = true;
        uiVar.b0 = true;
        uiVar.c0 = false;
        uiVar.d0 = false;
        uiVar.e0 = false;
        uiVar.f0 = -1;
        uiVar.g0 = -1;
        uiVar.h0 = -1;
        uiVar.i0 = -1;
        uiVar.j0 = Integer.MIN_VALUE;
        uiVar.k0 = Integer.MIN_VALUE;
        uiVar.l0 = 0.5f;
        uiVar.p0 = new sj();
        return uiVar;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static uu0 getSharedValues() {
        if (s == null) {
            uu0 uu0Var = new uu0();
            new SparseIntArray();
            new HashMap();
            s = uu0Var;
        }
        return s;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ui;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws NumberFormatException {
        Object tag;
        int size;
        ArrayList arrayList = this.e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((si) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.k = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ui uiVar = new ui(context, attributeSet);
        uiVar.a = -1;
        uiVar.b = -1;
        uiVar.c = -1.0f;
        uiVar.d = true;
        uiVar.e = -1;
        uiVar.f = -1;
        uiVar.g = -1;
        uiVar.h = -1;
        uiVar.i = -1;
        uiVar.j = -1;
        uiVar.k = -1;
        uiVar.l = -1;
        uiVar.m = -1;
        uiVar.n = -1;
        uiVar.o = -1;
        uiVar.p = -1;
        uiVar.q = 0;
        uiVar.r = 0.0f;
        uiVar.s = -1;
        uiVar.t = -1;
        uiVar.u = -1;
        uiVar.v = -1;
        uiVar.w = Integer.MIN_VALUE;
        uiVar.x = Integer.MIN_VALUE;
        uiVar.y = Integer.MIN_VALUE;
        uiVar.z = Integer.MIN_VALUE;
        uiVar.A = Integer.MIN_VALUE;
        uiVar.B = Integer.MIN_VALUE;
        uiVar.C = Integer.MIN_VALUE;
        uiVar.D = 0;
        uiVar.E = 0.5f;
        uiVar.F = 0.5f;
        uiVar.G = null;
        uiVar.H = -1.0f;
        uiVar.I = -1.0f;
        uiVar.J = 0;
        uiVar.K = 0;
        uiVar.L = 0;
        uiVar.M = 0;
        uiVar.N = 0;
        uiVar.O = 0;
        uiVar.P = 0;
        uiVar.Q = 0;
        uiVar.R = 1.0f;
        uiVar.S = 1.0f;
        uiVar.T = -1;
        uiVar.U = -1;
        uiVar.V = -1;
        uiVar.W = false;
        uiVar.X = false;
        uiVar.Y = null;
        uiVar.Z = 0;
        uiVar.a0 = true;
        uiVar.b0 = true;
        uiVar.c0 = false;
        uiVar.d0 = false;
        uiVar.e0 = false;
        uiVar.f0 = -1;
        uiVar.g0 = -1;
        uiVar.h0 = -1;
        uiVar.i0 = -1;
        uiVar.j0 = Integer.MIN_VALUE;
        uiVar.k0 = Integer.MIN_VALUE;
        uiVar.l0 = 0.5f;
        uiVar.p0 = new sj();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fn0.b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            int i2 = ti.a.get(index);
            switch (i2) {
                case 1:
                    uiVar.V = typedArrayObtainStyledAttributes.getInt(index, uiVar.V);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.p);
                    uiVar.p = resourceId;
                    if (resourceId == -1) {
                        uiVar.p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    uiVar.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uiVar.q);
                    break;
                case 4:
                    float f = typedArrayObtainStyledAttributes.getFloat(index, uiVar.r) % 360.0f;
                    uiVar.r = f;
                    if (f < 0.0f) {
                        uiVar.r = (360.0f - f) % 360.0f;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    uiVar.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, uiVar.a);
                    break;
                case 6:
                    uiVar.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, uiVar.b);
                    break;
                case 7:
                    uiVar.c = typedArrayObtainStyledAttributes.getFloat(index, uiVar.c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.e);
                    uiVar.e = resourceId2;
                    if (resourceId2 == -1) {
                        uiVar.e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.f);
                    uiVar.f = resourceId3;
                    if (resourceId3 == -1) {
                        uiVar.f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.g);
                    uiVar.g = resourceId4;
                    if (resourceId4 == -1) {
                        uiVar.g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.h);
                    uiVar.h = resourceId5;
                    if (resourceId5 == -1) {
                        uiVar.h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.i);
                    uiVar.i = resourceId6;
                    if (resourceId6 == -1) {
                        uiVar.i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.j);
                    uiVar.j = resourceId7;
                    if (resourceId7 == -1) {
                        uiVar.j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.k);
                    uiVar.k = resourceId8;
                    if (resourceId8 == -1) {
                        uiVar.k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.l);
                    uiVar.l = resourceId9;
                    if (resourceId9 == -1) {
                        uiVar.l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.m);
                    uiVar.m = resourceId10;
                    if (resourceId10 == -1) {
                        uiVar.m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.s);
                    uiVar.s = resourceId11;
                    if (resourceId11 == -1) {
                        uiVar.s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.t);
                    uiVar.t = resourceId12;
                    if (resourceId12 == -1) {
                        uiVar.t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.u);
                    uiVar.u = resourceId13;
                    if (resourceId13 == -1) {
                        uiVar.u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.v);
                    uiVar.v = resourceId14;
                    if (resourceId14 == -1) {
                        uiVar.v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 21:
                    uiVar.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uiVar.w);
                    break;
                case 22:
                    uiVar.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uiVar.x);
                    break;
                case 23:
                    uiVar.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uiVar.y);
                    break;
                case 24:
                    uiVar.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uiVar.z);
                    break;
                case 25:
                    uiVar.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uiVar.A);
                    break;
                case 26:
                    uiVar.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uiVar.B);
                    break;
                case 27:
                    uiVar.W = typedArrayObtainStyledAttributes.getBoolean(index, uiVar.W);
                    break;
                case 28:
                    uiVar.X = typedArrayObtainStyledAttributes.getBoolean(index, uiVar.X);
                    break;
                case 29:
                    uiVar.E = typedArrayObtainStyledAttributes.getFloat(index, uiVar.E);
                    break;
                case 30:
                    uiVar.F = typedArrayObtainStyledAttributes.getFloat(index, uiVar.F);
                    break;
                case 31:
                    int i3 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    uiVar.L = i3;
                    if (i3 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case 32:
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    uiVar.M = i4;
                    if (i4 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case 33:
                    try {
                        uiVar.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uiVar.N);
                        break;
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, uiVar.N) == -2) {
                            uiVar.N = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 34:
                    try {
                        uiVar.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uiVar.P);
                        break;
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, uiVar.P) == -2) {
                            uiVar.P = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 35:
                    uiVar.R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, uiVar.R));
                    uiVar.L = 2;
                    break;
                case 36:
                    try {
                        uiVar.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uiVar.O);
                        break;
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, uiVar.O) == -2) {
                            uiVar.O = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 37:
                    try {
                        uiVar.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uiVar.Q);
                        break;
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, uiVar.Q) == -2) {
                            uiVar.Q = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 38:
                    uiVar.S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, uiVar.S));
                    uiVar.M = 2;
                    break;
                default:
                    switch (i2) {
                        case 44:
                            fj.h(uiVar, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            uiVar.H = typedArrayObtainStyledAttributes.getFloat(index, uiVar.H);
                            break;
                        case 46:
                            uiVar.I = typedArrayObtainStyledAttributes.getFloat(index, uiVar.I);
                            break;
                        case 47:
                            uiVar.J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            uiVar.K = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            uiVar.T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, uiVar.T);
                            break;
                        case 50:
                            uiVar.U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, uiVar.U);
                            break;
                        case 51:
                            uiVar.Y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.n);
                            uiVar.n = resourceId15;
                            if (resourceId15 == -1) {
                                uiVar.n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                break;
                            } else {
                                break;
                            }
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, uiVar.o);
                            uiVar.o = resourceId16;
                            if (resourceId16 == -1) {
                                uiVar.o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                break;
                            } else {
                                break;
                            }
                        case 54:
                            uiVar.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uiVar.D);
                            break;
                        case 55:
                            uiVar.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uiVar.C);
                            break;
                        default:
                            switch (i2) {
                                case 64:
                                    fj.g(uiVar, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    fj.g(uiVar, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    uiVar.Z = typedArrayObtainStyledAttributes.getInt(index, uiVar.Z);
                                    break;
                                case 67:
                                    uiVar.d = typedArrayObtainStyledAttributes.getBoolean(index, uiVar.d);
                                    break;
                            }
                    }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        uiVar.a();
        return uiVar;
    }

    public int getMaxHeight() {
        return this.j;
    }

    public int getMaxWidth() {
        return this.i;
    }

    public int getMinHeight() {
        return this.h;
    }

    public int getMinWidth() {
        return this.g;
    }

    public int getOptimizationLevel() {
        return this.f.D0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        tj tjVar = this.f;
        if (tjVar.j == null) {
            int id2 = getId();
            if (id2 != -1) {
                tjVar.j = getContext().getResources().getResourceEntryName(id2);
            } else {
                tjVar.j = "parent";
            }
        }
        if (tjVar.h0 == null) {
            tjVar.h0 = tjVar.j;
            Log.v("ConstraintLayout", " setDebugName " + tjVar.h0);
        }
        ArrayList arrayList = tjVar.q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sj sjVar = (sj) obj;
            View view = sjVar.f0;
            if (view != null) {
                if (sjVar.j == null && (id = view.getId()) != -1) {
                    sjVar.j = getContext().getResources().getResourceEntryName(id);
                }
                if (sjVar.h0 == null) {
                    sjVar.h0 = sjVar.j;
                    Log.v("ConstraintLayout", " setDebugName " + sjVar.h0);
                }
            }
        }
        tjVar.n(sb);
        return sb.toString();
    }

    public final sj h(View view) {
        if (view == this) {
            return this.f;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof ui) {
            return ((ui) view.getLayoutParams()).p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof ui) {
            return ((ui) view.getLayoutParams()).p0;
        }
        return null;
    }

    public final void i(AttributeSet attributeSet, int i) throws XmlPullParserException, IOException {
        tj tjVar = this.f;
        tjVar.f0 = this;
        vi viVar = this.r;
        tjVar.u0 = viVar;
        tjVar.s0.f = viVar;
        this.d.put(getId(), this);
        this.m = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, fn0.b, i, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 16) {
                    this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.g);
                } else if (index == 17) {
                    this.h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.h);
                } else if (index == 14) {
                    this.i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.i);
                } else if (index == 15) {
                    this.j = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.j);
                } else if (index == 113) {
                    this.l = typedArrayObtainStyledAttributes.getInt(index, this.l);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            j(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.n = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        fj fjVar = new fj();
                        this.m = fjVar;
                        fjVar.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.m = null;
                    }
                    this.o = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        tjVar.D0 = this.l;
        r60.q = tjVar.W(512);
    }

    public final void j(int i) throws XmlPullParserException, Resources.NotFoundException, IOException {
        String str;
        Context context = getContext();
        bl0 bl0Var = new bl0();
        bl0Var.d = new SparseArray();
        bl0Var.e = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            ge geVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                bl0Var.f(context, xml);
                                break;
                            } else {
                                break;
                            }
                        case 80204913:
                            if (name.equals("State")) {
                                ge geVar2 = new ge(context, xml);
                                ((SparseArray) bl0Var.d).put(geVar2.a, geVar2);
                                geVar = geVar2;
                                break;
                            } else {
                                break;
                            }
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                wi wiVar = new wi(context, xml);
                                if (geVar != null) {
                                    ((ArrayList) geVar.c).add(wiVar);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                    }
                }
            }
        } catch (IOException e) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i, e);
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i, e2);
        }
        this.n = bl0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0368  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(defpackage.tj r28, int r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 1754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.k(tj, int, int, int):void");
    }

    public final void l(sj sjVar, ui uiVar, SparseArray sparseArray, int i, int i2) {
        View view = (View) this.d.get(i);
        sj sjVar2 = (sj) sparseArray.get(i);
        if (sjVar2 == null || view == null || !(view.getLayoutParams() instanceof ui)) {
            return;
        }
        uiVar.c0 = true;
        if (i2 == 6) {
            ui uiVar2 = (ui) view.getLayoutParams();
            uiVar2.c0 = true;
            uiVar2.p0.E = true;
        }
        sjVar.i(6).b(sjVar2.i(i2), uiVar.D, uiVar.C, true);
        sjVar.E = true;
        sjVar.i(3).j();
        sjVar.i(5).j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            ui uiVar = (ui) childAt.getLayoutParams();
            sj sjVar = uiVar.p0;
            if (childAt.getVisibility() != 8 || uiVar.d0 || uiVar.e0 || zIsInEditMode) {
                int iR = sjVar.r();
                int iS = sjVar.s();
                childAt.layout(iR, iS, sjVar.q() + iR, sjVar.k() + iS);
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((si) arrayList.get(i6)).getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0552  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r35, int r36) throws android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        sj sjVarH = h(view);
        if ((view instanceof g00) && !(sjVarH instanceof h00)) {
            ui uiVar = (ui) view.getLayoutParams();
            h00 h00Var = new h00();
            uiVar.p0 = h00Var;
            uiVar.d0 = true;
            h00Var.S(uiVar.V);
        }
        if (view instanceof si) {
            si siVar = (si) view;
            siVar.i();
            ((ui) view.getLayoutParams()).e0 = true;
            ArrayList arrayList = this.e;
            if (!arrayList.contains(siVar)) {
                arrayList.add(siVar);
            }
        }
        this.d.put(view.getId(), view);
        this.k = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.d.remove(view.getId());
        sj sjVarH = h(view);
        this.f.q0.remove(sjVarH);
        sjVarH.C();
        this.e.remove(view);
        this.k = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.k = true;
        super.requestLayout();
    }

    public void setConstraintSet(fj fjVar) {
        this.m = fjVar;
    }

    @Override // android.view.View
    public void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.d;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.j) {
            return;
        }
        this.j = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.i) {
            return;
        }
        this.i = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.h) {
            return;
        }
        this.h = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.g) {
            return;
        }
        this.g = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(wj wjVar) {
        bl0 bl0Var = this.n;
        if (bl0Var != null) {
            bl0Var.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.l = i;
        tj tjVar = this.f;
        tjVar.D0 = i;
        r60.q = tjVar.W(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) throws XmlPullParserException, IOException {
        super(context, attributeSet, i);
        this.d = new SparseArray();
        this.e = new ArrayList(4);
        this.f = new tj();
        this.g = 0;
        this.h = 0;
        this.i = Integer.MAX_VALUE;
        this.j = Integer.MAX_VALUE;
        this.k = true;
        this.l = 257;
        this.m = null;
        this.n = null;
        this.o = -1;
        this.p = new HashMap();
        this.q = new SparseArray();
        this.r = new vi(this, this);
        i(attributeSet, i);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ui uiVar = new ui(layoutParams);
        uiVar.a = -1;
        uiVar.b = -1;
        uiVar.c = -1.0f;
        uiVar.d = true;
        uiVar.e = -1;
        uiVar.f = -1;
        uiVar.g = -1;
        uiVar.h = -1;
        uiVar.i = -1;
        uiVar.j = -1;
        uiVar.k = -1;
        uiVar.l = -1;
        uiVar.m = -1;
        uiVar.n = -1;
        uiVar.o = -1;
        uiVar.p = -1;
        uiVar.q = 0;
        uiVar.r = 0.0f;
        uiVar.s = -1;
        uiVar.t = -1;
        uiVar.u = -1;
        uiVar.v = -1;
        uiVar.w = Integer.MIN_VALUE;
        uiVar.x = Integer.MIN_VALUE;
        uiVar.y = Integer.MIN_VALUE;
        uiVar.z = Integer.MIN_VALUE;
        uiVar.A = Integer.MIN_VALUE;
        uiVar.B = Integer.MIN_VALUE;
        uiVar.C = Integer.MIN_VALUE;
        uiVar.D = 0;
        uiVar.E = 0.5f;
        uiVar.F = 0.5f;
        uiVar.G = null;
        uiVar.H = -1.0f;
        uiVar.I = -1.0f;
        uiVar.J = 0;
        uiVar.K = 0;
        uiVar.L = 0;
        uiVar.M = 0;
        uiVar.N = 0;
        uiVar.O = 0;
        uiVar.P = 0;
        uiVar.Q = 0;
        uiVar.R = 1.0f;
        uiVar.S = 1.0f;
        uiVar.T = -1;
        uiVar.U = -1;
        uiVar.V = -1;
        uiVar.W = false;
        uiVar.X = false;
        uiVar.Y = null;
        uiVar.Z = 0;
        uiVar.a0 = true;
        uiVar.b0 = true;
        uiVar.c0 = false;
        uiVar.d0 = false;
        uiVar.e0 = false;
        uiVar.f0 = -1;
        uiVar.g0 = -1;
        uiVar.h0 = -1;
        uiVar.i0 = -1;
        uiVar.j0 = Integer.MIN_VALUE;
        uiVar.k0 = Integer.MIN_VALUE;
        uiVar.l0 = 0.5f;
        uiVar.p0 = new sj();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) uiVar).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) uiVar).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) uiVar).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) uiVar).bottomMargin = marginLayoutParams.bottomMargin;
            uiVar.setMarginStart(marginLayoutParams.getMarginStart());
            uiVar.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        if (!(layoutParams instanceof ui)) {
            return uiVar;
        }
        ui uiVar2 = (ui) layoutParams;
        uiVar.a = uiVar2.a;
        uiVar.b = uiVar2.b;
        uiVar.c = uiVar2.c;
        uiVar.d = uiVar2.d;
        uiVar.e = uiVar2.e;
        uiVar.f = uiVar2.f;
        uiVar.g = uiVar2.g;
        uiVar.h = uiVar2.h;
        uiVar.i = uiVar2.i;
        uiVar.j = uiVar2.j;
        uiVar.k = uiVar2.k;
        uiVar.l = uiVar2.l;
        uiVar.m = uiVar2.m;
        uiVar.n = uiVar2.n;
        uiVar.o = uiVar2.o;
        uiVar.p = uiVar2.p;
        uiVar.q = uiVar2.q;
        uiVar.r = uiVar2.r;
        uiVar.s = uiVar2.s;
        uiVar.t = uiVar2.t;
        uiVar.u = uiVar2.u;
        uiVar.v = uiVar2.v;
        uiVar.w = uiVar2.w;
        uiVar.x = uiVar2.x;
        uiVar.y = uiVar2.y;
        uiVar.z = uiVar2.z;
        uiVar.A = uiVar2.A;
        uiVar.B = uiVar2.B;
        uiVar.C = uiVar2.C;
        uiVar.D = uiVar2.D;
        uiVar.E = uiVar2.E;
        uiVar.F = uiVar2.F;
        uiVar.G = uiVar2.G;
        uiVar.H = uiVar2.H;
        uiVar.I = uiVar2.I;
        uiVar.J = uiVar2.J;
        uiVar.K = uiVar2.K;
        uiVar.W = uiVar2.W;
        uiVar.X = uiVar2.X;
        uiVar.L = uiVar2.L;
        uiVar.M = uiVar2.M;
        uiVar.N = uiVar2.N;
        uiVar.P = uiVar2.P;
        uiVar.O = uiVar2.O;
        uiVar.Q = uiVar2.Q;
        uiVar.R = uiVar2.R;
        uiVar.S = uiVar2.S;
        uiVar.T = uiVar2.T;
        uiVar.U = uiVar2.U;
        uiVar.V = uiVar2.V;
        uiVar.a0 = uiVar2.a0;
        uiVar.b0 = uiVar2.b0;
        uiVar.c0 = uiVar2.c0;
        uiVar.d0 = uiVar2.d0;
        uiVar.f0 = uiVar2.f0;
        uiVar.g0 = uiVar2.g0;
        uiVar.h0 = uiVar2.h0;
        uiVar.i0 = uiVar2.i0;
        uiVar.j0 = uiVar2.j0;
        uiVar.k0 = uiVar2.k0;
        uiVar.l0 = uiVar2.l0;
        uiVar.Y = uiVar2.Y;
        uiVar.Z = uiVar2.Z;
        uiVar.p0 = uiVar2.p0;
        return uiVar;
    }
}
