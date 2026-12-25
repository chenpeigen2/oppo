package com.oplus.systemui.keyguard.gesture;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.oplus.touchnode.OplusTouchNodeManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BlackScreenGestureUtil {
    public static final String GESTURE_NEWDOUBLETAP_SUPPORT = "gesture_newdoubletap_support";
    private static final String GESTURE_SETTINGS_OPEN_TYPE = "oplus_customize_gesture_open_type";
    public static final BlackScreenGestureUtil INSTANCE = new BlackScreenGestureUtil();
    private static final String SPLIT_POINT = ",";
    private static final String TAG = "BlackScreenGestureUtil";

    public static final boolean hasSupportAodMediaGestureConfig(String str) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            KgdLogUtil.w(TAG, "hasSupportAodMediaGestureConfig with readNodeResult NULL");
            return false;
        }
        List listSplit$default = str != null ? StringsKt__StringsKt.split$default(str, new String[]{","}, 0, 6) : null;
        if (listSplit$default != null && (!listSplit$default.isEmpty())) {
            try {
                int i = Integer.parseInt((String) listSplit$default.get(0));
                KgdLogUtil.i(TAG, "hasSupportAodMediaGestureConfig result: " + i + " readNodeResult: " + str);
                if ((65536 & i) != 0) {
                    return true;
                }
            } catch (NumberFormatException e) {
                KgdLogUtil.e(TAG, "hasSupportAodMediaGestureConfig exception: " + e.getMessage() + ", line: " + str);
            }
        }
        return false;
    }

    public static final boolean isBlackGestureOpen(Context context) {
        return MultiUserContentHelper.Companion.getSecureIntValue(context, GESTURE_SETTINGS_OPEN_TYPE, 0) == 1;
    }

    public static final boolean isSupportNewDoubleTap(Context context) {
        return MultiUserContentHelper.Companion.getGlobalIntValue(context, GESTURE_NEWDOUBLETAP_SUPPORT, 0) == 1;
    }

    public static final boolean isTouchNodeSupport(int i) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("com.oplus.touchnode.OplusTouchNodeManager");
            Class<?> cls2 = Integer.TYPE;
            return Intrinsics.areEqual(cls.getDeclaredMethod("isTouchNodeSupport", cls2, cls2).invoke(OplusTouchNodeManager.getInstance(), Integer.valueOf(i), 39), Boolean.TRUE);
        } catch (Exception e) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("isTouchNodeSupport: error = ", Log.getStackTraceString(e), TAG);
            return false;
        }
    }

    public static final String readNodeFileByDevice(int i, int i2) {
        try {
            Class<?> cls = Class.forName("com.oplus.touchnode.OplusTouchNodeManager");
            Class<?> cls2 = Integer.TYPE;
            Object objInvoke = cls.getDeclaredMethod("readNodeFileByDevice", cls2, cls2).invoke(OplusTouchNodeManager.getInstance(), Integer.valueOf(i2), Integer.valueOf(i));
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception e) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("readNodeFileByDevice: error = ", Log.getStackTraceString(e), TAG);
            return "";
        }
    }
}
