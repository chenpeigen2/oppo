package com.android.systemui.keyguard.ui.viewmodel;

import android.app.WallpaperColors;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.view.Display;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.R;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.keyguard.domain.interactor.KeyguardPreviewInteractor;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockPreviewConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardPreviewViewModel {
    private final KeyguardPreviewInteractor interactor;

    public KeyguardPreviewViewModel(KeyguardPreviewInteractor keyguardPreviewInteractor) {
        this.interactor = keyguardPreviewInteractor;
    }

    public final ClockPreviewConfig buildPreviewConfig() {
        return new ClockPreviewConfig(this.interactor.isFullWidthShade, false, SystemBarUtils.getStatusBarHeight(getPreviewContext()), getPreviewContext().getResources().getDimensionPixelSize(R.dimen.keyguard_split_shade_top_margin), getPreviewContext().getResources().getDimensionPixelSize(R.dimen.keyguard_clock_top_margin), getPreviewContext().getResources().getDimensionPixelSize(R$dimen.status_view_margin_horizontal), null, null, 192, null);
    }

    public final Display getDisplay() {
        return this.interactor.getDisplay();
    }

    public final IBinder getHostToken() {
        return this.interactor.getHostToken();
    }

    public final Context getPreviewContext() {
        return this.interactor.getPreviewContext();
    }

    public final Bundle getRequest() {
        return this.interactor.getRequest();
    }

    public final boolean getShouldHighlightSelectedAffordance() {
        return this.interactor.getShouldHighlightSelectedAffordance();
    }

    public final int getTargetHeight() {
        return this.interactor.getTargetHeight();
    }

    public final int getTargetWidth() {
        return this.interactor.getTargetWidth();
    }

    public final WallpaperColors getWallpaperColors() {
        return this.interactor.getWallpaperColors();
    }
}
