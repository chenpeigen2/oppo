package com.android.systemui.statusbar.connectivity;

import android.content.Context;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyDisplayInfo;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.sqlite.SQLite__SQLiteKt$$ExternalSyntheticOutline0;
import com.android.compose.gesture.NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0;
import com.android.settingslib.SignalIcon$IconGroup;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.Utils;
import com.android.settingslib.mobile.MobileIconCarrierIdOverridesImpl;
import com.android.settingslib.mobile.MobileStatusTracker;
import com.android.settingslib.mobile.TelephonyIcons;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MobileState extends ConnectivityState {
    public boolean airplaneMode;
    public boolean carrierNetworkChangeMode;
    public boolean dataConnected;
    public boolean dataSim;
    public int dataState;
    public boolean defaultDataOff;
    public boolean isDefault;
    public boolean isEmergency;
    public String networkName;
    public String networkNameData;
    public boolean roaming;
    public ServiceState serviceState;
    public SignalStrength signalStrength;
    public boolean userSetup;
    public TelephonyDisplayInfo telephonyDisplayInfo = new TelephonyDisplayInfo(0, 0, false, false, false);
    public int carrierId = -1;
    private NetworkTypeResIdCache networkTypeResIdCache = new NetworkTypeResIdCache(new MobileIconCarrierIdOverridesImpl());

    public MobileState(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i, boolean z9) {
        this.networkName = str;
        this.networkNameData = str2;
        this.dataSim = z;
        this.dataConnected = z2;
        this.isEmergency = z3;
        this.airplaneMode = z4;
        this.carrierNetworkChangeMode = z5;
        this.isDefault = z6;
        this.userSetup = z7;
        this.roaming = z8;
        this.dataState = i;
        this.defaultDataOff = z9;
    }

    public static /* synthetic */ void getNetworkTypeResIdCache$annotations() {
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public void copyFrom(ConnectivityState connectivityState) {
        MobileState mobileState = connectivityState instanceof MobileState ? (MobileState) connectivityState : null;
        if (mobileState == null) {
            Path$$ExternalSyntheticBUOutline0.m("MobileState can only update from another MobileState");
            return;
        }
        super.copyFrom(mobileState);
        this.networkName = mobileState.networkName;
        this.networkNameData = mobileState.networkNameData;
        this.dataSim = mobileState.dataSim;
        this.dataConnected = mobileState.dataConnected;
        this.isEmergency = mobileState.isEmergency;
        this.airplaneMode = mobileState.airplaneMode;
        this.carrierNetworkChangeMode = mobileState.carrierNetworkChangeMode;
        this.isDefault = mobileState.isDefault;
        this.userSetup = mobileState.userSetup;
        this.roaming = mobileState.roaming;
        this.dataState = mobileState.dataState;
        this.defaultDataOff = mobileState.defaultDataOff;
        this.telephonyDisplayInfo = mobileState.telephonyDisplayInfo;
        this.serviceState = mobileState.serviceState;
        this.signalStrength = mobileState.signalStrength;
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!MobileState.class.equals(obj != null ? obj.getClass() : null) || !super.equals(obj)) {
            return false;
        }
        MobileState mobileState = (MobileState) obj;
        return Intrinsics.areEqual(this.networkName, mobileState.networkName) && Intrinsics.areEqual(this.networkNameData, mobileState.networkNameData) && this.carrierId == mobileState.carrierId && this.dataSim == mobileState.dataSim && this.dataConnected == mobileState.dataConnected && this.isEmergency == mobileState.isEmergency && this.airplaneMode == mobileState.airplaneMode && this.carrierNetworkChangeMode == mobileState.carrierNetworkChangeMode && this.isDefault == mobileState.isDefault && this.userSetup == mobileState.userSetup && this.roaming == mobileState.roaming && this.dataState == mobileState.dataState && this.defaultDataOff == mobileState.defaultDataOff && Intrinsics.areEqual(this.telephonyDisplayInfo, mobileState.telephonyDisplayInfo) && Intrinsics.areEqual(this.serviceState, mobileState.serviceState) && Intrinsics.areEqual(this.signalStrength, mobileState.signalStrength);
    }

    public final int getCarrierId() {
        return this.carrierId;
    }

    public final int getNetworkTypeIcon(Context context) {
        return this.networkTypeResIdCache.get((SignalIcon$MobileIconGroup) this.iconGroup, this.carrierId, context);
    }

    public final NetworkTypeResIdCache getNetworkTypeResIdCache() {
        return this.networkTypeResIdCache;
    }

    public final String getOperatorAlphaShort() {
        String operatorAlphaShort;
        ServiceState serviceState = this.serviceState;
        return (serviceState == null || (operatorAlphaShort = serviceState.getOperatorAlphaShort()) == null) ? "" : operatorAlphaShort;
    }

    public final int getVoiceServiceState() {
        ServiceState serviceState = this.serviceState;
        if (serviceState != null) {
            return serviceState.getState();
        }
        return -1;
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.networkName;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.networkNameData;
        int iHashCode3 = (this.telephonyDisplayInfo.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.carrierId, (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31, this.dataSim), 31, this.dataConnected), 31, this.isEmergency), 31, this.airplaneMode), 31, this.carrierNetworkChangeMode), 31, this.isDefault), 31, this.userSetup), 31, this.roaming) + this.dataState) * 31, 31, this.defaultDataOff)) * 31;
        ServiceState serviceState = this.serviceState;
        int iHashCode4 = (iHashCode3 + (serviceState != null ? serviceState.hashCode() : 0)) * 31;
        SignalStrength signalStrength = this.signalStrength;
        return iHashCode4 + (signalStrength != null ? signalStrength.hashCode() : 0);
    }

    public final void setCarrierId(int i) {
        this.carrierId = i;
    }

    public final void setFromMobileStatus(MobileStatusTracker.MobileStatus mobileStatus) {
        this.activityIn = mobileStatus.activityIn;
        this.activityOut = mobileStatus.activityOut;
        this.dataSim = mobileStatus.dataSim;
        this.carrierNetworkChangeMode = mobileStatus.carrierNetworkChangeMode;
        this.dataState = mobileStatus.dataState;
        this.signalStrength = mobileStatus.signalStrength;
        this.telephonyDisplayInfo = mobileStatus.telephonyDisplayInfo;
        this.serviceState = mobileStatus.serviceState;
    }

    public final void setNetworkTypeResIdCache(NetworkTypeResIdCache networkTypeResIdCache) {
        this.networkTypeResIdCache = networkTypeResIdCache;
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public List<String> tableColumns() {
        return CollectionsKt___CollectionsKt.plus((Collection) super.tableColumns(), (Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"dataSim", "carrierId", "networkName", "networkNameData", "dataConnected", "roaming", "isDefault", "isEmergency", "airplaneMode", "carrierNetworkChangeMode", "userSetup", "dataState", "defaultDataOff", "showQuickSettingsRatIcon", "voiceServiceState", "isInService", "networkTypeIconCache", "serviceState", "signalStrength", "displayInfo"}));
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public List<String> tableData() {
        SignalIcon$IconGroup signalIcon$IconGroup;
        Boolean boolValueOf = Boolean.valueOf(this.dataSim);
        Integer numValueOf = Integer.valueOf(this.carrierId);
        String str = this.networkName;
        String str2 = this.networkNameData;
        Boolean boolValueOf2 = Boolean.valueOf(this.dataConnected);
        Boolean boolValueOf3 = Boolean.valueOf(this.roaming);
        Boolean boolValueOf4 = Boolean.valueOf(this.isDefault);
        Boolean boolValueOf5 = Boolean.valueOf(this.isEmergency);
        Boolean boolValueOf6 = Boolean.valueOf(this.airplaneMode);
        Boolean boolValueOf7 = Boolean.valueOf(this.carrierNetworkChangeMode);
        Boolean boolValueOf8 = Boolean.valueOf(this.userSetup);
        Integer numValueOf2 = Integer.valueOf(this.dataState);
        Boolean boolValueOf9 = Boolean.valueOf(this.defaultDataOff);
        Boolean boolValueOf10 = Boolean.valueOf(this.dataConnected || (((signalIcon$IconGroup = this.iconGroup) == TelephonyIcons.DATA_DISABLED || signalIcon$IconGroup == TelephonyIcons.NOT_DEFAULT_DATA) && this.userSetup));
        Integer numValueOf3 = Integer.valueOf(getVoiceServiceState());
        Boolean boolValueOf11 = Boolean.valueOf(Utils.isInService(this.serviceState));
        NetworkTypeResIdCache networkTypeResIdCache = this.networkTypeResIdCache;
        ServiceState serviceState = this.serviceState;
        String strAccess$minLog = serviceState != null ? MobileStateKt.access$minLog(serviceState) : "(null)";
        SignalStrength signalStrength = this.signalStrength;
        List listListOf = CollectionsKt__CollectionsKt.listOf(boolValueOf, numValueOf, str, str2, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, boolValueOf6, boolValueOf7, boolValueOf8, numValueOf2, boolValueOf9, boolValueOf10, numValueOf3, boolValueOf11, networkTypeResIdCache, strAccess$minLog, signalStrength != null ? MobileStateKt.access$minLog(signalStrength) : "(null)", this.telephonyDisplayInfo);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next()));
        }
        return CollectionsKt___CollectionsKt.plus((Collection) super.tableData(), (Iterable) arrayList);
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public void toString(StringBuilder sb) {
        SignalIcon$IconGroup signalIcon$IconGroup;
        super.toString(sb);
        sb.append(',');
        sb.append("dataSim=" + this.dataSim + ",");
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.carrierId, "carrierId=", sb);
        NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0.m("networkName=", this.networkName, ",", sb);
        NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0.m("networkNameData=", this.networkNameData, ",", sb);
        sb.append("dataConnected=" + this.dataConnected + ",");
        sb.append("roaming=" + this.roaming + ",");
        sb.append("isDefault=" + this.isDefault + ",");
        sb.append("isEmergency=" + this.isEmergency + ",");
        sb.append("airplaneMode=" + this.airplaneMode + ",");
        sb.append("carrierNetworkChangeMode=" + this.carrierNetworkChangeMode + ",");
        sb.append("userSetup=" + this.userSetup + ",");
        sb.append("dataState=" + this.dataState + ",");
        sb.append("defaultDataOff=" + this.defaultDataOff + ",");
        sb.append("showQuickSettingsRatIcon=" + (this.dataConnected || (((signalIcon$IconGroup = this.iconGroup) == TelephonyIcons.DATA_DISABLED || signalIcon$IconGroup == TelephonyIcons.NOT_DEFAULT_DATA) && this.userSetup)) + ",");
        sb.append("voiceServiceState=" + getVoiceServiceState() + ",");
        sb.append("isInService=" + Utils.isInService(this.serviceState) + ",");
        sb.append("networkTypeIconCache=" + this.networkTypeResIdCache);
        ServiceState serviceState = this.serviceState;
        NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0.m("serviceState=", serviceState != null ? MobileStateKt.access$minLog(serviceState) : "(null)", ",", sb);
        SignalStrength signalStrength = this.signalStrength;
        NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0.m("signalStrength=", signalStrength != null ? MobileStateKt.access$minLog(signalStrength) : "(null)", ",", sb);
        sb.append("displayInfo=" + this.telephonyDisplayInfo);
    }
}
