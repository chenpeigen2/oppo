package com.oplus.flashback.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.oplus.flashback.manager.RusManager;
import com.oplus.flashback.utils.LogUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RusReceiver extends BroadcastReceiver {
    private static final String ACTION_ROM_UPDATE_CONFIG_SUCCESS = "oplus.intent.action.ROM_UPDATE_CONFIG_SUCCESS";
    public static final Companion Companion = new Companion();
    private static final String PERMISSION_SAFE = "oppo.permission.OPPO_COMPONENT_SAFE";
    private static final String ROM_UPDATE_CONFIG_LIST = "ROM_UPDATE_CONFIG_LIST";
    public static final String TAG = "RusReceiver";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public RusReceiver(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ACTION_ROM_UPDATE_CONFIG_SUCCESS);
        context.registerReceiver(this, intentFilter, PERMISSION_SAFE, null, 4);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ArrayList<String> stringArrayListExtra;
        if (intent == null || !ACTION_ROM_UPDATE_CONFIG_SUCCESS.equals(intent.getAction()) || (stringArrayListExtra = intent.getStringArrayListExtra(ROM_UPDATE_CONFIG_LIST)) == null || !stringArrayListExtra.contains(RusManager.FILTER_NAME) || context == null) {
            return;
        }
        LogUtils.v(TAG, "receive ACTION_ROM_UPDATE_CONFIG_SUCCESS, update config");
        RusReceiver$$ExternalSyntheticLambda0 rusReceiver$$ExternalSyntheticLambda0 = new RusReceiver$$ExternalSyntheticLambda0();
        rusReceiver$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        new Thread(rusReceiver$$ExternalSyntheticLambda0).start();
    }
}
