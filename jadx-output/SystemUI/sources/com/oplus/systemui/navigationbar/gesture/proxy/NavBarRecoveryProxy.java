package com.oplus.systemui.navigationbar.gesture.proxy;

import com.oplus.systemui.common.recovery.AbsRecoveryProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NavBarRecoveryProxy extends AbsRecoveryProxy {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NavBarRecoveryProxy";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    @Override // com.oplus.systemui.common.recovery.AbsRecoveryProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void doRecoveryOperation(android.content.Context r5) {
        /*
            r4 = this;
            r4 = 0
            r0 = 8
            java.lang.String r1 = "NavBar"
            java.lang.String r2 = "NavBarRecoveryProxy"
            java.lang.String r3 = "doRecoveryOperation"
            com.oplusos.systemui.common.util.LogUtil.i$default(r1, r2, r3, r4, r0)
            com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy$Companion r4 = com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy.Companion
            com.oplusos.systemui.common.feature.NavBarFeatureOption r0 = com.oplusos.systemui.common.feature.NavBarFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.NavBarFeatureOption.isDefaultNavVirtualKey()
            r1 = 3
            r2 = 0
            if (r0 == 0) goto L1d
            r0 = r2
            goto L1e
        L1d:
            r0 = r1
        L1e:
            r4.setNavState(r5, r0)
            boolean r0 = com.oplusos.systemui.common.feature.CustomizeFeatureOption.sIsVirtualkeyRecentRightOfHome
            r4.setVirtualKeyCombinationType(r5, r0)
            r4.setVirtualKeyHideEnable(r5, r2)
            r0 = 2
            r4.setSwipeUpGestureKeysMode(r5, r0)
            r4.setSwipeUpGestureBarType(r5, r2)
            r0 = 1
            r4.setSwipeUpGestureMistouchPreventionEnable(r5, r0)
            boolean r3 = com.oplusos.systemui.common.feature.NavBarFeatureOption.sEnableHideGesture
            if (r3 == 0) goto L3c
            r4.setSwipeSideGestureBarType(r5, r0)
            goto L3f
        L3c:
            r4.setSwipeSideGestureBarType(r5, r2)
        L3f:
            java.lang.String r3 = "-1,-1,-1,-1"
            r4.setNavGestureProgressGearUserState(r5, r3)
            r4.setSwipeSideGestureMistouchPreventionType(r5, r0)
            boolean r3 = com.oplusos.systemui.common.feature.NavBarFeatureOption.sIsSupportTaskbar
            if (r3 != 0) goto L5d
            com.oplusos.systemui.common.feature.FeatureOption r3 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r3.getClass()
            boolean r3 = com.oplusos.systemui.common.feature.FeatureOption.isExpRegion()
            if (r3 != 0) goto L5d
            r4.setVirtualKeyLongPressHomeOcrEnable(r5, r2)
            r4.setNavbarHandlerOcrEnable(r5, r2)
            goto L75
        L5d:
            com.oplusos.systemui.common.feature.FeatureOption r3 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r3.getClass()
            boolean r3 = com.oplusos.systemui.common.feature.FeatureOption.isExpRegion()
            if (r3 == 0) goto L6f
            r4.setVirtualKeyLongPressHomeCuiEnable(r5, r2)
            r4.setNavbarHandlerCuiEnable(r5, r2)
            goto L75
        L6f:
            r4.setVirtualKeyLongPressHomeCuiEnable(r5, r0)
            r4.setNavbarHandlerCuiEnable(r5, r0)
        L75:
            r4.setUpGestureEnterLandScapeTipsNumber(r5, r1)
            r4.setSwipeSideEnableBackVibrate(r5, r2)
            r1 = 5
            r4.setDisplayAutoHideVirtualKeyToastTimes(r5, r1)
            r4.setNeedShowGestureGuide(r5, r0)
            r4.setNavButtonsPosition(r5, r0)
            r4.setNavButtonsSwitchDirect(r5, r0)
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isExpRegion()
            if (r0 == 0) goto La1
            android.content.res.Resources r0 = r5.getResources()
            r1 = 17891386(0x111003a, float:2.6632456E-38)
            boolean r0 = r0.getBoolean(r1)
            r4.setLongPressHomeWakeAssistEnable(r5, r0)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.navigationbar.gesture.proxy.NavBarRecoveryProxy.doRecoveryOperation(android.content.Context):void");
    }
}
