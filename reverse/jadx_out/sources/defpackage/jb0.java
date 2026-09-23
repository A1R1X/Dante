package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import go.kiberportal.gojni.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class jb0<S> extends ep {
    public CharSequence A0;
    public TextView B0;
    public CheckableImageButton C0;
    public mb0 D0;
    public boolean E0;
    public CharSequence F0;
    public CharSequence G0;
    public final LinkedHashSet j0;
    public final LinkedHashSet k0;
    public int l0;
    public ah0 m0;
    public wb n0;
    public db0 o0;
    public int p0;
    public CharSequence q0;
    public boolean r0;
    public int s0;
    public int t0;
    public CharSequence u0;
    public int v0;
    public CharSequence w0;
    public int x0;
    public CharSequence y0;
    public int z0;

    public jb0() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.j0 = new LinkedHashSet();
        this.k0 = new LinkedHashSet();
    }

    public static int H(Context context) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar calendarB = h31.b();
        calendarB.set(5, 1);
        Calendar calendarA = h31.a(calendarB);
        calendarA.get(2);
        calendarA.get(1);
        int maximum = calendarA.getMaximum(7);
        calendarA.getActualMaximum(5);
        calendarA.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean I(Context context, int i) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(z11.L(R.attr.materialCalendarStyle, context, db0.class.getCanonicalName()).data, new int[]{i});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    @Override // defpackage.ep
    public final Dialog F() {
        Context contextB = B();
        B();
        int i = this.l0;
        if (i == 0) {
            G();
            throw null;
        }
        Dialog dialog = new Dialog(contextB, i);
        Context context = dialog.getContext();
        this.r0 = I(context, android.R.attr.windowFullscreen);
        this.D0 = new mb0(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, kn0.l, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.D0.h(context);
        this.D0.j(ColorStateList.valueOf(color));
        mb0 mb0Var = this.D0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = w41.a;
        mb0Var.i(l41.i(decorView));
        return dialog;
    }

    public final void G() {
        if (this.i.getParcelable("DATE_SELECTOR_KEY") == null) {
            return;
        }
        s7.m();
    }

    @Override // defpackage.ep, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.j0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // defpackage.ep, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.k0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.H;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // defpackage.ep, defpackage.hx
    public final void r(Bundle bundle) throws Resources.NotFoundException {
        super.r(bundle);
        if (bundle == null) {
            bundle = this.i;
        }
        this.l0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") != null) {
            s7.m();
            return;
        }
        this.n0 = (wb) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            s7.m();
            return;
        }
        this.p0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.q0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.s0 = bundle.getInt("INPUT_MODE_KEY");
        this.t0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.u0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.v0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.w0 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.x0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.y0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.z0 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.A0 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.q0;
        if (text == null) {
            text = B().getResources().getText(this.p0);
        }
        this.F0 = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), "\n");
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.G0 = text;
    }

    @Override // defpackage.hx
    public final View s(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(this.r0 ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.r0) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(H(context), -2));
        } else {
            viewInflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(H(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        WeakHashMap weakHashMap = w41.a;
        textView.setAccessibilityLiveRegion(1);
        this.C0 = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.B0 = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        this.C0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.C0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, wa.i(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], wa.i(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.C0.setChecked(this.s0 != 0);
        w41.l(this.C0, null);
        CheckableImageButton checkableImageButton2 = this.C0;
        this.C0.setContentDescription(this.s0 == 1 ? checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
        this.C0.setOnClickListener(new ne(4, this));
        G();
        throw null;
    }

    @Override // defpackage.ep, defpackage.hx
    public final void w(Bundle bundle) {
        super.w(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.l0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        wb wbVar = this.n0;
        vb vbVar = new vb();
        long j = wbVar.d.i;
        long j2 = wbVar.e.i;
        vbVar.a = Long.valueOf(wbVar.g.i);
        int i = wbVar.h;
        tm tmVar = wbVar.f;
        db0 db0Var = this.o0;
        vc0 vc0Var = db0Var == null ? null : db0Var.Z;
        if (vc0Var != null) {
            vbVar.a = Long.valueOf(vc0Var.i);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", tmVar);
        vc0 vc0VarB = vc0.b(j);
        vc0 vc0VarB2 = vc0.b(j2);
        tm tmVar2 = (tm) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = vbVar.a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new wb(vc0VarB, vc0VarB2, tmVar2, l == null ? null : vc0.b(l.longValue()), i));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.p0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.q0);
        bundle.putInt("INPUT_MODE_KEY", this.s0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.t0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.u0);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.v0);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.w0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.x0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.y0);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.z0);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.A0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ep, defpackage.hx
    public final void x() throws Resources.NotFoundException {
        r91 s91Var;
        r91 s91Var2;
        super.x();
        Dialog dialog = this.f0;
        if (dialog == null) {
            throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
        }
        Window window = dialog.getWindow();
        if (this.r0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.D0);
            if (!this.E0) {
                View viewFindViewById = C().findViewById(R.id.fullscreen_header);
                ColorStateList colorStateListG = wa.g(viewFindViewById.getBackground());
                Integer numValueOf = colorStateListG != null ? Integer.valueOf(colorStateListG.getDefaultColor()) : null;
                boolean z = false;
                boolean z2 = numValueOf == null || numValueOf.intValue() == 0;
                int iC = jc1.C(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z2) {
                    numValueOf = Integer.valueOf(iC);
                }
                z30.Z(window, false);
                window.getContext();
                int iD = Build.VERSION.SDK_INT < 27 ? rg.d(jc1.C(window.getContext(), android.R.attr.navigationBarColor, -16777216), 128) : 0;
                window.setStatusBarColor(0);
                window.setNavigationBarColor(iD);
                boolean z3 = jc1.K(0) || jc1.K(numValueOf.intValue());
                gq gqVar = new gq(window.getDecorView(), 25);
                int i = Build.VERSION.SDK_INT;
                if (i >= 30) {
                    t91 t91Var = new t91(window.getInsetsController(), gqVar);
                    t91Var.t = window;
                    s91Var = t91Var;
                } else {
                    s91Var = i >= 26 ? new s91(window, gqVar) : new r91(window, gqVar);
                }
                s91Var.N(z3);
                boolean zK = jc1.K(iC);
                if (jc1.K(iD) || (iD == 0 && zK)) {
                    z = true;
                }
                gq gqVar2 = new gq(window.getDecorView(), 25);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 30) {
                    t91 t91Var2 = new t91(window.getInsetsController(), gqVar2);
                    t91Var2.t = window;
                    s91Var2 = t91Var2;
                } else {
                    s91Var2 = i2 >= 26 ? new s91(window, gqVar2) : new r91(window, gqVar2);
                }
                s91Var2.M(z);
                ib0 ib0Var = new ib0(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingTop());
                WeakHashMap weakHashMap = w41.a;
                l41.u(viewFindViewById, ib0Var);
                this.E0 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = B().getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.D0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            View decorView = window.getDecorView();
            Dialog dialog2 = this.f0;
            if (dialog2 == null) {
                throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
            }
            decorView.setOnTouchListener(new r30(dialog2, rect));
        }
        B();
        int i3 = this.l0;
        if (i3 == 0) {
            G();
            throw null;
        }
        G();
        wb wbVar = this.n0;
        db0 db0Var = new db0();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i3);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", wbVar);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", wbVar.g);
        db0Var.E(bundle);
        this.o0 = db0Var;
        ah0 ah0Var = db0Var;
        if (this.s0 == 1) {
            G();
            wb wbVar2 = this.n0;
            ah0 nb0Var = new nb0();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i3);
            bundle2.putParcelable("DATE_SELECTOR_KEY", null);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", wbVar2);
            nb0Var.E(bundle2);
            ah0Var = nb0Var;
        }
        this.m0 = ah0Var;
        this.B0.setText((this.s0 == 1 && B().getResources().getConfiguration().orientation == 2) ? this.G0 : this.F0);
        G();
        throw null;
    }

    @Override // defpackage.ep, defpackage.hx
    public final void y() {
        this.m0.W.clear();
        super.y();
    }
}
