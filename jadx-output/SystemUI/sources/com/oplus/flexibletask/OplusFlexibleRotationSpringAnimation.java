package com.oplus.flexibletask;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.GraphicBuffer;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.Bundle;
import android.os.Debug;
import android.os.IBinder;
import android.os.SystemProperties;
import android.util.ArraySet;
import android.util.Log;
import android.util.RotationUtils;
import android.view.Surface;
import android.view.SurfaceControl;
import android.window.ScreenCaptureInternal;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.internal.policy.TransitionAnimation;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.android.systemui.qs.external.TileLifecycleManager$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.annotations.ShellAnimationThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.TransitionAnimationUtil;
import com.android.wm.shell.transition.Transitions;
import com.oplus.animation.FloatPropertyCompat;
import com.oplus.flexibletask.animation.MultiSpringAnimation;
import com.oplus.flexibletask.animation.OplusFlexibleTaskRotationController;
import com.oplus.flexibletask.animation.OplusSpringHolder;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.flexibletask.seekbar.FlexibleSeekBarManager;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexibletask.utils.LogUtils;
import com.oplus.launcher.graphic.GaussianBlur;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.OplusTransitionReflectionHelper;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OplusFlexibleRotationSpringAnimation {
    private static final int ANIMATION_LEVEL_MID = 2;
    private static final long ANIM_FINISH_TIME_OUT = 3000;
    private static final long CAPTURE_FOR_FLEXIBLE_ROTATION = -370;
    private static final float CORNERRADIUS_DEFAULT = 70.0f;
    private static final float DAMPING_RATIO_DEFAULT = 1.0f;
    private static final float DAMPING_RATIO_FOR_ROTATION = 0.87f;
    private static final int GAUSS_RADIUS = 200;
    private static final int LAYER_Z_STEP_FOR_ROTATION = 2;
    private static final float MIN_VISIBLE_CHANGE_FOR_ROTATION = 0.1f;
    private static final String OPLUS_ANIMATION_LEVEL_PROP = "persist.sys.oplus.anim_level";
    private static final float SPRING_ANIM_PARAMETER_DAMPING_PROP_ENHANCE = 1.1f;
    private static final float SPRING_ANIM_PARAMETER_DAMPING_PROP_MODERATE = 1.1f;
    private static final float SPRING_ANIM_PARAMETER_STIFFNESS_PROP_ENHANCE = 1.5f;
    private static final float SPRING_ANIM_PARAMETER_STIFFNESS_PROP_MODERATE = 1.2f;
    private static final float STIFFNESS_FOR_ROTATION_ALPHA = 200.0f;
    private static final float STIFFNESS_FOR_ROTATION_CORP = 180.0f;
    private static final float STIFFNESS_FOR_ROTATION_RADIUS = 400.0f;
    private static final float STIFFNESS_FOR_ROTATION_XY = 200.0f;
    private static final String TAG = "OplusFlexibleRotationSpringAnimation";
    private boolean hasForceCancelAnim;
    private volatile boolean isAnimReleaseing;
    private MultiSpringAnimation mAlphaAnimation;

    @ShellAnimationThread
    private SurfaceControl.Transaction mAlphaTransaction;
    private ShellExecutor mAnimExecutor;
    private int mAnimSpeed;
    private IBinder mBindTransition;
    private boolean mCanEndToMiniState;
    private AtomicBoolean mCanRemoveSnapshot;
    private final TransitionInfo.Change mChange;
    private float mChangeAlpha;
    private float mCornerRadius;
    private int mDeltaRotation;
    private final Rect mEndChangeBounds;
    private int mEndHeight;
    private int mEndRotation;
    private float mEndScale;
    private final Rect mEndVisibleBounds;
    private int mEndWidth;
    private volatile IFlexibleRotationFinishCallback mFlexibleRotationFinishCallback;
    private boolean mHasValidSnapshotLayer;
    private TransitionInfo mInfo;
    private boolean mInitialized;
    private volatile boolean mIsFinishingAnim;
    private volatile boolean mIsInValidAnim;
    private boolean mIsReverseRelativeInitAnim;
    private final ArraySet<SurfaceControl.Transaction> mLastUpdateFinishTList;
    private int mLayerZ;
    private ShellExecutor mMainExecutor;
    private MultiSpringAnimation mMultiSpringAnimation;
    private Runnable mOnRotationChangeAnimFinish;
    private Rect mOriginalBounds;
    private float mOriginalCornerRadius;
    private float mOriginalScale;
    private int mOriginalTaskState;
    private IFlexibleRotationAnimLifeCycle mRotationAnimLifeCycle;
    private SurfaceControl mRotationRootLeash;

    @ShellAnimationThread
    private SurfaceControl.Transaction mRotationTransition;
    private SurfaceControl mSnapshotLayer;
    private int mStartHeight;
    private int mStartRotation;
    private float mStartScale;
    private final Rect mStartVisibleBounds;
    private int mStartWidth;
    private final SurfaceControl mSurfaceControl;
    private int mTaskId;

    @ShellMainThread
    private Runnable mTimeOutRunnable;
    private volatile SurfaceControl.Transaction mTmpStartTransaction;
    private final TransactionPool mTransactionPool;
    private final Transitions mTransitions;
    private static final int S_ANIMATION_LEVEL = SystemProperties.getInt("persist.sys.oplus.anim_level", 0);
    private static final boolean IS_BLUR_SNAPSHOT_ENABLE = SystemProperties.getBoolean("persist.oplus.flexible.blur_snapshot_enable", false);
    private final Matrix mTmpRotationChangeMatrix = new Matrix();
    final float[] mTmpRotationChangeFloats = new float[9];
    private final Matrix mTmpMatrixForAnimEnd = new Matrix();
    private final float[] mTmpFloatsForAnimEnd = new float[9];
    private final float[] mTmpFloats = new float[9];

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation$6, reason: invalid class name */
    class AnonymousClass6 implements MultiSpringAnimation.OnMultiAnimationEndListener {
        final /* synthetic */ SurfaceControl.Transaction val$finishT;

        public AnonymousClass6(SurfaceControl.Transaction transaction) {
            this.val$finishT = transaction;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationEnd$0() {
            if (OplusFlexibleRotationSpringAnimation.this.mRotationAnimLifeCycle != null) {
                OplusFlexibleRotationSpringAnimation.this.mRotationAnimLifeCycle.onAnimVanish(OplusFlexibleRotationSpringAnimation.this);
            }
        }

        @Override // com.oplus.flexibletask.animation.MultiSpringAnimation.OnMultiAnimationEndListener
        public void onAnimationEnd(MultiSpringAnimation multiSpringAnimation, boolean z) {
            LogUtils.d(OplusFlexibleRotationSpringAnimation.TAG, "springAlphaAnimation end, animation=" + multiSpringAnimation + ", canceled=" + z + " ,mIsFinishingAnim=" + OplusFlexibleRotationSpringAnimation.this.mIsFinishingAnim);
            TransitionAnimationUtil.setAnimationThreadUx(false);
            try {
                try {
                    if (OplusFlexibleRotationSpringAnimation.this.mIsFinishingAnim) {
                        OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation = OplusFlexibleRotationSpringAnimation.this;
                        if (oplusFlexibleRotationSpringAnimation.isFlexibleSurfacesValid(oplusFlexibleRotationSpringAnimation.mSnapshotLayer)) {
                            if (OplusFlexibleRotationSpringAnimation.this.mChangeAlpha < 1.0f) {
                                OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation2 = OplusFlexibleRotationSpringAnimation.this;
                                if (oplusFlexibleRotationSpringAnimation2.isFlexibleSurfacesValid(oplusFlexibleRotationSpringAnimation2.mSurfaceControl)) {
                                    SurfaceControl.Transaction transaction = this.val$finishT;
                                    if (transaction != null) {
                                        transaction.setAlpha(OplusFlexibleRotationSpringAnimation.this.mSurfaceControl, OplusFlexibleRotationSpringAnimation.this.mChangeAlpha);
                                    }
                                    OplusFlexibleRotationSpringAnimation.this.mAlphaTransaction.setAlpha(OplusFlexibleRotationSpringAnimation.this.mSurfaceControl, OplusFlexibleRotationSpringAnimation.this.mChangeAlpha);
                                }
                            }
                            OplusFlexibleRotationSpringAnimation.this.mAlphaTransaction.remove(OplusFlexibleRotationSpringAnimation.this.mSnapshotLayer);
                            OplusFlexibleRotationSpringAnimation.this.mAlphaTransaction.apply();
                            OplusFlexibleRotationSpringAnimation.this.mAlphaAnimation = null;
                        }
                    }
                } catch (Exception e) {
                    LogUtils.e(OplusFlexibleRotationSpringAnimation.TAG, "Failed to remove snapshot layer: " + e);
                }
                OplusFlexibleRotationSpringAnimation.this.releaseAlphaTransaction();
                if (OplusFlexibleRotationSpringAnimation.this.mIsFinishingAnim) {
                    ShellExecutor shellExecutor = OplusFlexibleRotationSpringAnimation.this.mMainExecutor;
                    OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0 oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0 = new OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0(4);
                    oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    shellExecutor.execute(oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0);
                }
            } catch (Throwable th) {
                OplusFlexibleRotationSpringAnimation.this.releaseAlphaTransaction();
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IFlexibleRotationAnimLifeCycle {
        void onAnimVanish(OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    interface IFlexibleRotationFinishCallback {
        void onFinish(SurfaceControl.Transaction transaction);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class ReverseAnimationFinishCallback implements IFlexibleRotationFinishCallback {
        public ReverseAnimationFinishCallback() {
        }

        @Override // com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation.IFlexibleRotationFinishCallback
        public void onFinish(SurfaceControl.Transaction transaction) {
            LogUtils.d(OplusFlexibleRotationSpringAnimation.TAG, "ReverseAnimationFinishCallback onFinish this=" + OplusFlexibleRotationSpringAnimation.this);
            OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation = OplusFlexibleRotationSpringAnimation.this;
            if (oplusFlexibleRotationSpringAnimation.isFlexibleSurfacesValid(oplusFlexibleRotationSpringAnimation.mSnapshotLayer)) {
                OplusFlexibleRotationSpringAnimation.this.requireAlphaTransition();
                if (OplusFlexibleRotationSpringAnimation.this.mChangeAlpha < 1.0f) {
                    OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation2 = OplusFlexibleRotationSpringAnimation.this;
                    if (oplusFlexibleRotationSpringAnimation2.isFlexibleSurfacesValid(oplusFlexibleRotationSpringAnimation2.mSurfaceControl)) {
                        if (transaction != null) {
                            transaction.setAlpha(OplusFlexibleRotationSpringAnimation.this.mSurfaceControl, OplusFlexibleRotationSpringAnimation.this.mChangeAlpha);
                            try {
                                Iterator it = new ArraySet(OplusFlexibleRotationSpringAnimation.this.mLastUpdateFinishTList).iterator();
                                while (it.hasNext()) {
                                    SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) it.next();
                                    if (transaction2 != null && transaction2 != transaction && transaction2.mNativeObject != 0) {
                                        transaction2.setAlpha(OplusFlexibleRotationSpringAnimation.this.mSurfaceControl, OplusFlexibleRotationSpringAnimation.this.mChangeAlpha);
                                    }
                                }
                            } catch (Exception e) {
                                PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("traversal mLastUpdateFinishTList error, e=", OplusFlexibleRotationSpringAnimation.TAG, e);
                            }
                        }
                        OplusFlexibleRotationSpringAnimation.this.mAlphaTransaction.setAlpha(OplusFlexibleRotationSpringAnimation.this.mSurfaceControl, OplusFlexibleRotationSpringAnimation.this.mChangeAlpha);
                    }
                }
                OplusFlexibleRotationSpringAnimation.this.mAlphaTransaction.setAlpha(OplusFlexibleRotationSpringAnimation.this.mSnapshotLayer, 0.0f).apply();
                OplusFlexibleRotationSpringAnimation.this.releaseAlphaTransaction();
            }
        }
    }

    public OplusFlexibleRotationSpringAnimation(@NonNull TransactionPool transactionPool, TransitionInfo.Change change, SurfaceControl surfaceControl, TransitionInfo transitionInfo, @NonNull Transitions transitions, @NonNull Bundle bundle, int i, SurfaceControl.Transaction transaction) throws Throwable {
        SurfaceControl.Transaction transactionAcquire;
        HardwareBuffer hardwareBuffer;
        this.mInitialized = false;
        Rect rect = new Rect();
        this.mStartVisibleBounds = rect;
        Rect rect2 = new Rect();
        this.mEndVisibleBounds = rect2;
        Rect rect3 = new Rect();
        this.mEndChangeBounds = rect3;
        this.mLastUpdateFinishTList = new ArraySet<>();
        this.mTmpStartTransaction = null;
        this.mCanRemoveSnapshot = new AtomicBoolean(false);
        this.hasForceCancelAnim = false;
        this.isAnimReleaseing = false;
        this.mOriginalBounds = new Rect();
        this.mOriginalScale = 1.0f;
        this.mOriginalCornerRadius = 1.0f;
        this.mChangeAlpha = 1.0f;
        this.mOriginalTaskState = -1;
        this.mCanEndToMiniState = false;
        this.mLayerZ = Integer.MAX_VALUE;
        this.mTaskId = -1;
        this.mIsInValidAnim = false;
        this.mIsFinishingAnim = false;
        this.mOnRotationChangeAnimFinish = null;
        this.mAlphaTransaction = null;
        this.mIsReverseRelativeInitAnim = false;
        SurfaceControl leash = change.getLeash();
        this.mSurfaceControl = leash;
        this.mChange = change;
        this.mTransitions = transitions;
        this.mTransactionPool = transactionPool;
        this.mAnimSpeed = i;
        if (!isFlexibleSurfacesValid(leash) || !isFlexibleSurfacesValid(surfaceControl)) {
            LogUtils.w(TAG, "layer or rootLeash invalid, layer:" + leash + " rootLeash:" + surfaceControl);
            return;
        }
        Bundle bundle2 = bundle.getBundle(FlexibleTaskTransitionUtils.FLEXIBLE_TASK_TRANSITION_START_PARAMS);
        if (bundle2 == null) {
            LogUtils.w(TAG, " has no set start anim params." + bundle + " ,change:" + change);
            return;
        }
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        if (startAbsBounds == null || endAbsBounds == null) {
            LogUtils.w(TAG, " no valid start or end abs bounds, startAbsBounds:" + startAbsBounds + " ,endAbsBounds:" + endAbsBounds);
            return;
        }
        rect3.set(endAbsBounds);
        this.mStartWidth = startAbsBounds.width();
        this.mStartHeight = startAbsBounds.height();
        this.mEndWidth = endAbsBounds.width();
        this.mEndHeight = endAbsBounds.height();
        this.mStartRotation = change.getStartRotation();
        this.mEndRotation = change.getEndRotation();
        this.mInfo = transitionInfo;
        this.mMainExecutor = transitions.getMainExecutor();
        this.mAnimExecutor = transitions.getAnimExecutor();
        this.mStartScale = bundle2.getFloat(FlexibleTaskTransitionUtils.FLEXIBLE_TASK_TRANSITION_START_SCALE, 0.0f);
        float flexibleTaskScale = FlexibleTaskTransitionUtils.getFlexibleTaskScale(bundle);
        this.mEndScale = flexibleTaskScale;
        float f = this.mStartScale;
        if (f <= 0.0f || flexibleTaskScale <= 0.0f) {
            LogUtils.w(TAG, " no valid scale for animation, startScale:" + this.mStartScale + " ,endScale:" + this.mEndScale);
            return;
        }
        rect.set(getFlexibleTaskVisibleBounds(f, startAbsBounds));
        rect2.set(getFlexibleTaskVisibleBounds(this.mEndScale, endAbsBounds));
        if (rect.isEmpty() || rect2.isEmpty()) {
            LogUtils.w(TAG, " no valid visible bounds, startVisBounds:" + rect + " ,endVisBounds:" + rect2);
            return;
        }
        this.mCornerRadius = bundle2.getFloat(FlexibleTaskTransitionUtils.FLEXIBLE_TASK_TRANSITION_START_CORNERRADIUS, CORNERRADIUS_DEFAULT);
        this.mDeltaRotation = RotationUtils.deltaRotation(this.mEndRotation, this.mStartRotation);
        Rect flexibleTaskFixRotationParentBounds = FlexibleTaskTransitionUtils.getFlexibleTaskFixRotationParentBounds(bundle);
        if (flexibleTaskFixRotationParentBounds.isEmpty()) {
            LogUtils.w(TAG, " not valid parent:" + flexibleTaskFixRotationParentBounds);
            return;
        }
        int iIndexOf = this.mInfo.getChanges().indexOf(change);
        if (iIndexOf >= 0) {
            this.mLayerZ = Integer.MAX_VALUE - (iIndexOf * 2);
        }
        this.mCanEndToMiniState = FlexibleTaskTransitionUtils.isFlexibleFixRotationCanEndToMiniState(bundle);
        LogUtils.d(TAG, " before rotate startVisBounds:" + rect + " ,endVisBounds:" + rect2 + " ,startRotation:" + this.mStartRotation + " ,endRotation:" + this.mEndRotation + " ,mCanEndToMiniState=" + this.mCanEndToMiniState);
        RotationUtils.rotateBounds(rect2, flexibleTaskFixRotationParentBounds, this.mDeltaRotation);
        StringBuilder sb = new StringBuilder(" after rotate mDeltaRotation=");
        sb.append(this.mDeltaRotation);
        sb.append(", startVisBounds:");
        sb.append(rect);
        sb.append(" ,endVisBounds:");
        sb.append(rect2);
        LogUtils.d(TAG, sb.toString());
        SurfaceControl surfaceControl2 = (SurfaceControl) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, OplusAnimationController.METHOD_GET_ROOT_LEASH_PARENT, null, new Object[0]);
        this.mRotationRootLeash = surfaceControl2;
        if (surfaceControl2 == null) {
            LogUtils.w(TAG, " no valid parentRootLeash, check core.");
            this.mRotationRootLeash = surfaceControl;
        }
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo != null) {
            this.mTaskId = taskInfo.taskId;
            this.mChangeAlpha = FlexibleSeekBarManager.getInstance().getAlpha(taskInfo);
        }
        Bundle bundleOplusExtraBundle = FlexibleUtils.oplusExtraBundle(taskInfo);
        if (bundleOplusExtraBundle != null) {
            Rect flexibleTaskRealBounds = FlexibleUtils.getFlexibleTaskRealBounds(bundleOplusExtraBundle);
            if (flexibleTaskRealBounds != null) {
                this.mOriginalBounds.set(flexibleTaskRealBounds);
            }
            this.mOriginalScale = FlexibleUtils.getFlexibleTaskScale(bundleOplusExtraBundle);
            this.mOriginalCornerRadius = FlexibleUtils.getFlexibleTaskCornerRadius(bundleOplusExtraBundle);
            this.mOriginalTaskState = FlexibleUtils.getFlexibleTaskState(bundleOplusExtraBundle);
            LogUtils.d(TAG, "original bounds=" + this.mOriginalBounds + " ,scale=" + this.mOriginalScale + " ,state=" + this.mOriginalTaskState);
        }
        try {
            this.mTmpStartTransaction = transactionPool.acquire();
            if (change.getSnapshot() != null) {
                this.mSnapshotLayer = change.getSnapshot();
            } else {
                ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBufferCaptureLayers = ScreenCaptureInternal.captureLayers(new ScreenCaptureInternal.LayerCaptureArgs.Builder(leash).setSecureContentPolicy(1).setProtectedContentPolicy(1).setSourceCrop(new Rect(0, 0, startAbsBounds.width(), startAbsBounds.height())).setUid(CAPTURE_FOR_FLEXIBLE_ROTATION).build());
                if (screenshotHardwareBufferCaptureLayers == null) {
                    releaseTmpStartTransaction();
                    LogUtils.w(TAG, " Unable to take screenshot of display.");
                    return;
                }
                this.mSnapshotLayer = new SurfaceControl.Builder().setParent(leash).setBLASTLayer().setHidden(true).setSecure(screenshotHardwareBufferCaptureLayers.containsSecureLayers()).setOpaque(true).setCallsite("OplusFlexibleRotationAnimation").setName("FlexibleRotationLayer").build();
                try {
                    transactionAcquire = transactionPool.acquire();
                    try {
                        TransitionAnimation.configureScreenshotLayer(transactionAcquire, this.mSnapshotLayer, screenshotHardwareBufferCaptureLayers);
                        hardwareBuffer = screenshotHardwareBufferCaptureLayers.getHardwareBuffer();
                    } catch (Throwable th) {
                        th = th;
                        hardwareBuffer = null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    transactionAcquire = null;
                    hardwareBuffer = null;
                }
                try {
                    if (S_ANIMATION_LEVEL <= 2 && IS_BLUR_SNAPSHOT_ENABLE) {
                        try {
                            Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, screenshotHardwareBufferCaptureLayers.getColorSpace());
                            if (bitmapWrapHardwareBuffer != null) {
                                drawBlurSurface(bitmapWrapHardwareBuffer, transactionAcquire);
                                bitmapWrapHardwareBuffer.recycle();
                            }
                        } catch (Exception e) {
                            LogUtils.e(TAG, "Failed to create bitmap from hardware buffer: " + e.getMessage());
                        }
                    }
                    this.mTmpStartTransaction.show(this.mSnapshotLayer);
                    placementForSnapshotLayer(transactionAcquire);
                    transactionAcquire.apply();
                    if (hardwareBuffer != null) {
                        hardwareBuffer.close();
                    }
                    recycleTransaction(transactionAcquire);
                } catch (Throwable th3) {
                    th = th3;
                    if (hardwareBuffer != null) {
                        hardwareBuffer.close();
                    }
                    recycleTransaction(transactionAcquire);
                    throw th;
                }
            }
            prepareAnimLayer(this.mTmpStartTransaction, transaction);
            this.mInitialized = true;
        } catch (Surface.OutOfResourcesException e2) {
            this.mInitialized = false;
            releaseTmpStartTransaction();
            LogUtils.e(TAG, "Unable to allocate freeze surface" + e2.getMessage());
        }
    }

    private boolean canOperateAnim(IBinder iBinder) {
        IBinder iBinder2 = this.mBindTransition;
        return iBinder2 == null || iBinder2 == iBinder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkRemoveSnapshot(SurfaceControl.Transaction transaction) {
        MultiSpringAnimation multiSpringAnimation;
        SurfaceControl surfaceControl;
        LogUtils.d(TAG, "checkRemoveSnapshot canRemoveSnapshot:" + this.mCanRemoveSnapshot + ", snapshotLayer:" + this.mSnapshotLayer);
        if (!this.mCanRemoveSnapshot.get() || (multiSpringAnimation = this.mMultiSpringAnimation) == null || multiSpringAnimation.isRunning() || (surfaceControl = this.mSnapshotLayer) == null || !surfaceControl.isValid()) {
            return;
        }
        startSnapshotAlphaAnimation(transaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void computeRotateAnimationMatrix(Matrix matrix, float f, int i, int i2, float f2) {
        matrix.reset();
        matrix.postScale(f2, f2);
        matrix.postRotate(f);
        matrix.postTranslate(i, i2);
    }

    private void continueToAnimEndPosition(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mSurfaceControl;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            LogUtils.e(TAG, " continueToAnimEndPosition not valid task layer, callers=" + Debug.getCallers(10));
            return;
        }
        if (transaction == null || useHolderFinalValContinueAnimEnd(transaction)) {
            return;
        }
        LogUtils.w(TAG, " continueToAnimEndPosition may task position is wrong.");
        if (!this.mEndChangeBounds.isEmpty()) {
            transaction.setWindowCrop(this.mSurfaceControl, this.mEndChangeBounds.width(), this.mEndChangeBounds.height());
            SurfaceControl surfaceControl2 = this.mSurfaceControl;
            Rect rect = this.mEndChangeBounds;
            transaction.setPosition(surfaceControl2, rect.left, rect.top);
        }
        float f = this.mEndScale;
        if (f > 0.0f) {
            transaction.setMatrix(this.mSurfaceControl, f, 0.0f, 0.0f, f);
            return;
        }
        LogUtils.e(TAG, " continueToAnimEndPosition not valid endScale=" + this.mEndScale);
    }

    private void drawBlurSurface(Bitmap bitmap, SurfaceControl.Transaction transaction) {
        GraphicBuffer graphicBufferCreateFromHardwareBuffer;
        if (bitmap == null || !isFlexibleSurfacesValid(this.mSnapshotLayer)) {
            LogUtils.w(TAG, "drawBlurSurface fail snapshotBitmap=" + bitmap + ",isFlexibleSurfacesValid=" + isFlexibleSurfacesValid(this.mSnapshotLayer));
            return;
        }
        try {
            Picture picture = new Picture();
            Canvas canvasBeginRecording = picture.beginRecording(this.mStartWidth, this.mStartHeight);
            canvasBeginRecording.drawColor(OplusFlexibleTaskRotationController.getInstance().getBackgroundColor());
            HardwareBuffer hardwareBuffer = null;
            canvasBeginRecording.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            picture.endRecording();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(picture);
            if (bitmapCreateBitmap == null) {
                LogUtils.w(TAG, "drawBlurSurface fail contentWithBackground is null");
                return;
            }
            Bitmap bitmapGenerateGaussianBitmap = GaussianBlur.getInstance().generateGaussianBitmap(bitmapCreateBitmap, 200, 1.0f, true);
            bitmapCreateBitmap.recycle();
            if (bitmapGenerateGaussianBitmap == null) {
                LogUtils.w(TAG, "drawBlurSurface fail originalGaussBitmap is null");
                return;
            }
            Bitmap bitmapCopy = bitmapGenerateGaussianBitmap.copy(Bitmap.Config.HARDWARE, false);
            bitmapGenerateGaussianBitmap.recycle();
            if (bitmapCopy == null) {
                LogUtils.w(TAG, "drawBlurSurface fail gaussBitmap is null");
                return;
            }
            try {
                hardwareBuffer = bitmapCopy.getHardwareBuffer();
                if (hardwareBuffer != null && (graphicBufferCreateFromHardwareBuffer = GraphicBuffer.createFromHardwareBuffer(hardwareBuffer)) != null) {
                    transaction.setBuffer(this.mSnapshotLayer, graphicBufferCreateFromHardwareBuffer).setColorSpace(this.mSnapshotLayer, ColorSpace.get(ColorSpace.Named.SRGB));
                }
            } finally {
                if (hardwareBuffer != null) {
                    hardwareBuffer.close();
                }
                bitmapCopy.recycle();
            }
        } catch (Exception e) {
            LogUtils.e(TAG, "drawBlurSurface error" + e);
        }
    }

    private Rect getFlexibleTaskVisibleBounds(float f, Rect rect) {
        Rect rect2 = new Rect(rect);
        scaleBoundsWithFixLeftTop(f, rect2);
        return rect2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFlexibleSurfacesValid(SurfaceControl surfaceControl) {
        return surfaceControl != null && surfaceControl.isValid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$cancelAndEndAnimationImmediate$7() {
        this.mOnRotationChangeAnimFinish.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$cancelAndEndAnimationImmediate$8() {
        this.mOnRotationChangeAnimFinish.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseAnimation$10() {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        try {
            MultiSpringAnimation multiSpringAnimation = this.mAlphaAnimation;
            boolean z = true;
            if (multiSpringAnimation != null && multiSpringAnimation.isRunning()) {
                this.mIsFinishingAnim = true;
                LogUtils.d(TAG, "releaseAnimation need end alpha.");
                this.mAlphaAnimation.skipToEnd();
                z = false;
            } else if (isFlexibleSurfacesValid(this.mSnapshotLayer)) {
                transaction.setAlpha(this.mSnapshotLayer, 0.0f);
                transaction.remove(this.mSnapshotLayer);
            }
            if (isFlexibleSurfacesValid(this.mSurfaceControl)) {
                float f = this.mChangeAlpha;
                if (f < 1.0f) {
                    transaction.setAlpha(this.mSurfaceControl, f);
                }
                this.mSurfaceControl.release();
            }
            if (isFlexibleSurfacesValid(this.mRotationRootLeash)) {
                this.mRotationRootLeash.release();
            }
            transaction.apply();
            transaction.close();
            if (z) {
                ShellExecutor shellExecutor = this.mMainExecutor;
                OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0 oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0 = new OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0(3);
                oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.execute(oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0);
            }
        } catch (Throwable th) {
            try {
                transaction.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseAnimation$9() {
        IFlexibleRotationAnimLifeCycle iFlexibleRotationAnimLifeCycle = this.mRotationAnimLifeCycle;
        if (iFlexibleRotationAnimLifeCycle != null) {
            iFlexibleRotationAnimLifeCycle.onAnimVanish(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFlexibleRotationMultiSpringAnimation$0(SurfaceAnimValueHolder surfaceAnimValueHolder, SurfaceAnimValueHolder.SurfaceProperty surfaceProperty) {
        this.mMultiSpringAnimation.addSpringHolder(new OplusSpringHolder(surfaceAnimValueHolder, surfaceProperty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFlexibleRotationMultiSpringAnimation$1(Runnable runnable) {
        LogUtils.d(TAG, "finishAnim this=" + this);
        if (this.mIsInValidAnim) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFlexibleRotationMultiSpringAnimation$2(Runnable runnable) {
        TransitionAnimationUtil.setAnimationThreadUx(false);
        releaseRotationTransaction();
        ShellExecutor shellExecutor = this.mMainExecutor;
        OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3 oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3 = new OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3(1);
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3.f$0 = this;
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3.f$1 = runnable;
        VarHandle.storeStoreFence();
        shellExecutor.execute(oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startOrReverseAnimInner$5(boolean z, OplusSpringHolder oplusSpringHolder) {
        FloatPropertyCompat property = oplusSpringHolder.getProperty();
        if (property instanceof SurfaceAnimValueHolder.SurfaceProperty) {
            oplusSpringHolder.animateToFinalPosition(z ? ((SurfaceAnimValueHolder.SurfaceProperty) property).getStartVal() : ((SurfaceAnimValueHolder.SurfaceProperty) property).getFinalVal());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startOrReverseAnimInner$6(SurfaceControl.Transaction transaction, boolean z, ArrayList arrayList) {
        TransitionAnimationUtil.setAnimationThreadUx(true);
        requireRotationTransition();
        prepareAnimLayer(this.mRotationTransition, transaction);
        if (z && isFlexibleSurfacesValid(this.mSnapshotLayer) && isFlexibleSurfacesValid(this.mSurfaceControl)) {
            this.mRotationTransition.setRelativeLayer(this.mSnapshotLayer, this.mSurfaceControl, Integer.MAX_VALUE);
        }
        this.mRotationTransition.apply();
        OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda5 oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda5 = new OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda5();
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda5.f$0 = z;
        VarHandle.storeStoreFence();
        arrayList.forEach(oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda5);
        if (!z) {
            this.mFlexibleRotationFinishCallback = null;
        } else if (this.mFlexibleRotationFinishCallback == null) {
            this.mFlexibleRotationFinishCallback = new ReverseAnimationFinishCallback();
        }
        LogUtils.d(TAG, "startOrReverseAnimationIfNeed not running, reStart.");
        this.mMultiSpringAnimation.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSnapshotAlphaAnimationInner$4(SurfaceAnimValueHolder surfaceAnimValueHolder, SurfaceAnimValueHolder.SurfaceProperty surfaceProperty) {
        this.mAlphaAnimation.addSpringHolder(new OplusSpringHolder(surfaceAnimValueHolder, surfaceProperty));
    }

    private void placementForSnapshotLayer(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl;
        if (transaction == null || transaction.mNativeObject == 0 || (surfaceControl = this.mSnapshotLayer) == null || !surfaceControl.isValid()) {
            return;
        }
        SurfaceControl surfaceControl2 = this.mSnapshotLayer;
        Rect rect = this.mStartVisibleBounds;
        SurfaceControl.Transaction position = transaction.setPosition(surfaceControl2, rect.left, rect.top);
        SurfaceControl surfaceControl3 = this.mSnapshotLayer;
        float f = this.mStartScale;
        position.setMatrix(surfaceControl3, f, 0.0f, 0.0f, f).setWindowCrop(this.mSnapshotLayer, this.mStartWidth, this.mStartHeight).setCornerRadius(this.mSnapshotLayer, this.mCornerRadius).setLayer(this.mSnapshotLayer, Integer.MAX_VALUE);
    }

    private void prepareAnimLayer(SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (!isFlexibleSurfacesValid(this.mSurfaceControl) || !isFlexibleSurfacesValid(this.mRotationRootLeash)) {
            LogUtils.d(TAG, "prepareAnimLayer not valid leash taskLayer=" + this.mSurfaceControl + " ,rootLeash=" + this.mRotationRootLeash);
            return;
        }
        transaction.reparent(this.mSurfaceControl, this.mRotationRootLeash);
        transaction.setLayer(this.mSurfaceControl, this.mLayerZ - 1);
        boolean zIsFlexibleSurfacesValid = isFlexibleSurfacesValid(this.mSnapshotLayer);
        this.mHasValidSnapshotLayer = zIsFlexibleSurfacesValid;
        if (zIsFlexibleSurfacesValid) {
            transaction.setAlpha(this.mSnapshotLayer, this.mChangeAlpha).reparent(this.mSnapshotLayer, this.mRotationRootLeash).setLayer(this.mSurfaceControl, this.mLayerZ - 1).show(this.mSnapshotLayer);
        }
        if (this.mChangeAlpha < 1.0f) {
            transaction.setAlpha(this.mSurfaceControl, 0.0f);
            if (transaction2 != null) {
                transaction2.setAlpha(this.mSurfaceControl, 0.0f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recycleTransaction(SurfaceControl.Transaction transaction) {
        if (transaction != null) {
            try {
                if (transaction.mNativeObject != 0) {
                    transaction.clear();
                    this.mTransactionPool.release(transaction);
                }
            } catch (Exception e) {
                LogUtils.w(TAG, "recycleTransaction transaction=" + transaction + " ,error:" + e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ShellAnimationThread
    public void releaseAlphaTransaction() {
        SurfaceControl.Transaction transaction = this.mAlphaTransaction;
        this.mAlphaTransaction = null;
        recycleTransaction(transaction);
    }

    private void releaseAnimInner(IBinder iBinder) {
        skipToEndFirstStageAnim(iBinder);
        notifyAnimInValid(iBinder, true);
        unBindTransition(iBinder);
    }

    private void releaseAnimation() {
        unScheduleFinishAnimTimeOut();
        if (this.isAnimReleaseing) {
            return;
        }
        releaseTmpStartTransaction();
        this.isAnimReleaseing = true;
        this.mLastUpdateFinishTList.clear();
        ShellExecutor shellExecutor = this.mAnimExecutor;
        OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0 oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0 = new OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0(0);
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0);
    }

    @ShellAnimationThread
    private void releaseRotationTransaction() {
        SurfaceControl.Transaction transaction = this.mRotationTransition;
        this.mRotationTransition = null;
        recycleTransaction(transaction);
    }

    @ShellMainThread
    private void releaseTmpStartTransaction() {
        SurfaceControl.Transaction transaction = this.mTmpStartTransaction;
        this.mTmpStartTransaction = null;
        recycleTransaction(transaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ShellAnimationThread
    public void requireAlphaTransition() {
        SurfaceControl.Transaction transaction = this.mAlphaTransaction;
        if (transaction == null || transaction.mNativeObject == 0) {
            this.mAlphaTransaction = this.mTransactionPool.acquire();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ShellAnimationThread
    public void requireRotationTransition() {
        SurfaceControl.Transaction transaction = this.mRotationTransition;
        if (transaction == null || transaction.mNativeObject == 0) {
            this.mRotationTransition = this.mTransactionPool.acquire();
        }
    }

    private void restoreOriginalTaskPosition(SurfaceControl.Transaction transaction) {
        if (!isFlexibleSurfacesValid(this.mSurfaceControl)) {
            LogUtils.e(TAG, "restoreOriginalTaskPosition not valid task layer, callers=" + Debug.getCallers(10));
            return;
        }
        if (transaction == null) {
            return;
        }
        Rect rect = this.mOriginalBounds;
        if (rect != null && !rect.isEmpty()) {
            transaction.setWindowCrop(this.mSurfaceControl, this.mOriginalBounds.width(), this.mOriginalBounds.height());
            SurfaceControl surfaceControl = this.mSurfaceControl;
            Rect rect2 = this.mOriginalBounds;
            transaction.setPosition(surfaceControl, rect2.left, rect2.top);
        }
        float f = this.mOriginalScale;
        if (f > 0.0f) {
            transaction.setMatrix(this.mSurfaceControl, f, 0.0f, 0.0f, f);
            return;
        }
        LogUtils.e(TAG, " restoreOriginalTaskPosition not valid originalScale=" + this.mOriginalScale);
    }

    private void scaleBoundsWithFixLeftTop(float f, Rect rect) {
        int i = rect.left;
        int i2 = rect.top;
        rect.scale(f);
        rect.offsetTo(i, i2);
    }

    @ShellMainThread
    private void scheduleFinishAnimTimeOut() {
        if (this.mTimeOutRunnable == null) {
            this.mTimeOutRunnable = new Runnable() { // from class: com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation.7
                @Override // java.lang.Runnable
                public void run() {
                    LogUtils.i(OplusFlexibleRotationSpringAnimation.TAG, "time out finish for=" + OplusFlexibleRotationSpringAnimation.this);
                    if (OplusFlexibleRotationSpringAnimation.this.mIsFinishingAnim) {
                        return;
                    }
                    SurfaceControl.Transaction transactionAcquire = OplusFlexibleRotationSpringAnimation.this.mTransactionPool.acquire();
                    try {
                        int rotation = OplusFlexibleRotationSpringAnimation.this.mTransitions.getContext().getDisplay().getRotation();
                        LogUtils.w(OplusFlexibleRotationSpringAnimation.TAG, "time out current rotation=" + rotation);
                        int i = OplusFlexibleRotationSpringAnimation.this.mStartRotation;
                        OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation = OplusFlexibleRotationSpringAnimation.this;
                        if (rotation == i) {
                            oplusFlexibleRotationSpringAnimation.mIsReverseRelativeInitAnim = true;
                        } else if (rotation == oplusFlexibleRotationSpringAnimation.mEndRotation) {
                            OplusFlexibleRotationSpringAnimation.this.mIsReverseRelativeInitAnim = false;
                        } else {
                            LogUtils.w(OplusFlexibleRotationSpringAnimation.TAG, "time out current unknown rotation");
                        }
                        OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation2 = OplusFlexibleRotationSpringAnimation.this;
                        oplusFlexibleRotationSpringAnimation2.updateFlexibleTaskRotationInfo(transactionAcquire, oplusFlexibleRotationSpringAnimation2.mIsReverseRelativeInitAnim, null);
                        transactionAcquire.apply();
                        OplusFlexibleRotationSpringAnimation.this.recycleTransaction(transactionAcquire);
                        OplusFlexibleRotationSpringAnimation.this.finishAnimation(null, null, 3);
                    } catch (Throwable th) {
                        OplusFlexibleRotationSpringAnimation.this.recycleTransaction(transactionAcquire);
                        throw th;
                    }
                }
            };
        } else {
            unScheduleFinishAnimTimeOut();
        }
        this.mMainExecutor.executeDelayed(this.mTimeOutRunnable, ANIM_FINISH_TIME_OUT);
    }

    private void setCanRemoveSnapshot(boolean z, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        SurfaceControl surfaceControl;
        if (!this.mInitialized) {
            LogUtils.w(TAG, "setCanRemoveSnapshot: not initialized");
            return;
        }
        this.mCanRemoveSnapshot.getAndSet(z);
        if (transaction != null && (surfaceControl = this.mSurfaceControl) != null && surfaceControl.isValid()) {
            SurfaceControl surfaceControl2 = this.mSurfaceControl;
            float f = this.mEndScale;
            transaction.setMatrix(surfaceControl2, f, 0.0f, 0.0f, f);
            if (this.mChangeAlpha < 1.0f && isFlexibleSurfacesValid(this.mSnapshotLayer)) {
                transaction.setAlpha(this.mSurfaceControl, 0.0f);
                if (transaction2 != null) {
                    transaction2.setAlpha(this.mSurfaceControl, 0.0f);
                }
            }
            setSnapshotChangeBounds(transaction);
        }
        checkRemoveSnapshot(transaction2);
    }

    private void setMultiSpringHolder(SurfaceAnimValueHolder surfaceAnimValueHolder, float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i = this.mDeltaRotation;
        if (i == 1) {
            Rect rect = this.mEndVisibleBounds;
            float f7 = rect.left;
            float f8 = rect.bottom;
            f2 = this.mEndWidth;
            f3 = this.mEndHeight;
            f4 = -90.0f;
            f5 = f8;
            f6 = f7;
        } else if (i != 2) {
            Rect rect2 = this.mEndVisibleBounds;
            if (i != 3) {
                f6 = rect2.left;
                f5 = rect2.top;
                f2 = this.mStartWidth;
                f3 = this.mStartHeight;
                f4 = 0.0f;
            } else {
                f6 = rect2.right;
                f5 = rect2.top;
                f2 = this.mEndWidth;
                f3 = this.mEndHeight;
                f4 = 90.0f;
            }
        } else {
            Rect rect3 = this.mEndVisibleBounds;
            float f9 = rect3.right;
            float f10 = rect3.bottom;
            f2 = this.mEndWidth;
            f3 = this.mEndHeight;
            f5 = f10;
            f6 = f9;
            f4 = 180.0f;
        }
        if (f2 == 0.0f || f3 == 0.0f) {
            LogUtils.w(TAG, "setMultiSpringHolder, endWidth or endHeight is 0");
            return;
        }
        float f11 = this.mAnimSpeed == 0 ? SPRING_ANIM_PARAMETER_STIFFNESS_PROP_ENHANCE : SPRING_ANIM_PARAMETER_STIFFNESS_PROP_MODERATE;
        float f12 = 200.0f * f11;
        float f13 = STIFFNESS_FOR_ROTATION_CORP * f11;
        float f14 = f11 * STIFFNESS_FOR_ROTATION_RADIUS;
        StringBuilder sb = new StringBuilder("mAnimSpeed=");
        IconProvider$$ExternalSyntheticOutline0.m(0.957f, this.mAnimSpeed, ", dampingRatioForRotation=", ", stiffnessForRotationXY=", sb);
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, f12, ", stiffnessForRotationCorp=", f13, ", stiffnessForRotationRadius=");
        sb.append(f14);
        LogUtils.d(TAG, sb.toString());
        surfaceAnimValueHolder.setX(this.mStartVisibleBounds.left, f6).setXSpringForce(0.957f, f12, 0.0f).setXMinimumVisibleChange(0.1f);
        surfaceAnimValueHolder.setY(this.mStartVisibleBounds.top, f5).setYSpringForce(0.957f, f12, 0.0f).setYMinimumVisibleChange(0.1f);
        surfaceAnimValueHolder.setCrop(this.mStartWidth, f2).setCropSpringForce(0.957f, f13, 0.0f, 0.1f);
        surfaceAnimValueHolder.setCropH(this.mStartHeight, f3).setCropHSpringForce(0.957f, f13, 0.0f, 0.1f);
        surfaceAnimValueHolder.setScale(this.mStartScale, this.mEndScale).setScaleSpringForce(0.957f, f13, 0.0f).setScaleMinimumVisibleChange(0.002f);
        surfaceAnimValueHolder.setRotation(0.0f, f4).setRotationSpringForce(0.957f, f12, 0.0f).setRotationMinimumVisibleChange(0.1f);
        surfaceAnimValueHolder.setCornerRadius(f, this.mCornerRadius).setCornerRadiusSpringForce(1.0f, f14, 0.0f).setCornerRadiusMinimumVisibleChange(0.002f);
        surfaceAnimValueHolder.initialize();
    }

    private void setSnapshotChangeBounds(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl;
        float f;
        int iHeight;
        int iWidth;
        if (transaction == null || (surfaceControl = this.mSnapshotLayer) == null || !surfaceControl.isValid()) {
            LogUtils.w(TAG, "setSnapshotChangeBounds fail, snapshotLayer is invalid");
            return;
        }
        LogUtils.d(TAG, "setSnapshotChangeBounds this=" + this);
        if (this.isAnimReleaseing) {
            return;
        }
        Rect rect = new Rect();
        if (this.mIsReverseRelativeInitAnim) {
            rect.set(this.mOriginalBounds);
            iHeight = rect.width();
            iWidth = rect.height();
            f = this.mOriginalScale;
        } else {
            int iHeight2 = this.mStartVisibleBounds.height();
            int iWidth2 = this.mStartVisibleBounds.width();
            int iHeight3 = this.mEndVisibleBounds.height();
            int iWidth3 = this.mEndVisibleBounds.width();
            if (iHeight2 == 0 || iWidth2 == 0) {
                LogUtils.w(TAG, "setSnapshotChangeBounds fail, startVisBounds has 0");
                return;
            }
            rect.set(this.mEndChangeBounds);
            float f2 = iWidth2;
            float f3 = iHeight2;
            float f4 = (f2 * 1.0f) / f3;
            float f5 = iHeight3;
            float f6 = iWidth3;
            float f7 = (1.0f * f5) / f6;
            float f8 = this.mStartScale;
            f = f4 > f7 ? (f6 * f8) / f3 : (f5 * f8) / f2;
            if (f == 0.0f) {
                LogUtils.w(TAG, "setSnapshotChangeBounds fail, endSnapshotScale is 0");
                return;
            } else {
                iHeight = (int) (this.mEndVisibleBounds.height() / f);
                iWidth = (int) (this.mEndVisibleBounds.width() / f);
            }
        }
        float f9 = f;
        transaction.setPosition(this.mSnapshotLayer, rect.left, rect.top).setMatrix(this.mSnapshotLayer, f9, 0.0f, 0.0f, f9).setWindowCrop(this.mSnapshotLayer, iHeight, iWidth).setCornerRadius(this.mSnapshotLayer, this.mCornerRadius).setAlpha(this.mSnapshotLayer, this.mChangeAlpha);
    }

    private void startFlexibleRotationMultiSpringAnimation(Runnable runnable, SurfaceControl.Transaction transaction, final SurfaceControl.Transaction transaction2) {
        int iWidth = this.mStartVisibleBounds.width();
        int iHeight = this.mStartVisibleBounds.height();
        int iWidth2 = this.mEndVisibleBounds.width();
        int iHeight2 = this.mEndVisibleBounds.height();
        if (iWidth == 0 || iHeight == 0 || iWidth2 == 0 || iHeight2 == 0) {
            LogUtils.w(TAG, "startFlexibleRotationMultiSpringAnimation error, startVisBounds or endVisBounds is 0");
            return;
        }
        float f = (iWidth * 1.0f) / iHeight;
        int i = 0;
        final boolean z = f > (((float) iHeight2) * 1.0f) / ((float) iWidth2);
        if (this.mHasValidSnapshotLayer) {
            placementForSnapshotLayer(transaction);
            transaction.hide(this.mSurfaceControl).show(this.mSnapshotLayer).setLayer(this.mSurfaceControl, this.mLayerZ - 1);
        } else {
            LogUtils.d(TAG, "screenshotLayer error while screenshotLayer = " + this.mSnapshotLayer);
        }
        this.mMultiSpringAnimation = new MultiSpringAnimation();
        final SurfaceAnimValueHolder surfaceAnimValueHolder = new SurfaceAnimValueHolder();
        setMultiSpringHolder(surfaceAnimValueHolder, this.mCornerRadius);
        if (surfaceAnimValueHolder.getPropertys() == null || surfaceAnimValueHolder.getPropertys().isEmpty()) {
            LogUtils.w(TAG, "startFlexibleRotationMultiSpringAnimation error, holder.getPropertys() is empty");
            return;
        }
        HashSet<SurfaceAnimValueHolder.SurfaceProperty> propertys = surfaceAnimValueHolder.getPropertys();
        OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda2 oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda2 = new OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda2(i);
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda2.f$0 = this;
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda2.f$1 = surfaceAnimValueHolder;
        VarHandle.storeStoreFence();
        propertys.forEach(oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda2);
        this.mMultiSpringAnimation.addUpdateListener(new MultiSpringAnimation.OnMultiAnimationUpdateListener() { // from class: com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation.1
            /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
            @Override // com.oplus.flexibletask.animation.MultiSpringAnimation.OnMultiAnimationUpdateListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onAnimationUpdate(com.oplus.flexibletask.animation.MultiSpringAnimation r13) {
                /*
                    Method dump skipped, instructions count: 400
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation.AnonymousClass1.onAnimationUpdate(com.oplus.flexibletask.animation.MultiSpringAnimation):void");
            }
        });
        final OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3 oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3 = new OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3(i);
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3.f$0 = this;
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3.f$1 = runnable;
        VarHandle.storeStoreFence();
        this.mMultiSpringAnimation.addStartListener(new MultiSpringAnimation.OnMultiAnimationStartListener() { // from class: com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation.2
            @Override // com.oplus.flexibletask.animation.MultiSpringAnimation.OnMultiAnimationStartListener
            public void onAnimationStart(MultiSpringAnimation multiSpringAnimation) {
                LogUtils.d(OplusFlexibleRotationSpringAnimation.TAG, "mMultiSpringAnimation start, animation: " + multiSpringAnimation);
                TransitionAnimationUtil.setAnimationThreadUx(true);
                OplusFlexibleRotationSpringAnimation.this.requireRotationTransition();
            }
        });
        this.mMultiSpringAnimation.addEndListener(new MultiSpringAnimation.OnMultiAnimationEndListener() { // from class: com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation.3
            @Override // com.oplus.flexibletask.animation.MultiSpringAnimation.OnMultiAnimationEndListener
            public void onAnimationEnd(MultiSpringAnimation multiSpringAnimation, boolean z2) {
                LogUtils.d(OplusFlexibleRotationSpringAnimation.TAG, "mMultiSpringAnimation end, animation: " + multiSpringAnimation + ", canceled=" + z2);
                IFlexibleRotationFinishCallback iFlexibleRotationFinishCallback = OplusFlexibleRotationSpringAnimation.this.mFlexibleRotationFinishCallback;
                OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation = OplusFlexibleRotationSpringAnimation.this;
                if (iFlexibleRotationFinishCallback != null) {
                    oplusFlexibleRotationSpringAnimation.mFlexibleRotationFinishCallback.onFinish(transaction2);
                } else {
                    oplusFlexibleRotationSpringAnimation.checkRemoveSnapshot(transaction2);
                }
                oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3.run();
            }
        });
        this.mOnRotationChangeAnimFinish = runnable;
    }

    @ShellAnimationThread
    private void startOrReverseAnimInner(SurfaceControl.Transaction transaction, boolean z, boolean z2, ArrayList<OplusSpringHolder> arrayList, SurfaceControl.Transaction transaction2) {
        ShellExecutor shellExecutor = this.mAnimExecutor;
        OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda10 oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda10 = new OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda10();
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda10.f$0 = this;
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda10.f$1 = transaction2;
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda10.f$2 = z2;
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda10.f$3 = arrayList;
        VarHandle.storeStoreFence();
        shellExecutor.execute(oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda10);
    }

    private void startSnapshotAlphaAnimation(SurfaceControl.Transaction transaction) {
        ShellExecutor shellExecutor = this.mAnimExecutor;
        OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3 oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3 = new OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3(2);
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3.f$0 = this;
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3.f$1 = transaction;
        VarHandle.storeStoreFence();
        shellExecutor.execute(oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ShellAnimationThread
    /* renamed from: startSnapshotAlphaAnimationInner, reason: merged with bridge method [inline-methods] */
    public void lambda$startSnapshotAlphaAnimation$3(SurfaceControl.Transaction transaction) {
        MultiSpringAnimation multiSpringAnimation = this.mAlphaAnimation;
        if (multiSpringAnimation != null) {
            ArrayList<OplusSpringHolder> oplusSpringHolders = multiSpringAnimation.getOplusSpringHolders();
            if (oplusSpringHolders.isEmpty()) {
                return;
            }
            Object target = oplusSpringHolders.get(0).getTarget();
            if (target instanceof SurfaceAnimValueHolder) {
                ((SurfaceAnimValueHolder) target).initialize();
                requireAlphaTransition();
                this.mAlphaAnimation.start();
                return;
            }
            return;
        }
        this.mAlphaAnimation = new MultiSpringAnimation();
        requireAlphaTransition();
        final SurfaceAnimValueHolder surfaceAnimValueHolder = new SurfaceAnimValueHolder();
        surfaceAnimValueHolder.setAlpha(this.mChangeAlpha, 0.0f).setAlphaSpringForce(1.0f, 200.0f, 0.0f).setAlphaMinimumVisibleChange(0.00390625f);
        surfaceAnimValueHolder.initialize();
        HashSet<SurfaceAnimValueHolder.SurfaceProperty> propertys = surfaceAnimValueHolder.getPropertys();
        OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda2 oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda2 = new OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda2(1);
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda2.f$0 = this;
        oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda2.f$1 = surfaceAnimValueHolder;
        VarHandle.storeStoreFence();
        propertys.forEach(oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda2);
        this.mAlphaAnimation.addUpdateListener(new MultiSpringAnimation.OnMultiAnimationUpdateListener() { // from class: com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation.4
            @Override // com.oplus.flexibletask.animation.MultiSpringAnimation.OnMultiAnimationUpdateListener
            public void onAnimationUpdate(MultiSpringAnimation multiSpringAnimation2) {
                OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation = OplusFlexibleRotationSpringAnimation.this;
                if (!oplusFlexibleRotationSpringAnimation.isFlexibleSurfacesValid(oplusFlexibleRotationSpringAnimation.mSnapshotLayer) && OplusFlexibleRotationSpringAnimation.this.mAlphaAnimation.isRunning()) {
                    OplusFlexibleRotationSpringAnimation.this.mAlphaAnimation.cancel();
                    LogUtils.d(OplusFlexibleRotationSpringAnimation.TAG, "startSnapshotAlphaAnimation onAnimationUpdate invalid layer.");
                    return;
                }
                OplusFlexibleRotationSpringAnimation.this.requireAlphaTransition();
                float alpha = surfaceAnimValueHolder.getAlpha();
                OplusFlexibleRotationSpringAnimation.this.mAlphaTransaction.setAlpha(OplusFlexibleRotationSpringAnimation.this.mSnapshotLayer, alpha);
                if (OplusFlexibleRotationSpringAnimation.this.mChangeAlpha < 1.0f && alpha < 1.0f) {
                    OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation2 = OplusFlexibleRotationSpringAnimation.this;
                    if (oplusFlexibleRotationSpringAnimation2.isFlexibleSurfacesValid(oplusFlexibleRotationSpringAnimation2.mSurfaceControl)) {
                        float f = 1.0f - alpha;
                        OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation3 = OplusFlexibleRotationSpringAnimation.this;
                        OplusFlexibleRotationSpringAnimation.this.mAlphaTransaction.setAlpha(OplusFlexibleRotationSpringAnimation.this.mSurfaceControl, Math.max(0.0f, Math.min(1.0f, f > 0.00390625f ? (oplusFlexibleRotationSpringAnimation3.mChangeAlpha - alpha) / f : oplusFlexibleRotationSpringAnimation3.mChangeAlpha)));
                    }
                }
                OplusFlexibleRotationSpringAnimation.this.mAlphaTransaction.apply();
            }
        });
        this.mAlphaAnimation.addStartListener(new MultiSpringAnimation.OnMultiAnimationStartListener() { // from class: com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation.5
            @Override // com.oplus.flexibletask.animation.MultiSpringAnimation.OnMultiAnimationStartListener
            public void onAnimationStart(MultiSpringAnimation multiSpringAnimation2) {
                LogUtils.d(OplusFlexibleRotationSpringAnimation.TAG, "springAlphaAnimation start, animation: " + multiSpringAnimation2);
                OplusFlexibleRotationSpringAnimation.this.requireAlphaTransition();
                TransitionAnimationUtil.setAnimationThreadUx(true);
                OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation = OplusFlexibleRotationSpringAnimation.this;
                if (oplusFlexibleRotationSpringAnimation.isFlexibleSurfacesValid(oplusFlexibleRotationSpringAnimation.mSnapshotLayer)) {
                    OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation2 = OplusFlexibleRotationSpringAnimation.this;
                    if (oplusFlexibleRotationSpringAnimation2.isFlexibleSurfacesValid(oplusFlexibleRotationSpringAnimation2.mSurfaceControl)) {
                        OplusFlexibleRotationSpringAnimation.this.mAlphaTransaction.setRelativeLayer(OplusFlexibleRotationSpringAnimation.this.mSnapshotLayer, OplusFlexibleRotationSpringAnimation.this.mSurfaceControl, Integer.MAX_VALUE);
                    }
                }
            }
        });
        this.mAlphaAnimation.addEndListener(new AnonymousClass6(transaction));
        this.mAlphaAnimation.start();
    }

    private WindowContainerTransaction switchToMiniStateIfNeed(WindowContainerTransaction windowContainerTransaction) {
        TransitionInfo.Change change;
        if (!this.mCanEndToMiniState || (change = this.mChange) == null || change.getTaskInfo() == null) {
            LogUtils.e(TAG, "switchToMiniStateIfNeed not valid change=" + this.mChange + " ,mCanEndToMiniState=" + this.mCanEndToMiniState);
            return windowContainerTransaction;
        }
        if (this.mOriginalTaskState != 2) {
            if (windowContainerTransaction == null) {
                windowContainerTransaction = new WindowContainerTransaction();
            }
            Bundle bundle = new Bundle();
            bundle.putBinder(OplusFlexibleTaskRotationController.KEY_FLEXIBLE_ROTATION_FINISH_SWITCH_MINI_STATE_TOKEN, this.mChange.getTaskInfo().token.asBinder());
            OplusTransitionReflectionHelper.methodInvokeOnExt(windowContainerTransaction, OplusFlexibleTaskRotationController.METHOD_WCT_ADD_EXTRA_BUNDLE, new Class[]{Bundle.class}, bundle);
        }
        return windowContainerTransaction;
    }

    @ShellMainThread
    private void unScheduleFinishAnimTimeOut() {
        Runnable runnable = this.mTimeOutRunnable;
        if (runnable != null && this.mMainExecutor.hasCallback(runnable)) {
            this.mMainExecutor.removeCallbacks(this.mTimeOutRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ShellMainThread
    public void updateFlexibleTaskRotationInfo(SurfaceControl.Transaction transaction, boolean z, ArraySet<SurfaceControl.Transaction> arraySet) {
        StringBuilder sb = new StringBuilder("updateFlexibleTaskRotationInfo finishT=");
        sb.append(transaction != null ? Long.valueOf(transaction.getId()) : null);
        sb.append(" ,mergeFinishTList=");
        sb.append(arraySet);
        sb.append(" ,isReverse=");
        sb.append(z);
        sb.append(" ,caller=");
        sb.append(Debug.getCaller());
        LogUtils.d(TAG, sb.toString());
        if (!isFlexibleSurfacesValid(this.mSurfaceControl)) {
            Log.e(TAG, "updateFlexibleTaskRotationInfo not valid layer=" + this.mSurfaceControl);
            return;
        }
        if (transaction != null) {
            this.mLastUpdateFinishTList.add(transaction);
        }
        if (arraySet != null) {
            this.mLastUpdateFinishTList.addAll((ArraySet<? extends SurfaceControl.Transaction>) arraySet);
        }
        if (z) {
            restoreOriginalTaskPosition(transaction);
            if (arraySet != null) {
                Iterator<SurfaceControl.Transaction> it = arraySet.iterator();
                while (it.hasNext()) {
                    restoreOriginalTaskPosition(it.next());
                }
                return;
            }
            return;
        }
        continueToAnimEndPosition(transaction);
        if (arraySet != null) {
            Iterator<SurfaceControl.Transaction> it2 = arraySet.iterator();
            while (it2.hasNext()) {
                continueToAnimEndPosition(it2.next());
            }
        }
    }

    private boolean useHolderFinalValContinueAnimEnd(SurfaceControl.Transaction transaction) {
        ArrayList<OplusSpringHolder> oplusSpringHolders;
        OplusSpringHolder oplusSpringHolder;
        MultiSpringAnimation multiSpringAnimation = this.mMultiSpringAnimation;
        if (multiSpringAnimation == null || (oplusSpringHolders = multiSpringAnimation.getOplusSpringHolders()) == null || oplusSpringHolders.isEmpty() || (oplusSpringHolder = oplusSpringHolders.get(0)) == null) {
            return false;
        }
        this.mTmpMatrixForAnimEnd.reset();
        Object target = oplusSpringHolder.getTarget();
        if (target instanceof SurfaceAnimValueHolder) {
            SurfaceAnimValueHolder surfaceAnimValueHolder = (SurfaceAnimValueHolder) target;
            int finalX = (int) surfaceAnimValueHolder.getFinalX();
            int finalY = (int) surfaceAnimValueHolder.getFinalY();
            float finalScale = surfaceAnimValueHolder.getFinalScale();
            float finalRotation = surfaceAnimValueHolder.getFinalRotation();
            int finalCrop = (int) surfaceAnimValueHolder.getFinalCrop();
            int finalCropH = (int) surfaceAnimValueHolder.getFinalCropH();
            float finalCornerRadius = surfaceAnimValueHolder.getFinalCornerRadius();
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m(" useHolderFinalValContinueAnimEnd finalX=", finalX, finalY, " ,finalY=", " ,finalScale=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, finalScale, " ,finalRotation=", finalRotation, " ,finalCrop=");
            RectList$$ExternalSyntheticOutline0.m(finalCrop, finalCropH, " ,finalCropH=", " ,finalCornerRadius=", sbM);
            sbM.append(finalCornerRadius);
            LogUtils.d(TAG, sbM.toString());
            computeRotateAnimationMatrix(this.mTmpMatrixForAnimEnd, finalRotation, finalX, finalY, finalScale);
            this.mTmpMatrixForAnimEnd.getValues(this.mTmpFloatsForAnimEnd);
            transaction.setMatrix(this.mSurfaceControl, this.mTmpMatrixForAnimEnd, this.mTmpFloats).setWindowCrop(this.mSurfaceControl, finalCrop, finalCropH).setCornerRadius(this.mSurfaceControl, finalCornerRadius);
            if (this.mChangeAlpha >= 1.0f || !isFlexibleSurfacesValid(this.mSnapshotLayer)) {
                return true;
            }
            transaction.setAlpha(this.mSurfaceControl, 0.0f);
            return true;
        }
        return false;
    }

    @ShellMainThread
    public void bindTransition(IBinder iBinder) {
        this.mBindTransition = iBinder;
        StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinder, " bindTransition transition=", " ,callers=");
        sbM.append(Debug.getCallers(10));
        LogUtils.d(TAG, sbM.toString());
    }

    @ShellMainThread
    public boolean binderDied(IBinder iBinder) {
        if (!hasBindTransition(iBinder)) {
            return false;
        }
        releaseAnimInner(iBinder);
        return true;
    }

    @ShellMainThread
    public boolean buildAnimation(@NonNull Runnable runnable, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (!this.mInitialized) {
            LogUtils.w(TAG, " buildAnimation not init.");
            return false;
        }
        if (this.mSnapshotLayer == null) {
            LogUtils.w(TAG, " buildAnimation no snapshot layer.");
        }
        if (this.mTmpStartTransaction != null && this.mTmpStartTransaction.mNativeObject != 0) {
            startFlexibleRotationMultiSpringAnimation(runnable, this.mTmpStartTransaction, transaction2);
            return true;
        }
        LogUtils.w(TAG, "buildAnimation not valid transaction=" + this.mTmpStartTransaction);
        return false;
    }

    @ShellMainThread
    public void buildTransitionFinish(SurfaceControl.Transaction transaction, ArraySet<SurfaceControl.Transaction> arraySet) {
        if (!this.mInitialized || this.isAnimReleaseing || this.mIsInValidAnim) {
            LogUtils.w(TAG, "buildTransitionFinish not valid anim=" + this);
        } else {
            if ((transaction == null || this.mLastUpdateFinishTList.contains(transaction)) && (arraySet == null || this.mLastUpdateFinishTList.containsAll(arraySet))) {
                return;
            }
            LogUtils.d(TAG, "buildTransitionFinish has newMergeFinishList need update task final position if need.");
            updateFlexibleTaskRotationInfo(transaction, this.mIsReverseRelativeInitAnim, arraySet);
        }
    }

    public void cancelAndEndAnimationImmediate(String str, @NonNull SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        LogUtils.d(TAG, "cancelAndEndAnimationImmediate this=" + this + " ,reason=" + str);
        unScheduleFinishAnimTimeOut();
        int i = 1;
        this.hasForceCancelAnim = true;
        this.mIsFinishingAnim = true;
        if (transaction2 != null && transaction2.mNativeObject != 0 && isFlexibleSurfacesValid(this.mSurfaceControl) && isFlexibleSurfacesValid(this.mRotationRootLeash) && str.equals(OplusFlexibleTaskRotationController.REASON_HANDLE_MERGE_RECENTS_FOR_FLEXIBLE)) {
            transaction2.reparent(this.mSurfaceControl, this.mRotationRootLeash);
        }
        restoreOriginalTaskPosition(transaction);
        MultiSpringAnimation multiSpringAnimation = this.mMultiSpringAnimation;
        boolean z = multiSpringAnimation != null && multiSpringAnimation.isRunning();
        if (z) {
            this.mMultiSpringAnimation.skipToEnd();
        } else if (this.mOnRotationChangeAnimFinish != null) {
            boolean zEquals = OplusFlexibleTaskRotationController.REASON_CANCEL_FIX_ROTATION.equals(str);
            ShellExecutor shellExecutor = this.mMainExecutor;
            if (zEquals) {
                OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0 oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0 = new OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0(i);
                oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.executeDelayed(oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0, 0L);
            } else {
                OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0 oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda02 = new OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0(2);
                oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.execute(oplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda02);
            }
        } else {
            LogUtils.e(TAG, "cancelAndEndAnimationImmediate not valid finishCallback, need check!");
        }
        if (transaction != null && this.mChangeAlpha < 1.0f && isFlexibleSurfacesValid(this.mSurfaceControl)) {
            transaction.setAlpha(this.mSurfaceControl, this.mChangeAlpha);
        }
        IBinder iBinder = this.mBindTransition;
        if (z) {
            releaseAnimation();
        } else {
            notifyAnimInValid(iBinder, true);
        }
        unBindTransition(iBinder);
    }

    @ShellMainThread
    public void finishAnimation(SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, int i) {
        unScheduleFinishAnimTimeOut();
        this.mIsFinishingAnim = true;
        LogUtils.i(TAG, "finishAnimation displayChangeT:" + transaction + " ,reason:" + i);
        setCanRemoveSnapshot(true, transaction, transaction2);
    }

    public void forceEndAndReleaseAnim() {
        LogUtils.d(TAG, "forceEndAndReleaseAnim this=" + this);
        releaseAnimInner(this.mBindTransition);
    }

    public TransitionInfo.Change getChange() {
        return this.mChange;
    }

    public TransitionInfo getInfo() {
        return this.mInfo;
    }

    public int getTaskId() {
        return this.mTaskId;
    }

    @ShellMainThread
    public boolean hasBindTransition(IBinder iBinder) {
        IBinder iBinder2;
        return (iBinder == null || (iBinder2 = this.mBindTransition) == null || iBinder != iBinder2) ? false : true;
    }

    public boolean hasSnapshotLayer() {
        return isFlexibleSurfacesValid(this.mSnapshotLayer);
    }

    public void hideSnapshotAndReleaseAnim(SurfaceControl.Transaction transaction) {
        if (transaction == null) {
            return;
        }
        if (isFlexibleSurfacesValid(this.mSnapshotLayer)) {
            transaction.setAlpha(this.mSnapshotLayer, 0.0f);
        }
        releaseAnimInner(this.mBindTransition);
    }

    public boolean inValidAnimationAndReleaseIfNeed() {
        SurfaceControl surfaceControl;
        SurfaceControl surfaceControl2;
        LogUtils.d(TAG, "inValidAnimationAndReleaseIfNeed isInValidAnim=" + this.mIsInValidAnim + " ,snapshotLayer=" + this.mSnapshotLayer + " ,taskLayer=" + this.mSurfaceControl + " ,mIsFinishingAnim=" + this.mIsFinishingAnim);
        boolean z = this.mIsFinishingAnim || this.mIsInValidAnim || (surfaceControl = this.mSnapshotLayer) == null || !surfaceControl.isValid() || (surfaceControl2 = this.mSurfaceControl) == null || !surfaceControl2.isValid();
        if (z) {
            releaseAnimation();
        }
        return z;
    }

    public boolean isFinishingAnim() {
        return this.mIsFinishingAnim;
    }

    public boolean isFirstStageChangeAnimRunning() {
        MultiSpringAnimation multiSpringAnimation = this.mMultiSpringAnimation;
        return multiSpringAnimation != null && multiSpringAnimation.isRunning();
    }

    public void notifyAnimInValid(IBinder iBinder, boolean z) {
        LogUtils.d(TAG, "notifyAnimInValid has rebind transition=" + this.mBindTransition + " ,finishTransition=" + iBinder + " ,callers=" + Debug.getCallers(10));
        IBinder iBinder2 = this.mBindTransition;
        if (iBinder2 == null || iBinder == iBinder2) {
            this.mIsInValidAnim = true;
            LogUtils.d(TAG, "notifyAnimInValid=" + this);
            if (z) {
                releaseAnimation();
            }
        }
    }

    @ShellMainThread
    public boolean onHostTransitionFinish(IBinder iBinder) {
        LogUtils.i(TAG, "onHostTransitionFinish transition=" + iBinder + " ,this=" + this);
        IBinder iBinder2 = this.mBindTransition;
        if (iBinder2 != null && iBinder2 != iBinder) {
            return false;
        }
        if (!this.mIsReverseRelativeInitAnim) {
            scheduleFinishAnimTimeOut();
            return false;
        }
        this.mIsFinishingAnim = true;
        releaseAnimation();
        return true;
    }

    @ShellMainThread
    public WindowContainerTransaction onTransitionBeforeFinishCallback(IBinder iBinder, WindowContainerTransaction windowContainerTransaction, boolean z, SurfaceControl.Transaction transaction) {
        LogUtils.d(TAG, "onTransitionBeforeFinishCallback transition=" + iBinder + " ,finishWct=" + windowContainerTransaction + " ,toHome=" + z + " ,finishT=" + transaction + " ,mOriginalTaskState=" + this.mOriginalTaskState + " ,this=" + this);
        if (!this.hasForceCancelAnim) {
            return z ? switchToMiniStateIfNeed(windowContainerTransaction) : windowContainerTransaction;
        }
        LogUtils.d(TAG, "onRecentsInFlexibleRotationAnimationFinishing has force cancel anim." + this.mChange);
        return windowContainerTransaction;
    }

    public void registerAnimLifeCycle(IFlexibleRotationAnimLifeCycle iFlexibleRotationAnimLifeCycle) {
        if (iFlexibleRotationAnimLifeCycle != null) {
            this.mRotationAnimLifeCycle = iFlexibleRotationAnimLifeCycle;
        }
    }

    public void skipToEndFirstStageAnim(IBinder iBinder) {
        if (canOperateAnim(iBinder)) {
            MultiSpringAnimation multiSpringAnimation = this.mMultiSpringAnimation;
            if (multiSpringAnimation == null || !multiSpringAnimation.isRunning()) {
                return;
            }
            this.mMultiSpringAnimation.skipToEnd();
            return;
        }
        LogUtils.d(TAG, " skipToEndFirstStageAnim transition=" + iBinder + " ,this=" + this);
    }

    @ShellMainThread
    public boolean startOrReverseAnimationIfNeed(int i, SurfaceControl.Transaction transaction, boolean z, @NonNull SurfaceControl.Transaction transaction2, @Nullable ArraySet<SurfaceControl.Transaction> arraySet) {
        MultiSpringAnimation multiSpringAnimation = this.mMultiSpringAnimation;
        if (multiSpringAnimation == null) {
            LogUtils.e(TAG, "startOrReverseAnimationIfNeed can not reverseAnimation, need check has init.");
            return false;
        }
        ArrayList<OplusSpringHolder> oplusSpringHolders = multiSpringAnimation.getOplusSpringHolders();
        if (oplusSpringHolders == null || oplusSpringHolders.isEmpty()) {
            LogUtils.e(TAG, " can not reverseAnimation, need check holders.");
            return false;
        }
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "startOrReverseAnimationIfNeed animToR=", " ,SR=");
        sbM.append(this.mStartRotation);
        sbM.append(" ,ER=");
        sbM.append(this.mEndRotation);
        sbM.append(" ,this=");
        sbM.append(this);
        LogUtils.d(TAG, sbM.toString());
        if (i == this.mEndRotation) {
            this.mIsReverseRelativeInitAnim = false;
        } else {
            if (i != this.mStartRotation) {
                StringBuilder sbM2 = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "startOrReverseAnimationIfNeed not valid rotation for reverse=", " ,startR=");
                sbM2.append(this.mStartRotation);
                sbM2.append(" ,endR=");
                sbM2.append(this.mEndRotation);
                LogUtils.e(TAG, sbM2.toString());
                return false;
            }
            this.mIsReverseRelativeInitAnim = true;
        }
        unScheduleFinishAnimTimeOut();
        if (transaction != null && transaction.mNativeObject != 0) {
            if (this.mTmpStartTransaction != null && this.mTmpStartTransaction.mNativeObject != 0) {
                transaction.merge(this.mTmpStartTransaction);
                releaseTmpStartTransaction();
            }
            if (z) {
                transaction.apply();
            }
        }
        updateFlexibleTaskRotationInfo(transaction2, this.mIsReverseRelativeInitAnim, arraySet);
        startOrReverseAnimInner(transaction, z, this.mIsReverseRelativeInitAnim, oplusSpringHolders, transaction2);
        return true;
    }

    public String toString() {
        return "RotationAnim{taskId=" + this.mTaskId + " ,bindTransition=" + this.mBindTransition + " ,isReverse=" + this.mIsReverseRelativeInitAnim + " ,isInValidAnim=" + this.mIsInValidAnim + " ,isFinishingAnim=" + this.mIsFinishingAnim + " ,@" + Integer.toHexString(hashCode()) + '}';
    }

    @ShellMainThread
    public void unBindTransition(IBinder iBinder) {
        if (iBinder == null || iBinder != this.mBindTransition) {
            return;
        }
        this.mBindTransition = null;
    }

    public void unRegisterAnimLifeCycle() {
        this.mRotationAnimLifeCycle = null;
    }
}
