package com.android.systemui.ambient.touch.dagger;

import android.content.res.Resources;
import android.util.TypedValue;
import com.android.systemui.R;
import com.android.systemui.ambient.touch.BouncerSwipeTouchHandler;
import com.android.systemui.ambient.touch.TouchHandler;
import com.android.wm.shell.animation.FlingAnimationUtils;
import java.util.Collections;
import java.util.Set;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BouncerSwipeModule {
    public static Set<TouchHandler> providesBouncerSwipeTouchHandler(BouncerSwipeTouchHandler bouncerSwipeTouchHandler, Integer num) {
        return num.intValue() == 1 ? Collections.EMPTY_SET : Set.of(bouncerSwipeTouchHandler);
    }

    public static float providesMinBouncerZoneScreenPercentage(Resources resources) throws Resources.NotFoundException {
        TypedValue typedValue = new TypedValue();
        resources.getValue(R.dimen.dream_overlay_bouncer_min_region_screen_percentage, typedValue, true);
        return typedValue.getFloat();
    }

    public static FlingAnimationUtils providesSwipeToBouncerFlingAnimationUtilsClosing(Provider provider) {
        return ((FlingAnimationUtils.Builder) provider.get()).reset().setMaxLengthSeconds(0.6f).setSpeedUpFactor(0.6f).build();
    }

    public static FlingAnimationUtils providesSwipeToBouncerFlingAnimationUtilsOpening(Provider provider) {
        return ((FlingAnimationUtils.Builder) provider.get()).reset().setMaxLengthSeconds(0.6f).setSpeedUpFactor(0.6f).build();
    }

    public static float providesSwipeToBouncerStartRegion(Resources resources) throws Resources.NotFoundException {
        TypedValue typedValue = new TypedValue();
        resources.getValue(R.dimen.dream_overlay_bouncer_start_region_screen_percentage, typedValue, true);
        return typedValue.getFloat();
    }

    public static BouncerSwipeTouchHandler.ValueAnimatorCreator providesValueAnimatorCreator() {
        return new BouncerSwipeModule$$ExternalSyntheticLambda0();
    }

    public static BouncerSwipeTouchHandler.VelocityTrackerFactory providesVelocityTrackerFactory() {
        return new BouncerSwipeModule$$ExternalSyntheticLambda0();
    }
}
