package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import android.content.res.Resources;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TouchpadGestureResources {
    private final ConfigurationInteractor configurationInteractor;
    private final Resources resources;

    public TouchpadGestureResources(ConfigurationInteractor configurationInteractor, Resources resources) {
        this.configurationInteractor = configurationInteractor;
        this.resources = resources;
    }

    public final Flow distanceThreshold() {
        Flow onAnyConfigurationChange = this.configurationInteractor.getOnAnyConfigurationChange();
        TouchpadGestureResources$distanceThreshold$$inlined$map$1 touchpadGestureResources$distanceThreshold$$inlined$map$1 = new TouchpadGestureResources$distanceThreshold$$inlined$map$1();
        touchpadGestureResources$distanceThreshold$$inlined$map$1.$this_unsafeTransform$inlined = onAnyConfigurationChange;
        touchpadGestureResources$distanceThreshold$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(touchpadGestureResources$distanceThreshold$$inlined$map$1);
    }

    public final ConfigurationInteractor getConfigurationInteractor() {
        return this.configurationInteractor;
    }

    public final Resources getResources() {
        return this.resources;
    }

    public final Flow velocityThreshold(int i) {
        Flow onAnyConfigurationChange = this.configurationInteractor.getOnAnyConfigurationChange();
        TouchpadGestureResources$velocityThreshold$$inlined$map$1 touchpadGestureResources$velocityThreshold$$inlined$map$1 = new TouchpadGestureResources$velocityThreshold$$inlined$map$1();
        touchpadGestureResources$velocityThreshold$$inlined$map$1.$this_unsafeTransform$inlined = onAnyConfigurationChange;
        touchpadGestureResources$velocityThreshold$$inlined$map$1.this$0 = this;
        touchpadGestureResources$velocityThreshold$$inlined$map$1.$resId$inlined = i;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(touchpadGestureResources$velocityThreshold$$inlined$map$1);
    }
}
