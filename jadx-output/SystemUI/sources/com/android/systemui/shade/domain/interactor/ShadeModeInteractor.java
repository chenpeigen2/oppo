package com.android.systemui.shade.domain.interactor;

import com.android.systemui.shade.shared.model.ShadeMode;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ShadeModeInteractor {
    StateFlow getNotificationStackHorizontalAlignment();

    StateFlow getShadeMode();

    default boolean isDualShade() {
        return getShadeMode().getValue() instanceof ShadeMode.Dual;
    }

    StateFlow isFullWidthShade();

    default boolean isSplitShade() {
        return getShadeMode().getValue() instanceof ShadeMode.Split;
    }
}
