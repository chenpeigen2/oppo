package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.Switch;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.screenrecord.ScreenRecordLegacyUxControllerImpl;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.screenrecord.data.model.ScreenRecordModel;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ScreenRecordTile extends QSTileImpl implements ScreenRecordUxController.StateChangeCallback {
    public final ScreenRecordUxController mController;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public final KeyguardDismissUtil mKeyguardDismissUtil;
    public final KeyguardStateController mKeyguardStateController;
    public final MediaProjectionMetricsLogger mMediaProjectionMetricsLogger;
    public long mMillisUntilFinished;
    public final PanelInteractor mPanelInteractor;
    public final ScreenCaptureRecordFeaturesInteractor mScreenCaptureRecordFeaturesInteractor;
    public final ScreenCaptureUiInteractor mScreenCaptureUiInteractor;
    public final ScreenRecordingServiceInteractor mScreenRecordingServiceInteractor;
    public final UserContextProvider mUserContextProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Callback implements ScreenRecordUxController.StateChangeCallback {
        public /* synthetic */ ScreenRecordTile this$0;

        @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
        public final void onCountdown(long j) {
            ScreenRecordTile screenRecordTile = this.this$0;
            screenRecordTile.mMillisUntilFinished = j;
            screenRecordTile.refreshState(null);
        }

        @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
        public final void onCountdownEnd() {
            this.this$0.refreshState(null);
        }

        @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
        public final void onRecordingEnd() {
            this.this$0.refreshState(null);
        }

        @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
        public final void onRecordingStart() {
            this.this$0.refreshState(null);
        }
    }

    public ScreenRecordTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, FeatureFlags featureFlags, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, ScreenRecordUxController screenRecordUxController, KeyguardDismissUtil keyguardDismissUtil, KeyguardStateController keyguardStateController, DialogTransitionAnimator dialogTransitionAnimator, PanelInteractor panelInteractor, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, ScreenCaptureUiInteractor screenCaptureUiInteractor, UserContextProvider userContextProvider, ScreenRecordingServiceInteractor screenRecordingServiceInteractor, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        Callback callback = new Callback();
        callback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMillisUntilFinished = 0L;
        this.mController = screenRecordUxController;
        screenRecordUxController.getClass();
        screenRecordUxController.observe(getLifecycle(), callback);
        this.mKeyguardDismissUtil = keyguardDismissUtil;
        this.mKeyguardStateController = keyguardStateController;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mPanelInteractor = panelInteractor;
        this.mMediaProjectionMetricsLogger = mediaProjectionMetricsLogger;
        this.mScreenCaptureUiInteractor = screenCaptureUiInteractor;
        this.mUserContextProvider = userContextProvider;
        this.mScreenRecordingServiceInteractor = screenRecordingServiceInteractor;
        this.mScreenCaptureRecordFeaturesInteractor = screenCaptureRecordFeaturesInteractor;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_screen_record_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        boolean shouldShowNewRecordingToolbar = this.mScreenCaptureRecordFeaturesInteractor.getShouldShowNewRecordingToolbar();
        Handler handler = this.mUiHandler;
        if (shouldShowNewRecordingToolbar) {
            ScreenRecordingServiceInteractor screenRecordingServiceInteractor = this.mScreenRecordingServiceInteractor;
            if (!(screenRecordingServiceInteractor.getStatus().getValue() instanceof ScreenRecordingStatus.Stopped)) {
                screenRecordingServiceInteractor.stopRecording(5);
                return;
            }
            ScreenRecordTile$$ExternalSyntheticLambda0 screenRecordTile$$ExternalSyntheticLambda0 = new ScreenRecordTile$$ExternalSyntheticLambda0(0);
            screenRecordTile$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(screenRecordTile$$ExternalSyntheticLambda0);
            return;
        }
        ScreenRecordTile$$ExternalSyntheticLambda1 screenRecordTile$$ExternalSyntheticLambda1 = new ScreenRecordTile$$ExternalSyntheticLambda1();
        screenRecordTile$$ExternalSyntheticLambda1.f$0 = this;
        screenRecordTile$$ExternalSyntheticLambda1.f$1 = expandable;
        VarHandle.storeStoreFence();
        ScreenRecordLegacyUxControllerImpl screenRecordLegacyUxControllerImpl = (ScreenRecordLegacyUxControllerImpl) this.mController;
        if (screenRecordLegacyUxControllerImpl.isStarting()) {
            Log.d("ScreenRecordTile", "Cancelling countdown");
            screenRecordLegacyUxControllerImpl.cancelCountdown$1();
        } else if (screenRecordLegacyUxControllerImpl.isRecording()) {
            screenRecordLegacyUxControllerImpl.stopRecording(5);
        } else {
            handler.post(screenRecordTile$$ExternalSyntheticLambda1);
        }
        refreshState(null);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        ScreenRecordLegacyUxControllerImpl screenRecordLegacyUxControllerImpl = (ScreenRecordLegacyUxControllerImpl) this.mController;
        boolean zIsStarting = screenRecordLegacyUxControllerImpl.isStarting();
        boolean zIsRecording = screenRecordLegacyUxControllerImpl.isRecording();
        booleanState.value = zIsRecording || zIsStarting;
        booleanState.state = (zIsRecording || zIsStarting) ? 2 : 1;
        booleanState.label = this.mContext.getString(R.string.quick_settings_screen_record_label);
        booleanState.icon = QSTileImpl.maybeLoadResourceIcon(booleanState.value ? R.drawable.qs_screen_record_icon_on : R.drawable.qs_screen_record_icon_off, this.mContext);
        booleanState.forceExpandIcon = booleanState.state == 1;
        booleanState.expandedAccessibilityClassName = Button.class.getName();
        if (zIsRecording) {
            booleanState.secondaryLabel = this.mContext.getString(R.string.quick_settings_screen_record_stop);
            booleanState.expandedAccessibilityClassName = Switch.class.getName();
        } else if (zIsStarting) {
            ScreenRecordModel.Starting.Companion companion = ScreenRecordModel.Starting.Companion;
            long j = this.mMillisUntilFinished;
            companion.getClass();
            booleanState.secondaryLabel = String.format("%d...", Integer.valueOf((int) Math.floorDiv(j + 500, 1000)));
        } else {
            booleanState.secondaryLabel = this.mContext.getString(R.string.quick_settings_screen_record_start);
        }
        booleanState.contentDescription = TextUtils.isEmpty(booleanState.secondaryLabel) ? booleanState.label : TextUtils.concat(booleanState.label, ", ", booleanState.secondaryLabel);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.label = this.mContext.getString(R.string.quick_settings_screen_record_label);
        booleanState.handlesLongClick = false;
        return booleanState;
    }
}
