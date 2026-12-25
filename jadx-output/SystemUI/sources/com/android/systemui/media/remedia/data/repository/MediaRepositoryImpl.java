package com.android.systemui.media.remedia.data.repository;

import android.content.Context;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.internal.annotations.GuardedBy;
import com.android.internal.logging.InstanceId;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.data.model.MediaSortKeyModel;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.util.MediaControllerFactory;
import com.android.systemui.media.remedia.data.model.MediaControllerDataModel;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import com.android.systemui.media.remedia.data.model.UpdateArtInfoModel;
import com.android.systemui.statusbar.notification.collection.provider.VisualStabilityProvider;
import com.android.systemui.util.Utils;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaRepositoryImpl extends MediaPipelineRepository implements MediaRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaRepository";
    private final MutableState _allowMediaOnLockscreen$delegate;
    private final Map<InstanceId, MediaControllerDataModel> activeControllerModels;
    private final Context applicationContext;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final MutableIntState currentCarouselIndex$delegate;
    private final SnapshotStateList currentMedia;
    private final MutableState isGutsVisible$delegate;
    private final MutableState isSwipedAway$delegate;
    private final MutableState isUserInitiatedRemovalQueued$delegate;
    private final SnapshotStateList keysNeedRemoval;
    private final MediaControllerFactory mediaControllerFactory;
    private final Mutex mediaMutex;
    private final Map<InstanceId, Job> positionPollers;
    private final SecureSettings secureSettings;
    private final MutableState shouldScrollToFirst$delegate;

    @GuardedBy({"mediaMutex"})
    private TreeMap<MediaSortKeyModel, MediaDataModel> sortedMedia;
    private final SystemClock systemClock;
    private final Flow visualStabilityListenerFlow;
    private final VisualStabilityProvider visualStabilityProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$1$1, reason: invalid class name and collision with other inner class name */
        public final class C03211 implements FlowCollector {
            public /* synthetic */ MediaRepositoryImpl this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.this$0.set_allowMediaOnLockscreen(((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaRepositoryImpl.this.new AnonymousClass1(continuation);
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
                StateFlow allowMediaPlayerOnLockscreen = MediaRepositoryImpl.this.getAllowMediaPlayerOnLockscreen();
                MediaRepositoryImpl mediaRepositoryImpl = MediaRepositoryImpl.this;
                C03211 c03211 = new C03211();
                c03211.this$0 = mediaRepositoryImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (allowMediaPlayerOnLockscreen.collect(c03211, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$checkPlaybackPosition$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14591 extends SuspendLambda implements Function2 {
        final /* synthetic */ InstanceId $instanceId;
        final /* synthetic */ PlaybackState $playbackState;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14591(InstanceId instanceId, PlaybackState playbackState, Continuation continuation) {
            super(2, continuation);
            this.$instanceId = instanceId;
            this.$playbackState = playbackState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaRepositoryImpl.this.new C14591(this.$instanceId, this.$playbackState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14591) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            MediaRepositoryImpl mediaRepositoryImpl;
            InstanceId instanceId;
            PlaybackState playbackState;
            Object next;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = MediaRepositoryImpl.this.mediaMutex;
                MediaRepositoryImpl mediaRepositoryImpl2 = MediaRepositoryImpl.this;
                InstanceId instanceId2 = this.$instanceId;
                PlaybackState playbackState2 = this.$playbackState;
                this.L$0 = mutex2;
                this.L$1 = mediaRepositoryImpl2;
                this.L$2 = instanceId2;
                this.L$3 = playbackState2;
                this.I$0 = 0;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                mediaRepositoryImpl = mediaRepositoryImpl2;
                instanceId = instanceId2;
                playbackState = playbackState2;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                playbackState = (PlaybackState) this.L$3;
                instanceId = (InstanceId) this.L$2;
                mediaRepositoryImpl = (MediaRepositoryImpl) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                Iterator<E> it = mediaRepositoryImpl.getCurrentMedia().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(((MediaDataModel) next).getInstanceId(), instanceId)) {
                        break;
                    }
                }
                MediaDataModel mediaDataModel = (MediaDataModel) next;
                if (mediaDataModel != null) {
                    Long lBoxLong = playbackState != null ? Boxing.boxLong(MediaRepositoryImpl.access$computeActualPosition(mediaRepositoryImpl, playbackState, mediaDataModel.getDurationMs())) : null;
                    MediaRepositoryImpl$checkPlaybackPosition$1$$ExternalSyntheticLambda0 mediaRepositoryImpl$checkPlaybackPosition$1$$ExternalSyntheticLambda0 = new MediaRepositoryImpl$checkPlaybackPosition$1$$ExternalSyntheticLambda0();
                    mediaRepositoryImpl$checkPlaybackPosition$1$$ExternalSyntheticLambda0.f$0 = lBoxLong;
                    mediaRepositoryImpl$checkPlaybackPosition$1$$ExternalSyntheticLambda0.f$1 = mediaDataModel;
                    VarHandle.storeStoreFence();
                    mediaRepositoryImpl.updateMediaModelInStateLocked(mediaDataModel, mediaRepositoryImpl$checkPlaybackPosition$1$$ExternalSyntheticLambda0);
                }
                mutex.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$clearCurrentUserMedia$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14601 extends SuspendLambda implements Function2 {
        final /* synthetic */ LinkedHashMap<InstanceId, MediaData> $userEntries;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14601(LinkedHashMap linkedHashMap, Continuation continuation) {
            super(2, continuation);
            this.$userEntries = linkedHashMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaRepositoryImpl.this.new C14601(this.$userEntries, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14601) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LinkedHashMap<InstanceId, MediaData> linkedHashMap;
            Mutex mutex;
            MediaRepositoryImpl mediaRepositoryImpl;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = MediaRepositoryImpl.this.mediaMutex;
                linkedHashMap = this.$userEntries;
                MediaRepositoryImpl mediaRepositoryImpl2 = MediaRepositoryImpl.this;
                this.L$0 = mutex2;
                this.L$1 = linkedHashMap;
                this.L$2 = mediaRepositoryImpl2;
                this.I$0 = 0;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                mediaRepositoryImpl = mediaRepositoryImpl2;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mediaRepositoryImpl = (MediaRepositoryImpl) this.L$2;
                linkedHashMap = (LinkedHashMap) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                Iterator<Map.Entry<InstanceId, MediaData>> it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    MediaRepositoryImpl.access$removeFromSortedMediaLocked(mediaRepositoryImpl, it.next().getValue());
                }
                mutex.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$getIconAndBackground$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14611 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C14611(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaRepositoryImpl.this.getIconAndBackground(null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$reorderMedia$1, reason: invalid class name and case insensitive filesystem */
    final class C14621 extends SuspendLambda implements Function2 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        public C14621(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaRepositoryImpl.this.new C14621(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14621) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            MediaRepositoryImpl mediaRepositoryImpl;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = MediaRepositoryImpl.this.mediaMutex;
                MediaRepositoryImpl mediaRepositoryImpl2 = MediaRepositoryImpl.this;
                this.L$0 = mutex2;
                this.L$1 = mediaRepositoryImpl2;
                this.I$0 = 0;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                mediaRepositoryImpl = mediaRepositoryImpl2;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mediaRepositoryImpl = (MediaRepositoryImpl) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                mediaRepositoryImpl.getCurrentMedia().clear();
                mediaRepositoryImpl.getCurrentMedia().addAll(CollectionsKt___CollectionsKt.toList(mediaRepositoryImpl.sortedMedia.values()));
                mutex.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$updatePollingState$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14631 extends SuspendLambda implements Function2 {
        final /* synthetic */ InstanceId $instanceId;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14631(InstanceId instanceId, Continuation continuation) {
            super(2, continuation);
            this.$instanceId = instanceId;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C14631 c14631 = MediaRepositoryImpl.this.new C14631(this.$instanceId, continuation);
            c14631.L$0 = obj;
            return c14631;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14631) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            ResultKt.throwOnFailure(obj);
            do {
                boolean zIsActive = CoroutineScopeKt.isActive(coroutineScope);
                MediaRepositoryImpl mediaRepositoryImpl = MediaRepositoryImpl.this;
                if (!zIsActive) {
                    mediaRepositoryImpl.positionPollers.remove(this.$instanceId);
                    return Unit.INSTANCE;
                }
                MediaControllerDataModel mediaControllerDataModel = (MediaControllerDataModel) mediaRepositoryImpl.activeControllerModels.get(this.$instanceId);
                MediaController controller = mediaControllerDataModel != null ? mediaControllerDataModel.getController() : null;
                PlaybackState playbackState = controller != null ? controller.getPlaybackState() : null;
                MediaRepositoryImpl.this.checkPlaybackPosition(this.$instanceId, playbackState);
                this.L$0 = coroutineScope;
                this.L$1 = SpillingKt.nullOutSpilledVariable(controller);
                this.L$2 = SpillingKt.nullOutSpilledVariable(playbackState);
                this.label = 1;
            } while (DelayKt.delay(500L, this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    public MediaRepositoryImpl(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, VisualStabilityProvider visualStabilityProvider, SystemClock systemClock, SecureSettings secureSettings, MediaControllerFactory mediaControllerFactory) {
        super(context, coroutineScope, coroutineDispatcher, secureSettings);
        this.applicationContext = context;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.visualStabilityProvider = visualStabilityProvider;
        this.systemClock = systemClock;
        this.secureSettings = secureSettings;
        this.mediaControllerFactory = mediaControllerFactory;
        this.currentMedia = SnapshotStateKt.mutableStateListOf();
        this.currentCarouselIndex$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
        Boolean bool = Boolean.FALSE;
        this.shouldScrollToFirst$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isGutsVisible$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.keysNeedRemoval = SnapshotStateKt.mutableStateListOf();
        this.isSwipedAway$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isUserInitiatedRemovalQueued$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.sortedMedia = new TreeMap<>(getComparator());
        this.activeControllerModels = new LinkedHashMap();
        this.positionPollers = new LinkedHashMap();
        this.mediaMutex = MutexKt.Mutex(false);
        this._allowMediaOnLockscreen$delegate = SnapshotStateKt.mutableStateOf(getAllowMediaPlayerOnLockscreen().getValue(), SnapshotStateKt.structuralEqualityPolicy());
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
        this.visualStabilityListenerFlow = FlowKt.callbackFlow(new MediaRepositoryImpl$visualStabilityListenerFlow$1(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$addToSortedMediaLocked(final com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl r28, com.android.systemui.media.controls.shared.model.MediaData r29, com.android.systemui.media.remedia.data.model.UpdateArtInfoModel r30, kotlin.coroutines.jvm.internal.ContinuationImpl r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 805
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl.access$addToSortedMediaLocked(com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl, com.android.systemui.media.controls.shared.model.MediaData, com.android.systemui.media.remedia.data.model.UpdateArtInfoModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final boolean access$canShowSeekbar(MediaRepositoryImpl mediaRepositoryImpl, PlaybackState playbackState, MediaMetadata mediaMetadata) {
        mediaRepositoryImpl.getClass();
        return (mediaMetadata != null ? mediaMetadata.getLong("android.media.metadata.DURATION") : 0L) > 0 && (playbackState != null ? playbackState.getState() : 0) != 0;
    }

    public static final long access$computeActualPosition(MediaRepositoryImpl mediaRepositoryImpl, PlaybackState playbackState, long j) {
        long position = playbackState.getPosition();
        if (NotificationMediaManager.isPlayingState(playbackState.getState())) {
            ((SystemClockImpl) mediaRepositoryImpl.systemClock).getClass();
            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
            if (playbackState.getLastPositionUpdateTime() > 0) {
                long position2 = playbackState.getPosition() + ((long) (playbackState.getPlaybackSpeed() * (jElapsedRealtime - playbackState.getLastPositionUpdateTime())));
                if (0 <= j && j < position2) {
                    return j;
                }
                if (position2 < 0) {
                    return 0L;
                }
                return position2;
            }
        }
        return position;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a9, code lost:
    
        if (r13 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$getScheme(com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl r9, android.graphics.drawable.Icon r10, java.lang.String r11, int r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl.access$getScheme(com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl, android.graphics.drawable.Icon, java.lang.String, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final boolean access$isSeekAvailable(MediaRepositoryImpl mediaRepositoryImpl, PlaybackState playbackState) {
        mediaRepositoryImpl.getClass();
        return ((playbackState != null ? playbackState.getState() : 0) == 0 || ((playbackState != null ? playbackState.getActions() : 0L) & 256) == 0) ? false : true;
    }

    public static final void access$removeFromSortedMediaLocked(MediaRepositoryImpl mediaRepositoryImpl, MediaData mediaData) {
        SnapshotStateList currentMedia = mediaRepositoryImpl.getCurrentMedia();
        MediaRepositoryImpl$removeFromSortedMediaLocked$1 mediaRepositoryImpl$removeFromSortedMediaLocked$1 = new MediaRepositoryImpl$removeFromSortedMediaLocked$1();
        mediaRepositoryImpl$removeFromSortedMediaLocked$1.$data = mediaData;
        VarHandle.storeStoreFence();
        currentMedia.removeIf(mediaRepositoryImpl$removeFromSortedMediaLocked$1);
        TreeMap<MediaSortKeyModel, MediaDataModel> treeMap = new TreeMap<>(mediaRepositoryImpl.getComparator());
        TreeMap<MediaSortKeyModel, MediaDataModel> treeMap2 = mediaRepositoryImpl.sortedMedia;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<MediaSortKeyModel, MediaDataModel> entry : treeMap2.entrySet()) {
            if (!Intrinsics.areEqual(entry.getValue().getInstanceId(), mediaData.getInstanceId())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        treeMap.putAll(linkedHashMap);
        mediaRepositoryImpl.sortedMedia = treeMap;
        mediaRepositoryImpl.clearControllerStateLocked(mediaData.getInstanceId());
    }

    public static final boolean access$useMediaResumption(MediaRepositoryImpl mediaRepositoryImpl, Context context) {
        mediaRepositoryImpl.getClass();
        return Utils.useQsMediaPlayer(context) && mediaRepositoryImpl.secureSettings.getInt("qs_media_resumption", 1) > 0;
    }

    private final boolean get_allowMediaOnLockscreen() {
        return ((Boolean) this._allowMediaOnLockscreen$delegate.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void set_allowMediaOnLockscreen(boolean z) {
        this._allowMediaOnLockscreen$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.media.remedia.data.repository.MediaPipelineRepository
    public UpdateArtInfoModel addCurrentUserMediaEntry(MediaData mediaData) {
        UpdateArtInfoModel updateArtInfoModelAddCurrentUserMediaEntry = super.addCurrentUserMediaEntry(mediaData);
        BuildersKt.launch$default(this.applicationScope, null, null, new MediaRepositoryImpl$addCurrentUserMediaEntry$1$1(this, mediaData, updateArtInfoModelAddCurrentUserMediaEntry, null), 3);
        return updateArtInfoModelAddCurrentUserMediaEntry;
    }

    public final void checkPlaybackPosition(InstanceId instanceId, PlaybackState playbackState) {
        BuildersKt.launch$default(this.applicationScope, null, null, new C14591(instanceId, playbackState, null), 3);
    }

    public final void clearControllerStateLocked(InstanceId instanceId) {
        Job job = this.positionPollers.get(instanceId);
        Object obj = null;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.positionPollers.remove(instanceId);
        MediaControllerDataModel mediaControllerDataModel = this.activeControllerModels.get(instanceId);
        if (mediaControllerDataModel != null) {
            mediaControllerDataModel.getController().unregisterCallback(mediaControllerDataModel.getCallback());
        }
        this.activeControllerModels.remove(instanceId);
        Iterator<E> it = getCurrentMedia().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((MediaDataModel) next).getInstanceId(), instanceId)) {
                obj = next;
                break;
            }
        }
        MediaDataModel mediaDataModel = (MediaDataModel) obj;
        if (mediaDataModel != null) {
            updateMediaModelInStateLocked(mediaDataModel, new MediaRepositoryImpl$$ExternalSyntheticLambda0());
        }
    }

    @Override // com.android.systemui.media.remedia.data.repository.MediaPipelineRepository
    public final void clearCurrentUserMedia() {
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) getMutableUserEntries().getValue());
        getMutableUserEntries().setValue(new LinkedHashMap());
        BuildersKt.launch$default(this.applicationScope, null, null, new C14601(linkedHashMap, null), 3);
    }

    @Override // com.android.systemui.media.remedia.data.repository.MediaRepository
    public boolean getAllowMediaOnLockscreen() {
        return get_allowMediaOnLockscreen();
    }

    public final CoroutineDispatcher getBackgroundDispatcher() {
        return this.backgroundDispatcher;
    }

    @Override // com.android.systemui.media.remedia.data.repository.MediaRepository
    public int getCurrentCarouselIndex() {
        return ((SnapshotMutableIntStateImpl) this.currentCarouselIndex$delegate).getIntValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getIconAndBackground(com.android.systemui.media.controls.shared.model.MediaData r8, com.android.systemui.media.remedia.data.model.MediaDataModel r9, com.android.systemui.media.remedia.data.model.UpdateArtInfoModel r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl.C14611
            if (r0 == 0) goto L13
            r0 = r11
            com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$getIconAndBackground$1 r0 = (com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl.C14611) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$getIconAndBackground$1 r0 = new com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$getIconAndBackground$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 12
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L43
            if (r2 != r5) goto L3d
            java.lang.Object r8 = r0.L$3
            com.android.systemui.media.controls.shared.model.MediaData r8 = (com.android.systemui.media.controls.shared.model.MediaData) r8
            java.lang.Object r9 = r0.L$2
            r10 = r9
            com.android.systemui.media.remedia.data.model.UpdateArtInfoModel r10 = (com.android.systemui.media.remedia.data.model.UpdateArtInfoModel) r10
            java.lang.Object r9 = r0.L$1
            com.android.systemui.media.remedia.data.model.MediaDataModel r9 = (com.android.systemui.media.remedia.data.model.MediaDataModel) r9
            java.lang.Object r0 = r0.L$0
            com.android.systemui.media.controls.shared.model.MediaData r0 = (com.android.systemui.media.controls.shared.model.MediaData) r0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L98
        L3d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r4
        L43:
            kotlin.ResultKt.throwOnFailure(r11)
            if (r9 == 0) goto L53
            if (r10 == 0) goto L53
            boolean r11 = r10.isAppIconUpdated
            if (r11 != 0) goto L53
            com.android.systemui.common.shared.model.Icon r11 = r9.getAppIcon()
            goto L9a
        L53:
            android.graphics.drawable.Icon r11 = r8.getAppIcon()
            if (r11 == 0) goto L71
            android.content.Context r2 = r7.applicationContext
            android.graphics.drawable.Drawable r11 = r11.loadDrawable(r2)
            if (r11 == 0) goto L71
            com.android.systemui.common.shared.model.Icon$Loaded r0 = new com.android.systemui.common.shared.model.Icon$Loaded
            com.android.systemui.common.shared.model.ContentDescription$Loaded r1 = new com.android.systemui.common.shared.model.ContentDescription$Loaded
            java.lang.String r2 = r8.getApp()
            r1.<init>(r2)
            r0.<init>(r11, r1, r4, r3)
            r11 = r0
            goto L9a
        L71:
            java.lang.String r11 = r8.getPackageName()
            int r2 = r8.getUserId()
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r6
            r0.L$1 = r9
            r0.L$2 = r10
            r0.L$3 = r8
            r6 = 0
            r0.I$0 = r6
            r0.label = r5
            kotlinx.coroutines.CoroutineDispatcher r5 = r7.backgroundDispatcher
            com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$getAltIcon$2 r6 = new com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$getAltIcon$2
            r6.<init>(r7, r11, r2, r4)
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r0)
            if (r11 != r1) goto L98
            return r1
        L98:
            com.android.systemui.common.shared.model.Icon r11 = (com.android.systemui.common.shared.model.Icon) r11
        L9a:
            if (r9 == 0) goto La7
            if (r10 == 0) goto La7
            boolean r10 = r10.isBackgroundUpdated
            if (r10 != 0) goto La7
            com.android.systemui.common.shared.model.Icon r7 = r9.getBackground()
            goto Lbc
        La7:
            android.graphics.drawable.Icon r8 = r8.getArtwork()
            if (r8 == 0) goto Lbb
            android.content.Context r7 = r7.applicationContext
            android.graphics.drawable.Drawable r7 = r8.loadDrawable(r7)
            if (r7 == 0) goto Lbb
            com.android.systemui.common.shared.model.Icon$Loaded r8 = new com.android.systemui.common.shared.model.Icon$Loaded
            r8.<init>(r7, r4, r4, r3)
            r4 = r8
        Lbb:
            r7 = r4
        Lbc:
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r11, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl.getIconAndBackground(com.android.systemui.media.controls.shared.model.MediaData, com.android.systemui.media.remedia.data.model.MediaDataModel, com.android.systemui.media.remedia.data.model.UpdateArtInfoModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.media.remedia.data.repository.MediaRepository
    public boolean getShouldScrollToFirst() {
        return ((Boolean) this.shouldScrollToFirst$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.media.remedia.data.repository.MediaRepository
    public Flow getVisualStabilityListenerFlow() {
        return this.visualStabilityListenerFlow;
    }

    public final boolean isGutsVisible() {
        return ((Boolean) this.isGutsVisible$delegate.getValue()).booleanValue();
    }

    public final boolean isSwipedAway() {
        return ((Boolean) this.isSwipedAway$delegate.getValue()).booleanValue();
    }

    public final boolean isUserInitiatedRemovalQueued() {
        return ((Boolean) this.isUserInitiatedRemovalQueued$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.media.remedia.data.repository.MediaPipelineRepository
    public MediaData removeCurrentUserMediaEntry(InstanceId instanceId) {
        MediaData mediaDataRemoveCurrentUserMediaEntry = super.removeCurrentUserMediaEntry(instanceId);
        if (mediaDataRemoveCurrentUserMediaEntry == null) {
            return null;
        }
        BuildersKt.launch$default(this.applicationScope, null, null, new MediaRepositoryImpl$removeCurrentUserMediaEntry$1$1(mediaDataRemoveCurrentUserMediaEntry, this, null), 3);
        return mediaDataRemoveCurrentUserMediaEntry;
    }

    public final void reorderMedia() {
        BuildersKt.launch$default(this.applicationScope, null, null, new C14621(null), 3);
        setCurrentCarouselIndex(0);
        setGutsVisible(false);
        setUserInitiatedRemovalQueued(false);
    }

    @Override // com.android.systemui.media.remedia.data.repository.MediaRepository
    public void seek(InstanceId instanceId, long j) {
        MediaController controller;
        MediaControllerDataModel mediaControllerDataModel = this.activeControllerModels.get(instanceId);
        if (mediaControllerDataModel == null || (controller = mediaControllerDataModel.getController()) == null) {
            return;
        }
        controller.getTransportControls().seekTo(j);
        BuildersKt.launch$default(this.applicationScope, null, null, new MediaRepositoryImpl$seek$1$1(this, instanceId, j, null), 3);
    }

    public void setCurrentCarouselIndex(int i) {
        ((SnapshotMutableIntStateImpl) this.currentCarouselIndex$delegate).setIntValue(i);
    }

    public void setGutsVisible(boolean z) {
        this.isGutsVisible$delegate.setValue(Boolean.valueOf(z));
    }

    public void setShouldScrollToFirst(boolean z) {
        this.shouldScrollToFirst$delegate.setValue(Boolean.valueOf(z));
    }

    public void setSwipedAway(boolean z) {
        this.isSwipedAway$delegate.setValue(Boolean.valueOf(z));
    }

    public void setUserInitiatedRemovalQueued(boolean z) {
        this.isUserInitiatedRemovalQueued$delegate.setValue(Boolean.valueOf(z));
    }

    public final void updateMediaModelInStateLocked(MediaDataModel mediaDataModel, Function1 function1) {
        Object next;
        MediaDataModel mediaDataModel2 = (MediaDataModel) function1.invoke(mediaDataModel);
        int iIndexOf = getCurrentMedia().indexOf(mediaDataModel);
        if (iIndexOf == -1) {
            MotionLayout$$ExternalSyntheticOutline0.m("Could not find model to update ", mediaDataModel.getAppName(), TAG);
            return;
        }
        if (mediaDataModel.equals(mediaDataModel2)) {
            return;
        }
        Iterator<T> it = this.sortedMedia.keySet().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((MediaSortKeyModel) next).getInstanceId(), mediaDataModel2.getInstanceId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        MediaSortKeyModel mediaSortKeyModel = (MediaSortKeyModel) next;
        if (mediaSortKeyModel != null) {
            TreeMap<MediaSortKeyModel, MediaDataModel> treeMap = new TreeMap<>(getComparator());
            TreeMap<MediaSortKeyModel, MediaDataModel> treeMap2 = this.sortedMedia;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<MediaSortKeyModel, MediaDataModel> entry : treeMap2.entrySet()) {
                if (!Intrinsics.areEqual(entry.getValue().getInstanceId(), mediaDataModel2.getInstanceId())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            treeMap.putAll(linkedHashMap);
            treeMap.put(mediaSortKeyModel, mediaDataModel2);
            this.sortedMedia = treeMap;
        }
        getCurrentMedia().set(iIndexOf, mediaDataModel2);
    }

    public final void updatePollingState(InstanceId instanceId, PlaybackState playbackState, boolean z) {
        MediaController controller;
        MediaControllerDataModel mediaControllerDataModel = this.activeControllerModels.get(instanceId);
        if (mediaControllerDataModel == null || (controller = mediaControllerDataModel.getController()) == null) {
            return;
        }
        if (!NotificationMediaManager.isPlayingState(playbackState.getState())) {
            if (z) {
                Job job = this.positionPollers.get(instanceId);
                if (job != null) {
                    Job.Key key = Job.Key;
                    job.cancel(null);
                }
                this.positionPollers.remove(instanceId);
                checkPlaybackPosition(instanceId, controller.getPlaybackState());
                return;
            }
            return;
        }
        Job job2 = this.positionPollers.get(instanceId);
        if (job2 == null || !job2.isActive()) {
            Job job3 = this.positionPollers.get(instanceId);
            if (job3 != null) {
                Job.Key key2 = Job.Key;
                job3.cancel(null);
            }
            this.positionPollers.put(instanceId, BuildersKt.launch$default(this.applicationScope, this.backgroundDispatcher, null, new C14631(instanceId, null), 2));
        }
    }

    @Override // com.android.systemui.media.remedia.data.repository.MediaRepository
    public SnapshotStateList getCurrentMedia() {
        return this.currentMedia;
    }

    @Override // com.android.systemui.media.remedia.data.repository.MediaRepository
    public SnapshotStateList getKeysNeedRemoval() {
        return this.keysNeedRemoval;
    }

    @Override // com.android.systemui.media.remedia.data.repository.MediaPipelineRepository
    public boolean removeCurrentUserMediaEntry(InstanceId instanceId, MediaData mediaData) {
        boolean zRemoveCurrentUserMediaEntry = super.removeCurrentUserMediaEntry(instanceId, mediaData);
        if (zRemoveCurrentUserMediaEntry) {
            BuildersKt.launch$default(this.applicationScope, null, null, new MediaRepositoryImpl$removeCurrentUserMediaEntry$2$1(mediaData, this, null), 3);
        }
        return zRemoveCurrentUserMediaEntry;
    }
}
