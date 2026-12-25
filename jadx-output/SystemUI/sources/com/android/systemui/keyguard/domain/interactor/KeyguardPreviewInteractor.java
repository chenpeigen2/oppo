package com.android.systemui.keyguard.domain.interactor;

import android.app.WallpaperColors;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.view.Display;
import com.android.systemui.keyguard.data.repository.KeyguardPreviewRepository;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardPreviewInteractor {
    public final boolean isFullWidthShade;
    private final Flow previewClockSize;
    private final KeyguardPreviewRepository repository;

    public KeyguardPreviewInteractor(KeyguardPreviewRepository keyguardPreviewRepository, KeyguardClockInteractor keyguardClockInteractor, ShadeModeInteractor shadeModeInteractor) {
        this.repository = keyguardPreviewRepository;
        this.previewClockSize = FlowKt.combine(keyguardPreviewRepository.getRequestedClockSize(), keyguardClockInteractor.getSelectedClockSize(), new KeyguardPreviewInteractor$previewClockSize$1(3, null));
        this.isFullWidthShade = (keyguardPreviewRepository.getDisplay() == null || keyguardPreviewRepository.getDisplay().getDisplayId() == 0) ? ((Boolean) shadeModeInteractor.isFullWidthShade().getValue()).booleanValue() : !Intrinsics.areEqual(keyguardPreviewRepository.getDisplay().getName(), "Inner Display");
    }

    public final Display getDisplay() {
        return this.repository.getDisplay();
    }

    public final IBinder getHostToken() {
        return this.repository.getHostToken();
    }

    public final Flow getPreviewClockSize() {
        return this.previewClockSize;
    }

    public final Context getPreviewContext() {
        return this.repository.getPreviewContext();
    }

    public final Bundle getRequest() {
        return this.repository.getRequest();
    }

    public final boolean getShouldHideClock() {
        return this.repository.getShouldHideClock();
    }

    public final boolean getShouldHighlightSelectedAffordance() {
        return this.repository.getShouldHighlightSelectedAffordance();
    }

    public final int getTargetHeight() {
        return this.repository.getTargetHeight();
    }

    public final int getTargetWidth() {
        return this.repository.getTargetWidth();
    }

    public final WallpaperColors getWallpaperColors() {
        return this.repository.getWallpaperColors();
    }
}
