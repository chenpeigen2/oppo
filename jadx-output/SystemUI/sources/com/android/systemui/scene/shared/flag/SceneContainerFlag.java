package com.android.systemui.scene.shared.flag;

import com.android.systemui.flags.RefactorFlagUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SceneContainerFlag {
    public static final String DESCRIPTION = "SceneContainerFlag";
    public static final SceneContainerFlag INSTANCE = new SceneContainerFlag();

    public static final void isUnexpectedlyInLegacyMode() {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
    }
}
