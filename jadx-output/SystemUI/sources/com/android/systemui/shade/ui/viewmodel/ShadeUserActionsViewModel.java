package com.android.systemui.shade.ui.viewmodel;

import com.android.compose.animation.scene.Back;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.TransitionKey;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel;
import com.android.systemui.scene.domain.interactor.SceneBackInteractor;
import com.android.systemui.scene.shared.model.SceneFamilies;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.shared.model.TransitionKeys;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.shared.model.ShadeMode;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeUserActionsViewModel extends UserActionsViewModel {
    private final EditModeViewModel editModeViewModel;
    private final SceneBackInteractor sceneBackInteractor;
    private final ShadeModeInteractor shadeModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ShadeUserActionsViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ui.viewmodel.ShadeUserActionsViewModel$hydrateActions$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(4, (Continuation) obj4);
            anonymousClass4.L$0 = (ShadeMode) obj;
            anonymousClass4.Z$0 = zBooleanValue;
            anonymousClass4.L$1 = (SceneKey) obj3;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ShadeMode shadeMode = (ShadeMode) this.L$0;
            boolean z = this.Z$0;
            SceneKey sceneKey = (SceneKey) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
            if (z) {
                mapCreateMapBuilder.put(Swipe.Companion.m4920UploWS4t8(1, null, Edge.Bottom), UserActionResult.Companion.invoke$default(UserActionResult.Companion, SceneFamilies.Home, null, 6));
            } else {
                TransitionKey toSplitShade = TransitionKeys.INSTANCE.getToSplitShade();
                if (!(shadeMode instanceof ShadeMode.Split)) {
                    toSplitShade = null;
                }
                Swipe up = Swipe.Companion.getUp();
                UserActionResult.Companion companion = UserActionResult.Companion;
                mapCreateMapBuilder.put(up, UserActionResult.Companion.invoke$default(companion, sceneKey, toSplitShade, 4));
                mapCreateMapBuilder.put(Back.INSTANCE, UserActionResult.Companion.invoke$default(companion, sceneKey, toSplitShade, 4));
            }
            if (shadeMode instanceof ShadeMode.Single) {
                mapCreateMapBuilder.put(Swipe.Companion.getDown(), UserActionResult.Companion.invoke$default(UserActionResult.Companion, Scenes.QuickSettings, null, 6));
            }
            return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ui.viewmodel.ShadeUserActionsViewModel$hydrateActions$5, reason: invalid class name */
    public final class AnonymousClass5 implements FlowCollector {
        public /* synthetic */ Function1 $setActions;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$setActions.invoke((Map) obj);
            return Unit.INSTANCE;
        }
    }

    public ShadeUserActionsViewModel(EditModeViewModel editModeViewModel, ShadeModeInteractor shadeModeInteractor, SceneBackInteractor sceneBackInteractor) {
        this.editModeViewModel = editModeViewModel;
        this.shadeModeInteractor = shadeModeInteractor;
        this.sceneBackInteractor = sceneBackInteractor;
    }

    @Override // com.android.systemui.scene.ui.viewmodel.UserActionsViewModel
    public Object hydrateActions(Function1 function1, Continuation continuation) {
        StateFlow shadeMode = this.shadeModeInteractor.getShadeMode();
        StateFlow stateFlowIsEditing = this.editModeViewModel.isEditing();
        Flow backScene = this.sceneBackInteractor.getBackScene();
        ShadeUserActionsViewModel$hydrateActions$$inlined$map$1 shadeUserActionsViewModel$hydrateActions$$inlined$map$1 = new ShadeUserActionsViewModel$hydrateActions$$inlined$map$1(1);
        shadeUserActionsViewModel$hydrateActions$$inlined$map$1.$this_unsafeTransform$inlined = backScene;
        VarHandle.storeStoreFence();
        ShadeUserActionsViewModel$hydrateActions$$inlined$map$1 shadeUserActionsViewModel$hydrateActions$$inlined$map$12 = new ShadeUserActionsViewModel$hydrateActions$$inlined$map$1(0);
        shadeUserActionsViewModel$hydrateActions$$inlined$map$12.$this_unsafeTransform$inlined = shadeUserActionsViewModel$hydrateActions$$inlined$map$1;
        VarHandle.storeStoreFence();
        Flow flowCombine = FlowKt.combine(shadeMode, stateFlowIsEditing, shadeUserActionsViewModel$hydrateActions$$inlined$map$12, new AnonymousClass4(4, null));
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.$setActions = function1;
        VarHandle.storeStoreFence();
        Object objCollect = flowCombine.collect(anonymousClass5, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
