package com.android.systemui.volume.ui.navigation;

import android.content.DialogInterface;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.volume.panel.ui.VolumePanelUiEvent;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VolumeNavigator$createNewVolumePanelDialog$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SystemUIDialog $dialog;
    int label;
    final /* synthetic */ VolumeNavigator this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.ui.navigation.VolumeNavigator$createNewVolumePanelDialog$1$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements DialogInterface.OnDismissListener {
        public /* synthetic */ VolumeNavigator this$0;

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            this.this$0.uiEventLogger.log(VolumePanelUiEvent.VOLUME_PANEL_GONE);
            this.this$0.volumePanelGlobalStateInteractor.setVisible(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeNavigator$createNewVolumePanelDialog$1$1$1(SystemUIDialog systemUIDialog, VolumeNavigator volumeNavigator, Continuation continuation) {
        super(2, continuation);
        this.$dialog = systemUIDialog;
        this.this$0 = volumeNavigator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VolumeNavigator$createNewVolumePanelDialog$1$1$1(this.$dialog, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeNavigator$createNewVolumePanelDialog$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        SystemUIDialog systemUIDialog = this.$dialog;
        VolumeNavigator volumeNavigator = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = volumeNavigator;
        VarHandle.storeStoreFence();
        systemUIDialog.setOnDismissListener(anonymousClass1);
        return Unit.INSTANCE;
    }
}
