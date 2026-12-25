package com.android.wm.shell.common;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.android.wm.shell.dagger.WMSingleton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public class DockStateReader {
    private static final IntentFilter DOCK_INTENT_FILTER = new IntentFilter("android.intent.action.DOCK_EVENT");
    private final Context mContext;

    public DockStateReader(Context context) {
        this.mContext = context;
    }

    public boolean isDocked() {
        Intent intentRegisterReceiver = this.mContext.registerReceiver(null, DOCK_INTENT_FILTER);
        return (intentRegisterReceiver == null || intentRegisterReceiver.getIntExtra("android.intent.extra.DOCK_STATE", 0) == 0) ? false : true;
    }
}
