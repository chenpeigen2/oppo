package com.android.systemui.recordissue;

import android.app.IActivityManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.IBinder;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.recordissue.TraceurConnection;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.screenrecord.service.ComponentService;
import com.android.systemui.screenrecord.shared.model.ScreenRecording;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus;
import com.android.systemui.settings.UserContextProvider;
import com.android.traceur.PresetTraceConfigs;
import com.android.traceur.TraceConfig;
import java.lang.invoke.VarHandle;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class IssueRecordingService extends ComponentService {
    public static final String ACTION_SHARE = "com.android.systemui.recordissue.ACTION_SHARE";
    public static final String ACTION_SHOW_START_NOTIF = "com.android.systemui.recordissue.START_NOTIF";
    public static final String ACTION_START = "com.android.systemui.recordissue.ACTION_START";
    public static final String ACTION_STOP = "com.android.systemui.recordissue.ACTION_STOP";
    private static final String CHANNEL_ID = "issue_record";
    public static final Companion Companion = new Companion();
    public static final String EXTRA_BUG_REPORT = "extra_bugReport";
    public static final String EXTRA_NOTIFICATION_ID = "notification_id";
    public static final String EXTRA_PATH = "extra_path";
    public static final String EXTRA_SCREEN_RECORD = "extra_screenRecord";
    public static final String EXTRA_SHOW_SECONDS = "extra_showSeconds";
    public static final String EXTRA_STOP_REASON = "com.android.systemui.recordissue.IssueRecordingService.EXTRA_STOP_REASON";
    private static final String TAG = "IssueRecordingService";
    private final CoroutineContext backgroundContext;
    private final IssueRecordingState issueRecordingState;
    private final CoroutineScope mainCoroutineScope;
    private Integer screenRecordingNotificationId;
    private final ScreenRecordingServiceInteractor screenRecordingServiceInteractor;
    private final IssueRecordingServiceSession session;
    private final TraceurConnection traceurConnection;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public final Intent getStartIntent(Context context, TraceConfig traceConfig, boolean z, boolean z2) {
            return new Intent(context, (Class<?>) IssueRecordingService.class).setAction(IssueRecordingService.ACTION_START).putExtra("com.android.traceur.trace_type", traceConfig).putExtra("extra_screenRecord", z).putExtra("extra_bugReport", z2).putExtra("extra_showSeconds", true);
        }

        public final Intent getStopIntent(Context context) {
            return new Intent(context, (Class<?>) IssueRecordingService.class).setAction(IssueRecordingService.ACTION_STOP).putExtra("android.intent.extra.user_handle", context.getUserId());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.recordissue.IssueRecordingService$onCreate$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.recordissue.IssueRecordingService$onCreate$1$1, reason: invalid class name and collision with other inner class name */
        public final class C03801 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ IssueRecordingService this$0;

            public /* synthetic */ C03801(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        IssueRecordingService issueRecordingService = this.this$0;
                        issueRecordingService.issueRecordingState.setRecording(false);
                        Uri uri = ((ScreenRecording) obj).getUri();
                        if (uri != null) {
                            IssueRecordingService.access$onRecordingSaved(issueRecordingService, uri);
                        } else {
                            issueRecordingService.stopSelf();
                        }
                        break;
                    default:
                        ScreenRecordingStatus screenRecordingStatus = (ScreenRecordingStatus) obj;
                        IssueRecordingService issueRecordingService2 = this.this$0;
                        if ((screenRecordingStatus instanceof ScreenRecordingStatus.Stopped) && ((ScreenRecordingStatus.Stopped) screenRecordingStatus).getReason() == 10) {
                            issueRecordingService2.issueRecordingState.setRecording(false);
                            issueRecordingService2.stopSelf();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return IssueRecordingService.this.new AnonymousClass1(continuation);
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
                Flow screenRecordings = IssueRecordingService.this.screenRecordingServiceInteractor.getScreenRecordings();
                IssueRecordingService issueRecordingService = IssueRecordingService.this;
                C03801 c03801 = new C03801(0);
                c03801.this$0 = issueRecordingService;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (screenRecordings.collect(c03801, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.recordissue.IssueRecordingService$onCreate$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return IssueRecordingService.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow status = IssueRecordingService.this.screenRecordingServiceInteractor.getStatus();
                IssueRecordingService issueRecordingService = IssueRecordingService.this;
                AnonymousClass1.C03801 c03801 = new AnonymousClass1.C03801(i2);
                c03801.this$0 = issueRecordingService;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (status.collect(c03801, this) == coroutine_suspended) {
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

    public IssueRecordingService(CoroutineScope coroutineScope, CoroutineContext coroutineContext, NotificationManager notificationManager, UserContextProvider userContextProvider, DialogTransitionAnimator dialogTransitionAnimator, PanelInteractor panelInteractor, IssueRecordingState issueRecordingState, TraceurConnection.Provider provider, IActivityManager iActivityManager, ScreenRecordingStartTimeStore screenRecordingStartTimeStore, ScreenRecordingServiceInteractor screenRecordingServiceInteractor) {
        this.mainCoroutineScope = coroutineScope;
        this.backgroundContext = coroutineContext;
        this.issueRecordingState = issueRecordingState;
        this.screenRecordingServiceInteractor = screenRecordingServiceInteractor;
        TraceurConnection traceurConnectionCreate = provider.create();
        this.traceurConnection = traceurConnectionCreate;
        this.session = new IssueRecordingServiceSession(getCoroutineScope(), coroutineContext, dialogTransitionAnimator, panelInteractor, traceurConnectionCreate, issueRecordingState, iActivityManager, notificationManager, userContextProvider, screenRecordingStartTimeStore, screenRecordingServiceInteractor);
    }

    public static final void access$onRecordingSaved(IssueRecordingService issueRecordingService, Uri uri) {
        Integer num = issueRecordingService.screenRecordingNotificationId;
        if (num != null && issueRecordingService.session.getTakeBugReport()) {
            issueRecordingService.session.share(num.intValue(), uri);
        }
        issueRecordingService.stopSelf();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        this.traceurConnection.doBind();
        return null;
    }

    @Override // com.android.systemui.screenrecord.service.ComponentService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        BuildersKt.launch$default(this.mainCoroutineScope, null, null, new AnonymousClass1(null), 3);
        BuildersKt.launch$default(this.mainCoroutineScope, null, null, new AnonymousClass2(null), 3);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        Fragment$5$$ExternalSyntheticOutline0.m("handling action: ", intent != null ? intent.getAction() : null, TAG);
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != 878925982) {
                if (iHashCode == 1829468198 && action.equals(ACTION_STOP)) {
                    this.session.stop(intent.getIntExtra(EXTRA_STOP_REASON, 0));
                    stopSelf();
                }
            } else if (action.equals(ACTION_START)) {
                int mostSignificantBits = (int) UUID.randomUUID().getMostSignificantBits();
                this.screenRecordingNotificationId = Integer.valueOf(mostSignificantBits);
                boolean booleanExtra = intent.getBooleanExtra("extra_screenRecord", false);
                IssueRecordingServiceSession issueRecordingServiceSession = this.session;
                TraceConfig defaultConfig = (TraceConfig) intent.getParcelableExtra("com.android.traceur.trace_type", TraceConfig.class);
                if (defaultConfig == null) {
                    defaultConfig = PresetTraceConfigs.getDefaultConfig();
                }
                issueRecordingServiceSession.setTraceConfig(defaultConfig);
                issueRecordingServiceSession.setTakeBugReport(intent.getBooleanExtra("extra_bugReport", false));
                issueRecordingServiceSession.setScreenRecord(booleanExtra);
                issueRecordingServiceSession.start(mostSignificantBits);
                if (!booleanExtra) {
                    return super.onStartCommand(new Intent(ACTION_SHOW_START_NOTIF), i, i2);
                }
            }
        }
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        this.traceurConnection.doUnBind();
        return super.onUnbind(intent);
    }
}
