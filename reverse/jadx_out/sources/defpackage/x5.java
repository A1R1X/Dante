package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class x5 {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        ek g81Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                g81Var = new g81(clipData, 3);
            } else {
                fk fkVar = new fk();
                fkVar.e = clipData;
                fkVar.f = 3;
                g81Var = fkVar;
            }
            w41.h(textView, g81Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        ek g81Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            g81Var = new g81(clipData, 3);
        } else {
            fk fkVar = new fk();
            fkVar.e = clipData;
            fkVar.f = 3;
            g81Var = fkVar;
        }
        w41.h(view, g81Var.build());
        return true;
    }
}
