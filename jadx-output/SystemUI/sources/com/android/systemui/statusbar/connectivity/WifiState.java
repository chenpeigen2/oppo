package com.android.systemui.statusbar.connectivity;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WifiState extends ConnectivityState {
    public boolean isCarrierMerged;
    public boolean isDefault;
    public boolean isDefaultConnectionValidated;
    public boolean isTransient;
    public String ssid;
    public String statusLabel;
    public int subId;

    public WifiState(String str, boolean z, boolean z2, String str2, boolean z3, boolean z4, int i) {
        this.ssid = str;
        this.isTransient = z;
        this.isDefault = z2;
        this.statusLabel = str2;
        this.isCarrierMerged = z3;
        this.isDefaultConnectionValidated = z4;
        this.subId = i;
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public void copyFrom(ConnectivityState connectivityState) {
        super.copyFrom(connectivityState);
        WifiState wifiState = (WifiState) connectivityState;
        this.ssid = wifiState.ssid;
        this.isTransient = wifiState.isTransient;
        this.isDefault = wifiState.isDefault;
        this.statusLabel = wifiState.statusLabel;
        this.isCarrierMerged = wifiState.isCarrierMerged;
        this.isDefaultConnectionValidated = wifiState.isDefaultConnectionValidated;
        this.subId = wifiState.subId;
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!WifiState.class.equals(obj != null ? obj.getClass() : null) || !super.equals(obj)) {
            return false;
        }
        WifiState wifiState = (WifiState) obj;
        return Intrinsics.areEqual(this.ssid, wifiState.ssid) && this.isTransient == wifiState.isTransient && this.isDefault == wifiState.isDefault && Intrinsics.areEqual(this.statusLabel, wifiState.statusLabel) && this.isCarrierMerged == wifiState.isCarrierMerged && this.isDefaultConnectionValidated == wifiState.isDefaultConnectionValidated && this.subId == wifiState.subId;
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.ssid;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.isTransient), 31, this.isDefault);
        String str2 = this.statusLabel;
        return ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iM + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.isCarrierMerged), 31, this.isDefaultConnectionValidated) + this.subId;
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public List<String> tableColumns() {
        return CollectionsKt___CollectionsKt.plus((Collection) super.tableColumns(), (Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ssid", "isTransient", "isDefault", "statusLabel", "isCarrierMerged", "isDefaultConnectionValidated", "subId"}));
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public List<String> tableData() {
        List listListOf = CollectionsKt__CollectionsKt.listOf(this.ssid, Boolean.valueOf(this.isTransient), Boolean.valueOf(this.isDefault), this.statusLabel, Boolean.valueOf(this.isCarrierMerged), Boolean.valueOf(this.isDefaultConnectionValidated), Integer.valueOf(this.subId));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next()));
        }
        return CollectionsKt___CollectionsKt.plus((Collection) super.tableData(), (Iterable) arrayList);
    }

    @Override // com.android.systemui.statusbar.connectivity.ConnectivityState
    public void toString(StringBuilder sb) {
        super.toString(sb);
        sb.append(",ssid=");
        sb.append(this.ssid);
        sb.append(",isTransient=");
        sb.append(this.isTransient);
        sb.append(",isDefault=");
        sb.append(this.isDefault);
        sb.append(",statusLabel=");
        sb.append(this.statusLabel);
        sb.append(",isCarrierMerged=");
        sb.append(this.isCarrierMerged);
        sb.append(",isDefaultConnectionValidated=");
        sb.append(this.isDefaultConnectionValidated);
        sb.append(",subId=");
        sb.append(this.subId);
    }
}
