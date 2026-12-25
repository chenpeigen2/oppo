package com.android.wm.shell.pip2.phone;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.DismissViewUtils;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.shared.bubbles.DismissCircleView;
import com.android.wm.shell.shared.bubbles.DismissView;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipDismissTargetHandler implements ViewTreeObserver.OnPreDrawListener, PipDisplayLayoutState.DisplayIdListener {
    private static final float MAGNETIC_FIELD_RADIUS_MULTIPLIER = 1.25f;
    private static final int WINDOW_TYPE = 2024;
    private Context mContext;
    private int mDismissAreaHeight;
    private boolean mEnableDismissDragToEdge;
    private boolean mHasDismissTargetSurface;
    private float mMagneticFieldRadiusPercent = 1.0f;
    private MagnetizedObject.MagneticTarget mMagneticTarget;
    private MagnetizedObject<Rect> mMagnetizedPip;
    private final ShellExecutor mMainExecutor;
    private final PipMotionHelper mMotionHelper;
    private final PipUiEventLogger mPipUiEventLogger;
    private int mTargetSize;
    private DismissCircleView mTargetView;
    private DismissView mTargetViewContainer;
    private SurfaceControl mTaskLeash;
    private WindowInsets mWindowInsets;
    private WindowManager mWindowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.pip2.phone.PipDismissTargetHandler$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements MagnetizedObject.MagnetListener {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReleasedInTarget$0() {
            PipDismissTargetHandler.this.mMotionHelper.notifyDismissalPending();
            PipDismissTargetHandler.this.mMotionHelper.animateDismiss();
            PipDismissTargetHandler.this.hideDismissTargetMaybe();
            PipDismissTargetHandler.this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_DRAG_TO_REMOVE);
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onReleasedInTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject<?> magnetizedObject) {
            if (PipDismissTargetHandler.this.mEnableDismissDragToEdge) {
                ShellExecutor shellExecutor = PipDismissTargetHandler.this.mMainExecutor;
                PipDismissTargetHandler$1$$ExternalSyntheticLambda0 pipDismissTargetHandler$1$$ExternalSyntheticLambda0 = new PipDismissTargetHandler$1$$ExternalSyntheticLambda0();
                pipDismissTargetHandler$1$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.executeDelayed(pipDismissTargetHandler$1$$ExternalSyntheticLambda0, 0L);
            }
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onStuckToTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject<?> magnetizedObject) {
            if (PipDismissTargetHandler.this.mEnableDismissDragToEdge) {
                PipDismissTargetHandler.this.showDismissTargetMaybe();
            }
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onUnstuckFromTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject<?> magnetizedObject, float f, float f2, boolean z) {
            PipDismissTargetHandler pipDismissTargetHandler = PipDismissTargetHandler.this;
            if (!z) {
                pipDismissTargetHandler.mMotionHelper.setSpringingToTouch(true);
            } else {
                pipDismissTargetHandler.mMotionHelper.flingToSnapTarget(f, f2, null);
                PipDismissTargetHandler.this.hideDismissTargetMaybe();
            }
        }
    }

    public PipDismissTargetHandler(Context context, PipUiEventLogger pipUiEventLogger, PipMotionHelper pipMotionHelper, PipDisplayLayoutState pipDisplayLayoutState, ShellExecutor shellExecutor) {
        this.mContext = context;
        this.mPipUiEventLogger = pipUiEventLogger;
        this.mMotionHelper = pipMotionHelper;
        this.mMainExecutor = shellExecutor;
        this.mWindowManager = (WindowManager) context.getSystemService(WindowManager.class);
        pipDisplayLayoutState.addDisplayIdListener(this);
    }

    private WindowManager.LayoutParams getDismissTargetLayoutParams() {
        Point point = new Point();
        this.mWindowManager.getDefaultDisplay().getRealSize(point);
        int iMin = Math.min(point.y, this.mDismissAreaHeight);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, iMin, 0, point.y - iMin, WINDOW_TYPE, 280, -3);
        layoutParams.setTitle("pip-dismiss-overlay");
        layoutParams.privateFlags |= 16;
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setFitInsetsTypes(0);
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ WindowInsets lambda$init$0(View view, WindowInsets windowInsets) {
        if (!windowInsets.equals(this.mWindowInsets)) {
            this.mWindowInsets = windowInsets;
            updateMagneticTargetSize();
        }
        return windowInsets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$init$1(MagnetizedObject.MagneticTarget magneticTarget, Float f, Float f2, Boolean bool, Function0 function0) {
        if (this.mEnableDismissDragToEdge) {
            this.mMotionHelper.animateIntoDismissTarget(magneticTarget, f.floatValue(), f2.floatValue(), bool.booleanValue(), function0);
        }
        return Unit.INSTANCE;
    }

    private void maybeCleanUpDismissTarget() {
        if (this.mTargetViewContainer != null) {
            cleanUpDismissTarget();
        }
    }

    private void updateDismissTargetLayer() {
        if (!this.mHasDismissTargetSurface || this.mTaskLeash == null) {
            return;
        }
        SurfaceControl surfaceControl = this.mTargetViewContainer.getViewRootImpl().getSurfaceControl();
        if (surfaceControl.isValid()) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.setRelativeLayer(surfaceControl, this.mTaskLeash, -1);
            transaction.apply();
        }
    }

    public void cleanUpDismissTarget() {
        if (this.mTargetViewContainer.getParent() != null) {
            this.mWindowManager.removeViewImmediate(this.mTargetViewContainer);
        }
    }

    public void createOrUpdateDismissTarget() {
        if (this.mTargetViewContainer.getParent() != null) {
            this.mWindowManager.updateViewLayout(this.mTargetViewContainer, getDismissTargetLayoutParams());
            return;
        }
        this.mTargetViewContainer.cancelAnimators();
        this.mTargetViewContainer.setVisibility(4);
        this.mTargetViewContainer.getViewTreeObserver().removeOnPreDrawListener(this);
        this.mHasDismissTargetSurface = false;
        this.mWindowManager.addView(this.mTargetViewContainer, getDismissTargetLayoutParams());
    }

    public void hideDismissTargetMaybe() {
        if (this.mEnableDismissDragToEdge) {
            this.mTargetViewContainer.hide();
        }
    }

    public void init() {
        maybeCleanUpDismissTarget();
        Resources resources = this.mContext.getResources();
        this.mEnableDismissDragToEdge = resources.getBoolean(R.bool.config_pipEnableDismissDragToEdge);
        this.mDismissAreaHeight = resources.getDimensionPixelSize(R.dimen.floating_dismiss_gradient_height);
        DismissView dismissView = new DismissView(this.mContext);
        this.mTargetViewContainer = dismissView;
        DismissViewUtils.setup(dismissView);
        this.mTargetView = this.mTargetViewContainer.getCircle();
        DismissView dismissView2 = this.mTargetViewContainer;
        PipDismissTargetHandler$$ExternalSyntheticLambda0 pipDismissTargetHandler$$ExternalSyntheticLambda0 = new PipDismissTargetHandler$$ExternalSyntheticLambda0();
        pipDismissTargetHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        dismissView2.setOnApplyWindowInsetsListener(pipDismissTargetHandler$$ExternalSyntheticLambda0);
        MagnetizedObject<Rect> magnetizedPip = this.mMotionHelper.getMagnetizedPip();
        this.mMagnetizedPip = magnetizedPip;
        magnetizedPip.clearAllTargets();
        this.mMagneticTarget = this.mMagnetizedPip.addTarget(this.mTargetView, 0);
        updateMagneticTargetSize();
        MagnetizedObject<Rect> magnetizedObject = this.mMagnetizedPip;
        PipDismissTargetHandler$$ExternalSyntheticLambda1 pipDismissTargetHandler$$ExternalSyntheticLambda1 = new PipDismissTargetHandler$$ExternalSyntheticLambda1();
        pipDismissTargetHandler$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        magnetizedObject.setAnimateStuckToTarget(pipDismissTargetHandler$$ExternalSyntheticLambda1);
        this.mMagnetizedPip.setMagnetListener(new AnonymousClass1());
    }

    public boolean maybeConsumeMotionEvent(MotionEvent motionEvent) {
        return this.mMagnetizedPip.maybeConsumeMotionEvent(motionEvent);
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public void onDisplayIdChanged(Context context) {
        maybeCleanUpDismissTarget();
        this.mContext = context;
        this.mWindowManager = (WindowManager) context.getSystemService(WindowManager.class);
        init();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.mTargetViewContainer.getViewTreeObserver().removeOnPreDrawListener(this);
        this.mHasDismissTargetSurface = true;
        updateDismissTargetLayer();
        return true;
    }

    public void setMagneticFieldRadiusPercent(float f) {
        this.mMagneticFieldRadiusPercent = f;
        this.mMagneticTarget.setMagneticFieldRadiusPx((int) (f * this.mTargetSize * MAGNETIC_FIELD_RADIUS_MULTIPLIER));
    }

    public void setTaskLeash(SurfaceControl surfaceControl) {
        this.mTaskLeash = surfaceControl;
    }

    public void showDismissTargetMaybe() {
        Resources resources = this.mContext.getResources();
        if (PipBoundsAlgorithm.isMobileScreenSharePip()) {
            this.mEnableDismissDragToEdge = resources.getBoolean(R.bool.config_pipDisableDismissDragToEdge);
        } else {
            this.mEnableDismissDragToEdge = resources.getBoolean(R.bool.config_pipEnableDismissDragToEdge);
        }
        if (this.mEnableDismissDragToEdge) {
            this.mMagneticTarget.updateLocationOnScreen();
            createOrUpdateDismissTarget();
            if (this.mTargetViewContainer.getVisibility() != 0) {
                this.mTargetViewContainer.getViewTreeObserver().addOnPreDrawListener(this);
            }
            this.mTargetViewContainer.show();
        }
    }

    public void updateMagneticTargetSize() {
        if (this.mTargetView == null) {
            return;
        }
        DismissView dismissView = this.mTargetViewContainer;
        if (dismissView != null) {
            dismissView.updateResources();
        }
        Resources resources = this.mContext.getResources();
        this.mTargetSize = resources.getDimensionPixelSize(R.dimen.dismiss_circle_size);
        this.mDismissAreaHeight = resources.getDimensionPixelSize(R.dimen.floating_dismiss_gradient_height);
        setMagneticFieldRadiusPercent(this.mMagneticFieldRadiusPercent);
    }
}
