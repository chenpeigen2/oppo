package com.android.systemui.smartspace.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SmartspaceViewModel {
    public static final Companion Companion = new Companion();
    public static final String SURFACE_DATE_VIEW = "date_view";
    public static final String SURFACE_GENERAL_VIEW = "general_view";
    public static final String SURFACE_WEATHER_VIEW = "weather_view";
    private final Flow aodTimeTick;
    private final Flow isAwake;
    private final String surfaceName;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        SmartspaceViewModel create(String str);
    }

    public SmartspaceViewModel(PowerInteractor powerInteractor, KeyguardInteractor keyguardInteractor, String str) {
        this.surfaceName = str;
        Flow flowIsAwake = powerInteractor.isAwake();
        SmartspaceViewModel$special$$inlined$filter$1 smartspaceViewModel$special$$inlined$filter$1 = new SmartspaceViewModel$special$$inlined$filter$1(0);
        smartspaceViewModel$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowIsAwake;
        smartspaceViewModel$special$$inlined$filter$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isAwake = smartspaceViewModel$special$$inlined$filter$1;
        Flow dozeTimeTick = keyguardInteractor.getDozeTimeTick();
        SmartspaceViewModel$special$$inlined$filter$1 smartspaceViewModel$special$$inlined$filter$12 = new SmartspaceViewModel$special$$inlined$filter$1(1);
        smartspaceViewModel$special$$inlined$filter$12.$this_unsafeTransform$inlined = dozeTimeTick;
        smartspaceViewModel$special$$inlined$filter$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.aodTimeTick = smartspaceViewModel$special$$inlined$filter$12;
    }

    public final Flow getAodTimeTick() {
        return this.aodTimeTick;
    }

    public final String getSurfaceName() {
        return this.surfaceName;
    }

    public final Flow isAwake() {
        return this.isAwake;
    }
}
