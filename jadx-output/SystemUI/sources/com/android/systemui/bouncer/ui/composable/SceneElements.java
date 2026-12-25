package com.android.systemui.bouncer.ui.composable;

import com.android.compose.animation.scene.ElementKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SceneElements {
    public static final SceneElements INSTANCE = new SceneElements();
    private static final ElementKey AboveFold = new ElementKey("above_fold", null, null, false, 14, null);
    private static final ElementKey BelowFold = new ElementKey("below_fold", null, null, false, 14, null);

    public final ElementKey getAboveFold() {
        return AboveFold;
    }

    public final ElementKey getBelowFold() {
        return BelowFold;
    }
}
