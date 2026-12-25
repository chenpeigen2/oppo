package com.android.systemui.shade.ui.composable;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import com.android.systemui.shade.ui.composable.ShadeScene;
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
final class ShadeSceneKt$SplitShade$4$1$2$2$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ QuickSettingsContainerViewModel $qsContainerViewModel;
    final /* synthetic */ MutableSceneTransitionLayoutState $sceneState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadeSceneKt$SplitShade$4$1$2$2$2$1(QuickSettingsContainerViewModel quickSettingsContainerViewModel, MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, CoroutineScope coroutineScope, Continuation continuation) {
        super(2, continuation);
        this.$qsContainerViewModel = quickSettingsContainerViewModel;
        this.$sceneState = mutableSceneTransitionLayoutState;
        this.$coroutineScope = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShadeSceneKt$SplitShade$4$1$2$2$2$1(this.$qsContainerViewModel, this.$sceneState, this.$coroutineScope, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShadeSceneKt$SplitShade$4$1$2$2$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean zIsEditing = this.$qsContainerViewModel.isEditing();
        MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState = this.$sceneState;
        if (zIsEditing) {
            MutableSceneTransitionLayoutState.setTargetScene$default(mutableSceneTransitionLayoutState, ShadeScene.Companion.SplitShadeInternalScenes.INSTANCE.getEdit(), this.$coroutineScope, 4);
        } else {
            MutableSceneTransitionLayoutState.setTargetScene$default(mutableSceneTransitionLayoutState, ShadeScene.Companion.SplitShadeInternalScenes.INSTANCE.getQS(), this.$coroutineScope, 4);
        }
        return Unit.INSTANCE;
    }
}
