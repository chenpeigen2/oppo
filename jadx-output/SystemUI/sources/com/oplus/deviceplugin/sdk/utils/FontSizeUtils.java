package com.oplus.deviceplugin.sdk.utils;

import android.text.TextPaint;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.oplus.deviceplugin.sdk.entity.LanguageConfig;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FontSizeUtils {
    private static final String CONFIG_FILE_NAME = "language_config.json";
    private static final String TAG = "FontSizeUtils";
    private static Map<String, LanguageConfig> specialLanguageConfigs;
    public static final FontSizeUtils INSTANCE = new FontSizeUtils();
    private static final float[] STANDARD_TEXT_SIZE_ARRAY = {0.9f, 1.0f, 1.15f, 1.15f, 1.15f};
    private static final float[] SMALL_TEXT_SIZE_ARRAY = {0.9f, 1.0f, 1.08f, 1.08f, 1.08f};

    public static final boolean isTextExceedsWidth(AppCompatTextView appCompatTextView, String str, float f, int i) {
        if (i <= 0) {
            return false;
        }
        TextPaint paint = appCompatTextView.getPaint();
        paint.setTextSize(f);
        float fMeasureText = paint.measureText(str);
        PluginLog pluginLog = PluginLog.INSTANCE;
        StringBuilder sbM = ConstraintSet$$ExternalSyntheticOutline0.m("Text: '", str, "', Width: ", fMeasureText, ", Available: ");
        sbM.append(i);
        pluginLog.i(TAG, sbM.toString());
        return fMeasureText > ((float) i);
    }

    public static final boolean isTextLengthExceedLimit(AppCompatTextView appCompatTextView, String str) {
        if (str.length() == 0) {
            return false;
        }
        int width = (appCompatTextView.getWidth() - appCompatTextView.getPaddingLeft()) - appCompatTextView.getPaddingRight();
        PluginLog.INSTANCE.i(TAG, "isTextLengthExceedLimit: availableWidth " + width);
        return isTextExceedsWidth(appCompatTextView, str, appCompatTextView.getTextSize(), width);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void updateFontSize(android.content.Context r22, android.widget.TextView r23, android.widget.TextView r24, int r25) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.utils.FontSizeUtils.updateFontSize(android.content.Context, android.widget.TextView, android.widget.TextView, int):void");
    }
}
