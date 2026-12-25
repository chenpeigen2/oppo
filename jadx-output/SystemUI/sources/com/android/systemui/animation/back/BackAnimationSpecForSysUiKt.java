package com.android.systemui.animation.back;

import com.android.app.animation.Interpolators;
import com.android.systemui.animation.back.BackAnimationSpec;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BackAnimationSpecForSysUiKt {
    public static final BackAnimationSpec bottomSheetForSysUi(BackAnimationSpec.Companion companion, Function0 function0) {
        return BottomsheetBackAnimationSpecKt.createBottomsheetAnimationSpec(BackAnimationSpec.Companion, function0, Interpolators.BACK_GESTURE);
    }

    public static final BackAnimationSpec crossTaskForSysUi(BackAnimationSpec.Companion companion, Function0 function0) {
        return BackAnimationSpecKt.createFloatingSurfaceAnimationSpec$default(BackAnimationSpec.Companion, function0, 8.0f, 8.0f, 0.8f);
    }

    public static final BackAnimationSpec dismissAppForSysUi(BackAnimationSpec.Companion companion, Function0 function0) {
        return BackAnimationSpecKt.createFloatingSurfaceAnimationSpec$default(BackAnimationSpec.Companion, function0, 8.0f, 8.0f, 0.8f);
    }

    public static final BackAnimationSpec floatingSystemSurfacesForSysUi(BackAnimationSpec.Companion companion, Function0 function0) {
        return BackAnimationSpecKt.createFloatingSurfaceAnimationSpec$default(BackAnimationSpec.Companion, function0, 8.0f, 8.0f, 0.9f);
    }

    public static final BackAnimationSpec innerAreaDismissForSysUi(BackAnimationSpec.Companion companion, Function0 function0) {
        return BackAnimationSpecKt.createFloatingSurfaceAnimationSpec$default(BackAnimationSpec.Companion, function0, 0.0f, 0.0f, 0.9f);
    }
}
