package defpackage;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.kiberportal.lite.SettingsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class st0 extends ClickableSpan {
    public final /* synthetic */ SettingsActivity d;

    public st0(SettingsActivity settingsActivity) {
        this.d = settingsActivity;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        view.getClass();
        int i = SettingsActivity.N0;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        SettingsActivity settingsActivity = this.d;
        if (jElapsedRealtime - settingsActivity.c0 < 1500) {
            return;
        }
        settingsActivity.c0 = jElapsedRealtime;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("tg://resolve?domain=strbypass"));
        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/strbypass"));
        try {
            if (intent.resolveActivity(settingsActivity.getPackageManager()) != null) {
                settingsActivity.startActivity(intent);
            } else {
                settingsActivity.startActivity(intent2);
            }
        } catch (Exception unused) {
            settingsActivity.startActivity(intent2);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setColor(Color.parseColor("#6C7CFF"));
        textPaint.clearShadowLayer();
    }
}
