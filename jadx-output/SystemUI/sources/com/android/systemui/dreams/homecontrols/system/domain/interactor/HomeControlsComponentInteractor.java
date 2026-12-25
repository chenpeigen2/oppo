package com.android.systemui.dreams.homecontrols.system.domain.interactor;

import android.content.ComponentName;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.panels.AuthorizedPanelsRepository;
import com.android.systemui.controls.panels.SelectedComponentRepository;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HomeControlsComponentInteractor {
    private final Flow allAuthorizedPanels;
    private final Flow allAvailableAndAuthorizedPanels;
    private final CoroutineScope bgScope;
    private final ControlsListingController controlsListingController;
    private final StateFlow panelComponent;
    private final SelectedComponentRepository selectedComponentRepository;
    private final Flow selectedPanel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PanelComponent {
        private final ComponentName componentName;
        private final ComponentName panelActivity;

        public PanelComponent(ComponentName componentName, ComponentName componentName2) {
            this.componentName = componentName;
            this.panelActivity = componentName2;
        }

        public final ComponentName component1() {
            return this.componentName;
        }

        public final ComponentName component2() {
            return this.panelActivity;
        }

        public final PanelComponent copy(ComponentName componentName, ComponentName componentName2) {
            return new PanelComponent(componentName, componentName2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PanelComponent)) {
                return false;
            }
            PanelComponent panelComponent = (PanelComponent) obj;
            return Intrinsics.areEqual(this.componentName, panelComponent.componentName) && Intrinsics.areEqual(this.panelActivity, panelComponent.panelActivity);
        }

        public final ComponentName getComponentName() {
            return this.componentName;
        }

        public final ComponentName getPanelActivity() {
            return this.panelActivity;
        }

        public final int hashCode() {
            return this.panelActivity.hashCode() + (this.componentName.hashCode() * 31);
        }

        public String toString() {
            return "PanelComponent(componentName=" + this.componentName + ", panelActivity=" + this.panelActivity + ")";
        }
    }

    public HomeControlsComponentInteractor(SelectedComponentRepository selectedComponentRepository, ControlsComponent controlsComponent, AuthorizedPanelsRepository authorizedPanelsRepository, UserRepository userRepository, CoroutineScope coroutineScope) {
        this.selectedComponentRepository = selectedComponentRepository;
        this.bgScope = coroutineScope;
        ControlsListingController controlsListingControllerOrElse = controlsComponent.getControlsListingController().orElse(null);
        this.controlsListingController = controlsListingControllerOrElse;
        Flow flowTransformLatest = FlowKt.transformLatest(userRepository.selectedUserInfo(), new HomeControlsComponentInteractor$special$$inlined$flatMapLatest$1(this, null));
        HomeControlsComponentInteractor$special$$inlined$map$1 homeControlsComponentInteractor$special$$inlined$map$1 = new HomeControlsComponentInteractor$special$$inlined$map$1();
        homeControlsComponentInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransformLatest;
        VarHandle.storeStoreFence();
        this.selectedPanel = homeControlsComponentInteractor$special$$inlined$map$1;
        Flow flowTransformLatest2 = FlowKt.transformLatest(userRepository.selectedUserInfo(), new HomeControlsComponentInteractor$special$$inlined$flatMapLatest$2(null, authorizedPanelsRepository));
        this.allAuthorizedPanels = flowTransformLatest2;
        Flow flowCombine = FlowKt.combine(controlsListingControllerOrElse == null ? FlowKt.emptyFlow() : FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new HomeControlsComponentInteractor$allAvailableServices$1(this, null)), new HomeControlsComponentInteractor$allAvailableServices$2(this, null)), flowTransformLatest2, new HomeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1(3, null));
        this.allAvailableAndAuthorizedPanels = flowCombine;
        this.panelComponent = FlowKt.stateIn(FlowKt.combine(flowCombine, homeControlsComponentInteractor$special$$inlined$map$1, new HomeControlsComponentInteractor$panelComponent$1(3, null)), coroutineScope, SharingStarted.Companion.getEagerly(), null);
    }

    public final StateFlow getPanelComponent() {
        return this.panelComponent;
    }
}
