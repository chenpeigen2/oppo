package com.oplus.systemui.qs.slider.detail.tile.brightness;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Switch;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.OplusQsBackUpEx;
import com.android.systemui.qs.external.CustomTile;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl;
import com.oplus.systemui.qs.utils.QsUtil;
import com.oplus.systemui.separate.OplusSeparateQSManager;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DarkModeDetailTile extends QsDetailTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "darkmode";
    private final ConfigurationController configurationController;
    private final DarkModeDetailTile$configurationListener$1 configurationListener;
    public final int detailType;
    private final KeyguardRepository keyguardRepository;
    private final NotificationPanelViewController notificationPanelController;
    private final Lazy separateNotificationAndQSEx;
    private final OplusSeparateQSManager separateQSManager;
    public final ComponentName tileComponent;
    private final String tileSpec;
    private final UiModeManager uiModeManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DarkModeDetailTile(Context context, OplusQSActivityStarter oplusQSActivityStarter, OplusSeparateQSManager oplusSeparateQSManager, NotificationPanelViewController notificationPanelViewController, ConfigurationController configurationController, Lazy lazy, KeyguardRepository keyguardRepository) {
        super(context, oplusQSActivityStarter);
        this.separateQSManager = oplusSeparateQSManager;
        this.notificationPanelController = notificationPanelViewController;
        this.configurationController = configurationController;
        this.separateNotificationAndQSEx = lazy;
        this.keyguardRepository = keyguardRepository;
        Object systemService = context.getSystemService("uimode");
        this.uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
        this.tileComponent = CustomTile.getComponentFromSpec(OplusQsBackUpEx.OLD_DARK_MODE_TILE);
        DarkModeDetailTile$configurationListener$1 darkModeDetailTile$configurationListener$1 = new DarkModeDetailTile$configurationListener$1();
        darkModeDetailTile$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = darkModeDetailTile$configurationListener$1;
        this.detailType = 1;
        this.tileSpec = "darkmode";
    }

    @SuppressLint({"MissingPermission"})
    private final void setSystemDarkMode(boolean z) {
        UiModeManager uiModeManager = this.uiModeManager;
        if (uiModeManager != null) {
            uiModeManager.setNightModeActivated(z);
        }
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public int getClickTipsType() {
        return 0;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public int getDetailType() {
        return this.detailType;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public Intent getLongClickIntent() {
        Intent intentResolveIntent = QsUtil.resolveIntent(getContext(), new Intent("android.service.quicksettings.action.QS_TILE_PREFERENCES").setPackage(this.tileComponent.getPackageName()));
        if (intentResolveIntent == null) {
            return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", this.tileComponent.getPackageName(), null));
        }
        intentResolveIntent.putExtra("android.intent.extra.COMPONENT_NAME", this.tileComponent);
        return intentResolveIntent;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getTileLabel() {
        return getContext().getString(R.string.dark_mode);
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getTileSpec() {
        return this.tileSpec;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleClick(Expandable expandable) {
        if (((QSTile.BooleanState) getState()).state == 0 || QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_DARK_MODE)) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, getTag(), KeyguardLogger$$ExternalSyntheticOutline0.m("handleClick: darkModeTile state: ", ((QSTile.BooleanState) getState()).value), null, 8);
        setSystemDarkMode(!((QSTile.BooleanState) getState()).value);
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public final void handleSetListening(boolean z) {
        ConfigurationController configurationController = this.configurationController;
        DarkModeDetailTile$configurationListener$1 darkModeDetailTile$configurationListener$1 = this.configurationListener;
        if (z) {
            configurationController.addCallback(darkModeDetailTile$configurationListener$1);
        } else {
            configurationController.removeCallback(darkModeDetailTile$configurationListener$1);
        }
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        booleanState.value = getContext().getResources().getConfiguration().isNightModeActive();
        booleanState.label = getTileLabel();
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
        booleanState.contentDescription = booleanState.label;
        booleanState.icon = QSTileImpl.ResourceIcon.get(booleanState.value ? R.drawable.darkmode_on_status_bar : R.drawable.darkmode_off_status_bar);
        QsColorUtil.INSTANCE.getClass();
        booleanState.state = QsColorUtil.isSuperPowerSaveState ? 0 : booleanState.value ? 2 : 1;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.colorfulConfig = QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_BLACK_COLOR;
        return booleanState;
    }
}
