package com.coui.appcompat.textutil;

import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.widget.TextView;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.version.COUIVersionUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class COUIChangeTextUtil {
    public static final float[] SCALE_LEVEL = {0.9f, 1.0f, 1.15f, 1.35f, 1.6f};

    public static void adaptBoldAndMediumFont(Paint paint) {
        if (paint != null) {
            if (COUIVersionUtil.getOSVersionCode() < 12) {
                paint.setFakeBoldText(true);
            } else {
                paint.setTypeface(Typeface.create("sans-serif-medium", 0));
            }
        }
    }

    public static void adaptFontSize(TextView textView, int i) {
        float textSize = textView.getTextSize();
        Configuration configuration = textView.getResources().getConfiguration();
        textView.getResources().getDisplayMetrics();
        float f = configuration.fontScale;
        int i2 = configuration.densityDpi;
        if (i2 == 300 || i2 == 296 || configuration.smallestScreenWidthDp <= 210) {
            f = 1.0f;
        }
        textView.setTextSize(0, getSuitableFontSize(textSize, f, i));
    }

    public static float getSuitableFontSize(float f, float f2, int i) {
        if (i < 2) {
            return f;
        }
        if (i > 5) {
            i = 5;
        }
        float fRound = Math.round(f / f2);
        if (i == 2) {
            return f2 < 1.15f ? fRound * 1.0f : fRound * 1.15f;
        }
        if (i == 3) {
            return f2 < 1.15f ? fRound * 1.0f : f2 < 1.6f ? fRound * 1.15f : fRound * 1.35f;
        }
        float f3 = SCALE_LEVEL[i - 1];
        return f2 > f3 ? fRound * f3 : fRound * f2;
    }

    public static int measureTextLineCount(TextView textView, int i, int i2) {
        if (i2 < 0 || i <= i2) {
            COUILog.e("COUIChangeTextUtil", "Illegal width or padding!");
            return 0;
        }
        if (textView == null) {
            return 0;
        }
        return StaticLayout.Builder.obtain(textView.getText(), 0, textView.getText().length(), textView.getPaint(), i - i2).setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).build().getLineCount();
    }
}
