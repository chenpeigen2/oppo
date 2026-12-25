package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import com.oplus.systemui.keyguard.view.GeneralFontVariationTextView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QuickLaunchTextView extends GeneralFontVariationTextView {
    private String lastFontVariation;

    public QuickLaunchTextView(Context context) {
        super(context, null, 0, 6, null);
        this.lastFontVariation = "";
        setText("");
        setGravity(17);
        setTextColor(-1);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTypeface(Typeface.DEFAULT);
        String fontVariationSettings = new Paint().getFontVariationSettings();
        if (Intrinsics.areEqual(fontVariationSettings, this.lastFontVariation)) {
            return;
        }
        this.lastFontVariation = fontVariationSettings;
        if (fontVariationSettings == null) {
            fontVariationSettings = "'wght' 550";
        }
        setFontVariationSettings(fontVariationSettings);
    }
}
