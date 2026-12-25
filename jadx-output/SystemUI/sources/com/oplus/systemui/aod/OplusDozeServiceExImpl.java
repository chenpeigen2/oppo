package com.oplus.systemui.aod;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyEvent;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.aod.OplusDozeServiceEx;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.doze.DozeService;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.OplusWakeUpController;
import com.oplus.systemui.aod.scene.PanoramicAodGestureController;
import com.oplus.systemui.aod.sensor.backlight.OplusPanoramicAODLightController;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusDozeServiceExImpl extends OplusDozeServiceEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusDozeService";
    public static boolean applyCurrentScreenBrightness;
    private final AodRecord aodRecord;
    private final DozeServiceHost dozeServiceHost;
    private final KeyguardRepository keyguardRepository;
    public Context mContext;
    private DozeService mDozeService;
    private FalsingCollector mFalsingCollector;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean getApplyCurrentScreenBrightness() {
            return OplusDozeServiceExImpl.applyCurrentScreenBrightness;
        }

        public final void setApplyCurrentScreenBrightness(boolean z) {
            OplusDozeServiceExImpl.applyCurrentScreenBrightness = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.OplusDozeServiceExImpl$onDreamingStarted$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ boolean $reshowWhileDreaming;
        public /* synthetic */ OplusDozeServiceExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusWakeUpController.Companion companion = OplusWakeUpController.Companion;
            Context context = this.this$0.mContext;
            if (context == null) {
                context = null;
            }
            companion.getInstance(context).registerWakeUpMonitor();
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDoubleClickSleep().registerProximitySensor();
            PanoramicAodGestureController.Companion companion2 = PanoramicAodGestureController.Companion;
            Context context2 = this.this$0.mContext;
            companion2.getInstance(context2 != null ? context2 : null).registerPanoramicAodGestureMonitor(this.$reshowWhileDreaming);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.OplusDozeServiceExImpl$onDreamingStopped$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20002 implements Runnable {
        public /* synthetic */ OplusDozeServiceExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusWakeUpController.Companion companion = OplusWakeUpController.Companion;
            Context context = this.this$0.mContext;
            if (context == null) {
                context = null;
            }
            companion.getInstance(context).unregisterWakeUpMonitor();
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDoubleClickSleep().unregisterProximitySensor();
            PanoramicAodGestureController.Companion companion2 = PanoramicAodGestureController.Companion;
            Context context2 = this.this$0.mContext;
            companion2.getInstance(context2 != null ? context2 : null).unregisterPanoramicAodGestureMonitor();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.OplusDozeServiceExImpl$setBrightnessBeforeDozing$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Ref$IntRef $curScreenBrightness;
        public /* synthetic */ OplusPanoramicAODLightController $panoramicAODLightController;

        @Override // java.lang.Runnable
        public final void run() {
            this.$curScreenBrightness.element = (int) this.$panoramicAODLightController.getScreenBrightnessLevelAutomatic();
        }
    }

    public OplusDozeServiceExImpl(DozeServiceHost dozeServiceHost, KeyguardRepository keyguardRepository, AodRecord aodRecord) {
        this.dozeServiceHost = dozeServiceHost;
        this.keyguardRepository = keyguardRepository;
        this.aodRecord = aodRecord;
    }

    @Override // com.android.systemui.aod.OplusDozeServiceEx
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zDispatchKeyEvent;
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        Context context = this.mContext;
        if (context == null) {
            context = null;
        }
        synchronized (this) {
            zDispatchKeyEvent = this.aodRecord.dispatchKeyEvent(context, keyEvent);
        }
        return zDispatchKeyEvent;
    }

    @Override // com.android.systemui.aod.OplusDozeServiceEx
    public float getDozeScreenBrightness() {
        DozeService dozeService = this.mDozeService;
        Float fValueOf = dozeService != null ? Float.valueOf(dozeService.getDozeScreenBrightness()) : null;
        return fValueOf != null ? fValueOf.floatValue() : super.getDozeScreenBrightness();
    }

    @Override // com.android.systemui.aod.OplusDozeServiceEx
    public int getDozeScreenState() {
        DozeService dozeService = this.mDozeService;
        if (dozeService != null) {
            return dozeService.getDozeScreenState();
        }
        return 0;
    }

    public final boolean isCurrentInZenAod() {
        boolean zIsCurrentZenAodController;
        synchronized (this) {
            zIsCurrentZenAodController = this.aodRecord.isCurrentZenAodController();
        }
        return zIsCurrentZenAodController;
    }

    @Override // com.android.systemui.aod.OplusDozeServiceEx
    public final boolean isDozing() {
        DozeService dozeService = this.mDozeService;
        return dozeService != null && dozeService.isDozing();
    }

    public final boolean isInitAodRoot() {
        boolean zIsInitAodRoot;
        OplusSubDisplayUtils.Companion companion = OplusSubDisplayUtils.Companion;
        Context context = this.mContext;
        if (context == null) {
            context = null;
        }
        if (!companion.getInstance(context).getSupportSubDisplay()) {
            return true;
        }
        synchronized (this) {
            zIsInitAodRoot = this.aodRecord.isInitAodRoot();
        }
        return zIsInitAodRoot;
    }

    @Override // com.android.systemui.aod.OplusDozeServiceEx
    public void onConfigurationChanged(Configuration configuration) {
        synchronized (this) {
            this.aodRecord.dispatch(7, configuration);
        }
    }

    @Override // com.android.systemui.aod.OplusDozeServiceEx
    public void onCreate(DozeService dozeService, FalsingCollector falsingCollector) {
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "Doze Service onCreate service " + dozeService, null, 8);
        synchronized (this) {
            this.mDozeService = dozeService;
            this.mContext = dozeService.getApplicationContext();
            this.aodRecord.onDreamCreate(null);
            this.aodRecord.dispatch(0);
        }
        this.mFalsingCollector = falsingCollector;
    }

    @Override // com.android.systemui.aod.OplusDozeServiceEx
    public final void onDestroy() {
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "Doze Service onDestroy", null, 8);
        synchronized (this) {
            this.aodRecord.dispatch(3);
            this.mDozeService = null;
        }
        FalsingCollector falsingCollector = this.mFalsingCollector;
        if (falsingCollector != null) {
            falsingCollector.setShowingAod(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0327 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0479 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0158 A[Catch: all -> 0x0124, TryCatch #1 {, blocks: (B:45:0x0114, B:47:0x0118, B:53:0x013f, B:56:0x0154, B:58:0x0161, B:59:0x0173, B:57:0x0158, B:52:0x0128), top: B:219:0x0114, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x023c  */
    @Override // com.android.systemui.aod.OplusDozeServiceEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDreamingStarted(boolean r14) {
        /*
            Method dump skipped, instructions count: 1270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.OplusDozeServiceExImpl.onDreamingStarted(boolean):void");
    }

    @Override // com.android.systemui.aod.OplusDozeServiceEx
    public final void onDreamingStopped() {
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "Doze Service onDreamingStopped", null, 8);
        synchronized (this) {
            this.aodRecord.dispatch(2);
        }
        this.dozeServiceHost.stopDozing();
        FalsingCollector falsingCollector = this.mFalsingCollector;
        if (falsingCollector != null) {
            falsingCollector.setShowingAod(false);
        }
        Context context = this.mContext;
        AODDisplayUtil.getInstance(context != null ? context : null).onDreamingStop();
        RunnableC20002 runnableC20002 = new RunnableC20002();
        runnableC20002.this$0 = this;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(runnableC20002);
    }

    @Override // com.android.systemui.aod.OplusDozeServiceEx
    public final void onSmallFoldAodChange() {
        this.aodRecord.smallFoldAodChange();
    }

    @Override // com.android.systemui.aod.OplusDozeServiceEx
    public final void onZenAodChange() {
        this.aodRecord.zenAodChange();
    }

    public final void removeDreamWindow() {
        synchronized (this) {
            this.aodRecord.dispatch(6);
        }
    }

    public final void reshowDreamForResolutionChanged() {
        synchronized (this) {
            this.aodRecord.dispatch(5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // com.android.systemui.aod.OplusDozeServiceEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int setBrightnessBeforeDozing() {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.OplusDozeServiceExImpl.setBrightnessBeforeDozing():int");
    }

    @Override // com.android.systemui.aod.OplusDozeServiceEx
    public void setBrightnessForFallbackStrategy(float f) {
        DozeService dozeService = this.mDozeService;
        if (dozeService != null) {
            dozeService.setDozeScreenBrightness(f);
        }
    }

    @Override // com.android.systemui.aod.OplusDozeServiceEx
    public void setDozeScreenBrightness(float f) {
        DozeService dozeService;
        DozeService dozeService2 = this.mDozeService;
        if (dozeService2 == null || !dozeService2.isDozing() || (dozeService = this.mDozeService) == null) {
            return;
        }
        dozeService.setDozeScreenBrightness(f);
    }

    @Override // com.android.systemui.aod.OplusDozeServiceEx
    public void setDozeScreenState(int i) {
        DozeService dozeService;
        DozeService dozeService2 = this.mDozeService;
        if (dozeService2 == null || !dozeService2.isDozing() || (dozeService = this.mDozeService) == null) {
            return;
        }
        dozeService.setDozeScreenState(i);
    }

    @Override // com.android.systemui.aod.OplusDozeServiceEx
    public final void startShow(boolean z) {
        synchronized (this) {
            this.aodRecord.dispatch(4, Boolean.valueOf(z));
        }
    }

    @Override // com.android.systemui.aod.OplusDozeServiceEx
    public final void updateAodIsShow(boolean z) {
        this.keyguardRepository.setAodIsShow(z);
    }
}
