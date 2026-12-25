package com.android.systemui.screencapture.record.largescreen.domain.interactor;

import android.graphics.Rect;
import android.net.Uri;
import com.android.systemui.screencapture.record.largescreen.data.repository.LargeScreenCaptureParametersRepository;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LargeScreenCaptureParametersInteractor {
    private final Flow customSaveLocationUriString;
    private final Flow isCustomSaveLocationActive;
    private final LargeScreenCaptureParametersRepository largeScreenSettingsRepository;

    public LargeScreenCaptureParametersInteractor(LargeScreenCaptureParametersRepository largeScreenCaptureParametersRepository) {
        this.largeScreenSettingsRepository = largeScreenCaptureParametersRepository;
        this.customSaveLocationUriString = largeScreenCaptureParametersRepository.getCustomSaveLocationUriString();
        this.isCustomSaveLocationActive = largeScreenCaptureParametersRepository.isCustomSaveLocationActive();
    }

    public final Flow getCustomSaveLocationUriString() {
        return this.customSaveLocationUriString;
    }

    public final Object getSelectedCaptureRegion(Continuation continuation) {
        return this.largeScreenSettingsRepository.getSelectedCaptureRegion(continuation);
    }

    public final Object getSelectedCaptureRegionBox(Continuation continuation) {
        return this.largeScreenSettingsRepository.getSelectedCaptureRegionBox(continuation);
    }

    public final Object getSelectedCaptureType(Continuation continuation) {
        return this.largeScreenSettingsRepository.getSelectedCaptureType(continuation);
    }

    public final Flow isCustomSaveLocationActive() {
        return this.isCustomSaveLocationActive;
    }

    public final Object setCustomSaveLocation(Uri uri, Continuation continuation) {
        Object objUpdateCustomSaveLocationUriString = this.largeScreenSettingsRepository.updateCustomSaveLocationUriString(uri, continuation);
        return objUpdateCustomSaveLocationUriString == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateCustomSaveLocationUriString : Unit.INSTANCE;
    }

    public final Object setIsCustomSaveLocationActive(boolean z, Continuation continuation) {
        Object objUpdateIsCustomSaveLocationActive = this.largeScreenSettingsRepository.updateIsCustomSaveLocationActive(z, continuation);
        return objUpdateIsCustomSaveLocationActive == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateIsCustomSaveLocationActive : Unit.INSTANCE;
    }

    public final Object setSelectedCaptureRegion(ScreenCaptureRegion screenCaptureRegion, Continuation continuation) {
        Object objUpdateSelectedCaptureRegionString = this.largeScreenSettingsRepository.updateSelectedCaptureRegionString(screenCaptureRegion, continuation);
        return objUpdateSelectedCaptureRegionString == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateSelectedCaptureRegionString : Unit.INSTANCE;
    }

    public final Object setSelectedCaptureRegionBox(Rect rect, Continuation continuation) {
        Object objUpdateSelectedCaptureRegionBoxString = this.largeScreenSettingsRepository.updateSelectedCaptureRegionBoxString(rect, continuation);
        return objUpdateSelectedCaptureRegionBoxString == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateSelectedCaptureRegionBoxString : Unit.INSTANCE;
    }

    public final Object setSelectedCaptureType(ScreenCaptureType screenCaptureType, Continuation continuation) {
        Object objUpdateSelectedCaptureTypeString = this.largeScreenSettingsRepository.updateSelectedCaptureTypeString(screenCaptureType, continuation);
        return objUpdateSelectedCaptureTypeString == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateSelectedCaptureTypeString : Unit.INSTANCE;
    }
}
