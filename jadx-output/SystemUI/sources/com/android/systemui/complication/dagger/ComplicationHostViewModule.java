package com.android.systemui.complication.dagger;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.internal.util.Preconditions;
import com.android.systemui.R;
import com.android.systemui.communal.util.WindowSizeUtils;
import com.android.systemui.complication.ComplicationLayoutEngine;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ComplicationHostViewModule {
    public static ConstraintLayout providesComplicationHostView(LayoutInflater layoutInflater) {
        return (ConstraintLayout) Preconditions.checkNotNull((ConstraintLayout) layoutInflater.inflate(R.layout.dream_overlay_complications_layer, (ViewGroup) null), "R.layout.dream_overlay_complications_layer did not properly inflated");
    }

    public static ComplicationLayoutEngine.Margins providesComplicationMargins(Resources resources, Context context) {
        return WindowSizeUtils.getWindowSizeCategory(context) == WindowSizeUtils.WindowSizeCategory.MOBILE_PORTRAIT ? new ComplicationLayoutEngine.Margins(resources.getDimensionPixelSize(R.dimen.dream_overlay_container_small_padding_start), resources.getDimensionPixelSize(R.dimen.dream_overlay_container_small_padding_top), resources.getDimensionPixelSize(R.dimen.dream_overlay_container_small_padding_end), resources.getDimensionPixelSize(R.dimen.dream_overlay_container_small_padding_bottom)) : new ComplicationLayoutEngine.Margins(resources.getDimensionPixelSize(R.dimen.dream_overlay_container_padding_start), resources.getDimensionPixelSize(R.dimen.dream_overlay_container_padding_top), resources.getDimensionPixelSize(R.dimen.dream_overlay_container_padding_end), resources.getDimensionPixelSize(R.dimen.dream_overlay_container_padding_bottom));
    }

    public static int providesComplicationPadding(Resources resources, Context context) {
        WindowSizeUtils.WindowSizeCategory windowSizeCategory = WindowSizeUtils.getWindowSizeCategory(context);
        return windowSizeCategory == WindowSizeUtils.WindowSizeCategory.MOBILE_PORTRAIT ? resources.getDimensionPixelSize(R.dimen.dream_overlay_complication_small_margin) : windowSizeCategory == WindowSizeUtils.WindowSizeCategory.TABLET ? resources.getDimensionPixelSize(R.dimen.dream_overlay_complication_medium_margin) : resources.getDimensionPixelSize(R.dimen.dream_overlay_complication_large_margin);
    }

    public static int providesComplicationsFadeInDuration(Resources resources) {
        return resources.getInteger(R.integer.complicationFadeInMs);
    }

    public static int providesComplicationsFadeOutDelay(Resources resources) {
        return resources.getInteger(R.integer.complicationFadeOutDelayMs);
    }

    public static int providesComplicationsFadeOutDuration(Resources resources) {
        return resources.getInteger(R.integer.complicationFadeOutMs);
    }

    public static int providesComplicationsRestoreTimeout(Resources resources) {
        return resources.getInteger(R.integer.complicationRestoreMs);
    }
}
