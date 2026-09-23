package com.kiberportal.lite;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import defpackage.a40;
import defpackage.au;
import defpackage.du;
import defpackage.ip0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class FlowRadioGroup extends RadioGroup {
    public List d;
    public boolean e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowRadioGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.d = au.d;
    }

    public static final void a(ArrayList arrayList, FlowRadioGroup flowRadioGroup, int i, ip0 ip0Var, ip0 ip0Var2, ip0 ip0Var3) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = flowRadioGroup.e;
        int paddingLeft = flowRadioGroup.getPaddingLeft();
        if (!z) {
            paddingLeft += Math.max(0, (i - ip0Var.d) / 2);
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            View view = (View) obj;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i3 = marginLayoutParams.leftMargin + paddingLeft;
            view.layout(i3, ip0Var2.d + marginLayoutParams.topMargin, view.getMeasuredWidth() + i3, view.getMeasuredHeight() + ip0Var2.d + marginLayoutParams.topMargin);
            paddingLeft += view.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        }
        ip0Var2.d += ip0Var3.d;
        arrayList.clear();
        ip0Var.d = 0;
        ip0Var3.d = 0;
    }

    public final Set b() {
        if (this.d.isEmpty()) {
            return du.d;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = this.d.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) it.next()).intValue();
            linkedHashSet.add(Integer.valueOf(iIntValue));
        }
        return linkedHashSet;
    }

    public final boolean getAlignRowsToStart() {
        return this.e;
    }

    public final List<Integer> getRowPlan() {
        return this.d;
    }

    public final boolean getUniformItemWidth() {
        return this.f;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FlowRadioGroup flowRadioGroup;
        int paddingLeft = ((i3 - i) - getPaddingLeft()) - getPaddingRight();
        Set setB = b();
        ArrayList arrayList = new ArrayList();
        ip0 ip0Var = new ip0();
        ip0 ip0Var2 = new ip0();
        ip0 ip0Var3 = new ip0();
        ip0Var3.d = getPaddingTop();
        int childCount = getChildCount();
        int i5 = 0;
        int i6 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                layoutParams.getClass();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                boolean zContains = setB.contains(Integer.valueOf(i6));
                i6++;
                if (arrayList.isEmpty() || (!zContains && (!setB.isEmpty() || ip0Var.d + measuredWidth <= paddingLeft))) {
                    flowRadioGroup = this;
                } else {
                    flowRadioGroup = this;
                    a(arrayList, flowRadioGroup, paddingLeft, ip0Var, ip0Var3, ip0Var2);
                }
                arrayList.add(childAt);
                ip0Var.d += measuredWidth;
                ip0Var2.d = Math.max(ip0Var2.d, measuredHeight);
            } else {
                flowRadioGroup = this;
            }
            i5++;
            this = flowRadioGroup;
        }
        a(arrayList, this, paddingLeft, ip0Var, ip0Var3, ip0Var2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int iMax;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        Set setB = b();
        int i4 = 8;
        if (this.f) {
            int childCount = getChildCount();
            iMax = 0;
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    layoutParams.getClass();
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                    iMax = Math.max(iMax, childAt.getMeasuredWidth());
                }
            }
            i3 = i2;
            if (size > 0 && iMax > size) {
                iMax = size;
            }
        } else {
            i3 = i2;
            iMax = 0;
        }
        int childCount2 = getChildCount();
        int i6 = 0;
        int i7 = 0;
        int iMax2 = 0;
        int i8 = 0;
        int iMax3 = 0;
        int i9 = 0;
        while (i7 < childCount2) {
            View childAt2 = getChildAt(i7);
            if (childAt2.getVisibility() != i4) {
                ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
                layoutParams2.getClass();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                if (iMax > 0) {
                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(iMax, 1073741824), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin + i6, marginLayoutParams2.height));
                    marginLayoutParams = marginLayoutParams2;
                } else {
                    marginLayoutParams = marginLayoutParams2;
                    measureChildWithMargins(childAt2, i, 0, i3, i6);
                }
                int measuredWidth = childAt2.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt2.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                boolean zContains = setB.contains(Integer.valueOf(i9));
                i9++;
                if (i8 > 0 && (zContains || (setB.isEmpty() && i8 + measuredWidth > size))) {
                    iMax2 = Math.max(iMax2, i8);
                    i6 += iMax3;
                    i8 = 0;
                    iMax3 = 0;
                }
                i8 += measuredWidth;
                iMax3 = Math.max(iMax3, measuredHeight);
            }
            i7++;
            i4 = 8;
        }
        int iResolveSize = View.resolveSize(getPaddingRight() + getPaddingLeft() + Math.max(iMax2, i8), i);
        int paddingTop = getPaddingTop();
        setMeasuredDimension(iResolveSize, View.resolveSize(getPaddingBottom() + paddingTop + i6 + iMax3, i3));
    }

    public final void setAlignRowsToStart(boolean z) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        requestLayout();
    }

    public final void setRowPlan(List<Integer> list) {
        list.getClass();
        if (a40.a(this.d, list)) {
            return;
        }
        this.d = list;
        requestLayout();
    }

    public final void setUniformItemWidth(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        requestLayout();
    }
}
