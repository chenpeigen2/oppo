package com.oplus.systemui.notification.lockscreen.stack.algorithm;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DynamicStackDimensCache {
    private final Context context;
    private DynamicStackDimens dimens = new DynamicStackDimens(0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);

    public DynamicStackDimensCache(Context context) {
        this.context = context;
        refreshFromResources();
    }

    public final DynamicStackDimens getDimens() {
        return this.dimens;
    }

    public final void refreshFromResources() {
        Resources resources = this.context.getResources();
        this.dimens.setLargeNotificationHeight(resources.getDimensionPixelOffset(R.dimen.stacked_notification_shade_large_notification));
        this.dimens.setStackedLargeNotificationLimitedHeight(resources.getDimensionPixelOffset(R.dimen.stacked_notification_shade_large_notification_limited_height));
        this.dimens.setTranslationDampingBaseHeight(resources.getDimension(R.dimen.stacked_notification_shade_notification_translation_damping_height));
        this.dimens.setScaleDampingBaseHeight(resources.getDimension(R.dimen.stacked_notification_shade_notification_scale_damping_base_height));
        this.dimens.setStackedNotificationFadeOutRange(resources.getDimensionPixelOffset(R.dimen.stacked_notification_fade_out_range));
        this.dimens.setNotificationChildrenContainerDivider(resources.getDimensionPixelOffset(R.dimen.notification_children_container_divider_height));
        this.dimens.setPaddingBetweenElements(resources.getDimensionPixelSize(R.dimen.notification_divider_height));
    }
}
