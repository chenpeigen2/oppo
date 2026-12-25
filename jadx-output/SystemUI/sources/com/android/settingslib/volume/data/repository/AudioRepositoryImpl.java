package com.android.settingslib.volume.data.repository;

import android.content.ContentResolver;
import android.media.AudioManager;
import android.net.Uri;
import android.provider.Settings;
import android.util.Log;
import android.view.KeyEvent;
import com.android.settingslib.volume.shared.AudioLogger;
import com.android.settingslib.volume.shared.AudioManagerEventsReceiver;
import com.android.settingslib.volume.shared.model.AudioManagerEvent;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.settingslib.volume.shared.model.AudioStreamModel;
import com.android.settingslib.volume.shared.model.RingerMode;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AudioRepositoryImpl implements AudioRepository {
    private final AudioManager audioManager;
    private final AudioManagerEventsReceiver audioManagerEventsReceiver;
    private final CoroutineContext backgroundCoroutineContext;
    private final ContentResolver contentResolver;
    private final CoroutineScope coroutineScope;
    private final AudioLogger logger;
    private final StateFlow mode;
    private final StateFlow ringerMode;
    private final Map<AudioStream, String> streamSettingNames;
    private final ProducingVolumeController volumeController;
    private final Flow volumeControllerEvents;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.volume.data.repository.AudioRepositoryImpl$getBluetoothAudioDeviceCategory$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $bluetoothAddress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation continuation) {
            super(2, continuation);
            this.$bluetoothAddress = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioRepositoryImpl.this.new AnonymousClass2(this.$bluetoothAddress, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxInt(AudioRepositoryImpl.this.audioManager.getBluetoothAudioDeviceCategory(this.$bluetoothAddress));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.volume.data.repository.AudioRepositoryImpl$notifyVolumeControllerVisible$2, reason: invalid class name and case insensitive filesystem */
    final class C11732 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isVisible;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11732(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$isVisible = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioRepositoryImpl.this.new C11732(this.$isVisible, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11732) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            AudioRepositoryImpl.this.audioManager.notifyVolumeControllerVisible(AudioRepositoryImpl.this.volumeController, this.$isVisible);
            return Unit.INSTANCE;
        }
    }

    public AudioRepositoryImpl(AudioManagerEventsReceiver audioManagerEventsReceiver, AudioManager audioManager, ContentResolver contentResolver, CoroutineContext coroutineContext, CoroutineScope coroutineScope, AudioLogger audioLogger) {
        this.audioManagerEventsReceiver = audioManagerEventsReceiver;
        this.audioManager = audioManager;
        this.contentResolver = contentResolver;
        this.backgroundCoroutineContext = coroutineContext;
        this.coroutineScope = coroutineScope;
        this.logger = audioLogger;
        ProducingVolumeController producingVolumeController = new ProducingVolumeController();
        this.volumeController = producingVolumeController;
        AudioStream.m5395constructorimpl(0);
        Pair pair = TuplesKt.to(AudioStream.m5394boximpl(0), "volume_voice");
        AudioStream.m5395constructorimpl(1);
        Pair pair2 = TuplesKt.to(AudioStream.m5394boximpl(1), "volume_system");
        AudioStream.m5395constructorimpl(2);
        Pair pair3 = TuplesKt.to(AudioStream.m5394boximpl(2), "volume_ring");
        AudioStream.m5395constructorimpl(3);
        Pair pair4 = TuplesKt.to(AudioStream.m5394boximpl(3), "volume_music");
        AudioStream.m5395constructorimpl(4);
        Pair pair5 = TuplesKt.to(AudioStream.m5394boximpl(4), "volume_alarm");
        AudioStream.m5395constructorimpl(5);
        Pair pair6 = TuplesKt.to(AudioStream.m5394boximpl(5), "volume_notification");
        AudioStream.m5395constructorimpl(6);
        Pair pair7 = TuplesKt.to(AudioStream.m5394boximpl(6), "volume_bluetooth_sco");
        AudioStream.m5395constructorimpl(10);
        Pair pair8 = TuplesKt.to(AudioStream.m5394boximpl(10), "volume_a11y");
        AudioStream.m5395constructorimpl(11);
        this.streamSettingNames = MapsKt__MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, TuplesKt.to(AudioStream.m5394boximpl(11), "volume_assistant"));
        this.volumeControllerEvents = producingVolumeController.getEvents();
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.onStart(FlowKt.callbackFlow(new AudioRepositoryImpl$mode$1(this, null)), new AudioRepositoryImpl$mode$2(this, null)), coroutineContext);
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.mode = FlowKt.stateIn(flowFlowOn, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Integer.valueOf(audioManager.getMode()));
        Flow flowFilterIsInstance = FlowKt.filterIsInstance(audioManagerEventsReceiver.getEvents(), Reflection.getOrCreateKotlinClass(AudioManagerEvent.InternalRingerModeChanged.class));
        AudioRepositoryImpl$special$$inlined$map$1 audioRepositoryImpl$special$$inlined$map$1 = new AudioRepositoryImpl$special$$inlined$map$1(0);
        audioRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFilterIsInstance;
        audioRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFlowOn2 = FlowKt.flowOn(FlowKt.onStart(audioRepositoryImpl$special$$inlined$map$1, new AudioRepositoryImpl$ringerMode$2(this, null)), coroutineContext);
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        int ringerModeInternal = audioManager.getRingerModeInternal();
        RingerMode.m5400constructorimpl(ringerModeInternal);
        this.ringerMode = FlowKt.stateIn(flowFlowOn2, coroutineScope, sharingStartedWhileSubscribed$default, RingerMode.m5399boximpl(ringerModeInternal));
        try {
            audioManager.setVolumeController(producingVolumeController);
        } catch (SecurityException e) {
            Log.wtf("AudioManager", "Unable to set the volume controller", e);
        }
    }

    /* renamed from: access$getCurrentAudioStream-tLTdkI8, reason: not valid java name */
    public static final AudioStreamModel m5383access$getCurrentAudioStreamtLTdkI8(AudioRepositoryImpl audioRepositoryImpl, int i) {
        int streamMinVolume;
        audioRepositoryImpl.getClass();
        try {
            streamMinVolume = audioRepositoryImpl.audioManager.getStreamMinVolume(i);
        } catch (IllegalArgumentException unused) {
            streamMinVolume = audioRepositoryImpl.audioManager.getStreamMinVolume(0);
        }
        return new AudioStreamModel(i, audioRepositoryImpl.audioManager.getStreamVolume(i), streamMinVolume, audioRepositoryImpl.audioManager.getStreamMaxVolume(i), audioRepositoryImpl.audioManager.isStreamMutableByUi(i), audioRepositoryImpl.audioManager.isStreamAffectedByRingerMode(i), audioRepositoryImpl.audioManager.isStreamMute(i));
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    public void dispatchMediaKeyEvent(KeyEvent keyEvent) {
        this.audioManager.dispatchMediaKeyEvent(keyEvent);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    /* renamed from: getAudioStream-tLTdkI8 */
    public Flow mo5378getAudioStreamtLTdkI8(int i) {
        SharedFlow events = this.audioManagerEventsReceiver.getEvents();
        AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$1 audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$1 = new AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$1();
        audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$1.$this_unsafeTransform$inlined = events;
        audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$1.$audioStream$inlined = i;
        VarHandle.storeStoreFence();
        String str = this.streamSettingNames.get(AudioStream.m5394boximpl(i));
        Uri uriFor = str != null ? Settings.System.getUriFor(str) : null;
        Flow flowEmptyFlow = uriFor == null ? FlowKt.emptyFlow() : FlowKt.callbackFlow(new AudioRepositoryImpl$volumeSettingChanges$1(this, uriFor, null));
        Flow volumeControllerEvents = getVolumeControllerEvents();
        AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$2 audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$2 = new AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$2();
        audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$2.$this_unsafeTransform$inlined = volumeControllerEvents;
        VarHandle.storeStoreFence();
        Flow flowConflate = FlowKt.conflate(FlowKt.merge(audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$1, flowEmptyFlow, audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$2));
        AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1 audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1 = new AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1();
        audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1.$this_unsafeTransform$inlined = flowConflate;
        audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1.this$0 = this;
        audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1.$audioStream$inlined = i;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.onStart(audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1, new AudioRepositoryImpl$getAudioStream$4(this, i, null))), new AudioRepositoryImpl$getAudioStream$5(this, i, null)), this.backgroundCoroutineContext);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    public Object getBluetoothAudioDeviceCategory(String str, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundCoroutineContext, new AnonymousClass2(str, null), continuation);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    public StateFlow getCommunicationDevice() {
        Flow flowFilterNotNull = FlowKt.filterNotNull(FlowKt.callbackFlow(new AudioRepositoryImpl$communicationDevice$1(this, null)));
        AudioRepositoryImpl$special$$inlined$map$1 audioRepositoryImpl$special$$inlined$map$1 = new AudioRepositoryImpl$special$$inlined$map$1(1);
        audioRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFilterNotNull;
        audioRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(audioRepositoryImpl$special$$inlined$map$1, new AudioRepositoryImpl$communicationDevice$3(this, null)), this.backgroundCoroutineContext), this.coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), this.audioManager.getCommunicationDevice());
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    /* renamed from: getLastAudibleVolume-VrMivd8 */
    public Object mo5379getLastAudibleVolumeVrMivd8(int i, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundCoroutineContext, new AudioRepositoryImpl$getLastAudibleVolume$2(this, i, null), continuation);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    public StateFlow getMode() {
        return this.mode;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    public StateFlow getRingerMode() {
        return this.ringerMode;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    public Flow getVolumeControllerEvents() {
        return this.volumeControllerEvents;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    public Object notifyVolumeControllerVisible(boolean z, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundCoroutineContext, new C11732(z, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    /* renamed from: setMuted-ZdW0WiI */
    public Object mo5380setMutedZdW0WiI(int i, boolean z, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundCoroutineContext, new AudioRepositoryImpl$setMuted$2(z, this, i, null), continuation);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    /* renamed from: setRingerModeInternal-2JRsiQU */
    public Object mo5381setRingerModeInternal2JRsiQU(int i, int i2, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundCoroutineContext, new AudioRepositoryImpl$setRingerModeInternal$2(this, i2, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    /* renamed from: setVolume-ZdW0WiI */
    public Object mo5382setVolumeZdW0WiI(int i, int i2, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundCoroutineContext, new AudioRepositoryImpl$setVolume$2(this, i, i2, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
