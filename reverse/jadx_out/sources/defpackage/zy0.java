package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class zy0 extends m0 {
    public final TextInputLayout d;

    public zy0(TextInputLayout textInputLayout) {
        this.d = textInputLayout;
    }

    @Override // defpackage.m0
    public final void d(View view, z0 z0Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = z0Var.a;
        this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        TextInputLayout textInputLayout = this.d;
        EditText editText = textInputLayout.getEditText();
        CharSequence text = editText != null ? editText.getText() : null;
        CharSequence hint = textInputLayout.getHint();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        boolean zIsEmpty2 = TextUtils.isEmpty(hint);
        boolean z = textInputLayout.x0;
        boolean zIsEmpty3 = TextUtils.isEmpty(error);
        boolean z2 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
        String string = !zIsEmpty2 ? hint.toString() : "";
        gw0 gw0Var = textInputLayout.e;
        v6 v6Var = gw0Var.e;
        if (v6Var.getVisibility() == 0) {
            accessibilityNodeInfo.setLabelFor(v6Var);
            accessibilityNodeInfo.setTraversalAfter(v6Var);
        } else {
            accessibilityNodeInfo.setTraversalAfter(gw0Var.g);
        }
        if (!zIsEmpty) {
            z0Var.k(text);
        } else if (!TextUtils.isEmpty(string)) {
            z0Var.k(string);
            if (!z && placeholderText != null) {
                z0Var.k(string + ", " + ((Object) placeholderText));
            }
        } else if (placeholderText != null) {
            z0Var.k(placeholderText);
        }
        if (!TextUtils.isEmpty(string)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                z0Var.j(string);
            } else {
                if (!zIsEmpty) {
                    string = ((Object) text) + ", " + string;
                }
                z0Var.k(string);
            }
            if (i >= 26) {
                accessibilityNodeInfo.setShowingHintText(zIsEmpty);
            } else {
                z0Var.h(4, zIsEmpty);
            }
        }
        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
        if (z2) {
            if (zIsEmpty3) {
                error = counterOverflowDescription;
            }
            accessibilityNodeInfo.setError(error);
        }
        v6 v6Var2 = textInputLayout.m.y;
        if (v6Var2 != null) {
            accessibilityNodeInfo.setLabelFor(v6Var2);
        }
        textInputLayout.f.b().m(z0Var);
    }

    @Override // defpackage.m0
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        super.e(view, accessibilityEvent);
        this.d.f.b().n(accessibilityEvent);
    }
}
