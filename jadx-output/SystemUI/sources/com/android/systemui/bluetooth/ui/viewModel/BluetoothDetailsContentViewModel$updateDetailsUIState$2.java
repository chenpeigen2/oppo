package com.android.systemui.bluetooth.ui.viewModel;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor;
import com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor;
import com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager;
import com.android.systemui.bluetooth.qsdialog.BluetoothStateInteractor;
import com.android.systemui.bluetooth.qsdialog.DeviceFetchTrigger;
import com.android.systemui.bluetooth.qsdialog.DeviceItemClick;
import com.android.systemui.bluetooth.qsdialog.DeviceItemInteractor;
import com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BluetoothDetailsContentViewModel$updateDetailsUIState$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
    final /* synthetic */ SystemUIDialog $dialog;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ BluetoothDetailsContentViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Context context, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentViewModel;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceItemInteractor deviceItemInteractor = this.this$0.deviceItemInteractor;
                Context context = this.$context;
                DeviceFetchTrigger deviceFetchTrigger = DeviceFetchTrigger.FIRST_LOAD;
                this.label = 1;
                if (deviceItemInteractor.updateDeviceItems$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(context, deviceFetchTrigger, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$10, reason: invalid class name */
    final class AnonymousClass10 extends SuspendLambda implements Function2 {
        final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, Continuation continuation) {
            super(2, continuation);
            this.$detailsUIState = detailsUIState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass10 anonymousClass10 = new AnonymousClass10(this.$detailsUIState, continuation);
            anonymousClass10.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass10;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass10) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.$detailsUIState.getBluetoothAutoOn().setValue(new BluetoothDetailsContentViewModel.BluetoothAutoOn(z, z ? R.string.turn_on_bluetooth_auto_info_enabled : R.string.turn_on_bluetooth_auto_info_disabled));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$11, reason: invalid class name */
    final class AnonymousClass11 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass11 anonymousClass11 = new AnonymousClass11(this.this$0, continuation);
            anonymousClass11.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass11;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass11) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BluetoothAutoOnInteractor bluetoothAutoOnInteractor = this.this$0.bluetoothAutoOnInteractor;
                this.Z$0 = z;
                this.label = 1;
                if (bluetoothAutoOnInteractor.setEnabled(z, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        /* synthetic */ boolean Z$0;
        boolean Z$1;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Continuation continuation) {
            super(3, continuation);
            this.$detailsUIState = detailsUIState;
            this.this$0 = bluetoothDetailsContentViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$detailsUIState, this.this$0, (Continuation) obj3);
            anonymousClass2.L$0 = (List) obj;
            anonymousClass2.Z$0 = zBooleanValue;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow mutableStateFlow;
            List list = (List) this.L$0;
            boolean z = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$detailsUIState.getShouldAnimateProgressBar().setValue(Boxing.boxBoolean(false));
                MutableStateFlow deviceItem = this.$detailsUIState.getDeviceItem();
                BluetoothStateInteractor bluetoothStateInteractor = this.this$0.bluetoothStateInteractor;
                this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                this.L$1 = deviceItem;
                this.L$2 = list;
                this.Z$0 = z;
                this.Z$1 = z;
                this.label = 1;
                Object objIsBluetoothEnabled = bluetoothStateInteractor.isBluetoothEnabled(this);
                if (objIsBluetoothEnabled == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objIsBluetoothEnabled;
                mutableStateFlow = deviceItem;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = this.Z$1;
                list = (List) this.L$2;
                mutableStateFlow = (MutableStateFlow) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            mutableStateFlow.setValue(new BluetoothDetailsContentViewModel.DeviceItem(list, z, ((Boolean) obj).booleanValue()));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineScope $$this$coroutineScope;
        final /* synthetic */ Context $context;
        final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
        final /* synthetic */ Ref$ObjectRef<Job> $updateDeviceItemJob;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$3$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            int label;
            final /* synthetic */ BluetoothDetailsContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Context context, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bluetoothDetailsContentViewModel;
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$context, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DeviceItemInteractor deviceItemInteractor = this.this$0.deviceItemInteractor;
                    Context context = this.$context;
                    DeviceFetchTrigger deviceFetchTrigger = DeviceFetchTrigger.BLUETOOTH_CALLBACK_RECEIVED;
                    this.label = 1;
                    if (deviceItemInteractor.updateDeviceItems$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(context, deviceFetchTrigger, this) == coroutine_suspended) {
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
        public AnonymousClass3(Context context, BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Continuation continuation, Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope) {
            super(2, continuation);
            this.$detailsUIState = detailsUIState;
            this.$updateDeviceItemJob = ref$ObjectRef;
            this.$$this$coroutineScope = coroutineScope;
            this.this$0 = bluetoothDetailsContentViewModel;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            BluetoothDetailsContentViewModel.DetailsUIState detailsUIState = this.$detailsUIState;
            Ref$ObjectRef<Job> ref$ObjectRef = this.$updateDeviceItemJob;
            CoroutineScope coroutineScope = this.$$this$coroutineScope;
            return new AnonymousClass3(this.$context, detailsUIState, this.this$0, continuation, ref$ObjectRef, coroutineScope);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r8v3, types: [T, kotlinx.coroutines.Job] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.$detailsUIState.getShouldAnimateProgressBar().setValue(Boxing.boxBoolean(true));
            Job job = this.$updateDeviceItemJob.element;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.$updateDeviceItemJob.element = CoroutineTracingKt.launchTraced$default(this.$$this$coroutineScope, null, null, null, new AnonymousClass1(this.this$0, this.$context, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass4(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AudioSharingInteractor audioSharingInteractor = this.this$0.audioSharingInteractor;
                this.label = 1;
                if (audioSharingInteractor.handleAudioSourceWhenReady(this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$6, reason: invalid class name */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineScope $$this$coroutineScope;
        final /* synthetic */ Context $context;
        final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
        final /* synthetic */ Ref$ObjectRef<Job> $updateDeviceItemJob;
        Object L$0;
        /* synthetic */ boolean Z$0;
        boolean Z$1;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$6$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            int label;
            final /* synthetic */ BluetoothDetailsContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Context context, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bluetoothDetailsContentViewModel;
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$context, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DeviceItemInteractor deviceItemInteractor = this.this$0.deviceItemInteractor;
                    Context context = this.$context;
                    DeviceFetchTrigger deviceFetchTrigger = DeviceFetchTrigger.BLUETOOTH_STATE_CHANGE_RECEIVED;
                    this.label = 1;
                    if (deviceItemInteractor.updateDeviceItems$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(context, deviceFetchTrigger, this) == coroutine_suspended) {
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
        public AnonymousClass6(Context context, BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Continuation continuation, Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentViewModel;
            this.$context = context;
            this.$detailsUIState = detailsUIState;
            this.$updateDeviceItemJob = ref$ObjectRef;
            this.$$this$coroutineScope = coroutineScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$context, this.$detailsUIState, this.this$0, continuation, this.$updateDeviceItemJob, this.$$this$coroutineScope);
            anonymousClass6.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass6) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r10v2, types: [T, kotlinx.coroutines.Job] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BluetoothDetailsContentViewModel.UiProperties.Companion companion;
            boolean z;
            boolean z2 = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                companion = BluetoothDetailsContentViewModel.UiProperties.Companion;
                BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel = this.this$0;
                this.L$0 = companion;
                this.Z$0 = z2;
                this.Z$1 = z2;
                this.label = 1;
                obj = bluetoothDetailsContentViewModel.isAutoOnToggleFeatureAvailable(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = z2;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = this.Z$1;
                companion = (BluetoothDetailsContentViewModel.UiProperties.Companion) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            BluetoothDetailsContentViewModel.UiProperties uiPropertiesBuild$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = companion.build$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(z, ((Boolean) obj).booleanValue());
            this.this$0.setSubTitle(this.$context.getString(uiPropertiesBuild$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getSubTitleResId()));
            this.$detailsUIState.getBluetoothState().setValue(new BluetoothDetailsContentViewModel.BluetoothState(z2, uiPropertiesBuild$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core));
            Job job = this.$updateDeviceItemJob.element;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.$updateDeviceItemJob.element = CoroutineTracingKt.launchTraced$default(this.$$this$coroutineScope, null, null, null, new AnonymousClass1(this.this$0, this.$context, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$7, reason: invalid class name */
    final class AnonymousClass7 extends SuspendLambda implements Function2 {
        final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Continuation continuation) {
            super(2, continuation);
            this.$detailsUIState = detailsUIState;
            this.this$0 = bluetoothDetailsContentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(this.$detailsUIState, this.this$0, continuation);
            anonymousClass7.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass7;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass7) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$detailsUIState.getShouldAnimateProgressBar().setValue(Boxing.boxBoolean(true));
                BluetoothStateInteractor bluetoothStateInteractor = this.this$0.bluetoothStateInteractor;
                this.Z$0 = z;
                this.label = 1;
                if (bluetoothStateInteractor.setBluetoothEnabled(z, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$8, reason: invalid class name */
    final class AnonymousClass8 extends SuspendLambda implements Function2 {
        final /* synthetic */ SystemUIDialog $dialog;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, SystemUIDialog systemUIDialog, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentViewModel;
            this.$dialog = systemUIDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass8 anonymousClass8 = new AnonymousClass8(this.this$0, this.$dialog, continuation);
            anonymousClass8.L$0 = obj;
            return anonymousClass8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass8) create((DeviceItemClick) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
        
            if (r7.onActionIconClick(r2, r5, r6) == r1) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
        
            if (r7.onClick(r2, r3, r6) == r1) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                com.android.systemui.bluetooth.qsdialog.DeviceItemClick r0 = (com.android.systemui.bluetooth.qsdialog.DeviceItemClick) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r6.label
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L22
                if (r2 == r5) goto L1e
                if (r2 != r4) goto L18
                kotlin.ResultKt.throwOnFailure(r7)
                goto L90
            L18:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                return r3
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L73
            L22:
                kotlin.ResultKt.throwOnFailure(r7)
                com.android.systemui.bluetooth.qsdialog.DeviceItemClick$Target r7 = r0.getTarget()
                int r7 = r7.ordinal()
                if (r7 == 0) goto L5c
                if (r7 != r5) goto L58
                com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel r7 = r6.this$0
                com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor r7 = com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.access$getDeviceItemActionInteractor$p(r7)
                com.android.systemui.bluetooth.qsdialog.DeviceItem r2 = r0.getDeviceItem()
                com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel r3 = r6.this$0
                com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$8$$ExternalSyntheticLambda0 r5 = new com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$8$$ExternalSyntheticLambda0
                r5.<init>()
                r5.f$0 = r3
                r5.f$1 = r0
                java.lang.invoke.VarHandle.storeStoreFence()
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r0
                r6.label = r4
                java.lang.Object r6 = r7.onActionIconClick(r2, r5, r6)
                if (r6 != r1) goto L90
                goto L72
            L58:
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                return r3
            L5c:
                com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel r7 = r6.this$0
                com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor r7 = com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.access$getDeviceItemActionInteractor$p(r7)
                com.android.systemui.bluetooth.qsdialog.DeviceItem r2 = r0.getDeviceItem()
                com.android.systemui.statusbar.phone.SystemUIDialog r3 = r6.$dialog
                r6.L$0 = r0
                r6.label = r5
                java.lang.Object r7 = r7.onClick(r2, r3, r6)
                if (r7 != r1) goto L73
            L72:
                return r1
            L73:
                com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel r6 = r6.this$0
                com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogLogger r6 = com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.access$getLogger$p(r6)
                com.android.systemui.bluetooth.qsdialog.DeviceItem r7 = r0.getDeviceItem()
                com.android.settingslib.bluetooth.CachedBluetoothDevice r7 = r7.getCachedBluetoothDevice()
                java.lang.String r7 = r7.getAddress()
                com.android.systemui.bluetooth.qsdialog.DeviceItem r0 = r0.getDeviceItem()
                com.android.systemui.bluetooth.qsdialog.DeviceItemType r0 = r0.getType()
                r6.logDeviceClick(r7, r0)
            L90:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2.AnonymousClass8.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$9, reason: invalid class name */
    final class AnonymousClass9 extends SuspendLambda implements Function2 {
        /* synthetic */ int I$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$9$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ int $it;
            int label;
            final /* synthetic */ BluetoothDetailsContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, int i, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bluetoothDetailsContentViewModel;
                this.$it = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$it, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.sharedPreferences.edit().putInt(BluetoothDetailsContentManager.CONTENT_HEIGHT_PREF_KEY, this.$it).apply();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass9 anonymousClass9 = new AnonymousClass9(this.this$0, continuation);
            anonymousClass9.I$0 = ((Number) obj).intValue();
            return anonymousClass9;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass9) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcher = this.this$0.backgroundDispatcher;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, i, null);
                this.I$0 = i;
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothDetailsContentViewModel$updateDetailsUIState$2(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Context context, BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, SystemUIDialog systemUIDialog, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bluetoothDetailsContentViewModel;
        this.$context = context;
        this.$detailsUIState = detailsUIState;
        this.$dialog = systemUIDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BluetoothDetailsContentViewModel$updateDetailsUIState$2 bluetoothDetailsContentViewModel$updateDetailsUIState$2 = new BluetoothDetailsContentViewModel$updateDetailsUIState$2(this.this$0, this.$context, this.$detailsUIState, this.$dialog, continuation);
        bluetoothDetailsContentViewModel$updateDetailsUIState$2.L$0 = obj;
        return bluetoothDetailsContentViewModel$updateDetailsUIState$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothDetailsContentViewModel$updateDetailsUIState$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0112, code lost:
    
        if (r14 == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x017c, code lost:
    
        if (r14 == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x024b, code lost:
    
        if (r14 != r0) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01c2  */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, kotlinx.coroutines.Job] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 653
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
