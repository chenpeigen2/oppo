package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenUserActionsViewModel extends UserActionsViewModel {
    private final CommunalInteractor communalInteractor;
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final ShadeInteractor shadeInteractor;
    private final ShadeModeInteractor shadeModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        LockscreenUserActionsViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.LockscreenUserActionsViewModel$hydrateActions$3, reason: invalid class name */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ Function1 $setActions;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$setActions.invoke((Map) obj);
            return Unit.INSTANCE;
        }
    }

    public LockscreenUserActionsViewModel(DeviceEntryInteractor deviceEntryInteractor, CommunalInteractor communalInteractor, ShadeInteractor shadeInteractor, ShadeModeInteractor shadeModeInteractor) {
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.communalInteractor = communalInteractor;
        this.shadeInteractor = shadeInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
    }

    @Override // com.android.systemui.scene.ui.viewmodel.UserActionsViewModel
    public Object hydrateActions(Function1 function1, Continuation continuation) {
        Flow flowTransformLatest = FlowKt.transformLatest(this.shadeInteractor.isShadeTouchable(), new LockscreenUserActionsViewModel$hydrateActions$$inlined$flatMapLatest$1(null, this));
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$setActions = function1;
        VarHandle.storeStoreFence();
        Object objCollect = flowTransformLatest.collect(anonymousClass3, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
