package com.android.systemui.qs.composefragment;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.ElementMatcher;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SceneKeys$QqsTileElementMatcher$1 implements ElementMatcher {
    @Override // com.android.compose.animation.scene.ElementMatcher
    public final boolean matches(ElementKey elementKey, ContentKey contentKey) {
        return Intrinsics.areEqual(contentKey, SceneKeys.INSTANCE.getQuickQuickSettings()) && QuickSettings$Elements.INSTANCE.getTileElementMatcher().matches(elementKey, contentKey);
    }
}
