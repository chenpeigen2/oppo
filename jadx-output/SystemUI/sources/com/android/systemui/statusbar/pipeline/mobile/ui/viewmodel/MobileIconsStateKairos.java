package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import androidx.compose.runtime.State;
import com.android.systemui.KairosActivatableKt;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsState;
import com.android.systemui.util.composable.kairos.HydratedComposeStateOfKt;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconsStateKairos extends ExclusiveActivatable implements MobileIconsState {
    private final KairosBuilder builder;
    private final State isStackable$delegate;
    private final KairosNetwork kairosNetwork;
    private final State mobileSubViewModels$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends MobileIconsState.Factory {
        @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsState.Factory
        /* synthetic */ MobileIconsState create();

        @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsState.Factory
        MobileIconsStateKairos create();
    }

    public MobileIconsStateKairos(MobileIconsViewModelKairos mobileIconsViewModelKairos, KairosNetwork kairosNetwork) {
        this.kairosNetwork = kairosNetwork;
        KairosBuilder kairosBuilder = KairosBuilderKt.kairosBuilder();
        this.builder = kairosBuilder;
        this.isStackable$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "isStackable", mobileIconsViewModelKairos.isStackable(), Boolean.FALSE);
        Incremental icons = mobileIconsViewModelKairos.getIcons();
        MobileIconsStateKairos$$ExternalSyntheticLambda0 mobileIconsStateKairos$$ExternalSyntheticLambda0 = new MobileIconsStateKairos$$ExternalSyntheticLambda0();
        mobileIconsStateKairos$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mobileSubViewModels$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "mobileSubViewModels", StateKt.map(icons, mobileIconsStateKairos$$ExternalSyntheticLambda0), CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsState
    public List<MobileIconState.Factory> getMobileSubViewModels() {
        return (List) this.mobileSubViewModels$delegate.getValue();
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Object objActivateIn = KairosActivatableKt.activateIn(this.builder, this.kairosNetwork, continuation);
        return objActivateIn == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objActivateIn : Unit.INSTANCE;
    }
}
