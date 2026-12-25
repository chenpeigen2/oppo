package com.oplus.keyguard.utils;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.common.IDreamPolicy;
import com.oplus.systemui.biometrics.finger.FingerPrintTimeStat;
import com.oplus.systemui.keyguard.ChargeUtils;
import com.oplusos.keyguard.statistic.UnlockTimeStat;
import com.oplusos.wallpaperserver.WallpaperSignalController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardRapidUnlockUtils$hideKeyguardSurface$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String $reason;
    public /* synthetic */ KeyguardRapidUnlockUtils this$0;

    public /* synthetic */ KeyguardRapidUnlockUtils$hideKeyguardSurface$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IDreamPolicy iDreamPolicy;
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                FingerPrintTimeStat.Companion.getInstance(this.this$0.context).getClass();
                FingerPrintTimeStat.onKeyguardLayerHideTime = SystemClock.elapsedRealtime();
                if (UnlockTimeStat.Companion.getInstance(this.this$0.context) != null) {
                    UnlockTimeStat.onKeyguardLayerHideTime = SystemClock.elapsedRealtime();
                }
                Context context = this.this$0.context;
                if (context != null) {
                    String str = this.$reason;
                    OplusAODMaskAnimController.Companion.getInstance(context).cancelPendingShadeReshow("hideKeyguardSurface#" + str);
                }
                KeyguardRapidUnlockUtils.Companion.talkToSurfaceFlingerForLayer(KeyguardRapidUnlockUtils.KEYGUARD_LAYER_NAME, false, this.$reason);
                Context context2 = this.this$0.context;
                if (context2 != null) {
                    ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().updateHighlightState(context2, "unComposeKeyguard");
                    WallpaperSignalController.Companion.getInstance(context2).setRapidUnlock(true);
                }
                if (ChargeUtils.UPDATE_ANIM_SCREEN_OFF.equals(this.$reason) && (iDreamPolicy = DreamHelper.getInstance().mDreamPolicy) != null) {
                    iDreamPolicy.removeDream();
                }
                Handler.getMain().postDelayed(this.this$0.reshowRunnable, 2000L);
                break;
            case 1:
                KeyguardRapidUnlockUtils.Companion.talkToSurfaceFlingerForLayer(KeyguardRapidUnlockUtils.KEYGUARD_LAYER_NAME, true, this.$reason);
                if (this.this$0.context != null && KeyguardRapidUnlockUtils.KEYGUARD_HANDLE_SHOW_REASON.equals(this.$reason)) {
                    OplusBiometricAuthControllerEx oplusBiometricAuthController = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController();
                    Context context3 = this.this$0.context;
                    context3.getClass();
                    oplusBiometricAuthController.updateHighlightState(context3, "ComposeKeyguard");
                    break;
                }
                break;
            default:
                String str2 = this.$reason;
                KeyguardRapidUnlockUtils keyguardRapidUnlockUtils = this.this$0;
                KeyguardRapidUnlockUtils$hideKeyguardSurface$1 keyguardRapidUnlockUtils$hideKeyguardSurface$1 = new KeyguardRapidUnlockUtils$hideKeyguardSurface$1(i);
                keyguardRapidUnlockUtils$hideKeyguardSurface$1.$reason = str2;
                keyguardRapidUnlockUtils$hideKeyguardSurface$1.this$0 = keyguardRapidUnlockUtils;
                VarHandle.storeStoreFence();
                Context context4 = keyguardRapidUnlockUtils.context;
                if (context4 == null || !OplusAODMaskAnimController.Companion.getInstance(context4).runReshowShadeAfterMaskDrawn(keyguardRapidUnlockUtils$hideKeyguardSurface$1)) {
                    keyguardRapidUnlockUtils$hideKeyguardSurface$1.run();
                    break;
                }
                break;
        }
    }
}
