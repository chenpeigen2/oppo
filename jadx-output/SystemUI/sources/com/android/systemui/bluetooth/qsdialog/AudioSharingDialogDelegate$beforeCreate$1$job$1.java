package com.android.systemui.bluetooth.qsdialog;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogState;
import com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class AudioSharingDialogDelegate$beforeCreate$1$job$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SystemUIDialog $dialog;
    final /* synthetic */ TextView $shareAudioButton;
    final /* synthetic */ TextView $subtitleTextView;
    final /* synthetic */ Button $switchActiveButton;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AudioSharingDialogDelegate this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingDialogDelegate$beforeCreate$1$job$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ SystemUIDialog $dialog;
        public /* synthetic */ TextView $shareAudioButton;
        public /* synthetic */ TextView $subtitleTextView;
        public /* synthetic */ Button $switchActiveButton;
        public /* synthetic */ AudioSharingDialogViewModel $viewModel;
        public /* synthetic */ AudioSharingDialogDelegate this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingDialogDelegate$beforeCreate$1$job$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class ViewOnClickListenerC01261 implements View.OnClickListener {
            public /* synthetic */ SystemUIDialog $dialog;
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ AudioSharingDialogViewModel $viewModel;
            public /* synthetic */ AudioSharingDialogDelegate this$0;

            public /* synthetic */ ViewOnClickListenerC01261(int i) {
                this.$r8$classId = i;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (this.$r8$classId) {
                    case 0:
                        this.$viewModel.switchActiveClicked();
                        this.this$0.uiEventLogger.log(BluetoothTileDialogUiEvent.AUDIO_SHARING_DIALOG_SWITCH_ACTIVE_CLICKED);
                        this.$dialog.dismiss();
                        break;
                    default:
                        this.$viewModel.shareAudioClicked();
                        this.this$0.uiEventLogger.log(BluetoothTileDialogUiEvent.AUDIO_SHARING_DIALOG_SHARE_AUDIO_CLICKED);
                        this.$dialog.dismiss();
                        break;
                }
            }
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            AudioSharingDialogState audioSharingDialogState = (AudioSharingDialogState) obj;
            AudioSharingDialogDelegate audioSharingDialogDelegate = this.this$0;
            AudioSharingDialogViewModel audioSharingDialogViewModel = this.$viewModel;
            SystemUIDialog systemUIDialog = this.$dialog;
            if (audioSharingDialogState instanceof AudioSharingDialogState.Hide) {
                systemUIDialog.dismiss();
            } else {
                if (!(audioSharingDialogState instanceof AudioSharingDialogState.Show)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                AudioSharingDialogState.Show show = (AudioSharingDialogState.Show) audioSharingDialogState;
                this.$subtitleTextView.setText(show.getSubtitle());
                this.$switchActiveButton.setText(show.getSwitchButtonText());
                Button button = this.$switchActiveButton;
                ViewOnClickListenerC01261 viewOnClickListenerC01261 = new ViewOnClickListenerC01261(0);
                viewOnClickListenerC01261.$viewModel = audioSharingDialogViewModel;
                viewOnClickListenerC01261.this$0 = audioSharingDialogDelegate;
                viewOnClickListenerC01261.$dialog = systemUIDialog;
                VarHandle.storeStoreFence();
                button.setOnClickListener(viewOnClickListenerC01261);
                TextView textView = this.$shareAudioButton;
                ViewOnClickListenerC01261 viewOnClickListenerC012612 = new ViewOnClickListenerC01261(1);
                viewOnClickListenerC012612.$viewModel = audioSharingDialogViewModel;
                viewOnClickListenerC012612.this$0 = audioSharingDialogDelegate;
                viewOnClickListenerC012612.$dialog = systemUIDialog;
                VarHandle.storeStoreFence();
                textView.setOnClickListener(viewOnClickListenerC012612);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingDialogDelegate$beforeCreate$1$job$1(AudioSharingDialogDelegate audioSharingDialogDelegate, SystemUIDialog systemUIDialog, TextView textView, Button button, TextView textView2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioSharingDialogDelegate;
        this.$dialog = systemUIDialog;
        this.$subtitleTextView = textView;
        this.$switchActiveButton = button;
        this.$shareAudioButton = textView2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AudioSharingDialogDelegate$beforeCreate$1$job$1 audioSharingDialogDelegate$beforeCreate$1$job$1 = new AudioSharingDialogDelegate$beforeCreate$1$job$1(this.this$0, this.$dialog, this.$subtitleTextView, this.$switchActiveButton, this.$shareAudioButton, continuation);
        audioSharingDialogDelegate$beforeCreate$1$job$1.L$0 = obj;
        return audioSharingDialogDelegate$beforeCreate$1$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioSharingDialogDelegate$beforeCreate$1$job$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AudioSharingDialogViewModel audioSharingDialogViewModelCreate = this.this$0.viewModelFactory.create(this.this$0.cachedBluetoothDevice, coroutineScope);
            Flow dialogState = audioSharingDialogViewModelCreate.getDialogState();
            SystemUIDialog systemUIDialog = this.$dialog;
            TextView textView = this.$subtitleTextView;
            Button button = this.$switchActiveButton;
            TextView textView2 = this.$shareAudioButton;
            AudioSharingDialogDelegate audioSharingDialogDelegate = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$dialog = systemUIDialog;
            anonymousClass1.$subtitleTextView = textView;
            anonymousClass1.$switchActiveButton = button;
            anonymousClass1.$shareAudioButton = textView2;
            anonymousClass1.$viewModel = audioSharingDialogViewModelCreate;
            anonymousClass1.this$0 = audioSharingDialogDelegate;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(audioSharingDialogViewModelCreate);
            this.label = 1;
            if (dialogState.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
