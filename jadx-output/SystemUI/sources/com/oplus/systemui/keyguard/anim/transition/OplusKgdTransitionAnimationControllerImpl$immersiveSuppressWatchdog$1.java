package com.oplus.systemui.keyguard.anim.transition;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKgdTransitionAnimationControllerImpl$immersiveSuppressWatchdog$1 implements Runnable {
    public /* synthetic */ OplusKgdTransitionAnimationControllerImpl this$0;

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.access$canRestoreImmersiveFromShadeFocus(r9.this$0) != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0086, code lost:
    
        if (r7.getBouncerShowing() == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0088, code lost:
    
        r5 = r9.this$0;
        r7 = r5.immersiveSuppressWatchdogHitCount + 1;
        r5.immersiveSuppressWatchdogHitCount = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0090, code lost:
    
        if (r7 >= 2) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0092, code lost:
    
        r5.mainHandler.postDelayed(r9, 250);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0099, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009a, code lost:
    
        r5.immersiveSuppressWatchdogHitCount = 0;
        com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0.m("[quickLaunchWatchdog] release immersive suppress for 11903567 occluded=", " shadeFocused=", "OplusKgdTransitionAnimationControllerImpl", r6, r0);
        r9.this$0.restoreImmersiveAfterQuickLaunch("quickLaunchWatchdog");
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ad, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r9 = this;
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl r0 = r9.this$0
            boolean r0 = r0.immersiveHiddenByQuickLaunch
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl r1 = r9.this$0
            r2 = 0
            if (r0 != 0) goto Lc
            r1.immersiveSuppressWatchdogHitCount = r2
            return
        Lc:
            boolean r0 = r1.isRemoteAppOpenAnimRunning()
            r3 = 250(0xfa, double:1.235E-321)
            if (r0 != 0) goto Lba
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl r0 = r9.this$0
            boolean r0 = r0.remoteAppExitRunning
            if (r0 == 0) goto L1c
            goto Lba
        L1c:
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl r0 = r9.this$0
            boolean r0 = com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.access$isShadeWindowFocused(r0)
            r1 = 1
            if (r0 != 0) goto L29
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl r5 = r9.this$0
            r5.immersiveShadeFocusLost = r1
        L29:
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl r5 = r9.this$0
            dagger.Lazy r5 = com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.access$getKeyguardStateController$p(r5)
            java.lang.Object r5 = r5.get()
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r5 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r5
            boolean r6 = r5.mOccluded
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl r7 = r9.this$0
            if (r6 == 0) goto L4a
            boolean r5 = r7.immersiveShadeFocusLost
            if (r5 == 0) goto Lae
            if (r0 == 0) goto Lae
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl r5 = r9.this$0
            boolean r5 = com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.access$canRestoreImmersiveFromShadeFocus(r5)
            if (r5 == 0) goto Lae
            goto L88
        L4a:
            dagger.Lazy r7 = com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.access$getImmersiveViewManager$p(r7)
            java.lang.Object r7 = r7.get()
            com.oplus.systemui.notification.lockscreen.immersive.OplusImmersiveViewManager r7 = (com.oplus.systemui.notification.lockscreen.immersive.OplusImmersiveViewManager) r7
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl r8 = r9.this$0
            boolean r8 = r8.pendingRemoteAppOpenAnim
            if (r8 != 0) goto Lae
            com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx r8 = r5.getEx()
            boolean r8 = r8.isUnOccludeAnimation()
            if (r8 != 0) goto Lae
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl r8 = r9.this$0
            boolean r8 = r8.isQuickLaunchSleeping()
            if (r8 != 0) goto Lae
            boolean r8 = r5.mShowing
            if (r8 == 0) goto Lae
            boolean r5 = r5.mKeyguardGoingAway
            if (r5 != 0) goto Lae
            if (r0 == 0) goto Lae
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl r5 = r9.this$0
            boolean r5 = com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.access$canRestoreImmersiveFromShadeFocus(r5)
            if (r5 == 0) goto Lae
            boolean r5 = r7.isAllowToShowImmersiveView
            if (r5 == 0) goto Lae
            boolean r5 = r7.getBouncerShowing()
            if (r5 != 0) goto Lae
        L88:
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl r5 = r9.this$0
            int r7 = r5.immersiveSuppressWatchdogHitCount
            int r7 = r7 + r1
            r5.immersiveSuppressWatchdogHitCount = r7
            r1 = 2
            if (r7 >= r1) goto L9a
            android.os.Handler r0 = com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.access$getMainHandler$p(r5)
            r0.postDelayed(r9, r3)
            return
        L9a:
            r5.immersiveSuppressWatchdogHitCount = r2
            java.lang.String r1 = "[quickLaunchWatchdog] release immersive suppress for 11903567 occluded="
            java.lang.String r2 = " shadeFocused="
            java.lang.String r3 = "OplusKgdTransitionAnimationControllerImpl"
            com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0.m(r1, r2, r3, r6, r0)
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl r9 = r9.this$0
            java.lang.String r0 = "quickLaunchWatchdog"
            r9.restoreImmersiveAfterQuickLaunch(r0)
            return
        Lae:
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl r0 = r9.this$0
            r0.immersiveSuppressWatchdogHitCount = r2
            android.os.Handler r0 = com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.access$getMainHandler$p(r0)
            r0.postDelayed(r9, r3)
            return
        Lba:
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl r0 = r9.this$0
            r0.immersiveSuppressWatchdogHitCount = r2
            android.os.Handler r0 = com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.access$getMainHandler$p(r0)
            r0.postDelayed(r9, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl$immersiveSuppressWatchdog$1.run():void");
    }
}
