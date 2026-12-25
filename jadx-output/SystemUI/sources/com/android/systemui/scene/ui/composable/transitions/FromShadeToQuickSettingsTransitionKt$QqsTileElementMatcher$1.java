package com.android.systemui.scene.ui.composable.transitions;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.ElementMatcher;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import com.android.systemui.scene.shared.model.Scenes;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FromShadeToQuickSettingsTransitionKt$QqsTileElementMatcher$1 implements ElementMatcher {
    @Override // com.android.compose.animation.scene.ElementMatcher
    public final boolean matches(ElementKey elementKey, ContentKey contentKey) {
        return Intrinsics.areEqual(contentKey, Scenes.Shade) && QuickSettings$Elements.INSTANCE.getTileElementMatcher().matches(elementKey, contentKey);
    }
}
