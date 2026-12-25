package com.oplus.zoom.draganimation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.GraphicBuffer;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.Slog;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.SurfaceSession;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.oplus.splitscreen.DividerUtils;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager;
import com.oplus.zoom.zoomstate.ZoomStateManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusDragZoomPhoneAnimationManager extends OplusDragZoomBaseAnimationManager {
    private static final float CHANGE_REGION_RATIO_PHONE = 0.065f;
    private static final String TAG = "OplusDragZoomPhoneAnimationManager";
    private final float HORIZONTAL_SHIFT_RATIO;
    private final float SPLIT_LEASH_CORNER;
    private final float TIPS_HORIZONTAL_XRatio;
    private final float TIPS_HORIZONTAL_YRatio;
    private final float TIPS_RATIO;
    private final float TIPS_SPLITMODE_SCALE;
    private final float TIPS_VERTICAL_BOTTOM_YRATIO;
    private final float TIPS_VERTICAL_YRATIO;
    private final float VERTICAL_SHIFT_BOTTOM_RATIO;
    private final float VERTICAL_SHIFT_RATIO;
    private int mHorizontalShift;
    private int mVerticalShift;
    private int mVerticalShiftBootom;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class OplusDragZoomPhoneAnimationStateRecorder extends OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder {
        private OplusPhoneDragZoomAnimationOperation mAnimationOperation;
        private int mBottomPosition;
        private Rect mCurrentSplitCrop;
        private Rect mFullBottomCrop;
        private Rect mFullTopCrop;
        private Rect mInitialSplitCrop;
        private SurfaceControl mRootSplitSurface;
        private float mSplitCornerRadius;
        private float mSplitDimAlpha;
        private Point mSplitLeashPosition;
        private int mTopPosition;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class OplusPhoneDragZoomAnimationOperation extends OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder.OplusDragZoomAnimationOperation {
            public OplusPhoneDragZoomAnimationOperation(OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder oplusDragZoomAnimationStateRecorder) {
                super(oplusDragZoomAnimationStateRecorder);
            }

            public void prepareNextAnimation(final float f, final float f2, final float f3, final float f4, final float f5, final float f6, final float f7, final float f8, final float f9, final Point point, final Point point2, final float f10, final float f11, final float f12, final float f13, final float f14, final float f15, final float f16, final Point point3, final Point point4, final float f17, final float f18, int i, final int i2) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f18);
                this.mNextTransferAnimation = valueAnimatorOfFloat;
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.zoom.draganimation.OplusDragZoomPhoneAnimationManager.OplusDragZoomPhoneAnimationStateRecorder.OplusPhoneDragZoomAnimationOperation.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() / f18;
                        if (f3 != 0.0f) {
                            float f19 = f;
                            float f20 = f2;
                            float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f19, f20, fFloatValue, f20);
                            OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder = OplusDragZoomPhoneAnimationStateRecorder.this;
                            oplusDragZoomPhoneAnimationStateRecorder.mCurrentZoomDimAlpha = fM;
                            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setAlpha(oplusDragZoomPhoneAnimationStateRecorder.mZoomDimSurface, fM);
                        }
                        if (f6 != 0.0f) {
                            float f21 = f4;
                            float f22 = f5;
                            float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f21, f22, fFloatValue, f22);
                            OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder2 = OplusDragZoomPhoneAnimationStateRecorder.this;
                            oplusDragZoomPhoneAnimationStateRecorder2.mCurrentFullDimAlpha = fM2;
                            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setAlpha(oplusDragZoomPhoneAnimationStateRecorder2.mFullDimSurface, fM2);
                        }
                        if (f9 != 0.0f) {
                            float f23 = f7;
                            float f24 = f8;
                            float fM3 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f23, f24, fFloatValue, f24);
                            OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder3 = OplusDragZoomPhoneAnimationStateRecorder.this;
                            oplusDragZoomPhoneAnimationStateRecorder3.mCurrentFullCorner = fM3;
                            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setCornerRadius(oplusDragZoomPhoneAnimationStateRecorder3.mDragFullSurface, fM3);
                        }
                        if (f10 != 0.0f) {
                            Point point5 = point;
                            int i3 = point5.x;
                            Point point6 = point2;
                            int i4 = ((int) ((i3 - r5) * fFloatValue)) + point6.x;
                            int i5 = point5.y;
                            int i6 = ((int) ((i5 - r4) * fFloatValue)) + point6.y;
                            OplusDragZoomPhoneAnimationStateRecorder.this.mCurrentFullPosition.set(i4, i6);
                            OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder4 = OplusDragZoomPhoneAnimationStateRecorder.this;
                            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setPosition(oplusDragZoomPhoneAnimationStateRecorder4.mDragFullSurface, i4, i6);
                            Rect rect = OplusDragZoomPhoneAnimationStateRecorder.this.mInitialFullCrop;
                            int i7 = rect.right;
                            int i8 = rect.bottom;
                            int i9 = i4 < 0 ? 0 - i4 : 0;
                            if (i4 > 0) {
                                i7 -= i4;
                            }
                            int i10 = i6 < 0 ? 0 - i6 : 0;
                            if (i6 > 0) {
                                i8 -= i6;
                            }
                            Rect rect2 = new Rect(i9, i10, i7, i8);
                            OplusDragZoomPhoneAnimationStateRecorder.this.mCurrentFullCrop.set(rect2);
                            OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder5 = OplusDragZoomPhoneAnimationStateRecorder.this;
                            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setWindowCrop(oplusDragZoomPhoneAnimationStateRecorder5.mDragFullSurface, rect2);
                        }
                        if (f13 != 0.0f) {
                            float f25 = f11;
                            float f26 = f12;
                            float fM4 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f25, f26, fFloatValue, f26);
                            OplusDragZoomPhoneAnimationStateRecorder.this.mSplitDimAlpha = fM4;
                            OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder6 = OplusDragZoomPhoneAnimationStateRecorder.this;
                            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setAlpha(oplusDragZoomPhoneAnimationStateRecorder6.mTargetDimSurface, fM4);
                        }
                        if (f16 != 0.0f) {
                            float f27 = f14;
                            float f28 = f15;
                            float fM5 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f27, f28, fFloatValue, f28);
                            OplusDragZoomPhoneAnimationStateRecorder.this.mSplitCornerRadius = fM5;
                            OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder7 = OplusDragZoomPhoneAnimationStateRecorder.this;
                            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setCornerRadius(oplusDragZoomPhoneAnimationStateRecorder7.mTargetLeashSurface, fM5);
                        }
                        if (f17 != 0.0f) {
                            Point point7 = point3;
                            int i11 = point7.x;
                            Point point8 = point4;
                            int i12 = ((int) ((i11 - r4) * fFloatValue)) + point8.x;
                            int i13 = point7.y;
                            int i14 = ((int) ((i13 - r3) * fFloatValue)) + point8.y;
                            OplusDragZoomPhoneAnimationStateRecorder.this.mSplitLeashPosition.set(i12, i14);
                            OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder8 = OplusDragZoomPhoneAnimationStateRecorder.this;
                            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setPosition(oplusDragZoomPhoneAnimationStateRecorder8.mTargetLeashSurface, i12, i14);
                            int i15 = OplusDragZoomPhoneAnimationStateRecorder.this.mInitialSplitCrop.right;
                            int i16 = OplusDragZoomPhoneAnimationStateRecorder.this.mInitialSplitCrop.bottom;
                            int i17 = i12 < 0 ? 0 - i12 : 0;
                            if (i12 > 0) {
                                i15 -= i12;
                            }
                            int i18 = i14 < 0 ? 0 - i14 : 0;
                            if (i14 > 0) {
                                i16 -= i14;
                            }
                            Rect rect3 = new Rect(i17, i18, i15, i16);
                            OplusDragZoomPhoneAnimationStateRecorder.this.mCurrentSplitCrop.set(rect3);
                            OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder9 = OplusDragZoomPhoneAnimationStateRecorder.this;
                            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setWindowCrop(oplusDragZoomPhoneAnimationStateRecorder9.mTargetLeashSurface, rect3);
                        }
                        OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.apply();
                    }
                });
                this.mNextTransferAnimation.setDuration(i);
                this.mNextTransferAnimation.setInterpolator(new LinearInterpolator());
                this.mNextTransferAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.zoom.draganimation.OplusDragZoomPhoneAnimationManager.OplusDragZoomPhoneAnimationStateRecorder.OplusPhoneDragZoomAnimationOperation.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(i2, OplusDragZoomPhoneAnimationManager.TAG, new StringBuilder("### transferAnimation Cancel:"));
                        OplusDragZoomPhoneAnimationStateRecorder.this.mCancleCurrentAnimation = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(i2, OplusDragZoomPhoneAnimationManager.TAG, new StringBuilder("### animation end to:"));
                        if (OplusDragZoomPhoneAnimationStateRecorder.this.mCancleCurrentAnimation) {
                            return;
                        }
                        StringBuilder sb = new StringBuilder("### transferAnimation normal end to:");
                        sb.append(i2 - 1);
                        Slog.d(OplusDragZoomPhoneAnimationManager.TAG, sb.toString());
                        OplusDragZoomPhoneAnimationStateRecorder.this.setCurrentAnimationState(i2 - 1);
                        OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder = OplusDragZoomPhoneAnimationStateRecorder.this;
                        if (oplusDragZoomPhoneAnimationStateRecorder.mCurrentAnimationState == 3) {
                            oplusDragZoomPhoneAnimationStateRecorder.finishDragAnimationUnCheck();
                            return;
                        }
                        if (oplusDragZoomPhoneAnimationStateRecorder.getDragState()) {
                            OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder2 = OplusDragZoomPhoneAnimationStateRecorder.this;
                            int i3 = oplusDragZoomPhoneAnimationStateRecorder2.mCurrentAnimationState;
                            if (i3 == 5 || i3 == 7 || i3 == 9 || i3 == 11) {
                                oplusDragZoomPhoneAnimationStateRecorder2.transferToSplit(i3);
                            }
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        StringBuilder sb = new StringBuilder("### transferAnimation start:");
                        sb.append(i2);
                        sb.append(" gestureStae:");
                        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(OplusDragZoomPhoneAnimationStateRecorder.this.mCurrentAnimationState, OplusDragZoomPhoneAnimationManager.TAG, sb);
                        if (OplusDragZoomPhoneAnimationStateRecorder.this.mCurrentAnimationState == 0) {
                            onAnimationCancel(null);
                        }
                    }
                });
            }
        }

        public OplusDragZoomPhoneAnimationStateRecorder() {
            super();
            this.mFullTopCrop = new Rect();
            this.mFullBottomCrop = new Rect();
            this.mSplitLeashPosition = new Point();
            this.mInitialSplitCrop = new Rect();
            this.mCurrentSplitCrop = new Rect();
            this.mAnimationOperation = new OplusPhoneDragZoomAnimationOperation(this);
        }

        private SurfaceControl createAndShowDividerPlaceHolder(int i) {
            SurfaceControl surfaceControl;
            SplitLayout splitLayout = OplusDragZoomPhoneAnimationManager.this.mSplitScreenController.getExtImpl().getSplitLayout();
            if (splitLayout == null || (surfaceControl = this.mDragFullSurface) == null || !surfaceControl.isValid()) {
                return null;
            }
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            Rect topLeftBounds = splitLayout.getTopLeftBounds();
            boolean zIsLeftRightSplit = splitLayout.isLeftRightSplit();
            int dividerSize = DividerUtils.getDividerSize(OplusDragZoomPhoneAnimationManager.this.mSplitScreenController.getContext().getResources());
            int iWidth = zIsLeftRightSplit ? dividerSize : topLeftBounds.width();
            int iHeight = zIsLeftRightSplit ? topLeftBounds.height() : dividerSize;
            int i2 = zIsLeftRightSplit ? i : topLeftBounds.left;
            int i3 = zIsLeftRightSplit ? topLeftBounds.top : i;
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(new SurfaceSession()).setName("drag-dim:divider").setColorLayer().build();
            transaction.reparent(surfaceControlBuild, this.mDragFullSurface).setLayer(surfaceControlBuild, SplitLayout.RESTING_DIM_LAYER).setWindowCrop(surfaceControlBuild, iWidth, iHeight).setColor(surfaceControlBuild, new float[]{0.0f, 0.0f, 0.0f}).setPosition(surfaceControlBuild, i2, i3).show(surfaceControlBuild).apply();
            StringBuilder sb = new StringBuilder("createAndShowDividerPlaceHolder, bounds1=");
            sb.append(topLeftBounds);
            sb.append(", isLandscape=");
            sb.append(zIsLeftRightSplit);
            sb.append(", dividerWidth=");
            RectList$$ExternalSyntheticOutline0.m(dividerSize, i2, ", posX=", ", posY=", sb);
            sb.append(i3);
            sb.append(", dividerPosition=");
            sb.append(i);
            LogUtil.debugD(OplusDragZoomPhoneAnimationManager.TAG, sb.toString());
            return surfaceControlBuild;
        }

        private void drawTotalDimSurface(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, int i, int i2) {
            Picture picture = new Picture();
            Canvas canvasBeginRecording = picture.beginRecording(i, i2);
            if (this.mIsSplitMode) {
                canvasBeginRecording.drawColor(-16777216);
            }
            Drawable drawable = OplusDragZoomPhoneAnimationManager.this.mContext.getDrawable(this.mIsSplitMode ? R.drawable.oplus_replace_split : R.drawable.oplus_zoom_to_split);
            int i3 = (int) ((OplusDragZoomPhoneAnimationManager.this.mScreenVerticalState ? r3.mScreenWidth : r3.mScreenHeight) * 0.042f);
            if (this.mIsSplitMode) {
                i3 = (int) (i3 * 1.5f);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i3, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            if (drawable != null) {
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
            }
            boolean z = this.mIsSplitMode;
            OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager = OplusDragZoomPhoneAnimationManager.this;
            if (z) {
                if (oplusDragZoomPhoneAnimationManager.mScreenVerticalState) {
                    int i4 = oplusDragZoomPhoneAnimationManager.mScreenHeight;
                    float f = i4 * 0.01775f;
                    float f2 = i4 * 0.06275f;
                    if (this.mCurrentDragPosition.y < oplusDragZoomPhoneAnimationManager.mTopDistance) {
                        canvasBeginRecording.drawBitmap(bitmapCreateBitmap, (oplusDragZoomPhoneAnimationManager.mScreenWidth - i3) / 2, f, (Paint) null);
                    } else {
                        canvasBeginRecording.drawBitmap(bitmapCreateBitmap, (oplusDragZoomPhoneAnimationManager.mScreenWidth - i3) / 2, (i2 - f2) - i3, (Paint) null);
                    }
                } else {
                    float f3 = oplusDragZoomPhoneAnimationManager.mScreenWidth * 0.034f;
                    float f4 = oplusDragZoomPhoneAnimationManager.mScreenHeight * 0.085f;
                    if (this.mCurrentDragPosition.x < oplusDragZoomPhoneAnimationManager.mLeftDistance) {
                        canvasBeginRecording.drawBitmap(bitmapCreateBitmap, f3, f4, (Paint) null);
                    } else {
                        canvasBeginRecording.drawBitmap(bitmapCreateBitmap, (i - f3) - i3, f4, (Paint) null);
                    }
                }
            } else if (oplusDragZoomPhoneAnimationManager.mScreenVerticalState) {
                int i5 = oplusDragZoomPhoneAnimationManager.mScreenHeight;
                canvasBeginRecording.drawBitmap(bitmapCreateBitmap, (oplusDragZoomPhoneAnimationManager.mScreenWidth - i3) / 2, i5 * 0.01775f, (Paint) null);
                OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager2 = OplusDragZoomPhoneAnimationManager.this;
                canvasBeginRecording.drawBitmap(bitmapCreateBitmap, (oplusDragZoomPhoneAnimationManager2.mScreenWidth - i3) / 2, (oplusDragZoomPhoneAnimationManager2.mScreenHeight - (i5 * 0.06275f)) - i3, (Paint) null);
            } else {
                float f5 = oplusDragZoomPhoneAnimationManager.mScreenWidth * 0.034f;
                float f6 = oplusDragZoomPhoneAnimationManager.mScreenHeight * 0.085f;
                canvasBeginRecording.drawBitmap(bitmapCreateBitmap, f5, f6, (Paint) null);
                canvasBeginRecording.drawBitmap(bitmapCreateBitmap, (OplusDragZoomPhoneAnimationManager.this.mScreenWidth - f5) - i3, f6, (Paint) null);
            }
            picture.endRecording();
            transaction.setBuffer(surfaceControl, GraphicBuffer.createFromHardwareBuffer(Bitmap.createBitmap(picture).getHardwareBuffer()));
            transaction.setColorSpace(surfaceControl, ColorSpace.get(ColorSpace.Named.SRGB));
        }

        private int getDividePosition() {
            int i = this.mCurrentAnimationState;
            if (i == 9 || i == 11) {
                return this.mFullTopCrop.bottom;
            }
            if (i == 5 || i == 7) {
                return this.mFullLeftCrop.right;
            }
            return 0;
        }

        private boolean initialDragAnimation() {
            SplitToggleHelper.getInstance().getClass();
            this.mIsSplitMode = false;
            if (!initialDragAnimationSurface()) {
                return false;
            }
            if (this.mIsSplitMode) {
                if (!initialSplitAnimationSurface()) {
                    return false;
                }
            } else if (!initialFullAnimationSurface()) {
                return false;
            }
            initialTotalAnimationSurface();
            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.apply();
            ReflectionHelper.OplusSplitScreenManager_maintainSplitToZoomTaskState(this.mIsSplitMode ? this.mRootSplitId : this.mFullTaskId, true);
            return true;
        }

        private boolean initialDragAnimationSurface() throws PackageManager.NameNotFoundException {
            this.mZoomTopTaskId = OplusDragZoomPhoneAnimationManager.this.mStateManager.getTopVisibleTaskId();
            this.mDragZoomSurface = OplusDragZoomPhoneAnimationManager.this.mStateManager.getRootLeash();
            this.mInitialZoomCrop.set(OplusDragZoomPhoneAnimationManager.this.mStateManager.getCurrentBound());
            this.mInitialZoomScale = OplusDragZoomPhoneAnimationManager.this.mStateManager.getCurrentScale();
            this.mCurrentZoomDimCrop.set(0, 0, Math.max(this.mInitialZoomCrop.width(), OplusDragZoomPhoneAnimationManager.this.mScreenWidth), Math.max(this.mInitialZoomCrop.height(), OplusDragZoomPhoneAnimationManager.this.mScreenHeight));
            this.mCurrentZoomDimScale = 1.0f / this.mInitialZoomScale;
            this.mCurrentZoomDimAlpha = 0.0f;
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(OplusDragZoomPhoneAnimationManager.this.mSurfaceSession).setParent(this.mDragZoomSurface).setBufferSize(this.mCurrentZoomDimCrop.width(), this.mCurrentZoomDimCrop.height()).setFormat(-3).setName("drag-dim:" + OplusDragZoomPhoneAnimationManager.this.mStateManager.getZoomTaskInfo().taskId).setCallsite("initialDragAnimationSurface").setHidden(false).build();
            this.mZoomDimSurface = surfaceControlBuild;
            SurfaceControl.Transaction alpha = OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setLayer(surfaceControlBuild, Integer.MAX_VALUE).setAlpha(this.mZoomDimSurface, this.mCurrentZoomDimAlpha);
            SurfaceControl surfaceControl = this.mZoomDimSurface;
            float f = this.mCurrentZoomDimScale;
            alpha.setScale(surfaceControl, f, f);
            SurfaceControl surfaceControl2 = this.mZoomDimSurface;
            float f2 = this.mCurrentZoomDimScale;
            float f3 = this.mInitialZoomScale;
            Rect rect = this.mCurrentZoomDimCrop;
            Rect rect2 = this.mInitialZoomCrop;
            adjustDimPosition(surfaceControl2, f2, f3, rect, rect2, rect2, OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction);
            if (OplusDragZoomPhoneAnimationManager.this.mStateManager.getChildTaskInfo(this.mZoomTopTaskId) == null) {
                return false;
            }
            OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager = OplusDragZoomPhoneAnimationManager.this;
            oplusDragZoomPhoneAnimationManager.initIconDimSurface(oplusDragZoomPhoneAnimationManager.mAnimationTransaction, this.mCurrentZoomDimCrop.width(), this.mCurrentZoomDimCrop.height(), this.mZoomDimSurface, OplusDragZoomBaseAnimationManager.getTopAppPackageName(OplusDragZoomPhoneAnimationManager.this.mStateManager.getChildTaskInfo(this.mZoomTopTaskId)), OplusDragZoomPhoneAnimationManager.this.mContext.getResources().getConfiguration().uiMode, true);
            return false;
        }

        private boolean initialFullAnimationSurface() {
            Rect rect = this.mInitialFullCrop;
            OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager = OplusDragZoomPhoneAnimationManager.this;
            rect.set(0, 0, oplusDragZoomPhoneAnimationManager.mScreenWidth, oplusDragZoomPhoneAnimationManager.mScreenHeight);
            this.mCurrentFullCrop.set(this.mInitialFullCrop);
            this.mCurrentFullDimCrop.set(this.mCurrentFullCrop);
            this.mLeftPosition = 0;
            OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager2 = OplusDragZoomPhoneAnimationManager.this;
            int i = oplusDragZoomPhoneAnimationManager2.mScreenWidth;
            int i2 = oplusDragZoomPhoneAnimationManager2.mDividerSize;
            this.mRightPosition = (i + i2) / 2;
            this.mTopPosition = 0;
            int i3 = oplusDragZoomPhoneAnimationManager2.mScreenHeight;
            this.mBottomPosition = (i3 + i2) / 2;
            this.mFullLeftCrop.set(0, 0, (i - i2) / 2, i3);
            Rect rect2 = this.mFullRightCrop;
            int i4 = this.mRightPosition;
            OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager3 = OplusDragZoomPhoneAnimationManager.this;
            rect2.set(i4, 0, oplusDragZoomPhoneAnimationManager3.mScreenWidth, oplusDragZoomPhoneAnimationManager3.mScreenHeight);
            Rect rect3 = this.mFullTopCrop;
            int i5 = this.mTopPosition;
            OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager4 = OplusDragZoomPhoneAnimationManager.this;
            rect3.set(0, i5, oplusDragZoomPhoneAnimationManager4.mScreenWidth, (oplusDragZoomPhoneAnimationManager4.mScreenHeight - oplusDragZoomPhoneAnimationManager4.mDividerSize) / 2);
            Rect rect4 = this.mFullBottomCrop;
            int i6 = this.mBottomPosition;
            OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager5 = OplusDragZoomPhoneAnimationManager.this;
            rect4.set(0, i6, oplusDragZoomPhoneAnimationManager5.mScreenWidth, oplusDragZoomPhoneAnimationManager5.mScreenHeight);
            return false;
        }

        private boolean initialMainSurface() {
            this.mMainSurface = null;
            this.mMainTopSurface = null;
            this.mMainLeashInitialRect.set(0, 0, OplusDragZoomPhoneAnimationManager.this.mSplitScreenController.getMainRect().width(), OplusDragZoomPhoneAnimationManager.this.mSplitScreenController.getMainRect().height());
            this.mMainTopTaskInfo = null;
            this.mSplitDimAlpha = 0.0f;
            this.mSplitCornerRadius = 0.0f;
            this.mSplitLeashPosition.set(0, 0);
            if (this.mMainSurface == null || this.mMainTopSurface == null || this.mMainTopTaskInfo == null) {
                return false;
            }
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(OplusDragZoomPhoneAnimationManager.this.mSurfaceSession).setContainerLayer().setName("main-leash").setHidden(false).setCallsite("initialMainSurface").build();
            this.mMainTopLeashSurface = surfaceControlBuild;
            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.reparent(surfaceControlBuild, this.mMainSurface).reparent(this.mMainTopSurface, this.mMainTopLeashSurface).setPosition(this.mMainTopLeashSurface, 0.0f, 0.0f).setWindowCrop(this.mMainTopLeashSurface, this.mMainLeashInitialRect);
            SurfaceControl surfaceControlBuild2 = new SurfaceControl.Builder(OplusDragZoomPhoneAnimationManager.this.mSurfaceSession).setBufferSize(this.mMainLeashInitialRect.width(), this.mMainLeashInitialRect.height()).setFormat(-3).setName("main-dim").setCallsite("initialMainSurface").setHidden(false).build();
            this.mMainDimSurface = surfaceControlBuild2;
            this.mTargetDimSurface = surfaceControlBuild2;
            this.mTargetLeashSurface = this.mMainTopLeashSurface;
            this.mInitialSplitCrop.set(0, 0, this.mMainLeashInitialRect.width(), this.mMainLeashInitialRect.height());
            this.mCurrentSplitCrop.set(this.mInitialSplitCrop);
            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.reparent(this.mMainDimSurface, this.mMainSurface).setPosition(this.mMainDimSurface, 0.0f, 0.0f).setAlpha(this.mMainDimSurface, this.mSplitDimAlpha);
            drawTotalDimSurface(OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction, this.mMainDimSurface, this.mMainLeashInitialRect.width(), this.mMainLeashInitialRect.height());
            return true;
        }

        private boolean initialSideSurface() {
            this.mSideSurface = null;
            this.mSideTopSurface = null;
            this.mSideLeashInitialRect.set(0, 0, OplusDragZoomPhoneAnimationManager.this.mSplitScreenController.getSideRect().width(), OplusDragZoomPhoneAnimationManager.this.mSplitScreenController.getSideRect().height());
            this.mSideTopTaskInfo = null;
            this.mSplitDimAlpha = 0.0f;
            this.mSplitCornerRadius = 0.0f;
            this.mSplitLeashPosition.set(0, 0);
            if (this.mSideSurface == null || this.mSideTopSurface == null || this.mSideTopTaskInfo == null) {
                return false;
            }
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(OplusDragZoomPhoneAnimationManager.this.mSurfaceSession).setContainerLayer().setName("side-leash").setHidden(false).setCallsite("initialSideSurface").build();
            this.mSideTopLeashSurface = surfaceControlBuild;
            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.reparent(surfaceControlBuild, this.mSideSurface).reparent(this.mSideTopSurface, this.mSideTopLeashSurface).setPosition(this.mSideTopLeashSurface, 0.0f, 0.0f).setWindowCrop(this.mSideTopLeashSurface, this.mSideLeashInitialRect);
            SurfaceControl surfaceControlBuild2 = new SurfaceControl.Builder(OplusDragZoomPhoneAnimationManager.this.mSurfaceSession).setBufferSize(this.mSideLeashInitialRect.width(), this.mSideLeashInitialRect.height()).setFormat(-3).setName("side-dim").setCallsite("initialSideSurface").setHidden(false).build();
            this.mSideDimSurface = surfaceControlBuild2;
            this.mTargetDimSurface = surfaceControlBuild2;
            this.mTargetLeashSurface = this.mSideTopLeashSurface;
            this.mInitialSplitCrop.set(0, 0, this.mSideLeashInitialRect.width(), this.mSideLeashInitialRect.height());
            this.mCurrentSplitCrop.set(this.mInitialSplitCrop);
            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.reparent(this.mSideDimSurface, this.mSideSurface).setPosition(this.mSideDimSurface, 0.0f, 0.0f).setAlpha(this.mSideDimSurface, this.mSplitDimAlpha);
            drawTotalDimSurface(OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction, this.mSideDimSurface, this.mSideLeashInitialRect.width(), this.mSideLeashInitialRect.height());
            return true;
        }

        private boolean initialSplitAnimationSurface() {
            this.mRootSplitSurface = null;
            return false;
        }

        private void initialTotalAnimationSurface() {
            OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager = OplusDragZoomPhoneAnimationManager.this;
            int i = oplusDragZoomPhoneAnimationManager.mScreenHeight;
            int i2 = oplusDragZoomPhoneAnimationManager.mScreenWidth;
            int i3 = (int) ((i > i2 ? i : i2) * 0.1f);
            SurfaceControl.Builder builder = new SurfaceControl.Builder(OplusDragZoomPhoneAnimationManager.this.mSurfaceSession);
            OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager2 = OplusDragZoomPhoneAnimationManager.this;
            SurfaceControl surfaceControlBuild = builder.setBufferSize(oplusDragZoomPhoneAnimationManager2.mScreenWidth, oplusDragZoomPhoneAnimationManager2.mScreenHeight).setFormat(-3).setName("total-animation-dim").setCallsite("initialTotalAnimationSurface").setHidden(false).build();
            this.mTotalDimSurface = surfaceControlBuild;
            OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager3 = OplusDragZoomPhoneAnimationManager.this;
            oplusDragZoomPhoneAnimationManager3.mSplitScreenController.attachToDisplayArea(0, surfaceControlBuild, oplusDragZoomPhoneAnimationManager3.mAnimationTransaction);
            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setRelativeLayer(this.mTotalDimSurface, this.mIsSplitMode ? this.mRootSplitSurface : this.mDragFullSurface, -1);
            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setBackgroundBlurRadius(this.mTotalDimSurface, i3).setAlpha(this.mTotalDimSurface, 0.5f);
            OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager4 = OplusDragZoomPhoneAnimationManager.this;
            oplusDragZoomPhoneAnimationManager4.initDimSurfaceBuffer(oplusDragZoomPhoneAnimationManager4.mAnimationTransaction, this.mTotalDimSurface, oplusDragZoomPhoneAnimationManager4.mScreenWidth, oplusDragZoomPhoneAnimationManager4.mScreenHeight, -16777216);
            if (this.mIsSplitMode) {
                return;
            }
            OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager5 = OplusDragZoomPhoneAnimationManager.this;
            drawTotalDimSurface(oplusDragZoomPhoneAnimationManager5.mAnimationTransaction, this.mTotalDimSurface, oplusDragZoomPhoneAnimationManager5.mScreenWidth, oplusDragZoomPhoneAnimationManager5.mScreenHeight);
        }

        private void startHideDimAnimation() {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.zoom.draganimation.OplusDragZoomPhoneAnimationManager.OplusDragZoomPhoneAnimationStateRecorder.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SurfaceControl surfaceControl;
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder = OplusDragZoomPhoneAnimationStateRecorder.this;
                    if (!oplusDragZoomPhoneAnimationStateRecorder.mIsSplitMode && (surfaceControl = oplusDragZoomPhoneAnimationStateRecorder.mFullDimSurface) != null && surfaceControl.isValid()) {
                        OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder2 = OplusDragZoomPhoneAnimationStateRecorder.this;
                        OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setAlpha(oplusDragZoomPhoneAnimationStateRecorder2.mFullDimSurface, 1.0f - fFloatValue);
                    }
                    SurfaceControl surfaceControl2 = OplusDragZoomPhoneAnimationStateRecorder.this.mZoomDimSurface;
                    if (surfaceControl2 == null || !surfaceControl2.isValid()) {
                        return;
                    }
                    OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder3 = OplusDragZoomPhoneAnimationStateRecorder.this;
                    OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setAlpha(oplusDragZoomPhoneAnimationStateRecorder3.mZoomDimSurface, 1.0f - fFloatValue).apply();
                }
            });
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.zoom.draganimation.OplusDragZoomPhoneAnimationManager.OplusDragZoomPhoneAnimationStateRecorder.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    Slog.d(OplusDragZoomPhoneAnimationManager.TAG, "### dimAnimator Cancel");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    Slog.d(OplusDragZoomPhoneAnimationManager.TAG, "### dimAnimator end");
                    SurfaceControl surfaceControl = OplusDragZoomPhoneAnimationStateRecorder.this.mZoomTopSurface;
                    if (surfaceControl != null && surfaceControl.isValid()) {
                        OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder = OplusDragZoomPhoneAnimationStateRecorder.this;
                        OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setCornerRadius(oplusDragZoomPhoneAnimationStateRecorder.mZoomTopSurface, 0.0f).setWindowCrop(OplusDragZoomPhoneAnimationStateRecorder.this.mZoomTopSurface, null).apply();
                    }
                    OplusDragZoomPhoneAnimationStateRecorder.this.finishDragAnimationUnCheck();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(OplusDragZoomPhoneAnimationStateRecorder.this.mCurrentAnimationState, OplusDragZoomPhoneAnimationManager.TAG, new StringBuilder("### start dimAnimator gestureStae:"));
                }
            });
            valueAnimatorOfFloat.start();
        }

        private void startTransferToNormalAnimation(final Rect rect, final Rect rect2) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.zoom.draganimation.OplusDragZoomPhoneAnimationManager.OplusDragZoomPhoneAnimationStateRecorder.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float f;
                    float f2;
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    Rect rect3 = rect;
                    int i = rect3.left;
                    Rect rect4 = rect2;
                    int i2 = (int) (((i - r3) * fFloatValue) + rect4.left);
                    int i3 = rect3.top;
                    int i4 = (int) (((i3 - r4) * fFloatValue) + rect4.top);
                    int i5 = rect3.right;
                    int i6 = (int) (((i5 - r5) * fFloatValue) + rect4.right);
                    int i7 = rect3.bottom;
                    int i8 = (int) (((i7 - r2) * fFloatValue) + rect4.bottom);
                    OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder = OplusDragZoomPhoneAnimationStateRecorder.this;
                    if (oplusDragZoomPhoneAnimationStateRecorder.mIsSplitMode) {
                        Point point = oplusDragZoomPhoneAnimationStateRecorder.mCurrentFullPosition;
                        f = ((0 - r5) * fFloatValue) + point.x;
                        f2 = ((0 - r2) * fFloatValue) + point.y;
                    } else {
                        f = ((0 - oplusDragZoomPhoneAnimationStateRecorder.mSplitLeashPosition.x) * fFloatValue) + OplusDragZoomPhoneAnimationStateRecorder.this.mSplitLeashPosition.x;
                        f2 = ((0 - OplusDragZoomPhoneAnimationStateRecorder.this.mSplitLeashPosition.y) * fFloatValue) + OplusDragZoomPhoneAnimationStateRecorder.this.mSplitLeashPosition.y;
                    }
                    Rect rect5 = new Rect(i2, i4, i6, i8);
                    OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder2 = OplusDragZoomPhoneAnimationStateRecorder.this;
                    if (oplusDragZoomPhoneAnimationStateRecorder2.mIsSplitMode) {
                        SurfaceControl surfaceControl = oplusDragZoomPhoneAnimationStateRecorder2.mTargetLeashSurface;
                    } else {
                        SurfaceControl surfaceControl2 = oplusDragZoomPhoneAnimationStateRecorder2.mDragFullSurface;
                    }
                    SurfaceControl surfaceControl3 = oplusDragZoomPhoneAnimationStateRecorder2.mTargetLeashSurface;
                    if (surfaceControl3 == null || !surfaceControl3.isValid()) {
                        return;
                    }
                    OplusDragZoomPhoneAnimationStateRecorder oplusDragZoomPhoneAnimationStateRecorder3 = OplusDragZoomPhoneAnimationStateRecorder.this;
                    OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setWindowCrop(oplusDragZoomPhoneAnimationStateRecorder3.mTargetLeashSurface, rect5).setPosition(OplusDragZoomPhoneAnimationStateRecorder.this.mTargetLeashSurface, f, f2);
                    OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.apply();
                }
            });
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.zoom.draganimation.OplusDragZoomPhoneAnimationManager.OplusDragZoomPhoneAnimationStateRecorder.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    Slog.d(OplusDragZoomPhoneAnimationManager.TAG, "### startTransferToNormalAnimation Cancel");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    Slog.d(OplusDragZoomPhoneAnimationManager.TAG, "### startTransferToNormalAnimation end");
                    OplusDragZoomPhoneAnimationStateRecorder.this.finishDragAnimationUnCheck();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(OplusDragZoomPhoneAnimationStateRecorder.this.mCurrentAnimationState, OplusDragZoomPhoneAnimationManager.TAG, new StringBuilder("### startTransferToNormalAnimation gestureStae:"));
                }
            });
            valueAnimatorOfFloat.start();
        }

        private void startTransferToSplitAnimation(Rect rect, Rect rect2, Point point, Point point2, Rect rect3, Rect rect4, Point point3, Point point4) {
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void finishDragAnimationUnCheck() {
            int i = this.mCurrentAnimationState;
            if (i != 0) {
                this.mMoveOverMode = i;
                this.mCurrentAnimationState = 0;
                LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mMoveOverMode, OplusDragZoomPhoneAnimationManager.TAG, new StringBuilder("finishGestureAnimation:"));
                resetAnimationSurface();
                resetAllState();
            }
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void finishGestureAnimation() {
            StringBuilder sb = new StringBuilder("###finishGestureAnimation mFinishGestureAnimation:");
            sb.append(this.mFinishGestureAnimation);
            sb.append(" mCurrentAnimationState:");
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mCurrentAnimationState, OplusDragZoomPhoneAnimationManager.TAG, sb);
            if (this.mFinishGestureAnimation) {
                return;
            }
            this.mFinishGestureAnimation = true;
            if (this.mAnimationOperation.isCurrentAnimationRun()) {
                return;
            }
            int i = this.mCurrentAnimationState;
            if (i == 3 || i == 2) {
                finishDragAnimationUnCheck();
            } else if (i == 5 || i == 7 || i == 9 || i == 11) {
                transferToSplit(i);
            }
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void prepareToNormalAnimation() {
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            if (this.mIsSplitMode) {
                rect.set(this.mInitialSplitCrop);
                rect2.set(this.mCurrentSplitCrop);
            } else {
                rect.set(this.mInitialFullCrop);
                rect2.set(this.mCurrentFullCrop);
            }
            startTransferToNormalAnimation(rect, rect2);
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void prepareTransferAnimation(int i) {
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            this.mAnimationOperation.cancleCurrentAnimation();
            Point point = new Point();
            Point point2 = new Point();
            float f6 = 1.0f;
            if (i == 6) {
                boolean z = this.mIsSplitMode;
                OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager = OplusDragZoomPhoneAnimationManager.this;
                if (z) {
                    point2.set(oplusDragZoomPhoneAnimationManager.mHorizontalShift, 0);
                    f2 = 44.0f;
                    f5 = 44.0f;
                    f = 0.0f;
                    f3 = 0.0f;
                    f4 = 0.5f;
                } else {
                    point.set(oplusDragZoomPhoneAnimationManager.mHorizontalShift, 0);
                    f = 66.0f;
                    f2 = 44.0f;
                    f3 = 1.0f;
                    f4 = 0.0f;
                    f5 = f4;
                }
            } else if (i == 8) {
                boolean z2 = this.mIsSplitMode;
                OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager2 = OplusDragZoomPhoneAnimationManager.this;
                if (z2) {
                    point2.set(-oplusDragZoomPhoneAnimationManager2.mHorizontalShift, 0);
                    f2 = 44.0f;
                    f5 = 44.0f;
                    f = 0.0f;
                    f3 = 0.0f;
                    f4 = 0.5f;
                } else {
                    point.set(-oplusDragZoomPhoneAnimationManager2.mHorizontalShift, 0);
                    f = 66.0f;
                    f2 = 44.0f;
                    f3 = 1.0f;
                    f4 = 0.0f;
                    f5 = f4;
                }
            } else if (i == 10) {
                boolean z3 = this.mIsSplitMode;
                OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager3 = OplusDragZoomPhoneAnimationManager.this;
                if (z3) {
                    point2.set(0, oplusDragZoomPhoneAnimationManager3.mVerticalShift);
                    f2 = 44.0f;
                    f5 = 44.0f;
                    f = 0.0f;
                    f3 = 0.0f;
                    f4 = 0.5f;
                } else {
                    point.set(0, oplusDragZoomPhoneAnimationManager3.mVerticalShift);
                    f = 66.0f;
                    f2 = 44.0f;
                    f3 = 1.0f;
                    f4 = 0.0f;
                    f5 = f4;
                }
            } else if (i != 12) {
                f2 = 44.0f;
                f = 0.0f;
                f3 = 0.0f;
                f6 = 0.0f;
                f4 = 0.0f;
                f5 = f4;
            } else {
                boolean z4 = this.mIsSplitMode;
                OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager4 = OplusDragZoomPhoneAnimationManager.this;
                if (z4) {
                    point2.set(0, -oplusDragZoomPhoneAnimationManager4.mVerticalShiftBootom);
                    f2 = 44.0f;
                    f5 = 44.0f;
                    f = 0.0f;
                    f3 = 0.0f;
                    f4 = 0.5f;
                } else {
                    point.set(0, -oplusDragZoomPhoneAnimationManager4.mVerticalShiftBootom);
                    f = 66.0f;
                    f2 = 44.0f;
                    f3 = 1.0f;
                    f4 = 0.0f;
                    f5 = f4;
                }
            }
            float fAbs = Math.abs(f6 - this.mCurrentZoomDimAlpha);
            float f7 = 0.0f <= fAbs ? fAbs : 0.0f;
            float fAbs2 = Math.abs(f3 - this.mCurrentFullDimAlpha);
            if (f7 <= fAbs2) {
                f7 = fAbs2;
            }
            float fAbs3 = Math.abs(f - this.mCurrentFullCorner) / 66.0f;
            if (f7 <= fAbs3) {
                f7 = fAbs3;
            }
            float fAbs4 = Math.abs(point.x - this.mCurrentFullPosition.x) / OplusDragZoomPhoneAnimationManager.this.mTotalShift;
            float fAbs5 = Math.abs(point.y - this.mCurrentFullPosition.y) / OplusDragZoomPhoneAnimationManager.this.mTotalShift;
            if (fAbs4 <= fAbs5) {
                fAbs4 = fAbs5;
            }
            if (f7 <= fAbs4) {
                f7 = fAbs4;
            }
            float fAbs6 = Math.abs(f4 - this.mSplitDimAlpha) / 0.5f;
            if (f7 <= fAbs6) {
                f7 = fAbs6;
            }
            float fAbs7 = Math.abs(f5 - this.mSplitCornerRadius) / f2;
            if (f7 <= fAbs7) {
                f7 = fAbs7;
            }
            float fAbs8 = Math.abs(point2.x - this.mSplitLeashPosition.x) / OplusDragZoomPhoneAnimationManager.this.mTotalShift;
            float fAbs9 = Math.abs(point2.y - this.mSplitLeashPosition.y) / OplusDragZoomPhoneAnimationManager.this.mTotalShift;
            float f8 = fAbs8 > fAbs9 ? fAbs8 : fAbs9;
            float f9 = f7 > f8 ? f7 : f8;
            Point point3 = new Point(this.mCurrentFullPosition);
            Point point4 = new Point(this.mSplitLeashPosition);
            int i2 = (int) (150.0f * f9);
            if (i2 != 0) {
                this.mAnimationOperation.prepareNextAnimation(f6, this.mCurrentZoomDimAlpha, fAbs, f3, this.mCurrentFullDimAlpha, fAbs2, f, this.mCurrentFullCorner, fAbs3, point, point3, fAbs4, f4, this.mSplitDimAlpha, fAbs6, f5, this.mSplitCornerRadius, fAbs7, point2, point4, f8, f9, i2, i);
                this.mAnimationOperation.startNextAnimation();
                return;
            }
            this.mCurrentAnimationState = i - 1;
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mCurrentAnimationState, OplusDragZoomPhoneAnimationManager.TAG, new StringBuilder("not need animation mCurrentAnimationState="));
            if (this.mCurrentAnimationState == 3) {
                finishDragAnimationUnCheck();
            }
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void prepareZoomToSplitAnimation() {
            Rect rect = new Rect();
            Point point = new Point();
            Rect rect2 = new Rect();
            Point point2 = new Point();
            boolean z = this.mIsSplitMode;
            int i = this.mCurrentAnimationState;
            if (z) {
                if (i == 5 || i == 9) {
                    rect.set(0, 0, (this.mIsSideOnLeftOrTop ? this.mSideLeashInitialRect : this.mMainLeashInitialRect).width(), (this.mIsSideOnLeftOrTop ? this.mSideLeashInitialRect : this.mMainLeashInitialRect).height());
                    boolean z2 = this.mIsSideOnLeftOrTop;
                    OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager = OplusDragZoomPhoneAnimationManager.this;
                    int i2 = (z2 ? oplusDragZoomPhoneAnimationManager.mSplitScreenController.getSideRect() : oplusDragZoomPhoneAnimationManager.mSplitScreenController.getMainRect()).left;
                    boolean z3 = this.mIsSideOnLeftOrTop;
                    OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager2 = OplusDragZoomPhoneAnimationManager.this;
                    point.set(i2, (z3 ? oplusDragZoomPhoneAnimationManager2.mSplitScreenController.getSideRect() : oplusDragZoomPhoneAnimationManager2.mSplitScreenController.getMainRect()).top);
                    boolean z4 = this.mIsSideOnLeftOrTop;
                    this.mTargetSurface = z4 ? this.mSideSurface : this.mMainSurface;
                    this.mTargetLeashSurface = z4 ? this.mSideTopLeashSurface : this.mMainTopLeashSurface;
                    this.mTargetDimSurface = z4 ? this.mSideDimSurface : this.mMainDimSurface;
                } else if (i == 7 || i == 11) {
                    rect.set(0, 0, (this.mIsSideOnLeftOrTop ? this.mMainLeashInitialRect : this.mSideLeashInitialRect).width(), (this.mIsSideOnLeftOrTop ? this.mMainLeashInitialRect : this.mSideLeashInitialRect).height());
                    boolean z5 = this.mIsSideOnLeftOrTop;
                    OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager3 = OplusDragZoomPhoneAnimationManager.this;
                    int i3 = (z5 ? oplusDragZoomPhoneAnimationManager3.mSplitScreenController.getMainRect() : oplusDragZoomPhoneAnimationManager3.mSplitScreenController.getSideRect()).left;
                    boolean z6 = this.mIsSideOnLeftOrTop;
                    OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager4 = OplusDragZoomPhoneAnimationManager.this;
                    point.set(i3, (z6 ? oplusDragZoomPhoneAnimationManager4.mSplitScreenController.getMainRect() : oplusDragZoomPhoneAnimationManager4.mSplitScreenController.getSideRect()).top);
                    boolean z7 = this.mIsSideOnLeftOrTop;
                    this.mTargetSurface = z7 ? this.mMainSurface : this.mSideSurface;
                    this.mTargetLeashSurface = z7 ? this.mMainTopLeashSurface : this.mSideTopLeashSurface;
                    this.mTargetDimSurface = z7 ? this.mMainDimSurface : this.mSideDimSurface;
                }
            } else if (i == 5) {
                rect.set(0, 0, this.mFullLeftCrop.width(), this.mFullLeftCrop.height());
                Rect rect3 = this.mFullLeftCrop;
                point.set(rect3.left, rect3.top);
                rect2.set(0, 0, this.mFullRightCrop.width(), this.mFullRightCrop.height());
                Rect rect4 = this.mFullRightCrop;
                point2.set(rect4.left, rect4.top);
            } else if (i == 7) {
                rect.set(0, 0, this.mFullRightCrop.width(), this.mFullRightCrop.height());
                Rect rect5 = this.mFullRightCrop;
                point.set(rect5.left, rect5.top);
                rect2.set(0, 0, this.mFullLeftCrop.width(), this.mFullLeftCrop.height());
                Rect rect6 = this.mFullLeftCrop;
                point2.set(rect6.left, rect6.top);
            } else if (i == 9) {
                rect.set(0, 0, this.mFullTopCrop.width(), this.mFullTopCrop.height());
                Rect rect7 = this.mFullTopCrop;
                point.set(rect7.left, rect7.top);
                rect2.set(0, 0, this.mFullBottomCrop.width(), this.mFullBottomCrop.height());
                Rect rect8 = this.mFullBottomCrop;
                point2.set(rect8.left, rect8.top);
            } else if (i == 11) {
                rect.set(0, 0, this.mFullBottomCrop.width(), this.mFullBottomCrop.height());
                Rect rect9 = this.mFullBottomCrop;
                point.set(rect9.left, rect9.top);
                rect2.set(0, 0, this.mFullTopCrop.width(), this.mFullTopCrop.height());
                Rect rect10 = this.mFullTopCrop;
                point2.set(rect10.left, rect10.top);
            }
            Rect rect11 = new Rect(0, 0, (int) (this.mInitialZoomCrop.width() * this.mInitialZoomScale), (int) (this.mInitialZoomCrop.height() * this.mInitialZoomScale));
            OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager5 = OplusDragZoomPhoneAnimationManager.this;
            oplusDragZoomPhoneAnimationManager5.mSplitScreenController.attachToDisplayArea(0, this.mZoomTopSurface, oplusDragZoomPhoneAnimationManager5.mAnimationTransaction);
            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setLayer(this.mZoomTopSurface, 30004);
            if (!this.mIsSplitMode) {
                OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setRelativeLayer(this.mDragFullSurface, this.mZoomTopSurface, -1);
            }
            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.setPosition(this.mZoomTopSurface, r1.mStateManager.getCurrentScaleRect().left, OplusDragZoomPhoneAnimationManager.this.mStateManager.getCurrentScaleRect().top).setWindowCrop(this.mZoomTopSurface, rect11).setCornerRadius(this.mZoomTopSurface, this.mInitialZoomScale * 61.0f).reparent(this.mZoomDimSurface, this.mZoomTopSurface).setMatrix(this.mZoomDimSurface, 1.0f, 0.0f, 0.0f, 1.0f);
            adjustDimPosition(this.mZoomDimSurface, 1.0f, 1.0f, this.mCurrentZoomDimCrop, rect11, this.mInitialZoomCrop, OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction);
            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.apply();
            OplusDragZoomPhoneAnimationManager.this.mStateManager.requestChangeZoomTask(4, false);
            startTransferToSplitAnimation(rect, rect11, point, new Point(OplusDragZoomPhoneAnimationManager.this.mStateManager.getCurrentScaleRect().left, OplusDragZoomPhoneAnimationManager.this.mStateManager.getCurrentScaleRect().top), rect2, this.mCurrentFullCrop, point2, this.mCurrentFullPosition);
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void resetAllState() {
            ReflectionHelper.OplusSplitScreenManager_maintainSplitToZoomTaskState(this.mIsSplitMode ? this.mRootSplitId : this.mFullTaskId, false);
            this.mIsSplitMode = false;
            this.mIsSideOnLeftOrTop = false;
            this.mDragZoomSurface = null;
            this.mZoomTopSurface = null;
            this.mZoomDimSurface = null;
            this.mInitialZoomCrop.setEmpty();
            this.mCurrentZoomDimCrop.setEmpty();
            this.mCurrentZoomDimScale = 0.0f;
            this.mInitialZoomScale = 0.0f;
            this.mCurrentZoomDimAlpha = 0.0f;
            this.mFullSurface = null;
            this.mDragFullSurface = null;
            this.mFullDimSurface = null;
            this.mFullTaskId = -1;
            this.mInitialFullCrop.setEmpty();
            this.mCurrentFullCrop.setEmpty();
            this.mCurrentFullDimCrop.setEmpty();
            this.mFullLeftCrop.setEmpty();
            this.mFullRightCrop.setEmpty();
            this.mLeftPosition = 0;
            this.mRightPosition = 0;
            this.mCurrentFullPosition.set(0, 0);
            this.mCurrentFullCorner = 0.0f;
            this.mCurrentFullDimAlpha = 0.0f;
            this.mTotalAinmationSurface = null;
            this.mTotalDimSurface = null;
            this.mRootSplitSurface = null;
            this.mTargetSurface = null;
            this.mTargetLeashSurface = null;
            this.mTargetDimSurface = null;
            this.mSideSurface = null;
            this.mSideDimSurface = null;
            this.mSideTopLeashSurface = null;
            this.mSideTopSurface = null;
            this.mSideLeashInitialRect.setEmpty();
            this.mSideTopTaskInfo = null;
            this.mMainSurface = null;
            this.mMainDimSurface = null;
            this.mMainTopLeashSurface = null;
            this.mMainTopSurface = null;
            this.mMainLeashInitialRect.setEmpty();
            this.mMainTopTaskInfo = null;
            this.mFinishGestureAnimation = false;
            this.mMoveOverMode = -1;
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void resetAnimationSurface() {
            int i;
            int i2;
            boolean z;
            int i3;
            int i4;
            int i5;
            SurfaceControl surfaceControl = this.mZoomDimSurface;
            if (surfaceControl != null && surfaceControl.isValid()) {
                OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.remove(this.mZoomDimSurface);
            }
            SurfaceControl surfaceControl2 = this.mFullDimSurface;
            if (surfaceControl2 != null && surfaceControl2.isValid()) {
                OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.remove(this.mFullDimSurface);
            }
            SurfaceControl surfaceControl3 = this.mTotalDimSurface;
            if (surfaceControl3 != null && surfaceControl3.isValid()) {
                OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.remove(this.mTotalDimSurface);
            }
            SurfaceControl surfaceControl4 = this.mSideDimSurface;
            if (surfaceControl4 != null && surfaceControl4.isValid()) {
                OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.remove(this.mSideDimSurface);
            }
            SurfaceControl surfaceControl5 = this.mMainDimSurface;
            if (surfaceControl5 != null && surfaceControl5.isValid()) {
                OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.remove(this.mMainDimSurface);
            }
            SurfaceControl surfaceControl6 = this.mTotalAinmationSurface;
            if (surfaceControl6 != null && surfaceControl6.isValid()) {
                SurfaceControl surfaceControl7 = this.mRootSplitSurface;
                if (surfaceControl7 != null && surfaceControl7.isValid()) {
                    OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager = OplusDragZoomPhoneAnimationManager.this;
                    oplusDragZoomPhoneAnimationManager.mSplitScreenController.attachToDisplayArea(0, this.mRootSplitSurface, oplusDragZoomPhoneAnimationManager.mAnimationTransaction);
                }
                OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.remove(this.mTotalAinmationSurface);
            }
            SurfaceControl surfaceControl8 = this.mDragFullSurface;
            if (surfaceControl8 != null && surfaceControl8.isValid()) {
                SurfaceControl surfaceControl9 = this.mFullSurface;
                if (surfaceControl9 != null && surfaceControl9.isValid() && (i5 = this.mMoveOverMode) != 5 && i5 != 7 && i5 != 9 && i5 != 11) {
                    OplusDragZoomPhoneAnimationManager oplusDragZoomPhoneAnimationManager2 = OplusDragZoomPhoneAnimationManager.this;
                    oplusDragZoomPhoneAnimationManager2.mSplitScreenController.attachToDisplayArea(0, this.mFullSurface, oplusDragZoomPhoneAnimationManager2.mAnimationTransaction);
                }
                OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.remove(this.mDragFullSurface);
            }
            SurfaceControl surfaceControl10 = this.mSideTopLeashSurface;
            if (surfaceControl10 != null && surfaceControl10.isValid()) {
                SurfaceControl surfaceControl11 = this.mSideTopSurface;
                if (surfaceControl11 != null && surfaceControl11.isValid() && ((!(z = this.mIsSideOnLeftOrTop) || ((i4 = this.mMoveOverMode) != 5 && i4 != 9)) && (z || ((i3 = this.mMoveOverMode) != 7 && i3 != 11)))) {
                    OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.reparent(this.mSideTopSurface, this.mSideSurface);
                }
                OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.remove(this.mSideTopLeashSurface);
            }
            SurfaceControl surfaceControl12 = this.mMainTopLeashSurface;
            if (surfaceControl12 != null && surfaceControl12.isValid()) {
                boolean z2 = this.mIsSideOnLeftOrTop;
                if ((!z2 || ((i2 = this.mMoveOverMode) != 7 && i2 != 11)) && (z2 || ((i = this.mMoveOverMode) != 5 && i != 9))) {
                    OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.reparent(this.mMainTopSurface, this.mMainSurface);
                }
                OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.remove(this.mMainTopLeashSurface);
            }
            OplusDragZoomPhoneAnimationManager.this.mAnimationTransaction.apply();
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void startGestureAnimation() {
            /*
                r5 = this;
                java.lang.String r0 = "OplusDragZoomPhoneAnimationManager"
                java.lang.String r1 = "initialDragAnimation over:"
                int r2 = r5.mCurrentAnimationState
                if (r2 != 0) goto L7d
                r2 = 1
                r5.mCurrentAnimationState = r2
                r5.resetAllState()
                r3 = 0
                r5.initialDragAnimation()     // Catch: java.lang.Exception -> L32
                r5.vibrateWidthSpecilEffect(r2)     // Catch: java.lang.Exception -> L32
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L32
                r2.<init>(r1)     // Catch: java.lang.Exception -> L32
                boolean r1 = r5.getDragState()     // Catch: java.lang.Exception -> L32
                r2.append(r1)     // Catch: java.lang.Exception -> L32
                java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L32
                android.util.Slog.d(r0, r1)     // Catch: java.lang.Exception -> L32
                boolean r1 = r5.getDragState()     // Catch: java.lang.Exception -> L32
                if (r1 == 0) goto L34
                r5.finishDragAnimationUnCheck()     // Catch: java.lang.Exception -> L32
                return
            L32:
                r1 = move-exception
                goto L6a
            L34:
                r1 = 2
                r5.mCurrentAnimationState = r1     // Catch: java.lang.Exception -> L32
                com.oplus.zoom.draganimation.OplusDragZoomPhoneAnimationManager r1 = com.oplus.zoom.draganimation.OplusDragZoomPhoneAnimationManager.this     // Catch: java.lang.Exception -> L32
                boolean r2 = r1.mScreenVerticalState     // Catch: java.lang.Exception -> L32
                android.graphics.Point r4 = r5.mCurrentDragPosition
                if (r2 == 0) goto L4f
                int r2 = r4.y     // Catch: java.lang.Exception -> L32
                int r4 = r1.mTopDistance     // Catch: java.lang.Exception -> L32
                if (r2 > r4) goto L48
                r1 = 9
                goto L5e
            L48:
                int r1 = r1.mBottomDistance     // Catch: java.lang.Exception -> L32
                if (r2 < r1) goto L5d
                r1 = 11
                goto L5e
            L4f:
                int r2 = r4.x     // Catch: java.lang.Exception -> L32
                int r4 = r1.mLeftDistance     // Catch: java.lang.Exception -> L32
                if (r2 > r4) goto L57
                r1 = 5
                goto L5e
            L57:
                int r1 = r1.mRightDistance     // Catch: java.lang.Exception -> L32
                if (r2 < r1) goto L5d
                r1 = 7
                goto L5e
            L5d:
                r1 = r3
            L5e:
                if (r1 != 0) goto L66
                java.lang.String r1 = "already move to over"
                android.util.Slog.d(r0, r1)     // Catch: java.lang.Exception -> L32
                r1 = 3
            L66:
                r5.transferToState(r1)     // Catch: java.lang.Exception -> L32
                return
            L6a:
                r5.mCurrentAnimationState = r3
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r2 = "###drag zoom error:"
                r5.<init>(r2)
                r5.append(r1)
                java.lang.String r5 = r5.toString()
                android.util.Slog.e(r0, r5)
            L7d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.zoom.draganimation.OplusDragZoomPhoneAnimationManager.OplusDragZoomPhoneAnimationStateRecorder.startGestureAnimation():void");
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void transferToNormal(int i) {
            prepareToNormalAnimation();
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void transferToSplit(int i) {
            prepareZoomToSplitAnimation();
        }
    }

    public OplusDragZoomPhoneAnimationManager(Context context, ZoomStateManager zoomStateManager, SplitScreenController splitScreenController) {
        super(context, zoomStateManager, splitScreenController);
        this.VERTICAL_SHIFT_RATIO = 0.075f;
        this.VERTICAL_SHIFT_BOTTOM_RATIO = 0.1f;
        this.HORIZONTAL_SHIFT_RATIO = 0.09f;
        this.TIPS_RATIO = 0.042f;
        this.TIPS_VERTICAL_YRATIO = 0.01775f;
        this.TIPS_VERTICAL_BOTTOM_YRATIO = 0.06275f;
        this.TIPS_HORIZONTAL_XRatio = 0.034f;
        this.TIPS_HORIZONTAL_YRatio = 0.085f;
        this.TIPS_SPLITMODE_SCALE = 1.5f;
        this.SPLIT_LEASH_CORNER = 44.0f;
        this.mRecorder = new OplusDragZoomPhoneAnimationStateRecorder();
        this.mHandler = new Handler(OplusZoomAnimationControlThread.getInstance().getLooper()) { // from class: com.oplus.zoom.draganimation.OplusDragZoomPhoneAnimationManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    if (OplusDragZoomPhoneAnimationManager.this.allowEnterSplitMode()) {
                        OplusDragZoomPhoneAnimationManager.this.mRecorder.startGestureAnimation();
                    }
                } else if (i == 1) {
                    OplusDragZoomPhoneAnimationManager.this.mRecorder.transferToState(((Integer) message.obj).intValue());
                } else {
                    if (i != 2) {
                        return;
                    }
                    OplusDragZoomPhoneAnimationManager.this.mRecorder.finishGestureAnimation();
                }
            }
        };
    }

    private void removeChangeMessage() {
        if (this.mHandler.hasMessages(0)) {
            this.mHandler.removeMessages(0);
        }
        if (this.mHandler.hasMessages(1, 3)) {
            this.mHandler.removeMessages(1, 3);
        }
        if (this.mHandler.hasMessages(1, 5)) {
            this.mHandler.removeMessages(1, 5);
        }
        if (this.mHandler.hasMessages(1, 7)) {
            this.mHandler.removeMessages(1, 7);
        }
        if (this.mHandler.hasMessages(1, 9)) {
            this.mHandler.removeMessages(1, 9);
        }
        if (this.mHandler.hasMessages(1, 11)) {
            this.mHandler.removeMessages(1, 11);
        }
    }

    private void transferAnimationState(int i, int i2) {
        this.mRecorder.setDragState(false);
        if (this.mScreenVerticalState) {
            int i3 = this.mTopDistance;
            if ((i2 <= i3 || this.mBottomDistance <= i2) && !this.mAllReadyInHotArea) {
                this.mAllReadyInHotArea = true;
                if (this.mRecorder.getCurrentAnimationState() != 0 || this.mHandler.hasMessages(0)) {
                    return;
                }
                Message messageObtainMessage = this.mHandler.obtainMessage();
                messageObtainMessage.what = 0;
                this.mHandler.sendMessageDelayed(messageObtainMessage, 300L);
                return;
            }
            if (i3 >= i2 || i2 >= this.mBottomDistance || !this.mAllReadyInHotArea || this.mRecorder.getCurrentAnimationState() < 2) {
                return;
            }
            this.mAllReadyInHotArea = false;
            if (this.mHandler.hasMessages(0)) {
                this.mHandler.removeMessages(0);
            }
            if (this.mHandler.hasMessages(1, 3)) {
                return;
            }
            Message messageObtainMessage2 = this.mHandler.obtainMessage();
            messageObtainMessage2.what = 1;
            messageObtainMessage2.obj = 3;
            this.mHandler.sendMessage(messageObtainMessage2);
            return;
        }
        int i4 = this.mLeftDistance;
        if ((i <= i4 || this.mRightDistance <= i) && !this.mAllReadyInHotArea) {
            this.mAllReadyInHotArea = true;
            if (this.mRecorder.getCurrentAnimationState() != 0 || this.mHandler.hasMessages(0)) {
                return;
            }
            Message messageObtainMessage3 = this.mHandler.obtainMessage();
            messageObtainMessage3.what = 0;
            this.mHandler.sendMessageDelayed(messageObtainMessage3, 300L);
            return;
        }
        if (i4 >= i || i >= this.mRightDistance || !this.mAllReadyInHotArea || this.mRecorder.getCurrentAnimationState() < 2) {
            return;
        }
        this.mAllReadyInHotArea = false;
        if (this.mHandler.hasMessages(0)) {
            this.mHandler.removeMessages(0);
        }
        if (this.mHandler.hasMessages(1, 3)) {
            return;
        }
        Message messageObtainMessage4 = this.mHandler.obtainMessage();
        messageObtainMessage4.what = 1;
        messageObtainMessage4.obj = 3;
        this.mHandler.sendMessage(messageObtainMessage4);
    }

    @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager
    public OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder getZoomAnimationStateRecorder() {
        return this.mRecorder;
    }

    @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager
    public void handleEvent(MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        this.mRecorder.setMovePosition(rawX, rawY);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 2) {
            transferAnimationState(rawX, rawY);
        } else if (actionMasked == 1 || actionMasked == 3) {
            handleUpEvent(rawX, rawY);
        }
    }

    @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager
    public void handleUpEvent(int i, int i2) {
        int currentAnimationState = this.mRecorder.getCurrentAnimationState();
        KeyguardService$$ExternalSyntheticOutline0.m(currentAnimationState, "handle ACTION_UP, now state:", TAG);
        this.mAllReadyInHotArea = false;
        this.mAlreadyAnalysisSplitEnable = false;
        removeChangeMessage();
        if (!this.mRecorder.getDragState() && currentAnimationState != 0 && currentAnimationState != 1) {
            Message messageObtainMessage = this.mHandler.obtainMessage();
            if (currentAnimationState == 5 || currentAnimationState == 6 || currentAnimationState == 7 || currentAnimationState == 8 || currentAnimationState == 9 || currentAnimationState == 10 || currentAnimationState == 11 || currentAnimationState == 12) {
                this.mRecorder.mLastMoveToSplit = true;
            }
            messageObtainMessage.what = 2;
            this.mHandler.sendMessage(messageObtainMessage);
        }
        this.mRecorder.setDragState(true);
    }

    @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager
    public void initDisplayInfo(int i, int i2) {
        super.initDisplayInfo(i, i2);
        int i3 = this.mScreenHeight;
        int i4 = (int) (i3 * CHANGE_REGION_RATIO_PHONE);
        this.mTopDistance = i4;
        this.mBottomDistance = i3 - i4;
        int i5 = this.mScreenWidth;
        int i6 = (int) (i5 * CHANGE_REGION_RATIO_PHONE);
        this.mLeftDistance = i6;
        this.mRightDistance = i5 - i6;
        this.mVerticalShift = (int) (i3 * 0.075f);
        int i7 = (int) (i3 * 0.1f);
        this.mVerticalShiftBootom = i7;
        int i8 = (int) (i5 * 0.09f);
        this.mHorizontalShift = i8;
        if (!this.mScreenVerticalState) {
            i7 = i8;
        }
        this.mTotalShift = i7;
        this.mRecorder.setCurrentAnimationState(0);
        this.mRecorder.setDragState(false);
    }

    @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager
    public boolean isInChangeState() {
        return false;
    }
}
