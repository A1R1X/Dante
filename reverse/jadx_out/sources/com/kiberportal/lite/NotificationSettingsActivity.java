package com.kiberportal.lite;

import android.os.Bundle;
import android.view.View;
import android.widget.Switch;
import android.widget.TextView;
import defpackage.j4;
import defpackage.jh0;
import defpackage.tf;
import defpackage.ys0;
import defpackage.z80;
import go.kiberportal.gojni.R;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class NotificationSettingsActivity extends j4 {
    public static final /* synthetic */ int B = 0;

    @Override // defpackage.j4, androidx.activity.a, defpackage.lh, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        z80 z80Var = z80.a;
        z80.g(this);
        setContentView(R.layout.activity_notification_settings);
        Set set = jh0.a;
        View viewFindViewById = findViewById(android.R.id.content);
        viewFindViewById.getClass();
        jh0.a(viewFindViewById);
        tf tfVar = new tf(this);
        Switch r0 = (Switch) findViewById(R.id.sw_notification_details);
        TextView textView = (TextView) findViewById(R.id.tv_notification_preview);
        r0.setChecked(tfVar.b.getBoolean("notification_details_enabled", true));
        textView.setText(r0.isChecked() ? "В шторке: Киберпортал VPN — AWG PROTON · NL · ↓ 1,4 МБ/с ↑ 0,2 МБ/с" : "В шторке: Киберпортал VPN");
        r0.setOnCheckedChangeListener(new ys0(tfVar, this, textView, 2));
    }
}
