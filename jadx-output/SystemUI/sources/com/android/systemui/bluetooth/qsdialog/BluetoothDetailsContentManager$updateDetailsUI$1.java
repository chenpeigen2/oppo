package com.android.systemui.bluetooth.qsdialog;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BluetoothDetailsContentManager$updateDetailsUI$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
    final /* synthetic */ SystemUIDialog $dialog;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BluetoothDetailsContentManager this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$updateDetailsUI$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineScope $$this$launch;
        final /* synthetic */ Ref$ObjectRef<Job> $updateDialogUiJob;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentManager this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$updateDetailsUI$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C01271 extends SuspendLambda implements Function2 {
            final /* synthetic */ BluetoothDetailsContentViewModel.DeviceItem $it;
            int label;
            final /* synthetic */ BluetoothDetailsContentManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01271(BluetoothDetailsContentManager bluetoothDetailsContentManager, BluetoothDetailsContentViewModel.DeviceItem deviceItem, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bluetoothDetailsContentManager;
                this.$it = deviceItem;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01271(this.this$0, this.$it, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01271) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BluetoothDetailsContentManager bluetoothDetailsContentManager = this.this$0;
                    List<DeviceItem> deviceItem = this.$it.getDeviceItem();
                    boolean showSeeAll = this.$it.getShowSeeAll();
                    boolean showPairNewDevice = this.$it.getShowPairNewDevice();
                    this.label = 1;
                    if (bluetoothDetailsContentManager.onDeviceItemUpdated(deviceItem, showSeeAll, showPairNewDevice, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope, BluetoothDetailsContentManager bluetoothDetailsContentManager, Continuation continuation) {
            super(2, continuation);
            this.$updateDialogUiJob = ref$ObjectRef;
            this.$$this$launch = coroutineScope;
            this.this$0 = bluetoothDetailsContentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$updateDialogUiJob, this.$$this$launch, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((BluetoothDetailsContentViewModel.DeviceItem) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r4v4, types: [T, kotlinx.coroutines.Job] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BluetoothDetailsContentViewModel.DeviceItem deviceItem = (BluetoothDetailsContentViewModel.DeviceItem) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Job job = this.$updateDialogUiJob.element;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.$updateDialogUiJob.element = BuildersKt.launch$default(this.$$this$launch, null, null, new C01271(this.this$0, deviceItem, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$updateDetailsUI$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BluetoothDetailsContentManager bluetoothDetailsContentManager, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BluetoothDetailsContentManager bluetoothDetailsContentManager = this.this$0;
                this.Z$0 = z;
                this.label = 1;
                if (bluetoothDetailsContentManager.animateProgressBar(z, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$updateDetailsUI$1$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(BluetoothDetailsContentManager bluetoothDetailsContentManager, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((BluetoothDetailsContentViewModel.AudioSharingButton) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BluetoothDetailsContentViewModel.AudioSharingButton audioSharingButton = (BluetoothDetailsContentViewModel.AudioSharingButton) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.onAudioSharingButtonUpdated(audioSharingButton.getVisibility(), audioSharingButton.getLabel(), audioSharingButton.isActive);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$updateDetailsUI$1$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(BluetoothDetailsContentManager bluetoothDetailsContentManager, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((BluetoothDetailsContentViewModel.BluetoothState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BluetoothDetailsContentViewModel.BluetoothState bluetoothState = (BluetoothDetailsContentViewModel.BluetoothState) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.onBluetoothStateUpdated(bluetoothState.isEnabled, bluetoothState.getUiProperties());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$updateDetailsUI$1$5, reason: invalid class name */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(BluetoothDetailsContentManager bluetoothDetailsContentManager, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.this$0, continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((BluetoothDetailsContentViewModel.BluetoothAutoOn) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BluetoothDetailsContentViewModel.BluetoothAutoOn bluetoothAutoOn = (BluetoothDetailsContentViewModel.BluetoothAutoOn) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BluetoothDetailsContentManager bluetoothDetailsContentManager = this.this$0;
            boolean z = bluetoothAutoOn.isEnabled;
            int infoResId = bluetoothAutoOn.getInfoResId();
            CompoundButton compoundButton = bluetoothDetailsContentManager.autoOnToggle;
            if (compoundButton == null) {
                compoundButton = null;
            }
            compoundButton.setChecked(z);
            TextView textView = bluetoothDetailsContentManager.autoOnToggleInfoTextView;
            if (textView == null) {
                textView = null;
            }
            View view = bluetoothDetailsContentManager.contentView;
            textView.setText((view != null ? view : null).getContext().getString(infoResId));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$updateDetailsUI$1$6, reason: invalid class name */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        final /* synthetic */ SystemUIDialog $dialog;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(SystemUIDialog systemUIDialog, Continuation continuation) {
            super(2, continuation);
            this.$dialog = systemUIDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$dialog, continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SystemUIDialog systemUIDialog = this.$dialog;
                BluetoothDetailsContentManager$updateDetailsUI$1$6$$ExternalSyntheticLambda0 bluetoothDetailsContentManager$updateDetailsUI$1$6$$ExternalSyntheticLambda0 = new BluetoothDetailsContentManager$updateDetailsUI$1$6$$ExternalSyntheticLambda0();
                bluetoothDetailsContentManager$updateDetailsUI$1$6$$ExternalSyntheticLambda0.f$0 = systemUIDialog;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, bluetoothDetailsContentManager$updateDetailsUI$1$6$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothDetailsContentManager$updateDetailsUI$1(BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, BluetoothDetailsContentManager bluetoothDetailsContentManager, SystemUIDialog systemUIDialog, Continuation continuation) {
        super(2, continuation);
        this.$detailsUIState = detailsUIState;
        this.this$0 = bluetoothDetailsContentManager;
        this.$dialog = systemUIDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BluetoothDetailsContentManager$updateDetailsUI$1 bluetoothDetailsContentManager$updateDetailsUI$1 = new BluetoothDetailsContentManager$updateDetailsUI$1(this.$detailsUIState, this.this$0, this.$dialog, continuation);
        bluetoothDetailsContentManager$updateDetailsUI$1.L$0 = obj;
        return bluetoothDetailsContentManager$updateDetailsUI$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothDetailsContentManager$updateDetailsUI$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        FlowKt.launchIn(FlowKt.onEach(FlowKt.filterNotNull(this.$detailsUIState.getDeviceItem()), new AnonymousClass1(DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj), coroutineScope, this.this$0, null)), coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.filterNotNull(this.$detailsUIState.getShouldAnimateProgressBar()), new AnonymousClass2(this.this$0, null)), coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.filterNotNull(this.$detailsUIState.getAudioSharingButton()), new AnonymousClass3(this.this$0, null)), coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.filterNotNull(this.$detailsUIState.getBluetoothState()), new AnonymousClass4(this.this$0, null)), coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.filterNotNull(this.$detailsUIState.getBluetoothAutoOn()), new AnonymousClass5(this.this$0, null)), coroutineScope);
        ProduceKt.produce$default(coroutineScope, 0, new AnonymousClass6(this.$dialog, null), 3);
        return Unit.INSTANCE;
    }
}
