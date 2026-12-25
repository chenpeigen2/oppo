package com.android.systemui.mediaprojection.data.repository;

import android.app.ActivityManager;
import android.hardware.display.DisplayManager;
import android.media.projection.MediaProjectionEvent;
import android.media.projection.MediaProjectionInfo;
import android.media.projection.MediaProjectionManager;
import android.media.projection.StopReason;
import android.os.Handler;
import android.view.ContentRecordingSession;
import com.android.systemui.DependencyEx;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.media.OplusMediaProjectionEx;
import com.android.systemui.mediaprojection.MediaProjectionServiceHelper;
import com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorActivity;
import com.android.systemui.mediaprojection.data.model.MediaProjectionState;
import com.android.systemui.mediaprojection.taskswitcher.data.repository.TasksRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaProjectionManagerRepository implements MediaProjectionRepository {
    public static final Companion Companion = new Companion();
    private static final List<String> OPLUS_MEDIA_PROJECTION_PACKAGES = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.oplus.screenrecorder", MediaProjectionAppSelectorActivity.NOT_SUPPORT_SYSTEMCAST_APP, "com.oplus.cast", "com.oplus.logkit", "com.oplus.logtrial", "com.oplus.olc"});
    private static final List<String> OPLUS_MEDIA_PROJECTION_PACKAGES_FOR_LITE = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.oplus.screenrecorder", "com.oplus.cast", MediaProjectionAppSelectorActivity.NOT_SUPPORT_SYSTEMCAST_APP, "com.oplus.logkit", "com.oplus.logtrial", "com.oplus.olc"});
    private static final String TAG = "MediaProjectionMngrRepo";
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Flow callbackEventsFlow;
    private final DisplayManager displayManager;
    private final Handler handler;
    private final LogBuffer logger;
    private OplusMediaProjectionEx mMediaProjectionEx;
    private final MediaProjectionManager mediaProjectionManager;
    private final MediaProjectionServiceHelper mediaProjectionServiceHelper;
    private final Flow mediaProjectionState;
    private final Flow projectionStartedDuringCallAndActivePostCallEvent;
    private final TasksRepository tasksRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface CallbackEvent {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class OnMediaProjectionEvent implements CallbackEvent {
            private final MediaProjectionEvent event;

            public OnMediaProjectionEvent(MediaProjectionEvent mediaProjectionEvent) {
                this.event = mediaProjectionEvent;
            }

            public final MediaProjectionEvent component1() {
                return this.event;
            }

            public final OnMediaProjectionEvent copy(MediaProjectionEvent mediaProjectionEvent) {
                return new OnMediaProjectionEvent(mediaProjectionEvent);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof OnMediaProjectionEvent) && Intrinsics.areEqual(this.event, ((OnMediaProjectionEvent) obj).event);
            }

            public final MediaProjectionEvent getEvent() {
                return this.event;
            }

            public final int hashCode() {
                return this.event.hashCode();
            }

            public String toString() {
                return "OnMediaProjectionEvent(event=" + this.event + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class OnRecordingSessionSet implements CallbackEvent {
            private final MediaProjectionInfo info;
            private final ContentRecordingSession session;

            public OnRecordingSessionSet(MediaProjectionInfo mediaProjectionInfo, ContentRecordingSession contentRecordingSession) {
                this.info = mediaProjectionInfo;
                this.session = contentRecordingSession;
            }

            public final MediaProjectionInfo component1() {
                return this.info;
            }

            public final ContentRecordingSession component2() {
                return this.session;
            }

            public final OnRecordingSessionSet copy(MediaProjectionInfo mediaProjectionInfo, ContentRecordingSession contentRecordingSession) {
                return new OnRecordingSessionSet(mediaProjectionInfo, contentRecordingSession);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof OnRecordingSessionSet)) {
                    return false;
                }
                OnRecordingSessionSet onRecordingSessionSet = (OnRecordingSessionSet) obj;
                return Intrinsics.areEqual(this.info, onRecordingSessionSet.info) && Intrinsics.areEqual(this.session, onRecordingSessionSet.session);
            }

            public final MediaProjectionInfo getInfo() {
                return this.info;
            }

            public final ContentRecordingSession getSession() {
                return this.session;
            }

            public final int hashCode() {
                int iHashCode = this.info.hashCode() * 31;
                ContentRecordingSession contentRecordingSession = this.session;
                return iHashCode + (contentRecordingSession == null ? 0 : contentRecordingSession.hashCode());
            }

            public String toString() {
                return "OnRecordingSessionSet(info=" + this.info + ", session=" + this.session + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class OnStart implements CallbackEvent {
            private final MediaProjectionInfo info;

            public OnStart(MediaProjectionInfo mediaProjectionInfo) {
                this.info = mediaProjectionInfo;
            }

            public final MediaProjectionInfo component1() {
                return this.info;
            }

            public final OnStart copy(MediaProjectionInfo mediaProjectionInfo) {
                return new OnStart(mediaProjectionInfo);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof OnStart) && Intrinsics.areEqual(this.info, ((OnStart) obj).info);
            }

            public final MediaProjectionInfo getInfo() {
                return this.info;
            }

            public final int hashCode() {
                MediaProjectionInfo mediaProjectionInfo = this.info;
                if (mediaProjectionInfo == null) {
                    return 0;
                }
                return mediaProjectionInfo.hashCode();
            }

            public String toString() {
                return "OnStart(info=" + this.info + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class OnStop implements CallbackEvent {
            public static final OnStop INSTANCE = new OnStop();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof OnStop);
            }

            public final int hashCode() {
                return 1406453418;
            }

            public String toString() {
                return "OnStop";
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository$stopProjecting$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $stopReason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$stopReason = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaProjectionManagerRepository.this.new AnonymousClass2(this.$stopReason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            LogBuffer logBuffer = MediaProjectionManagerRepository.this.logger;
            LogLevel logLevel = LogLevel.DEBUG;
            MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0 mediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0 = new MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0(0);
            LogBuffer.Companion.getClass();
            if (!LogBuffer.isLogBufferDisabled) {
                logBuffer.commit(logBuffer.obtain(MediaProjectionManagerRepository.TAG, logLevel, mediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0, null));
            }
            MediaProjectionManagerRepository.this.mediaProjectionManager.stopActiveProjection(this.$stopReason);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository$stopProjectingByPackage$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14662 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $packageName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14662(String str, Continuation continuation) {
            super(2, continuation);
            this.$packageName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaProjectionManagerRepository.this.new C14662(this.$packageName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14662) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            LogBuffer logBuffer = MediaProjectionManagerRepository.this.logger;
            LogLevel logLevel = LogLevel.DEBUG;
            String str = this.$packageName;
            MediaProjectionManagerRepository$stopProjectingByPackage$2$$ExternalSyntheticLambda0 mediaProjectionManagerRepository$stopProjectingByPackage$2$$ExternalSyntheticLambda0 = new MediaProjectionManagerRepository$stopProjectingByPackage$2$$ExternalSyntheticLambda0();
            mediaProjectionManagerRepository$stopProjectingByPackage$2$$ExternalSyntheticLambda0.f$0 = str;
            VarHandle.storeStoreFence();
            LogBuffer.Companion.getClass();
            if (!LogBuffer.isLogBufferDisabled) {
                logBuffer.commit(logBuffer.obtain(MediaProjectionManagerRepository.TAG, logLevel, mediaProjectionManagerRepository$stopProjectingByPackage$2$$ExternalSyntheticLambda0, null));
            }
            OplusMediaProjectionEx mediaProjectionExImpl = MediaProjectionManagerRepository.this.getMediaProjectionExImpl();
            if (mediaProjectionExImpl == null) {
                return null;
            }
            mediaProjectionExImpl.stopMediaProjection(this.$packageName);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository$switchProjectedTask$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14672 extends SuspendLambda implements Function2 {
        final /* synthetic */ ActivityManager.RunningTaskInfo $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14672(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
            super(2, continuation);
            this.$task = runningTaskInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaProjectionManagerRepository.this.new C14672(this.$task, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14672) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean zUpdateTaskRecordingSession = MediaProjectionManagerRepository.this.mediaProjectionServiceHelper.updateTaskRecordingSession(this.$task.token);
            MediaProjectionManagerRepository mediaProjectionManagerRepository = MediaProjectionManagerRepository.this;
            if (zUpdateTaskRecordingSession) {
                LogBuffer logBuffer = mediaProjectionManagerRepository.logger;
                LogLevel logLevel = LogLevel.DEBUG;
                MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0 mediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0 = new MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0(5);
                LogBuffer.Companion.getClass();
                if (!LogBuffer.isLogBufferDisabled) {
                    logBuffer.commit(logBuffer.obtain(MediaProjectionManagerRepository.TAG, logLevel, mediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0, null));
                }
            } else {
                LogBuffer logBuffer2 = mediaProjectionManagerRepository.logger;
                LogLevel logLevel2 = LogLevel.WARNING;
                MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0 mediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda02 = new MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0(6);
                LogBuffer.Companion.getClass();
                if (!LogBuffer.isLogBufferDisabled) {
                    logBuffer2.commit(logBuffer2.obtain(MediaProjectionManagerRepository.TAG, logLevel2, mediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda02, null));
                }
            }
            return Unit.INSTANCE;
        }
    }

    public MediaProjectionManagerRepository(MediaProjectionManager mediaProjectionManager, DisplayManager displayManager, Handler handler, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, TasksRepository tasksRepository, MediaProjectionServiceHelper mediaProjectionServiceHelper, LogBuffer logBuffer) {
        this.mediaProjectionManager = mediaProjectionManager;
        this.displayManager = displayManager;
        this.handler = handler;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.tasksRepository = tasksRepository;
        this.mediaProjectionServiceHelper = mediaProjectionServiceHelper;
        this.logger = logBuffer;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new MediaProjectionManagerRepository$callbackEventsFlow$1(this, null));
        this.callbackEventsFlow = flowConflatedCallbackFlow;
        MediaProjectionManagerRepository$special$$inlined$map$1 mediaProjectionManagerRepository$special$$inlined$map$1 = new MediaProjectionManagerRepository$special$$inlined$map$1(2);
        mediaProjectionManagerRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        VarHandle.storeStoreFence();
        this.mediaProjectionState = FlowKt.stateIn(FlowKt.mapLatest(mediaProjectionManagerRepository$special$$inlined$map$1, new MediaProjectionManagerRepository$mediaProjectionState$2(this, null)), coroutineScope, SharingStarted.Companion.getLazily(), MediaProjectionState.NotProjecting.INSTANCE);
        MediaProjectionManagerRepository$special$$inlined$map$1 mediaProjectionManagerRepository$special$$inlined$map$12 = new MediaProjectionManagerRepository$special$$inlined$map$1(1);
        mediaProjectionManagerRepository$special$$inlined$map$12.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        VarHandle.storeStoreFence();
        MediaProjectionManagerRepository$special$$inlined$map$1 mediaProjectionManagerRepository$special$$inlined$map$13 = new MediaProjectionManagerRepository$special$$inlined$map$1(0);
        mediaProjectionManagerRepository$special$$inlined$map$13.$this_unsafeTransform$inlined = mediaProjectionManagerRepository$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        this.projectionStartedDuringCallAndActivePostCallEvent = mediaProjectionManagerRepository$special$$inlined$map$13;
    }

    public static final boolean access$notFlowOplusSharingAndRecorder(MediaProjectionManagerRepository mediaProjectionManagerRepository, MediaProjectionInfo mediaProjectionInfo) {
        mediaProjectionManagerRepository.getClass();
        if (mediaProjectionInfo != null) {
            return FeatureOption.isLiteLiveAlertDevice() ? OPLUS_MEDIA_PROJECTION_PACKAGES_FOR_LITE.contains(mediaProjectionInfo.getPackageName()) : OPLUS_MEDIA_PROJECTION_PACKAGES.contains(mediaProjectionInfo.getPackageName());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$stateForSession(com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository r9, android.media.projection.MediaProjectionInfo r10, android.view.ContentRecordingSession r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository.access$stateForSession(com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository, android.media.projection.MediaProjectionInfo, android.view.ContentRecordingSession, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OplusMediaProjectionEx getMediaProjectionExImpl() {
        if (this.mMediaProjectionEx == null) {
            this.mMediaProjectionEx = (OplusMediaProjectionEx) DependencyEx.sDependency.getDependency(OplusMediaProjectionEx.class);
        }
        return this.mMediaProjectionEx;
    }

    @Override // com.android.systemui.mediaprojection.data.repository.MediaProjectionRepository
    public Flow getMediaProjectionState() {
        return this.mediaProjectionState;
    }

    @Override // com.android.systemui.mediaprojection.data.repository.MediaProjectionRepository
    public Flow getProjectionStartedDuringCallAndActivePostCallEvent() {
        return this.projectionStartedDuringCallAndActivePostCallEvent;
    }

    @Override // com.android.systemui.mediaprojection.data.repository.MediaProjectionRepository
    public Object stopProjecting(@StopReason int i, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(i, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.mediaprojection.data.repository.MediaProjectionRepository
    public Object stopProjectingByPackage(String str, int i, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C14662(str, null), continuation);
    }

    @Override // com.android.systemui.mediaprojection.data.repository.MediaProjectionRepository
    public Object switchProjectedTask(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C14672(runningTaskInfo, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
