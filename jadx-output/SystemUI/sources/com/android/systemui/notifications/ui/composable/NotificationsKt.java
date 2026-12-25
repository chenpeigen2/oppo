package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import com.android.systemui.notifications.ui.YSpace;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NotificationsKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long DEBUG_BOX_COLOR = ColorKt.Color(0.0f, 1.0f, 0.0f, 0.2f, ColorSpaces.INSTANCE.getSrgb());
    private static final String TAG = "FlexiNotifs";

    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ConstrainedNotificationStack(com.android.compose.animation.scene.ContentScope r17, com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView r18, com.android.compose.animation.scene.SceneTransitionLayoutState r19, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel r20, androidx.compose.ui.Modifier r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.NotificationsKt.ConstrainedNotificationStack(com.android.compose.animation.scene.ContentScope, com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView, com.android.compose.animation.scene.SceneTransitionLayoutState, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x07d0  */
    /* JADX WARN: Removed duplicated region for block: B:360:? A[RETURN, SYNTHETIC] */
    /* renamed from: NestedScrollingNotificationPanel-yGmQMAM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6153NestedScrollingNotificationPanelyGmQMAM(com.android.compose.animation.scene.ContentScope r50, java.lang.String r51, com.android.systemui.scene.session.ui.composable.SaveableSession r52, com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView r53, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel r54, com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesParentViewModel r55, boolean r56, boolean r57, float r58, kotlin.jvm.functions.Function0 r59, androidx.compose.foundation.ScrollState r60, com.android.compose.gesture.effect.OffsetOverscrollEffect r61, com.android.compose.gesture.effect.OffsetOverscrollEffect r62, androidx.compose.ui.Modifier r63, kotlin.jvm.functions.Function3 r64, boolean r65, boolean r66, boolean r67, boolean r68, boolean r69, boolean r70, kotlin.jvm.functions.Function0 r71, kotlin.jvm.functions.Function1 r72, kotlin.jvm.functions.Function0 r73, androidx.compose.runtime.Composer r74, int r75, int r76, int r77, int r78) {
        /*
            Method dump skipped, instructions count: 2098
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.NotificationsKt.m6153NestedScrollingNotificationPanelyGmQMAM(com.android.compose.animation.scene.ContentScope, java.lang.String, com.android.systemui.scene.session.ui.composable.SaveableSession, com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel, com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesParentViewModel, boolean, boolean, float, kotlin.jvm.functions.Function0, androidx.compose.foundation.ScrollState, com.android.compose.gesture.effect.OffsetOverscrollEffect, com.android.compose.gesture.effect.OffsetOverscrollEffect, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, boolean, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int, int, int):void");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: ScrollingNotificationPanel---ZzZUY, reason: not valid java name */
    public static final void m6154ScrollingNotificationPanelZzZUY(com.android.compose.animation.scene.ContentScope r44, java.lang.String r45, com.android.systemui.scene.session.ui.composable.SaveableSession r46, com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView r47, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel r48, com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesParentViewModel r49, com.android.internal.jank.InteractionJankMonitor r50, boolean r51, boolean r52, float r53, kotlin.jvm.functions.Function0 r54, androidx.compose.ui.Modifier r55, kotlin.jvm.functions.Function3 r56, boolean r57, boolean r58, boolean r59, boolean r60, boolean r61, androidx.compose.foundation.ScrollState r62, kotlin.jvm.functions.Function0 r63, androidx.compose.runtime.Composer r64, int r65, int r66, int r67) {
        /*
            Method dump skipped, instructions count: 1306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.NotificationsKt.m6154ScrollingNotificationPanelZzZUY(com.android.compose.animation.scene.ContentScope, java.lang.String, com.android.systemui.scene.session.ui.composable.SaveableSession, com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel, com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesParentViewModel, com.android.internal.jank.InteractionJankMonitor, boolean, boolean, float, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, boolean, boolean, boolean, boolean, boolean, androidx.compose.foundation.ScrollState, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* renamed from: debugBackground-mxwnekA, reason: not valid java name */
    public static final Modifier m6155debugBackgroundmxwnekA(Modifier modifier, NotificationsPlaceholderViewModel notificationsPlaceholderViewModel, long j) {
        notificationsPlaceholderViewModel.getClass();
        return modifier;
    }

    public static final void debugLog(NotificationsPlaceholderViewModel notificationsPlaceholderViewModel, Function0 function0) {
        notificationsPlaceholderViewModel.getClass();
    }

    public static final YSpace rawBoundsInWindow(LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates layoutCoordinatesFindRootCoordinates = LayoutCoordinatesKt.findRootCoordinates(layoutCoordinates);
        Rect rectLocalBoundingBoxOf = layoutCoordinatesFindRootCoordinates.localBoundingBoxOf(layoutCoordinates, false);
        float left = rectLocalBoundingBoxOf.getLeft();
        float top = rectLocalBoundingBoxOf.getTop();
        float right = rectLocalBoundingBoxOf.getRight();
        float bottom = rectLocalBoundingBoxOf.getBottom();
        if (left == right || top == bottom) {
            return YSpace.Companion.getZero();
        }
        long jMo3833localToWindowMKHz9U = layoutCoordinatesFindRootCoordinates.mo3833localToWindowMKHz9U((Float.floatToRawIntBits(left) << 32) | (Float.floatToRawIntBits(top) & 4294967295L));
        long jMo3833localToWindowMKHz9U2 = layoutCoordinatesFindRootCoordinates.mo3833localToWindowMKHz9U((Float.floatToRawIntBits(right) << 32) | (Float.floatToRawIntBits(top) & 4294967295L));
        long jMo3833localToWindowMKHz9U3 = layoutCoordinatesFindRootCoordinates.mo3833localToWindowMKHz9U((Float.floatToRawIntBits(right) << 32) | (Float.floatToRawIntBits(bottom) & 4294967295L));
        long jMo3833localToWindowMKHz9U4 = layoutCoordinatesFindRootCoordinates.mo3833localToWindowMKHz9U((Float.floatToRawIntBits(left) << 32) | (Float.floatToRawIntBits(bottom) & 4294967295L));
        int i = (int) (jMo3833localToWindowMKHz9U & 4294967295L);
        int i2 = (int) (jMo3833localToWindowMKHz9U2 & 4294967295L);
        int i3 = (int) (jMo3833localToWindowMKHz9U4 & 4294967295L);
        int i4 = (int) (jMo3833localToWindowMKHz9U3 & 4294967295L);
        return new YSpace(Math.min(Float.intBitsToFloat(i), Math.min(Float.intBitsToFloat(i2), Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)))), Math.max(Float.intBitsToFloat(i), Math.max(Float.intBitsToFloat(i2), Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)))));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* renamed from: scrollStackBy-M_7yMNQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6156scrollStackByM_7yMNQ(long r26, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r28, androidx.compose.foundation.ScrollState r29, kotlin.coroutines.Continuation r30) {
        /*
            r0 = r26
            r2 = r28
            r3 = r30
            boolean r4 = r3 instanceof com.android.systemui.notifications.ui.composable.NotificationsKt$scrollStackBy$1
            if (r4 == 0) goto L19
            r4 = r3
            com.android.systemui.notifications.ui.composable.NotificationsKt$scrollStackBy$1 r4 = (com.android.systemui.notifications.ui.composable.NotificationsKt$scrollStackBy$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L19
            int r5 = r5 - r6
            r4.label = r5
            goto L1e
        L19:
            com.android.systemui.notifications.ui.composable.NotificationsKt$scrollStackBy$1 r4 = new com.android.systemui.notifications.ui.composable.NotificationsKt$scrollStackBy$1
            r4.<init>(r3)
        L1e:
            java.lang.Object r3 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r6 = r4.label
            r9 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            r11 = 1
            if (r6 == 0) goto L54
            if (r6 != r11) goto L4d
            long r0 = r4.J$3
            long r5 = r4.J$2
            java.lang.Object r2 = r4.L$2
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r2 = (androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher) r2
            java.lang.Object r11 = r4.L$1
            androidx.compose.foundation.ScrollState r11 = (androidx.compose.foundation.ScrollState) r11
            java.lang.Object r4 = r4.L$0
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r4 = (androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher) r4
            kotlin.ResultKt.throwOnFailure(r3)
            r18 = r9
            r16 = 4294967295(0xffffffff, double:2.1219957905E-314)
        L4a:
            r20 = r2
            goto La1
        L4d:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            r0 = 0
            return r0
        L54:
            kotlin.ResultKt.throwOnFailure(r3)
            long r12 = r0 ^ r9
            androidx.compose.ui.input.nestedscroll.NestedScrollSource$Companion r3 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion
            int r3 = r3.m3729getUserInputWNlRxjI()
            long r14 = r2.m3719dispatchPreScrollOzD1aCk(r3, r12)
            r16 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = androidx.compose.ui.geometry.Offset.m2834minusMKHz9U(r12, r14)
            r18 = r9
            long r9 = r7 & r16
            int r3 = (int) r9
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r3 = -r3
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r4.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r29)
            r4.L$1 = r6
            r4.L$2 = r2
            r4.J$0 = r0
            r4.J$1 = r12
            r0 = 0
            r4.I$0 = r0
            r4.J$2 = r14
            r4.J$3 = r7
            r4.J$4 = r7
            r4.I$1 = r0
            r4.label = r11
            r0 = r29
            java.lang.Object r3 = androidx.compose.foundation.gestures.ScrollExtensionsKt.scrollBy(r0, r3, r4)
            if (r3 != r5) goto L9e
            return r5
        L9e:
            r0 = r7
            r5 = r14
            goto L4a
        La1:
            java.lang.Number r3 = (java.lang.Number) r3
            float r2 = r3.floatValue()
            float r2 = -r2
            r3 = 0
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            long r3 = (long) r3
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r7 = (long) r2
            r2 = 32
            long r2 = r3 << r2
            long r7 = r7 & r16
            long r2 = r2 | r7
            long r24 = androidx.compose.ui.geometry.Offset.m2834minusMKHz9U(r0, r2)
            androidx.compose.ui.input.nestedscroll.NestedScrollSource$Companion r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion
            int r21 = r0.m3729getUserInputWNlRxjI()
            r22 = r2
            long r0 = r20.m3717dispatchPostScrollDzOQY0M(r21, r22, r24)
            long r2 = androidx.compose.ui.geometry.Offset.m2835plusMKHz9U(r2, r5)
            long r0 = androidx.compose.ui.geometry.Offset.m2835plusMKHz9U(r2, r0)
            long r0 = r0 ^ r18
            androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m2828boximpl(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.NotificationsKt.m6156scrollStackByM_7yMNQ(long, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher, androidx.compose.foundation.ScrollState, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
