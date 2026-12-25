package com.oplus.systemui.notification.extbutton.debug;

import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ExtButtonDebug {
    private static final String EXT_BUTTON_ANCHOR_LOG_TAG = "ExtButtonAnchor";
    public static final ExtButtonDebug INSTANCE = new ExtButtonDebug();
    private static final String MCS_BRIDGE_LOG_TAG = "ExtButtonMcsBridge";
    private static final String SWIPE_FLASH_LOG_TAG = "ExtButtonSwipeFlash";

    public final void logExtButtonAnchor(Function0 function0) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            String str = (String) function0.invoke();
            if (str == null) {
                str = "";
            }
            Log.d("SystemUi--Notification", "ExtButtonAnchor-->".concat(str));
        }
    }

    public final void logMcsBridge(Function0 function0) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            String str = (String) function0.invoke();
            if (str == null) {
                str = "";
            }
            Log.d("SystemUi--Notification", "ExtButtonMcsBridge-->".concat(str));
        }
    }

    public final void logSwipeFlash(Function0 function0) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            String str = (String) function0.invoke();
            if (str == null) {
                str = "";
            }
            Log.d("SystemUi--Notification", "ExtButtonSwipeFlash-->".concat(str));
        }
    }
}
