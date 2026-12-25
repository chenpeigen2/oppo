package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.quickactions.av.domain.interactor.DesktopEffectInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StudioLookButtonViewModel extends HydratedActivatable implements ButtonViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final Function1 setCurrentPage;
    private final ReadOnlyProperty state$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        StudioLookButtonViewModel create(Function1 function1);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StudioLookButtonViewModel.class, "state", "getState()Lcom/android/systemui/statusbar/quickactions/av/ui/viewmodel/ButtonUiState;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public StudioLookButtonViewModel(DesktopEffectInteractor desktopEffectInteractor, Function1 function1) {
        super(3, null, false);
        this.setCurrentPage = function1;
        StateFlow model = desktopEffectInteractor.getModel();
        StudioLookButtonViewModel$special$$inlined$map$1 studioLookButtonViewModel$special$$inlined$map$1 = new StudioLookButtonViewModel$special$$inlined$map$1();
        studioLookButtonViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = model;
        VarHandle.storeStoreFence();
        this.state$delegate = hydratedStateOf((Flow) studioLookButtonViewModel$special$$inlined$map$1, (StudioLookButtonViewModel$special$$inlined$map$1) new ButtonUiState(false, null, null, null, null, null, 63)).provideDelegate(this, $$delegatedProperties[0]);
    }

    @Override // com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel
    public ButtonUiState getState() {
        return (ButtonUiState) this.state$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel
    public Object onClick(Continuation continuation) {
        this.setCurrentPage.invoke(PageType.STUDIO_LOOK);
        return Unit.INSTANCE;
    }
}
