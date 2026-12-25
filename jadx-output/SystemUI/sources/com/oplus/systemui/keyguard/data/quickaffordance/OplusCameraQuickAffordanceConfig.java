package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.camera.CameraGestureHelper;
import com.android.systemui.camera.CameraIntents;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.OplusPreviewInflater;
import com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusCameraQuickAffordanceConfig implements KeyguardQuickAffordanceConfig {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusCameraQuickAffordanceConfig";
    private final Lazy cameraGestureHelper;
    private final Context context;
    private final Lazy keyguardInteractor;
    private final Flow lockScreenState;
    public final boolean mShowCameraAffordance;
    private final Lazy oplusKeyguardBottomAreaControllerLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusCameraQuickAffordanceConfig(Context context, Lazy lazy, Lazy lazy2, Lazy lazy3) {
        this.context = context;
        this.cameraGestureHelper = lazy;
        this.keyguardInteractor = lazy2;
        this.oplusKeyguardBottomAreaControllerLazy = lazy3;
        this.lockScreenState = FlowKt.combine(FlowConflatedKt.conflatedCallbackFlow(new OplusCameraQuickAffordanceConfig$childrenModeFlow$1(2, null)), ((OplusKeyguardBottomAreaController) lazy3.get()).updateQuickAffordanceFlow(), ((OplusKeyguardBottomAreaController) lazy3.get()).updateCameraFlow(), new OplusCameraQuickAffordanceConfig$lockScreenState$1(this, null));
        this.mShowCameraAffordance = context.getResources().getBoolean(R.bool.config_keyguardShowCameraAffordance);
    }

    public static final boolean access$isCameraButtonCanShow(OplusCameraQuickAffordanceConfig oplusCameraQuickAffordanceConfig) {
        if (!oplusCameraQuickAffordanceConfig.mShowCameraAffordance || !((CameraGestureHelper) oplusCameraQuickAffordanceConfig.cameraGestureHelper.get()).canCameraGestureBeLaunched(1)) {
            return false;
        }
        if (!KeyguardCustomizeManager.Companion.getInstance().needDisableCamera()) {
            return true;
        }
        KgdLogUtil.i(TAG, "needDisableCamera true");
        return false;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return "camera";
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ boolean getOnTriggeredWithKeyguardExit() {
        return super.getOnTriggeredWithKeyguardExit();
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return R.drawable.affordance_camera_new;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ Object getPickerScreenState(Continuation continuation) {
        return super.getPickerScreenState(continuation);
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public View getPreview(Context context) {
        return OplusPreviewInflater.Companion.getInstance(context).inflateCameraPreview();
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        CameraGestureHelper cameraGestureHelper = (CameraGestureHelper) this.cameraGestureHelper.get();
        ((KeyguardInteractor) this.keyguardInteractor.get()).onCameraLaunchDetected(3, CameraIntents.Companion.isSecureCameraIntent(cameraGestureHelper.getStartCameraIntent()));
        cameraGestureHelper.launchCamera(3);
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return this.context.getString(R.string.accessibility_camera_button);
    }
}
