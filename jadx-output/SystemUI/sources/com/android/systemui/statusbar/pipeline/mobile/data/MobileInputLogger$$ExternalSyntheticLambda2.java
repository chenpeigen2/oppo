package com.android.systemui.statusbar.pipeline.mobile.data;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class MobileInputLogger$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MobileInputLogger$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("ACTION_SERVICE_STATE for subId=", logMessage.getInt1(), ". ServiceState.isEmergencyOnly=", logMessage.getBool1());
            case 1:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onSignalStrengthsChanged: subId=", logMessage.getInt1(), " strengths=", logMessage.getStr1());
            case 2:
                int int1 = logMessage.getInt1();
                boolean bool1 = logMessage.getBool1();
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                boolean bool2 = logMessage.getBool2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("Intent: ACTION_SERVICE_PROVIDERS_UPDATED. subId=", int1, " showSpn=", " spn=", bool1);
                ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str1, " dataSpn=", str2, " showPlmn=");
                sbM.append(bool2);
                sbM.append(" plmn=");
                sbM.append(str3);
                return sbM.toString();
            case 3:
                int int12 = logMessage.getInt1();
                String str12 = logMessage.getStr1();
                boolean bool12 = logMessage.getBool1();
                StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m(int12, "onDisplayInfoChanged: subId=", " displayInfo=", str12, " isRoaming=");
                sbM2.append(bool12);
                return sbM2.toString();
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("defaultMobileIconGroup: ", logMessage.getStr1());
            case 5:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("OnImsRegistrationStatusChanged slotId=", logMessage.getInt1(), " regState=", logMessage.getStr1());
            case 6:
                return TextFieldBuffer$$ExternalSyntheticOutline0.m(logMessage.getInt1(), logMessage.getInt2(), "ImsConnectorUnavailableCallback reason=", " slotId=");
            case 7:
                return ActionsConstraints$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Lost prioritized network (nedId=", ")");
            case 8:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onCarrierNetworkChange: subId=", logMessage.getInt1(), " active=", logMessage.getBool1());
            case 9:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onCarrierRoamingNtnModeChanged: subId=", logMessage.getInt1(), " active=", logMessage.getBool1());
            case 10:
                return TextFieldBuffer$$ExternalSyntheticOutline0.m(logMessage.getInt1(), logMessage.getInt2(), "ImsConnectorReadyCallback slotId=", " subId=");
            case 11:
                return "Intent received: ACTION_CARRIER_CONFIG_CHANGED";
            case 12:
                int int13 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                String str13 = logMessage.getStr1();
                StringBuilder sbM3 = FloatList$$ExternalSyntheticOutline0.m("onDataConnectionStateChanged: subId=", int13, int2, " dataState=", " networkType=");
                sbM3.append(str13);
                return sbM3.toString();
            case 13:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onDataEnabledChanged: subId=", logMessage.getInt1(), " enabled=", logMessage.getBool1());
            case 14:
                return ActionsConstraints$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Found prioritized network (nedId=", ")");
            case 15:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onCarrierConfigChanged: subId=");
            case 16:
                return TextFieldBuffer$$ExternalSyntheticOutline0.m(logMessage.getInt1(), logMessage.getInt2(), "onDataActivity: subId=", " direction=");
            case 17:
                return "onSubscriptionsChanged";
            case 18:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "OnCapabilitiesStatusChanged slotId=");
            case 19:
                return TextFieldBuffer$$ExternalSyntheticOutline0.m(logMessage.getInt2(), logMessage.getInt1(), "onCarrierRoamingNtnSignalStrengthChanged: subId=", " level=");
            case 20:
                int int14 = logMessage.getInt1();
                boolean bool13 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                String str14 = logMessage.getStr1();
                StringBuilder sbM4 = KeyguardLogger$$ExternalSyntheticOutline0.m("onServiceStateChanged: subId=", int14, " emergencyOnly=", " roaming=", bool13);
                sbM4.append(bool22);
                sbM4.append(" operator=");
                sbM4.append(str14);
                return sbM4.toString();
            case 21:
                return FileProvider$$ExternalSyntheticOutline0.m("defaultDataSubRatConfig: ", logMessage.getStr1());
            case 22:
                return FileProvider$$ExternalSyntheticOutline0.m("defaultMobileIconMapping: ", logMessage.getStr1());
            default:
                int int15 = logMessage.getInt1();
                int int22 = logMessage.getInt2();
                boolean bool14 = logMessage.getBool1();
                String str15 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                boolean bool23 = logMessage.getBool2();
                String str32 = logMessage.getStr3();
                StringBuilder sbM5 = FloatList$$ExternalSyntheticOutline0.m("Intent: ACTION_SERVICE_PROVIDERS_UPDATED skipped. subId=", int15, int22, " intentSubId=", " showSpn=");
                DeviceItem$$ExternalSyntheticOutline0.m(" spn=", str15, " dataSpn=", sbM5, bool14);
                DeviceSettingItem$$ExternalSyntheticOutline0.m(str22, " showPlmn=", " plmn=", sbM5, bool23);
                sbM5.append(str32);
                return sbM5.toString();
        }
    }
}
