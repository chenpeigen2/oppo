package androidx.compose.foundation;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ScrollKt {
    public static final Modifier horizontalScroll(Modifier modifier, ScrollState scrollState, OverscrollEffect overscrollEffect, boolean z, FlingBehavior flingBehavior, boolean z2) {
        return scroll(modifier, scrollState, z2, flingBehavior, z, false, false, overscrollEffect);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.foundation.ScrollState rememberScrollState(int r5, androidx.compose.runtime.Composer r6, int r7, int r8) {
        /*
            r0 = 1
            r8 = r8 & r0
            r1 = 0
            if (r8 == 0) goto L6
            r5 = r1
        L6:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L15
            r8 = -1
            java.lang.String r2 = "androidx.compose.foundation.rememberScrollState (Scroll.kt:70)"
            r3 = -1464256199(0xffffffffa8b93939, float:-2.0563942E-14)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r7, r8, r2)
        L15:
            java.lang.Object[] r8 = new java.lang.Object[r1]
            androidx.compose.foundation.ScrollState$Companion r2 = androidx.compose.foundation.ScrollState.Companion
            androidx.compose.runtime.saveable.Saver r2 = r2.getSaver()
            r3 = r7 & 14
            r3 = r3 ^ 6
            r4 = 4
            if (r3 <= r4) goto L2a
            boolean r3 = r6.changed(r5)
            if (r3 != 0) goto L30
        L2a:
            r7 = r7 & 6
            if (r7 != r4) goto L2f
            goto L30
        L2f:
            r0 = r1
        L30:
            java.lang.Object r7 = r6.rememberedValue()
            if (r0 != 0) goto L3e
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r7 != r0) goto L4b
        L3e:
            androidx.compose.foundation.ScrollKt$$ExternalSyntheticLambda0 r7 = new androidx.compose.foundation.ScrollKt$$ExternalSyntheticLambda0
            r7.<init>()
            r7.f$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r7)
        L4b:
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            java.lang.Object r5 = androidx.compose.runtime.saveable.RememberSaveableKt.m2701rememberSaveable(r8, r2, r7, r6, r1)
            androidx.compose.foundation.ScrollState r5 = (androidx.compose.foundation.ScrollState) r5
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L5c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L5c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.ScrollKt.rememberScrollState(int, androidx.compose.runtime.Composer, int, int):androidx.compose.foundation.ScrollState");
    }

    public static final Modifier scroll(Modifier modifier, ScrollState scrollState, boolean z, FlingBehavior flingBehavior, boolean z2, boolean z3, boolean z4, OverscrollEffect overscrollEffect) {
        Orientation orientation = z3 ? Orientation.Vertical : Orientation.Horizontal;
        return (z4 ? ScrollableAreaKt.scrollableArea(modifier, scrollState, orientation, z2, z, flingBehavior, scrollState.getInternalInteractionSource$foundation(), null) : ScrollableAreaKt.scrollableArea(modifier, scrollState, orientation, overscrollEffect, z2, z, flingBehavior, scrollState.getInternalInteractionSource$foundation(), null)).then(new ScrollingLayoutElement(scrollState, z, z3));
    }

    public static final Modifier verticalScroll(Modifier modifier, ScrollState scrollState, OverscrollEffect overscrollEffect, boolean z, FlingBehavior flingBehavior, boolean z2) {
        return scroll(modifier, scrollState, z2, flingBehavior, z, true, false, overscrollEffect);
    }

    public static /* synthetic */ Modifier verticalScroll$default(Modifier modifier, ScrollState scrollState, OverscrollEffect overscrollEffect, boolean z, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        return verticalScroll(modifier, scrollState, overscrollEffect, z, null, false);
    }

    public static final Modifier horizontalScroll(Modifier modifier, ScrollState scrollState, boolean z, FlingBehavior flingBehavior, boolean z2) {
        return scroll(modifier, scrollState, z2, flingBehavior, z, false, true, null);
    }

    public static final Modifier verticalScroll(Modifier modifier, ScrollState scrollState, boolean z, FlingBehavior flingBehavior, boolean z2) {
        return scroll(modifier, scrollState, z2, flingBehavior, z, true, true, null);
    }

    public static /* synthetic */ Modifier verticalScroll$default(Modifier modifier, ScrollState scrollState, boolean z, int i) {
        if ((i & 2) != 0) {
            z = true;
        }
        return verticalScroll(modifier, scrollState, z, null, false);
    }
}
