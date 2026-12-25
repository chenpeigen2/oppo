package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MicrophoneGlobalSwitchViewModel extends HydratedActivatable implements ButtonViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final AvControlsChipInteractor avControlsChipInteractor;
    private final ReadOnlyProperty state$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        MicrophoneGlobalSwitchViewModel create();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MicrophoneGlobalSwitchViewModel.class, "state", "getState()Lcom/android/systemui/statusbar/quickactions/av/ui/viewmodel/ButtonUiState;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public MicrophoneGlobalSwitchViewModel(AvControlsChipInteractor avControlsChipInteractor) {
        super(3, null, false);
        this.avControlsChipInteractor = avControlsChipInteractor;
        StateFlow microphoneBlocked = avControlsChipInteractor.getMicrophoneBlocked();
        MicrophoneGlobalSwitchViewModel$special$$inlined$map$1 microphoneGlobalSwitchViewModel$special$$inlined$map$1 = new MicrophoneGlobalSwitchViewModel$special$$inlined$map$1();
        microphoneGlobalSwitchViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = microphoneBlocked;
        VarHandle.storeStoreFence();
        this.state$delegate = hydratedStateOf((Flow) microphoneGlobalSwitchViewModel$special$$inlined$map$1, (MicrophoneGlobalSwitchViewModel$special$$inlined$map$1) new ButtonUiState(false, null, null, null, null, null, 63)).provideDelegate(this, $$delegatedProperties[0]);
    }

    @Override // com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel
    public ButtonUiState getState() {
        return (ButtonUiState) this.state$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel
    public Object onClick(Continuation continuation) {
        this.avControlsChipInteractor.setMicrophoneBlocked(getState().isEnabled);
        return Unit.INSTANCE;
    }
}
