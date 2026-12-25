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
import com.android.systemui.settings.UserContextProvider;
import com.android.traceur.PresetTraceConfigs;
import com.android.traceur.TraceConfig;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IssueRecordingServiceSessionLegacy {
    private final Executor bgExecutor;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final IActivityManager iActivityManager;
    private final IssueRecordingState issueRecordingState;
    private final NotificationManager notificationManager;
    private final PanelInteractor panelInteractor;
    public boolean screenRecord;
    private final ScreenRecordingStartTimeStore startTimeStore;
    public boolean takeBugReport;
    public TraceConfig traceConfig = PresetTraceConfigs.getDefaultConfig();
    private final TraceurConnection traceurConnection;
    private final UserContextProvider userContextProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.recordissue.IssueRecordingServiceSessionLegacy$share$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ int $notificationId;
        public /* synthetic */ Uri $screenRecording;
        public /* synthetic */ IssueRecordingServiceSessionLegacy this$0;

        @Override // java.lang.Runnable
        public final void run() throws RemoteException {
            Uri fileUri;
            this.this$0.notificationManager.cancelAsUser(null, this.$notificationId, new UserHandle(this.this$0.userContextProvider.getUserContext().getUserId()));
            ArrayList arrayList = new ArrayList();
            Uri uri = this.$screenRecording;
            IssueRecordingServiceSessionLegacy issueRecordingServiceSessionLegacy = this.this$0;
            if (uri != null) {
                arrayList.add(uri);
            }
            if (issueRecordingServiceSessionLegacy.getTraceConfig().getWinscope() && issueRecordingServiceSessionLegacy.getScreenRecord() && (fileUri = issueRecordingServiceSessionLegacy.startTimeStore.getFileUri(issueRecordingServiceSessionLegacy.userContextProvider.getUserContext())) != null) {
                arrayList.add(fileUri);
            }
            boolean takeBugReport = this.this$0.getTakeBugReport();
            IssueRecordingServiceSessionLegacy issueRecordingServiceSessionLegacy2 = this.this$0;
            if (!takeBugReport) {
                issueRecordingServiceSessionLegacy2.traceurConnection.shareTraces(arrayList);
                return;
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                issueRecordingServiceSessionLegacy2.userContextProvider.getUserContext().grantUriPermission(ClipboardOverlaySuppressionControllerImpl.SHELL_PACKAGE, (Uri) obj, 1);
            }
            this.this$0.iActivityManager.requestBugReportWithExtraAttachments(arrayList);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.recordissue.IssueRecordingServiceSessionLegacy$stop$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC15311 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ IssueRecordingServiceSessionLegacy this$0;

        public /* synthetic */ RunnableC15311(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() throws RemoteException {
            switch (this.$r8$classId) {
                case 0:
                    if (this.this$0.getTraceConfig().getLongTrace()) {
                        Settings.Global.putInt(this.this$0.userContextProvider.getUserContext().getContentResolver(), "should_notify_trace_session_ended", 0);
                    }
                    this.this$0.traceurConnection.stopTracing();
                    this.this$0.issueRecordingState.setRecording(false);
                    break;
                default:
                    this.this$0.traceurConnection.startTracing(this.this$0.getTraceConfig());
                    this.this$0.issueRecordingState.setRecording(true);
                    break;
            }
        }
    }

    public IssueRecordingServiceSessionLegacy(Executor executor, DialogTransitionAnimator dialogTransitionAnimator, PanelInteractor panelInteractor, TraceurConnection traceurConnection, IssueRecordingState issueRecordingState, IActivityManager iActivityManager, NotificationManager notificationManager, UserContextProvider userContextProvider, ScreenRecordingStartTimeStore screenRecordingStartTimeStore) {
        this.bgExecutor = executor;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.panelInteractor = panelInteractor;
        this.traceurConnection = traceurConnection;
        this.issueRecordingState = issueRecordingState;
        this.iActivityManager = iActivityManager;
        this.notificationManager = notificationManager;
        this.userContextProvider = userContextProvider;
        this.startTimeStore = screenRecordingStartTimeStore;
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
        Executor executor = this.bgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$notificationId = i;
        anonymousClass1.$screenRecording = uri;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
        this.dialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
        ((PanelInteractorImpl) this.panelInteractor).collapsePanels();
    }

    public final void start() {
        Executor executor = this.bgExecutor;
        RunnableC15311 runnableC15311 = new RunnableC15311(1);
        runnableC15311.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(runnableC15311);
    }

    public final void stop() {
        Executor executor = this.bgExecutor;
        RunnableC15311 runnableC15311 = new RunnableC15311(0);
        runnableC15311.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(runnableC15311);
    }
}
