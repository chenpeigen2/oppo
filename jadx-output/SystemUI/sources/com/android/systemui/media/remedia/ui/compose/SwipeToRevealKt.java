package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.unit.Density;
import com.android.compose.gesture.effect.OffsetOverscrollEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SwipeToRevealKt {
    /* JADX WARN: Removed duplicated region for block: B:107:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SwipeToReveal(kotlin.jvm.functions.Function3 r24, com.android.compose.gesture.effect.OffsetOverscrollEffect r25, kotlin.jvm.functions.Function4 r26, boolean r27, androidx.compose.ui.Modifier r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 828
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.SwipeToRevealKt.SwipeToReveal(kotlin.jvm.functions.Function3, com.android.compose.gesture.effect.OffsetOverscrollEffect, kotlin.jvm.functions.Function4, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final float SwipeToReveal$lambda$11$revealAmount(SwipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1 swipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1, RevealedContentDragController revealedContentDragController, Density density, OffsetOverscrollEffect offsetOverscrollEffect, OffsetOverscrollEffect offsetOverscrollEffect2) {
        float offset = revealedContentDragController.getOffset();
        OffsetOverscrollEffect.Companion companion = OffsetOverscrollEffect.Companion;
        return ((offset + companion.m4955computeOffsetwH6b6FI(density, offsetOverscrollEffect.getOverscrollDistance(), companion.m4956getDefaultMaxDistanceD9Ej5fM())) + companion.m4955computeOffsetwH6b6FI(density, offsetOverscrollEffect2.getOverscrollDistance(), companion.m4956getDefaultMaxDistanceD9Ej5fM())) / swipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1.getValue();
    }
}
