package com.android.compose.animation.scene;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ElementKey$Companion$withIdentity$1 implements ElementMatcher {
    public /* synthetic */ Function1 $predicate;

    @Override // com.android.compose.animation.scene.ElementMatcher
    public final boolean matches(ElementKey elementKey, ContentKey contentKey) {
        return ((Boolean) this.$predicate.invoke(elementKey.getIdentity())).booleanValue();
    }
}
