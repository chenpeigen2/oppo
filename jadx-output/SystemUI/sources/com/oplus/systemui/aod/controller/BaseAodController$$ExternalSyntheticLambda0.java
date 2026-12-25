package com.oplus.systemui.aod.controller;

import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.off.AodUpdateManager;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.OplusWakeUpController;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.sensor.AodSensorManager;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BaseAodController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BaseAodController f$0;

    public /* synthetic */ BaseAodController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        BaseAodController baseAodController = this.f$0;
        switch (i) {
            case 0:
                baseAodController.clearAllComponent();
                baseAodController.initDefaultComponent();
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().onDreamingStarted(true);
                return Unit.INSTANCE;
            case 1:
                return BaseAodController.m10145$r8$lambda$U5IdA0eb9HUxwj5c8_DFTRtCck(baseAodController);
            case 2:
                baseAodController.clearAllComponent();
                return Unit.INSTANCE;
            case 3:
                return AODDisplayUtil.getInstance(baseAodController.context);
            case 4:
                return SmoothTransitionController.Companion.getInstance(baseAodController.context);
            case 5:
                return AodData.getInstance(baseAodController.context);
            case 6:
                return AodManager.getInstance(baseAodController.context);
            case 7:
                return AodSensorManager.getInstance(baseAodController.context);
            case 8:
                return OplusWakeUpController.Companion.getInstance(baseAodController.context);
            case 9:
                return AodUpdateManager.getInstance(baseAodController.context);
            default:
                return OplusSubDisplayUtils.Companion.getInstance(baseAodController.context);
        }
    }
}
