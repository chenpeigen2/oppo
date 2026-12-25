package com.android.systemui.qs.ui.viewmodel;

import com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettingsShadeOverlayActionsViewModel extends UserActionsViewModel {
    private final EditModeViewModel editModeViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        QuickSettingsShadeOverlayActionsViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayActionsViewModel$hydrateActions$3, reason: invalid class name */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ Function1 $setActions;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$setActions.invoke((Map) obj);
            return Unit.INSTANCE;
        }
    }

    public QuickSettingsShadeOverlayActionsViewModel(EditModeViewModel editModeViewModel) {
        this.editModeViewModel = editModeViewModel;
    }

    @Override // com.android.systemui.scene.ui.viewmodel.UserActionsViewModel
    public Object hydrateActions(Function1 function1, Continuation continuation) {
        StateFlow stateFlowIsEditing = this.editModeViewModel.isEditing();
        QuickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1 quickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1 = new QuickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1();
        quickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsEditing;
        VarHandle.storeStoreFence();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$setActions = function1;
        VarHandle.storeStoreFence();
        Object objCollect = quickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1.collect(anonymousClass3, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
