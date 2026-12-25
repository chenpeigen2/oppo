package com.android.settingslib.volume.data.repository;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothVolumeControl;
import android.content.ContentResolver;
import android.provider.Settings;
import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothEventManagerExtKt;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LeAudioProfile;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManagerCallbackExtKt;
import com.android.settingslib.bluetooth.VolumeControlProfile;
import com.android.settingslib.volume.shared.AudioSharingLogger;
import com.android.systemui.volume.shared.VolumeLogger;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AudioSharingRepositoryImpl implements AudioSharingRepository {
    private final CoroutineContext backgroundCoroutineContext;
    private final LocalBluetoothManager btManager;
    private final ContentResolver contentResolver;
    private final CoroutineScope coroutineScope;
    private final StateFlow inAudioSharing;
    private final StateFlow isAudioSharingProfilesReady;
    private final AudioSharingLogger logger;
    private final Flow primaryChange;
    private final StateFlow primaryDevice;
    private final StateFlow primaryGroupId;
    private final StateFlow secondaryDevice;
    private final StateFlow secondaryGroupId;
    private final StateFlow volumeMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$audioSharingAvailable$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ContentResolver contentResolver;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean z = true;
            if (!BluetoothUtils.isAudioSharingSupported() && ((contentResolver = AudioSharingRepositoryImpl.this.contentResolver) == null || Settings.Global.getInt(contentResolver, "bluetooth_le_audio_sharing_ui_preview_enabled", 0) != 1 || !BluetoothUtils.isAudioSharingSupported())) {
                z = false;
            }
            return Boxing.boxBoolean(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$setSecondaryVolume$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    final class C11742 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $volume;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11742(int i, Continuation continuation) {
            super(2, continuation);
            this.$volume = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingRepositoryImpl.this.new C11742(this.$volume, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11742) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            VolumeControlProfile volumeControlProfile = AudioSharingRepositoryImpl.this.btManager.getProfileManager().getVolumeControlProfile();
            if (volumeControlProfile == null) {
                return null;
            }
            AudioSharingRepositoryImpl audioSharingRepositoryImpl = AudioSharingRepositoryImpl.this;
            int i = this.$volume;
            ContentResolver unused = audioSharingRepositoryImpl.contentResolver;
            CachedBluetoothDevice secondaryDeviceForBroadcast = BluetoothUtils.getSecondaryDeviceForBroadcast(audioSharingRepositoryImpl.btManager);
            if (secondaryDeviceForBroadcast != null) {
                BluetoothDevice device = secondaryDeviceForBroadcast.getDevice();
                BluetoothVolumeControl bluetoothVolumeControl = volumeControlProfile.mService;
                if (bluetoothVolumeControl == null) {
                    Log.w("VolumeControlProfile", "Proxy not attached to service. Cannot set volume offset.");
                } else if (device == null) {
                    Log.w("VolumeControlProfile", "Device is null. Cannot set volume offset.");
                } else {
                    bluetoothVolumeControl.setDeviceVolume(device, i, true);
                }
                ((VolumeLogger) audioSharingRepositoryImpl.logger).onSetDeviceVolumeRequested(i);
            }
            return Unit.INSTANCE;
        }
    }

    public AudioSharingRepositoryImpl(ContentResolver contentResolver, LocalBluetoothManager localBluetoothManager, CoroutineScope coroutineScope, CoroutineContext coroutineContext, AudioSharingLogger audioSharingLogger) {
        this.contentResolver = contentResolver;
        this.btManager = localBluetoothManager;
        this.coroutineScope = coroutineScope;
        this.backgroundCoroutineContext = coroutineContext;
        this.logger = audioSharingLogger;
        Flow onServiceStateChanged = LocalBluetoothProfileManagerCallbackExtKt.getOnServiceStateChanged(localBluetoothManager.getProfileManager());
        int i = 0;
        AudioSharingRepositoryImpl$special$$inlined$map$1 audioSharingRepositoryImpl$special$$inlined$map$1 = new AudioSharingRepositoryImpl$special$$inlined$map$1(i);
        audioSharingRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = onServiceStateChanged;
        audioSharingRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.onStart(audioSharingRepositoryImpl$special$$inlined$map$1, new AudioSharingRepositoryImpl$isAudioSharingProfilesReady$2(this, null)), coroutineContext);
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowFlowOn, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this.isAudioSharingProfilesReady = stateFlowStateIn;
        this.inAudioSharing = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn, new AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.primaryChange = FlowKt.callbackFlow(new AudioSharingRepositoryImpl$primaryChange$1(this, null));
        this.primaryGroupId = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn, new AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$2(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), -1);
        StateFlow primaryGroupId = getPrimaryGroupId();
        AudioSharingRepositoryImpl$special$$inlined$map$3 audioSharingRepositoryImpl$special$$inlined$map$3 = new AudioSharingRepositoryImpl$special$$inlined$map$3(i);
        audioSharingRepositoryImpl$special$$inlined$map$3.$this_unsafeTransform$inlined = primaryGroupId;
        audioSharingRepositoryImpl$special$$inlined$map$3.this$0 = this;
        VarHandle.storeStoreFence();
        this.primaryDevice = FlowKt.stateIn(audioSharingRepositoryImpl$special$$inlined$map$3, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        Flow flowTransformLatest = FlowKt.transformLatest(stateFlowStateIn, new AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$3(this, null));
        Flow onProfileConnectionStateChanged = BluetoothEventManagerExtKt.getOnProfileConnectionStateChanged(localBluetoothManager.getEventManager());
        int i2 = 1;
        AudioSharingRepositoryImpl$special$$inlined$map$6 audioSharingRepositoryImpl$special$$inlined$map$6 = new AudioSharingRepositoryImpl$special$$inlined$map$6(i2);
        audioSharingRepositoryImpl$special$$inlined$map$6.$this_unsafeTransform$inlined = onProfileConnectionStateChanged;
        VarHandle.storeStoreFence();
        AudioSharingRepositoryImpl$special$$inlined$map$3 audioSharingRepositoryImpl$special$$inlined$map$32 = new AudioSharingRepositoryImpl$special$$inlined$map$3(2);
        audioSharingRepositoryImpl$special$$inlined$map$32.$this_unsafeTransform$inlined = audioSharingRepositoryImpl$special$$inlined$map$6;
        audioSharingRepositoryImpl$special$$inlined$map$32.this$0 = this;
        VarHandle.storeStoreFence();
        StateFlow primaryGroupId2 = getPrimaryGroupId();
        AudioSharingRepositoryImpl$special$$inlined$map$3 audioSharingRepositoryImpl$special$$inlined$map$33 = new AudioSharingRepositoryImpl$special$$inlined$map$3(i2);
        audioSharingRepositoryImpl$special$$inlined$map$33.$this_unsafeTransform$inlined = primaryGroupId2;
        audioSharingRepositoryImpl$special$$inlined$map$33.this$0 = this;
        VarHandle.storeStoreFence();
        this.secondaryDevice = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowKt.merge(flowTransformLatest, audioSharingRepositoryImpl$special$$inlined$map$32, audioSharingRepositoryImpl$special$$inlined$map$33), new AudioSharingRepositoryImpl$secondaryDevice$5(this, null)), coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        StateFlow stateFlowMo5384getSecondaryDevice = mo5384getSecondaryDevice();
        AudioSharingRepositoryImpl$special$$inlined$map$6 audioSharingRepositoryImpl$special$$inlined$map$62 = new AudioSharingRepositoryImpl$special$$inlined$map$6(i);
        audioSharingRepositoryImpl$special$$inlined$map$62.$this_unsafeTransform$inlined = stateFlowMo5384getSecondaryDevice;
        VarHandle.storeStoreFence();
        this.secondaryGroupId = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onEach(audioSharingRepositoryImpl$special$$inlined$map$62, new AudioSharingRepositoryImpl$secondaryGroupId$2(this, null)), coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), -1);
        this.volumeMap = FlowKt.stateIn(FlowKt.transformLatest(getInAudioSharing(), new AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$4(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MapsKt__MapsKt.emptyMap());
    }

    public static final boolean access$isAudioSharingProfilesReady(AudioSharingRepositoryImpl audioSharingRepositoryImpl) {
        LocalBluetoothLeBroadcast leAudioBroadcastProfile = audioSharingRepositoryImpl.btManager.getProfileManager().getLeAudioBroadcastProfile();
        if (leAudioBroadcastProfile != null ? leAudioBroadcastProfile.mIsBroadcastProfileReady : false) {
            LocalBluetoothLeBroadcastAssistant leAudioBroadcastAssistantProfile = audioSharingRepositoryImpl.btManager.getProfileManager().getLeAudioBroadcastAssistantProfile();
            if (leAudioBroadcastAssistantProfile != null ? leAudioBroadcastAssistantProfile.mIsProfileReady : false) {
                VolumeControlProfile volumeControlProfile = audioSharingRepositoryImpl.btManager.getProfileManager().getVolumeControlProfile();
                if (volumeControlProfile != null ? volumeControlProfile.mIsProfileReady : false) {
                    LeAudioProfile leAudioProfile = audioSharingRepositoryImpl.btManager.getProfileManager().getLeAudioProfile();
                    if (leAudioProfile != null ? leAudioProfile.mIsProfileReady : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean access$isBroadcasting(AudioSharingRepositoryImpl audioSharingRepositoryImpl) {
        LocalBluetoothLeBroadcast leAudioBroadcastProfile = audioSharingRepositoryImpl.btManager.getProfileManager().getLeAudioBroadcastProfile();
        if (leAudioBroadcastProfile != null) {
            return leAudioBroadcastProfile.isEnabled(null);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CachedBluetoothDevice getSecondaryDevice() {
        return BluetoothUtils.getSecondaryDeviceForBroadcast(this.btManager);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public Object audioSharingAvailable(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundCoroutineContext, new AnonymousClass2(null), continuation);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public StateFlow getInAudioSharing() {
        return this.inAudioSharing;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public StateFlow getPrimaryDevice() {
        return this.primaryDevice;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public StateFlow getPrimaryGroupId() {
        return this.primaryGroupId;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public StateFlow getSecondaryGroupId() {
        return this.secondaryGroupId;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public StateFlow getVolumeMap() {
        return this.volumeMap;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public Object setSecondaryVolume(int i, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundCoroutineContext, new C11742(i, null), continuation);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    /* renamed from: getSecondaryDevice, reason: collision with other method in class */
    public StateFlow mo5384getSecondaryDevice() {
        return this.secondaryDevice;
    }
}
