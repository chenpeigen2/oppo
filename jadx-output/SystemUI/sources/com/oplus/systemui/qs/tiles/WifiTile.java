package com.oplus.systemui.qs.tiles;

import android.annotation.NonNull;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Switch;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.DependencyEx;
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
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.connectivity.AccessPointController;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import com.android.systemui.statusbar.connectivity.IconState;
import com.android.systemui.statusbar.connectivity.MobileDataIndicators;
import com.android.systemui.statusbar.connectivity.NetworkController;
import com.android.systemui.statusbar.connectivity.NetworkControllerImpl;
import com.android.systemui.statusbar.connectivity.SignalCallback;
import com.android.systemui.statusbar.connectivity.WifiIndicators;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class WifiTile extends QSTileImpl {
    public static final Intent WIFI_SETTINGS = new Intent("android.settings.WIFI_SETTINGS");
    public final NetworkController mController;
    public boolean mExpectDisabled;
    public final WifiSignalCallback mSignalCallback;
    public final QSTile.BooleanState mStateBeforeClick;
    public final AccessPointController mWifiController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class CallbackInfo {
        public boolean activityIn;
        public boolean activityOut;
        public boolean connected;
        public boolean enabled;
        public boolean isCaptivePortal;
        public boolean isTransient;
        public String ssid;
        public String statusLabel;
        public String wifiSignalContentDescription;
        public int wifiSignalIconId;

        public final String toString() {
            StringBuilder sb = new StringBuilder("CallbackInfo[enabled=");
            sb.append(this.enabled);
            sb.append(",connected=");
            sb.append(this.connected);
            sb.append(",wifiSignalIconId=");
            sb.append(this.wifiSignalIconId);
            sb.append(",ssid=");
            sb.append(this.ssid);
            sb.append(",activityIn=");
            sb.append(this.activityIn);
            sb.append(",activityOut=");
            sb.append(this.activityOut);
            sb.append(",wifiSignalContentDescription=");
            sb.append(this.wifiSignalContentDescription);
            sb.append(",isTransient=");
            sb.append(this.isTransient);
            sb.append(",isCaptivePortal=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.isCaptivePortal, ']');
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class WifiSignalCallback implements SignalCallback {
        public CallbackInfo mInfo;
        public /* synthetic */ OplusWifiTile this$0;

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setCallIndicator(IconState iconState, int i) {
            super.setCallIndicator(iconState, i);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setEthernetIndicators(IconState iconState) {
            super.setEthernetIndicators(iconState);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setHasAnySimReady(boolean z) {
            super.setHasAnySimReady(z);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setIsAirplaneMode(IconState iconState) {
            super.setIsAirplaneMode(iconState);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setMobileDataEnabled(boolean z) {
            super.setMobileDataEnabled(z);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setMobileDataIndicators(MobileDataIndicators mobileDataIndicators) {
            super.setMobileDataIndicators(mobileDataIndicators);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setSubs(List list) {
            super.setSubs(list);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public void setWifiIndicators(@NonNull WifiIndicators wifiIndicators) {
            OplusWifiTile oplusWifiTile = this.this$0;
            Intent intent = WifiTile.WIFI_SETTINGS;
            if (oplusWifiTile.DEBUG) {
                ChildHelper$$ExternalSyntheticOutline0.m(oplusWifiTile.TAG, new StringBuilder("onWifiSignalChanged enabled="), wifiIndicators.enabled);
            }
            IconState iconState = wifiIndicators.qsIcon;
            if (iconState == null) {
                return;
            }
            boolean z = wifiIndicators.enabled;
            boolean z2 = iconState.visible;
            int i = iconState.icon;
            String str = wifiIndicators.description;
            boolean z3 = wifiIndicators.activityIn;
            boolean z4 = wifiIndicators.activityOut;
            String str2 = iconState.contentDescription;
            boolean z5 = wifiIndicators.isTransient;
            String str3 = wifiIndicators.statusLabel;
            boolean z6 = wifiIndicators.isCaptivePortal;
            CallbackInfo callbackInfo = this.mInfo;
            if (callbackInfo == null) {
                Path$$ExternalSyntheticBUOutline0.m$1();
                return;
            }
            if (!CallbackInfo.class.equals(CallbackInfo.class)) {
                Path$$ExternalSyntheticBUOutline0.m$1();
                return;
            }
            boolean z7 = (Boolean.valueOf(callbackInfo.enabled).equals(Boolean.valueOf(z)) && Boolean.valueOf(callbackInfo.connected).equals(Boolean.valueOf(z2)) && Integer.valueOf(callbackInfo.wifiSignalIconId).equals(Integer.valueOf(i)) && Objects.equals(callbackInfo.ssid, str) && Boolean.valueOf(callbackInfo.activityIn).equals(Boolean.valueOf(z3)) && Boolean.valueOf(callbackInfo.activityOut).equals(Boolean.valueOf(z4)) && Objects.equals(callbackInfo.wifiSignalContentDescription, str2) && Boolean.valueOf(callbackInfo.isTransient).equals(Boolean.valueOf(z5)) && Objects.equals(callbackInfo.statusLabel, str3) && Boolean.valueOf(callbackInfo.isCaptivePortal).equals(Boolean.valueOf(z6))) ? false : true;
            callbackInfo.enabled = z;
            callbackInfo.connected = z2;
            callbackInfo.wifiSignalIconId = i;
            callbackInfo.ssid = str;
            callbackInfo.activityIn = z3;
            callbackInfo.activityOut = z4;
            callbackInfo.wifiSignalContentDescription = str2;
            callbackInfo.isTransient = z5;
            callbackInfo.statusLabel = str3;
            callbackInfo.isCaptivePortal = z6;
            if (z7) {
                oplusWifiTile.onFwStateChanged(QSTileEx.mapToUiState(z));
            }
        }
    }

    public WifiTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, NetworkController networkController, AccessPointController accessPointController) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        QSTile.BooleanState booleanStateNewTileState = newTileState();
        this.mStateBeforeClick = booleanStateNewTileState;
        this.mSignalCallback = createSignalCallback();
        this.mController = networkController;
        this.mWifiController = accessPointController;
        booleanStateNewTileState.spec = "wifi";
    }

    public static String removeDoubleQuotes(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length <= 1 || str.charAt(0) != '\"') {
            return str;
        }
        int i = length - 1;
        return str.charAt(i) == '\"' ? str.substring(1, i) : str;
    }

    public WifiSignalCallback createSignalCallback() {
        return this.mSignalCallback;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return WIFI_SETTINGS;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 126;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_wifi_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        ((QSTile.BooleanState) this.mState).copyTo(this.mStateBeforeClick);
        boolean z = ((QSTile.BooleanState) this.mState).value;
        refreshState(z ? null : QSTileImpl.ARG_SHOW_TRANSIENT_ENABLING);
        this.mController.setWifiEnabled(!z);
        this.mExpectDisabled = z;
        if (z) {
            WifiTile$$ExternalSyntheticLambda0 wifiTile$$ExternalSyntheticLambda0 = new WifiTile$$ExternalSyntheticLambda0();
            wifiTile$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mHandler.postDelayed(wifiTile$$ExternalSyntheticLambda0, 350L);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleDestroy() {
        super.handleDestroy();
        ((NetworkControllerImpl) this.mController).removeCallback(this.mSignalCallback);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleInitialize() {
        ((NetworkControllerImpl) this.mController).addCallback(this.mSignalCallback);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleSecondaryClick(Expandable expandable) {
        if (!((AccessPointControllerImpl) this.mWifiController).canConfigWifi()) {
            this.mActivityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.WIFI_SETTINGS"), 0);
        } else {
            if (((QSTile.BooleanState) this.mState).value) {
                return;
            }
            this.mController.setWifiEnabled(true);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        int i;
        if (this.DEBUG) {
            Log.d(this.TAG, "handleUpdateState arg=" + obj);
        }
        CallbackInfo callbackInfo = this.mSignalCallback.mInfo;
        if (this.mExpectDisabled) {
            if (callbackInfo.enabled) {
                return;
            } else {
                this.mExpectDisabled = false;
            }
        }
        boolean z = obj == QSTileImpl.ARG_SHOW_TRANSIENT_ENABLING;
        boolean z2 = callbackInfo.enabled && (i = callbackInfo.wifiSignalIconId) > 0 && !(callbackInfo.ssid == null && i == 17303107);
        boolean z3 = callbackInfo.ssid == null && callbackInfo.wifiSignalIconId == 17303107;
        boolean z4 = z || callbackInfo.isTransient;
        String string = callbackInfo.statusLabel;
        if (z4) {
            boolean zEnableSeparateNotificationAndQS = ((OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class)).enableSeparateNotificationAndQS();
            Context context = this.mContext;
            string = zEnableSeparateNotificationAndQS ? context.getString(R.string.oplus_qs_status_subtitle_open) : context.getString(R.string.quick_settings_wifi_secondary_label_transient);
        }
        booleanState.secondaryLabel = string;
        booleanState.state = 2;
        booleanState.dualTarget = true;
        booleanState.value = z || callbackInfo.enabled;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        Resources resources = this.mContext.getResources();
        if (z4) {
            booleanState.icon = QSTileImpl.ResourceIcon.get(android.R.drawable.jog_tab_bar_right_end_pressed);
            booleanState.label = resources.getString(R.string.quick_settings_wifi_label);
        } else if (!booleanState.value) {
            booleanState.state = 1;
            booleanState.icon = QSTileImpl.ResourceIcon.get(android.R.drawable.list_section_header_holo_light);
            booleanState.label = resources.getString(R.string.quick_settings_wifi_label);
        } else if (z2) {
            booleanState.icon = QSTileImpl.ResourceIcon.get(callbackInfo.wifiSignalIconId);
            String str = callbackInfo.ssid;
            booleanState.label = str != null ? removeDoubleQuotes(str) : getTileLabel();
        } else if (z3) {
            booleanState.icon = QSTileImpl.ResourceIcon.get(android.R.drawable.list_section_header_holo_light);
            booleanState.label = resources.getString(R.string.quick_settings_wifi_label);
        } else {
            booleanState.icon = QSTileImpl.ResourceIcon.get(android.R.drawable.list_section_header_holo_light);
            booleanState.label = resources.getString(R.string.quick_settings_wifi_label);
        }
        sb.append(this.mContext.getString(R.string.quick_settings_wifi_label));
        sb.append(",");
        if (booleanState.value && z2) {
            sb2.append(callbackInfo.wifiSignalContentDescription);
            sb.append(removeDoubleQuotes(callbackInfo.ssid));
            if (!TextUtils.isEmpty(booleanState.secondaryLabel)) {
                sb.append(",");
                sb.append(booleanState.secondaryLabel);
            }
        }
        booleanState.stateDescription = sb2.toString();
        booleanState.contentDescription = sb.toString();
        booleanState.dualLabelContentDescription = resources.getString(R.string.accessibility_quick_settings_open_settings, getTileLabel());
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return this.mContext.getPackageManager().hasSystemFeature("android.hardware.wifi");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.forceExpandIcon = true;
        return booleanState;
    }
}
