package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Switch;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import com.heytap.accessory.constant.AFConstants;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class LocationTile extends QSTileImpl {
    public final Callback mCallback;
    public final LocationController mController;
    public final KeyguardStateController mKeyguard;
    public final PanelInteractor mPanelInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Callback implements LocationController.LocationChangeCallback, KeyguardStateController.Callback {
        public /* synthetic */ LocationTile this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            this.this$0.refreshState(null);
        }

        @Override // com.android.systemui.statusbar.policy.LocationController.LocationChangeCallback
        public final void onLocationSettingsChanged(boolean z) {
            LocationTile locationTile = this.this$0;
            locationTile.refreshState(null);
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("[location broadcast] onLocationSettingsChanged: enable = ", LogUtil.TAG_QS, locationTile.TAG, z);
            }
        }
    }

    public LocationTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, LocationController locationController, KeyguardStateController keyguardStateController, PanelInteractor panelInteractor) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        Callback callback = new Callback();
        callback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = callback;
        this.mController = locationController;
        this.mKeyguard = keyguardStateController;
        this.mPanelInteractor = panelInteractor;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return AFConstants.ACTION_DEVICE_INTERNAL_CONNECT;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_location_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguard;
        if (!keyguardStateControllerImpl.mSecure || !keyguardStateControllerImpl.mShowing) {
            this.mController.setLocationEnabled(!((QSTile.BooleanState) this.mState).value);
        } else {
            LocationTile$$ExternalSyntheticLambda0 locationTile$$ExternalSyntheticLambda0 = new LocationTile$$ExternalSyntheticLambda0();
            locationTile$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mActivityStarter.postQSRunnableDismissingKeyguard(locationTile$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleDestroy() {
        super.handleDestroy();
        LocationControllerImpl locationControllerImpl = (LocationControllerImpl) this.mController;
        Callback callback = this.mCallback;
        locationControllerImpl.removeCallback(callback);
        ((KeyguardStateControllerImpl) this.mKeyguard).removeCallback(callback);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleInitialize() {
        LocationControllerImpl locationControllerImpl = (LocationControllerImpl) this.mController;
        Callback callback = this.mCallback;
        locationControllerImpl.addCallback(callback);
        ((KeyguardStateControllerImpl) this.mKeyguard).addCallback((Object) callback);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        booleanState.value = ((LocationControllerImpl) this.mController).isLocationEnabled();
        checkIfRestrictionEnforcedByAdminOnly("no_share_location", booleanState);
        if (!booleanState.disabledByPolicy) {
            checkIfRestrictionEnforcedByAdminOnly("no_config_location", booleanState);
        }
        booleanState.icon = QSTileImpl.maybeLoadResourceIcon(booleanState.value ? R.drawable.qs_location_icon_on : R.drawable.qs_location_icon_off, this.mContext);
        String string = this.mContext.getString(R.string.quick_settings_location_label);
        booleanState.label = string;
        booleanState.contentDescription = string;
        booleanState.state = booleanState.value ? 2 : 1;
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        return new QSTile.BooleanState();
    }
}
