package com.android.systemui.qs.ui.composable;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.systemui.qs.ui.composable.QuickSettingsScene;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class QuickSettingsSceneKt$QuickSettingsScene$3$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ MutableSceneTransitionLayoutState $sceneState;
    final /* synthetic */ QuickSettingsSceneContentViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickSettingsSceneKt$QuickSettingsScene$3$2$1(QuickSettingsSceneContentViewModel quickSettingsSceneContentViewModel, MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, CoroutineScope coroutineScope, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = quickSettingsSceneContentViewModel;
        this.$sceneState = mutableSceneTransitionLayoutState;
        this.$coroutineScope = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QuickSettingsSceneKt$QuickSettingsScene$3$2$1(this.$viewModel, this.$sceneState, this.$coroutineScope, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickSettingsSceneKt$QuickSettingsScene$3$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean zIsEditing = this.$viewModel.getQsContainerViewModel().isEditing();
        MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState = this.$sceneState;
        if (zIsEditing) {
            MutableSceneTransitionLayoutState.setTargetScene$default(mutableSceneTransitionLayoutState, QuickSettingsScene.Companion.InternalScenes.INSTANCE.getEdit(), this.$coroutineScope, 4);
        } else {
            MutableSceneTransitionLayoutState.setTargetScene$default(mutableSceneTransitionLayoutState, QuickSettingsScene.Companion.InternalScenes.INSTANCE.getQS(), this.$coroutineScope, 4);
        }
        return Unit.INSTANCE;
    }
}
