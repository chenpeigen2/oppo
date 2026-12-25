package com.oplus.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.globalactions.GlobalActionsComponent;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusShutDownTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    private static final String SHUT_DOWN_SETTING_ACTION = "oplus.intent.action.settings.AI_POWER";
    private static final String SHUT_DOWN_SETTING_PACKAGE = "com.android.settings";
    public static final String TILE_SPEC = "shutdown";
    private final GlobalActionsComponent globalActionsComponent;
    private final Runnable shutDownRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusShutDownTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, GlobalActionsComponent globalActionsComponent) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.globalActionsComponent = globalActionsComponent;
        OplusShutDownTile$shutDownRunnable$1 oplusShutDownTile$shutDownRunnable$1 = new OplusShutDownTile$shutDownRunnable$1();
        oplusShutDownTile$shutDownRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.shutDownRunnable = oplusShutDownTile$shutDownRunnable$1;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.oplus_qs_shutdown_tile_icon);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        Intent intent = new Intent(SHUT_DOWN_SETTING_ACTION);
        intent.setFlags(268435456);
        intent.setPackage("com.android.settings");
        return intent;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 268;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.oplus_qs_shutdown_tile_text);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        this.mUiHandler.post(this.shutDownRunnable);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleLongClick(Expandable expandable) {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion()) {
            this.mUiHandler.post(this.shutDownRunnable);
        } else {
            super.handleLongClick(expandable);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        booleanState.label = this.mContext.getString(R.string.oplus_qs_shutdown_tile_text);
        booleanState.value = true;
        booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.oplus_qs_shutdown_tile_icon);
        booleanState.contentDescription = this.mContext.getString(R.string.oplus_qs_shutdown_tile_text);
        booleanState.expandedAccessibilityClassName = Button.class.getName();
        booleanState.state = 1;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return true;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = false;
        booleanState.state = 1;
        return booleanState;
    }
}
