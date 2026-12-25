package com.oplus.systemui.biometrics.finger.sidefps;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class TouchFpAntiMistouchMech$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ TouchFpAntiMistouchMech f$0;
    public /* synthetic */ boolean f$1;

    /* JADX WARN: Removed duplicated region for block: B:31:0x006e A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:4:0x000d, B:6:0x0011, B:10:0x0016, B:13:0x002b, B:15:0x002d, B:17:0x0035, B:20:0x003e, B:22:0x0040, B:24:0x004e, B:26:0x0059, B:33:0x007e, B:34:0x0086, B:36:0x0088, B:43:0x00c5, B:44:0x00db, B:28:0x005f, B:31:0x006e, B:38:0x00b3, B:40:0x00b7, B:42:0x00b9), top: B:48:0x000d }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r8 = this;
            com.oplus.systemui.biometrics.finger.sidefps.TouchFpAntiMistouchMech r0 = r8.f$0
            boolean r8 = r8.f$1
            java.lang.String r1 = "updateTouchFpPSensorListenerState "
            java.lang.String r2 = "registerSensor sensorName = "
            com.oplus.systemui.biometrics.finger.sidefps.TouchFpAntiMistouchMech$1 r3 = r0.mTouchFpPSensorListener
            monitor-enter(r3)
            boolean r4 = r0.mTouchFpPSensorListenerEnable     // Catch: java.lang.Throwable -> L13
            if (r4 != r8) goto L16
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L13
            return
        L13:
            r8 = move-exception
            goto Ldd
        L16:
            android.content.Context r4 = r0.mContext     // Catch: java.lang.Throwable -> L13
            java.lang.String r5 = "sensor"
            java.lang.Object r4 = r4.getSystemService(r5)     // Catch: java.lang.Throwable -> L13
            android.hardware.SensorManager r4 = (android.hardware.SensorManager) r4     // Catch: java.lang.Throwable -> L13
            com.oplus.systemui.biometrics.finger.sidefps.OtherFpControl r5 = r0.mFpControl     // Catch: java.lang.Throwable -> L13
            boolean r5 = r5.isDeviceOff()     // Catch: java.lang.Throwable -> L13
            if (r8 == 0) goto Lb1
            if (r5 != 0) goto L2d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L13
            return
        L2d:
            com.oplus.systemui.biometrics.finger.sidefps.OtherFpControl r5 = r0.mFpControl     // Catch: java.lang.Throwable -> L13
            boolean r5 = r5.isFingerprintAuthDetecting()     // Catch: java.lang.Throwable -> L13
            if (r5 != 0) goto L40
            com.oplus.systemui.biometrics.finger.sidefps.OtherFpControl r5 = r0.mFpControl     // Catch: java.lang.Throwable -> L13
            boolean r5 = r5.isInFpTouchMode()     // Catch: java.lang.Throwable -> L13
            if (r5 == 0) goto L3e
            goto L40
        L3e:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L13
            return
        L40:
            r5 = 0
            r0.mLastReportTime = r5     // Catch: java.lang.Throwable -> L13
            r5 = 33171072(0x1fa2680, float:9.189074E-38)
            r6 = 1
            android.hardware.Sensor r5 = r4.getDefaultSensor(r5, r6)     // Catch: java.lang.Throwable -> L13
            if (r5 == 0) goto L6e
            com.oplusos.systemui.common.feature.FeatureOption r6 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE     // Catch: java.lang.Throwable -> L13
            r6.getClass()     // Catch: java.lang.Throwable -> L13
            boolean r6 = com.oplusos.systemui.common.feature.FeatureOption.isFoldDevice()     // Catch: java.lang.Throwable -> L13
            if (r6 == 0) goto L5f
            boolean r6 = com.oplusos.systemui.common.feature.FeatureOption.isFoldRemapDisabled()     // Catch: java.lang.Throwable -> L13
            if (r6 == 0) goto L7c
        L5f:
            com.oplus.systemui.subdisplay.OplusSubDisplayUtils$Companion r6 = com.oplus.systemui.subdisplay.OplusSubDisplayUtils.Companion     // Catch: java.lang.Throwable -> L13
            android.content.Context r7 = r0.mContext     // Catch: java.lang.Throwable -> L13
            com.oplus.systemui.subdisplay.OplusSubDisplayUtils r6 = r6.getInstance(r7)     // Catch: java.lang.Throwable -> L13
            boolean r6 = r6.getSubDisplayShow()     // Catch: java.lang.Throwable -> L13
            if (r6 == 0) goto L6e
            goto L7c
        L6e:
            java.lang.Class<com.android.systemui.keyguard.OplusCommonSensorEx> r5 = com.android.systemui.keyguard.OplusCommonSensorEx.class
            com.android.systemui.DependencyEx r6 = com.android.systemui.DependencyEx.sDependency     // Catch: java.lang.Throwable -> L13
            java.lang.Object r5 = r6.getDependency(r5)     // Catch: java.lang.Throwable -> L13
            com.android.systemui.keyguard.OplusCommonSensorEx r5 = (com.android.systemui.keyguard.OplusCommonSensorEx) r5     // Catch: java.lang.Throwable -> L13
            android.hardware.Sensor r5 = r5.getProximitySensor()     // Catch: java.lang.Throwable -> L13
        L7c:
            if (r5 != 0) goto L88
            java.lang.String r8 = "TouchFpAntiMistouchMech"
            java.lang.String r0 = "sensor is null, return"
            android.util.Log.e(r8, r0)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L13
            return
        L88:
            java.lang.String r6 = "TouchFpAntiMistouchMech"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L13
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L13
            java.lang.String r2 = r5.getName()     // Catch: java.lang.Throwable -> L13
            r7.append(r2)     // Catch: java.lang.Throwable -> L13
            java.lang.String r2 = "; sensorType = "
            r7.append(r2)     // Catch: java.lang.Throwable -> L13
            int r2 = r5.getType()     // Catch: java.lang.Throwable -> L13
            r7.append(r2)     // Catch: java.lang.Throwable -> L13
            java.lang.String r2 = r7.toString()     // Catch: java.lang.Throwable -> L13
            com.oplusos.keyguard.utils.KgdLogUtil.i(r6, r2)     // Catch: java.lang.Throwable -> L13
            com.oplus.systemui.biometrics.finger.sidefps.TouchFpAntiMistouchMech$1 r2 = r0.mTouchFpPSensorListener     // Catch: java.lang.Throwable -> L13
            r6 = 3
            r7 = 0
            r4.registerListener(r2, r5, r6, r7)     // Catch: java.lang.Throwable -> L13
            goto Lc5
        Lb1:
            if (r5 == 0) goto Lb9
            boolean r2 = r0.mDeviceApproached     // Catch: java.lang.Throwable -> L13
            if (r2 == 0) goto Lb9
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L13
            return
        Lb9:
            com.oplus.systemui.biometrics.finger.sidefps.TouchFpAntiMistouchMech$2 r2 = r0.mHandler     // Catch: java.lang.Throwable -> L13
            r5 = 1000(0x3e8, float:1.401E-42)
            r2.removeMessages(r5)     // Catch: java.lang.Throwable -> L13
            com.oplus.systemui.biometrics.finger.sidefps.TouchFpAntiMistouchMech$1 r2 = r0.mTouchFpPSensorListener     // Catch: java.lang.Throwable -> L13
            r4.unregisterListener(r2)     // Catch: java.lang.Throwable -> L13
        Lc5:
            java.lang.String r2 = "TouchFpAntiMistouchMech"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L13
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L13
            r4.append(r8)     // Catch: java.lang.Throwable -> L13
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L13
            android.util.Log.d(r2, r1)     // Catch: java.lang.Throwable -> L13
            r1 = 0
            r0.mDeviceApproached = r1     // Catch: java.lang.Throwable -> L13
            r0.mTouchFpPSensorListenerEnable = r8     // Catch: java.lang.Throwable -> L13
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L13
            return
        Ldd:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L13
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.sidefps.TouchFpAntiMistouchMech$$ExternalSyntheticLambda0.run():void");
    }
}
