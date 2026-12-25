package com.oplus.systemui.qs.base.util;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.TextView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QsFontUtil {
    public static final String FONT_VARIATION_DEFAULT_VALUE = "'wght' 550";
    public static final QsFontUtil INSTANCE = new QsFontUtil();

    public static final void setTextFontVariation(TextView textView) {
        if (textView == null) {
            return;
        }
        textView.setTypeface(Typeface.DEFAULT);
        String fontVariationSettings = new Paint().getFontVariationSettings();
        if (fontVariationSettings == null) {
            textView.setFontVariationSettings("'wght' 550");
        } else {
            if (TextUtils.equals(fontVariationSettings, textView.getFontVariationSettings())) {
                return;
            }
            textView.setFontVariationSettings(fontVariationSettings);
        }
    }
}
