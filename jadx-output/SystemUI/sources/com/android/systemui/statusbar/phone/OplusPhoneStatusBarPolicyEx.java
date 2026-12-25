package com.android.systemui.statusbar.phone;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusPhoneStatusBarPolicyEx {
    public void addActionAndRegister(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
    }

    public void handleBroadcast(Intent intent) {
    }

    public void init() {
    }

    public void updateAlarm(boolean z) {
    }

    public void updateBluetooth$1() {
    }

    public void updateVolumeZenEx(int i, Integer num) {
    }
}
