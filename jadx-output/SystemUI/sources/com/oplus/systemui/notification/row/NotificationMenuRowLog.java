package com.oplus.systemui.notification.row;

import android.util.Log;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationMenuRowLog {
    public static final NotificationMenuRowLog INSTANCE = new NotificationMenuRowLog();
    public static final String TAG = "NotificationMenuRowMetaBall";

    public static final void d(Function0 function0) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            String str = (String) function0.invoke();
            if (str == null) {
                str = "";
            }
            Log.d("SystemUi--Notification", "NotificationMenuRowMetaBall-->".concat(str));
        }
    }

    public static final void e(String str) {
        LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, str, null, 8);
    }

    public static final void i(String str) {
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, str, null, 8);
    }

    public static final String simpleNameAndHash(Object obj) {
        return PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(obj != null ? obj.hashCode() : 0, obj != null ? obj.getClass().getSimpleName() : null, "@");
    }

    public static final void v(Function0 function0) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            String str = (String) function0.invoke();
            if (str == null) {
                str = "";
            }
            Log.d("SystemUi--Notification", "NotificationMenuRowMetaBall-->".concat(str));
        }
    }
}
