package com.oplus.systemui.notification.aon;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AonAuthManager$aonEventCallback$1$onAONEvent$2 implements Runnable {
    public /* synthetic */ int $event;
    public /* synthetic */ AonAuthManager this$0;
    public /* synthetic */ AonAuthManager$aonEventCallback$1 this$1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r5 = this;
            com.oplus.systemui.notification.aon.AonAuthManager r0 = r5.this$0
            boolean r0 = r0.getCameraOpening()
            if (r0 != 0) goto L9
            return
        L9:
            com.oplus.systemui.notification.aon.AonAuthManager r0 = r5.this$0
            int r1 = r5.$event
            com.oplus.systemui.notification.aon.AonAuthManager$aonEventCallback$1 r2 = r5.this$1
            monitor-enter(r0)
            r3 = 196610(0x30002, float:2.75509E-40)
            r4 = 1
            if (r1 != r3) goto L42
            int r3 = r2.getEventOld()     // Catch: java.lang.Throwable -> L37
            if (r3 == r1) goto L42
            com.oplusos.systemui.common.feature.NotificationFeatureOption r1 = com.oplusos.systemui.common.feature.NotificationFeatureOption.INSTANCE     // Catch: java.lang.Throwable -> L37
            r1.getClass()     // Catch: java.lang.Throwable -> L37
            boolean r1 = com.oplusos.systemui.common.feature.NotificationFeatureOption.isSoftwareAonSubCamEnable()     // Catch: java.lang.Throwable -> L37
            if (r1 == 0) goto L39
            com.oplus.systemui.notification.aon.FaceAuth r1 = com.oplus.systemui.notification.aon.AonAuthManager.access$getFaceAuth(r0)     // Catch: java.lang.Throwable -> L37
            boolean r1 = r1.getAuthSucceeded()     // Catch: java.lang.Throwable -> L37
            if (r1 == 0) goto L3e
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L37
            r0.setAuthState(r1, r4)     // Catch: java.lang.Throwable -> L37
            goto L3e
        L37:
            r5 = move-exception
            goto La2
        L39:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L37
            r0.setAuthState(r1, r4)     // Catch: java.lang.Throwable -> L37
        L3e:
            r2.setLastAuthStateFromAonEvent(r4)     // Catch: java.lang.Throwable -> L37
            goto La4
        L42:
            r3 = 196609(0x30001, float:2.75508E-40)
            if (r1 != r3) goto La4
            int r3 = r2.getEventOld()     // Catch: java.lang.Throwable -> L37
            if (r3 == r1) goto La4
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L37
            r0.setAuthState(r1, r4)     // Catch: java.lang.Throwable -> L37
            r1 = 0
            r2.setLastAuthStateFromAonEvent(r1)     // Catch: java.lang.Throwable -> L37
            com.oplusos.systemui.common.feature.NotificationFeatureOption r1 = com.oplusos.systemui.common.feature.NotificationFeatureOption.INSTANCE     // Catch: java.lang.Throwable -> L37
            r1.getClass()     // Catch: java.lang.Throwable -> L37
            boolean r1 = com.oplusos.systemui.common.feature.NotificationFeatureOption.isSoftwareAonSubCamEnable()     // Catch: java.lang.Throwable -> L37
            if (r1 == 0) goto L68
            com.oplus.systemui.notification.aon.FaceAuth r1 = com.oplus.systemui.notification.aon.AonAuthManager.access$getFaceAuth(r0)     // Catch: java.lang.Throwable -> L37
            r1.stopFaceAuth()     // Catch: java.lang.Throwable -> L37
        L68:
            android.content.Context r1 = com.oplus.systemui.notification.aon.AonAuthManager.access$getContext$p(r0)     // Catch: java.lang.Throwable -> L37
            java.util.concurrent.locks.Lock r2 = com.oplus.systemui.statusbar.util.NotificationStatisticUtil.NOTIFICATION_LOCK     // Catch: java.lang.Throwable -> L37
            com.oplus.systemui.navigationbar.observer.SystemFoldModeObserver$Companion r2 = com.oplus.systemui.navigationbar.observer.SystemFoldModeObserver.Companion     // Catch: java.lang.Throwable -> L37
            com.oplus.systemui.navigationbar.observer.SystemFoldModeObserver r3 = r2.getInstance()     // Catch: java.lang.Throwable -> L37
            boolean r3 = r3.isFoldOpen()     // Catch: java.lang.Throwable -> L37
            if (r3 == 0) goto L91
            com.oplusos.systemui.navigationbar.devicestate.DeviceStateController r2 = com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.getInstance()     // Catch: java.lang.Throwable -> L37
            int r2 = r2.getState()     // Catch: java.lang.Throwable -> L37
            r3 = 2
            if (r2 != r3) goto L8b
            java.lang.String r2 = "hover"
            com.oplus.systemui.statusbar.util.NotificationStatisticUtil.notificationAonSmartHide(r1, r2)     // Catch: java.lang.Throwable -> L37
            goto La4
        L8b:
            java.lang.String r2 = "big_screen"
            com.oplus.systemui.statusbar.util.NotificationStatisticUtil.notificationAonSmartHide(r1, r2)     // Catch: java.lang.Throwable -> L37
            goto La4
        L91:
            com.oplus.systemui.navigationbar.observer.SystemFoldModeObserver r2 = r2.getInstance()     // Catch: java.lang.Throwable -> L37
            boolean r2 = r2.isFolding()     // Catch: java.lang.Throwable -> L37
            if (r2 == 0) goto La4
            java.lang.String r2 = "small_screen"
            com.oplus.systemui.statusbar.util.NotificationStatisticUtil.notificationAonSmartHide(r1, r2)     // Catch: java.lang.Throwable -> L37
            goto La4
        La2:
            monitor-exit(r0)
            throw r5
        La4:
            monitor-exit(r0)
            com.oplus.systemui.notification.aon.AonAuthManager$aonEventCallback$1 r0 = r5.this$1
            int r5 = r5.$event
            r0.setEventOld(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.aon.AonAuthManager$aonEventCallback$1$onAONEvent$2.run():void");
    }
}
