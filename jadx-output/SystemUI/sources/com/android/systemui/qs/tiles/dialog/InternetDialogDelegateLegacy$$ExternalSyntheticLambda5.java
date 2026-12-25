package com.android.systemui.qs.tiles.dialog;

import com.android.wifitrackerlib.WifiEntry;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ InternetDialogDelegateLegacy f$0;
    public /* synthetic */ WifiEntry f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;

    @Override // java.lang.Runnable
    public final void run() {
        InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
        WifiEntry wifiEntry = this.f$1;
        List list = this.f$2;
        boolean z = this.f$3;
        boolean z2 = this.f$4;
        boolean z3 = this.f$5;
        boolean z4 = this.f$6;
        internetDialogDelegateLegacy.mConnectedWifiEntry = wifiEntry;
        internetDialogDelegateLegacy.mWifiEntriesCount = list == null ? 0 : list.size();
        internetDialogDelegateLegacy.mHasMoreWifiEntries = z;
        internetDialogDelegateLegacy.updateDialog(z2);
        if (z3) {
            internetDialogDelegateLegacy.mShareWifiButton.setVisibility(z4 ? 0 : 8);
        }
        InternetAdapter internetAdapter = internetDialogDelegateLegacy.mAdapter;
        int i = internetDialogDelegateLegacy.mWifiEntriesCount;
        internetAdapter.mWifiEntries = list;
        int i2 = internetAdapter.mMaxEntriesCount;
        if (i >= i2) {
            i = i2;
        }
        internetAdapter.mWifiEntriesCount = i;
        internetAdapter.notifyDataSetChanged();
    }
}
