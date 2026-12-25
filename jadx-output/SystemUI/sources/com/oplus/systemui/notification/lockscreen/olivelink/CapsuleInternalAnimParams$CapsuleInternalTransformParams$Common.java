package com.oplus.systemui.notification.lockscreen.olivelink;

import com.oplus.systemui.notification.lockscreen.olivelink.CapsuleInternalAnimParams;
import com.oplusos.systemui.common.olivelink.Scalar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CapsuleInternalAnimParams$CapsuleInternalTransformParams$Common extends CapsuleInternalAnimParams.OLiveLinkGroup {
    public static final CapsuleInternalAnimParams$CapsuleInternalTransformParams$Common INSTANCE;
    private static final Scalar totalDuration;

    static {
        CapsuleInternalAnimParams$CapsuleInternalTransformParams$Common capsuleInternalAnimParams$CapsuleInternalTransformParams$Common = new CapsuleInternalAnimParams$CapsuleInternalTransformParams$Common("CapsuleInternal", "01.卡内动画_公共参数");
        INSTANCE = capsuleInternalAnimParams$CapsuleInternalTransformParams$Common;
        totalDuration = capsuleInternalAnimParams$CapsuleInternalTransformParams$Common.safeScalar("$01:动画总时长", 1200L);
    }

    public final Scalar getTotalDuration() {
        return totalDuration;
    }
}
