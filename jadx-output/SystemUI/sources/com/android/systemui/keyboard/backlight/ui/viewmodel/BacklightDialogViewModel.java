package com.android.systemui.keyboard.backlight.ui.viewmodel;

import com.android.systemui.keyboard.backlight.domain.interactor.KeyboardBacklightInteractor;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BacklightDialogViewModel {
    private static final Companion Companion = new Companion();
    private final AccessibilityManagerWrapper accessibilityManagerWrapper;
    private final Flow dialogContent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BacklightDialogViewModel(KeyboardBacklightInteractor keyboardBacklightInteractor, AccessibilityManagerWrapper accessibilityManagerWrapper) {
        this.accessibilityManagerWrapper = accessibilityManagerWrapper;
        Flow flowFilterNotNull = FlowKt.filterNotNull(keyboardBacklightInteractor.getBacklight());
        BacklightDialogViewModel$special$$inlined$map$1 backlightDialogViewModel$special$$inlined$map$1 = new BacklightDialogViewModel$special$$inlined$map$1();
        backlightDialogViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFilterNotNull;
        VarHandle.storeStoreFence();
        this.dialogContent = FlowKt.transformLatest(backlightDialogViewModel$special$$inlined$map$1, new BacklightDialogViewModel$timeout$$inlined$flatMapLatest$1(null, getTimeoutMillis(), null));
    }

    private final long getTimeoutMillis() {
        return this.accessibilityManagerWrapper.mAccessibilityManager.getRecommendedTimeoutMillis(3000, 1);
    }

    public final Flow getDialogContent() {
        return this.dialogContent;
    }
}
