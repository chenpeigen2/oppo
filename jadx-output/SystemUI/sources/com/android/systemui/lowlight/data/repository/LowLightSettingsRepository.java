package com.android.systemui.lowlight.data.repository;

import com.android.systemui.lowlight.shared.model.LowLightDisplayBehavior;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface LowLightSettingsRepository {
    boolean getAllowLowLightBehaviorWhenLocked();

    Flow getLowLightDisplayBehavior();

    Flow getLowLightDisplayBehaviorEnabled();

    Object setLowLightDisplayBehavior(LowLightDisplayBehavior lowLightDisplayBehavior, Continuation continuation);

    Object setLowLightDisplayBehaviorEnabled(boolean z, Continuation continuation);
}
