package com.android.systemui.volume.dialog;

import com.android.systemui.volume.dialog.dagger.VolumeDialogPluginComponent;
import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $traceName$inlined;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ VolumeDialogPlugin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1(Continuation continuation, String str, VolumeDialogPlugin volumeDialogPlugin) {
        super(2, continuation);
        this.$traceName$inlined = str;
        this.this$0 = volumeDialogPlugin;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1 volumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1 = new VolumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1(continuation, this.$traceName$inlined, this.this$0);
        volumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1.L$0 = obj;
        return volumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        VolumeDialogPlugin volumeDialogPlugin = this.this$0;
        VolumeDialogPluginComponent volumeDialogPluginComponentCreate = volumeDialogPlugin.volumeDialogPluginComponentFactory.create(coroutineScope);
        VolumeDialogPlugin volumeDialogPlugin2 = this.this$0;
        VolumeDialogPluginViewModel volumeDialogPluginViewModelViewModel = volumeDialogPluginComponentCreate.viewModel();
        volumeDialogPlugin2.getClass();
        volumeDialogPluginViewModelViewModel.launchVolumeDialog();
        FlowKt.launchIn(FlowKt.mapLatest(volumeDialogPluginViewModelViewModel.isShowingSafetyWarning(), new VolumeDialogPlugin$bindPlugin$1(volumeDialogPluginViewModelViewModel, volumeDialogPlugin2, null)), coroutineScope);
        FlowKt.launchIn(FlowKt.mapLatest(volumeDialogPluginViewModelViewModel.getCsdWarning(), new VolumeDialogPlugin$bindPlugin$2(volumeDialogPluginViewModelViewModel, volumeDialogPlugin2, null)), coroutineScope);
        volumeDialogPlugin.pluginComponent = volumeDialogPluginComponentCreate;
        return Unit.INSTANCE;
    }
}
