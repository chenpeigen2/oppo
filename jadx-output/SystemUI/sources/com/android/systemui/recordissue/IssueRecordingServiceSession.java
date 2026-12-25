package com.android.systemui.recordissue;

import android.app.IActivityManager;
import android.app.NotificationManager;
import android.net.Uri;
import android.os.RemoteException;
import android.os.UserHandle;
import android.provider.Settings;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.clipboardoverlay.ClipboardOverlaySuppressionControllerImpl;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingParameters;
import com.android.systemui.settings.UserContextProvider;
import com.android.traceur.PresetTraceConfigs;
import com.android.traceur.TraceConfig;
import java.util.ArrayList;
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
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IssueRecordingServiceSession {
    private final CoroutineContext backgroundContext;
    private final CoroutineScope coroutineScope;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final IActivityManager iActivityManager;
    private final IssueRecordingState issueRecordingState;
    private final NotificationManager notificationManager;
    private final PanelInteractor panelInteractor;
    public boolean screenRecord;
    private final ScreenRecordingServiceInteractor screenRecordingServiceInteractor;
    private final ScreenRecordingStartTimeStore startTimeStore;
    public boolean takeBugReport;
    public TraceConfig traceConfig = PresetTraceConfigs.getDefaultConfig();
    private final TraceurConnection traceurConnection;
    private final UserContextProvider userContextProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.recordissue.IssueRecordingServiceSession$share$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $notificationId;
        final /* synthetic */ Uri $screenRecording;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.recordissue.IssueRecordingServiceSession$share$1$1, reason: invalid class name and collision with other inner class name */
        final class C03811 extends SuspendLambda implements Function2 {
            final /* synthetic */ int $notificationId;
            final /* synthetic */ Uri $screenRecording;
            int label;
            final /* synthetic */ IssueRecordingServiceSession this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03811(IssueRecordingServiceSession issueRecordingServiceSession, int i, Uri uri, Continuation continuation) {
                super(2, continuation);
                this.this$0 = issueRecordingServiceSession;
                this.$notificationId = i;
                this.$screenRecording = uri;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03811(this.this$0, this.$notificationId, this.$screenRecording, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03811) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws RemoteException {
                Uri fileUri;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.notificationManager.cancelAsUser(null, this.$notificationId, new UserHandle(this.this$0.userContextProvider.getUserContext().getUserId()));
                ArrayList arrayList = new ArrayList();
                Uri uri = this.$screenRecording;
                IssueRecordingServiceSession issueRecordingServiceSession = this.this$0;
                if (uri != null) {
                    Boxing.boxBoolean(arrayList.add(uri));
                }
                if (issueRecordingServiceSession.getTraceConfig().getWinscope() && issueRecordingServiceSession.getScreenRecord() && (fileUri = issueRecordingServiceSession.startTimeStore.getFileUri(issueRecordingServiceSession.userContextProvider.getUserContext())) != null) {
                    arrayList.add(fileUri);
                }
                boolean takeBugReport = this.this$0.getTakeBugReport();
                IssueRecordingServiceSession issueRecordingServiceSession2 = this.this$0;
                if (takeBugReport) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        issueRecordingServiceSession2.userContextProvider.getUserContext().grantUriPermission(ClipboardOverlaySuppressionControllerImpl.SHELL_PACKAGE, (Uri) obj2, 1);
                    }
                    this.this$0.iActivityManager.requestBugReportWithExtraAttachments(arrayList);
                } else {
                    issueRecordingServiceSession2.traceurConnection.shareTraces(arrayList);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Uri uri, Continuation continuation) {
            super(2, continuation);
            this.$notificationId = i;
            this.$screenRecording = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return IssueRecordingServiceSession.this.new AnonymousClass1(this.$notificationId, this.$screenRecording, continuation);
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
                CoroutineContext coroutineContext = IssueRecordingServiceSession.this.backgroundContext;
                C03811 c03811 = new C03811(IssueRecordingServiceSession.this, this.$notificationId, this.$screenRecording, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineContext, c03811, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.recordissue.IssueRecordingServiceSession$start$1, reason: invalid class name and case insensitive filesystem */
    final class C15291 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $notificationId;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.recordissue.IssueRecordingServiceSession$start$1$1, reason: invalid class name and collision with other inner class name */
        final class C03821 extends SuspendLambda implements Function2 {
            final /* synthetic */ int $notificationId;
            int label;
            final /* synthetic */ IssueRecordingServiceSession this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03821(IssueRecordingServiceSession issueRecordingServiceSession, int i, Continuation continuation) {
                super(2, continuation);
                this.this$0 = issueRecordingServiceSession;
                this.$notificationId = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03821(this.this$0, this.$notificationId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03821) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws RemoteException {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.traceurConnection.startTracing(this.this$0.getTraceConfig());
                this.this$0.issueRecordingState.setRecording(true);
                this.this$0.screenRecordingServiceInteractor.startRecording(new ScreenRecordingParameters(null, ScreenRecordingAudioSource.NONE, 0, true, true, this.$notificationId));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15291(int i, Continuation continuation) {
            super(2, continuation);
            this.$notificationId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return IssueRecordingServiceSession.this.new C15291(this.$notificationId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15291) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = IssueRecordingServiceSession.this.backgroundContext;
                C03821 c03821 = new C03821(IssueRecordingServiceSession.this, this.$notificationId, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineContext, c03821, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.recordissue.IssueRecordingServiceSession$stop$1, reason: invalid class name and case insensitive filesystem */
    final class C15301 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $stopReason;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.recordissue.IssueRecordingServiceSession$stop$1$1, reason: invalid class name and collision with other inner class name */
        final class C03831 extends SuspendLambda implements Function2 {
            final /* synthetic */ int $stopReason;
            int label;
            final /* synthetic */ IssueRecordingServiceSession this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03831(IssueRecordingServiceSession issueRecordingServiceSession, int i, Continuation continuation) {
                super(2, continuation);
                this.this$0 = issueRecordingServiceSession;
                this.$stopReason = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03831(this.this$0, this.$stopReason, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03831) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                if (this.this$0.getTraceConfig().getLongTrace()) {
                    Settings.Global.putInt(this.this$0.userContextProvider.getUserContext().getContentResolver(), "should_notify_trace_session_ended", 0);
                }
                this.this$0.traceurConnection.stopTracing();
                this.this$0.issueRecordingState.setRecording(false);
                this.this$0.screenRecordingServiceInteractor.stopRecording(this.$stopReason);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15301(int i, Continuation continuation) {
            super(2, continuation);
            this.$stopReason = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return IssueRecordingServiceSession.this.new C15301(this.$stopReason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15301) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = IssueRecordingServiceSession.this.backgroundContext;
                C03831 c03831 = new C03831(IssueRecordingServiceSession.this, this.$stopReason, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineContext, c03831, this) == coroutine_suspended) {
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

    public IssueRecordingServiceSession(CoroutineScope coroutineScope, CoroutineContext coroutineContext, DialogTransitionAnimator dialogTransitionAnimator, PanelInteractor panelInteractor, TraceurConnection traceurConnection, IssueRecordingState issueRecordingState, IActivityManager iActivityManager, NotificationManager notificationManager, UserContextProvider userContextProvider, ScreenRecordingStartTimeStore screenRecordingStartTimeStore, ScreenRecordingServiceInteractor screenRecordingServiceInteractor) {
        this.coroutineScope = coroutineScope;
        this.backgroundContext = coroutineContext;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.panelInteractor = panelInteractor;
        this.traceurConnection = traceurConnection;
        this.issueRecordingState = issueRecordingState;
        this.iActivityManager = iActivityManager;
        this.notificationManager = notificationManager;
        this.userContextProvider = userContextProvider;
        this.startTimeStore = screenRecordingStartTimeStore;
        this.screenRecordingServiceInteractor = screenRecordingServiceInteractor;
    }

    public final boolean getScreenRecord() {
        return this.screenRecord;
    }

    public final boolean getTakeBugReport() {
        return this.takeBugReport;
    }

    public final TraceConfig getTraceConfig() {
        return this.traceConfig;
    }

    public final void setScreenRecord(boolean z) {
        this.screenRecord = z;
    }

    public final void setTakeBugReport(boolean z) {
        this.takeBugReport = z;
    }

    public final void setTraceConfig(TraceConfig traceConfig) {
        this.traceConfig = traceConfig;
    }

    public final void share(int i, Uri uri) {
        BuildersKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(i, uri, null), 3);
        this.dialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
        ((PanelInteractorImpl) this.panelInteractor).collapsePanels();
    }

    public final void start(int i) {
        BuildersKt.launch$default(this.coroutineScope, null, null, new C15291(i, null), 3);
    }

    public final void stop(int i) {
        BuildersKt.launch$default(this.coroutineScope, null, null, new C15301(i, null), 3);
    }
}
