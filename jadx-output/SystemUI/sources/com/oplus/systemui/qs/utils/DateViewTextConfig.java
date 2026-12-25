package com.oplus.systemui.qs.utils;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.qs.base.util.SpecialLanguageTextScaleHelper;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;
import oplus.content.res.OplusFontUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DateViewTextConfig {
    public static float carrierMinTextSize;
    public static float textSize;
    public static final DateViewTextConfig INSTANCE = new DateViewTextConfig();
    private static final SpecialLanguageTextScaleHelper specialLanguageTextScaleHelper = new SpecialLanguageTextScaleHelper();
    public static float defaultCellSizeTotalScale = 1.0f;

    public static int lockDpi(Context context, int i) {
        return (int) ((context.getResources().getDimensionPixelSize(i) * (KeyguardUtils.Companion.getInitialDisplayDensity() / 160.0f)) / context.getResources().getDisplayMetrics().density);
    }

    public final float getCarrierMinTextSize() {
        return carrierMinTextSize;
    }

    public final float getTextSize() {
        return textSize;
    }

    public final void updateScale(Context context, Function0 function0) {
        SpecialLanguageTextScaleHelper specialLanguageTextScaleHelper2 = specialLanguageTextScaleHelper;
        SystemTypefaceHelper.Companion.getInstance(context).getClass();
        if (specialLanguageTextScaleHelper2.isNeedUpdateScale(context, !OplusFontUtils.isFlipFontUsed)) {
            int iIntValue = ((Number) function0.invoke()).intValue();
            float f = iIntValue / 160.0f;
            defaultCellSizeTotalScale = RangesKt___RangesKt.coerceIn(specialLanguageTextScaleHelper2.calculatorSystemScale(f, iIntValue), SpecialLanguageTextScaleHelper.getMinScale(f), 1.15f);
            textSize = lockDpi(context, specialLanguageTextScaleHelper2.isSpecialHeightLanguage() ? R.dimen.qs_date_special_label_text_size : specialLanguageTextScaleHelper2.isSecondSpecialHeightLanguage() ? R.dimen.qs_date_second_label_text_size : R.dimen.qs_date_label_text_size) * defaultCellSizeTotalScale;
            carrierMinTextSize = lockDpi(context, R.dimen.qs_header_carrier_auto_size_min) * defaultCellSizeTotalScale;
        }
    }
}
