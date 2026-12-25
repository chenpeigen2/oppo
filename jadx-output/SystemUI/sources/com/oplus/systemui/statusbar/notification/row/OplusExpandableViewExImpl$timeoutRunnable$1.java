package com.oplus.systemui.statusbar.notification.row;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusExpandableViewExImpl$timeoutRunnable$1 implements Runnable {
    public /* synthetic */ OplusExpandableViewExImpl this$0;

    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r5 = this;
            com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl r0 = r5.this$0
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r0 = com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl.access$getTouchScaleAnimator(r0)
            boolean r0 = r0.mRunning
            if (r0 == 0) goto Lc
            goto L71
        Lc:
            com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl r0 = r5.this$0
            com.android.systemui.statusbar.notification.row.ExpandableView r0 = r0.getView()
            r1 = 0
            if (r0 == 0) goto L2f
            com.android.systemui.statusbar.notification.animation.RowAnimationStateEx r0 = com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateExKt.getRowAnimationStateEx(r0)
            if (r0 == 0) goto L2f
            java.lang.String r2 = "scale_for_touch"
            com.oplus.systemui.statusbar.notification.animation.RowAnimationStateExImpl r0 = (com.oplus.systemui.statusbar.notification.animation.RowAnimationStateExImpl) r0
            com.android.systemui.statusbar.notification.animation.ScaleState r0 = r0.getRowScale(r2)
            if (r0 == 0) goto L2f
            float r0 = r0.getScaleX()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            goto L30
        L2f:
            r0 = r1
        L30:
            r2 = 1065353216(0x3f800000, float:1.0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl r3 = r5.this$0
            com.android.systemui.statusbar.notification.row.ExpandableView r3 = r3.getView()
            if (r3 == 0) goto L4f
            com.android.systemui.statusbar.notification.stack.ExpandableViewState r3 = r3.getViewState()
            if (r3 == 0) goto L4f
            com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx r3 = r3.mExpandableViewStateEx
            if (r3 == 0) goto L4f
            int r3 = r3.getClipWidth()
            if (r3 != 0) goto L4f
            goto L6b
        L4f:
            com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl r3 = r5.this$0
            com.android.systemui.statusbar.notification.row.ExpandableView r3 = r3.getView()
            if (r3 == 0) goto L60
            com.android.systemui.statusbar.notification.row.OplusExpandableViewEx r3 = r3.mExpandableViewEx
            if (r3 == 0) goto L60
            java.lang.Object r3 = r3.getCurrentClipWidthSource()
            goto L61
        L60:
            r3 = r1
        L61:
            java.lang.String r4 = "clip_width_touch_scale"
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 == 0) goto L6b
            r3 = 1
            goto L6c
        L6b:
            r3 = 0
        L6c:
            if (r0 == 0) goto L72
            if (r3 == 0) goto L71
            goto L72
        L71:
            return
        L72:
            com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl r5 = r5.this$0
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r5 = com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl.access$getTouchScaleAnimator(r5)
            r5.animateToFinalPosition(r2)
            java.lang.String r5 = "tryStartScaleAnimation: timeout"
            r0 = 8
            java.lang.String r2 = "Notification"
            java.lang.String r3 = "ExpandableViewExtImpl"
            com.oplusos.systemui.common.util.LogUtil.e$default(r2, r3, r5, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl$timeoutRunnable$1.run():void");
    }
}
