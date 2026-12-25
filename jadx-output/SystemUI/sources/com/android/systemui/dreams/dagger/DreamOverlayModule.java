package com.android.systemui.dreams.dagger;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.android.internal.util.Preconditions;
import com.android.systemui.R;
import com.android.systemui.ambient.statusbar.dagger.AmbientStatusBarComponent;
import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarView;
import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController;
import com.android.systemui.dreams.DreamOverlayContainerView;
import com.android.systemui.touch.TouchInsetManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DreamOverlayModule {
    public static long providesBurnInProtectionUpdateInterval(Resources resources) {
        return resources.getInteger(R.integer.config_dreamOverlayBurnInProtectionUpdateIntervalMillis);
    }

    public static int providesDreamBlurRadius(Resources resources) {
        return resources.getDimensionPixelSize(R.dimen.dream_overlay_anim_blur_radius);
    }

    public static long providesDreamInBlurAnimationDuration(Resources resources) {
        return resources.getInteger(R.integer.config_dreamOverlayInBlurDurationMs);
    }

    public static long providesDreamInComplicationsAnimationDuration(Resources resources) {
        return resources.getInteger(R.integer.config_dreamOverlayInComplicationsDurationMs);
    }

    public static int providesDreamInComplicationsTranslationY(Resources resources) {
        return resources.getDimensionPixelSize(R.dimen.dream_overlay_entry_y_offset);
    }

    public static long providesDreamInComplicationsTranslationYDuration(Resources resources) {
        return resources.getInteger(R.integer.config_dreamOverlayInTranslationYDurationMs);
    }

    public static DreamOverlayContainerView providesDreamOverlayContainerView(LayoutInflater layoutInflater) {
        return (DreamOverlayContainerView) Preconditions.checkNotNull((DreamOverlayContainerView) layoutInflater.inflate(R.layout.dream_overlay_container, (ViewGroup) null), "R.layout.dream_layout_container could not be properly inflated");
    }

    public static ViewGroup providesDreamOverlayContentView(DreamOverlayContainerView dreamOverlayContainerView) {
        return (ViewGroup) Preconditions.checkNotNull((ViewGroup) dreamOverlayContainerView.findViewById(R.id.dream_overlay_content), "R.id.dream_overlay_content must not be null");
    }

    public static AmbientStatusBarView providesDreamOverlayStatusBarView(DreamOverlayContainerView dreamOverlayContainerView) {
        return (AmbientStatusBarView) Preconditions.checkNotNull((AmbientStatusBarView) dreamOverlayContainerView.findViewById(R.id.dream_overlay_status_bar), "R.id.status_bar must not be null");
    }

    public static Lifecycle providesLifecycle(LifecycleOwner lifecycleOwner) {
        return lifecycleOwner.getLifecycle();
    }

    public static int providesMaxBurnInOffset(Resources resources) {
        return resources.getDimensionPixelSize(R.dimen.default_burn_in_prevention_offset);
    }

    public static long providesMillisUntilFullJitter(Resources resources) {
        return resources.getInteger(R.integer.config_dreamOverlayMillisUntilFullJitter);
    }

    public static AmbientStatusBarViewController providesStatusBarViewController(AmbientStatusBarView ambientStatusBarView, AmbientStatusBarComponent.Factory factory) {
        return factory.create(ambientStatusBarView).getController();
    }

    public static TouchInsetManager.TouchInsetSession providesTouchInsetSession(TouchInsetManager touchInsetManager) {
        return touchInsetManager.createSession();
    }
}
