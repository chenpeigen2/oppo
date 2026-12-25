package com.oplusos.systemui.common.util;

import android.widget.TextView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ChangeTextSizeUtil {
    public static final ChangeTextSizeUtil INSTANCE = new ChangeTextSizeUtil();

    public static final void adaptG3FontSize(TextView textView) {
        if (textView != null) {
            textView.setTextSize(0, getG3FontSize(Math.round(textView.getTextSize() / r0), textView.getResources().getConfiguration().fontScale));
        }
    }

    public static final float getG3FontSize(float f, float f2) {
        return f2 <= 1.0f ? f * f2 : f * 1.15f;
    }
}
