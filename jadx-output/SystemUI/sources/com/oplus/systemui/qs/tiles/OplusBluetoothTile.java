package com.oplus.systemui.qs.tiles;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tile.QSTileEx;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.BluetoothTile;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.policy.BluetoothController;
import com.android.systemui.statusbar.policy.BluetoothControllerImpl;
import com.oplus.systemui.qs.base.dialog.OplusQSDetailItems;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor;
import com.oplus.systemui.qs.receiver.BluetoothStateReceiver;
import com.oplus.sysuiinlineview.host.SysUiInlineViewHost;
import com.oplus.sysuiinlineview.host.controller.SysUiInlineHostViewController;
import com.oplus.sysuiinlineview.host.view.SysUiInlineHostView;
import com.oplusos.systemui.common.inline.SystemUIInlineViewHelper;
import com.oplusos.systemui.common.inline.SystemUIInlineViewHelper$configBluetoothDetailView$1;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusBluetoothTile extends BluetoothTile implements IReceiverListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final AnonymousClass1 mCallback;
    public final OplusQSDetailInteractor mDetailInteractor;
    public final PanelInteractor mPanelInteractor;
    public final OplusBluetoothTile$$ExternalSyntheticLambda0 mRecheckRunnable;
    public final UserTracker mUserTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.OplusBluetoothTile$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements BluetoothController.Callback {
        public /* synthetic */ OplusBluetoothTile this$0;

        @Override // com.android.systemui.statusbar.policy.BluetoothController.Callback
        public final void onBluetoothDevicesChanged() {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "OplusBluetoothTile", "onBluetoothDevicesChanged");
            }
            this.this$0.refreshState(null);
        }

        @Override // com.android.systemui.statusbar.policy.BluetoothController.Callback
        public final void onBluetoothStateChange(boolean z) {
            OplusBluetoothTile oplusBluetoothTile = this.this$0;
            boolean zIsShowing = oplusBluetoothTile.mDetailInteractor.isShowing();
            int bluetoothState = oplusBluetoothTile.mController.getBluetoothState();
            if (LogUtil.getNormalDebug()) {
                ClipboardOverlayView$$ExternalSyntheticOutline0.m(bluetoothState, LogUtil.TAG_QS, "OplusBluetoothTile", TextFieldImplKt$$ExternalSyntheticOutline0.m("onBluetoothStateChange: enabled=", ",", ",", z, zIsShowing));
            }
            oplusBluetoothTile.onFwStateChanged(QSTileEx.mapToUiState(z));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ColorBluetoothDetailAdapter implements DetailAdapter, OplusQSDetailItems.Callback {
        public /* synthetic */ OplusBluetoothTile this$0;

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
            OplusBluetoothTile oplusBluetoothTile = this.this$0;
            SysUiInlineViewHost bluetoothDetailHost = SystemUIInlineViewHelper.getBluetoothDetailHost(context, oplusBluetoothTile.mUserTracker.getUserHandle());
            SysUiInlineHostView sysUiInlineHostViewBuildHostView = bluetoothDetailHost != null ? bluetoothDetailHost.buildHostView(context, viewGroup, z) : null;
            SysUiInlineHostViewController controller = sysUiInlineHostViewBuildHostView != null ? sysUiInlineHostViewBuildHostView.getController() : null;
            Bundle baseExtras = controller != null ? controller.getBaseExtras() : null;
            if (baseExtras != null) {
                SystemUIInlineViewHelper.setQSDetailOldDarkTheme(baseExtras, oplusBluetoothTile.mDetailInteractor.isDarkTheme());
                SystemUIInlineViewHelper.setQSDetailOldThirdTheme(baseExtras, QsColorUtil.isGlobalThemeApplied(context));
                baseExtras.putBoolean(SystemUIInlineViewHelper.BUNDLE_KEY_IS_SUPPORT_LIGHT, BaseQSResPool.isSupportSpotLight());
            }
            return sysUiInlineHostViewBuildHostView;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public DetailAdapter.DetailHeightType getDetailHeightType() {
            return DetailAdapter.DetailHeightType.IMMUTABLE_ONE;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public int getMetricsCategory() {
            return 150;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Intent getSettingsIntent() {
            int i = OplusBluetoothTile.$r8$clinit;
            return BluetoothTile.BLUETOOTH_SETTINGS;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public String getTag() {
            return "bt";
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public CharSequence getTitle() {
            OplusBluetoothTile oplusBluetoothTile = this.this$0;
            int i = OplusBluetoothTile.$r8$clinit;
            return oplusBluetoothTile.mContext.getString(R.string.quick_settings_bluetooth_label);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Boolean getToggleState() {
            OplusBluetoothTile oplusBluetoothTile = this.this$0;
            int i = OplusBluetoothTile.$r8$clinit;
            return Boolean.valueOf(((QSTile.BooleanState) oplusBluetoothTile.mState).value);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final boolean hasFooterDivider() {
            return true;
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.Callback
        public final void onDetailItemClick(OplusQSDetailItems.Item item) {
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.Callback
        public final void onDetailItemDisconnect(OplusQSDetailItems.Item item) {
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public void setToggleState(boolean z) {
            OplusBluetoothTile oplusBluetoothTile = this.this$0;
            OplusBluetoothTile$$ExternalSyntheticLambda0 oplusBluetoothTile$$ExternalSyntheticLambda0 = oplusBluetoothTile.mRecheckRunnable;
            QSTileEx.UiState uiStateMapToUiState = QSTileEx.mapToUiState(z);
            int i = OplusBluetoothTile.$r8$clinit;
            oplusBluetoothTile.onDetailToggle(uiStateMapToUiState);
            QSTileImpl.H h = oplusBluetoothTile.mHandler;
            if (z) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_QS, "OplusBluetoothTile", "stopRecheckGuardTimer");
                }
                if (h.hasCallbacks(oplusBluetoothTile$$ExternalSyntheticLambda0)) {
                    h.removeCallbacks(oplusBluetoothTile$$ExternalSyntheticLambda0);
                    return;
                }
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "OplusBluetoothTile", "startRecheckGuardTimer");
            }
            if (h.hasCallbacks(oplusBluetoothTile$$ExternalSyntheticLambda0)) {
                h.removeCallbacks(oplusBluetoothTile$$ExternalSyntheticLambda0);
            }
            h.postDelayed(oplusBluetoothTile$$ExternalSyntheticLambda0, 2000L);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final boolean turnOnSwitchWhenAttach() {
            return true;
        }
    }

    public OplusBluetoothTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, BluetoothController bluetoothController, FeatureFlags featureFlags, Lazy lazy, PanelInteractor panelInteractor, UserTracker userTracker, OplusQSDetailInteractor.Factory factory) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger, bluetoothController, featureFlags, lazy);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = anonymousClass1;
        OplusBluetoothTile$$ExternalSyntheticLambda0 oplusBluetoothTile$$ExternalSyntheticLambda0 = new OplusBluetoothTile$$ExternalSyntheticLambda0();
        oplusBluetoothTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRecheckRunnable = oplusBluetoothTile$$ExternalSyntheticLambda0;
        this.mUserTracker = userTracker;
        BluetoothStateReceiver bluetoothStateReceiver = BluetoothStateReceiver.INSTANCE;
        bluetoothStateReceiver.register(this.mContext, UserHandle.ALL, (Handler) null);
        bluetoothStateReceiver.addListener(this);
        this.mPanelInteractor = panelInteractor;
        SystemUIInlineViewHelper systemUIInlineViewHelper = SystemUIInlineViewHelper.INSTANCE;
        SystemUIInlineViewHelper.setComponentProvider("oplus.inlineui.category.QS_DETAIL_BLUETOOTH", SystemUIInlineViewHelper$configBluetoothDetailView$1.INSTANCE);
        SystemUIInlineViewHelper.setViewFactory$default("oplus.inlineui.category.QS_DETAIL_BLUETOOTH");
        ColorBluetoothDetailAdapter colorBluetoothDetailAdapter = new ColorBluetoothDetailAdapter();
        colorBluetoothDetailAdapter.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDetailInteractor = factory.create(colorBluetoothDetailAdapter);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_bluetooth_inactive);
    }

    @Override // com.android.systemui.qs.tiles.BluetoothTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_QS, "OplusBluetoothTile", new StringBuilder("handleClick: mState.value="), ((QSTile.BooleanState) this.mState).value);
        boolean z = !((QSTile.BooleanState) this.mState).value;
        OplusBluetoothTile$$ExternalSyntheticLambda1 oplusBluetoothTile$$ExternalSyntheticLambda1 = new OplusBluetoothTile$$ExternalSyntheticLambda1();
        oplusBluetoothTile$$ExternalSyntheticLambda1.f$0 = this;
        oplusBluetoothTile$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        this.mHandler.post(oplusBluetoothTile$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        ((BluetoothControllerImpl) this.mController).removeCallback(this.mCallback);
        BluetoothStateReceiver bluetoothStateReceiver = BluetoothStateReceiver.INSTANCE;
        bluetoothStateReceiver.removeListener(this);
        bluetoothStateReceiver.unregister(this.mContext);
        super.handleDestroy();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        ((BluetoothControllerImpl) this.mController).addCallback(this.mCallback);
    }

    @Override // com.android.systemui.qs.tiles.BluetoothTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSecondaryClick(Expandable expandable) {
        if (!((BluetoothControllerImpl) this.mController).canConfigBluetooth()) {
            this.mActivityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.BLUETOOTH_SETTINGS"), 0);
        } else if (SystemUIInlineViewHelper.isSupportBluetoothDetail(this.mContext)) {
            this.mDetailInteractor.show(expandable != null ? expandable.getView() : null);
        } else {
            handleLongClick(expandable);
        }
    }

    @Override // com.android.systemui.qs.tiles.BluetoothTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        boolean zEquals = QSTileEx.UiState.OFF.equals(obj);
        BluetoothController bluetoothController = this.mController;
        boolean z = !zEquals && (QSTileEx.UiState.ON.equals(obj) || ((BluetoothControllerImpl) bluetoothController).mEnabled);
        if (booleanState.value != z) {
            this.mDetailInteractor.updateSwitchState(z);
        }
        int i = ((BluetoothControllerImpl) bluetoothController).mConnectionState;
        boolean z2 = i == 2;
        boolean z3 = i == 1;
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("uiState=");
            sb.append(obj);
            sb.append(" enabled=");
            sb.append(z);
            sb.append(" connected=");
            LogUtil.d(LogUtil.TAG_QS, "OplusBluetoothTile", KeyguardLogger$$ExternalSyntheticOutline0.m(sb, z2, " connecting=", z3));
        }
        booleanState.dualTarget = true;
        booleanState.value = z;
        booleanState.label = this.mContext.getString(R.string.quick_settings_bluetooth_label);
        booleanState.secondaryLabel = TextUtils.emptyIfNull(getSecondaryLabel(z, z3, z2, false, false));
        booleanState.labelDesc = TextUtils.emptyIfNull(getSecondaryLabel(z, z3, z2, false, true));
        if (z) {
            if (z2) {
                if (!TextUtils.isEmpty(bluetoothController.getConnectedDeviceName())) {
                    booleanState.label = bluetoothController.getConnectedDeviceName();
                    if (((OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class)).enableSeparateNotificationAndQS()) {
                        booleanState.labelDesc = this.mContext.getString(R.string.quick_settings_connected);
                    } else {
                        booleanState.labelDesc = booleanState.label;
                    }
                }
                booleanState.contentDescription = this.mContext.getString(R.string.accessibility_bluetooth_name, booleanState.label) + ", " + ((Object) booleanState.secondaryLabel);
            } else {
                booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_bluetooth) + "," + this.mContext.getString(R.string.accessibility_not_connected);
                if (((OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class)).enableSeparateNotificationAndQS()) {
                    booleanState.labelDesc = this.mContext.getString(R.string.oplus_qs_status_subtitle_open);
                }
            }
            booleanState.state = 2;
        } else {
            booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_bluetooth);
            booleanState.state = 1;
        }
        if (booleanState.value) {
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_bluetooth_active);
        } else {
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_bluetooth_inactive);
        }
        booleanState.dualLabelContentDescription = this.mContext.getResources().getString(R.string.accessibility_quick_settings_open_settings, getTileLabel());
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean handleUserOperation(Object obj) {
        LogUtil.i(LogUtil.TAG_QS, "OplusBluetoothTile", "handleUserOperation: operation=" + obj);
        boolean zEquals = QSTileEx.UiState.ON.equals(obj);
        OplusBluetoothTile$$ExternalSyntheticLambda1 oplusBluetoothTile$$ExternalSyntheticLambda1 = new OplusBluetoothTile$$ExternalSyntheticLambda1();
        oplusBluetoothTile$$ExternalSyntheticLambda1.f$0 = this;
        oplusBluetoothTile$$ExternalSyntheticLambda1.f$1 = zEquals;
        VarHandle.storeStoreFence();
        this.mHandler.post(oplusBluetoothTile$$ExternalSyntheticLambda1);
        return true;
    }

    @Override // com.android.systemui.qs.tiles.BluetoothTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.lottiePrefix = "qs_bluetooth_lottie";
        booleanState.lottieSupport = 17;
        booleanState.toggleable = true;
        booleanState.colorfulConfig = QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_BLUE_COLOR;
        return booleanState;
    }

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, "OplusBluetoothTile", "Receive: " + intent.getAction());
        }
        if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction())) {
            refreshState(null);
            return;
        }
        if ("android.bluetooth.device.action.PAIRING_REQUEST".equals(intent.getAction())) {
            OplusQSDetailInteractor oplusQSDetailInteractor = this.mDetailInteractor;
            if (oplusQSDetailInteractor != null) {
                oplusQSDetailInteractor.dismiss(true);
            }
            PanelInteractor panelInteractor = this.mPanelInteractor;
            if (panelInteractor != null) {
                ((PanelInteractorImpl) panelInteractor).collapsePanels();
            }
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final void preloadForSecondaryClick(Expandable expandable) {
        this.mDetailInteractor.prepareDetailView();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final void releasePreloadedForSecondaryClick(Expandable expandable) {
        this.mDetailInteractor.releaseDetailView();
    }
}
