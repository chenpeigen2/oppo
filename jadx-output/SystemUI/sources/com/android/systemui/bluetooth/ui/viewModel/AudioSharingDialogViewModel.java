package com.android.systemui.bluetooth.ui.viewModel;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor;
import com.android.systemui.bluetooth.qsdialog.DeviceItemInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AudioSharingDialogViewModel {
    private final AudioSharingInteractor audioSharingInteractor;
    private final CoroutineDispatcher backgroundDispatcher;
    private final CachedBluetoothDevice cachedBluetoothDevice;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final Flow dialogState;
    private final LocalBluetoothManager localBluetoothManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AudioSharingDialogViewModel create(CachedBluetoothDevice cachedBluetoothDevice, CoroutineScope coroutineScope);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$shareAudioClicked$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingDialogViewModel.this.new AnonymousClass1(continuation);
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
                AudioSharingInteractor audioSharingInteractor = AudioSharingDialogViewModel.this.audioSharingInteractor;
                this.label = 1;
                if (audioSharingInteractor.startAudioSharing(this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$switchActiveClicked$1, reason: invalid class name and case insensitive filesystem */
    final class C12431 extends SuspendLambda implements Function2 {
        int label;

        public C12431(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingDialogViewModel.this.new C12431(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12431) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AudioSharingInteractor audioSharingInteractor = AudioSharingDialogViewModel.this.audioSharingInteractor;
                CachedBluetoothDevice cachedBluetoothDevice = AudioSharingDialogViewModel.this.cachedBluetoothDevice;
                this.label = 1;
                if (audioSharingInteractor.switchActive(cachedBluetoothDevice, this) == coroutine_suspended) {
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

    public AudioSharingDialogViewModel(DeviceItemInteractor deviceItemInteractor, AudioSharingInteractor audioSharingInteractor, Context context, LocalBluetoothManager localBluetoothManager, CachedBluetoothDevice cachedBluetoothDevice, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.audioSharingInteractor = audioSharingInteractor;
        this.context = context;
        this.localBluetoothManager = localBluetoothManager;
        this.cachedBluetoothDevice = cachedBluetoothDevice;
        this.coroutineScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        SharedFlow deviceItemUpdateRequest = deviceItemInteractor.getDeviceItemUpdateRequest();
        AudioSharingDialogViewModel$special$$inlined$map$1 audioSharingDialogViewModel$special$$inlined$map$1 = new AudioSharingDialogViewModel$special$$inlined$map$1();
        audioSharingDialogViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = deviceItemUpdateRequest;
        audioSharingDialogViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.dialogState = FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowKt.onStart(audioSharingDialogViewModel$special$$inlined$map$1, new AudioSharingDialogViewModel$dialogState$2(this, null)), coroutineDispatcher));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogState.Show access$createShowState(com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel r4, com.android.settingslib.bluetooth.CachedBluetoothDevice r5) {
        /*
            com.android.settingslib.bluetooth.LocalBluetoothManager r0 = r4.localBluetoothManager
            if (r0 == 0) goto L35
            com.android.settingslib.bluetooth.LocalBluetoothProfileManager r0 = r0.getProfileManager()
            if (r0 == 0) goto L35
            com.android.settingslib.bluetooth.LeAudioProfile r0 = r0.getLeAudioProfile()
            if (r0 == 0) goto L35
            java.util.List r0 = r0.getActiveDevices()
            if (r0 == 0) goto L35
            java.lang.Object r0 = kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull(r0)
            android.bluetooth.BluetoothDevice r0 = (android.bluetooth.BluetoothDevice) r0
            if (r0 == 0) goto L35
            com.android.settingslib.bluetooth.LocalBluetoothManager r1 = r4.localBluetoothManager
            com.android.settingslib.bluetooth.CachedBluetoothDeviceManager r1 = r1.getCachedDeviceManager()
            if (r1 == 0) goto L31
            com.android.settingslib.bluetooth.CachedBluetoothDevice r0 = r1.findDevice(r0)
            if (r0 == 0) goto L31
            java.lang.String r0 = r0.getName()
            goto L32
        L31:
            r0 = 0
        L32:
            if (r0 == 0) goto L35
            goto L37
        L35:
            java.lang.String r0 = ""
        L37:
            java.lang.String r5 = r5.getName()
            com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogState$Show r1 = new com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogState$Show
            android.content.Context r2 = r4.context
            r3 = 2131955741(0x7f13101d, float:1.9548018E38)
            java.lang.Object[] r0 = new java.lang.Object[]{r5, r0}
            java.lang.String r0 = r2.getString(r3, r0)
            android.content.Context r4 = r4.context
            r2 = 2131955742(0x7f13101e, float:1.954802E38)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r4 = r4.getString(r2, r5)
            r1.<init>(r0, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel.access$createShowState(com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel, com.android.settingslib.bluetooth.CachedBluetoothDevice):com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogState$Show");
    }

    public final Flow getDialogState() {
        return this.dialogState;
    }

    public final void shareAudioClicked() {
        CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }

    public final void switchActiveClicked() {
        CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new C12431(null), 7);
    }
}
