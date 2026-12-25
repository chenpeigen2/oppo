package com.android.systemui.deviceentry.ui.viewmodel;

import android.content.Context;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.biometrics.UdfpsUtils;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AlternateBouncerUdfpsAccessibilityOverlayViewModel extends UdfpsAccessibilityOverlayViewModel {
    private final Context applicationContext;

    public AlternateBouncerUdfpsAccessibilityOverlayViewModel(Context context, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, UdfpsOverlayInteractor udfpsOverlayInteractor, UdfpsUtils udfpsUtils, AccessibilityInteractor accessibilityInteractor) {
        super(context, udfpsOverlayInteractor, deviceEntryUdfpsInteractor, udfpsUtils, accessibilityInteractor);
        this.applicationContext = context;
    }

    @Override // com.android.systemui.deviceentry.ui.viewmodel.UdfpsAccessibilityOverlayViewModel
    public Flow isVisibleWhenTouchExplorationEnabled() {
        return FlowKt.flowOf(Boolean.TRUE);
    }
}
