package com.android.systemui.communal.ui.compose;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.ElementMatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AllElements implements ElementMatcher {
    public static final AllElements INSTANCE = new AllElements();

    @Override // com.android.compose.animation.scene.ElementMatcher
    public boolean matches(ElementKey elementKey, ContentKey contentKey) {
        return true;
    }
}
