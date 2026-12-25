package com.android.systemui.qs.tiles;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Switch;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.recordissue.IssueRecordingServiceConnection;
import com.android.systemui.recordissue.IssueRecordingServiceLegacy;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.recordissue.RecordIssueDialogDelegate;
import com.android.systemui.recordissue.TraceurConnection;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordIssueTile extends QSTileImpl {
    private final Looper backgroundLooper;
    private final Executor bgExecutor;
    private final RecordIssueDialogDelegate.Factory delegateFactory;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final IssueRecordingServiceConnection irsConnection;
    private final IssueRecordingState issueRecordingState;
    private final KeyguardDismissUtil keyguardDismissUtil;
    private final KeyguardStateController keyguardStateController;
    private final Runnable onRecordingChangeListener;
    private final PanelInteractor panelInteractor;
    private final ScreenRecordUxController screenRecordUxController;
    private final TraceurConnection traceurConnection;
    private final UserContextProvider userContextProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.RecordIssueTile$handleClick$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Object $expandable;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ RecordIssueTile this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    RecordIssueTile.access$showPrompt(this.this$0, (Expandable) this.$expandable);
                    break;
                default:
                    ((TraceurConnection) this.$expandable).getTags(this.this$0.issueRecordingState);
                    ((TraceurConnection) this.$expandable).doUnBind();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.RecordIssueTile$handleSetListening$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC15121 implements Runnable {
        public /* synthetic */ boolean $listening;
        public /* synthetic */ RecordIssueTile this$0;

        @Override // java.lang.Runnable
        public final void run() {
            boolean z = this.$listening;
            RecordIssueTile recordIssueTile = this.this$0;
            RecordIssueTile recordIssueTile2 = this.this$0;
            if (z) {
                recordIssueTile.issueRecordingState.addListener(recordIssueTile2.onRecordingChangeListener);
            } else {
                recordIssueTile.issueRecordingState.removeListener(recordIssueTile2.onRecordingChangeListener);
            }
        }
    }

    public RecordIssueTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, KeyguardDismissUtil keyguardDismissUtil, KeyguardStateController keyguardStateController, DialogTransitionAnimator dialogTransitionAnimator, PanelInteractor panelInteractor, UserContextProvider userContextProvider, IssueRecordingServiceConnection.Provider provider, TraceurConnection.Provider provider2, Executor executor, IssueRecordingState issueRecordingState, RecordIssueDialogDelegate.Factory factory, ScreenRecordUxController screenRecordUxController) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.backgroundLooper = looper;
        this.keyguardDismissUtil = keyguardDismissUtil;
        this.keyguardStateController = keyguardStateController;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.panelInteractor = panelInteractor;
        this.userContextProvider = userContextProvider;
        this.bgExecutor = executor;
        this.issueRecordingState = issueRecordingState;
        this.delegateFactory = factory;
        this.screenRecordUxController = screenRecordUxController;
        RecordIssueTile$showPrompt$1 recordIssueTile$showPrompt$1 = new RecordIssueTile$showPrompt$1(2);
        recordIssueTile$showPrompt$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onRecordingChangeListener = recordIssueTile$showPrompt$1;
        this.irsConnection = provider.create();
        TraceurConnection traceurConnectionCreate = provider2.create();
        List<Runnable> onBound = traceurConnectionCreate.getOnBound();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.$expandable = traceurConnectionCreate;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        onBound.add(anonymousClass1);
        this.traceurConnection = traceurConnectionCreate;
    }

    public static final void access$sendStartIssueRecordingServiceIntent(RecordIssueTile recordIssueTile) throws PendingIntent.CanceledException {
        Log.d(recordIssueTile.TAG, "Sending start intent for IssueRecordingServiceLegacy.");
        PendingIntent service = PendingIntent.getService(recordIssueTile.userContextProvider.getUserContext(), 2, IssueRecordingServiceLegacy.Companion.getStartIntent(recordIssueTile.userContextProvider.getUserContext(), recordIssueTile.issueRecordingState.getTraceConfig(), recordIssueTile.issueRecordingState.getRecordScreen(), recordIssueTile.issueRecordingState.getTakeBugreport()), 201326592);
        BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
        broadcastOptionsMakeBasic.setInteractive(true);
        service.send(broadcastOptionsMakeBasic.toBundle());
    }

    public static final void access$showPrompt(RecordIssueTile recordIssueTile, Expandable expandable) {
        Executor executor = recordIssueTile.bgExecutor;
        RecordIssueTile$showPrompt$1 recordIssueTile$showPrompt$1 = new RecordIssueTile$showPrompt$1(0);
        recordIssueTile$showPrompt$1.this$0 = recordIssueTile;
        VarHandle.storeStoreFence();
        executor.execute(recordIssueTile$showPrompt$1);
        RecordIssueDialogDelegate.Factory factory = recordIssueTile.delegateFactory;
        RecordIssueTile$showPrompt$1 recordIssueTile$showPrompt$12 = new RecordIssueTile$showPrompt$1(3);
        recordIssueTile$showPrompt$12.this$0 = recordIssueTile;
        VarHandle.storeStoreFence();
        SystemUIDialog systemUIDialogCreateDialog = factory.create(recordIssueTile$showPrompt$12).createDialog();
        RecordIssueTile$showPrompt$dismissAction$1 recordIssueTile$showPrompt$dismissAction$1 = new RecordIssueTile$showPrompt$dismissAction$1();
        recordIssueTile$showPrompt$dismissAction$1.$expandable = expandable;
        recordIssueTile$showPrompt$dismissAction$1.this$0 = recordIssueTile;
        recordIssueTile$showPrompt$dismissAction$1.$dialog = systemUIDialogCreateDialog;
        VarHandle.storeStoreFence();
        recordIssueTile.keyguardDismissUtil.executeWhenUnlocked(recordIssueTile$showPrompt$dismissAction$1, false, true);
    }

    public static final void access$startIssueRecordingService(RecordIssueTile recordIssueTile) {
        ScreenRecordUxController screenRecordUxController = recordIssueTile.screenRecordUxController;
        RecordIssueTile$showPrompt$1 recordIssueTile$showPrompt$1 = new RecordIssueTile$showPrompt$1(4);
        recordIssueTile$showPrompt$1.this$0 = recordIssueTile;
        VarHandle.storeStoreFence();
        RecordIssueTile$showPrompt$1 recordIssueTile$showPrompt$12 = new RecordIssueTile$showPrompt$1(5);
        recordIssueTile$showPrompt$12.this$0 = recordIssueTile;
        VarHandle.storeStoreFence();
        screenRecordUxController.startCountdown(0L, 1000L, recordIssueTile$showPrompt$1, recordIssueTile$showPrompt$12);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.qs_record_issue_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) throws PendingIntent.CanceledException {
        if (this.issueRecordingState.isRecording) {
            sendStopIssueRecordingServiceIntent();
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$expandable = expandable;
        VarHandle.storeStoreFence();
        this.mUiHandler.post(anonymousClass1);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        Executor executor = this.bgExecutor;
        RecordIssueTile$showPrompt$1 recordIssueTile$showPrompt$1 = new RecordIssueTile$showPrompt$1(1);
        recordIssueTile$showPrompt$1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(recordIssueTile$showPrompt$1);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        Executor executor = this.bgExecutor;
        RunnableC15121 runnableC15121 = new RunnableC15121();
        runnableC15121.$listening = z;
        runnableC15121.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(runnableC15121);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        if (this.issueRecordingState.isRecording) {
            booleanState.value = true;
            booleanState.state = 2;
            booleanState.forceExpandIcon = false;
            booleanState.secondaryLabel = this.mContext.getString(R.string.qs_record_issue_stop);
            booleanState.icon = QSTileImpl.maybeLoadResourceIcon(R.drawable.qs_record_issue_icon_on, this.mContext);
        } else {
            booleanState.value = false;
            booleanState.state = 1;
            booleanState.forceExpandIcon = true;
            booleanState.secondaryLabel = this.mContext.getString(R.string.qs_record_issue_start);
            booleanState.icon = QSTileImpl.maybeLoadResourceIcon(R.drawable.qs_record_issue_icon_off, this.mContext);
        }
        booleanState.label = getTileLabel();
        boolean zIsEmpty = TextUtils.isEmpty(booleanState.secondaryLabel);
        CharSequence charSequence = booleanState.label;
        if (!zIsEmpty) {
            charSequence = ((Object) charSequence) + ", " + ((Object) booleanState.secondaryLabel);
        }
        booleanState.contentDescription = charSequence;
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return Build.IS_DEBUGGABLE;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.label = getTileLabel();
        booleanState.handlesLongClick = false;
        return booleanState;
    }

    public final void sendStopIssueRecordingServiceIntent() throws PendingIntent.CanceledException {
        Log.d(this.TAG, "Sending stop intent for IssueRecordingServiceLegacy.");
        PendingIntent service = PendingIntent.getService(this.userContextProvider.getUserContext(), 2, IssueRecordingServiceLegacy.Companion.getStopIntent(this.userContextProvider.getUserContext()), 201326592);
        BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
        broadcastOptionsMakeBasic.setInteractive(true);
        service.send(broadcastOptionsMakeBasic.toBundle());
    }
}
