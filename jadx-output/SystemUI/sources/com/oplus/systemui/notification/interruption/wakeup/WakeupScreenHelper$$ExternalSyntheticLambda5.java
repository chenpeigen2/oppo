package com.oplus.systemui.notification.interruption.wakeup;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class WakeupScreenHelper$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ WakeupScreenHelper f$0;
    public /* synthetic */ String f$1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke() {
        /*
            r5 = this;
            com.oplus.systemui.notification.interruption.wakeup.WakeupScreenHelper r0 = r5.f$0
            java.lang.String r5 = r5.f$1
            java.util.List r1 = com.oplus.systemui.notification.interruption.wakeup.WakeupScreenHelper.ONGOING_WAKEUP_PACKAGE_WHITE_LIST
            com.oplusos.systemui.common.feature.FeatureOption r1 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r1.getClass()
            boolean r1 = com.oplusos.systemui.common.feature.FeatureOption.isTablet()
            if (r1 == 0) goto L12
            goto L3a
        L12:
            boolean r1 = com.oplusos.systemui.common.feature.FeatureOption.isSupportUnderScreenProximity()
            if (r1 == 0) goto L4d
            boolean r1 = com.oplusos.systemui.common.feature.FeatureOption.isOplusAodSupport()
            if (r1 == 0) goto L28
            android.os.OplusPowerManager r1 = new android.os.OplusPowerManager
            r1.<init>()
            boolean r1 = r1.getDisplayAodStatus()
            goto L29
        L28:
            r1 = 0
        L29:
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r2 == 0) goto L38
            java.lang.String r2 = "Notification"
            java.lang.String r3 = "WakeupScreenHelper"
            java.lang.String r4 = "Notification--isDisplayAod  = "
            com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(r4, r2, r3, r1)
        L38:
            if (r1 == 0) goto L4d
        L3a:
            boolean r1 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r1 == 0) goto L49
            java.lang.String r1 = "Notification"
            java.lang.String r2 = "WakeupScreenHelper"
            java.lang.String r3 = "Notification--wake up directly when proximate sensor under screen and AOD working"
            com.oplusos.systemui.common.util.LogUtil.d(r1, r2, r3)
        L49:
            r0.powerOnScreen(r5)
            goto L62
        L4d:
            monitor-enter(r0)
            boolean r1 = r0.mHasRegisteredSensor     // Catch: java.lang.Throwable -> L5f
            if (r1 != 0) goto L61
            r0.mSensorWakeupPackageName = r5     // Catch: java.lang.Throwable -> L5f
            r0.registerSensorLocked()     // Catch: java.lang.Throwable -> L5f
            boolean r5 = r0.mHasRegisteredSensor     // Catch: java.lang.Throwable -> L5f
            if (r5 != 0) goto L61
            r5 = 0
            r0.mSensorWakeupPackageName = r5     // Catch: java.lang.Throwable -> L5f
            goto L61
        L5f:
            r5 = move-exception
            goto L65
        L61:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
        L62:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L65:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.interruption.wakeup.WakeupScreenHelper$$ExternalSyntheticLambda5.invoke():java.lang.Object");
    }
}
