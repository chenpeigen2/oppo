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
import android.view.animation.LinearInterpolator;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager;
import com.oplus.zoom.zoomstate.ZoomStateManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusDragZoomTabletAnimationManager extends OplusDragZoomBaseAnimationManager {
    private static final float CORNER_RADIUS = 33.0f;
    private static final float HORIZONTAL_CHANGE_RATIO = 0.026f;
    private static final float HORIZONTAL_REMIND_RATIO = 0.132f;
    private static final float SPLIT_CHILD_CORNER_RADIUS = 33.0f;
    private static final int SPLIT_DIFF = 20;
    private static final float STABLE_HEIGHT_PROPORTION = 0.316f;
    private static final float STABLE_WIDTH_PROPORTION = 0.527f;
    private static final String TAG = "OplusDragZoomTabletAnimationManager";
    private static final float TIPS_EDGE_DISTANCE_RATIO = 0.004f;
    private static final float TIPS_HEIGHT_RATIO = 0.03f;
    private static final float TIPS_WIDTH_RATIO = 0.0348f;
    private static final float TOTAL_FULL_WINDOW_SHIFT_RATIO = 0.0264f;
    private static final float VERTICAL_CHANGE_RATIO = 0.026f;
    private static final float VERTICAL_REMIND_RATIO = 0.132f;
    private static final float ZOOM_CORNER_RADIUS = 40.0f;
    private float mLeftOrTopChildScale;
    private float mRightOrBottomChildScale;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class OplusDragZoomTabletAnimationStateRecorder extends OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder {
        private OplusTabletDragZoomAnimationOperation mAnimationOperation;
        private int mBottomPosition;
        private float mCurrentTotalCornerRadius;
        private Rect mCurrentTotalCrop;
        private Rect mCurrentZoomCrop;
        private float mCurrentZoomScale;
        private Rect mFullBottomCrop;
        private Rect mFullTopCrop;
        private Rect mInitialTotalCrop;
        private float mMainCurrentDimAlpha;
        private float mMainCurrentScale;
        private Rect mMainLeashCurrentRect;
        private Point mMainLeashPosition;
        private SurfaceControl mRootSplitSurface;
        private float mSideCurrentDimAlpha;
        private float mSideCurrentScale;
        private Rect mSideLeashCurrentRect;
        private Point mSideLeashPosition;
        private int mTopPosition;
        private Point mTotalLeashPosition;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class OplusTabletDragZoomAnimationOperation extends OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder.OplusDragZoomAnimationOperation {
            public OplusTabletDragZoomAnimationOperation(OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder oplusDragZoomAnimationStateRecorder) {
                super(oplusDragZoomAnimationStateRecorder);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void adjustSurfaceStateForSplitChildLeash(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, float f, float f2, float f3, boolean z) {
                Rect rect;
                float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f, f2, f3, f2);
                OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder = OplusDragZoomTabletAnimationStateRecorder.this;
                if (z) {
                    rect = oplusDragZoomTabletAnimationStateRecorder.mSideLeashInitialRect;
                    oplusDragZoomTabletAnimationStateRecorder.mSideCurrentScale = fM;
                } else {
                    rect = oplusDragZoomTabletAnimationStateRecorder.mMainLeashInitialRect;
                    oplusDragZoomTabletAnimationStateRecorder.mMainCurrentScale = fM;
                }
                float f4 = 1.0f - fM;
                float fWidth = (rect.width() * f4) / 2.0f;
                float fHeight = (rect.height() * f4) / 2.0f;
                float f5 = f4 / (1.0f - ((!(z && OplusDragZoomTabletAnimationStateRecorder.this.mIsSideOnLeftOrTop) && (z || OplusDragZoomTabletAnimationStateRecorder.this.mIsSideOnLeftOrTop)) ? OplusDragZoomTabletAnimationManager.this.mRightOrBottomChildScale : OplusDragZoomTabletAnimationManager.this.mLeftOrTopChildScale));
                OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setMatrix(surfaceControl, fM, 0.0f, 0.0f, fM).setPosition(surfaceControl, fWidth, fHeight).setCornerRadius(surfaceControl, 33.0f * f5).setAlpha(surfaceControl2, 0.5f * f5);
            }

            public void prepareNextAnimation(final float f, final float f2, final float f3, final Rect rect, final Rect rect2, final float f4, final float f5, final float f6, final float f7, final Rect rect3, final Rect rect4, final float f8, final Point point, final Point point2, final float f9, final float f10, final float f11, final float f12, final float f13, final float f14, final float f15, final Rect rect5, final Rect rect6, final float f16, final float f17, final float f18, final float f19, final float f20, final float f21, final float f22, final Point point3, final Point point4, final float f23, final float f24, int i, final int i2) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f24);
                this.mNextTransferAnimation = valueAnimatorOfFloat;
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.zoom.draganimation.OplusDragZoomTabletAnimationManager.OplusDragZoomTabletAnimationStateRecorder.OplusTabletDragZoomAnimationOperation.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() / f24;
                        if (f3 != 0.0f) {
                            float f25 = f;
                            float f26 = f2;
                            float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f25, f26, fFloatValue, f26);
                            OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder = OplusDragZoomTabletAnimationStateRecorder.this;
                            oplusDragZoomTabletAnimationStateRecorder.mCurrentZoomDimAlpha = fM;
                            OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setAlpha(oplusDragZoomTabletAnimationStateRecorder.mZoomDimSurface, fM);
                        }
                        if (f4 != 0.0f) {
                            int iWidth = (int) (((rect.width() - rect2.width()) * fFloatValue) + rect2.width());
                            Rect rect7 = new Rect((OplusDragZoomTabletAnimationStateRecorder.this.mInitialZoomCrop.width() - iWidth) / 2, 0, (OplusDragZoomTabletAnimationStateRecorder.this.mInitialZoomCrop.width() + iWidth) / 2, (int) (((rect.height() - rect2.height()) * fFloatValue) + rect2.height()));
                            OplusDragZoomTabletAnimationStateRecorder.this.mCurrentZoomCrop.set(rect7);
                            OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder2 = OplusDragZoomTabletAnimationStateRecorder.this;
                            OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setWindowCrop(oplusDragZoomTabletAnimationStateRecorder2.mDragZoomSurface, oplusDragZoomTabletAnimationStateRecorder2.mCurrentZoomCrop);
                            OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder3 = OplusDragZoomTabletAnimationStateRecorder.this;
                            SurfaceControl surfaceControl = oplusDragZoomTabletAnimationStateRecorder3.mZoomDimSurface;
                            float f27 = oplusDragZoomTabletAnimationStateRecorder3.mCurrentZoomDimScale;
                            float f28 = oplusDragZoomTabletAnimationStateRecorder3.mCurrentZoomScale;
                            OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder4 = OplusDragZoomTabletAnimationStateRecorder.this;
                            oplusDragZoomTabletAnimationStateRecorder3.adjustDimPosition(surfaceControl, f27, f28, oplusDragZoomTabletAnimationStateRecorder4.mCurrentZoomDimCrop, rect7, oplusDragZoomTabletAnimationStateRecorder4.mInitialZoomCrop, OplusDragZoomTabletAnimationManager.this.mAnimationTransaction);
                        }
                        if (f7 != 0.0f) {
                            float f29 = f5;
                            float f30 = f6;
                            float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f29, f30, fFloatValue, f30);
                            OplusDragZoomTabletAnimationStateRecorder.this.mCurrentTotalCornerRadius = fM2;
                            OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder5 = OplusDragZoomTabletAnimationStateRecorder.this;
                            OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setCornerRadius(oplusDragZoomTabletAnimationStateRecorder5.mTotalAinmationSurface, fM2);
                        }
                        if (f8 != 0.0f) {
                            Rect rect8 = new Rect();
                            Rect rect9 = rect3;
                            int i3 = rect9.left;
                            Rect rect10 = rect4;
                            int i4 = (int) (((i3 - r6) * fFloatValue) + rect10.left);
                            int i5 = rect9.right;
                            int i6 = (int) (((i5 - r7) * fFloatValue) + rect10.right);
                            int i7 = rect9.top;
                            int i8 = rect10.top;
                            int i9 = rect9.bottom;
                            rect8.set(i4, (int) (((i7 - i8) * fFloatValue) + i8), i6, (int) (((i9 - r5) * fFloatValue) + rect10.bottom));
                            OplusDragZoomTabletAnimationStateRecorder.this.mCurrentTotalCrop.set(rect8);
                            OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder6 = OplusDragZoomTabletAnimationStateRecorder.this;
                            OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setWindowCrop(oplusDragZoomTabletAnimationStateRecorder6.mTotalAinmationSurface, rect8);
                        }
                        if (f9 != 0.0f) {
                            Point point5 = point;
                            int i10 = point5.x;
                            Point point6 = point2;
                            int i11 = ((int) ((i10 - r5) * fFloatValue)) + point6.x;
                            int i12 = point5.y;
                            int i13 = ((int) ((i12 - r4) * fFloatValue)) + point6.y;
                            OplusDragZoomTabletAnimationStateRecorder.this.mTotalLeashPosition.set(i11, i13);
                            OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder7 = OplusDragZoomTabletAnimationStateRecorder.this;
                            OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setPosition(oplusDragZoomTabletAnimationStateRecorder7.mTotalAinmationSurface, i11, i13);
                        }
                        if (f12 != 0.0f) {
                            OplusTabletDragZoomAnimationOperation oplusTabletDragZoomAnimationOperation = OplusTabletDragZoomAnimationOperation.this;
                            OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder8 = OplusDragZoomTabletAnimationStateRecorder.this;
                            oplusTabletDragZoomAnimationOperation.adjustSurfaceStateForSplitChildLeash(oplusDragZoomTabletAnimationStateRecorder8.mSideTopLeashSurface, oplusDragZoomTabletAnimationStateRecorder8.mSideDimSurface, f10, f11, fFloatValue, true);
                        }
                        if (f15 != 0.0f) {
                            OplusTabletDragZoomAnimationOperation oplusTabletDragZoomAnimationOperation2 = OplusTabletDragZoomAnimationOperation.this;
                            OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder9 = OplusDragZoomTabletAnimationStateRecorder.this;
                            oplusTabletDragZoomAnimationOperation2.adjustSurfaceStateForSplitChildLeash(oplusDragZoomTabletAnimationStateRecorder9.mMainTopLeashSurface, oplusDragZoomTabletAnimationStateRecorder9.mMainDimSurface, f13, f14, fFloatValue, false);
                        }
                        if (f16 != 0.0f) {
                            Rect rect11 = rect5;
                            int i14 = rect11.left;
                            Rect rect12 = rect6;
                            int i15 = (int) (((i14 - r5) * fFloatValue) + rect12.left);
                            int i16 = rect11.right;
                            int i17 = (int) (((i16 - r6) * fFloatValue) + rect12.right);
                            int i18 = rect11.top;
                            int i19 = rect12.top;
                            int i20 = rect11.bottom;
                            Rect rect13 = new Rect(i15, (int) (((i18 - i19) * fFloatValue) + i19), i17, (int) (((i20 - r4) * fFloatValue) + rect12.bottom));
                            OplusDragZoomTabletAnimationStateRecorder.this.mCurrentFullCrop.set(rect13);
                            OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder10 = OplusDragZoomTabletAnimationStateRecorder.this;
                            OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setWindowCrop(oplusDragZoomTabletAnimationStateRecorder10.mDragFullSurface, rect13);
                            OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder11 = OplusDragZoomTabletAnimationStateRecorder.this;
                            oplusDragZoomTabletAnimationStateRecorder11.adjustDimPosition(oplusDragZoomTabletAnimationStateRecorder11.mFullDimSurface, 1.0f, 1.0f, oplusDragZoomTabletAnimationStateRecorder11.mCurrentFullDimCrop, rect13, oplusDragZoomTabletAnimationStateRecorder11.mInitialFullCrop, OplusDragZoomTabletAnimationManager.this.mAnimationTransaction);
                        }
                        if (f19 != 0.0f) {
                            float f31 = f17;
                            float f32 = f18;
                            float fM3 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f31, f32, fFloatValue, f32);
                            OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder12 = OplusDragZoomTabletAnimationStateRecorder.this;
                            oplusDragZoomTabletAnimationStateRecorder12.mCurrentFullDimAlpha = fM3;
                            OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setAlpha(oplusDragZoomTabletAnimationStateRecorder12.mFullDimSurface, fM3);
                        }
                        if (f22 != 0.0f) {
                            float f33 = f20;
                            float f34 = f21;
                            float fM4 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f33, f34, fFloatValue, f34);
                            OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder13 = OplusDragZoomTabletAnimationStateRecorder.this;
                            oplusDragZoomTabletAnimationStateRecorder13.mCurrentFullCorner = fM4;
                            OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setCornerRadius(oplusDragZoomTabletAnimationStateRecorder13.mDragFullSurface, fM4);
                        }
                        if (f23 != 0.0f) {
                            Point point7 = point3;
                            int i21 = point7.x;
                            Point point8 = point4;
                            int i22 = ((int) ((i21 - r4) * fFloatValue)) + point8.x;
                            int i23 = point7.y;
                            int i24 = ((int) ((i23 - r3) * fFloatValue)) + point8.y;
                            OplusDragZoomTabletAnimationStateRecorder.this.mCurrentFullPosition.set(i22, i24);
                            OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder14 = OplusDragZoomTabletAnimationStateRecorder.this;
                            OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setPosition(oplusDragZoomTabletAnimationStateRecorder14.mDragFullSurface, i22, i24);
                        }
                        OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.apply();
                    }
                });
                this.mNextTransferAnimation.setDuration(i);
                this.mNextTransferAnimation.setInterpolator(new LinearInterpolator());
                this.mNextTransferAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.zoom.draganimation.OplusDragZoomTabletAnimationManager.OplusDragZoomTabletAnimationStateRecorder.OplusTabletDragZoomAnimationOperation.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(i2, OplusDragZoomTabletAnimationManager.TAG, new StringBuilder("### transferAnimation Cancel:"));
                        OplusDragZoomTabletAnimationStateRecorder.this.mCancleCurrentAnimation = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(i2, OplusDragZoomTabletAnimationManager.TAG, new StringBuilder("### animation end to:"));
                        if (OplusDragZoomTabletAnimationStateRecorder.this.mCancleCurrentAnimation) {
                            return;
                        }
                        StringBuilder sb = new StringBuilder("### transferAnimation normal end to:");
                        sb.append(i2 - 1);
                        Slog.d(OplusDragZoomTabletAnimationManager.TAG, sb.toString());
                        OplusDragZoomTabletAnimationStateRecorder.this.setCurrentAnimationState(i2 - 1);
                        OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder = OplusDragZoomTabletAnimationStateRecorder.this;
                        if (oplusDragZoomTabletAnimationStateRecorder.mCurrentAnimationState == 3) {
                            if (!OplusDragZoomTabletAnimationManager.this.isInRemindMode() || OplusDragZoomTabletAnimationStateRecorder.this.getDragState()) {
                                OplusDragZoomTabletAnimationStateRecorder.this.finishDragAnimationUnCheck();
                                return;
                            }
                            return;
                        }
                        if (oplusDragZoomTabletAnimationStateRecorder.getDragState()) {
                            OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder2 = OplusDragZoomTabletAnimationStateRecorder.this;
                            int i3 = oplusDragZoomTabletAnimationStateRecorder2.mCurrentAnimationState;
                            if (i3 == 13 || i3 == 15 || i3 == 17 || i3 == 19) {
                                oplusDragZoomTabletAnimationStateRecorder2.transferToSplit(i3);
                            } else if (i3 == 5 || i3 == 7 || i3 == 9 || i3 == 11) {
                                oplusDragZoomTabletAnimationStateRecorder2.transferToNormal(i3);
                            }
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        StringBuilder sb = new StringBuilder("### transferAnimation start:");
                        sb.append(i2);
                        sb.append(" gestureStae:");
                        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(OplusDragZoomTabletAnimationStateRecorder.this.mCurrentAnimationState, OplusDragZoomTabletAnimationManager.TAG, sb);
                        if (OplusDragZoomTabletAnimationStateRecorder.this.mCurrentAnimationState == 0) {
                            onAnimationCancel(null);
                        }
                    }
                });
            }
        }

        public OplusDragZoomTabletAnimationStateRecorder() {
            super();
            this.mCurrentZoomCrop = new Rect();
            this.mFullTopCrop = new Rect();
            this.mFullBottomCrop = new Rect();
            this.mInitialTotalCrop = new Rect();
            this.mCurrentTotalCrop = new Rect();
            this.mTotalLeashPosition = new Point();
            this.mCurrentTotalCornerRadius = 0.0f;
            this.mSideLeashCurrentRect = new Rect();
            this.mSideLeashPosition = new Point();
            this.mMainLeashCurrentRect = new Rect();
            this.mMainLeashPosition = new Point();
            this.mAnimationOperation = new OplusTabletDragZoomAnimationOperation(this);
        }

        private void drawTotalDimSurface(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, int i, int i2) {
            Picture picture = new Picture();
            Canvas canvasBeginRecording = picture.beginRecording(i, i2);
            OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager = OplusDragZoomTabletAnimationManager.this;
            Drawable drawable = oplusDragZoomTabletAnimationManager.mScreenVerticalState ? oplusDragZoomTabletAnimationManager.mContext.getDrawable(R.drawable.oplus_zoom_to_split_tablet_vertical) : oplusDragZoomTabletAnimationManager.mContext.getDrawable(R.drawable.oplus_zoom_to_split_tablet);
            boolean z = OplusDragZoomTabletAnimationManager.this.mScreenVerticalState;
            int i3 = (int) ((z ? r1.mScreenWidth : r1.mScreenHeight) * OplusDragZoomTabletAnimationManager.TIPS_WIDTH_RATIO);
            int i4 = (int) ((z ? r1.mScreenWidth : r1.mScreenHeight) * OplusDragZoomTabletAnimationManager.TIPS_HEIGHT_RATIO);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            if (drawable != null) {
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
            }
            boolean z2 = OplusDragZoomTabletAnimationManager.this.mScreenVerticalState;
            float f = (z2 ? r12.mScreenHeight : r12.mScreenWidth) * OplusDragZoomTabletAnimationManager.TIPS_EDGE_DISTANCE_RATIO;
            if (z2) {
                canvasBeginRecording.drawBitmap(bitmapCreateBitmap, (r12.mScreenWidth - i3) / 2, f, (Paint) null);
                OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager2 = OplusDragZoomTabletAnimationManager.this;
                canvasBeginRecording.drawBitmap(bitmapCreateBitmap, (oplusDragZoomTabletAnimationManager2.mScreenWidth - i3) / 2, (oplusDragZoomTabletAnimationManager2.mScreenHeight - f) - i4, (Paint) null);
            } else {
                canvasBeginRecording.drawBitmap(bitmapCreateBitmap, f, (r12.mScreenHeight - i4) / 2, (Paint) null);
                OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager3 = OplusDragZoomTabletAnimationManager.this;
                canvasBeginRecording.drawBitmap(bitmapCreateBitmap, (oplusDragZoomTabletAnimationManager3.mScreenWidth - f) - i3, (oplusDragZoomTabletAnimationManager3.mScreenHeight - i4) / 2, (Paint) null);
            }
            picture.endRecording();
            transaction.setBuffer(surfaceControl, GraphicBuffer.createFromHardwareBuffer(Bitmap.createBitmap(picture).getHardwareBuffer()));
            transaction.setColorSpace(surfaceControl, ColorSpace.get(ColorSpace.Named.SRGB));
        }

        private int getDividePosition(Rect rect, Rect rect2, boolean z) {
            return OplusDragZoomTabletAnimationManager.this.mScreenVerticalState ? z ? rect.bottom : rect2.bottom : z ? rect.right : rect2.right;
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
            OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.apply();
            ReflectionHelper.OplusSplitScreenManager_maintainSplitToZoomTaskState(this.mIsSplitMode ? this.mRootSplitId : this.mFullTaskId, true);
            return true;
        }

        private boolean initialDragAnimationSurface() throws PackageManager.NameNotFoundException {
            this.mZoomTopTaskId = OplusDragZoomTabletAnimationManager.this.mStateManager.getTopVisibleTaskId();
            this.mDragZoomSurface = OplusDragZoomTabletAnimationManager.this.mStateManager.getRootLeash();
            this.mInitialZoomCrop.set(OplusDragZoomTabletAnimationManager.this.mStateManager.getCurrentBound());
            this.mCurrentZoomCrop.set(this.mInitialZoomCrop);
            float currentScale = OplusDragZoomTabletAnimationManager.this.mStateManager.getCurrentScale();
            this.mInitialZoomScale = currentScale;
            this.mCurrentZoomScale = currentScale;
            this.mCurrentZoomDimCrop.set(0, 0, Math.max(this.mInitialZoomCrop.width(), OplusDragZoomTabletAnimationManager.this.mScreenWidth), Math.max(this.mInitialZoomCrop.height(), OplusDragZoomTabletAnimationManager.this.mScreenHeight));
            this.mCurrentZoomDimScale = 1.0f / this.mCurrentZoomScale;
            this.mCurrentZoomDimAlpha = 0.0f;
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(OplusDragZoomTabletAnimationManager.this.mSurfaceSession).setParent(this.mDragZoomSurface).setBufferSize(this.mCurrentZoomDimCrop.width(), this.mCurrentZoomDimCrop.height()).setFormat(-3).setName("drag-dim:" + OplusDragZoomTabletAnimationManager.this.mStateManager.getZoomTaskInfo().taskId).setCallsite("initialDragAnimationSurface").setHidden(false).build();
            this.mZoomDimSurface = surfaceControlBuild;
            SurfaceControl.Transaction alpha = OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setLayer(surfaceControlBuild, Integer.MAX_VALUE).setAlpha(this.mZoomDimSurface, this.mCurrentZoomDimAlpha);
            SurfaceControl surfaceControl = this.mZoomDimSurface;
            float f = this.mCurrentZoomDimScale;
            alpha.setScale(surfaceControl, f, f);
            adjustDimPosition(this.mZoomDimSurface, this.mCurrentZoomDimScale, this.mCurrentZoomScale, this.mCurrentZoomDimCrop, this.mCurrentZoomCrop, this.mInitialZoomCrop, OplusDragZoomTabletAnimationManager.this.mAnimationTransaction);
            if (OplusDragZoomTabletAnimationManager.this.mStateManager.getChildTaskInfo(this.mZoomTopTaskId) == null) {
                return false;
            }
            OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager = OplusDragZoomTabletAnimationManager.this;
            oplusDragZoomTabletAnimationManager.initIconDimSurface(oplusDragZoomTabletAnimationManager.mAnimationTransaction, this.mCurrentZoomDimCrop.width(), this.mCurrentZoomDimCrop.height(), this.mZoomDimSurface, OplusDragZoomBaseAnimationManager.getTopAppPackageName(OplusDragZoomTabletAnimationManager.this.mStateManager.getChildTaskInfo(this.mZoomTopTaskId)), OplusDragZoomTabletAnimationManager.this.mContext.getResources().getConfiguration().uiMode, true);
            return false;
        }

        private boolean initialFullAnimationSurface() {
            Rect rect = this.mInitialFullCrop;
            OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager = OplusDragZoomTabletAnimationManager.this;
            rect.set(0, 0, oplusDragZoomTabletAnimationManager.mScreenWidth, oplusDragZoomTabletAnimationManager.mScreenHeight);
            this.mCurrentFullCrop.set(this.mInitialFullCrop);
            this.mCurrentFullDimCrop.set(this.mCurrentFullCrop);
            this.mLeftPosition = 0;
            OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager2 = OplusDragZoomTabletAnimationManager.this;
            int i = oplusDragZoomTabletAnimationManager2.mScreenWidth;
            int i2 = oplusDragZoomTabletAnimationManager2.mDividerSize;
            this.mRightPosition = (i + i2) / 2;
            this.mTopPosition = 0;
            int i3 = oplusDragZoomTabletAnimationManager2.mScreenHeight;
            this.mBottomPosition = (i3 + i2) / 2;
            this.mFullLeftCrop.set(0, 0, (i - i2) / 2, i3);
            Rect rect2 = this.mFullRightCrop;
            int i4 = this.mRightPosition;
            OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager3 = OplusDragZoomTabletAnimationManager.this;
            rect2.set(i4, 0, oplusDragZoomTabletAnimationManager3.mScreenWidth, oplusDragZoomTabletAnimationManager3.mScreenHeight);
            Rect rect3 = this.mFullTopCrop;
            int i5 = this.mTopPosition;
            OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager4 = OplusDragZoomTabletAnimationManager.this;
            rect3.set(0, i5, oplusDragZoomTabletAnimationManager4.mScreenWidth, (oplusDragZoomTabletAnimationManager4.mScreenHeight - oplusDragZoomTabletAnimationManager4.mDividerSize) / 2);
            Rect rect4 = this.mFullBottomCrop;
            int i6 = this.mBottomPosition;
            OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager5 = OplusDragZoomTabletAnimationManager.this;
            rect4.set(0, i6, oplusDragZoomTabletAnimationManager5.mScreenWidth, oplusDragZoomTabletAnimationManager5.mScreenHeight);
            return false;
        }

        private boolean initialMainSurface() {
            this.mMainSurface = null;
            this.mMainTopSurface = null;
            this.mMainCurrentCornerRadius = 0.0f;
            this.mMainLeashInitialRect.set(0, 0, OplusDragZoomTabletAnimationManager.this.mSplitScreenController.getMainRect().width(), OplusDragZoomTabletAnimationManager.this.mSplitScreenController.getMainRect().height());
            this.mMainLeashCurrentRect.set(this.mMainLeashInitialRect);
            this.mMainLeashPosition.set(0, 0);
            this.mMainTopTaskInfo = null;
            return false;
        }

        private boolean initialSideSurface() {
            this.mSideSurface = null;
            this.mSideTopSurface = null;
            this.mSideCurrentCornerRadius = 0.0f;
            if (OplusDragZoomTabletAnimationManager.this.mSplitScreenController.getSideRect().left == 0 && OplusDragZoomTabletAnimationManager.this.mSplitScreenController.getSideRect().top == 0) {
                this.mIsSideOnLeftOrTop = true;
            }
            this.mSideLeashInitialRect.set(0, 0, OplusDragZoomTabletAnimationManager.this.mSplitScreenController.getSideRect().width(), OplusDragZoomTabletAnimationManager.this.mSplitScreenController.getSideRect().height());
            this.mSideLeashCurrentRect.set(this.mSideLeashInitialRect);
            this.mSideLeashPosition.set(0, 0);
            this.mSideTopTaskInfo = null;
            return false;
        }

        private boolean initialSplitAnimationSurface() {
            return initialTotalSurface() && initialSideSurface() && initialMainSurface();
        }

        private void initialTotalAnimationSurface() {
            OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager = OplusDragZoomTabletAnimationManager.this;
            int i = oplusDragZoomTabletAnimationManager.mScreenHeight;
            int i2 = oplusDragZoomTabletAnimationManager.mScreenWidth;
            int i3 = (int) ((i > i2 ? i : i2) * 0.1f);
            SurfaceControl.Builder builder = new SurfaceControl.Builder(OplusDragZoomTabletAnimationManager.this.mSurfaceSession);
            OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager2 = OplusDragZoomTabletAnimationManager.this;
            SurfaceControl surfaceControlBuild = builder.setBufferSize(oplusDragZoomTabletAnimationManager2.mScreenWidth, oplusDragZoomTabletAnimationManager2.mScreenHeight).setFormat(-3).setName("total-animation-dim").setCallsite("initialTotalAnimationSurface").setHidden(false).build();
            this.mTotalDimSurface = surfaceControlBuild;
            OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager3 = OplusDragZoomTabletAnimationManager.this;
            oplusDragZoomTabletAnimationManager3.mSplitScreenController.attachToDisplayArea(0, surfaceControlBuild, oplusDragZoomTabletAnimationManager3.mAnimationTransaction);
            boolean z = this.mIsSplitMode;
            OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager4 = OplusDragZoomTabletAnimationManager.this;
            if (z) {
                oplusDragZoomTabletAnimationManager4.mAnimationTransaction.setRelativeLayer(this.mTotalDimSurface, this.mTotalAinmationSurface, -1);
            } else {
                oplusDragZoomTabletAnimationManager4.mAnimationTransaction.setRelativeLayer(this.mTotalDimSurface, this.mDragFullSurface, -1);
            }
            OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setBackgroundBlurRadius(this.mTotalDimSurface, i3).setAlpha(this.mTotalDimSurface, 0.5f);
            OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager5 = OplusDragZoomTabletAnimationManager.this;
            oplusDragZoomTabletAnimationManager5.initDimSurfaceBuffer(oplusDragZoomTabletAnimationManager5.mAnimationTransaction, this.mTotalDimSurface, oplusDragZoomTabletAnimationManager5.mScreenWidth, oplusDragZoomTabletAnimationManager5.mScreenHeight, -16777216);
            if (OplusDragZoomTabletAnimationManager.this.isInRemindMode()) {
                OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager6 = OplusDragZoomTabletAnimationManager.this;
                drawTotalDimSurface(oplusDragZoomTabletAnimationManager6.mAnimationTransaction, this.mTotalDimSurface, oplusDragZoomTabletAnimationManager6.mScreenWidth, oplusDragZoomTabletAnimationManager6.mScreenHeight);
            }
        }

        private boolean initialTotalSurface() {
            Rect rect = this.mInitialTotalCrop;
            OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager = OplusDragZoomTabletAnimationManager.this;
            rect.set(0, 0, oplusDragZoomTabletAnimationManager.mScreenWidth, oplusDragZoomTabletAnimationManager.mScreenHeight);
            this.mCurrentTotalCrop.set(this.mInitialTotalCrop);
            this.mTotalLeashPosition.set(0, 0);
            this.mRootSplitSurface = null;
            return false;
        }

        private void startHideDimAnimation() {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.zoom.draganimation.OplusDragZoomTabletAnimationManager.OplusDragZoomTabletAnimationStateRecorder.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder = OplusDragZoomTabletAnimationStateRecorder.this;
                    if (!oplusDragZoomTabletAnimationStateRecorder.mIsSplitMode) {
                        OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setAlpha(oplusDragZoomTabletAnimationStateRecorder.mFullDimSurface, 1.0f - fFloatValue);
                    }
                    OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder2 = OplusDragZoomTabletAnimationStateRecorder.this;
                    OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setAlpha(oplusDragZoomTabletAnimationStateRecorder2.mZoomDimSurface, 1.0f - fFloatValue).apply();
                }
            });
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.zoom.draganimation.OplusDragZoomTabletAnimationManager.OplusDragZoomTabletAnimationStateRecorder.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    Slog.d(OplusDragZoomTabletAnimationManager.TAG, "### dimAnimator Cancel");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    Slog.d(OplusDragZoomTabletAnimationManager.TAG, "### dimAnimator end");
                    SurfaceControl surfaceControl = OplusDragZoomTabletAnimationStateRecorder.this.mZoomTopSurface;
                    if (surfaceControl != null && surfaceControl.isValid()) {
                        OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder = OplusDragZoomTabletAnimationStateRecorder.this;
                        OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setCornerRadius(oplusDragZoomTabletAnimationStateRecorder.mZoomTopSurface, 0.0f).setWindowCrop(OplusDragZoomTabletAnimationStateRecorder.this.mZoomTopSurface, null).apply();
                    }
                    OplusDragZoomTabletAnimationStateRecorder.this.finishDragAnimationUnCheck();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(OplusDragZoomTabletAnimationStateRecorder.this.mCurrentAnimationState, OplusDragZoomTabletAnimationManager.TAG, new StringBuilder("### start dimAnimator gestureStae:"));
                }
            });
            valueAnimatorOfFloat.start();
        }

        private void startTransferToNormalAnimation(final Rect rect, final Rect rect2, final Point point, final Point point2) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.zoom.draganimation.OplusDragZoomTabletAnimationManager.OplusDragZoomTabletAnimationStateRecorder.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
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
                    Point point3 = point;
                    int i9 = point3.x;
                    Point point4 = point2;
                    float f = ((i9 - r7) * fFloatValue) + point4.x;
                    int i10 = point3.y;
                    float f2 = ((i10 - r6) * fFloatValue) + point4.y;
                    Rect rect5 = new Rect(i2, i4, i6, i8);
                    OplusDragZoomTabletAnimationStateRecorder oplusDragZoomTabletAnimationStateRecorder = OplusDragZoomTabletAnimationStateRecorder.this;
                    SurfaceControl surfaceControl = oplusDragZoomTabletAnimationStateRecorder.mIsSplitMode ? oplusDragZoomTabletAnimationStateRecorder.mTotalAinmationSurface : oplusDragZoomTabletAnimationStateRecorder.mDragFullSurface;
                    if (surfaceControl == null || !surfaceControl.isValid()) {
                        return;
                    }
                    OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setWindowCrop(surfaceControl, rect5).setPosition(surfaceControl, f, f2);
                    OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.apply();
                }
            });
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.zoom.draganimation.OplusDragZoomTabletAnimationManager.OplusDragZoomTabletAnimationStateRecorder.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    Slog.d(OplusDragZoomTabletAnimationManager.TAG, "### startTransferToNormalAnimation Cancel");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    Slog.d(OplusDragZoomTabletAnimationManager.TAG, "### startTransferToNormalAnimation end");
                    OplusDragZoomTabletAnimationStateRecorder.this.finishDragAnimationUnCheck();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(OplusDragZoomTabletAnimationStateRecorder.this.mCurrentAnimationState, OplusDragZoomTabletAnimationManager.TAG, new StringBuilder("### startTransferToNormalAnimation gestureStae:"));
                }
            });
            valueAnimatorOfFloat.start();
        }

        private void startTransferToSplitAnimation(Rect rect, Rect rect2, Point point, Point point2) {
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void finishDragAnimationUnCheck() {
            int i = this.mCurrentAnimationState;
            if (i != 0) {
                this.mMoveOverMode = i;
                this.mCurrentAnimationState = 0;
                LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mMoveOverMode, OplusDragZoomTabletAnimationManager.TAG, new StringBuilder("finishGestureAnimation:"));
                resetAnimationSurface();
                int i2 = this.mMoveOverMode;
                if ((i2 == 13 || i2 == 15 || i2 == 17 || i2 == 19) && OplusDragZoomTabletAnimationManager.this.isInRemindMode()) {
                    OplusDragZoomTabletAnimationManager.this.setRemindMode(1);
                }
                resetAllState();
            }
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void finishGestureAnimation() {
            StringBuilder sb = new StringBuilder("###finishGestureAnimation mFinishGestureAnimation:");
            sb.append(this.mFinishGestureAnimation);
            sb.append(" mCurrentAnimationState:");
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mCurrentAnimationState, OplusDragZoomTabletAnimationManager.TAG, sb);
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
                return;
            }
            if (i == 13 || i == 15 || i == 17 || i == 19) {
                transferToSplit(i);
            } else if (i == 5 || i == 7 || i == 9 || i == 11) {
                transferToNormal(i);
            }
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void prepareToNormalAnimation() {
            Rect rect = new Rect();
            Point point = new Point(0, 0);
            Rect rect2 = new Rect();
            Point point2 = new Point();
            if (this.mIsSplitMode) {
                rect.set(this.mInitialTotalCrop);
                rect2.set(this.mCurrentTotalCrop);
                point2.set(this.mTotalLeashPosition);
            } else {
                rect.set(this.mInitialFullCrop);
                rect2.set(this.mCurrentFullCrop);
                point2.set(this.mCurrentFullPosition);
            }
            startTransferToNormalAnimation(rect, rect2, point, point2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
        
            if (r39 != 20) goto L70;
         */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00db  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00ed  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x019f  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x01da  */
        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void prepareTransferAnimation(int r39) {
            /*
                Method dump skipped, instructions count: 1183
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.zoom.draganimation.OplusDragZoomTabletAnimationManager.OplusDragZoomTabletAnimationStateRecorder.prepareTransferAnimation(int):void");
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void prepareZoomToSplitAnimation() {
            Rect rect = new Rect();
            Point point = new Point();
            boolean z = this.mIsSplitMode;
            int i = this.mCurrentAnimationState;
            if (z) {
                if (i == 13 || i == 17) {
                    rect.set(0, 0, (this.mIsSideOnLeftOrTop ? this.mSideLeashInitialRect : this.mMainLeashInitialRect).width(), (this.mIsSideOnLeftOrTop ? this.mSideLeashInitialRect : this.mMainLeashInitialRect).height());
                    boolean z2 = this.mIsSideOnLeftOrTop;
                    OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager = OplusDragZoomTabletAnimationManager.this;
                    int i2 = (z2 ? oplusDragZoomTabletAnimationManager.mSplitScreenController.getSideRect() : oplusDragZoomTabletAnimationManager.mSplitScreenController.getMainRect()).left;
                    boolean z3 = this.mIsSideOnLeftOrTop;
                    OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager2 = OplusDragZoomTabletAnimationManager.this;
                    point.set(i2, (z3 ? oplusDragZoomTabletAnimationManager2.mSplitScreenController.getSideRect() : oplusDragZoomTabletAnimationManager2.mSplitScreenController.getMainRect()).top);
                    boolean z4 = this.mIsSideOnLeftOrTop;
                    this.mTargetSurface = z4 ? this.mSideSurface : this.mMainSurface;
                    this.mTargetLeashSurface = z4 ? this.mSideTopLeashSurface : this.mMainTopLeashSurface;
                    this.mTargetDimSurface = z4 ? this.mSideDimSurface : this.mMainDimSurface;
                } else if (i == 15 || i == 19) {
                    rect.set(0, 0, (this.mIsSideOnLeftOrTop ? this.mMainLeashInitialRect : this.mSideLeashInitialRect).width(), (this.mIsSideOnLeftOrTop ? this.mMainLeashInitialRect : this.mSideLeashInitialRect).height());
                    boolean z5 = this.mIsSideOnLeftOrTop;
                    OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager3 = OplusDragZoomTabletAnimationManager.this;
                    int i3 = (z5 ? oplusDragZoomTabletAnimationManager3.mSplitScreenController.getMainRect() : oplusDragZoomTabletAnimationManager3.mSplitScreenController.getSideRect()).left;
                    boolean z6 = this.mIsSideOnLeftOrTop;
                    OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager4 = OplusDragZoomTabletAnimationManager.this;
                    point.set(i3, (z6 ? oplusDragZoomTabletAnimationManager4.mSplitScreenController.getMainRect() : oplusDragZoomTabletAnimationManager4.mSplitScreenController.getSideRect()).top);
                    boolean z7 = this.mIsSideOnLeftOrTop;
                    this.mTargetSurface = z7 ? this.mMainSurface : this.mSideSurface;
                    this.mTargetLeashSurface = z7 ? this.mMainTopLeashSurface : this.mSideTopLeashSurface;
                    this.mTargetDimSurface = z7 ? this.mMainDimSurface : this.mSideDimSurface;
                }
            } else if (i == 13) {
                rect.set(0, 0, this.mFullLeftCrop.width(), this.mFullLeftCrop.height());
                Rect rect2 = this.mFullLeftCrop;
                point.set(rect2.left, rect2.top);
            } else if (i == 15) {
                rect.set(0, 0, this.mFullRightCrop.width(), this.mFullRightCrop.height());
                Rect rect3 = this.mFullRightCrop;
                point.set(rect3.left, rect3.top);
            } else if (i == 17) {
                rect.set(0, 0, this.mFullTopCrop.width(), this.mFullTopCrop.height());
                Rect rect4 = this.mFullTopCrop;
                point.set(rect4.left, rect4.top);
            } else if (i == 19) {
                rect.set(0, 0, this.mFullBottomCrop.width(), this.mFullBottomCrop.height());
                Rect rect5 = this.mFullBottomCrop;
                point.set(rect5.left, rect5.top);
            }
            Rect rect6 = new Rect(0, 0, (int) (this.mCurrentZoomCrop.width() * this.mInitialZoomScale), (int) (this.mCurrentZoomCrop.height() * this.mInitialZoomScale));
            float f = this.mCurrentDragSurfacePosition.x;
            float f2 = this.mCurrentZoomCrop.left;
            float f3 = this.mInitialZoomScale;
            int i4 = (int) ((f2 * f3) + f);
            int i5 = (int) ((r3.top * f3) + r1.y);
            OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager5 = OplusDragZoomTabletAnimationManager.this;
            oplusDragZoomTabletAnimationManager5.mSplitScreenController.attachToDisplayArea(0, this.mZoomTopSurface, oplusDragZoomTabletAnimationManager5.mAnimationTransaction);
            OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.setLayer(this.mZoomTopSurface, 30004).setRelativeLayer(this.mIsSplitMode ? this.mTotalAinmationSurface : this.mDragFullSurface, this.mZoomTopSurface, -1).setPosition(this.mZoomTopSurface, i4, i5).setWindowCrop(this.mZoomTopSurface, rect6).setCornerRadius(this.mZoomTopSurface, this.mInitialZoomScale * 40.0f).reparent(this.mZoomDimSurface, this.mZoomTopSurface).setMatrix(this.mZoomDimSurface, 1.0f, 0.0f, 0.0f, 1.0f);
            adjustDimPosition(this.mZoomDimSurface, 1.0f, 1.0f, this.mCurrentZoomDimCrop, rect6, this.mInitialZoomCrop, OplusDragZoomTabletAnimationManager.this.mAnimationTransaction);
            OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.apply();
            OplusDragZoomTabletAnimationManager.this.mStateManager.requestChangeZoomTask(4, false);
            startTransferToSplitAnimation(rect, rect6, point, new Point(i4, i5));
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
            this.mCurrentZoomCrop.setEmpty();
            this.mCurrentZoomDimCrop.setEmpty();
            this.mCurrentZoomDimScale = 0.0f;
            this.mInitialZoomScale = 0.0f;
            this.mCurrentZoomScale = 0.0f;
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
            this.mInitialTotalCrop.setEmpty();
            this.mCurrentTotalCrop.setEmpty();
            this.mTotalLeashPosition.set(0, 0);
            this.mCurrentTotalCornerRadius = 0.0f;
            this.mRootSplitSurface = null;
            this.mRootSplitId = -1;
            this.mTargetSurface = null;
            this.mTargetLeashSurface = null;
            this.mTargetDimSurface = null;
            this.mSideSurface = null;
            this.mSideDimSurface = null;
            this.mSideTopLeashSurface = null;
            this.mSideTopSurface = null;
            this.mSideTopId = -1;
            this.mSideLeashInitialRect.setEmpty();
            this.mSideLeashCurrentRect.setEmpty();
            this.mSideTopTaskInfo = null;
            this.mSideLeashPosition.set(0, 0);
            this.mSideCurrentScale = 0.0f;
            this.mSideCurrentDimAlpha = 0.0f;
            this.mSideCurrentCornerRadius = 0.0f;
            this.mMainSurface = null;
            this.mMainDimSurface = null;
            this.mMainTopLeashSurface = null;
            this.mMainTopSurface = null;
            this.mMainTopId = -1;
            this.mMainLeashInitialRect.setEmpty();
            this.mMainLeashCurrentRect.setEmpty();
            this.mMainTopTaskInfo = null;
            this.mMainLeashPosition.set(0, 0);
            this.mMainCurrentScale = 0.0f;
            this.mMainCurrentDimAlpha = 0.0f;
            this.mMainCurrentCornerRadius = 0.0f;
            this.mFinishGestureAnimation = false;
            this.mMoveOverMode = -1;
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void resetAnimationSurface() {
            boolean z;
            int i;
            int i2;
            int i3;
            SurfaceControl surfaceControl = this.mZoomDimSurface;
            if (surfaceControl != null && surfaceControl.isValid()) {
                OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.remove(this.mZoomDimSurface);
            }
            SurfaceControl surfaceControl2 = this.mFullDimSurface;
            if (surfaceControl2 != null && surfaceControl2.isValid()) {
                OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.remove(this.mFullDimSurface);
            }
            SurfaceControl surfaceControl3 = this.mTotalDimSurface;
            if (surfaceControl3 != null && surfaceControl3.isValid()) {
                OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.remove(this.mTotalDimSurface);
            }
            SurfaceControl surfaceControl4 = this.mSideDimSurface;
            if (surfaceControl4 != null && surfaceControl4.isValid()) {
                OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.remove(this.mSideDimSurface);
            }
            SurfaceControl surfaceControl5 = this.mMainDimSurface;
            if (surfaceControl5 != null && surfaceControl5.isValid()) {
                OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.remove(this.mMainDimSurface);
            }
            SurfaceControl surfaceControl6 = this.mTotalAinmationSurface;
            if (surfaceControl6 != null && surfaceControl6.isValid()) {
                SurfaceControl surfaceControl7 = this.mRootSplitSurface;
                if (surfaceControl7 != null && surfaceControl7.isValid()) {
                    OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager = OplusDragZoomTabletAnimationManager.this;
                    oplusDragZoomTabletAnimationManager.mSplitScreenController.attachToDisplayArea(0, this.mRootSplitSurface, oplusDragZoomTabletAnimationManager.mAnimationTransaction);
                }
                OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.remove(this.mTotalAinmationSurface);
            }
            SurfaceControl surfaceControl8 = this.mDragFullSurface;
            if (surfaceControl8 != null && surfaceControl8.isValid()) {
                SurfaceControl surfaceControl9 = this.mFullSurface;
                if (surfaceControl9 != null && surfaceControl9.isValid() && (i3 = this.mMoveOverMode) != 13 && i3 != 15 && i3 != 17 && i3 != 19) {
                    OplusDragZoomTabletAnimationManager oplusDragZoomTabletAnimationManager2 = OplusDragZoomTabletAnimationManager.this;
                    oplusDragZoomTabletAnimationManager2.mSplitScreenController.attachToDisplayArea(0, this.mFullSurface, oplusDragZoomTabletAnimationManager2.mAnimationTransaction);
                }
                OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.remove(this.mDragFullSurface);
            }
            SurfaceControl surfaceControl10 = this.mSideTopLeashSurface;
            if (surfaceControl10 != null && surfaceControl10.isValid()) {
                SurfaceControl surfaceControl11 = this.mSideTopSurface;
                if (surfaceControl11 != null && surfaceControl11.isValid() && ((!(z = this.mIsSideOnLeftOrTop) || ((i2 = this.mMoveOverMode) != 13 && i2 != 17)) && (z || ((i = this.mMoveOverMode) != 15 && i != 19)))) {
                    OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.reparent(this.mSideTopSurface, this.mSideSurface);
                }
                OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.remove(this.mSideTopLeashSurface);
            }
            SurfaceControl surfaceControl12 = this.mMainTopLeashSurface;
            if (surfaceControl12 != null && surfaceControl12.isValid()) {
                boolean z2 = this.mIsSideOnLeftOrTop;
                if ((!z2 || this.mMoveOverMode != 15) && (z2 || this.mMoveOverMode != 13)) {
                    OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.reparent(this.mMainTopSurface, this.mMainSurface);
                }
                OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.remove(this.mMainTopLeashSurface);
            }
            OplusDragZoomTabletAnimationManager.this.mAnimationTransaction.apply();
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void startGestureAnimation() {
            if (this.mCurrentAnimationState == 0) {
                this.mCurrentAnimationState = 1;
                resetAllState();
                try {
                    initialDragAnimation();
                    vibrateWidthSpecilEffect(1);
                    Slog.d(OplusDragZoomTabletAnimationManager.TAG, "initialDragAnimation over:" + getDragState());
                    if (getDragState()) {
                        finishDragAnimationUnCheck();
                    } else {
                        this.mCurrentAnimationState = 2;
                    }
                } catch (Exception e) {
                    this.mCurrentAnimationState = 0;
                    Slog.e(OplusDragZoomTabletAnimationManager.TAG, "###drag zoom error:" + e);
                }
            }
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

    public OplusDragZoomTabletAnimationManager(Context context, ZoomStateManager zoomStateManager, SplitScreenController splitScreenController) {
        super(context, zoomStateManager, splitScreenController);
        this.mRecorder = new OplusDragZoomTabletAnimationStateRecorder();
        this.mHandler = new Handler(OplusZoomAnimationControlThread.getInstance().getLooper()) { // from class: com.oplus.zoom.draganimation.OplusDragZoomTabletAnimationManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    if (OplusDragZoomTabletAnimationManager.this.allowEnterSplitMode()) {
                        OplusDragZoomTabletAnimationManager.this.mRecorder.startGestureAnimation();
                    }
                } else if (i == 1) {
                    OplusDragZoomTabletAnimationManager.this.mRecorder.transferToState(((Integer) message.obj).intValue());
                } else {
                    if (i != 2) {
                        return;
                    }
                    OplusDragZoomTabletAnimationManager.this.mRecorder.finishGestureAnimation();
                }
            }
        };
    }

    private boolean prepareGestureAnimation() {
        if (this.mRecorder.getDragState() && this.mRecorder.getCurrentAnimationState() != 0) {
            Slog.d(TAG, "last drag animation not over, don't start next drag animation");
            return false;
        }
        this.mRecorder.setDragState(false);
        if (this.mRecorder.getCurrentAnimationState() != 1) {
            return true;
        }
        Slog.d(TAG, "drag animation is in prepare, don't change drag animation state");
        return false;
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
        if (this.mHandler.hasMessages(1, 13)) {
            this.mHandler.removeMessages(1, 13);
        }
        if (this.mHandler.hasMessages(1, 15)) {
            this.mHandler.removeMessages(1, 15);
        }
        if (this.mHandler.hasMessages(1, 9)) {
            this.mHandler.removeMessages(1, 9);
        }
        if (this.mHandler.hasMessages(1, 11)) {
            this.mHandler.removeMessages(1, 11);
        }
        if (this.mHandler.hasMessages(1, 17)) {
            this.mHandler.removeMessages(1, 17);
        }
        if (this.mHandler.hasMessages(1, 19)) {
            this.mHandler.removeMessages(1, 19);
        }
    }

    private boolean startGestureAnimation() {
        if (this.mRecorder.getCurrentAnimationState() != 0) {
            return true;
        }
        if (!this.mHandler.hasMessages(0)) {
            Message messageObtainMessage = this.mHandler.obtainMessage();
            messageObtainMessage.what = 0;
            this.mHandler.sendMessage(messageObtainMessage);
        }
        return false;
    }

    private void transferAnimationStateForNormalMode(int i, int i2) {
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
            if ((i2 <= i3 || this.mBottomDistance <= i2) && this.mAllReadyInHotArea && this.mRecorder.getCurrentAnimationState() >= 2) {
                Message messageObtainMessage2 = this.mHandler.obtainMessage();
                messageObtainMessage2.what = 1;
                if (i2 <= this.mTopDistance) {
                    messageObtainMessage2.obj = 17;
                } else {
                    messageObtainMessage2.obj = 19;
                }
                this.mHandler.sendMessage(messageObtainMessage2);
                return;
            }
            if (this.mTopDistance >= i2 || i2 >= this.mBottomDistance || !this.mAllReadyInHotArea) {
                return;
            }
            this.mAllReadyInHotArea = false;
            if (this.mHandler.hasMessages(0)) {
                this.mHandler.removeMessages(0);
            }
            if (this.mRecorder.getCurrentAnimationState() < 2 || this.mHandler.hasMessages(1, 3)) {
                return;
            }
            Message messageObtainMessage3 = this.mHandler.obtainMessage();
            messageObtainMessage3.what = 1;
            messageObtainMessage3.obj = 3;
            this.mHandler.sendMessage(messageObtainMessage3);
            return;
        }
        int i4 = this.mLeftDistance;
        if ((i <= i4 || this.mRightDistance <= i) && !this.mAllReadyInHotArea) {
            this.mAllReadyInHotArea = true;
            if (this.mRecorder.getCurrentAnimationState() != 0 || this.mHandler.hasMessages(0)) {
                return;
            }
            Message messageObtainMessage4 = this.mHandler.obtainMessage();
            messageObtainMessage4.what = 0;
            this.mHandler.sendMessageDelayed(messageObtainMessage4, 300L);
            return;
        }
        if ((i <= i4 || this.mRightDistance <= i) && this.mAllReadyInHotArea && this.mRecorder.getCurrentAnimationState() >= 2) {
            Message messageObtainMessage5 = this.mHandler.obtainMessage();
            messageObtainMessage5.what = 1;
            if (i < this.mLeftDistance) {
                messageObtainMessage5.obj = 13;
            } else {
                messageObtainMessage5.obj = 15;
            }
            this.mHandler.sendMessage(messageObtainMessage5);
            return;
        }
        if (this.mLeftDistance >= i || i >= this.mRightDistance || !this.mAllReadyInHotArea) {
            return;
        }
        this.mAllReadyInHotArea = false;
        if (this.mHandler.hasMessages(0)) {
            this.mHandler.removeMessages(0);
        }
        if (this.mRecorder.getCurrentAnimationState() < 2 || this.mHandler.hasMessages(1, 3)) {
            return;
        }
        Message messageObtainMessage6 = this.mHandler.obtainMessage();
        messageObtainMessage6.what = 1;
        messageObtainMessage6.obj = 3;
        this.mHandler.sendMessage(messageObtainMessage6);
    }

    private void transferAnimationStateForRemindMode(int i, int i2) {
        if (this.mScreenVerticalState) {
            int i3 = this.mRemindTopDistance;
            if (i3 <= i2 && i2 <= this.mRemindBootomDistance) {
                this.mAllReadyInHotArea = false;
                Message messageObtainMessage = this.mHandler.obtainMessage();
                messageObtainMessage.what = 1;
                messageObtainMessage.obj = 3;
                this.mHandler.sendMessage(messageObtainMessage);
                return;
            }
            int i4 = this.mTopDistance;
            if ((i4 <= i2 && i2 < i3) || (this.mRemindBootomDistance < i2 && i2 <= this.mBottomDistance)) {
                this.mAllReadyInHotArea = false;
                Message messageObtainMessage2 = this.mHandler.obtainMessage();
                messageObtainMessage2.what = 1;
                if (i2 < this.mRemindTopDistance) {
                    messageObtainMessage2.obj = 9;
                } else {
                    messageObtainMessage2.obj = 11;
                }
                this.mHandler.sendMessage(messageObtainMessage2);
                return;
            }
            if (i2 < i4 && !this.mAllReadyInHotArea) {
                this.mAllReadyInHotArea = true;
                Message messageObtainMessage3 = this.mHandler.obtainMessage();
                messageObtainMessage3.what = 1;
                messageObtainMessage3.obj = 17;
                this.mHandler.sendMessageDelayed(messageObtainMessage3, 300L);
                return;
            }
            if (this.mBottomDistance >= i2 || this.mAllReadyInHotArea) {
                return;
            }
            this.mAllReadyInHotArea = true;
            Message messageObtainMessage4 = this.mHandler.obtainMessage();
            messageObtainMessage4.what = 1;
            messageObtainMessage4.obj = 19;
            this.mHandler.sendMessageDelayed(messageObtainMessage4, 300L);
            return;
        }
        int i5 = this.mRemindLeftDistance;
        if (i5 <= i && i <= this.mRemindRightDistance) {
            this.mAllReadyInHotArea = false;
            Message messageObtainMessage5 = this.mHandler.obtainMessage();
            messageObtainMessage5.what = 1;
            messageObtainMessage5.obj = 3;
            this.mHandler.sendMessage(messageObtainMessage5);
            return;
        }
        int i6 = this.mLeftDistance;
        if ((i6 <= i && i < i5) || (this.mRemindRightDistance < i && i <= this.mRightDistance)) {
            this.mAllReadyInHotArea = false;
            Message messageObtainMessage6 = this.mHandler.obtainMessage();
            messageObtainMessage6.what = 1;
            if (i < this.mRemindLeftDistance) {
                messageObtainMessage6.obj = 5;
            } else {
                messageObtainMessage6.obj = 7;
            }
            this.mHandler.sendMessage(messageObtainMessage6);
            return;
        }
        if (i < i6 && !this.mAllReadyInHotArea) {
            this.mAllReadyInHotArea = true;
            Message messageObtainMessage7 = this.mHandler.obtainMessage();
            messageObtainMessage7.what = 1;
            messageObtainMessage7.obj = 13;
            this.mHandler.sendMessageDelayed(messageObtainMessage7, 300L);
            return;
        }
        if (this.mRightDistance >= i || this.mAllReadyInHotArea) {
            return;
        }
        this.mAllReadyInHotArea = true;
        Message messageObtainMessage8 = this.mHandler.obtainMessage();
        messageObtainMessage8.what = 1;
        messageObtainMessage8.obj = 15;
        this.mHandler.sendMessageDelayed(messageObtainMessage8, 300L);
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
        if (actionMasked != 2) {
            if (actionMasked == 1 || actionMasked == 3) {
                handleUpEvent(rawX, rawY);
                return;
            }
            return;
        }
        if (!isInRemindMode()) {
            transferAnimationStateForNormalMode(rawX, rawY);
        } else if (prepareGestureAnimation() && startGestureAnimation()) {
            transferAnimationStateForRemindMode(rawX, rawY);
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
            if (currentAnimationState == 13 || currentAnimationState == 14 || currentAnimationState == 15 || currentAnimationState == 16 || currentAnimationState == 17 || currentAnimationState == 18 || currentAnimationState == 19 || currentAnimationState == 20) {
                this.mRecorder.mLastMoveToSplit = true;
            }
            if (currentAnimationState == 6 || currentAnimationState == 5 || currentAnimationState == 8 || currentAnimationState == 7 || currentAnimationState == 10 || currentAnimationState == 9 || currentAnimationState == 12 || currentAnimationState == 11 || currentAnimationState == 4) {
                SurfaceControl.Transaction layer = this.mAnimationTransaction.setLayer(this.mRecorder.mDragZoomSurface, 30004);
                OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder oplusDragZoomAnimationStateRecorder = this.mRecorder;
                layer.setLayer(oplusDragZoomAnimationStateRecorder.mIsSplitMode ? oplusDragZoomAnimationStateRecorder.mTotalAinmationSurface : oplusDragZoomAnimationStateRecorder.mDragFullSurface, 30003).apply();
            }
            messageObtainMessage.what = 2;
            this.mHandler.sendMessage(messageObtainMessage);
        }
        this.mRecorder.setDragState(true);
    }

    @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager
    public void initDisplayInfo(int i, int i2) {
        super.initDisplayInfo(i, i2);
        boolean z = this.mScreenVerticalState;
        if (z) {
            int i3 = this.mScreenHeight;
            float f = i3 * STABLE_WIDTH_PROPORTION;
            float f2 = this.mRecorder.mZoomScale;
            this.mStableSplitWidth = (int) (f / f2);
            this.mStableSplitHeight = (int) ((i3 * STABLE_HEIGHT_PROPORTION) / f2);
        } else {
            int i4 = this.mScreenWidth;
            float f3 = i4 * STABLE_HEIGHT_PROPORTION;
            float f4 = this.mRecorder.mZoomScale;
            this.mStableSplitWidth = (int) (f3 / f4);
            this.mStableSplitHeight = (int) ((i4 * STABLE_WIDTH_PROPORTION) / f4);
        }
        int i5 = this.mScreenWidth;
        this.mRemindLeftDistance = (int) (i5 * 0.132f);
        this.mLeftDistance = (int) (i5 * 0.026f);
        this.mRemindRightDistance = (int) (i5 * 0.86800003f);
        this.mRightDistance = (int) (i5 * 0.974f);
        int i6 = this.mScreenHeight;
        this.mRemindTopDistance = (int) (i6 * 0.132f);
        this.mTopDistance = (int) (i6 * 0.026f);
        this.mRemindBootomDistance = (int) (i6 * 0.86800003f);
        this.mBottomDistance = (int) (i6 * 0.974f);
        this.mTotalShift = (int) ((z ? i6 : i5) * TOTAL_FULL_WINDOW_SHIFT_RATIO);
        this.mRecorder.setCurrentAnimationState(0);
        this.mRecorder.setDragState(false);
    }

    @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager
    public boolean isInChangeState() {
        return false;
    }
}
