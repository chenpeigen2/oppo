package com.android.compose.animation.scene;

import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.content.Content;
import kotlin.Pair;
import kotlin.TuplesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Swipes {
    private final Swipe.Resolved downOrRight;
    private UserActionResult downOrRightResult;
    private final Swipe.Resolved upOrLeft;
    private UserActionResult upOrLeftResult;

    public Swipes(Swipe.Resolved resolved, Swipe.Resolved resolved2) {
        this.upOrLeft = resolved;
        this.downOrRight = resolved2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Type inference failed for: r6v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.android.compose.animation.scene.UserActionResult findActionResultBestMatch(com.android.compose.animation.scene.content.Content r11, com.android.compose.animation.scene.Swipe.Resolved r12) {
        /*
            java.util.Map r0 = r11.getUserActions()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 0
            r3 = r2
        L10:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto Le3
            java.lang.Object r4 = r0.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            com.android.compose.animation.scene.UserAction$Resolved r5 = (com.android.compose.animation.scene.UserAction.Resolved) r5
            java.lang.Object r4 = r4.getValue()
            com.android.compose.animation.scene.UserActionResult r4 = (com.android.compose.animation.scene.UserActionResult) r4
            boolean r6 = r5 instanceof com.android.compose.animation.scene.Swipe.Resolved
            if (r6 == 0) goto L10
            com.android.compose.animation.scene.Swipe$Resolved r5 = (com.android.compose.animation.scene.Swipe.Resolved) r5
            com.android.compose.animation.scene.SwipeDirection$Resolved r6 = r5.getDirection()
            com.android.compose.animation.scene.SwipeDirection$Resolved r7 = r12.getDirection()
            if (r6 != r7) goto L10
            int r6 = r5.getPointerCount()
            int r7 = r12.getPointerCount()
            if (r6 != r7) goto L10
            com.android.compose.animation.scene.SwipeSource$Resolved r6 = r5.getFromSource()
            if (r6 == 0) goto L56
            com.android.compose.animation.scene.SwipeSource$Resolved r6 = r5.getFromSource()
            com.android.compose.animation.scene.SwipeSource$Resolved r7 = r12.getFromSource()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L10
        L56:
            androidx.compose.ui.input.pointer.PointerType r6 = r5.m4923getPointerTypevkoc7tQ()
            if (r6 == 0) goto L6a
            androidx.compose.ui.input.pointer.PointerType r6 = r5.m4923getPointerTypevkoc7tQ()
            androidx.compose.ui.input.pointer.PointerType r7 = r12.m4923getPointerTypevkoc7tQ()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L10
        L6a:
            com.android.compose.animation.scene.SceneTransitionLayoutImpl r6 = r11.getLayoutImpl()
            com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl r6 = r6.getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()
            boolean r7 = r4 instanceof com.android.compose.animation.scene.UserActionResult.HideOverlay
            if (r7 == 0) goto L86
            java.util.Set r6 = r6.getCurrentOverlays()
            r7 = r4
            com.android.compose.animation.scene.UserActionResult$HideOverlay r7 = (com.android.compose.animation.scene.UserActionResult.HideOverlay) r7
            com.android.compose.animation.scene.OverlayKey r7 = r7.getOverlay()
            boolean r6 = r6.contains(r7)
            goto Lb8
        L86:
            boolean r7 = r4 instanceof com.android.compose.animation.scene.UserActionResult.ReplaceByOverlay
            r8 = 1
            if (r7 == 0) goto Lb7
            com.android.compose.animation.scene.ContentKey r7 = r11.getKey()
            boolean r9 = r7 instanceof com.android.compose.animation.scene.OverlayKey
            if (r9 == 0) goto L96
            com.android.compose.animation.scene.OverlayKey r7 = (com.android.compose.animation.scene.OverlayKey) r7
            goto L97
        L96:
            r7 = r2
        L97:
            r9 = 0
            if (r7 != 0) goto L9c
        L9a:
            r6 = r9
            goto Lb8
        L9c:
            java.util.Set r10 = r6.getCurrentOverlays()
            boolean r7 = r10.contains(r7)
            if (r7 == 0) goto L9a
            java.util.Set r6 = r6.getCurrentOverlays()
            r7 = r4
            com.android.compose.animation.scene.UserActionResult$ReplaceByOverlay r7 = (com.android.compose.animation.scene.UserActionResult.ReplaceByOverlay) r7
            com.android.compose.animation.scene.OverlayKey r7 = r7.getOverlay()
            boolean r6 = r6.contains(r7)
            if (r6 != 0) goto L9a
        Lb7:
            r6 = r8
        Lb8:
            if (r6 != 0) goto Lbc
            goto L10
        Lbc:
            com.android.compose.animation.scene.SwipeSource$Resolved r6 = r5.getFromSource()
            com.android.compose.animation.scene.SwipeSource$Resolved r7 = r12.getFromSource()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            androidx.compose.ui.input.pointer.PointerType r5 = r5.m4923getPointerTypevkoc7tQ()
            androidx.compose.ui.input.pointer.PointerType r7 = r12.m4923getPointerTypevkoc7tQ()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r7)
            if (r6 == 0) goto Ld9
            if (r5 == 0) goto Ld9
            return r4
        Ld9:
            if (r5 == 0) goto Ldd
            int r6 = r6 + 1
        Ldd:
            if (r6 <= r1) goto L10
            r3 = r4
            r1 = r6
            goto L10
        Le3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.Swipes.findActionResultBestMatch(com.android.compose.animation.scene.content.Content, com.android.compose.animation.scene.Swipe$Resolved):com.android.compose.animation.scene.UserActionResult");
    }

    public final Swipe.Resolved getDownOrRight() {
        return this.downOrRight;
    }

    public final UserActionResult getDownOrRightResult() {
        return this.downOrRightResult;
    }

    public final Swipe.Resolved getUpOrLeft() {
        return this.upOrLeft;
    }

    public final UserActionResult getUpOrLeftResult() {
        return this.upOrLeftResult;
    }

    public final void setDownOrRightResult(UserActionResult userActionResult) {
        this.downOrRightResult = userActionResult;
    }

    public final void setUpOrLeftResult(UserActionResult userActionResult) {
        this.upOrLeftResult = userActionResult;
    }

    public final void updateSwipesResults(Content content) {
        Pair pair = TuplesKt.to(findActionResultBestMatch(content, this.upOrLeft), findActionResultBestMatch(content, this.downOrRight));
        UserActionResult userActionResult = (UserActionResult) pair.component1();
        UserActionResult userActionResult2 = (UserActionResult) pair.component2();
        this.upOrLeftResult = userActionResult;
        this.downOrRightResult = userActionResult2;
    }
}
