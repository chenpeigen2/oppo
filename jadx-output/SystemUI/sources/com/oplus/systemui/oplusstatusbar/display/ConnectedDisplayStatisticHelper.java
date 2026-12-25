package com.oplus.systemui.oplusstatusbar.display;

import android.content.Context;
import android.util.Log;
import com.oplus.systemui.keyguard.smartlock.OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ConnectedDisplayStatisticHelper {
    private static final String APP_ID = "20126";
    private static final String EVENT_LINKED = "cd_extend_linked";
    public static final ConnectedDisplayStatisticHelper INSTANCE = new ConnectedDisplayStatisticHelper();
    public static final String ITEM_CANCEL = "0";
    public static final String ITEM_EXTEND_PC = "2";
    public static final String ITEM_NORMAL_CAST = "1";
    private static final String KEY_ITEM = "item";
    private static final String LOG_TAG = "20126010";
    private static final String TAG = "ConnectedDisplayStatisticHelper";

    public static final void onLinked(Context context, String str) {
        if (context == null) {
            return;
        }
        HashMap mapM = OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0.m("item", str);
        OplusTrackProxyUtil.onCommon(context, APP_ID, LOG_TAG, EVENT_LINKED, mapM);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "ConnectedDisplayStatisticHelper-->".concat("onLinked map=" + mapM));
        }
    }
}
