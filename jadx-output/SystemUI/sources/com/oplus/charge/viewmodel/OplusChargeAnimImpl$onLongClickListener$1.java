package com.oplus.charge.viewmodel;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusChargeAnimImpl$onLongClickListener$1 implements View.OnLongClickListener {
    public /* synthetic */ OplusChargeAnimImpl this$0;

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onLongClick(android.view.View r6) {
        /*
            r5 = this;
            com.oplus.charge.viewmodel.OplusChargeAnimImpl r6 = r5.this$0
            com.oplus.charge.view.ChargeAnimLayoutVfxWaterWave r6 = com.oplus.charge.viewmodel.OplusChargeAnimImpl.access$getChargeAnimLayoutVfx$p(r6)
            r0 = 0
            if (r6 == 0) goto L14
            java.lang.Boolean r6 = r6.canAcceptLongClick()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            goto L15
        L14:
            r6 = r0
        L15:
            r1 = 1
            if (r6 != 0) goto L3b
            com.oplus.charge.viewmodel.OplusChargeAnimImpl r6 = r5.this$0
            com.oplus.charge.view.ChargingSiphonAnimLayout r6 = com.oplus.charge.viewmodel.OplusChargeAnimImpl.access$getFrameChargeLayout$p(r6)
            if (r6 == 0) goto L87
            com.oplus.charge.view.FrameChargeLevelAndLogoView r6 = r6.mLevelAndLogoView
            boolean r2 = r6.canAcceptLongClick
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "canAcceptLongClick "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "FrameChargingLevelAndLogoView"
            com.oplus.charge.util.ChargeLogUtil.i(r3, r2)
            boolean r6 = r6.canAcceptLongClick
            if (r6 != r1) goto L87
        L3b:
            com.oplus.charge.viewmodel.OplusChargeAnimImpl r6 = r5.this$0
            com.oplus.charge.view.CircleView r6 = com.oplus.charge.viewmodel.OplusChargeAnimImpl.access$getCircleView$p(r6)
            if (r6 == 0) goto L87
            boolean r6 = r6.mIsTouchInsideCircle
            if (r6 != r1) goto L87
            java.lang.String r6 = "OplusChargeAnimImpl"
            java.lang.String r2 = "onLongClick"
            com.oplus.charge.util.ChargeLogUtil.i(r6, r2)
            com.oplus.charge.viewmodel.OplusChargeAnimImpl r6 = r5.this$0
            r6.longClickTriggered = r1
            android.os.Handler r6 = com.oplus.charge.viewmodel.OplusChargeAnimImpl.access$getHandler$p(r6)
            com.oplus.charge.viewmodel.OplusChargeAnimImpl r1 = r5.this$0
            java.lang.Runnable r1 = com.oplus.charge.viewmodel.OplusChargeAnimImpl.access$getMDelayCancelAnimRunnable$p(r1)
            boolean r6 = r6.hasCallbacks(r1)
            if (r6 == 0) goto L71
            com.oplus.charge.viewmodel.OplusChargeAnimImpl r6 = r5.this$0
            android.os.Handler r6 = com.oplus.charge.viewmodel.OplusChargeAnimImpl.access$getHandler$p(r6)
            com.oplus.charge.viewmodel.OplusChargeAnimImpl r1 = r5.this$0
            java.lang.Runnable r1 = com.oplus.charge.viewmodel.OplusChargeAnimImpl.access$getMDelayCancelAnimRunnable$p(r1)
            r6.removeCallbacks(r1)
        L71:
            com.oplus.charge.viewmodel.OplusChargeAnimImpl r6 = r5.this$0
            android.os.Handler r6 = com.oplus.charge.viewmodel.OplusChargeAnimImpl.access$getHandler$p(r6)
            com.oplus.charge.viewmodel.OplusChargeAnimImpl r1 = r5.this$0
            java.lang.Runnable r1 = com.oplus.charge.viewmodel.OplusChargeAnimImpl.access$getMDelayCancelAnimRunnable$p(r1)
            r2 = 14000(0x36b0, double:6.917E-320)
            r6.postDelayed(r1, r2)
            com.oplus.charge.viewmodel.OplusChargeAnimImpl r5 = r5.this$0
            com.oplus.charge.viewmodel.OplusChargeAnimImpl.access$singleChargeSpeedUp(r5)
        L87:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.charge.viewmodel.OplusChargeAnimImpl$onLongClickListener$1.onLongClick(android.view.View):boolean");
    }
}
