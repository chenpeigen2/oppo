package com.android.systemui.animation;

import android.os.SystemProperties;
import com.android.systemui.animation.OplusActivityTransitionAnimatorExImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusActivityTransitionAnimatorExImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                OplusActivityTransitionAnimatorExImpl.Companion companion = OplusActivityTransitionAnimatorExImpl.Companion;
                return null;
            case 1:
                return Integer.valueOf(SystemProperties.getInt("persist.flexible.shadows.offsetX", 0));
            case 2:
                return Integer.valueOf(SystemProperties.getInt("persist.flexible.shadows.offsetY", 0));
            default:
                return Float.valueOf(SystemProperties.getInt("persist.flexible.shadows.spotAlpha", 22) / 100.0f);
        }
    }
}
