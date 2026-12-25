package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordDetailsAppSelectorKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ FiniteAnimationSpec f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FiniteAnimationSpec finiteAnimationSpec = this.f$0;
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(finiteAnimationSpec, 2), EnterExitTransitionKt.fadeOut$default(finiteAnimationSpec, 2));
    }
}
