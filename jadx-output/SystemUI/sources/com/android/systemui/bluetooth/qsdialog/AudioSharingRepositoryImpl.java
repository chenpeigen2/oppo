package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothLeAudioContentMetadata;
import android.bluetooth.BluetoothLeBroadcast;
import android.bluetooth.BluetoothLeBroadcastMetadata;
import android.bluetooth.BluetoothLeBroadcastSettings;
import android.bluetooth.BluetoothLeBroadcastSubgroupSettings;
import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManagerCallbackExtKt;
import com.google.common.collect.ImmutableList;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AudioSharingRepositoryImpl implements AudioSharingRepository {
    private final Flow audioSourceStateUpdate;
    private final CoroutineDispatcher backgroundDispatcher;
    private final CoroutineScope coroutineScope;
    private final StateFlow inAudioSharing;
    private final StateFlow isAudioSharingProfilesReady;
    private final LocalBluetoothManager localBluetoothManager;
    private final BluetoothTileDialogLogger logger;
    private final com.android.settingslib.volume.data.repository.AudioSharingRepository settingsLibAudioSharingRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingRepositoryImpl$addSource$2, reason: invalid class name */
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
            BluetoothLeBroadcastMetadata latestBluetoothLeBroadcastMetadata;
            AudioSharingRepositoryImpl audioSharingRepositoryImpl;
            LocalBluetoothLeBroadcastAssistant leAudioBroadcastAssistantProfile;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.android.settingslib.volume.data.repository.AudioSharingRepository audioSharingRepository = AudioSharingRepositoryImpl.this.settingsLibAudioSharingRepository;
                this.label = 1;
                obj = audioSharingRepository.audioSharingAvailable(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            LocalBluetoothLeBroadcast leAudioBroadcastProfile = AudioSharingRepositoryImpl.this.getLeAudioBroadcastProfile();
            if (leAudioBroadcastProfile != null && (latestBluetoothLeBroadcastMetadata = leAudioBroadcastProfile.getLatestBluetoothLeBroadcastMetadata()) != null && (leAudioBroadcastAssistantProfile = (audioSharingRepositoryImpl = AudioSharingRepositoryImpl.this).getLeAudioBroadcastAssistantProfile()) != null) {
                Iterator<T> it = leAudioBroadcastAssistantProfile.getAllConnectedDevices().iterator();
                while (it.hasNext()) {
                    leAudioBroadcastAssistantProfile.addSource((BluetoothDevice) it.next(), latestBluetoothLeBroadcastMetadata);
                    audioSharingRepositoryImpl.logger.logAudioSharingRequest(AudioSharingRequest.ADD_SOURCE);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingRepositoryImpl$isAudioSharingProfilesReady$2, reason: invalid class name and case insensitive filesystem */
    final class C12352 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public C12352(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C12352 c12352 = AudioSharingRepositoryImpl.this.new C12352(continuation);
            c12352.L$0 = obj;
            return c12352;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12352) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LocalBluetoothLeBroadcastAssistant leAudioBroadcastAssistantProfile;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LocalBluetoothLeBroadcast leAudioBroadcastProfile = AudioSharingRepositoryImpl.this.getLeAudioBroadcastProfile();
                Boolean boolBoxBoolean = Boxing.boxBoolean(leAudioBroadcastProfile != null && leAudioBroadcastProfile.mIsBroadcastProfileReady && (leAudioBroadcastAssistantProfile = AudioSharingRepositoryImpl.this.getLeAudioBroadcastAssistantProfile()) != null && leAudioBroadcastAssistantProfile.mIsProfileReady);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingRepositoryImpl$setActive$2, reason: invalid class name and case insensitive filesystem */
    final class C12362 extends SuspendLambda implements Function2 {
        final /* synthetic */ CachedBluetoothDevice $cachedBluetoothDevice;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12362(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation) {
            super(2, continuation);
            this.$cachedBluetoothDevice = cachedBluetoothDevice;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingRepositoryImpl.this.new C12362(this.$cachedBluetoothDevice, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12362) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.android.settingslib.volume.data.repository.AudioSharingRepository audioSharingRepository = AudioSharingRepositoryImpl.this.settingsLibAudioSharingRepository;
                this.label = 1;
                obj = audioSharingRepository.audioSharingAvailable(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            this.$cachedBluetoothDevice.setActive();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingRepositoryImpl$startAudioSharing$2, reason: invalid class name and case insensitive filesystem */
    final class C12372 extends SuspendLambda implements Function2 {
        int label;

        public C12372(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingRepositoryImpl.this.new C12372(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12372) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            byte[] bArr = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.android.settingslib.volume.data.repository.AudioSharingRepository audioSharingRepository = AudioSharingRepositoryImpl.this.settingsLibAudioSharingRepository;
                this.label = 1;
                obj = audioSharingRepository.audioSharingAvailable(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            LocalBluetoothLeBroadcast leAudioBroadcastProfile = AudioSharingRepositoryImpl.this.getLeAudioBroadcastProfile();
            if (leAudioBroadcastProfile != null) {
                leAudioBroadcastProfile.mNewAppSourceName = "Sharing audio";
                BluetoothLeBroadcast bluetoothLeBroadcast = leAudioBroadcastProfile.mServiceBroadcast;
                if (bluetoothLeBroadcast == null) {
                    Log.d("LocalBluetoothLeBroadcast", "The BluetoothLeBroadcast is null when starting the private broadcast.");
                } else if (bluetoothLeBroadcast.getAllBroadcastMetadata().size() >= leAudioBroadcastProfile.mServiceBroadcast.getMaximumNumberOfBroadcasts()) {
                    Log.d("LocalBluetoothLeBroadcast", "Skip starting the broadcast due to number limit.");
                } else {
                    String broadcastName = leAudioBroadcastProfile.getBroadcastName();
                    String programInfo = leAudioBroadcastProfile.getProgramInfo();
                    boolean improveCompatibility = leAudioBroadcastProfile.getImproveCompatibility();
                    StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("startBroadcast: language = null , programInfo = ", programInfo, ", broadcastName = ", broadcastName, ", improveCompatibility = ");
                    sbM.append(improveCompatibility);
                    Log.d("LocalBluetoothLeBroadcast", sbM.toString());
                    leAudioBroadcastProfile.mBluetoothLeAudioContentMetadata = new BluetoothLeAudioContentMetadata.Builder().setLanguage((String) null).setProgramInfo(programInfo).build();
                    BluetoothLeBroadcastSubgroupSettings bluetoothLeBroadcastSubgroupSettingsBuild = new BluetoothLeBroadcastSubgroupSettings.Builder().setPreferredQuality(!improveCompatibility ? 1 : 0).setContentMetadata(leAudioBroadcastProfile.mBluetoothLeAudioContentMetadata).build();
                    if (TextUtils.isEmpty(broadcastName)) {
                        broadcastName = null;
                    }
                    byte[] bArr2 = leAudioBroadcastProfile.mBroadcastCode;
                    if (bArr2 != null && bArr2.length > 0) {
                        bArr = bArr2;
                    }
                    ImmutableList immutableListOf = ImmutableList.of((Object) bluetoothLeBroadcastSubgroupSettingsBuild);
                    BluetoothLeBroadcastSettings.Builder broadcastCode = new BluetoothLeBroadcastSettings.Builder().setPublicBroadcast(true).setBroadcastName(broadcastName).setBroadcastCode(bArr);
                    ImmutableList.Itr itrListIterator = immutableListOf.listIterator(0);
                    while (itrListIterator.hasNext()) {
                        broadcastCode.addSubgroupSettings((BluetoothLeBroadcastSubgroupSettings) itrListIterator.next());
                    }
                    leAudioBroadcastProfile.mServiceBroadcast.startBroadcast(broadcastCode.build());
                }
            }
            AudioSharingRepositoryImpl.this.logger.logAudioSharingRequest(AudioSharingRequest.START_BROADCAST);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingRepositoryImpl$stopAudioSharing$2, reason: invalid class name and case insensitive filesystem */
    final class C12382 extends SuspendLambda implements Function2 {
        int label;

        public C12382(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingRepositoryImpl.this.new C12382(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12382) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.android.settingslib.volume.data.repository.AudioSharingRepository audioSharingRepository = AudioSharingRepositoryImpl.this.settingsLibAudioSharingRepository;
                this.label = 1;
                obj = audioSharingRepository.audioSharingAvailable(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            LocalBluetoothLeBroadcast leAudioBroadcastProfile = AudioSharingRepositoryImpl.this.getLeAudioBroadcastProfile();
            if (leAudioBroadcastProfile != null) {
                int i2 = leAudioBroadcastProfile.mBroadcastId;
                if (leAudioBroadcastProfile.mServiceBroadcast == null) {
                    Log.d("LocalBluetoothLeBroadcast", "The BluetoothLeBroadcast is null when stopping the broadcast.");
                } else {
                    Log.d("LocalBluetoothLeBroadcast", "stopBroadcast()");
                    leAudioBroadcastProfile.mServiceBroadcast.stopBroadcast(i2);
                }
            }
            AudioSharingRepositoryImpl.this.logger.logAudioSharingRequest(AudioSharingRequest.STOP_BROADCAST);
            return Unit.INSTANCE;
        }
    }

    public AudioSharingRepositoryImpl(LocalBluetoothManager localBluetoothManager, com.android.settingslib.volume.data.repository.AudioSharingRepository audioSharingRepository, BluetoothTileDialogLogger bluetoothTileDialogLogger, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
        this.localBluetoothManager = localBluetoothManager;
        this.settingsLibAudioSharingRepository = audioSharingRepository;
        this.logger = bluetoothTileDialogLogger;
        this.backgroundDispatcher = coroutineDispatcher;
        this.coroutineScope = coroutineScope;
        Flow onServiceStateChanged = LocalBluetoothProfileManagerCallbackExtKt.getOnServiceStateChanged(localBluetoothManager.getProfileManager());
        AudioSharingRepositoryImpl$special$$inlined$map$1 audioSharingRepositoryImpl$special$$inlined$map$1 = new AudioSharingRepositoryImpl$special$$inlined$map$1();
        audioSharingRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = onServiceStateChanged;
        audioSharingRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isAudioSharingProfilesReady = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(audioSharingRepositoryImpl$special$$inlined$map$1, new C12352(null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
        this.audioSourceStateUpdate = FlowKt.flowOn(FlowKt.transformLatest(isAudioSharingProfilesReady(), new AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$1(this, null)), coroutineDispatcher);
        this.inAudioSharing = audioSharingRepository.getInAudioSharing();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalBluetoothLeBroadcastAssistant getLeAudioBroadcastAssistantProfile() {
        return this.localBluetoothManager.getProfileManager().getLeAudioBroadcastAssistantProfile();
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public Object addSource(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(null), continuation);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public Object audioSharingAvailable(Continuation continuation) {
        return this.settingsLibAudioSharingRepository.audioSharingAvailable(continuation);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public Flow getAudioSourceStateUpdate() {
        return this.audioSourceStateUpdate;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public StateFlow getInAudioSharing() {
        return this.inAudioSharing;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public LocalBluetoothLeBroadcast getLeAudioBroadcastProfile() {
        return this.localBluetoothManager.getProfileManager().getLeAudioBroadcastProfile();
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public StateFlow isAudioSharingProfilesReady() {
        return this.isAudioSharingProfilesReady;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public Object setActive(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C12362(cachedBluetoothDevice, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public Object startAudioSharing(Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C12372(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public Object stopAudioSharing(Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C12382(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
