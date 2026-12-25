package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GlanceableHubToDreamingTransitionViewModel$dreamOverlayTranslationX$1$1 implements Function1 {
    public /* synthetic */ int $translatePx;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Float.valueOf((((Number) obj).floatValue() * this.$translatePx) + (-r1));
    }
}
