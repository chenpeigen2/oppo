package com.oplus.systemui.aod;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.TraceNameSupplier;
import android.view.KeyEvent;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticOutline0;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import com.oplus.base.ocrscanner.oseesdk.api.JumpStatus;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.controller.BaseAodController;
import com.oplus.systemui.aod.controller.ClassicAodController;
import com.oplus.systemui.aod.controller.EmptyAodController;
import com.oplus.systemui.aod.controller.PanoramicAodController;
import com.oplus.systemui.aod.controller.SmallFoldAodController;
import com.oplus.systemui.aod.controller.VipAodController;
import com.oplus.systemui.aod.controller.WorkshopAodController;
import com.oplus.systemui.aod.controller.ZenAodController;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.lifecycle.AodLifecycle;
import com.oplus.systemui.aod.lifecycle.AodLifecycle$dispatchAodReShow$1;
import com.oplus.systemui.aod.lifecycle.AodLifecycle$dispatchAodRemoveComponent$1;
import com.oplus.systemui.aod.lifecycle.AodLifecycle$dispatchDreamCreate$1;
import com.oplus.systemui.aod.lifecycle.AodLifecycle$dispatchDreamDestroy$1;
import com.oplus.systemui.aod.lifecycle.AodLifecycle$dispatchDreamStop$1;
import com.oplus.systemui.aod.stealthmode.AodStealthModeManager;
import com.oplus.systemui.aod.zenmode.ZenAodUtils;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodRecord {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AodRecord";
    public final AODDisplayUtil aodDisplayUtil;
    private final AodLifecycle aodLifecycle;
    private final AodLifecycleHandler aodLifecycleHandler;
    private final Lazy context$delegate;
    private BaseAodController currentAodController;
    private final Context injectedContext;
    private final Looper mainLooper;
    private final SeedlingPluginManager seedlingPluginManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AodLifecycleHandler extends Handler {
        private AodLifecycle aodLifecycle;

        public AodLifecycleHandler(Looper looper, AodLifecycle aodLifecycle) {
            super(looper);
            this.aodLifecycle = aodLifecycle;
        }

        public final AodLifecycle getAodLifecycle() {
            return this.aodLifecycle;
        }

        public String getTraceName(Message message) {
            String str;
            if ((message.getCallback() instanceof TraceNameSupplier) || message.getCallback() != null) {
                return super.getTraceName(message);
            }
            Companion companion = AodRecord.Companion;
            int i = message.what;
            companion.getClass();
            switch (i) {
                case 0:
                    str = "DREAM_CREATE";
                    break;
                case 1:
                    str = "DREAM_START";
                    break;
                case 2:
                    str = "DREAM_STOP";
                    break;
                case 3:
                    str = "DREAM_DESTROY";
                    break;
                case 4:
                    str = "AOD_START_SHOW";
                    break;
                case 5:
                    str = "AOD_RE_SHOW";
                    break;
                case 6:
                    str = "AOD_REMOVE_COMPONENT";
                    break;
                case 7:
                    str = "CONFIGURATION_CHANGE";
                    break;
                default:
                    str = "UNKNOWN";
                    break;
            }
            return "AodRecord#".concat(str);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    AodLifecycle aodLifecycle = this.aodLifecycle;
                    aodLifecycle.getClass();
                    aodLifecycle.dispatch(AodLifecycle$dispatchDreamCreate$1.INSTANCE);
                    break;
                case 1:
                    AodLifecycle aodLifecycle2 = this.aodLifecycle;
                    Object obj = message.obj;
                    aodLifecycle2.dispatchDreamStart(obj instanceof Boolean ? (Boolean) obj : null);
                    break;
                case 2:
                    AodLifecycle aodLifecycle3 = this.aodLifecycle;
                    aodLifecycle3.getClass();
                    aodLifecycle3.dispatch(AodLifecycle$dispatchDreamStop$1.INSTANCE);
                    break;
                case 3:
                    AodLifecycle aodLifecycle4 = this.aodLifecycle;
                    aodLifecycle4.getClass();
                    aodLifecycle4.dispatch(AodLifecycle$dispatchDreamDestroy$1.INSTANCE);
                    AodRecord.this.onDreamDestroy();
                    break;
                case 4:
                    AodLifecycle aodLifecycle5 = this.aodLifecycle;
                    Object obj2 = message.obj;
                    aodLifecycle5.dispatchAodStarShow(obj2 instanceof Boolean ? (Boolean) obj2 : null);
                    break;
                case 5:
                    AodLifecycle aodLifecycle6 = this.aodLifecycle;
                    aodLifecycle6.getClass();
                    aodLifecycle6.dispatch(AodLifecycle$dispatchAodReShow$1.INSTANCE);
                    break;
                case 6:
                    AodLifecycle aodLifecycle7 = this.aodLifecycle;
                    aodLifecycle7.getClass();
                    aodLifecycle7.dispatch(AodLifecycle$dispatchAodRemoveComponent$1.INSTANCE);
                    break;
                case 7:
                    AodLifecycle aodLifecycle8 = this.aodLifecycle;
                    Object obj3 = message.obj;
                    aodLifecycle8.dispatchConfigurationChanged(obj3 instanceof Configuration ? (Configuration) obj3 : null);
                    break;
                default:
                    Gson$$ExternalSyntheticBUOutline0.m(message, "Unknown message: ");
                    break;
            }
        }

        public final void setAodLifecycle(AodLifecycle aodLifecycle) {
            this.aodLifecycle = aodLifecycle;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AodRecord(Context context, AodLifecycle aodLifecycle, Looper looper, SeedlingPluginManager seedlingPluginManager) {
        this.injectedContext = context;
        this.aodLifecycle = aodLifecycle;
        this.mainLooper = looper;
        this.seedlingPluginManager = seedlingPluginManager;
        AodRecord$$ExternalSyntheticLambda0 aodRecord$$ExternalSyntheticLambda0 = new AodRecord$$ExternalSyntheticLambda0();
        aodRecord$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.context$delegate = LazyKt__LazyJVMKt.lazy(aodRecord$$ExternalSyntheticLambda0);
        this.aodDisplayUtil = AODDisplayUtil.getInstance(getContext());
        this.aodLifecycleHandler = new AodLifecycleHandler(looper, aodLifecycle);
    }

    private final Context getContext() {
        return (Context) this.context$delegate.getValue();
    }

    public final BaseAodController createAodController() {
        return createAodControllerByPerformType(getPerformAodType());
    }

    public final BaseAodController createAodControllerByPerformType(int i) {
        if (i == 0) {
            EmptyAodController emptyAodController = new EmptyAodController(getContext());
            emptyAodController.withRootLayout = true;
            emptyAodController.withAodThreeKeyLayout = true;
            emptyAodController.withCurvedDisplayView = true;
            return emptyAodController;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return new SmallFoldAodController(getContext());
                }
                PanoramicAodController panoramicAodController = new PanoramicAodController(getContext());
                panoramicAodController.withAodThreeKeyLayout = true;
                return panoramicAodController;
            }
            WorkshopAodController workshopAodController = new WorkshopAodController(getContext());
            workshopAodController.withRootLayout = true;
            workshopAodController.withAodThreeKeyLayout = true;
            workshopAodController.withCurvedDisplayView = true;
            workshopAodController.withLockTipsView = true;
            workshopAodController.withMediaCapsule = true;
            workshopAodController.withSeedlingCapsule(this.seedlingPluginManager);
            return workshopAodController;
        }
        AodStealthModeManager.INSTANCE.getClass();
        if (AodStealthModeManager.isStealthSecurityModeEnable()) {
            VipAodController vipAodController = new VipAodController(getContext());
            vipAodController.withRootLayout = true;
            vipAodController.withAodThreeKeyLayout = true;
            vipAodController.withCurvedDisplayView = true;
            vipAodController.withLockTipsView = true;
            return vipAodController;
        }
        if (ZenAodUtils.isZenAodSwitchOn(getContext()) && ZenAodUtils.isInZenMode(getContext())) {
            ZenAodController zenAodController = new ZenAodController(getContext());
            zenAodController.withRootLayout = true;
            zenAodController.withAodThreeKeyLayout = true;
            zenAodController.withCurvedDisplayView = true;
            return zenAodController;
        }
        ClassicAodController classicAodController = new ClassicAodController(getContext());
        classicAodController.withRootLayout = true;
        classicAodController.withAodThreeKeyLayout = true;
        classicAodController.withCurvedDisplayView = true;
        classicAodController.withLockTipsView = true;
        classicAodController.withMediaCapsule = true;
        classicAodController.withSeedlingCapsule(this.seedlingPluginManager);
        return classicAodController;
    }

    public final void dispatch(int i) {
        this.aodLifecycleHandler.obtainMessage(i).sendToTarget();
    }

    public final boolean dispatchKeyEvent(Context context, KeyEvent keyEvent) {
        BaseAodController baseAodController = this.currentAodController;
        if (baseAodController != null) {
            return baseAodController.dispatchKeyEvent(context, keyEvent);
        }
        return false;
    }

    public final int getPerformAodType() {
        boolean z = this.aodDisplayUtil.mIsAodPerformTypeInit;
        AODDisplayUtil aODDisplayUtil = this.aodDisplayUtil;
        return z ? aODDisplayUtil.getPerformAodType() : aODDisplayUtil.getDeterminePerformAodType();
    }

    public final boolean isCurrentZenAodController() {
        return this.currentAodController instanceof ZenAodController;
    }

    public final boolean isInitAodRoot() {
        BaseAodController baseAodController = this.currentAodController;
        if (baseAodController != null) {
            return baseAodController.isInitAodRoot();
        }
        return false;
    }

    public final void onDreamCreate(Integer num) {
        BaseAodController baseAodController = this.currentAodController;
        if (baseAodController != null) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "another dream created!", null, 8);
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().logAodEvent("another dream created!");
            this.aodLifecycleHandler.removeMessages(3);
            BaseAodController baseAodController2 = this.currentAodController;
            if (baseAodController2 != null) {
                baseAodController2.onDreamingDestroyed(true);
            }
            this.aodLifecycle.removeObserver(baseAodController);
            this.currentAodController = null;
        }
        BaseAodController baseAodControllerCreateAodControllerByPerformType = num != null ? createAodControllerByPerformType(num.intValue()) : createAodController();
        this.currentAodController = baseAodControllerCreateAodControllerByPerformType;
        if (baseAodControllerCreateAodControllerByPerformType != null) {
            this.aodLifecycle.mObservers.add(baseAodControllerCreateAodControllerByPerformType);
        }
    }

    public final void onDreamDestroy() {
        BaseAodController baseAodController = this.currentAodController;
        if (baseAodController != null) {
            this.aodLifecycle.removeObserver(baseAodController);
        }
        this.currentAodController = null;
    }

    public final void smallFoldAodChange() {
        if (this.currentAodController == null || !AodData.getInstance(getContext()).mAodOptionsMgr.isCurrentFullScreen() || (this.currentAodController instanceof SmallFoldAodController)) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "smallFoldAodChange", null, 8);
        AODDisplayUtil aODDisplayUtil = this.aodDisplayUtil;
        aODDisplayUtil.mPerformAodType = 4;
        aODDisplayUtil.mAODProcessType = JumpStatus.JUMP_TO_SCANNER;
        EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(aODDisplayUtil.mAODProcessType, LogUtil.TAG_AOD, "AODDisplayUtil", new StringBuilder("switchToSmallFoldFullscreenAod, AodType="));
        BaseAodController baseAodController = this.currentAodController;
        if (baseAodController != null) {
            baseAodController.onDreamingStopped();
        }
        BaseAodController baseAodController2 = this.currentAodController;
        if (baseAodController2 != null) {
            baseAodController2.onDreamingDestroyed(false);
        }
        onDreamDestroy();
        onDreamCreate(4);
        BaseAodController baseAodController3 = this.currentAodController;
        if (baseAodController3 != null) {
            baseAodController3.onDreamingCreated();
        }
        BaseAodController baseAodController4 = this.currentAodController;
        if (baseAodController4 != null) {
            baseAodController4.onDreamingStarted(false);
        }
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().onDreamingStarted(true);
    }

    public final void zenAodChange() {
        if (this.currentAodController == null) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "zenAodChange", null, 8);
        BaseAodController baseAodController = this.currentAodController;
        if (baseAodController instanceof ZenAodController) {
            baseAodController.onDreamingStopped();
            BaseAodController baseAodController2 = this.currentAodController;
            if (baseAodController2 != null) {
                baseAodController2.onDreamingDestroyed(false);
            }
            OplusAODMaskAnimController oplusAODMaskAnimController = this.aodDisplayUtil.mOplusAODMaskAnimController;
            oplusAODMaskAnimController.getClass();
            LogUtil.i$default(LogUtil.TAG_AOD, "OplusAODMaskAnimController", "setAodMaskVisibleWhileZenAodChangeToWorkshop: show aod mask", null, 8);
            oplusAODMaskAnimController.showAodMask("zen_aod_change_to_workshop");
            onDreamDestroy();
            onDreamCreate(null);
            BaseAodController baseAodController3 = this.currentAodController;
            if (baseAodController3 != null) {
                baseAodController3.onDreamingCreated();
            }
            BaseAodController baseAodController4 = this.currentAodController;
            if (baseAodController4 != null) {
                baseAodController4.onDreamingStarted(false);
            }
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().onDreamingStarted(true);
        }
    }

    public final void dispatch(int i, Object obj) {
        this.aodLifecycleHandler.obtainMessage(i, obj).sendToTarget();
    }
}
