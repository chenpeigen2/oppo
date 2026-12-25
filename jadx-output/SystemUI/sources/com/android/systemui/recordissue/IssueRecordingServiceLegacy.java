package com.android.systemui.recordissue;

import android.app.IActivityManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.UserHandle;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.recordissue.TraceurConnection;
import com.android.systemui.screenrecord.RecordingService;
import com.android.systemui.screenrecord.RecordingServiceStrings;
import com.android.systemui.screenrecord.ScreenMediaRecorder;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.android.traceur.TraceConfig;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class IssueRecordingServiceLegacy extends RecordingService {
    private static final String CHANNEL_ID = "issue_record";
    public static final Companion Companion = new Companion();
    public static final String EXTRA_BUG_REPORT = "extra_bugReport";
    public static final String EXTRA_SCREEN_RECORD = "extra_screenRecord";
    public static final String EXTRA_SHOW_SECONDS = "extra_showSeconds";
    private static final String TAG = "IRServiceLegacy";
    private final Executor bgExecutor;
    private final IssueRecordingState issueRecordingState;
    private final IssueRecordingServiceSessionLegacy session;
    private final TraceurConnection traceurConnection;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public final Intent getStartIntent(Context context, TraceConfig traceConfig, boolean z, boolean z2) {
            return new Intent(context, (Class<?>) IssueRecordingServiceLegacy.class).setAction("com.android.systemui.screenrecord.START").putExtra("com.android.traceur.trace_type", traceConfig).putExtra("extra_screenRecord", z).putExtra("extra_bugReport", z2).putExtra("extra_showSeconds", true);
        }

        public final Intent getStopIntent(Context context) {
            return new Intent(context, (Class<?>) IssueRecordingServiceLegacy.class).setAction("com.android.systemui.screenrecord.STOP").putExtra("android.intent.extra.user_handle", context.getUserId());
        }
    }

    public IssueRecordingServiceLegacy(ScreenRecordUxController screenRecordUxController, Executor executor, Handler handler, UiEventLogger uiEventLogger, NotificationManager notificationManager, UserContextProvider userContextProvider, KeyguardDismissUtil keyguardDismissUtil, DialogTransitionAnimator dialogTransitionAnimator, PanelInteractor panelInteractor, IssueRecordingState issueRecordingState, TraceurConnection.Provider provider, IActivityManager iActivityManager, ScreenRecordingStartTimeStore screenRecordingStartTimeStore) {
        super(screenRecordUxController, executor, handler, uiEventLogger, notificationManager, userContextProvider, keyguardDismissUtil, screenRecordingStartTimeStore);
        this.bgExecutor = executor;
        this.issueRecordingState = issueRecordingState;
        TraceurConnection traceurConnectionCreate = provider.create();
        this.traceurConnection = traceurConnectionCreate;
        this.session = new IssueRecordingServiceSessionLegacy(executor, dialogTransitionAnimator, panelInteractor, traceurConnectionCreate, issueRecordingState, iActivityManager, notificationManager, userContextProvider, screenRecordingStartTimeStore);
    }

    @Override // com.android.systemui.screenrecord.RecordingService
    public String getChannelId() {
        return CHANNEL_ID;
    }

    @Override // com.android.systemui.screenrecord.RecordingService
    public String getTag() {
        return TAG;
    }

    @Override // com.android.systemui.screenrecord.RecordingService, android.app.Service
    public IBinder onBind(Intent intent) {
        this.traceurConnection.doBind();
        return null;
    }

    @Override // com.android.systemui.screenrecord.RecordingService
    public void onRecordingSaved(ScreenMediaRecorder.SavedRecording savedRecording, UserHandle userHandle) {
        if (this.session.getTakeBugReport()) {
            this.session.share(this.mNotificationId, savedRecording != null ? savedRecording.getUri() : null);
        } else {
            super.onRecordingSaved(savedRecording, userHandle);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    @Override // com.android.systemui.screenrecord.RecordingService, android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int onStartCommand(android.content.Intent r6, int r7, int r8) {
        /*
            r5 = this;
            java.lang.String r0 = r5.getTag()
            r1 = 0
            if (r6 == 0) goto Lc
            java.lang.String r2 = r6.getAction()
            goto Ld
        Lc:
            r2 = r1
        Ld:
            java.lang.String r3 = "handling action: "
            androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0.m(r3, r2, r0)
            if (r6 == 0) goto L18
            java.lang.String r1 = r6.getAction()
        L18:
            if (r1 == 0) goto La0
            int r0 = r1.hashCode()
            switch(r0) {
                case -1688140755: goto L7e;
                case -1687783248: goto L3c;
                case -470086188: goto L2d;
                case -288359034: goto L23;
                default: goto L21;
            }
        L21:
            goto La0
        L23:
            java.lang.String r0 = "com.android.systemui.screenrecord.STOP_FROM_NOTIF"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L36
            goto La0
        L2d:
            java.lang.String r0 = "com.android.systemui.screenrecord.STOP"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L36
            goto La0
        L36:
            com.android.systemui.recordissue.IssueRecordingServiceSessionLegacy r0 = r5.session
            r0.stop()
            goto La0
        L3c:
            java.lang.String r0 = "com.android.systemui.screenrecord.START"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L45
            goto La0
        L45:
            java.lang.String r0 = "extra_screenRecord"
            r1 = 0
            boolean r0 = r6.getBooleanExtra(r0, r1)
            com.android.systemui.recordissue.IssueRecordingServiceSessionLegacy r2 = r5.session
            java.lang.String r3 = "com.android.traceur.trace_type"
            java.lang.Class<com.android.traceur.TraceConfig> r4 = com.android.traceur.TraceConfig.class
            java.lang.Object r3 = r6.getParcelableExtra(r3, r4)
            com.android.traceur.TraceConfig r3 = (com.android.traceur.TraceConfig) r3
            if (r3 != 0) goto L5e
            com.android.traceur.TraceConfig r3 = com.android.traceur.PresetTraceConfigs.getDefaultConfig()
        L5e:
            r2.setTraceConfig(r3)
            java.lang.String r3 = "extra_bugReport"
            boolean r1 = r6.getBooleanExtra(r3, r1)
            r2.setTakeBugReport(r1)
            r2.setScreenRecord(r0)
            r2.start()
            if (r0 != 0) goto La0
            android.content.Intent r6 = new android.content.Intent
            java.lang.String r0 = "com.android.systemui.screenrecord.START_NOTIF"
            r6.<init>(r0)
            int r5 = super.onStartCommand(r6, r7, r8)
            return r5
        L7e:
            java.lang.String r0 = "com.android.systemui.screenrecord.SHARE"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L87
            goto La0
        L87:
            com.android.systemui.recordissue.IssueRecordingServiceSessionLegacy r7 = r5.session
            java.lang.String r8 = "notification_id"
            int r5 = r5.mNotificationId
            int r5 = r6.getIntExtra(r8, r5)
            java.lang.String r8 = "extra_path"
            java.lang.Class<android.net.Uri> r0 = android.net.Uri.class
            java.lang.Object r6 = r6.getParcelableExtra(r8, r0)
            android.net.Uri r6 = (android.net.Uri) r6
            r7.share(r5, r6)
            r5 = 1
            return r5
        La0:
            int r5 = super.onStartCommand(r6, r7, r8)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.recordissue.IssueRecordingServiceLegacy.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        this.traceurConnection.doUnBind();
        return super.onUnbind(intent);
    }

    @Override // com.android.systemui.screenrecord.RecordingService
    public RecordingServiceStrings provideRecordingServiceStrings() {
        return new IrsStringsLegacy(getResources());
    }
}
