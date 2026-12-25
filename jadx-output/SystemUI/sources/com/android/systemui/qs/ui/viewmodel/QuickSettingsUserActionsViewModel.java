package com.android.systemui.qs.ui.viewmodel;

import com.android.compose.animation.scene.Back;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel;
import com.android.systemui.scene.domain.interactor.SceneBackInteractor;
import com.android.systemui.scene.shared.model.SceneFamilies;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettingsUserActionsViewModel extends UserActionsViewModel {
    private final Flow backScene;
    private final EditModeViewModel editModeViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        QuickSettingsUserActionsViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsUserActionsViewModel$hydrateActions$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.L$0 = (SceneKey) obj2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            SceneKey sceneKey = (SceneKey) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
            if (!z) {
                Back back = Back.INSTANCE;
                UserActionResult.Companion companion = UserActionResult.Companion;
                mapCreateMapBuilder.put(back, UserActionResult.Companion.invoke$default(companion, sceneKey, null, 6));
                mapCreateMapBuilder.put(Swipe.Companion.getUp(), UserActionResult.Companion.invoke$default(companion, sceneKey, null, 6));
            }
            mapCreateMapBuilder.put(Swipe.Companion.m4920UploWS4t8(1, null, Edge.Bottom), UserActionResult.Companion.invoke$default(UserActionResult.Companion, SceneFamilies.Home, null, 6));
            return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsUserActionsViewModel$hydrateActions$3, reason: invalid class name */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ Function1 $setActions;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$setActions.invoke((Map) obj);
            return Unit.INSTANCE;
        }
    }

    public QuickSettingsUserActionsViewModel(EditModeViewModel editModeViewModel, SceneBackInteractor sceneBackInteractor) {
        this.editModeViewModel = editModeViewModel;
        Flow backScene = sceneBackInteractor.getBackScene();
        QuickSettingsUserActionsViewModel$special$$inlined$map$1 quickSettingsUserActionsViewModel$special$$inlined$map$1 = new QuickSettingsUserActionsViewModel$special$$inlined$map$1(1);
        quickSettingsUserActionsViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = backScene;
        VarHandle.storeStoreFence();
        QuickSettingsUserActionsViewModel$special$$inlined$map$1 quickSettingsUserActionsViewModel$special$$inlined$map$12 = new QuickSettingsUserActionsViewModel$special$$inlined$map$1(0);
        quickSettingsUserActionsViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = quickSettingsUserActionsViewModel$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.backScene = quickSettingsUserActionsViewModel$special$$inlined$map$12;
    }

    @Override // com.android.systemui.scene.ui.viewmodel.UserActionsViewModel
    public Object hydrateActions(Function1 function1, Continuation continuation) {
        Flow flowCombine = FlowKt.combine(this.editModeViewModel.isEditing(), this.backScene, new AnonymousClass2(3, null));
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$setActions = function1;
        VarHandle.storeStoreFence();
        Object objCollect = flowCombine.collect(anonymousClass3, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
