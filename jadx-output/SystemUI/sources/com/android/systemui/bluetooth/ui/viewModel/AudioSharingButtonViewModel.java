package com.android.systemui.bluetooth.ui.viewModel;

import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.R;
import com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor;
import com.android.systemui.bluetooth.qsdialog.BluetoothStateInteractor;
import com.android.systemui.bluetooth.qsdialog.DeviceItem;
import com.android.systemui.bluetooth.qsdialog.DeviceItemInteractor;
import com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonState;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AudioSharingButtonViewModel extends ExclusiveActivatable {
    private final StateFlow audioSharingButtonStateUpdate;
    private final AudioSharingInteractor audioSharingInteractor;
    private final BluetoothStateInteractor bluetoothStateInteractor;
    private final DeviceItemInteractor deviceItemInteractor;
    private final LocalBluetoothManager localBluetoothManager;
    private final MutableStateFlow mutableButtonState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AudioSharingButtonViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            AnonymousClass2 anonymousClass2 = AudioSharingButtonViewModel.this.new AnonymousClass2((Continuation) obj4);
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.L$0 = (List) obj2;
            anonymousClass2.Z$1 = zBooleanValue2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            List list = (List) this.L$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return AudioSharingButtonViewModel.access$getButtonState(AudioSharingButtonViewModel.this, z, list, z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel$onActivated$3, reason: invalid class name */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ AudioSharingButtonViewModel this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.this$0.mutableButtonState.setValue((AudioSharingButtonState) obj);
            return Unit.INSTANCE;
        }
    }

    public AudioSharingButtonViewModel(LocalBluetoothManager localBluetoothManager, AudioSharingInteractor audioSharingInteractor, BluetoothStateInteractor bluetoothStateInteractor, DeviceItemInteractor deviceItemInteractor) {
        this.localBluetoothManager = localBluetoothManager;
        this.audioSharingInteractor = audioSharingInteractor;
        this.bluetoothStateInteractor = bluetoothStateInteractor;
        this.deviceItemInteractor = deviceItemInteractor;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(AudioSharingButtonState.Gone.INSTANCE);
        this.mutableButtonState = MutableStateFlow;
        this.audioSharingButtonStateUpdate = FlowKt.asStateFlow(MutableStateFlow);
    }

    public static final AudioSharingButtonState access$getButtonState(AudioSharingButtonViewModel audioSharingButtonViewModel, boolean z, List list, boolean z2) {
        audioSharingButtonViewModel.getClass();
        if (!z) {
            return AudioSharingButtonState.Gone.INSTANCE;
        }
        if (z2) {
            return new AudioSharingButtonState.Visible(R.string.quick_settings_bluetooth_audio_sharing_button_sharing, true);
        }
        List list2 = list;
        boolean z3 = list2 instanceof Collection;
        if (!z3 || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (BluetoothUtils.hasConnectedBroadcastSource(((DeviceItem) it.next()).getCachedBluetoothDevice(), audioSharingButtonViewModel.localBluetoothManager)) {
                    return AudioSharingButtonState.Gone.INSTANCE;
                }
            }
        }
        if (!z3 || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                CachedBluetoothDevice cachedBluetoothDevice = ((DeviceItem) it2.next()).getCachedBluetoothDevice();
                LocalBluetoothLeBroadcastAssistant leAudioBroadcastAssistantProfile = cachedBluetoothDevice.mProfileManager.getLeAudioBroadcastAssistantProfile();
                if (leAudioBroadcastAssistantProfile != null && leAudioBroadcastAssistantProfile.getConnectionStatus(cachedBluetoothDevice.mDevice) == 2) {
                    return new AudioSharingButtonState.Visible(R.string.quick_settings_bluetooth_audio_sharing_button, false);
                }
            }
        }
        return AudioSharingButtonState.Gone.INSTANCE;
    }

    public final StateFlow getAudioSharingButtonStateUpdate() {
        return this.audioSharingButtonStateUpdate;
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Flow flowCombine = FlowKt.combine(this.bluetoothStateInteractor.getBluetoothStateUpdate$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), this.deviceItemInteractor.getDeviceItemUpdate(), this.audioSharingInteractor.isAudioSharingOn(), new AnonymousClass2(null));
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = flowCombine.collect(anonymousClass3, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
