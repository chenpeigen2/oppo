package com.android.systemui.volume.dialog.ui.viewmodel;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.volume.dialog.VolumeDialog;
import com.android.systemui.volume.dialog.domain.interactor.ExpandedAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCsdWarningInteractor;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogSafetyWarningInteractor;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor;
import com.android.systemui.volume.dialog.shared.VolumeDialogLogger;
import com.android.systemui.volume.dialog.shared.model.CsdWarningConfigModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogPluginViewModel {
    private final BroadcastDispatcher broadcastDispatcher;
    private final CoroutineScope coroutineScope;
    private final Flow csdWarning;
    private final CsdWarningConfigModel csdWarningConfigModel;
    private final VolumeDialogCsdWarningInteractor dialogCsdWarningInteractor;
    private final VolumeDialogSafetyWarningInteractor dialogSafetyWarningInteractor;
    private final VolumeDialogVisibilityInteractor dialogVisibilityInteractor;
    private Job dismissJob;
    private final Flow isShowingSafetyWarning;
    private final VolumeDialogLogger logger;
    private final UiEventLogger uiEventLogger;
    private final VolumeDialog.Factory volumeDialogFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel$launchVolumeDialog$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int I$0;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = VolumeDialogPluginViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((VolumeDialogVisibilityModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = r9.L$0
                com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel r0 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r9.label
                r3 = 0
                r4 = 3
                r5 = 2
                r6 = 1
                if (r2 == 0) goto L24
                if (r2 != r6) goto L1e
                java.lang.Object r0 = r9.L$2
                com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel r0 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel) r0
                java.lang.Object r9 = r9.L$1
                com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel r9 = (com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel) r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto L6f
            L1e:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                return r3
            L24:
                kotlin.ResultKt.throwOnFailure(r10)
                com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel r10 = com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel.this
                boolean r2 = r0 instanceof com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel.Visible
                if (r2 == 0) goto L70
                r2 = r0
                com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel$Visible r2 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel.Visible) r2
                int r7 = r2.getReason()
                if (r7 == r6) goto L42
                if (r7 == r5) goto L3f
                if (r7 == r4) goto L3c
                r7 = r3
                goto L44
            L3c:
                com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent r7 = com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent.VOLUME_DIALOG_SHOW_USB_TEMP_ALARM_CHANGED
                goto L44
            L3f:
                com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent r7 = com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent.VOLUME_DIALOG_SHOW_REMOTE_VOLUME_CHANGED
                goto L44
            L42:
                com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent r7 = com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent.VOLUME_DIALOG_SHOW_VOLUME_CHANGED
            L44:
                if (r7 == 0) goto L4d
                com.android.internal.logging.UiEventLogger r8 = com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel.access$getUiEventLogger$p(r10)
                r8.log(r7)
            L4d:
                com.android.systemui.volume.dialog.shared.VolumeDialogLogger r7 = com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel.access$getLogger$p(r10)
                int r2 = r2.getReason()
                r7.onShow(r2)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r9.L$0 = r2
                r9.L$1 = r10
                r9.L$2 = r0
                r2 = 0
                r9.I$0 = r2
                r9.label = r6
                java.lang.Object r9 = com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel.access$showDialog(r10, r9)
                if (r9 != r1) goto L6e
                return r1
            L6e:
                r9 = r10
            L6f:
                r10 = r9
            L70:
                boolean r9 = r0 instanceof com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel.Dismissed
                if (r9 == 0) goto Lc0
                com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel$Dismissed r0 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel.Dismissed) r0
                int r9 = r0.getReason()
                if (r9 == r6) goto La7
                if (r9 == r5) goto La4
                if (r9 == r4) goto La1
                r1 = 4
                if (r9 == r1) goto L9e
                r1 = 5
                if (r9 == r1) goto L9b
                r1 = 7
                if (r9 == r1) goto L98
                r1 = 9
                if (r9 == r1) goto L95
                r1 = 13
                if (r9 == r1) goto L92
                goto La9
            L92:
                com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent r3 = com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent.VOLUME_DIALOG_DISMISS_BRIGHTNESS_DIALOG_SHOWING
                goto La9
            L95:
                com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent r3 = com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent.VOLUME_DIALOG_DISMISS_USB_TEMP_ALARM_CHANGED
                goto La9
            L98:
                com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent r3 = com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent.VOLUME_DIALOG_DISMISS_STREAM_GONE
                goto La9
            L9b:
                com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent r3 = com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent.VOLUME_DIALOG_DISMISS_SETTINGS
                goto La9
            L9e:
                com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent r3 = com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent.VOLUME_DIALOG_DISMISS_SCREEN_OFF
                goto La9
            La1:
                com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent r3 = com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent.VOLUME_DIALOG_DISMISS_TIMEOUT
                goto La9
            La4:
                com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent r3 = com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent.VOLUME_DIALOG_DISMISS_SYSTEM
                goto La9
            La7:
                com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent r3 = com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent.VOLUME_DIALOG_DISMISS_TOUCH_OUTSIDE
            La9:
                if (r3 == 0) goto Lb2
                com.android.internal.logging.UiEventLogger r9 = com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel.access$getUiEventLogger$p(r10)
                r9.log(r3)
            Lb2:
                com.android.systemui.volume.dialog.shared.VolumeDialogLogger r9 = com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel.access$getLogger$p(r10)
                int r0 = r0.getReason()
                r9.onDismiss(r0)
                com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel.access$unregisterDismissReceiver(r10)
            Lc0:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public VolumeDialogPluginViewModel(CoroutineScope coroutineScope, VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor, VolumeDialogSafetyWarningInteractor volumeDialogSafetyWarningInteractor, VolumeDialogCsdWarningInteractor volumeDialogCsdWarningInteractor, VolumeDialog.Factory factory, VolumeDialogLogger volumeDialogLogger, CsdWarningConfigModel csdWarningConfigModel, UiEventLogger uiEventLogger, BroadcastDispatcher broadcastDispatcher, ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor) {
        this.coroutineScope = coroutineScope;
        this.dialogVisibilityInteractor = volumeDialogVisibilityInteractor;
        this.dialogSafetyWarningInteractor = volumeDialogSafetyWarningInteractor;
        this.dialogCsdWarningInteractor = volumeDialogCsdWarningInteractor;
        this.volumeDialogFactory = factory;
        this.logger = volumeDialogLogger;
        this.csdWarningConfigModel = csdWarningConfigModel;
        this.uiEventLogger = uiEventLogger;
        this.broadcastDispatcher = broadcastDispatcher;
        expandedAudioTileDetailsFeatureInteractor.getClass();
        this.isShowingSafetyWarning = volumeDialogSafetyWarningInteractor.isShowingSafetyWarning();
        this.csdWarning = volumeDialogCsdWarningInteractor.getCsdWarning();
    }

    public static final Object access$showDialog(VolumeDialogPluginViewModel volumeDialogPluginViewModel, Continuation continuation) {
        volumeDialogPluginViewModel.getClass();
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        VolumeDialog volumeDialogCreate = volumeDialogPluginViewModel.volumeDialogFactory.create(true);
        VolumeDialogPluginViewModel$showDialog$2$1$1 volumeDialogPluginViewModel$showDialog$2$1$1 = new VolumeDialogPluginViewModel$showDialog$2$1$1();
        volumeDialogPluginViewModel$showDialog$2$1$1.this$0 = volumeDialogPluginViewModel;
        volumeDialogPluginViewModel$showDialog$2$1$1.$continuation = safeContinuation;
        VarHandle.storeStoreFence();
        volumeDialogCreate.setOnDismissListener(volumeDialogPluginViewModel$showDialog$2$1$1);
        volumeDialogCreate.show();
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? orThrow : Unit.INSTANCE;
    }

    public static final void access$unregisterDismissReceiver(VolumeDialogPluginViewModel volumeDialogPluginViewModel) {
        Job job = volumeDialogPluginViewModel.dismissJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        volumeDialogPluginViewModel.dismissJob = null;
    }

    public final Flow getCsdWarning() {
        return this.csdWarning;
    }

    public final CsdWarningConfigModel getCsdWarningConfigModel() {
        return this.csdWarningConfigModel;
    }

    public final Flow isShowingSafetyWarning() {
        return this.isShowingSafetyWarning;
    }

    public final void launchVolumeDialog() {
        FlowKt.launchIn(FlowKt.onEach(this.dialogVisibilityInteractor.getDialogVisibility(), new AnonymousClass1(null)), this.coroutineScope);
    }

    public final void onCsdWarningDialogShown() {
        this.dialogVisibilityInteractor.resetDismissTimeout();
    }

    public final void onCsdWarningDismissed() {
        this.dialogCsdWarningInteractor.onCsdWarningDismissed();
    }

    public final void onSafetyWarningDialogShown() {
        this.dialogVisibilityInteractor.resetDismissTimeout();
    }

    public final void onSafetyWarningDismissed() {
        this.dialogSafetyWarningInteractor.onSafetyWarningDismissed();
    }
}
