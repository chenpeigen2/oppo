package com.android.systemui.volume.dialog.domain.interactor;

import android.annotation.SuppressLint;
import android.os.Handler;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogCallbacksInteractor {
    private final Handler bgHandler;
    private final CoroutineScope coroutineScope;

    @SuppressLint({"SharedFlowCreation"})
    private final Flow event;
    private final VolumeDialogController volumeDialogController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class VolumeDialogEventModelProducer implements VolumeDialogController.Callbacks {
        private final ProducerScope scope;

        public VolumeDialogEventModelProducer(ProducerScope producerScope) {
            this.scope = producerScope;
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public void onAccessibilityModeChanged(Boolean bool) {
            this.scope.mo11133trySendJP2dKIU(new VolumeDialogEventModel.AccessibilityModeChanged(Intrinsics.areEqual(bool, Boolean.TRUE)));
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final /* bridge */ /* synthetic */ void onCaptionComponentStateChanged(Boolean bool, Boolean bool2) {
            bool.booleanValue();
            bool2.booleanValue();
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final /* bridge */ /* synthetic */ void onCaptionEnabledStateChanged(Boolean bool, Boolean bool2) {
            bool.booleanValue();
            bool2.booleanValue();
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onConfigurationChanged() {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onDismissRequested(int i) {
            this.scope.mo11133trySendJP2dKIU(new VolumeDialogEventModel.DismissRequested(i));
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onLayoutDirectionChanged(int i) {
            this.scope.mo11133trySendJP2dKIU(new VolumeDialogEventModel.LayoutDirectionChanged(i));
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onScreenOff() {
            this.scope.mo11133trySendJP2dKIU(VolumeDialogEventModel.ScreenOff.INSTANCE);
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowCsdWarning(int i, int i2) {
            this.scope.mo11133trySendJP2dKIU(new VolumeDialogEventModel.ShowCsdWarning(i, i2));
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowRequested(int i, boolean z, int i2) {
            this.scope.mo11133trySendJP2dKIU(new VolumeDialogEventModel.ShowRequested(i, i2, z));
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowSafetyWarning(int i) {
            this.scope.mo11133trySendJP2dKIU(new VolumeDialogEventModel.ShowSafetyWarning(i));
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowSilentHint() {
            VolumeDialogCallbacksInteractor.this.volumeDialogController.setRingerMode(2, false);
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowVibrateHint() {
            VolumeDialogCallbacksInteractor.this.volumeDialogController.setRingerMode(0, false);
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public void onStateChanged(VolumeDialogController.State state) {
            if (state != null) {
                this.scope.mo11133trySendJP2dKIU(new VolumeDialogEventModel.StateChanged(state));
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onVolumeChangedFromKey() {
            this.scope.mo11133trySendJP2dKIU(VolumeDialogEventModel.VolumeChangedFromKey.INSTANCE);
        }
    }

    public VolumeDialogCallbacksInteractor(VolumeDialogController volumeDialogController, CoroutineScope coroutineScope, Handler handler) {
        this.volumeDialogController = volumeDialogController;
        this.coroutineScope = coroutineScope;
        this.bgHandler = handler;
        this.event = FlowKt.onStart(FlowKt.shareIn(FlowKt.buffer(FlowKt.callbackFlow(new VolumeDialogCallbacksInteractor$event$1(this, null)), 16, BufferOverflow.DROP_OLDEST), coroutineScope, SharingStarted.Companion.getEagerly(), 0), new VolumeDialogCallbacksInteractor$event$2(2, null));
    }

    public final Flow getEvent() {
        return this.event;
    }
}
