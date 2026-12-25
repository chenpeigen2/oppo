package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.UserManager;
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
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.DataSaverController;
import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import com.android.systemui.statusbar.policy.HotspotController;
import com.android.systemui.statusbar.policy.HotspotControllerImpl;
import com.android.systemui.util.PluralMessageFormaterKt;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class HotspotTile extends QSTileImpl {
    public final DataSaverController mDataSaverController;
    public final HotspotController mHotspotController;
    public final UserManager mUserManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract class CallbackInfo {
    }

    public HotspotTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, HotspotController hotspotController, DataSaverController dataSaverController, UserManager userManager) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mHotspotController = hotspotController;
        this.mDataSaverController = dataSaverController;
        this.mUserManager = userManager;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return new Intent("com.android.settings.WIFI_TETHER_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 120;
    }

    public String getSecondaryLabel(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        if (!z4) {
            return this.mContext.getString(R.string.wifitrackerlib_admin_restricted_network);
        }
        if (z2) {
            return this.mContext.getString(R.string.quick_settings_hotspot_secondary_label_transient);
        }
        if (z3) {
            return this.mContext.getString(R.string.quick_settings_hotspot_secondary_label_data_saver_enabled);
        }
        if (i <= 0 || !z) {
            return null;
        }
        return PluralMessageFormaterKt.icuMessageFormat(this.mContext.getResources(), R.string.quick_settings_hotspot_secondary_label_num_devices, i);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_hotspot_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        boolean z = ((QSTile.BooleanState) this.mState).value;
        if (z || !((DataSaverControllerImpl) this.mDataSaverController).mPolicyManager.getRestrictBackground()) {
            if (z || this.mUserManager.isUserUnlockingOrUnlocked(getCurrentTileUser())) {
                refreshState(z ? null : QSTileImpl.ARG_SHOW_TRANSIENT_ENABLING);
                this.mHotspotController.setHotspotEnabled(!z);
            } else {
                HotspotTile$$ExternalSyntheticLambda0 hotspotTile$$ExternalSyntheticLambda0 = new HotspotTile$$ExternalSyntheticLambda0();
                hotspotTile$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                this.mActivityStarter.postQSRunnableDismissingKeyguard(hotspotTile$$ExternalSyntheticLambda0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleUpdateState(com.android.systemui.plugins.qs.QSTile.BooleanState r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.HotspotTile.handleUpdateState(com.android.systemui.plugins.qs.QSTile$BooleanState, java.lang.Object):void");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public boolean isAvailable() {
        return ((HotspotControllerImpl) this.mHotspotController).isHotspotSupported();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        return new QSTile.BooleanState();
    }
}
