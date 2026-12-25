package com.oplus.systemui.qs.tiles;

import android.app.ActivityManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Switch;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.UserSettingObserver;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.FlashlightTile;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.policy.FlashlightController;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$$ExternalSyntheticLambda0;
import com.android.systemui.util.settings.SystemSettings;
import com.oplus.systemui.OplusVibrateHelper;
import com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoManager;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;
import com.oplus.systemui.qs.detail.flashlight.FlashlightDetailCommandDispatcher;
import com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailProvider;
import com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusFlashlightTile extends FlashlightTile {
    private final FlashlightDetailCommandDispatcher commandDispatcher;
    private final SysUIViewDialogInteractor dialogInteractor;
    private final OplusFlashlightTile$flashlightAvailableObserver$1 flashlightAvailableObserver;
    private final FlashlightController mFlashlightController;
    private final OplusQSFlashlightDetailProvider mFlashlightDialog;
    private final OplusSeparateNotificationAndQSEx separateNotificationAndQSEx;
    private final OplusVibrateHelper vibrateHelper;
    private final SysUIViewDialogInteractor viewDialogInteractor;
    private final FlashlightDetailViewModel.Factory viewModelFactory;

    /* JADX WARN: Type inference failed for: r15v1, types: [com.oplus.systemui.qs.tiles.OplusFlashlightTile$flashlightAvailableObserver$1] */
    public OplusFlashlightTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, final SystemSettings systemSettings, SysUIViewDialogInteractor sysUIViewDialogInteractor, FlashlightController flashlightController, FlashlightDetailViewModel.Factory factory, FlashlightDetailCommandDispatcher flashlightDetailCommandDispatcher, SysUIViewDialogInteractor sysUIViewDialogInteractor2, OplusSeparateNotificationAndQSEx oplusSeparateNotificationAndQSEx, OplusVibrateHelper oplusVibrateHelper) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger, flashlightController);
        this.dialogInteractor = sysUIViewDialogInteractor;
        this.mFlashlightController = flashlightController;
        this.viewModelFactory = factory;
        this.commandDispatcher = flashlightDetailCommandDispatcher;
        this.viewDialogInteractor = sysUIViewDialogInteractor2;
        this.separateNotificationAndQSEx = oplusSeparateNotificationAndQSEx;
        this.vibrateHelper = oplusVibrateHelper;
        final QSTileImpl.H h = this.mHandler;
        final int userId = qSHost.getUserContext().getUserId();
        this.flashlightAvailableObserver = new UserSettingObserver(systemSettings, h, userId) { // from class: com.oplus.systemui.qs.tiles.OplusFlashlightTile$flashlightAvailableObserver$1
            @Override // com.android.systemui.qs.UserSettingObserver
            public final void handleValueChanged(int i, boolean z) {
                this.refreshState(null);
                if (this.separateNotificationAndQSEx.enableSeparateNotificationAndQS() && this.mFlashlightDialog.isShowing()) {
                    this.dialogInteractor.dismissDialog("instant");
                }
            }
        };
        this.mFlashlightDialog = new OplusQSFlashlightDetailProvider(this.mContext, factory);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_flashlight_inactive);
    }

    @Override // com.android.systemui.qs.tiles.FlashlightTile, com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.state_button_flashlight);
    }

    @Override // com.android.systemui.qs.tiles.FlashlightTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        if (ActivityManager.isUserAMonkey()) {
            return;
        }
        QSTile.State state = this.mState;
        if (((QSTile.BooleanState) state).state == 0) {
            shouldTipsWhenUnavailable();
            return;
        }
        boolean z = !((QSTile.BooleanState) state).value;
        refreshState(Boolean.valueOf(z));
        this.commandDispatcher.setFlashlightEnable(z);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        setListening(false);
        ((FlashlightControllerImpl) this.mFlashlightController).removeCallback(this);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        ((FlashlightControllerImpl) this.mFlashlightController).addCallback(this);
        setListening(true);
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isFlavorOneDevice()) {
            ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getOplusFlashLightControllerEx().setFlashLightContrller(this.mFlashlightController);
        }
    }

    @Override // com.android.systemui.qs.tiles.FlashlightTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleLongClick(Expandable expandable) {
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->handleLongClick()", "SystemUi--QuickSettings");
        }
        if (!((FlashlightControllerImpl) this.mFlashlightController).mLevelAdjustSupport || ActivityManager.isUserAMonkey()) {
            handleClick(expandable);
            return;
        }
        if (((QSTile.BooleanState) this.mState).state == 0) {
            shouldTipsWhenUnavailable();
            handleClick(expandable);
        } else {
            this.mFlashlightDialog.setExpandableView(expandable != null ? expandable.getView() : null);
            this.viewDialogInteractor.showDialog(this.mFlashlightDialog);
            QsStatisticUtil.collectQsFlashlightSecondDialogEvent(this.mContext, QsStatisticUtil.EVENT_ENTER_FLASHLIGHT_SECONDARY_DIALOG_BY_LONG_PRESS);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleSecondaryClick(Expandable expandable) {
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->handleSecondaryClick()", "SystemUi--QuickSettings");
        }
        if (!((FlashlightControllerImpl) this.mFlashlightController).mLevelAdjustSupport || ActivityManager.isUserAMonkey()) {
            return;
        }
        if (((QSTile.BooleanState) this.mState).state == 0) {
            shouldTipsWhenUnavailable();
            return;
        }
        if (!QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_QS_TILE_FLASHLIGHT)) {
            this.mFlashlightDialog.setExpandableView(expandable != null ? expandable.getView() : null);
            this.viewDialogInteractor.showDialog(this.mFlashlightDialog);
            QsStatisticUtil.collectQsFlashlightSecondDialogEvent(this.mContext, QsStatisticUtil.EVENT_ENTER_FLASHLIGHT_SECONDARY_DIALOG);
        } else {
            String str2 = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str2, "-->handleSecondaryClick isFastClick", "SystemUi--QuickSettings");
            }
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (z) {
            FlashlightControllerImpl flashlightControllerImpl = (FlashlightControllerImpl) this.mFlashlightController;
            if (flashlightControllerImpl.mCameraId.get() == null) {
                flashlightControllerImpl.useNoLazy = true;
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_QS, "FlashlightController", "initCamera: ");
                }
                Executor executor = flashlightControllerImpl.mExecutor;
                FlashlightControllerImpl$$ExternalSyntheticLambda0 flashlightControllerImpl$$ExternalSyntheticLambda0 = new FlashlightControllerImpl$$ExternalSyntheticLambda0(2);
                flashlightControllerImpl$$ExternalSyntheticLambda0.f$0 = flashlightControllerImpl;
                VarHandle.storeStoreFence();
                executor.execute(flashlightControllerImpl$$ExternalSyntheticLambda0);
            }
        }
    }

    @Override // com.android.systemui.qs.tiles.FlashlightTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        booleanState.label = this.mHost.getContext().getString(R.string.state_button_flashlight);
        booleanState.secondaryLabel = "";
        booleanState.stateDescription = "";
        booleanState.dualTarget = ((FlashlightControllerImpl) this.mFlashlightController).mLevelAdjustSupport;
        boolean z = getValue() == 1;
        if (((FlashlightControllerImpl) this.mFlashlightController).isAvailable() && !z) {
            if (!(obj instanceof Boolean)) {
                booleanState.value = ((FlashlightControllerImpl) this.mFlashlightController).isEnabled();
            } else if (obj.equals(Boolean.valueOf(booleanState.value))) {
                return;
            } else {
                booleanState.value = ((Boolean) obj).booleanValue();
            }
            booleanState.icon = QSTileImpl.ResourceIcon.get(booleanState.value ? R.drawable.status_bar_qs_flashlight_active : R.drawable.status_bar_qs_flashlight_inactive);
            if (((OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class)).enableSeparateNotificationAndQS()) {
                booleanState.labelDesc = this.mContext.getString(R.string.oplus_qs_status_subtitle_open);
            } else {
                booleanState.labelDesc = "";
            }
            booleanState.contentDescription = this.mContext.getString(R.string.quick_settings_flashlight_label);
            booleanState.expandedAccessibilityClassName = Switch.class.getName();
            booleanState.state = booleanState.value ? 2 : 1;
            return;
        }
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            boolean zIsAvailable = ((FlashlightControllerImpl) this.mFlashlightController).isAvailable();
            StringBuilder sb = new StringBuilder("handleUpdateState: torch available is ");
            sb.append(zIsAvailable);
            sb.append(", flashlight available[settings] is ");
            sb.append(!z);
            sbM16m.append(sb.toString());
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_flashlight_unavailable);
        String string = this.mContext.getString(R.string.quick_settings_flashlight_camera_in_use);
        booleanState.secondaryLabel = string;
        booleanState.stateDescription = string;
        booleanState.state = 0;
    }

    @Override // com.android.systemui.qs.tiles.FlashlightTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUserSwitch(int i) {
        setUserId(i);
    }

    @Override // com.android.systemui.qs.tiles.FlashlightTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.lottiePrefix = "qs_flashlight_lottie";
        booleanState.lottieSupport = 16;
        booleanState.toggleable = true;
        booleanState.colorfulConfig = QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_VIOLET_COLOR;
        return booleanState;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public void preloadForSecondaryClick(Expandable expandable) {
        this.mFlashlightDialog.prepareFlashLightDetailView();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public void releasePreloadedForSecondaryClick(Expandable expandable) {
        if (this.mFlashlightDialog.isShowing()) {
            return;
        }
        this.mFlashlightDialog.releaseFlashLightDetailView();
    }

    @Override // com.android.systemui.qs.tiles.FlashlightTile
    public void setFlashlightLevel(int i) {
        QsStatisticUtil.collectQsFlashlightSecondDialogEvent(this.mContext, QsStatisticUtil.EVENT_CHANGE_FLASHLIGHT_LEVEL);
    }

    public final void shouldTipsWhenUnavailable() {
        if (this.separateNotificationAndQSEx.enableSeparateNotificationAndQS()) {
            String string = this.mContext.getString(getValue() == 1 ? R.string.qs_flashlight_unavailable_when_high_temperature : R.string.qs_flashlight_unavailable_when_camera_in_use);
            String str = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
                sbM16m.append("show flashlight temporarily info text = " + string);
                Log.d("SystemUi--QuickSettings", sbM16m.toString());
            }
            TemporarilyInfoManager.Companion.getInstance().show(string, null, "flashUnavailable", new TemporarilyInfoManager.InfoShowStyle(QsColorUtil.getFooterTextColor(this.mContext), 11));
        }
    }
}
