package com.oplus.systemui.keyguard.clockstyle;

import com.oplus.keyguard.config.KeyguardStyleConfig;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardMagazineFusionMaterialState {
    public static final KeyguardMagazineFusionMaterialState INSTANCE = new KeyguardMagazineFusionMaterialState();

    public static final boolean shouldEnablePersonalityMaterial(KeyguardStyleConfig keyguardStyleConfig) {
        String pkg = keyguardStyleConfig != null ? keyguardStyleConfig.getPkg() : null;
        return Intrinsics.areEqual(pkg, SmoothTransitionController.KEYGUARD_MAGAZINE_CLOCK) || Intrinsics.areEqual(pkg, SmoothTransitionController.KEYGUARD_TEXT_CLOCK);
    }
}
