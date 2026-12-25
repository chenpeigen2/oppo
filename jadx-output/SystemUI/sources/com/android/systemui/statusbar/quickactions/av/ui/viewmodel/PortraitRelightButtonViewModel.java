package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.quickactions.av.domain.interactor.DesktopEffectInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PortraitRelightButtonViewModel extends HydratedActivatable implements ButtonViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final DesktopEffectInteractor desktopEffectInteractor;
    private final ReadOnlyProperty state$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        PortraitRelightButtonViewModel create();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PortraitRelightButtonViewModel.class, "state", "getState()Lcom/android/systemui/statusbar/quickactions/av/ui/viewmodel/ButtonUiState;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public PortraitRelightButtonViewModel(DesktopEffectInteractor desktopEffectInteractor) {
        super(3, null, false);
        this.desktopEffectInteractor = desktopEffectInteractor;
        StateFlow model = desktopEffectInteractor.getModel();
        PortraitRelightButtonViewModel$special$$inlined$map$1 portraitRelightButtonViewModel$special$$inlined$map$1 = new PortraitRelightButtonViewModel$special$$inlined$map$1();
        portraitRelightButtonViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = model;
        VarHandle.storeStoreFence();
        this.state$delegate = hydratedStateOf((Flow) portraitRelightButtonViewModel$special$$inlined$map$1, (PortraitRelightButtonViewModel$special$$inlined$map$1) new ButtonUiState(false, null, null, null, null, null, 63)).provideDelegate(this, $$delegatedProperties[0]);
    }

    @Override // com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel
    public ButtonUiState getState() {
        return (ButtonUiState) this.state$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel
    public Object onClick(Continuation continuation) {
        Object portraitRelight = this.desktopEffectInteractor.setPortraitRelight(!getState().isEnabled, null, continuation);
        return portraitRelight == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? portraitRelight : Unit.INSTANCE;
    }
}
