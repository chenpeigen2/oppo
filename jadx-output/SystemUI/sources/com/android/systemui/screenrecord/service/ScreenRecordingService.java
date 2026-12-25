package com.android.systemui.screenrecord.service;

import android.content.Intent;
import android.media.projection.StopReason;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.systemui.screenrecord.ScreenMediaRecorder;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;
import com.android.systemui.screenrecord.data.repository.ScreenRecordingPreferenceRepository;
import com.android.systemui.screenrecord.notification.NotificationInteractor;
import com.android.systemui.screenrecord.notification.ScreenRecordingServiceNotificationInteractor;
import com.android.systemui.screenrecord.service.IScreenRecordingService;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingParameters;
import java.lang.invoke.VarHandle;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ScreenRecordingService extends ComponentService {
    public static final String ACTION_STOP = "com.android.systemui.screenrecord.ScreenRecordingService.ACTION_STOP";
    public static final Companion Companion = new Companion();
    public static final String EXTRA_STOP_REASON = "com.android.systemui.screenrecord.ScreenRecordingService.EXTRA_STOP_REASON";
    private IScreenRecordingServiceCallback callback;
    public NotificationInteractor notificationInteractor;
    private RecordingContext recordingContext;
    private final ScreenMediaRecorder.ScreenMediaRecorderListener screenMediaRecorderListener;
    public ScreenRecordingPreferenceRepository screenRecordingPreferenceRepository;
    private final String tag = "ScreenRecordingService";
    private final Function1 createNotificationInteractor = new ScreenRecordingService$$ExternalSyntheticLambda1(0);
    private final Function3 onRecordingSaved = new ScreenRecordingService$$ExternalSyntheticLambda2();
    private final CoroutineDispatcher backgroundContext = Dispatchers.getIO();
    private final BinderInterface binder = new BinderInterface();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class BinderInterface extends IScreenRecordingService.Stub {
        public BinderInterface() {
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
        public void setCallback(IScreenRecordingServiceCallback iScreenRecordingServiceCallback) {
            ScreenRecordingService.this.callback = iScreenRecordingServiceCallback;
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
        public void startRecording(ScreenRecordingParameters screenRecordingParameters) {
            RecordingContext recordingContext = new RecordingContext(new ScreenMediaRecorder(ScreenRecordingService.this, new Handler(Looper.getMainLooper()), Process.myUid(), screenRecordingParameters.getAudioSource(), screenRecordingParameters.getCaptureTarget(), screenRecordingParameters.getDisplayId(), ScreenRecordingService.this.screenMediaRecorderListener), screenRecordingParameters.getCaptureTarget(), screenRecordingParameters.getAudioSource(), screenRecordingParameters.getDisplayId(), screenRecordingParameters.getShouldShowTaps(), screenRecordingParameters.getShouldShowSeconds(), screenRecordingParameters.getNotificationId() != 0 ? screenRecordingParameters.getNotificationId() : (int) UUID.randomUUID().getMostSignificantBits());
            ScreenRecordingService.access$startRecording(ScreenRecordingService.this, recordingContext);
            ScreenRecordingService.this.recordingContext = recordingContext;
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
        public void stopRecording(@StopReason int i) {
            RecordingContext recordingContext = ScreenRecordingService.this.recordingContext;
            if (recordingContext != null) {
                ScreenRecordingService.this.stopRecording(recordingContext, i);
            }
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
        public void updateParameters(ScreenRecordingParameters screenRecordingParameters) {
            ScreenRecordingPreferenceRepository screenRecordingPreferenceRepository = ScreenRecordingService.this.screenRecordingPreferenceRepository;
            if (screenRecordingPreferenceRepository == null) {
                screenRecordingPreferenceRepository = null;
            }
            screenRecordingPreferenceRepository.setShouldShowTaps(screenRecordingParameters.getShouldShowTaps());
            if (screenRecordingParameters.getShouldShowSeconds()) {
                ScreenRecordingPreferenceRepository screenRecordingPreferenceRepository2 = ScreenRecordingService.this.screenRecordingPreferenceRepository;
                (screenRecordingPreferenceRepository2 != null ? screenRecordingPreferenceRepository2 : null).setShouldShowSeconds(screenRecordingParameters.getShouldShowSeconds());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RecordingContext {
        private final ScreenRecordingAudioSource audioSource;
        private final MediaProjectionCaptureTarget captureTarget;
        public final int displayId;
        public final int notificationId;
        private final ScreenMediaRecorder recorder;
        public final boolean shouldShowSeconds;
        public final boolean shouldShowTaps;

        public RecordingContext(ScreenMediaRecorder screenMediaRecorder, MediaProjectionCaptureTarget mediaProjectionCaptureTarget, ScreenRecordingAudioSource screenRecordingAudioSource, int i, boolean z, boolean z2, int i2) {
            this.recorder = screenMediaRecorder;
            this.captureTarget = mediaProjectionCaptureTarget;
            this.audioSource = screenRecordingAudioSource;
            this.displayId = i;
            this.shouldShowTaps = z;
            this.shouldShowSeconds = z2;
            this.notificationId = i2;
        }

        public final ScreenMediaRecorder component1() {
            return this.recorder;
        }

        public final MediaProjectionCaptureTarget component2() {
            return this.captureTarget;
        }

        public final ScreenRecordingAudioSource component3() {
            return this.audioSource;
        }

        public final RecordingContext copy(ScreenMediaRecorder screenMediaRecorder, MediaProjectionCaptureTarget mediaProjectionCaptureTarget, ScreenRecordingAudioSource screenRecordingAudioSource, int i, boolean z, boolean z2, int i2) {
            return new RecordingContext(screenMediaRecorder, mediaProjectionCaptureTarget, screenRecordingAudioSource, i, z, z2, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RecordingContext)) {
                return false;
            }
            RecordingContext recordingContext = (RecordingContext) obj;
            return Intrinsics.areEqual(this.recorder, recordingContext.recorder) && Intrinsics.areEqual(this.captureTarget, recordingContext.captureTarget) && this.audioSource == recordingContext.audioSource && this.displayId == recordingContext.displayId && this.shouldShowTaps == recordingContext.shouldShowTaps && this.shouldShowSeconds == recordingContext.shouldShowSeconds && this.notificationId == recordingContext.notificationId;
        }

        public final ScreenRecordingAudioSource getAudioSource() {
            return this.audioSource;
        }

        public final MediaProjectionCaptureTarget getCaptureTarget() {
            return this.captureTarget;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final int getNotificationId() {
            return this.notificationId;
        }

        public final ScreenMediaRecorder getRecorder() {
            return this.recorder;
        }

        public final boolean getShouldShowSeconds() {
            return this.shouldShowSeconds;
        }

        public final boolean getShouldShowTaps() {
            return this.shouldShowTaps;
        }

        public final int hashCode() {
            int iHashCode = this.recorder.hashCode() * 31;
            MediaProjectionCaptureTarget mediaProjectionCaptureTarget = this.captureTarget;
            return Integer.hashCode(this.notificationId) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, (this.audioSource.hashCode() + ((iHashCode + (mediaProjectionCaptureTarget == null ? 0 : mediaProjectionCaptureTarget.hashCode())) * 31)) * 31, 31), 31, this.shouldShowTaps), 31, this.shouldShowSeconds);
        }

        public String toString() {
            ScreenMediaRecorder screenMediaRecorder = this.recorder;
            MediaProjectionCaptureTarget mediaProjectionCaptureTarget = this.captureTarget;
            ScreenRecordingAudioSource screenRecordingAudioSource = this.audioSource;
            StringBuilder sb = new StringBuilder("RecordingContext(recorder=");
            sb.append(screenMediaRecorder);
            sb.append(", captureTarget=");
            sb.append(mediaProjectionCaptureTarget);
            sb.append(", audioSource=");
            sb.append(screenRecordingAudioSource);
            sb.append(", displayId=");
            sb.append(this.displayId);
            sb.append(", shouldShowTaps=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", shouldShowSeconds=", ", notificationId=", sb, this.shouldShowTaps, this.shouldShowSeconds);
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.notificationId, ")", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenrecord.service.ScreenRecordingService$stopRecording$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$ObjectRef<Uri> $recordingUri;
        final /* synthetic */ RecordingContext $this_stopRecording;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RecordingContext recordingContext, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
            super(2, continuation);
            this.$this_stopRecording = recordingContext;
            this.$recordingUri = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenRecordingService.this.new AnonymousClass1(this.$this_stopRecording, this.$recordingUri, continuation);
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
                ScreenRecordingService screenRecordingService = ScreenRecordingService.this;
                RecordingContext recordingContext = this.$this_stopRecording;
                Uri uri = this.$recordingUri.element;
                this.label = 1;
                if (ScreenRecordingService.access$saveRecording(screenRecordingService, recordingContext, uri, this) == coroutine_suspended) {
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

    public ScreenRecordingService() {
        ScreenRecordingService$screenMediaRecorderListener$1 screenRecordingService$screenMediaRecorderListener$1 = new ScreenRecordingService$screenMediaRecorderListener$1();
        screenRecordingService$screenMediaRecorderListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.screenMediaRecorderListener = screenRecordingService$screenMediaRecorderListener$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$saveRecording(com.android.systemui.screenrecord.service.ScreenRecordingService r7, com.android.systemui.screenrecord.service.ScreenRecordingService.RecordingContext r8, android.net.Uri r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r7.getClass()
            boolean r0 = r10 instanceof com.android.systemui.screenrecord.service.ScreenRecordingService$saveRecording$1
            if (r0 == 0) goto L16
            r0 = r10
            com.android.systemui.screenrecord.service.ScreenRecordingService$saveRecording$1 r0 = (com.android.systemui.screenrecord.service.ScreenRecordingService$saveRecording$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.screenrecord.service.ScreenRecordingService$saveRecording$1 r0 = new com.android.systemui.screenrecord.service.ScreenRecordingService$saveRecording$1
            r0.<init>(r7, r10)
        L1b:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3c
            java.lang.Object r8 = r0.L$1
            r9 = r8
            android.net.Uri r9 = (android.net.Uri) r9
            java.lang.Object r8 = r0.L$0
            com.android.systemui.screenrecord.service.ScreenRecordingService$RecordingContext r8 = (com.android.systemui.screenrecord.service.ScreenRecordingService.RecordingContext) r8
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            goto L7b
        L37:
            r9 = move-exception
            goto Lbf
        L3a:
            r10 = move-exception
            goto L90
        L3c:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r5
        L42:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback r10 = r7.callback     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            if (r10 == 0) goto L50
            int r2 = r8.getNotificationId()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r10.onSavingRecording(r9, r2)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
        L50:
            java.lang.String r10 = r7.tag     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            java.lang.String r2 = "Saving screen recording"
            android.util.Log.d(r10, r2)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            com.android.systemui.screenrecord.notification.NotificationInteractor r10 = r7.notificationInteractor     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            if (r10 != 0) goto L5c
            r10 = r5
        L5c:
            int r2 = r8.getNotificationId()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            com.android.systemui.screenrecord.ScreenRecordingAudioSource r6 = r8.getAudioSource()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r10.notifyProcessing(r2, r6)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            kotlinx.coroutines.CoroutineDispatcher r10 = r7.backgroundContext     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            com.android.systemui.screenrecord.service.ScreenRecordingService$saveRecording$savedRecording$1 r2 = new com.android.systemui.screenrecord.service.ScreenRecordingService$saveRecording$savedRecording$1     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r2.<init>(r8, r9, r7, r5)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r0.L$1 = r9     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r0.label = r3     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r10, r2, r0)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            if (r10 != r1) goto L7b
            return r1
        L7b:
            com.android.systemui.screenrecord.ScreenMediaRecorder$SavedRecording r10 = (com.android.systemui.screenrecord.ScreenMediaRecorder.SavedRecording) r10     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            kotlin.jvm.functions.Function3 r0 = r7.onRecordingSaved     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r0.invoke(r7, r8, r10)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
        L82:
            com.android.systemui.screenrecord.ScreenMediaRecorder r8 = r8.getRecorder()
            r8.release()
            r7.stopForeground(r4)
            r7.stopSelf()
            goto Lbc
        L90:
            com.android.systemui.screenrecord.service.ScreenRecordingService$$ExternalSyntheticLambda0 r0 = new com.android.systemui.screenrecord.service.ScreenRecordingService$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L37
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L37
            r0.f$0 = r9     // Catch: java.lang.Throwable -> L37
            r0.f$1 = r8     // Catch: java.lang.Throwable -> L37
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L37
            r7.launchCallbackAction(r0)     // Catch: java.lang.Throwable -> L37
            com.android.systemui.screenrecord.notification.NotificationInteractor r9 = r7.notificationInteractor     // Catch: java.lang.Throwable -> L37
            if (r9 != 0) goto La4
            goto La5
        La4:
            r5 = r9
        La5:
            int r9 = r8.getNotificationId()     // Catch: java.lang.Throwable -> L37
            com.android.systemui.screenrecord.notification.ScreenRecordingServiceNotificationInteractor r5 = (com.android.systemui.screenrecord.notification.ScreenRecordingServiceNotificationInteractor) r5     // Catch: java.lang.Throwable -> L37
            r5.notifyErrorSaving(r9)     // Catch: java.lang.Throwable -> L37
            java.lang.String r9 = r7.tag     // Catch: java.lang.Throwable -> L37
            java.lang.String r0 = "Error saving screen recording"
            android.util.Log.e(r9, r0, r10)     // Catch: java.lang.Throwable -> L37
            r9 = 2131956134(0x7f1311a6, float:1.9548815E38)
            com.android.systemui.screenrecord.service.ScreenRecordingServiceKt.access$showToast(r7, r9)     // Catch: java.lang.Throwable -> L37
            goto L82
        Lbc:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        Lbf:
            com.android.systemui.screenrecord.ScreenMediaRecorder r8 = r8.getRecorder()
            r8.release()
            r7.stopForeground(r4)
            r7.stopSelf()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenrecord.service.ScreenRecordingService.access$saveRecording(com.android.systemui.screenrecord.service.ScreenRecordingService, com.android.systemui.screenrecord.service.ScreenRecordingService$RecordingContext, android.net.Uri, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$startRecording(ScreenRecordingService screenRecordingService, RecordingContext recordingContext) {
        ScreenRecordingPreferenceRepository screenRecordingPreferenceRepository = screenRecordingService.screenRecordingPreferenceRepository;
        if (screenRecordingPreferenceRepository == null) {
            screenRecordingPreferenceRepository = null;
        }
        screenRecordingPreferenceRepository.setShouldShowTaps(recordingContext.getShouldShowTaps());
        if (recordingContext.getShouldShowSeconds()) {
            ScreenRecordingPreferenceRepository screenRecordingPreferenceRepository2 = screenRecordingService.screenRecordingPreferenceRepository;
            if (screenRecordingPreferenceRepository2 == null) {
                screenRecordingPreferenceRepository2 = null;
            }
            screenRecordingPreferenceRepository2.setShouldShowSeconds(recordingContext.getShouldShowSeconds());
        }
        try {
            Log.d(screenRecordingService.tag, "Starting screen recording user=" + screenRecordingService.getUserId() + " " + recordingContext);
            NotificationInteractor notificationInteractor = screenRecordingService.notificationInteractor;
            if (notificationInteractor == null) {
                notificationInteractor = null;
            }
            screenRecordingService.startForeground(recordingContext.getNotificationId(), notificationInteractor.createRecordingNotification(recordingContext.getAudioSource()));
            recordingContext.getRecorder().start();
        } catch (Exception e) {
            ScreenRecordingPreferenceRepository screenRecordingPreferenceRepository3 = screenRecordingService.screenRecordingPreferenceRepository;
            if (screenRecordingPreferenceRepository3 == null) {
                screenRecordingPreferenceRepository3 = null;
            }
            screenRecordingPreferenceRepository3.maybeRestoreSetting();
            Log.e(screenRecordingService.tag, "Error starting screen recording", e);
            NotificationInteractor notificationInteractor2 = screenRecordingService.notificationInteractor;
            ((ScreenRecordingServiceNotificationInteractor) (notificationInteractor2 != null ? notificationInteractor2 : null)).notifyErrorStarting(recordingContext.getNotificationId());
            ScreenRecordingServiceKt.access$showToast(screenRecordingService, R.string.screenrecord_start_error);
            screenRecordingService.stopForeground(2);
            screenRecordingService.stopSelf();
        }
    }

    public final void launchCallbackAction(Function1 function1) {
        IScreenRecordingServiceCallback iScreenRecordingServiceCallback = this.callback;
        if (iScreenRecordingServiceCallback != null) {
            BuildersKt.launch$default(getCoroutineScope(), this.backgroundContext, null, new ScreenRecordingService$launchCallbackAction$1$1(function1, iScreenRecordingServiceCallback, null), 2);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.binder;
    }

    @Override // com.android.systemui.screenrecord.service.ComponentService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.notificationInteractor = (NotificationInteractor) this.createNotificationInteractor.invoke(this);
        this.screenRecordingPreferenceRepository = new ScreenRecordingPreferenceRepository(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (!Intrinsics.areEqual(intent != null ? intent.getAction() : null, ACTION_STOP)) {
            return 2;
        }
        ScreenRecordingService$$ExternalSyntheticLambda0 screenRecordingService$$ExternalSyntheticLambda0 = new ScreenRecordingService$$ExternalSyntheticLambda0(1);
        screenRecordingService$$ExternalSyntheticLambda0.f$0 = this;
        screenRecordingService$$ExternalSyntheticLambda0.f$1 = intent;
        VarHandle.storeStoreFence();
        launchCallbackAction(screenRecordingService$$ExternalSyntheticLambda0);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        RecordingContext recordingContext = this.recordingContext;
        if (recordingContext != null) {
            stopRecording(recordingContext, 10);
        }
        return super.onUnbind(intent);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T, android.net.Uri] */
    public final void stopRecording(RecordingContext recordingContext, int i) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        try {
            ref$ObjectRef.element = recordingContext.getRecorder().createRecordingUri();
            Log.d(this.tag, "Stopping screen recording reason=" + i);
            this.recordingContext = null;
            ScreenRecordingPreferenceRepository screenRecordingPreferenceRepository = this.screenRecordingPreferenceRepository;
            if (screenRecordingPreferenceRepository == null) {
                screenRecordingPreferenceRepository = null;
            }
            screenRecordingPreferenceRepository.maybeRestoreSetting();
            recordingContext.getRecorder().end(i);
            BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(recordingContext, ref$ObjectRef, null), 3);
        } catch (Exception e) {
            ScreenRecordingService$$ExternalSyntheticLambda0 screenRecordingService$$ExternalSyntheticLambda0 = new ScreenRecordingService$$ExternalSyntheticLambda0(0);
            screenRecordingService$$ExternalSyntheticLambda0.f$0 = ref$ObjectRef;
            screenRecordingService$$ExternalSyntheticLambda0.f$1 = recordingContext;
            VarHandle.storeStoreFence();
            launchCallbackAction(screenRecordingService$$ExternalSyntheticLambda0);
            NotificationInteractor notificationInteractor = this.notificationInteractor;
            ((ScreenRecordingServiceNotificationInteractor) (notificationInteractor != null ? notificationInteractor : null)).notifyErrorSaving(recordingContext.getNotificationId());
            Log.e(this.tag, "Error stopping screen recording", e);
            ScreenRecordingServiceKt.access$showToast(this, R.string.screenrecord_save_error);
            recordingContext.getRecorder().release();
            stopForeground(2);
            stopSelf();
        }
    }
}
