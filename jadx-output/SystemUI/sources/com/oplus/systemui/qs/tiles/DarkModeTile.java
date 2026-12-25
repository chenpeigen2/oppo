package com.oplus.systemui.qs.tiles;

import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.widget.Switch;
import com.android.internal.logging.MetricsLogger;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.OplusQsBackUpEx;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.external.CustomTile;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;
import com.oplus.systemui.qs.utils.QsUtil;
import com.oplus.systemui.separate.OplusSeparateQSManager;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DarkModeTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "darkmode";
    private final ConfigurationController configurationController;
    private final DarkModeTile$configurationListener$1 configurationListener;
    private final KeyguardRepository keyguardRepository;
    private final NotificationPanelViewController notifiPanelController;
    private final Runnable refreshRunnable;
    private final Lazy separateNotificationAndQSEx;
    private final OplusSeparateQSManager separateQSManager;
    public final ComponentName tileComponent;
    private final UiModeManager uiModeManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public DarkModeTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, OplusSeparateQSManager oplusSeparateQSManager, NotificationPanelViewController notificationPanelViewController, Lazy lazy, KeyguardRepository keyguardRepository, ConfigurationController configurationController) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.separateQSManager = oplusSeparateQSManager;
        this.notifiPanelController = notificationPanelViewController;
        this.separateNotificationAndQSEx = lazy;
        this.keyguardRepository = keyguardRepository;
        this.configurationController = configurationController;
        Object systemService = this.mContext.getSystemService("uimode");
        this.uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
        this.tileComponent = CustomTile.getComponentFromSpec(OplusQsBackUpEx.OLD_DARK_MODE_TILE);
        DarkModeTile$configurationListener$1 darkModeTile$configurationListener$1 = new DarkModeTile$configurationListener$1();
        darkModeTile$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = darkModeTile$configurationListener$1;
        DarkModeTile$refreshRunnable$1 darkModeTile$refreshRunnable$1 = new DarkModeTile$refreshRunnable$1();
        darkModeTile$refreshRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.refreshRunnable = darkModeTile$refreshRunnable$1;
    }

    private final void setSystemDarkMode(boolean z) {
        UiModeManager uiModeManager = this.uiModeManager;
        if (uiModeManager != null) {
            uiModeManager.setNightModeActivated(z);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public void addCallback(QSTile.Callback callback) {
        refreshState(null);
        super.addCallback(callback);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.darkmode_off_status_bar);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        Intent intentResolveIntent = QsUtil.resolveIntent(this.mContext, new Intent("android.service.quicksettings.action.QS_TILE_PREFERENCES").setPackage(this.tileComponent.getPackageName()));
        if (intentResolveIntent == null) {
            return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", this.tileComponent.getPackageName(), null));
        }
        intentResolveIntent.putExtra("android.intent.extra.COMPONENT_NAME", this.tileComponent);
        return intentResolveIntent;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 268;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.dark_mode);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        if (((QSTile.BooleanState) getState()).state == 0 || QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_DARK_MODE)) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, this.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("handleClick: darkModeTile state: ", ((QSTile.BooleanState) getState()).value), null, 8);
        setSystemDarkMode(!((QSTile.BooleanState) getState()).value);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        this.configurationController.removeCallback(this.configurationListener);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        this.configurationController.addCallback(this.configurationListener);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        booleanState.value = this.mContext.getResources().getConfiguration().isNightModeActive();
        booleanState.label = this.mContext.getString(R.string.dark_mode);
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
        booleanState.contentDescription = booleanState.label;
        booleanState.icon = QSTileImpl.ResourceIcon.get(booleanState.value ? R.drawable.darkmode_on_status_bar : R.drawable.darkmode_off_status_bar);
        booleanState.state = booleanState.value ? 2 : 1;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.colorfulConfig = QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_BLACK_COLOR;
        booleanState.toggleable = true;
        return booleanState;
    }
}
