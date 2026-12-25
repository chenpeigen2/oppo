package com.oplus.systemui.keyguard.clockstyle;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewControllerEx;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.keyguard.IOplusStyleClock;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.display.SmoothTransitionController$updateCurrentAODType$2$1;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimController;
import com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractor;
import com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractorImpl;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardStyleClockControllerImpl$keyguardStyleClockCallback$1 implements IOplusStyleClock.Callback {
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.oplus.keyguard.IOplusStyleClock.Callback, com.oplus.keyguard.IOplusStyleBaseCallback
    public final Bundle onCall(String str, Bundle bundle) throws Resources.NotFoundException {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        switch (str.hashCode()) {
            case -1871201328:
                if (str.equals("onClockColonShowStateChanged")) {
                    if (bundle != null) {
                        boolean z = bundle.getBoolean("isShowColon", false);
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m("onClockColonShowStateChanged: isShowColon=", "KeyguardStyleClockController-->", "SystemUi--Keyguard", z);
                        }
                        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                        KeyguardStyleClockControllerImpl$keyguardStyleClockCallback$1$onCall$9$2 keyguardStyleClockControllerImpl$keyguardStyleClockCallback$1$onCall$9$2 = new KeyguardStyleClockControllerImpl$keyguardStyleClockCallback$1$onCall$9$2();
                        keyguardStyleClockControllerImpl$keyguardStyleClockCallback$1$onCall$9$2.this$0 = keyguardStyleClockControllerImpl;
                        keyguardStyleClockControllerImpl$keyguardStyleClockCallback$1$onCall$9$2.$isShowColon = z;
                        VarHandle.storeStoreFence();
                        companion.runOnWorkThread(keyguardStyleClockControllerImpl$keyguardStyleClockCallback$1$onCall$9$2);
                        break;
                    }
                }
                break;
            case -1396025534:
                if (str.equals("requestWallpaperBitmap")) {
                    keyguardStyleClockControllerImpl.wallpaperDeliveryController.handleWallpaperBitmapRequest();
                    break;
                }
                break;
            case -1153785290:
                if (str.equals("onAnimationEnd")) {
                    if (bundle != null) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->onAnimationEnd");
                        }
                        OneShotAnimController oneShotAnimControllerOrNull = keyguardStyleClockControllerImpl.getOneShotAnimControllerOrNull();
                        if (oneShotAnimControllerOrNull != null) {
                            oneShotAnimControllerOrNull.onAnimationEnd(bundle);
                            break;
                        }
                    }
                }
                break;
            case -1140934888:
                if (str.equals("callGcDesupressionForClockAnim")) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->callGcDesupressionForClockAnim");
                    }
                    keyguardStyleClockControllerImpl.oplusGcSupressionExt.callGcDesupression(3);
                    break;
                }
                break;
            case -964036460:
                if (str.equals("onFollowHandleSesstionActiveChange")) {
                    if (bundle != null) {
                        keyguardStyleClockControllerImpl.setCachedOneShotSessionActive(bundle.getBoolean("isSessionActive"));
                        break;
                    }
                }
                break;
            case -672992515:
                if (str.equals("onAnimationStart")) {
                    if (bundle != null) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->onAnimationStart");
                        }
                        OneShotAnimController oneShotAnimControllerOrNull2 = keyguardStyleClockControllerImpl.getOneShotAnimControllerOrNull();
                        if (oneShotAnimControllerOrNull2 != null) {
                            oneShotAnimControllerOrNull2.onAnimationStart(bundle);
                            break;
                        }
                    }
                }
                break;
            case 136827711:
                if (str.equals("onAnimationCancel")) {
                    if (bundle != null) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->onAnimationCancel");
                        }
                        OneShotAnimController oneShotAnimControllerOrNull3 = keyguardStyleClockControllerImpl.getOneShotAnimControllerOrNull();
                        if (oneShotAnimControllerOrNull3 != null) {
                            oneShotAnimControllerOrNull3.onAnimationCancel(bundle);
                            break;
                        }
                    }
                }
                break;
            case 1147997207:
                if (str.equals("onClockLayoutCalculated")) {
                    if (bundle != null) {
                        int smallClockHeight = keyguardStyleClockControllerImpl.getSmallClockHeight();
                        keyguardStyleClockControllerImpl.smallClockHeight = bundle.getInt("clockHeight", keyguardStyleClockControllerImpl.getSmallClockHeight());
                        keyguardStyleClockControllerImpl.smallClockTop = bundle.getInt("clockTop", keyguardStyleClockControllerImpl.smallClockTop);
                        keyguardStyleClockControllerImpl.clockHeightImmersed = bundle.getInt("clockHeightImmersed", keyguardStyleClockControllerImpl.clockHeightImmersed);
                        keyguardStyleClockControllerImpl.clockTopImmersed = bundle.getInt("clockTopImmersed", keyguardStyleClockControllerImpl.clockTopImmersed);
                        KeyguardStyleClockControllerImpl.access$extractBigClockLayoutParams(keyguardStyleClockControllerImpl, bundle);
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            int smallClockHeight2 = keyguardStyleClockControllerImpl.getSmallClockHeight();
                            int i = keyguardStyleClockControllerImpl.smallClockTop;
                            int i2 = keyguardStyleClockControllerImpl.clockHeightImmersed;
                            int i3 = keyguardStyleClockControllerImpl.clockTopImmersed;
                            int bigClockMinHeight = keyguardStyleClockControllerImpl.getBigClockMinHeight();
                            int bigClockCurHeight = keyguardStyleClockControllerImpl.getBigClockCurHeight();
                            int i4 = keyguardStyleClockControllerImpl.bigClockTop;
                            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onClockLayoutCalculated: clockHeight=", smallClockHeight2, i, ", clockTop=", ", clockHeightImmersed=");
                            RectList$$ExternalSyntheticOutline0.m(i2, i3, ", clockTopImmersed=", ", bigClockMinHeight=", sbM);
                            RectList$$ExternalSyntheticOutline0.m(bigClockMinHeight, bigClockCurHeight, ", bigClockCurHeight=", ", bigClockTop=", sbM);
                            MobileInputLogger$$ExternalSyntheticOutline0.m(i4, "KeyguardStyleClockController-->", "SystemUi--Keyguard", sbM);
                        }
                        keyguardStyleClockControllerImpl.hideStyleClockAlphaIfNeeded("onClockLayoutCalculated");
                        ((NotificationPanelViewControllerEx) keyguardStyleClockControllerImpl.notificationPanelViewControllerEx.get()).requestPositionClockAndNotifications();
                        ((OplusNotificationCapsuleInteractorImpl) ((OplusNotificationCapsuleInteractor) DependencyEx.sDependency.getDependency(OplusNotificationCapsuleInteractor.class))).notifyImmersiveClockBottomChanged(keyguardStyleClockControllerImpl.clockTopImmersed);
                        if (smallClockHeight != keyguardStyleClockControllerImpl.getSmallClockHeight()) {
                            SmoothTransitionController companion2 = SmoothTransitionController.Companion.getInstance(keyguardStyleClockControllerImpl.context);
                            companion2.getClass();
                            Handler mainHandler = SystemUIThreadUtil.getMainHandler();
                            SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(7);
                            smoothTransitionController$updateCurrentAODType$2$1.this$0 = companion2;
                            VarHandle.storeStoreFence();
                            mainHandler.postDelayed(smoothTransitionController$updateCurrentAODType$2$1, 300L);
                            break;
                        }
                    }
                }
                break;
            case 1562617815:
                if (str.equals("callGcSupressionForClockAnim")) {
                    if (bundle != null) {
                        int i5 = bundle.getInt("gcSupressionTime");
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            KeyguardService$$ExternalSyntheticOutline0.m(i5, "callGcSupressionForClockAnim: gcSupressionTime=", "KeyguardStyleClockController-->", "SystemUi--Keyguard");
                        }
                        keyguardStyleClockControllerImpl.oplusGcSupressionExt.callGcSupression(3, i5);
                        break;
                    }
                }
                break;
        }
        return null;
    }
}
