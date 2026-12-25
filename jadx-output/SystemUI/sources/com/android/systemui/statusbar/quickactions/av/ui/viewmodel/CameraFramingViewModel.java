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
public final class CameraFramingViewModel extends HydratedActivatable implements ButtonViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final DesktopEffectInteractor desktopEffectInteractor;
    private final ReadOnlyProperty state$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        CameraFramingViewModel create();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CameraFramingViewModel.class, "state", "getState()Lcom/android/systemui/statusbar/quickactions/av/ui/viewmodel/ButtonUiState;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public CameraFramingViewModel(DesktopEffectInteractor desktopEffectInteractor) {
        super(3, null, false);
        this.desktopEffectInteractor = desktopEffectInteractor;
        StateFlow model = desktopEffectInteractor.getModel();
        CameraFramingViewModel$special$$inlined$map$1 cameraFramingViewModel$special$$inlined$map$1 = new CameraFramingViewModel$special$$inlined$map$1();
        cameraFramingViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = model;
        VarHandle.storeStoreFence();
        this.state$delegate = hydratedStateOf((Flow) cameraFramingViewModel$special$$inlined$map$1, (CameraFramingViewModel$special$$inlined$map$1) new ButtonUiState(false, null, null, null, null, null, 63)).provideDelegate(this, $$delegatedProperties[0]);
    }

    @Override // com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel
    public ButtonUiState getState() {
        return (ButtonUiState) this.state$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel
    public Object onClick(Continuation continuation) {
        Object cameraFraming = this.desktopEffectInteractor.setCameraFraming(!getState().isEnabled, null, continuation);
        return cameraFraming == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? cameraFraming : Unit.INSTANCE;
    }
}
