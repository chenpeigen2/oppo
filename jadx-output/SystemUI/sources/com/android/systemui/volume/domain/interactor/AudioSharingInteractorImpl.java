package com.android.systemui.volume.domain.interactor;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.volume.data.repository.AudioSharingRepository;
import com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AudioSharingInteractorImpl implements AudioSharingInteractor {
    private static final Companion Companion = new Companion();
    private final AudioSharingRepository audioSharingRepository;
    private final AudioVolumeInteractor audioVolumeInteractor;
    private final CoroutineContext backgroundCoroutineContext;
    private final CoroutineScope coroutineScope;
    private final Flow isInAudioSharing;
    private final Flow volume;
    public final int volumeMax = 255;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl$audioSharingVolumeBarAvailable$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$context, continuation);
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
            if (!BluetoothUtils.isAudioSharingSupported() && ((contentResolver = this.$context.getContentResolver()) == null || Settings.Global.getInt(contentResolver, "bluetooth_le_audio_sharing_ui_preview_enabled", 0) != 1 || !BluetoothUtils.isAudioSharingSupported())) {
                z = false;
            }
            return Boxing.boxBoolean(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl$handlePrimaryGroupChange$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl$handlePrimaryGroupChange$1$2, reason: invalid class name */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ AudioSharingInteractorImpl this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object objAccess$setMusicStreamVolume = AudioSharingInteractorImpl.access$setMusicStreamVolume(this.this$0, ((Number) obj).intValue(), continuation);
                return objAccess$setMusicStreamVolume == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAccess$setMusicStreamVolume : Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingInteractorImpl.this.new AnonymousClass1(continuation);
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
                StateFlow primaryGroupId = AudioSharingInteractorImpl.this.audioSharingRepository.getPrimaryGroupId();
                AudioSharingInteractorImpl audioSharingInteractorImpl = AudioSharingInteractorImpl.this;
                AudioSharingInteractorImpl$handlePrimaryGroupChange$1$invokeSuspend$$inlined$map$1 audioSharingInteractorImpl$handlePrimaryGroupChange$1$invokeSuspend$$inlined$map$1 = new AudioSharingInteractorImpl$handlePrimaryGroupChange$1$invokeSuspend$$inlined$map$1();
                audioSharingInteractorImpl$handlePrimaryGroupChange$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = primaryGroupId;
                audioSharingInteractorImpl$handlePrimaryGroupChange$1$invokeSuspend$$inlined$map$1.this$0 = audioSharingInteractorImpl;
                VarHandle.storeStoreFence();
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(audioSharingInteractorImpl$handlePrimaryGroupChange$1$invokeSuspend$$inlined$map$1));
                AudioSharingInteractorImpl audioSharingInteractorImpl2 = AudioSharingInteractorImpl.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = audioSharingInteractorImpl2;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowDistinctUntilChanged.collect(anonymousClass2, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl$setStreamVolume$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17691 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $level;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17691(int i, Continuation continuation) {
            super(2, continuation);
            this.$level = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingInteractorImpl.this.new C17691(this.$level, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17691) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AudioSharingRepository audioSharingRepository = AudioSharingInteractorImpl.this.audioSharingRepository;
                int i2 = this.$level;
                this.label = 1;
                if (audioSharingRepository.setSecondaryVolume(i2, this) == coroutine_suspended) {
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

    public AudioSharingInteractorImpl(CoroutineScope coroutineScope, CoroutineContext coroutineContext, AudioVolumeInteractor audioVolumeInteractor, AudioSharingRepository audioSharingRepository) {
        this.coroutineScope = coroutineScope;
        this.backgroundCoroutineContext = coroutineContext;
        this.audioVolumeInteractor = audioVolumeInteractor;
        this.audioSharingRepository = audioSharingRepository;
        this.isInAudioSharing = audioSharingRepository.getInAudioSharing();
        this.volume = FlowKt.distinctUntilChanged(FlowKt.combine(audioSharingRepository.getSecondaryGroupId(), audioSharingRepository.getVolumeMap(), new AudioSharingInteractorImpl$volume$1(3, null)));
    }

    public static final Object access$setMusicStreamVolume(AudioSharingInteractorImpl audioSharingInteractorImpl, int i, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(audioSharingInteractorImpl.backgroundCoroutineContext, new AudioSharingInteractorImpl$setMusicStreamVolume$2(audioSharingInteractorImpl, i, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.volume.domain.interactor.AudioSharingInteractor
    public Object audioSharingVolumeBarAvailable(Context context, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundCoroutineContext, new AnonymousClass2(context, null), continuation);
    }

    @Override // com.android.systemui.volume.domain.interactor.AudioSharingInteractor
    public Flow getPrimaryDevice() {
        return this.audioSharingRepository.getPrimaryDevice();
    }

    @Override // com.android.systemui.volume.domain.interactor.AudioSharingInteractor
    public Flow getSecondaryDevice() {
        return this.audioSharingRepository.mo5384getSecondaryDevice();
    }

    @Override // com.android.systemui.volume.domain.interactor.AudioSharingInteractor
    public Flow getVolume() {
        return this.volume;
    }

    @Override // com.android.systemui.volume.domain.interactor.AudioSharingInteractor
    public int getVolumeMax() {
        return this.volumeMax;
    }

    @Override // com.android.systemui.volume.domain.interactor.AudioSharingInteractor
    public int getVolumeMin() {
        return 0;
    }

    public final void handlePrimaryGroupChange() {
        BuildersKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(null), 3);
    }

    @Override // com.android.systemui.volume.domain.interactor.AudioSharingInteractor
    public Flow isInAudioSharing() {
        return this.isInAudioSharing;
    }

    @Override // com.android.systemui.volume.domain.interactor.AudioSharingInteractor
    public void setStreamVolume(int i) {
        BuildersKt.launch$default(this.coroutineScope, null, null, new C17691(i, null), 3);
    }
}
