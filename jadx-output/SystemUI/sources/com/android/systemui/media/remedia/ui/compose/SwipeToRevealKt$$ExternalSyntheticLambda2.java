package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.unit.IntOffset;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SwipeToRevealKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ RevealedContentDragController f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return IntOffset.m4547boximpl(Math.round(this.f$0.getOffset()) << 32);
    }
}
