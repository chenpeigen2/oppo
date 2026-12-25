package com.oplus.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.safetycenter.SafetyCenterManager;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.CameraToggleTile;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplus.systemui.opthreekey.observer.ThreeKeyStealthModeObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusCameraToggleTile extends CameraToggleTile {
    public static final String ACTION_SEARCH_TO_PERMISSIONAPPSACTIVITY = "android.settings.ACTION_SEARCH_TO_PERMISSIONAPPSACTIVITY";
    public static final Companion Companion = new Companion();
    public static final String EXTRA_PERMISSION_TAG = "mPermission";
    private final Consumer<Boolean> mStealModeCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusCameraToggleTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, MetricsLogger metricsLogger, FalsingManager falsingManager, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, IndividualSensorPrivacyController individualSensorPrivacyController, KeyguardStateController keyguardStateController, SafetyCenterManager safetyCenterManager) {
        super(qSHost, qsEventLogger, looper, handler, metricsLogger, falsingManager, statusBarStateController, activityStarter, qSLogger, individualSensorPrivacyController, keyguardStateController, safetyCenterManager);
        OplusCameraToggleTile$mStealModeCallback$1 oplusCameraToggleTile$mStealModeCallback$1 = new OplusCameraToggleTile$mStealModeCallback$1();
        oplusCameraToggleTile$mStealModeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStealModeCallback = oplusCameraToggleTile$mStealModeCallback$1;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_camera_allowed);
    }

    @Override // com.android.systemui.qs.tiles.CameraToggleTile, com.android.systemui.qs.tiles.SensorPrivacyToggleTile
    public final int getIconRes(boolean z) {
        return z ? R.drawable.status_bar_qs_camera_blocked : R.drawable.status_bar_qs_camera_allowed;
    }

    @Override // com.android.systemui.qs.tiles.SensorPrivacyToggleTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        if (this.mIsSafetyCenterEnabled) {
            return new Intent("android.settings.PRIVACY_CONTROLS");
        }
        Intent intent = new Intent("android.settings.ACTION_SEARCH_TO_PERMISSIONAPPSACTIVITY");
        intent.putExtra("mPermission", "android.permission-group.CAMERA");
        return intent;
    }

    @Override // com.android.systemui.qs.tiles.CameraToggleTile, com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_camera_access_label);
    }

    @Override // com.android.systemui.qs.tiles.SensorPrivacyToggleTile
    public int getUnavailableIconRes() {
        return R.drawable.status_bar_qs_camera_unavailable;
    }

    @Override // com.android.systemui.qs.tiles.SensorPrivacyToggleTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        ThreeKeyStealthModeObserver.Companion.getInstance().removeObserver(this.mContext, this.mStealModeCallback);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (z) {
            ThreeKeyStealthModeObserver.Companion.getInstance().addObserver(this.mContext, this.mStealModeCallback);
        } else {
            ThreeKeyStealthModeObserver.Companion.getInstance().removeObserver(this.mContext, this.mStealModeCallback);
        }
    }

    @Override // com.android.systemui.qs.tiles.SensorPrivacyToggleTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        super.handleUpdateState(booleanState, obj);
        booleanState.secondaryLabel = "";
        LogUtil.i$default(LogUtil.TAG_QS, this.TAG, "handleUpdateState secondaryLabel empty string", null, 8);
    }

    @Override // com.android.systemui.qs.tiles.SensorPrivacyToggleTile
    public final boolean isTileUnavailable() {
        return ThreeKeyStealthModeObserver.Companion.isStealthModeOn(this.mContext);
    }
}
