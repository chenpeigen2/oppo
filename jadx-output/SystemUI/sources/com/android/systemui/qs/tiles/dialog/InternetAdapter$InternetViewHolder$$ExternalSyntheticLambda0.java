package com.android.systemui.qs.tiles.dialog;

import android.content.Context;
import android.view.View;
import com.android.settingslib.wifi.WifiUtils;
import com.android.systemui.qs.tiles.dialog.InternetAdapter;
import com.android.wifitrackerlib.WifiEntry;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InternetAdapter.InternetViewHolder f$0;
    public /* synthetic */ WifiEntry f$1;

    public /* synthetic */ InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.mInternetDetailsContentController.launchWifiDetailsSetting(view, this.f$1.getKey());
                break;
            default:
                InternetAdapter.InternetViewHolder internetViewHolder = this.f$0;
                WifiEntry wifiEntry = this.f$1;
                internetViewHolder.getClass();
                if (!wifiEntry.getSecurityTypes().contains(1)) {
                    internetViewHolder.wifiConnect(wifiEntry, view);
                    break;
                } else if (internetViewHolder.mJob == null) {
                    Context context = internetViewHolder.mContext;
                    CoroutineScope coroutineScope = internetViewHolder.mCoroutineScope;
                    String ssid = wifiEntry.getSsid();
                    InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda2 internetAdapter$InternetViewHolder$$ExternalSyntheticLambda2 = new InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda2();
                    internetAdapter$InternetViewHolder$$ExternalSyntheticLambda2.f$0 = internetViewHolder;
                    VarHandle.storeStoreFence();
                    InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda3 internetAdapter$InternetViewHolder$$ExternalSyntheticLambda3 = new InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda3();
                    internetAdapter$InternetViewHolder$$ExternalSyntheticLambda3.f$0 = internetViewHolder;
                    internetAdapter$InternetViewHolder$$ExternalSyntheticLambda3.f$1 = wifiEntry;
                    internetAdapter$InternetViewHolder$$ExternalSyntheticLambda3.f$2 = view;
                    VarHandle.storeStoreFence();
                    internetViewHolder.mJob = WifiUtils.checkWepAllowed(context, coroutineScope, ssid, 2009, internetAdapter$InternetViewHolder$$ExternalSyntheticLambda2, internetAdapter$InternetViewHolder$$ExternalSyntheticLambda3);
                    break;
                }
                break;
        }
    }
}
