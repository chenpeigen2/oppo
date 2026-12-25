package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.LinkInteractionListener;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RuleRenderingHelperKt$appendClickableRegion$1 implements LinkInteractionListener {
    public /* synthetic */ Function0 $onClick;

    @Override // androidx.compose.ui.text.LinkInteractionListener
    public final void onClick(LinkAnnotation linkAnnotation) {
        this.$onClick.invoke();
    }
}
