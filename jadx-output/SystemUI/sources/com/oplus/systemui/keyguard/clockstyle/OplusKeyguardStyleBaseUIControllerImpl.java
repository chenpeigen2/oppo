package com.oplus.systemui.keyguard.clockstyle;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.backlight.ui.view.KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewControllerEx;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.google.android.setupdesign.view.GradientCircularProgressIndicator;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.keyguard.IOplusStyleBaseUI;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.comm.Comm;
import com.oplus.keyguard.config.ClockStyleConfig;
import com.oplus.keyguard.plugin.BaseUIPlugin;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl$initFpInfo$2;
import com.oplus.systemui.keyguard.helper.OplusKeyguardBottomAreaColorHelper;
import com.oplus.systemui.keyguard.helper.ScreenResolutionHelper;
import com.oplus.systemui.keyguard.ui.view.OplusKeyguardBottomAreaView;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardStyleBaseUIControllerImpl implements IOplusKeyguardStyleBaseUIController, IOplusStyleBaseUI.Callback, ConfigurationController.ConfigurationListener, OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener {
    public static final Companion Companion = new Companion();
    private static final String FP_ICON_INFO = "fingerprint_icon_info";
    public static final String ON_RELOAD_FLAG_CHANGED = "onReloadFlagChanged";
    private static final String TAG = "OplusKeyguardStyleBaseUIController";
    private final OplusKeyguardStyleBaseUIControllerImpl$affordanceColorChangeCallback$1 affordanceColorChangeCallback;
    private volatile View baseUIAffordanceContainer;
    private final BaseUIPlugin baseUIPlugin;
    private final Flow baseUIStateFlow;
    private final MutableStateFlow buttonStateFlow;
    private final Lazy configurationController;
    private final Context context;
    private final FingerSwitchHelper.FingerSwitchChangeCallback fingerSwitchChangeCallback;
    public volatile int fpDownMarginBottomStatic;
    public volatile int fpIconSize;
    public volatile boolean fpIconVisible;
    public volatile boolean hasSpringAnimTriggered;
    private final Lazy keyguardBottomAreaColorHelper;
    private final OplusKeyguardBottomAreaView keyguardBottomAreaView;
    private final Lazy keyguardStateController;
    private final Lazy keyguardUpdateMonitorLazy;
    public volatile boolean mDebugAffordanceLog;
    private final Lazy notificationPanelViewControllerEx;
    private volatile View oldEndButton;
    private volatile View oldStartButton;
    private final Lazy oplusBiometricAuthControllerLazy;
    private final MutableStateFlow reloadFlagFlow;
    private final KeyguardUpdateMonitorCallback updateMonitorCallback;
    public volatile int fpInfoDisplayWidth = -1;
    public volatile boolean recordIsFingerprintSwitchOn = true;
    private volatile ClockSize currentClockSize = ClockSize.SMALL;
    private final kotlin.Lazy keyguardBottomAreaController$delegate = LazyKt__LazyJVMKt.lazy(new OplusKeyguardStyleBaseUIControllerImpl$$ExternalSyntheticLambda1());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl$updateCapsulePosition$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ int $targetMargin;
        public /* synthetic */ OplusKeyguardStyleBaseUIControllerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.getKeyguardBottomAreaController().updateNotificationCapsulePosition(this.$targetMargin);
        }
    }

    public OplusKeyguardStyleBaseUIControllerImpl(Context context, BaseUIPlugin baseUIPlugin, OplusKeyguardBottomAreaView oplusKeyguardBottomAreaView, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6) throws JSONException {
        this.context = context;
        this.baseUIPlugin = baseUIPlugin;
        this.keyguardBottomAreaView = oplusKeyguardBottomAreaView;
        this.keyguardBottomAreaColorHelper = lazy;
        this.oplusBiometricAuthControllerLazy = lazy2;
        this.keyguardUpdateMonitorLazy = lazy3;
        this.keyguardStateController = lazy4;
        this.configurationController = lazy5;
        this.notificationPanelViewControllerEx = lazy6;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this.buttonStateFlow = MutableStateFlow;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(0);
        this.reloadFlagFlow = MutableStateFlow2;
        this.baseUIStateFlow = FlowKt.flowCombine(MutableStateFlow, MutableStateFlow2, new OplusKeyguardStyleBaseUIControllerImpl$baseUIStateFlow$1(3, null));
        OplusKeyguardStyleBaseUIControllerImpl$affordanceColorChangeCallback$1 oplusKeyguardStyleBaseUIControllerImpl$affordanceColorChangeCallback$1 = new OplusKeyguardStyleBaseUIControllerImpl$affordanceColorChangeCallback$1();
        oplusKeyguardStyleBaseUIControllerImpl$affordanceColorChangeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.affordanceColorChangeCallback = oplusKeyguardStyleBaseUIControllerImpl$affordanceColorChangeCallback$1;
        OplusKeyguardStyleBaseUIControllerImpl$updateMonitorCallback$1 oplusKeyguardStyleBaseUIControllerImpl$updateMonitorCallback$1 = new OplusKeyguardStyleBaseUIControllerImpl$updateMonitorCallback$1();
        oplusKeyguardStyleBaseUIControllerImpl$updateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateMonitorCallback = oplusKeyguardStyleBaseUIControllerImpl$updateMonitorCallback$1;
        OplusKeyguardStyleBaseUIControllerImpl$fingerSwitchChangeCallback$1 oplusKeyguardStyleBaseUIControllerImpl$fingerSwitchChangeCallback$1 = new OplusKeyguardStyleBaseUIControllerImpl$fingerSwitchChangeCallback$1();
        oplusKeyguardStyleBaseUIControllerImpl$fingerSwitchChangeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.fingerSwitchChangeCallback = oplusKeyguardStyleBaseUIControllerImpl$fingerSwitchChangeCallback$1;
        baseUIPlugin.registerCallback(this);
        FingerSwitchHelper.Companion.getInstance(context).addCallback(oplusKeyguardStyleBaseUIControllerImpl$fingerSwitchChangeCallback$1);
        ((OplusBiometricAuthController) lazy2.get()).addVisibilityListener(this);
        ((ConfigurationController) lazy5.get()).addCallback(this);
        ((KeyguardUpdateMonitor) lazy3.get()).registerCallback(oplusKeyguardStyleBaseUIControllerImpl$updateMonitorCallback$1);
        initFpInfoAndUpdateCapsulePosition(getLatestBaseDisplayWidth());
    }

    public static void callAcrossClassLoader(View view, String str, Bundle bundle) {
        try {
            Comm.CommDelegate commDelegate = Comm.Companion.get(view);
            if (commDelegate != null) {
                commDelegate.call(str, bundle);
            }
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM != null) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("invokeCrossClassLoader exception: ", thM.getMessage(), TAG);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OplusKeyguardBottomAreaControllerEx getKeyguardBottomAreaController() {
        return (OplusKeyguardBottomAreaControllerEx) this.keyguardBottomAreaController$delegate.getValue();
    }

    private final int getLatestBaseDisplayWidth() {
        Object objM10817constructorimpl;
        try {
            ScreenResolutionHelper companion = ScreenResolutionHelper.Companion.getInstance(this.context);
            companion.updateDisplaySize();
            objM10817constructorimpl = Result.m10817constructorimpl(Integer.valueOf(companion.getBaseDisplayWidth()));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getLatestBaseDisplayWidth exception: ", thM10818exceptionOrNullimpl.getMessage(), TAG);
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = -1;
        }
        int iIntValue = ((Number) objM10817constructorimpl).intValue();
        if (iIntValue > 0) {
            return iIntValue;
        }
        return -1;
    }

    public static void printUpdateDraggableStateLog(IOplusKeyguardStyleBaseUIController.DraggableState draggableState, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            int action = draggableState.getAction();
            float progress = draggableState.getProgress();
            float startVelocity = draggableState.getStartVelocity();
            float stiffness = draggableState.getStiffness();
            float dampingRatio = draggableState.getDampingRatio();
            StringBuilder sbM = NormalizedTouchData$$ExternalSyntheticOutline0.m(progress, action, "updateDraggableState action: ", " progress: ", "  startVelocity: ");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, startVelocity, " stiffness: ", stiffness, " dampingRatio: ");
            sbM.append(dampingRatio);
            sbM.append(" hasSpringAnimTriggered: ");
            sbM.append(z);
            Log.d("SystemUi--Keyguard", "OplusKeyguardStyleBaseUIController-->".concat(sbM.toString()));
        }
    }

    public static void updateDraggableProgress$default(OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl, float f) {
        ImageView startButton = oplusKeyguardStyleBaseUIControllerImpl.getStartButton();
        Bundle bundle = new Bundle();
        bundle.putInt(ItemInfo.KEY_VIEW_TYPE, 30);
        bundle.putInt("direction", 1);
        bundle.putFloat(GradientCircularProgressIndicator.STATE_PROGRESS, f);
        bundle.putFloat("maxDistance", 40.0f);
        callAcrossClassLoader(startButton, "updateDraggableProgress", bundle);
        ImageView endButton = oplusKeyguardStyleBaseUIControllerImpl.getEndButton();
        Bundle bundle2 = new Bundle();
        bundle2.putInt(ItemInfo.KEY_VIEW_TYPE, 31);
        bundle2.putInt("direction", -1);
        bundle2.putFloat(GradientCircularProgressIndicator.STATE_PROGRESS, f);
        bundle2.putFloat("maxDistance", 40.0f);
        callAcrossClassLoader(endButton, "updateDraggableProgress", bundle2);
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public void dump(PrintWriter printWriter, String[] strArr) {
        if (strArr.length == 2 && "affordancelog".equals(strArr[0])) {
            String str = strArr[1];
            if ("enable".equals(str)) {
                this.mDebugAffordanceLog = true;
                printWriter.println("OplusKeyguardStyleBaseUIControllerImpl: Enable affordance log;");
            } else if ("disable".equals(str)) {
                this.mDebugAffordanceLog = false;
                printWriter.println("OplusKeyguardStyleBaseUIControllerImpl: Disable affordance log;");
            }
        }
        printWriter.println("OplusKeyguardStyleBaseUIControllerImpl:");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tmDebugAffordanceLog=", this.mDebugAffordanceLog);
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public View getAffordanceContainer() {
        return this.baseUIPlugin.getView(2);
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public Flow getBaseUIStateFlow() {
        return this.baseUIStateFlow;
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public int getCapsuleFingerprintInterval() throws Resources.NotFoundException {
        Object objM10817constructorimpl;
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.interval_between_capsule_and_fingerprint);
        try {
            Comm.CommDelegate commDelegate = Comm.Companion.get(getAffordanceContainer());
            Bundle bundleCall = commDelegate != null ? commDelegate.call("getCapsuleFingerprintInterval", null) : null;
            dimensionPixelSize = bundleCall != null ? bundleCall.getInt("capsuleFpInterval") : this.context.getResources().getDimensionPixelSize(R.dimen.interval_between_capsule_and_fingerprint);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardStyleBaseUIController-->".concat("getCapsuleFingerprintInterval capsuleFpInterval: " + dimensionPixelSize));
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getCapsuleFingerprintInterval exception: ", thM10818exceptionOrNullimpl.getMessage(), TAG);
        }
        return dimensionPixelSize;
    }

    public final int getCapsulePosition(Context context, boolean z, boolean z2, boolean z3, boolean z4) throws Resources.NotFoundException {
        int i;
        int dimensionPixelSize;
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.affordance_vertical_margin_default);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.base_ui_fp_height_threshold_low);
        int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R.dimen.base_ui_fp_height_threshold_high);
        int dimensionPixelSize5 = context.getResources().getDimensionPixelSize(R.dimen.base_ui_keyguard_affordance_height);
        if (z) {
            if (this.fpDownMarginBottomStatic < dimensionPixelSize3) {
                if ((z4 || !z2) && !z3) {
                    i = this.fpDownMarginBottomStatic + this.fpIconSize;
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.base_ui_capsule_above_fp_icon);
                    dimensionPixelSize2 = i + dimensionPixelSize;
                } else {
                    dimensionPixelSize2 = ((this.fpIconSize / 2) + this.fpDownMarginBottomStatic) - (dimensionPixelSize5 / 2);
                }
            } else if (this.fpDownMarginBottomStatic < dimensionPixelSize4 && ((z4 || !z2) && !z3)) {
                i = this.fpDownMarginBottomStatic + this.fpIconSize;
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.base_ui_capsule_above_fp_icon);
                dimensionPixelSize2 = i + dimensionPixelSize;
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            int iPx2dp = px2dp(dimensionPixelSize2);
            float f = context.getResources().getDisplayMetrics().density;
            int i2 = this.fpIconSize;
            int iPx2dp2 = px2dp(this.fpIconSize);
            int i3 = this.fpDownMarginBottomStatic;
            int iPx2dp3 = px2dp(this.fpDownMarginBottomStatic);
            int iPx2dp4 = px2dp(dimensionPixelSize3);
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("updateCapsule targetMarginPosition=", dimensionPixelSize2, iPx2dp, "(", "dp), density=");
            ChildHelper$$ExternalSyntheticOutline0.m(f, i2, ", fpIconSize=", "(", sbM);
            RectList$$ExternalSyntheticOutline0.m(iPx2dp2, i3, "dp), fpDownMarginBottomStatic=", "(", sbM);
            RectList$$ExternalSyntheticOutline0.m(iPx2dp3, dimensionPixelSize3, "dp), lowFpThreshold=", "(", sbM);
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(iPx2dp4, "dp), hasUdfpsIconPadding=", ", canDismissLockScreen=", sbM, z);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", immersed=", ", fpIconVisible=", sbM, z2, z3);
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusKeyguardStyleBaseUIController-->", "SystemUi--Keyguard", sbM, z4);
        }
        return dimensionPixelSize2;
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public ImageView getEndButton() {
        View view = this.baseUIPlugin.getView(31);
        if (!(view instanceof ImageView)) {
            return (ImageView) this.keyguardBottomAreaView.findViewById(R.id.end_button);
        }
        if (!view.equals(this.oldEndButton)) {
            View view2 = this.oldEndButton;
            if (view2 != null) {
                view2.setVisibility(4);
            }
            tryUpdateAffordanceContainer();
            this.oldEndButton = view;
        }
        return (ImageView) view;
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public ImageView getStartButton() {
        View view = this.baseUIPlugin.getView(30);
        if (!(view instanceof ImageView)) {
            return (ImageView) this.keyguardBottomAreaView.findViewById(R.id.start_button);
        }
        if (!view.equals(this.oldStartButton)) {
            View view2 = this.oldStartButton;
            if (view2 != null) {
                view2.setVisibility(4);
            }
            tryUpdateAffordanceContainer();
            this.oldStartButton = view;
        }
        return (ImageView) view;
    }

    public final boolean haveFp() {
        KeyguardFeatureOption.INSTANCE.getClass();
        return KeyguardFeatureOption.isSupportUdfps() && FingerSwitchHelper.Companion.getInstance(this.context).isFingerprintUnlockEnable();
    }

    public final void initFpInfoAndUpdateCapsulePosition(int i) throws JSONException {
        OplusKeyguardStyleBaseUIControllerImpl$$ExternalSyntheticLambda0 oplusKeyguardStyleBaseUIControllerImpl$$ExternalSyntheticLambda0 = new OplusKeyguardStyleBaseUIControllerImpl$$ExternalSyntheticLambda0();
        oplusKeyguardStyleBaseUIControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        KeyguardFingerprintUtils.initFingerSizeProp();
        KeyguardFingerprintUtils.calculateFpIconSizeParams(this.context);
        this.fpIconSize = KeyguardFingerprintUtils.INSTANCE.getPressedIconSize();
        this.fpDownMarginBottomStatic = (int) (r1.getIconMarginBottom() - (this.fpIconSize * 0.5f));
        this.fpInfoDisplayWidth = i;
        boolean zHaveFp = haveFp();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fpIconShouldShowOnKeyguard", zHaveFp ? 1 : 0);
        jSONObject.put("fpIconSize", this.fpIconSize);
        jSONObject.put("fpDownMarginBottomStatic", this.fpDownMarginBottomStatic);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            int i2 = this.fpIconSize;
            int iPx2dp = px2dp(this.fpIconSize);
            int i3 = this.fpDownMarginBottomStatic;
            int iPx2dp2 = px2dp(this.fpDownMarginBottomStatic);
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("initFpInfo fpIconShouldShowOnKeyguard=", zHaveFp ? 1 : 0, i2, ",fpIconSize=", "(");
            RectList$$ExternalSyntheticOutline0.m(iPx2dp, i3, " dp),fpDownMarginBottomStatic=", "(", sbM);
            RectList$$ExternalSyntheticOutline0.m(iPx2dp2, i, " dp),displayWidth=", ",jsonObject=", sbM);
            sbM.append(jSONObject);
            Log.d("SystemUi--Keyguard", "OplusKeyguardStyleBaseUIController-->".concat(sbM.toString()));
        }
        OplusKeyguardStyleBaseUIControllerImpl$initFpInfo$2 oplusKeyguardStyleBaseUIControllerImpl$initFpInfo$2 = new OplusKeyguardStyleBaseUIControllerImpl$initFpInfo$2();
        oplusKeyguardStyleBaseUIControllerImpl$initFpInfo$2.this$0 = this;
        oplusKeyguardStyleBaseUIControllerImpl$initFpInfo$2.$jsonObject = jSONObject;
        oplusKeyguardStyleBaseUIControllerImpl$initFpInfo$2.$onFpInfoPublished = oplusKeyguardStyleBaseUIControllerImpl$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(oplusKeyguardStyleBaseUIControllerImpl$initFpInfo$2);
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public Boolean isPluginAvailable() {
        int iIntValue = ((Number) this.buttonStateFlow.getValue()).intValue();
        if (iIntValue == -1) {
            return Boolean.FALSE;
        }
        if (iIntValue != 1) {
            return null;
        }
        return Boolean.TRUE;
    }

    public final void onBaseUiPluginLoadedSuccess() {
        IOplusStyleBaseUI.Callback.DefaultImpls.onBaseUiPluginLoadedSuccess(this);
        OplusKeyguardBottomAreaView oplusKeyguardBottomAreaView = this.keyguardBottomAreaView;
        OplusKeyguardStyleBaseUIControllerImpl$initFpInfo$2.AnonymousClass1 anonymousClass1 = new OplusKeyguardStyleBaseUIControllerImpl$initFpInfo$2.AnonymousClass1(1);
        anonymousClass1.$onFpInfoPublished = this;
        VarHandle.storeStoreFence();
        oplusKeyguardBottomAreaView.post(anonymousClass1);
    }

    public final void onBaseUiPluginUnavailable() {
        IOplusStyleBaseUI.Callback.DefaultImpls.onBaseUiPluginUnavailable(this);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardStyleBaseUIController-->onPluginUnavailable");
        }
        KeyguardStyleClockConfigRecord.INSTANCE.getClass();
        KeyguardStyleClockConfigRecord.resetBaseUiStyleConfig();
        View view = this.baseUIAffordanceContainer;
        this.baseUIAffordanceContainer = null;
        if (view != null) {
            if (Intrinsics.areEqual(view.getParent(), this.keyguardBottomAreaView)) {
                this.keyguardBottomAreaView.removeView(view);
            }
            updateKeyguardNotificationMinBottomPaddingForOverlay(false);
        }
        updateState(-1);
        ((OplusKeyguardBottomAreaColorHelper) this.keyguardBottomAreaColorHelper.get()).removeCallback(this.affordanceColorChangeCallback);
        getKeyguardBottomAreaController().updateStateAfterPluginChanged();
    }

    @Override // com.oplus.keyguard.IOplusStyleBaseUI.Callback, com.oplus.keyguard.IOplusStyleBaseCallback
    public Bundle onCall(String str, Bundle bundle) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onCall methodName: ", str, "OplusKeyguardStyleBaseUIController-->", "SystemUi--Keyguard");
        }
        if (!Intrinsics.areEqual(str, ON_RELOAD_FLAG_CHANGED)) {
            return IOplusStyleBaseUI.Callback.DefaultImpls.onCall(this, str, bundle);
        }
        onBaseUiPluginLoadedSuccess();
        return null;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() throws JSONException {
        initFpInfoAndUpdateCapsulePosition(getLatestBaseDisplayWidth());
        updateKeyguardNotificationMinBottomPaddingForOverlay(true);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener
    public final void onFingerprintVisibilityChange(boolean z) throws Resources.NotFoundException {
        this.fpIconVisible = z;
        boolean zHaveFp = haveFp();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("onFingerprintVisibilityChange visible=", ", hasUdfpsIconPadding=", "OplusKeyguardStyleBaseUIController-->", z, zHaveFp));
        }
        updateCapsulePosition();
    }

    public final void onKeyguardStylePluginLoaded() {
        KeyguardStyleClockConfigRecord keyguardStyleClockConfigRecord = KeyguardStyleClockConfigRecord.INSTANCE;
        ClockStyleConfig clockStyleConfig = keyguardStyleClockConfigRecord.getClockStyleConfig();
        int coloringType = clockStyleConfig != null ? clockStyleConfig.getColoringType() : 2;
        getKeyguardBottomAreaController().setStartEndAffordanceId(keyguardStyleClockConfigRecord.getStartEndAffordanceId());
        getKeyguardBottomAreaController().setKeyguardThemeColoringType(coloringType);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onMaxBoundsChanged() throws JSONException {
        refreshFpInfoOnDisplayChanged("onMaxBoundsChanged");
    }

    public final int px2dp(int i) {
        return MathKt.roundToInt(TypedValue.deriveDimension(1, i, this.context.getResources().getDisplayMetrics()));
    }

    public final void refreshFpInfoOnDisplayChanged(String str) throws JSONException {
        int latestBaseDisplayWidth = getLatestBaseDisplayWidth();
        if (latestBaseDisplayWidth == -1 || latestBaseDisplayWidth == this.fpInfoDisplayWidth) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(latestBaseDisplayWidth, "OplusKeyguardStyleBaseUIController-->", "SystemUi--Keyguard", ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.fpInfoDisplayWidth, "refreshFpInfoOnDisplayChanged reason=", str, ", displayWidth: ", " -> "));
        }
        initFpInfoAndUpdateCapsulePosition(latestBaseDisplayWidth);
        updateKeyguardNotificationMinBottomPaddingForOverlay(true);
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public void setClockSize(ClockSize clockSize) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardStyleBaseUIController-->".concat("setClockSize = " + clockSize));
        }
        if (this.currentClockSize != clockSize) {
            this.currentClockSize = clockSize;
            updateCapsulePosition();
        }
    }

    public final void startSpringAnim(int i, int i2, float f, float f2, float f3) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("springAnim: sBtn=", i, i2, ", eBtn:", ", vel:");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f, ", stiff:", f2, ", damping:");
            KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM, f3, "OplusKeyguardStyleBaseUIController-->", "SystemUi--Keyguard");
        }
        ImageView startButton = getStartButton();
        Bundle bundle = new Bundle();
        bundle.putInt(ItemInfo.KEY_VIEW_TYPE, 30);
        bundle.putInt("direction", i);
        bundle.putFloat("startVelocity", f);
        bundle.putFloat("stiffness", f2);
        bundle.putFloat("dampingRatio", f3);
        callAcrossClassLoader(startButton, "startSpringAnim", bundle);
        ImageView endButton = getEndButton();
        Bundle bundle2 = new Bundle();
        bundle2.putInt(ItemInfo.KEY_VIEW_TYPE, 31);
        bundle2.putInt("direction", i2);
        bundle2.putFloat("startVelocity", f);
        bundle2.putFloat("stiffness", f2);
        bundle2.putFloat("dampingRatio", f3);
        callAcrossClassLoader(endButton, "startSpringAnim", bundle2);
    }

    public final synchronized void tryUpdateAffordanceContainer() {
        try {
            View affordanceContainer = getAffordanceContainer();
            if (affordanceContainer != null && !affordanceContainer.equals(this.baseUIAffordanceContainer)) {
                View view = this.baseUIAffordanceContainer;
                if (view != null && Intrinsics.areEqual(view.getParent(), this.keyguardBottomAreaView)) {
                    this.keyguardBottomAreaView.removeView(view);
                }
                ViewParent parent = affordanceContainer.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(affordanceContainer);
                }
                this.keyguardBottomAreaView.addView(affordanceContainer);
                this.baseUIAffordanceContainer = affordanceContainer;
                if (this.baseUIAffordanceContainer != null) {
                    int iIntValue = ((Number) this.reloadFlagFlow.getValue()).intValue() + 1;
                    MutableStateFlow mutableStateFlow = this.reloadFlagFlow;
                    if (iIntValue >= Integer.MAX_VALUE) {
                        mutableStateFlow.setValue(0);
                    } else {
                        mutableStateFlow.setValue(Integer.valueOf(((Number) mutableStateFlow.getValue()).intValue() + 1));
                    }
                }
                updateKeyguardNotificationMinBottomPaddingForOverlay(false);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void updateCapsulePosition() throws Resources.NotFoundException {
        Bundle bundleCall;
        OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl;
        int capsulePosition;
        boolean zHaveFp = haveFp();
        boolean z = ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mCanDismissLockScreen;
        Comm.CommDelegate commDelegate = Comm.Companion.get(this.baseUIAffordanceContainer);
        if (commDelegate != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("hasUdfpsIconPadding", zHaveFp);
            bundle.putBoolean("canDismissLockScreen", z);
            bundle.putBoolean("immersed", this.currentClockSize == ClockSize.IMMERSED);
            bundle.putBoolean("fpIconVisible", this.fpIconVisible);
            bundleCall = commDelegate.call("getCapsulePosition", bundle);
        } else {
            bundleCall = null;
        }
        Bundle bundle2 = bundleCall;
        if (bundle2 != null) {
            oplusKeyguardStyleBaseUIControllerImpl = this;
            capsulePosition = bundle2.getInt("targetMargin", this.context.getResources().getDimensionPixelSize(R.dimen.affordance_vertical_margin_default));
        } else {
            Context contextUpdateDisplayConfiguration$default = KeyguardUtils.Companion.updateDisplayConfiguration$default(KeyguardUtils.Companion, this.context, false, 6);
            if (contextUpdateDisplayConfiguration$default == null) {
                contextUpdateDisplayConfiguration$default = this.context;
            }
            Context context = contextUpdateDisplayConfiguration$default;
            oplusKeyguardStyleBaseUIControllerImpl = this;
            capsulePosition = oplusKeyguardStyleBaseUIControllerImpl.getCapsulePosition(context, zHaveFp, z, this.currentClockSize == ClockSize.IMMERSED, this.fpIconVisible);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            float f = oplusKeyguardStyleBaseUIControllerImpl.context.getResources().getDisplayMetrics().density;
            int iPx2dp = oplusKeyguardStyleBaseUIControllerImpl.px2dp(capsulePosition);
            StringBuilder sbM = KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0.m(f, capsulePosition, "updateCapsulePosition, density=", ", targetMargin=", "(");
            sbM.append(iPx2dp);
            sbM.append("dp) _bundle?:");
            sbM.append(bundle2);
            Log.d("SystemUi--Keyguard", "OplusKeyguardStyleBaseUIController-->".concat(sbM.toString()));
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = oplusKeyguardStyleBaseUIControllerImpl;
        anonymousClass2.$targetMargin = capsulePosition;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass2);
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public void updateDraggableState(IOplusKeyguardStyleBaseUIController.DraggableState draggableState) {
        int action = draggableState.getAction();
        if (action == 0) {
            printUpdateDraggableStateLog(draggableState, this.hasSpringAnimTriggered);
            this.hasSpringAnimTriggered = false;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            printUpdateDraggableStateLog(draggableState, this.hasSpringAnimTriggered);
            if (this.hasSpringAnimTriggered || draggableState.getProgress() <= 0.0f) {
                return;
            }
            int direction = draggableState.getDirection();
            if (direction == -1 || direction == 1 || direction == 2) {
                startSpringAnim(draggableState.getStartVelocity(), draggableState.getStiffness(), draggableState.getDampingRatio(), 5);
            }
            this.hasSpringAnimTriggered = true;
            return;
        }
        if (this.mDebugAffordanceLog) {
            printUpdateDraggableStateLog(draggableState, this.hasSpringAnimTriggered);
        }
        if (this.hasSpringAnimTriggered || draggableState.getProgress() <= 0.0f) {
            return;
        }
        int direction2 = draggableState.getDirection();
        if (direction2 != -1 && direction2 != 1) {
            if (direction2 != 2) {
                return;
            }
            updateDraggableProgress$default(this, draggableState.getProgress());
        } else {
            if (this.hasSpringAnimTriggered || draggableState.getProgress() <= 0.0f || draggableState.getProgress() > 1.0f) {
                return;
            }
            updateDraggableProgress$default(this, draggableState.getProgress());
        }
    }

    public final void updateKeyguardNotificationMinBottomPaddingForOverlay(boolean z) {
        boolean z2 = haveFp() && ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).getFpType() == 3;
        Context contextUpdateDisplayConfiguration$default = KeyguardUtils.Companion.updateDisplayConfiguration$default(KeyguardUtils.Companion, this.context, false, 6);
        if (contextUpdateDisplayConfiguration$default == null) {
            contextUpdateDisplayConfiguration$default = this.context;
        }
        float dimension = (z2 ? contextUpdateDisplayConfiguration$default.getResources().getDimension(R.dimen.base_ui_keyguard_affordance_vertical_margin_low_fp) : contextUpdateDisplayConfiguration$default.getResources().getDimension(R.dimen.base_ui_keyguard_affordance_vertical_margin_default)) + contextUpdateDisplayConfiguration$default.getResources().getDimension(R.dimen.base_ui_keyguard_affordance_height) + contextUpdateDisplayConfiguration$default.getResources().getDimension(R.dimen.base_ui_keyguard_notification_affordance_gap);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardStyleBaseUIController-->".concat("keyguardNotificationMinBottomPaddingForOverlay=" + dimension + ", forceUpdate=" + z));
        }
        if (dimension > 0.0f) {
            ((NotificationPanelViewControllerEx) this.notificationPanelViewControllerEx.get()).setKeyguardNotificationMinBottomPaddingForOverlay(dimension);
        } else if (z || ((NotificationPanelViewControllerEx) this.notificationPanelViewControllerEx.get()).getKeyguardNotificationMinBottomPaddingForOverlay() == 0.0f) {
            ((NotificationPanelViewControllerEx) this.notificationPanelViewControllerEx.get()).setKeyguardNotificationMinBottomPaddingForOverlay(this.context.getResources().getDimension(R.dimen.keyguard_notification_min_bottom_padding_overlay));
        }
    }

    public final void updateState(int i) {
        this.buttonStateFlow.setValue(Integer.valueOf(i));
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public final void startSpringAnim(float f, float f2, float f3, int i) {
        if (i == -1) {
            startSpringAnim(-1, -1, f, f2, f3);
            return;
        }
        if (i == 1) {
            startSpringAnim(1, 1, f, f2, f3);
            return;
        }
        if (i == 2) {
            startSpringAnim(1, -1, f, f2, f3);
            return;
        }
        if (i == 3) {
            startSpringAnim(-1, 1, f, f2, f3);
        } else if (i == 4) {
            startSpringAnim(1, -1, f, f2, f3);
        } else {
            if (i != 5) {
                return;
            }
            startSpringAnim(-1, 1, f, f2, f3);
        }
    }
}
