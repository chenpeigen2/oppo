package com.android.systemui.unfold;

import android.os.Handler;
import com.android.systemui.unfold.config.ResourceUnfoldTransitionConfig;
import com.android.systemui.unfold.config.UnfoldTransitionConfig;
import com.android.systemui.unfold.updates.hinge.EmptyHingeAngleProvider;
import com.android.systemui.unfold.updates.hinge.HingeAngleProvider;
import com.android.systemui.unfold.updates.hinge.HingeSensorAngleProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HingeAngleProviderInternalModule {
    public final HingeAngleProvider hingeAngleProvider(UnfoldTransitionConfig unfoldTransitionConfig, Handler handler, HingeSensorAngleProvider.Factory factory) {
        return ((ResourceUnfoldTransitionConfig) unfoldTransitionConfig).isHingeAngleEnabled() ? factory.create(handler) : EmptyHingeAngleProvider.INSTANCE;
    }
}
