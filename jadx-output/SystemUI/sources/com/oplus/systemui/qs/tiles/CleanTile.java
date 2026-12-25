package com.oplus.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tile.QSTileEx;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout$3$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CleanTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "clear";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public CleanTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_clean_inactive);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 268;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.state_button_clear);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        Intent intent = new Intent();
        intent.setAction(this.mContext.getString(R.string.phonemanage_clear_action_oplus));
        intent.addFlags(268468224);
        intent.putExtra("enter_from", this.mContext.getPackageName());
        QSTileEx tileEx = getTileEx();
        QSTileEx.Companion companion = QSTileEx.Companion;
        tileEx.postStartActivityDismissingKeyguard(expandable, intent, false);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleLongClick(Expandable expandable) {
        handleClick(expandable);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        booleanState.label = this.mHost.getContext().getString(R.string.state_button_clear);
        booleanState.value = true;
        booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_clean_inactive);
        booleanState.contentDescription = this.mContext.getString(R.string.state_button_clear);
        booleanState.expandedAccessibilityClassName = Button.class.getName();
        booleanState.state = 1;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        boolean zIsPhonecleanAvailable = isPhonecleanAvailable(this.mContext);
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            AodClockLayout$3$$ExternalSyntheticOutline0.m("CleanTile isAvailable: ", "SystemUi--Statusbar", Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR), zIsPhonecleanAvailable);
        }
        return zIsPhonecleanAvailable;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isPhonecleanAvailable(android.content.Context r5) {
        /*
            r4 = this;
            r0 = 2131955426(0x7f130ee2, float:1.954738E38)
            java.lang.String r1 = r5.getString(r0)
            int r1 = r1.length()
            r2 = 0
            if (r1 <= 0) goto L83
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            com.oplusos.systemui.common.util.BrandUtils r3 = com.oplusos.systemui.common.util.BrandUtils.INSTANCE
            r3.getClass()
            boolean r3 = com.oplusos.systemui.common.util.BrandUtils.isOneplus
            if (r3 == 0) goto L32
            com.oplusos.systemui.common.feature.FeatureOption r3 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r3.getClass()
            boolean r3 = com.oplusos.systemui.common.feature.FeatureOption.isExpRegion()
            if (r3 == 0) goto L32
            r0 = 2131955427(0x7f130ee3, float:1.9547381E38)
            java.lang.String r0 = r5.getString(r0)
            r1.setPackage(r0)
            goto L39
        L32:
            java.lang.String r0 = r5.getString(r0)
            r1.setPackage(r0)
        L39:
            r0 = 2131955425(0x7f130ee1, float:1.9547377E38)
            java.lang.String r0 = r5.getString(r0)
            r1.setAction(r0)
            android.content.pm.PackageManager r5 = r5.getPackageManager()
            java.util.List r5 = r5.queryIntentActivities(r1, r2)
            java.lang.String r4 = r4.TAG
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto L7b
            java.lang.String r0 = "QuickSettings"
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r0)
            if (r0 == 0) goto L7b
            java.lang.String r0 = "-->"
            java.lang.StringBuilder r4 = androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0.m16m(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CleanTile resolveInfoList: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.String r0 = "SystemUi--QuickSettings"
            android.util.Log.d(r0, r4)
        L7b:
            int r4 = r5.size()
            if (r4 <= 0) goto L83
            r4 = 1
            return r4
        L83:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.tiles.CleanTile.isPhonecleanAvailable(android.content.Context):boolean");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = false;
        return booleanState;
    }
}
