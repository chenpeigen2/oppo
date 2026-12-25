package com.android.systemui.scene;

import com.android.systemui.scene.ui.composable.Overlay;
import com.android.systemui.scene.ui.composable.Scene;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EmptySceneModule {
    public static final EmptySceneModule INSTANCE = new EmptySceneModule();

    public final Set<Overlay> emptyOverlaySet() {
        return SetsKt__SetsKt.emptySet();
    }

    public final Set<Scene> emptySceneSet() {
        return SetsKt__SetsKt.emptySet();
    }
}
