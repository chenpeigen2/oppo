package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaKt$rememberAnimatedColorScheme$1$1 implements AnimatedColorScheme {
    public /* synthetic */ State $animatedBackground$delegate;
    public /* synthetic */ State $animatedOnPrimary$delegate;
    public /* synthetic */ State $animatedPrimary$delegate;

    @Override // com.android.systemui.media.remedia.ui.compose.AnimatedColorScheme
    /* renamed from: getBackground-0d7_KjU */
    public long mo6101getBackground0d7_KjU() {
        return ((Color) this.$animatedBackground$delegate.getValue()).value;
    }

    @Override // com.android.systemui.media.remedia.ui.compose.AnimatedColorScheme
    /* renamed from: getOnPrimary-0d7_KjU */
    public long mo6102getOnPrimary0d7_KjU() {
        return ((Color) this.$animatedOnPrimary$delegate.getValue()).value;
    }

    @Override // com.android.systemui.media.remedia.ui.compose.AnimatedColorScheme
    /* renamed from: getPrimary-0d7_KjU */
    public long mo6103getPrimary0d7_KjU() {
        return ((Color) this.$animatedPrimary$delegate.getValue()).value;
    }
}
