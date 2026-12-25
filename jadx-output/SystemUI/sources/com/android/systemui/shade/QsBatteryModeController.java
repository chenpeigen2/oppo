package com.android.systemui.shade;

import android.content.Context;
import android.view.DisplayCutout;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.R;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QsBatteryModeController {
    private static final Companion Companion = new Companion();
    private final Context context;
    public final float fadeInStartFraction;
    public final float fadeOutCompleteFraction;
    private final PerDisplayRepository perDisplaySubcomponentRepo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public QsBatteryModeController(Context context, PerDisplayRepository perDisplayRepository) {
        this.context = context;
        this.perDisplaySubcomponentRepo = perDisplayRepository;
        this.fadeInStartFraction = (context.getResources().getInteger(R.integer.fade_in_start_frame) - 1) / 100.0f;
        this.fadeOutCompleteFraction = (context.getResources().getInteger(R.integer.fade_out_complete_frame) + 1) / 100.0f;
    }

    public final Integer getBatteryMode(DisplayCutout displayCutout, float f) {
        SystemUIDisplaySubcomponent systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) this.perDisplaySubcomponentRepo.get(this.context.getDisplayId());
        StatusBarContentInsetsProvider statusBarContentInsetsProvider = systemUIDisplaySubcomponent != null ? systemUIDisplaySubcomponent.getStatusBarContentInsetsProvider() : null;
        int i = 3;
        if (f > this.fadeInStartFraction) {
            return 3;
        }
        if (statusBarContentInsetsProvider == null || f >= this.fadeOutCompleteFraction) {
            return null;
        }
        if (displayCutout != null && !((StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider).currentRotationHasCornerCutout() && !displayCutout.getBoundingRectTop().isEmpty()) {
            i = 1;
        }
        return Integer.valueOf(i);
    }
}
