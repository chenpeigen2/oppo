package com.oplus.systemui.qs.slider.detail.util;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.qs.base.util.SpecialLanguageTextScaleHelper;
import com.oplus.systemui.qs.res.domain.util.ResourcesUtilKt;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import kotlin.ranges.RangesKt___RangesKt;
import oplus.content.res.OplusFontUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DetailTileTextSizeConfig {
    public static float defaultCellSizeTotalScale;
    public static int lineHeight;
    public static float textSize;
    public static final DetailTileTextSizeConfig INSTANCE = new DetailTileTextSizeConfig();
    private static final SpecialLanguageTextScaleHelper specialLanguageTextScaleHelper = new SpecialLanguageTextScaleHelper();

    public final float getDefaultCellSizeTotalScale() {
        return defaultCellSizeTotalScale;
    }

    public final int getLineHeight() {
        return lineHeight;
    }

    public final float getTextSize() {
        return textSize;
    }

    public final void setDefaultCellSizeTotalScale(float f) {
        defaultCellSizeTotalScale = f;
    }

    public final void updateScale(Context context) {
        SpecialLanguageTextScaleHelper specialLanguageTextScaleHelper2 = specialLanguageTextScaleHelper;
        SystemTypefaceHelper.Companion.getInstance(context).getClass();
        if (specialLanguageTextScaleHelper2.isNeedUpdateScale(context, !OplusFontUtils.isFlipFontUsed)) {
            int initialDisplayDensity = KeyguardUtils.Companion.getInitialDisplayDensity();
            float f = initialDisplayDensity / 160.0f;
            defaultCellSizeTotalScale = RangesKt___RangesKt.coerceIn(specialLanguageTextScaleHelper2.calculatorSystemScale(f, initialDisplayDensity), SpecialLanguageTextScaleHelper.getMinScale(f), 1.15f);
            lineHeight = (int) Math.ceil(ResourcesUtilKt.lockDpi(R.dimen.qs_detail_tile_label_line_height, context) * defaultCellSizeTotalScale);
            textSize = ResourcesUtilKt.lockDpi(specialLanguageTextScaleHelper2.isSpecialHeightLanguage() ? R.dimen.qs_detail_tile_label_special_line_height : specialLanguageTextScaleHelper2.isSecondSpecialHeightLanguage() ? R.dimen.qs_detail_tile_label_second_special_line_height : R.dimen.qs_detail_tile_label_text_size, context) * defaultCellSizeTotalScale;
        }
    }
}
