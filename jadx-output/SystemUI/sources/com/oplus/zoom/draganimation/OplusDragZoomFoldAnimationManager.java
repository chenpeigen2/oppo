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
import com.android.wm.shell.splitscreen.DividerOrientation;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager;
import com.oplus.zoom.zoomstate.ZoomStateManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusDragZoomFoldAnimationManager extends OplusDragZoomBaseAnimationManager {
    private static final float CHANGE_REGION_RATIO_PHONE = 0.065f;
    private static final float FOLDER_HORIZONTAL_SHIFT_RATIO = 0.041f;
    private static final float FOLDER_STABLE_HEIGHT_PROPORTION = 0.334f;
    private static final float FOLDER_STABLE_WIDTH_PROPORTION = 0.156f;
    private static final float HORIZONTAL_RATIO_FOLD = 0.0467f;
    private static final float HORIZONTAL_REMIND_RATIO_FOLD = 0.25f;
    private static final int SPLIT_DIFF = 20;
    private static final String TAG = "OplusDragZoomFoldAnimationManager";
    private static final float TIPS_EDGE_DISTANCE_RATIO = 0.0011f;
    private static final float TIPS_HORIZONTAL_RATIO = 0.0376f;
    private static final float TIPS_VERTICAL_RATIO = 0.0466f;
    private float mLeftChildScale;
    private float mRightChildScale;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class OplusDragZoomFoldAnimationStateRecorder extends OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder {
        private OplusFoldDragZoomAnimationOperation mAnimationOperation;
        private float mCurrentTotalCornerRadius;
        private Rect mCurrentTotalCrop;
        private Rect mCurrentZoomCrop;
        private float mCurrentZoomScale;
        private Rect mInitialTotalCrop;
        private float mMainCurrentCornerRadius;
        private float mMainCurrentDimAlpha;
        private float mMainCurrentScale;
        private Rect mMainLeashCurrentRect;
        private Point mMainLeashPosition;
        private SurfaceControl mRootSplitSurface;
        private float mSideCurrentCornerRadius;
        private float mSideCurrentDimAlpha;
        private float mSideCurrentScale;
        private Rect mSideLeashCurrentRect;
        private Point mSideLeashPosition;
        private Point mTotalLeashPosition;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class OplusFoldDragZoomAnimationOperation extends OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder.OplusDragZoomAnimationOperation {
            public OplusFoldDragZoomAnimationOperation(OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder oplusDragZoomAnimationStateRecorder) {
                super(oplusDragZoomAnimationStateRecorder);
            }

            public void prepareNextAnimation(final float f, final float f2, final float f3, final Rect rect, final Rect rect2, final float f4, final Rect rect3, final Rect rect4, final float f5, final Point point, final Point point2, final float f6, final float f7, final float f8, final float f9, final float f10, final float f11, final float f12, final float f13, final float f14, final float f15, final float f16, final float f17, final float f18, final float f19, final float f20, final float f21, final float f22, final float f23, final float f24, final float f25, final float f26, final float f27, final Rect rect5, final Rect rect6, final float f28, final float f29, final float f30, final float f31, final float f32, final float f33, final float f34, final Point point3, final Point point4, final float f35, final float f36, int i, final int i2) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f36);
                this.mNextTransferAnimation = valueAnimatorOfFloat;
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.zoom.draganimation.OplusDragZoomFoldAnimationManager.OplusDragZoomFoldAnimationStateRecorder.OplusFoldDragZoomAnimationOperation.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        Rect rect7;
                        Rect rect8;
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() / f36;
                        if (f3 != 0.0f) {
                            float f37 = f;
                            float f38 = f2;
                            float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f37, f38, fFloatValue, f38);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder = OplusDragZoomFoldAnimationStateRecorder.this;
                            oplusDragZoomFoldAnimationStateRecorder.mCurrentZoomDimAlpha = fM;
                            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setAlpha(oplusDragZoomFoldAnimationStateRecorder.mZoomDimSurface, fM);
                        }
                        if (f4 != 0.0f) {
                            int iWidth = (int) (((rect.width() - rect2.width()) * fFloatValue) + rect2.width());
                            Rect rect9 = new Rect((OplusDragZoomFoldAnimationStateRecorder.this.mInitialZoomCrop.width() - iWidth) / 2, 0, (OplusDragZoomFoldAnimationStateRecorder.this.mInitialZoomCrop.width() + iWidth) / 2, (int) (((rect.height() - rect2.height()) * fFloatValue) + rect2.height()));
                            OplusDragZoomFoldAnimationStateRecorder.this.mCurrentZoomCrop.set(rect9);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder2 = OplusDragZoomFoldAnimationStateRecorder.this;
                            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setWindowCrop(oplusDragZoomFoldAnimationStateRecorder2.mDragZoomSurface, oplusDragZoomFoldAnimationStateRecorder2.mCurrentZoomCrop);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder3 = OplusDragZoomFoldAnimationStateRecorder.this;
                            SurfaceControl surfaceControl = oplusDragZoomFoldAnimationStateRecorder3.mZoomDimSurface;
                            float f39 = oplusDragZoomFoldAnimationStateRecorder3.mCurrentZoomDimScale;
                            float f40 = oplusDragZoomFoldAnimationStateRecorder3.mCurrentZoomScale;
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder4 = OplusDragZoomFoldAnimationStateRecorder.this;
                            oplusDragZoomFoldAnimationStateRecorder3.adjustDimPosition(surfaceControl, f39, f40, oplusDragZoomFoldAnimationStateRecorder4.mCurrentZoomDimCrop, rect9, oplusDragZoomFoldAnimationStateRecorder4.mInitialZoomCrop, OplusDragZoomFoldAnimationManager.this.mAnimationTransaction);
                        }
                        if (f5 != 0.0f) {
                            Rect rect10 = new Rect();
                            Rect rect11 = rect3;
                            int i3 = rect11.left;
                            Rect rect12 = rect4;
                            int i4 = rect12.left;
                            int i5 = rect11.right;
                            rect10.set((int) (((i3 - i4) * fFloatValue) + i4), 0, (int) (((i5 - r5) * fFloatValue) + rect12.right), OplusDragZoomFoldAnimationManager.this.mScreenHeight);
                            OplusDragZoomFoldAnimationStateRecorder.this.mCurrentTotalCrop.set(rect10);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder5 = OplusDragZoomFoldAnimationStateRecorder.this;
                            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setWindowCrop(oplusDragZoomFoldAnimationStateRecorder5.mTotalAinmationSurface, rect10);
                        }
                        if (f6 != 0.0f) {
                            Point point5 = point;
                            int i6 = point5.x;
                            Point point6 = point2;
                            int i7 = ((int) ((i6 - r5) * fFloatValue)) + point6.x;
                            int i8 = point5.y;
                            int i9 = ((int) ((i8 - r4) * fFloatValue)) + point6.y;
                            OplusDragZoomFoldAnimationStateRecorder.this.mTotalLeashPosition.set(i7, i9);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder6 = OplusDragZoomFoldAnimationStateRecorder.this;
                            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setPosition(oplusDragZoomFoldAnimationStateRecorder6.mTotalAinmationSurface, i7, i9);
                        }
                        if (f9 != 0.0f) {
                            float f41 = f7;
                            float f42 = f8;
                            float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f41, f42, fFloatValue, f42);
                            OplusDragZoomFoldAnimationStateRecorder.this.mCurrentTotalCornerRadius = fM2;
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder7 = OplusDragZoomFoldAnimationStateRecorder.this;
                            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setCornerRadius(oplusDragZoomFoldAnimationStateRecorder7.mTotalAinmationSurface, fM2);
                        }
                        if (f12 != 0.0f) {
                            float f43 = f10;
                            float f44 = f11;
                            float fM3 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f43, f44, fFloatValue, f44);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder8 = OplusDragZoomFoldAnimationStateRecorder.this;
                            if (oplusDragZoomFoldAnimationStateRecorder8.mIsSideOnLeftOrTop) {
                                oplusDragZoomFoldAnimationStateRecorder8.mSideCurrentScale = fM3;
                                rect8 = OplusDragZoomFoldAnimationStateRecorder.this.mSideLeashInitialRect;
                            } else {
                                oplusDragZoomFoldAnimationStateRecorder8.mMainCurrentScale = fM3;
                                rect8 = OplusDragZoomFoldAnimationStateRecorder.this.mMainLeashInitialRect;
                            }
                            float f45 = 1.0f - fM3;
                            float fWidth = (rect8.width() * f45) / 2.0f;
                            float fHeight = (rect8.height() * f45) / 2.0f;
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder9 = OplusDragZoomFoldAnimationStateRecorder.this;
                            SurfaceControl.Transaction matrix = OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setMatrix(oplusDragZoomFoldAnimationStateRecorder9.mIsSideOnLeftOrTop ? oplusDragZoomFoldAnimationStateRecorder9.mSideTopLeashSurface : oplusDragZoomFoldAnimationStateRecorder9.mMainTopLeashSurface, fM3, 0.0f, 0.0f, fM3);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder10 = OplusDragZoomFoldAnimationStateRecorder.this;
                            matrix.setPosition(oplusDragZoomFoldAnimationStateRecorder10.mIsSideOnLeftOrTop ? oplusDragZoomFoldAnimationStateRecorder10.mSideTopLeashSurface : oplusDragZoomFoldAnimationStateRecorder10.mMainTopLeashSurface, fWidth, fHeight);
                        }
                        if (f15 != 0.0f) {
                            float f46 = f13;
                            float f47 = f14;
                            float fM4 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f46, f47, fFloatValue, f47);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder11 = OplusDragZoomFoldAnimationStateRecorder.this;
                            if (oplusDragZoomFoldAnimationStateRecorder11.mIsSideOnLeftOrTop) {
                                oplusDragZoomFoldAnimationStateRecorder11.mSideCurrentDimAlpha = fM4;
                            } else {
                                oplusDragZoomFoldAnimationStateRecorder11.mMainCurrentDimAlpha = fM4;
                            }
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder12 = OplusDragZoomFoldAnimationStateRecorder.this;
                            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setAlpha(oplusDragZoomFoldAnimationStateRecorder12.mIsSideOnLeftOrTop ? oplusDragZoomFoldAnimationStateRecorder12.mSideDimSurface : oplusDragZoomFoldAnimationStateRecorder12.mMainDimSurface, fM4);
                        }
                        if (f18 != 0.0f) {
                            float f48 = f16;
                            float f49 = f17;
                            float fM5 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f48, f49, fFloatValue, f49);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder13 = OplusDragZoomFoldAnimationStateRecorder.this;
                            if (oplusDragZoomFoldAnimationStateRecorder13.mIsSideOnLeftOrTop) {
                                oplusDragZoomFoldAnimationStateRecorder13.mMainCurrentScale = fM5;
                                rect7 = OplusDragZoomFoldAnimationStateRecorder.this.mMainLeashInitialRect;
                            } else {
                                oplusDragZoomFoldAnimationStateRecorder13.mSideCurrentScale = fM5;
                                rect7 = OplusDragZoomFoldAnimationStateRecorder.this.mSideLeashInitialRect;
                            }
                            float f50 = 1.0f - fM5;
                            float fWidth2 = (rect7.width() * f50) / 2.0f;
                            float fHeight2 = (rect7.height() * f50) / 2.0f;
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder14 = OplusDragZoomFoldAnimationStateRecorder.this;
                            SurfaceControl.Transaction matrix2 = OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setMatrix(oplusDragZoomFoldAnimationStateRecorder14.mIsSideOnLeftOrTop ? oplusDragZoomFoldAnimationStateRecorder14.mMainTopLeashSurface : oplusDragZoomFoldAnimationStateRecorder14.mSideTopLeashSurface, fM5, 0.0f, 0.0f, fM5);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder15 = OplusDragZoomFoldAnimationStateRecorder.this;
                            matrix2.setPosition(oplusDragZoomFoldAnimationStateRecorder15.mIsSideOnLeftOrTop ? oplusDragZoomFoldAnimationStateRecorder15.mMainTopLeashSurface : oplusDragZoomFoldAnimationStateRecorder15.mSideTopLeashSurface, fWidth2, fHeight2);
                        }
                        if (f21 != 0.0f) {
                            float f51 = f19;
                            float f52 = f20;
                            float fM6 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f51, f52, fFloatValue, f52);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder16 = OplusDragZoomFoldAnimationStateRecorder.this;
                            if (oplusDragZoomFoldAnimationStateRecorder16.mIsSideOnLeftOrTop) {
                                oplusDragZoomFoldAnimationStateRecorder16.mMainCurrentDimAlpha = fM6;
                            } else {
                                oplusDragZoomFoldAnimationStateRecorder16.mSideCurrentDimAlpha = fM6;
                            }
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder17 = OplusDragZoomFoldAnimationStateRecorder.this;
                            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setAlpha(oplusDragZoomFoldAnimationStateRecorder17.mIsSideOnLeftOrTop ? oplusDragZoomFoldAnimationStateRecorder17.mMainDimSurface : oplusDragZoomFoldAnimationStateRecorder17.mSideDimSurface, fM6);
                        }
                        if (f24 != 0.0f) {
                            float f53 = f22;
                            float f54 = f23;
                            float fM7 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f53, f54, fFloatValue, f54);
                            OplusDragZoomFoldAnimationStateRecorder.this.mSideCurrentCornerRadius = fM7;
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder18 = OplusDragZoomFoldAnimationStateRecorder.this;
                            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setCornerRadius(oplusDragZoomFoldAnimationStateRecorder18.mSideTopLeashSurface, fM7);
                        }
                        if (f27 != 0.0f) {
                            float f55 = f25;
                            float f56 = f26;
                            float fM8 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f55, f56, fFloatValue, f56);
                            OplusDragZoomFoldAnimationStateRecorder.this.mMainCurrentCornerRadius = fM8;
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder19 = OplusDragZoomFoldAnimationStateRecorder.this;
                            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setCornerRadius(oplusDragZoomFoldAnimationStateRecorder19.mMainTopLeashSurface, fM8);
                        }
                        if (f28 != 0.0f) {
                            Rect rect13 = rect5;
                            int i10 = rect13.left;
                            Rect rect14 = rect6;
                            int i11 = rect14.left;
                            int i12 = rect13.right;
                            Rect rect15 = new Rect((int) (((i10 - i11) * fFloatValue) + i11), 0, (int) (((i12 - r4) * fFloatValue) + rect14.right), OplusDragZoomFoldAnimationManager.this.mScreenHeight);
                            OplusDragZoomFoldAnimationStateRecorder.this.mCurrentFullCrop.set(rect15);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder20 = OplusDragZoomFoldAnimationStateRecorder.this;
                            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setWindowCrop(oplusDragZoomFoldAnimationStateRecorder20.mDragFullSurface, rect15);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder21 = OplusDragZoomFoldAnimationStateRecorder.this;
                            oplusDragZoomFoldAnimationStateRecorder21.adjustDimPosition(oplusDragZoomFoldAnimationStateRecorder21.mFullDimSurface, 1.0f, 1.0f, oplusDragZoomFoldAnimationStateRecorder21.mCurrentFullDimCrop, rect15, oplusDragZoomFoldAnimationStateRecorder21.mInitialFullCrop, OplusDragZoomFoldAnimationManager.this.mAnimationTransaction);
                        }
                        if (f31 != 0.0f) {
                            float f57 = f29;
                            float f58 = f30;
                            float fM9 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f57, f58, fFloatValue, f58);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder22 = OplusDragZoomFoldAnimationStateRecorder.this;
                            oplusDragZoomFoldAnimationStateRecorder22.mCurrentFullDimAlpha = fM9;
                            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setAlpha(oplusDragZoomFoldAnimationStateRecorder22.mFullDimSurface, fM9);
                        }
                        if (f34 != 0.0f) {
                            float f59 = f32;
                            float f60 = f33;
                            float fM10 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f59, f60, fFloatValue, f60);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder23 = OplusDragZoomFoldAnimationStateRecorder.this;
                            oplusDragZoomFoldAnimationStateRecorder23.mCurrentFullCorner = fM10;
                            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setCornerRadius(oplusDragZoomFoldAnimationStateRecorder23.mDragFullSurface, fM10);
                        }
                        if (f35 != 0.0f) {
                            Point point7 = point3;
                            int i13 = point7.x;
                            Point point8 = point4;
                            int i14 = ((int) ((i13 - r3) * fFloatValue)) + point8.x;
                            int i15 = point7.y;
                            int i16 = ((int) ((i15 - r2) * fFloatValue)) + point8.y;
                            OplusDragZoomFoldAnimationStateRecorder.this.mCurrentFullPosition.set(i14, i16);
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder24 = OplusDragZoomFoldAnimationStateRecorder.this;
                            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setPosition(oplusDragZoomFoldAnimationStateRecorder24.mDragFullSurface, i14, i16);
                        }
                        OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.apply();
                    }
                });
                this.mNextTransferAnimation.setDuration(i);
                this.mNextTransferAnimation.setInterpolator(new LinearInterpolator());
                this.mNextTransferAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.zoom.draganimation.OplusDragZoomFoldAnimationManager.OplusDragZoomFoldAnimationStateRecorder.OplusFoldDragZoomAnimationOperation.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(i2, OplusDragZoomFoldAnimationManager.TAG, new StringBuilder("### transferAnimation Cancel:"));
                        OplusDragZoomFoldAnimationStateRecorder.this.mCancleCurrentAnimation = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(i2, OplusDragZoomFoldAnimationManager.TAG, new StringBuilder("### animation end to:"));
                        if (OplusDragZoomFoldAnimationStateRecorder.this.mCancleCurrentAnimation) {
                            return;
                        }
                        StringBuilder sb = new StringBuilder("### transferAnimation normal end to:");
                        sb.append(i2 - 1);
                        Slog.d(OplusDragZoomFoldAnimationManager.TAG, sb.toString());
                        OplusDragZoomFoldAnimationStateRecorder.this.setCurrentAnimationState(i2 - 1);
                        OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder = OplusDragZoomFoldAnimationStateRecorder.this;
                        if (oplusDragZoomFoldAnimationStateRecorder.mCurrentAnimationState == 3) {
                            if (!OplusDragZoomFoldAnimationManager.this.isInRemindMode() || OplusDragZoomFoldAnimationStateRecorder.this.getDragState()) {
                                OplusDragZoomFoldAnimationStateRecorder.this.finishDragAnimationUnCheck();
                                return;
                            }
                            return;
                        }
                        if (oplusDragZoomFoldAnimationStateRecorder.getDragState()) {
                            OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder2 = OplusDragZoomFoldAnimationStateRecorder.this;
                            int i3 = oplusDragZoomFoldAnimationStateRecorder2.mCurrentAnimationState;
                            if (i3 == 13 || i3 == 15) {
                                oplusDragZoomFoldAnimationStateRecorder2.transferToSplit(i3);
                            } else if (i3 == 5 || i3 == 7) {
                                oplusDragZoomFoldAnimationStateRecorder2.transferToNormal(i3);
                            }
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        StringBuilder sb = new StringBuilder("### transferAnimation start:");
                        sb.append(i2);
                        sb.append(" gestureStae:");
                        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(OplusDragZoomFoldAnimationStateRecorder.this.mCurrentAnimationState, OplusDragZoomFoldAnimationManager.TAG, sb);
                        if (OplusDragZoomFoldAnimationStateRecorder.this.mCurrentAnimationState == 0) {
                            onAnimationCancel(null);
                        }
                    }
                });
            }
        }

        public OplusDragZoomFoldAnimationStateRecorder() {
            super();
            this.mCurrentZoomCrop = new Rect();
            this.mInitialTotalCrop = new Rect();
            this.mCurrentTotalCrop = new Rect();
            this.mTotalLeashPosition = new Point();
            this.mCurrentTotalCornerRadius = 0.0f;
            this.mSideLeashCurrentRect = new Rect();
            this.mSideLeashPosition = new Point();
            this.mMainLeashCurrentRect = new Rect();
            this.mMainLeashPosition = new Point();
            this.mAnimationOperation = new OplusFoldDragZoomAnimationOperation(this);
        }

        private void drawTotalDimSurface(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, int i, int i2) {
            Picture picture = new Picture();
            Canvas canvasBeginRecording = picture.beginRecording(i, i2);
            Drawable drawable = OplusDragZoomFoldAnimationManager.this.mContext.getDrawable(R.drawable.oplus_zoom_to_split_fold);
            OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager = OplusDragZoomFoldAnimationManager.this;
            int i3 = (int) (oplusDragZoomFoldAnimationManager.mScreenWidth * OplusDragZoomFoldAnimationManager.TIPS_HORIZONTAL_RATIO);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, (int) (oplusDragZoomFoldAnimationManager.mScreenHeight * OplusDragZoomFoldAnimationManager.TIPS_VERTICAL_RATIO), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            if (drawable != null) {
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
            }
            OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager2 = OplusDragZoomFoldAnimationManager.this;
            float f = oplusDragZoomFoldAnimationManager2.mScreenWidth * OplusDragZoomFoldAnimationManager.TIPS_EDGE_DISTANCE_RATIO;
            canvasBeginRecording.drawBitmap(bitmapCreateBitmap, f, (oplusDragZoomFoldAnimationManager2.mScreenHeight - r1) / 2, (Paint) null);
            OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager3 = OplusDragZoomFoldAnimationManager.this;
            canvasBeginRecording.drawBitmap(bitmapCreateBitmap, (oplusDragZoomFoldAnimationManager3.mScreenWidth - f) - i3, (oplusDragZoomFoldAnimationManager3.mScreenHeight - r1) / 2, (Paint) null);
            picture.endRecording();
            transaction.setBuffer(surfaceControl, GraphicBuffer.createFromHardwareBuffer(Bitmap.createBitmap(picture).getHardwareBuffer()));
            transaction.setColorSpace(surfaceControl, ColorSpace.get(ColorSpace.Named.SRGB));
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
            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.apply();
            ReflectionHelper.OplusSplitScreenManager_maintainSplitToZoomTaskState(this.mIsSplitMode ? this.mRootSplitId : this.mFullTaskId, true);
            return true;
        }

        private boolean initialDragAnimationSurface() throws PackageManager.NameNotFoundException {
            this.mZoomTopTaskId = OplusDragZoomFoldAnimationManager.this.mStateManager.getTopVisibleTaskId();
            this.mDragZoomSurface = OplusDragZoomFoldAnimationManager.this.mStateManager.getRootLeash();
            this.mInitialZoomCrop.set(OplusDragZoomFoldAnimationManager.this.mStateManager.getCurrentBound());
            this.mCurrentZoomCrop.set(this.mInitialZoomCrop);
            float currentScale = OplusDragZoomFoldAnimationManager.this.mStateManager.getCurrentScale();
            this.mInitialZoomScale = currentScale;
            this.mCurrentZoomScale = currentScale;
            Rect rect = this.mCurrentZoomDimCrop;
            OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager = OplusDragZoomFoldAnimationManager.this;
            rect.set(0, 0, oplusDragZoomFoldAnimationManager.mScreenWidth, oplusDragZoomFoldAnimationManager.mScreenHeight);
            this.mCurrentZoomDimScale = 1.0f / this.mCurrentZoomScale;
            this.mCurrentZoomDimAlpha = 0.0f;
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(OplusDragZoomFoldAnimationManager.this.mSurfaceSession).setParent(this.mDragZoomSurface).setBufferSize(this.mCurrentZoomDimCrop.width(), this.mCurrentZoomDimCrop.height()).setFormat(-3).setName("drag-dim:" + OplusDragZoomFoldAnimationManager.this.mStateManager.getZoomTaskInfo().taskId).setCallsite("initialDragAnimationSurface").setHidden(false).build();
            this.mZoomDimSurface = surfaceControlBuild;
            SurfaceControl.Transaction alpha = OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setLayer(surfaceControlBuild, Integer.MAX_VALUE).setAlpha(this.mZoomDimSurface, this.mCurrentZoomDimAlpha);
            SurfaceControl surfaceControl = this.mZoomDimSurface;
            float f = this.mCurrentZoomDimScale;
            alpha.setScale(surfaceControl, f, f);
            adjustDimPosition(this.mZoomDimSurface, this.mCurrentZoomDimScale, this.mCurrentZoomScale, this.mCurrentZoomDimCrop, this.mCurrentZoomCrop, this.mInitialZoomCrop, OplusDragZoomFoldAnimationManager.this.mAnimationTransaction);
            if (OplusDragZoomFoldAnimationManager.this.mStateManager.getChildTaskInfo(this.mZoomTopTaskId) == null) {
                return false;
            }
            OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager2 = OplusDragZoomFoldAnimationManager.this;
            oplusDragZoomFoldAnimationManager2.initIconDimSurface(oplusDragZoomFoldAnimationManager2.mAnimationTransaction, oplusDragZoomFoldAnimationManager2.mScreenWidth, oplusDragZoomFoldAnimationManager2.mScreenHeight, this.mZoomDimSurface, OplusDragZoomBaseAnimationManager.getTopAppPackageName(oplusDragZoomFoldAnimationManager2.mStateManager.getChildTaskInfo(this.mZoomTopTaskId)), OplusDragZoomFoldAnimationManager.this.mContext.getResources().getConfiguration().uiMode, true);
            return false;
        }

        private boolean initialFullAnimationSurface() {
            Rect rect = this.mInitialFullCrop;
            OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager = OplusDragZoomFoldAnimationManager.this;
            rect.set(0, 0, oplusDragZoomFoldAnimationManager.mScreenWidth, oplusDragZoomFoldAnimationManager.mScreenHeight);
            this.mCurrentFullCrop.set(this.mInitialFullCrop);
            this.mCurrentFullDimCrop.set(this.mCurrentFullCrop);
            this.mLeftPosition = 0;
            OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager2 = OplusDragZoomFoldAnimationManager.this;
            int i = oplusDragZoomFoldAnimationManager2.mScreenWidth;
            int i2 = oplusDragZoomFoldAnimationManager2.mDividerSize;
            this.mRightPosition = (i + i2) / 2;
            this.mFullLeftCrop.set(0, 0, (i - i2) / 2, oplusDragZoomFoldAnimationManager2.mScreenHeight);
            Rect rect2 = this.mFullRightCrop;
            int i3 = this.mRightPosition;
            OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager3 = OplusDragZoomFoldAnimationManager.this;
            rect2.set(i3, 0, oplusDragZoomFoldAnimationManager3.mScreenWidth, oplusDragZoomFoldAnimationManager3.mScreenHeight);
            return false;
        }

        private boolean initialMainSurface() {
            this.mMainSurface = null;
            this.mMainTopSurface = null;
            this.mMainCurrentCornerRadius = 0.0f;
            this.mMainLeashInitialRect.set(0, 0, OplusDragZoomFoldAnimationManager.this.mSplitScreenController.getMainRect().width(), OplusDragZoomFoldAnimationManager.this.mSplitScreenController.getMainRect().height());
            this.mMainLeashCurrentRect.set(this.mMainLeashInitialRect);
            this.mMainLeashPosition.set(0, 0);
            this.mMainTopTaskInfo = null;
            return false;
        }

        private boolean initialSideSurface() {
            this.mSideSurface = null;
            this.mSideTopSurface = null;
            this.mSideCurrentCornerRadius = 0.0f;
            if (OplusDragZoomFoldAnimationManager.this.mSplitScreenController.getSideRect().left == 0 && OplusDragZoomFoldAnimationManager.this.mSplitScreenController.getSideRect().top == 0) {
                this.mIsSideOnLeftOrTop = true;
            }
            this.mSideLeashInitialRect.set(0, 0, OplusDragZoomFoldAnimationManager.this.mSplitScreenController.getSideRect().width(), OplusDragZoomFoldAnimationManager.this.mSplitScreenController.getSideRect().height());
            this.mSideLeashCurrentRect.set(this.mSideLeashInitialRect);
            this.mSideLeashPosition.set(0, 0);
            this.mSideTopTaskInfo = null;
            return false;
        }

        private boolean initialSplitAnimationSurface() {
            return initialTotalSurface() && initialSideSurface() && initialMainSurface();
        }

        private void initialTotalAnimationSurface() {
            OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager = OplusDragZoomFoldAnimationManager.this;
            int i = oplusDragZoomFoldAnimationManager.mScreenHeight;
            int i2 = oplusDragZoomFoldAnimationManager.mScreenWidth;
            int i3 = (int) ((i > i2 ? i : i2) * 0.1f);
            SurfaceControl.Builder builder = new SurfaceControl.Builder(OplusDragZoomFoldAnimationManager.this.mSurfaceSession);
            OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager2 = OplusDragZoomFoldAnimationManager.this;
            SurfaceControl surfaceControlBuild = builder.setBufferSize(oplusDragZoomFoldAnimationManager2.mScreenWidth, oplusDragZoomFoldAnimationManager2.mScreenHeight).setFormat(-3).setName("total-animation-dim").setCallsite("initialTotalAnimationSurface").setHidden(false).build();
            this.mTotalDimSurface = surfaceControlBuild;
            OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager3 = OplusDragZoomFoldAnimationManager.this;
            oplusDragZoomFoldAnimationManager3.mSplitScreenController.attachToDisplayArea(0, surfaceControlBuild, oplusDragZoomFoldAnimationManager3.mAnimationTransaction);
            boolean z = this.mIsSplitMode;
            OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager4 = OplusDragZoomFoldAnimationManager.this;
            if (z) {
                oplusDragZoomFoldAnimationManager4.mAnimationTransaction.setRelativeLayer(this.mTotalDimSurface, this.mTotalAinmationSurface, -1);
            } else {
                oplusDragZoomFoldAnimationManager4.mAnimationTransaction.setRelativeLayer(this.mTotalDimSurface, this.mDragFullSurface, -1);
            }
            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setBackgroundBlurRadius(this.mTotalDimSurface, i3).setAlpha(this.mTotalDimSurface, 0.5f);
            OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager5 = OplusDragZoomFoldAnimationManager.this;
            oplusDragZoomFoldAnimationManager5.initDimSurfaceBuffer(oplusDragZoomFoldAnimationManager5.mAnimationTransaction, this.mTotalDimSurface, oplusDragZoomFoldAnimationManager5.mScreenWidth, oplusDragZoomFoldAnimationManager5.mScreenHeight, -16777216);
            if (OplusDragZoomFoldAnimationManager.this.isInRemindMode()) {
                OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager6 = OplusDragZoomFoldAnimationManager.this;
                drawTotalDimSurface(oplusDragZoomFoldAnimationManager6.mAnimationTransaction, this.mTotalDimSurface, oplusDragZoomFoldAnimationManager6.mScreenWidth, oplusDragZoomFoldAnimationManager6.mScreenHeight);
            }
        }

        private boolean initialTotalSurface() {
            Rect rect = this.mInitialTotalCrop;
            OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager = OplusDragZoomFoldAnimationManager.this;
            rect.set(0, 0, oplusDragZoomFoldAnimationManager.mScreenWidth, oplusDragZoomFoldAnimationManager.mScreenHeight);
            this.mCurrentTotalCrop.set(this.mInitialTotalCrop);
            this.mTotalLeashPosition.set(0, 0);
            this.mRootSplitSurface = null;
            return false;
        }

        private void startHideDimAnimation() {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.zoom.draganimation.OplusDragZoomFoldAnimationManager.OplusDragZoomFoldAnimationStateRecorder.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder = OplusDragZoomFoldAnimationStateRecorder.this;
                    if (!oplusDragZoomFoldAnimationStateRecorder.mIsSplitMode) {
                        OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setAlpha(oplusDragZoomFoldAnimationStateRecorder.mFullDimSurface, 1.0f - fFloatValue);
                    }
                    OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder2 = OplusDragZoomFoldAnimationStateRecorder.this;
                    OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setAlpha(oplusDragZoomFoldAnimationStateRecorder2.mZoomDimSurface, 1.0f - fFloatValue).apply();
                }
            });
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.zoom.draganimation.OplusDragZoomFoldAnimationManager.OplusDragZoomFoldAnimationStateRecorder.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    Slog.d(OplusDragZoomFoldAnimationManager.TAG, "### dimAnimator Cancel");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    Slog.d(OplusDragZoomFoldAnimationManager.TAG, "### dimAnimator end");
                    SurfaceControl surfaceControl = OplusDragZoomFoldAnimationStateRecorder.this.mZoomTopSurface;
                    if (surfaceControl != null && surfaceControl.isValid()) {
                        OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder = OplusDragZoomFoldAnimationStateRecorder.this;
                        OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setCornerRadius(oplusDragZoomFoldAnimationStateRecorder.mZoomTopSurface, 0.0f).setWindowCrop(OplusDragZoomFoldAnimationStateRecorder.this.mZoomTopSurface, null).apply();
                    }
                    OplusDragZoomFoldAnimationStateRecorder.this.finishDragAnimationUnCheck();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(OplusDragZoomFoldAnimationStateRecorder.this.mCurrentAnimationState, OplusDragZoomFoldAnimationManager.TAG, new StringBuilder("### start dimAnimator gestureStae:"));
                }
            });
            valueAnimatorOfFloat.start();
        }

        private void startTransferToNormalAnimation(final Rect rect, final Rect rect2, final Point point, final Point point2) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.zoom.draganimation.OplusDragZoomFoldAnimationManager.OplusDragZoomFoldAnimationStateRecorder.1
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
                    OplusDragZoomFoldAnimationStateRecorder oplusDragZoomFoldAnimationStateRecorder = OplusDragZoomFoldAnimationStateRecorder.this;
                    SurfaceControl surfaceControl = oplusDragZoomFoldAnimationStateRecorder.mIsSplitMode ? oplusDragZoomFoldAnimationStateRecorder.mTotalAinmationSurface : oplusDragZoomFoldAnimationStateRecorder.mDragFullSurface;
                    if (surfaceControl == null || !surfaceControl.isValid()) {
                        return;
                    }
                    OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setWindowCrop(surfaceControl, rect5).setPosition(surfaceControl, f, f2);
                    OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.apply();
                }
            });
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.zoom.draganimation.OplusDragZoomFoldAnimationManager.OplusDragZoomFoldAnimationStateRecorder.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    Slog.d(OplusDragZoomFoldAnimationManager.TAG, "### startTransferToNormalAnimation Cancel");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    Slog.d(OplusDragZoomFoldAnimationManager.TAG, "### startTransferToNormalAnimation end");
                    OplusDragZoomFoldAnimationStateRecorder.this.finishDragAnimationUnCheck();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(OplusDragZoomFoldAnimationStateRecorder.this.mCurrentAnimationState, OplusDragZoomFoldAnimationManager.TAG, new StringBuilder("### startTransferToNormalAnimation gestureStae:"));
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
                LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mMoveOverMode, OplusDragZoomFoldAnimationManager.TAG, new StringBuilder("finishGestureAnimation:"));
                resetAnimationSurface();
                int i2 = this.mMoveOverMode;
                if ((i2 == 13 || i2 == 15) && OplusDragZoomFoldAnimationManager.this.isInRemindMode()) {
                    OplusDragZoomFoldAnimationManager.this.setRemindMode(1);
                }
                resetAllState();
            }
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void finishGestureAnimation() {
            StringBuilder sb = new StringBuilder("###finishGestureAnimation mFinishGestureAnimation:");
            sb.append(this.mFinishGestureAnimation);
            sb.append(" mCurrentAnimationState:");
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mCurrentAnimationState, OplusDragZoomFoldAnimationManager.TAG, sb);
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
            if (i == 13 || i == 15) {
                transferToSplit(i);
            } else if (i == 5 || i == 7) {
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

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void prepareTransferAnimation(int i) {
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            this.mAnimationOperation.cancleCurrentAnimation();
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            Point point = new Point();
            Rect rect3 = new Rect();
            Point point2 = new Point();
            if (i == 4) {
                f = 0.5f;
                rect.set(this.mInitialZoomCrop);
                if (this.mIsSplitMode) {
                    rect2.set(this.mInitialTotalCrop);
                    f2 = 0.0f;
                    f3 = 0.0f;
                    f4 = 0.0f;
                    f5 = 0.0f;
                    f6 = 0.0f;
                    f7 = 0.0f;
                    f8 = 0.0f;
                    f9 = 0.0f;
                    f10 = 1.0f;
                    f11 = 1.0f;
                } else {
                    rect3.set(this.mInitialFullCrop);
                    f2 = 0.0f;
                    f3 = 0.0f;
                    f10 = 0.0f;
                    f4 = 0.0f;
                    f11 = 0.0f;
                    f5 = 0.0f;
                    f6 = 0.0f;
                    f7 = 0.0f;
                    f8 = 0.0f;
                    f9 = 0.0f;
                }
            } else if (i == 6) {
                f = 0.5f;
                rect.set(this.mInitialZoomCrop);
                if (this.mIsSplitMode) {
                    rect2.set(0, 0, this.mInitialTotalCrop.width() - OplusDragZoomFoldAnimationManager.this.mTotalShift, this.mInitialTotalCrop.height());
                    point.set(OplusDragZoomFoldAnimationManager.this.mTotalShift, 0);
                    f2 = 0.0f;
                    f4 = 0.0f;
                    f5 = 0.0f;
                    f6 = 0.0f;
                    f7 = 0.0f;
                    f8 = 0.0f;
                    f9 = 0.0f;
                    f3 = 66.0f;
                    f10 = 1.0f;
                    f11 = 1.0f;
                } else {
                    rect3.set(0, 0, this.mInitialFullCrop.width() - OplusDragZoomFoldAnimationManager.this.mTotalShift, this.mInitialFullCrop.height());
                    point2.set(OplusDragZoomFoldAnimationManager.this.mTotalShift, 0);
                    f2 = 0.0f;
                    f3 = 0.0f;
                    f10 = 0.0f;
                    f4 = 0.0f;
                    f11 = 0.0f;
                    f5 = 0.0f;
                    f6 = 0.0f;
                    f7 = 0.0f;
                    f8 = 0.0f;
                    f9 = 66.0f;
                }
            } else if (i == 8) {
                f = 0.5f;
                rect.set(this.mInitialZoomCrop);
                boolean z = this.mIsSplitMode;
                OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager = OplusDragZoomFoldAnimationManager.this;
                if (z) {
                    rect2.set(oplusDragZoomFoldAnimationManager.mTotalShift, 0, this.mInitialTotalCrop.width(), this.mInitialTotalCrop.height());
                    point.set(-OplusDragZoomFoldAnimationManager.this.mTotalShift, 0);
                    f2 = 0.0f;
                    f4 = 0.0f;
                    f5 = 0.0f;
                    f6 = 0.0f;
                    f7 = 0.0f;
                    f8 = 0.0f;
                    f9 = 0.0f;
                    f3 = 66.0f;
                    f10 = 1.0f;
                    f11 = 1.0f;
                } else {
                    rect3.set(oplusDragZoomFoldAnimationManager.mTotalShift, 0, this.mInitialFullCrop.width(), this.mInitialFullCrop.height());
                    point2.set(-OplusDragZoomFoldAnimationManager.this.mTotalShift, 0);
                    f2 = 0.0f;
                    f3 = 0.0f;
                    f10 = 0.0f;
                    f4 = 0.0f;
                    f11 = 0.0f;
                    f5 = 0.0f;
                    f6 = 0.0f;
                    f7 = 0.0f;
                    f8 = 0.0f;
                    f9 = 66.0f;
                }
            } else if (i == 14) {
                f = 0.5f;
                int iWidth = (this.mInitialZoomCrop.width() - OplusDragZoomFoldAnimationManager.this.mStableSplitWidth) / 2;
                int iWidth2 = this.mInitialZoomCrop.width();
                OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager2 = OplusDragZoomFoldAnimationManager.this;
                rect.set(iWidth, 0, (iWidth2 + oplusDragZoomFoldAnimationManager2.mStableSplitWidth) / 2, oplusDragZoomFoldAnimationManager2.mStableSplitHeight);
                if (this.mIsSplitMode) {
                    rect2.set(this.mInitialTotalCrop);
                    float f14 = OplusDragZoomFoldAnimationManager.this.mLeftChildScale;
                    if (this.mIsSideOnLeftOrTop) {
                        f10 = f14;
                        f3 = 0.0f;
                        f5 = 0.0f;
                        f7 = 0.0f;
                        f8 = 0.0f;
                        f9 = 0.0f;
                        f4 = 0.5f;
                        f2 = 1.0f;
                        f11 = 1.0f;
                        f6 = 88.0f;
                    } else {
                        f10 = f14;
                        f3 = 0.0f;
                        f5 = 0.0f;
                        f6 = 0.0f;
                        f8 = 0.0f;
                        f9 = 0.0f;
                        f4 = 0.5f;
                        f2 = 1.0f;
                        f11 = 1.0f;
                        f7 = 88.0f;
                    }
                } else {
                    rect3.set(this.mFullRightCrop);
                    f3 = 0.0f;
                    f10 = 0.0f;
                    f4 = 0.0f;
                    f11 = 0.0f;
                    f5 = 0.0f;
                    f6 = 0.0f;
                    f7 = 0.0f;
                    f9 = 0.0f;
                    f2 = 1.0f;
                    f8 = 1.0f;
                }
            } else if (i != 16) {
                f = 0.5f;
                f2 = 0.0f;
                f3 = 0.0f;
                f10 = 0.0f;
                f4 = 0.0f;
                f11 = 0.0f;
                f5 = 0.0f;
                f6 = 0.0f;
                f7 = 0.0f;
                f8 = 0.0f;
                f9 = 0.0f;
            } else {
                int iWidth3 = (this.mInitialZoomCrop.width() - OplusDragZoomFoldAnimationManager.this.mStableSplitWidth) / 2;
                int iWidth4 = this.mInitialZoomCrop.width();
                OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager3 = OplusDragZoomFoldAnimationManager.this;
                f = 0.5f;
                rect.set(iWidth3, 0, (iWidth4 + oplusDragZoomFoldAnimationManager3.mStableSplitWidth) / 2, oplusDragZoomFoldAnimationManager3.mStableSplitHeight);
                if (this.mIsSplitMode) {
                    rect2.set(this.mInitialTotalCrop);
                    float f15 = OplusDragZoomFoldAnimationManager.this.mRightChildScale;
                    if (this.mIsSideOnLeftOrTop) {
                        f11 = f15;
                        f3 = 0.0f;
                        f4 = 0.0f;
                        f6 = 0.0f;
                        f8 = 0.0f;
                        f9 = 0.0f;
                        f5 = 0.5f;
                        f2 = 1.0f;
                        f10 = 1.0f;
                        f7 = 88.0f;
                    } else {
                        f11 = f15;
                        f3 = 0.0f;
                        f4 = 0.0f;
                        f7 = 0.0f;
                        f8 = 0.0f;
                        f9 = 0.0f;
                        f5 = 0.5f;
                        f2 = 1.0f;
                        f10 = 1.0f;
                        f6 = 88.0f;
                    }
                } else {
                    rect3.set(this.mFullLeftCrop);
                    f3 = 0.0f;
                    f10 = 0.0f;
                    f4 = 0.0f;
                    f11 = 0.0f;
                    f5 = 0.0f;
                    f6 = 0.0f;
                    f7 = 0.0f;
                    f9 = 0.0f;
                    f2 = 1.0f;
                    f8 = 1.0f;
                }
            }
            float fAbs = Math.abs(f2 - this.mCurrentZoomDimAlpha);
            float f16 = 0.0f <= fAbs ? fAbs : 0.0f;
            float fAbs2 = Math.abs(rect.width() - this.mCurrentZoomCrop.width()) / (this.mInitialZoomCrop.width() - OplusDragZoomFoldAnimationManager.this.mStableSplitWidth);
            if (f16 <= fAbs2) {
                f16 = fAbs2;
            }
            float fAbs3 = Math.abs(rect.height() - this.mCurrentZoomCrop.height()) / (this.mInitialZoomCrop.height() - OplusDragZoomFoldAnimationManager.this.mStableSplitHeight);
            if (f16 <= fAbs3) {
                f16 = fAbs3;
            }
            float fAbs4 = Math.abs(f3 - this.mCurrentTotalCornerRadius) / 66.0f;
            if (f16 <= fAbs4) {
                f16 = fAbs4;
            }
            float fMax = Math.max(Math.abs(rect2.left - this.mCurrentTotalCrop.left), Math.abs(rect2.right - this.mCurrentTotalCrop.right)) / (OplusDragZoomFoldAnimationManager.this.mScreenWidth / 2);
            if (f16 <= fMax) {
                f16 = fMax;
            }
            float fAbs5 = Math.abs(point.x - this.mTotalLeashPosition.x) / OplusDragZoomFoldAnimationManager.this.mTotalShift;
            if (f16 <= fAbs5) {
                f16 = fAbs5;
            }
            float fAbs6 = Math.abs(f10 - (this.mIsSideOnLeftOrTop ? this.mSideCurrentScale : this.mMainCurrentScale)) / (1.0f - OplusDragZoomFoldAnimationManager.this.mLeftChildScale);
            if (f16 <= fAbs6) {
                f16 = fAbs6;
            }
            float fAbs7 = Math.abs(f4 - (this.mIsSideOnLeftOrTop ? this.mSideCurrentDimAlpha : this.mMainCurrentDimAlpha)) / f;
            if (f16 <= fAbs7) {
                f16 = fAbs7;
            }
            float fAbs8 = Math.abs(f11 - (this.mIsSideOnLeftOrTop ? this.mMainCurrentScale : this.mSideCurrentScale)) / (1.0f - OplusDragZoomFoldAnimationManager.this.mRightChildScale);
            if (f16 <= fAbs8) {
                f16 = fAbs8;
            }
            float fAbs9 = Math.abs(f5 - (this.mIsSideOnLeftOrTop ? this.mMainCurrentDimAlpha : this.mSideCurrentDimAlpha)) / f;
            if (f16 <= fAbs9) {
                f16 = fAbs9;
            }
            float fAbs10 = Math.abs(f6 - this.mSideCurrentCornerRadius) / 88.0f;
            if (f16 <= fAbs10) {
                f16 = fAbs10;
            }
            float fAbs11 = Math.abs(f7 - this.mMainCurrentCornerRadius) / 88.0f;
            if (f16 <= fAbs11) {
                f16 = fAbs11;
            }
            float f17 = f2;
            float fMax2 = Math.max(Math.abs(rect3.left - this.mCurrentFullCrop.left), Math.abs(rect3.right - this.mCurrentFullCrop.right)) / (OplusDragZoomFoldAnimationManager.this.mScreenWidth / 2);
            if (f16 <= fMax2) {
                f16 = fMax2;
            }
            float fAbs12 = Math.abs(f8 - this.mCurrentFullDimAlpha);
            if (f16 <= fAbs12) {
                f16 = fAbs12;
            }
            float fAbs13 = Math.abs(f9 - this.mCurrentFullCorner) / 66.0f;
            if (f16 <= fAbs13) {
                f16 = fAbs13;
            }
            float fAbs14 = Math.abs(point2.x - this.mCurrentFullPosition.x) / OplusDragZoomFoldAnimationManager.this.mTotalShift;
            float f18 = f16 > fAbs14 ? f16 : fAbs14;
            Rect rect4 = new Rect(this.mCurrentZoomCrop);
            Rect rect5 = new Rect(this.mCurrentTotalCrop);
            Point point3 = new Point(this.mTotalLeashPosition);
            Rect rect6 = new Rect(this.mCurrentFullCrop);
            Point point4 = new Point(this.mCurrentFullPosition);
            int i2 = (int) (150.0f * f18);
            if (i2 == 0) {
                this.mCurrentAnimationState = i - 1;
                LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mCurrentAnimationState, OplusDragZoomFoldAnimationManager.TAG, new StringBuilder("not need animation mCurrentAnimationState="));
                if (this.mCurrentAnimationState == 3) {
                    if (!OplusDragZoomFoldAnimationManager.this.isInRemindMode() || getDragState()) {
                        finishDragAnimationUnCheck();
                        return;
                    }
                    return;
                }
                return;
            }
            OplusFoldDragZoomAnimationOperation oplusFoldDragZoomAnimationOperation = this.mAnimationOperation;
            float f19 = this.mCurrentZoomDimAlpha;
            float f20 = this.mCurrentTotalCornerRadius;
            boolean z2 = this.mIsSideOnLeftOrTop;
            float f21 = z2 ? this.mSideCurrentScale : this.mMainCurrentScale;
            float f22 = z2 ? this.mSideCurrentDimAlpha : this.mMainCurrentDimAlpha;
            float f23 = z2 ? this.mMainCurrentScale : this.mSideCurrentScale;
            if (z2) {
                f12 = f23;
                f13 = this.mMainCurrentDimAlpha;
            } else {
                f12 = f23;
                f13 = this.mSideCurrentDimAlpha;
            }
            oplusFoldDragZoomAnimationOperation.prepareNextAnimation(f17, f19, fAbs, rect, rect4, fAbs3, rect2, rect5, fMax, point, point3, fAbs5, f3, f20, fAbs4, f10, f21, fAbs6, f4, f22, fAbs7, f11, f12, fAbs8, f5, f13, fAbs9, f6, this.mSideCurrentCornerRadius, fAbs10, f7, this.mMainCurrentCornerRadius, fAbs11, rect3, rect6, fMax2, f8, this.mCurrentFullDimAlpha, fAbs12, f9, this.mCurrentFullCorner, fAbs13, point2, point4, fAbs14, f18, i2, i);
            this.mAnimationOperation.startNextAnimation();
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void prepareZoomToSplitAnimation() {
            Rect rect = new Rect();
            Point point = new Point();
            boolean z = this.mIsSplitMode;
            int i = this.mCurrentAnimationState;
            if (z) {
                if (i == 13) {
                    rect.set(0, 0, (this.mIsSideOnLeftOrTop ? this.mSideLeashInitialRect : this.mMainLeashInitialRect).width(), (this.mIsSideOnLeftOrTop ? this.mSideLeashInitialRect : this.mMainLeashInitialRect).height());
                    boolean z2 = this.mIsSideOnLeftOrTop;
                    OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager = OplusDragZoomFoldAnimationManager.this;
                    int i2 = (z2 ? oplusDragZoomFoldAnimationManager.mSplitScreenController.getSideRect() : oplusDragZoomFoldAnimationManager.mSplitScreenController.getMainRect()).left;
                    boolean z3 = this.mIsSideOnLeftOrTop;
                    OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager2 = OplusDragZoomFoldAnimationManager.this;
                    point.set(i2, (z3 ? oplusDragZoomFoldAnimationManager2.mSplitScreenController.getSideRect() : oplusDragZoomFoldAnimationManager2.mSplitScreenController.getMainRect()).top);
                    boolean z4 = this.mIsSideOnLeftOrTop;
                    this.mTargetSurface = z4 ? this.mSideSurface : this.mMainSurface;
                    this.mTargetLeashSurface = z4 ? this.mSideTopLeashSurface : this.mMainTopLeashSurface;
                    this.mTargetDimSurface = z4 ? this.mSideDimSurface : this.mMainDimSurface;
                } else if (i == 15) {
                    rect.set(0, 0, (this.mIsSideOnLeftOrTop ? this.mMainLeashInitialRect : this.mSideLeashInitialRect).width(), (this.mIsSideOnLeftOrTop ? this.mMainLeashInitialRect : this.mSideLeashInitialRect).height());
                    boolean z5 = this.mIsSideOnLeftOrTop;
                    OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager3 = OplusDragZoomFoldAnimationManager.this;
                    int i3 = (z5 ? oplusDragZoomFoldAnimationManager3.mSplitScreenController.getMainRect() : oplusDragZoomFoldAnimationManager3.mSplitScreenController.getSideRect()).left;
                    boolean z6 = this.mIsSideOnLeftOrTop;
                    OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager4 = OplusDragZoomFoldAnimationManager.this;
                    point.set(i3, (z6 ? oplusDragZoomFoldAnimationManager4.mSplitScreenController.getMainRect() : oplusDragZoomFoldAnimationManager4.mSplitScreenController.getSideRect()).top);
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
            }
            Rect rect4 = new Rect(0, 0, (int) (this.mCurrentZoomCrop.width() * this.mInitialZoomScale), (int) (this.mCurrentZoomCrop.height() * this.mInitialZoomScale));
            float f = this.mCurrentDragSurfacePosition.x;
            float f2 = this.mCurrentZoomCrop.left;
            float f3 = this.mInitialZoomScale;
            int i4 = (int) ((f2 * f3) + f);
            int i5 = (int) ((r3.top * f3) + r1.y);
            OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager5 = OplusDragZoomFoldAnimationManager.this;
            oplusDragZoomFoldAnimationManager5.mSplitScreenController.attachToDisplayArea(0, this.mZoomTopSurface, oplusDragZoomFoldAnimationManager5.mAnimationTransaction);
            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.setLayer(this.mZoomTopSurface, 30004).setRelativeLayer(this.mIsSplitMode ? this.mTotalAinmationSurface : this.mDragFullSurface, this.mZoomTopSurface, -1).setPosition(this.mZoomTopSurface, i4, i5).setWindowCrop(this.mZoomTopSurface, rect4).setCornerRadius(this.mZoomTopSurface, this.mInitialZoomScale * 61.0f).reparent(this.mZoomDimSurface, this.mZoomTopSurface).setMatrix(this.mZoomDimSurface, 1.0f, 0.0f, 0.0f, 1.0f);
            adjustDimPosition(this.mZoomDimSurface, 1.0f, 1.0f, this.mCurrentZoomDimCrop, rect4, this.mInitialZoomCrop, OplusDragZoomFoldAnimationManager.this.mAnimationTransaction);
            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.apply();
            OplusDragZoomFoldAnimationManager.this.mStateManager.requestChangeZoomTask(4, false);
            startTransferToSplitAnimation(rect, rect4, point, new Point(i4, i5));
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
            SurfaceControl surfaceControl = this.mZoomDimSurface;
            if (surfaceControl != null && surfaceControl.isValid()) {
                OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.remove(this.mZoomDimSurface);
            }
            SurfaceControl surfaceControl2 = this.mFullDimSurface;
            if (surfaceControl2 != null && surfaceControl2.isValid()) {
                OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.remove(this.mFullDimSurface);
            }
            SurfaceControl surfaceControl3 = this.mTotalDimSurface;
            if (surfaceControl3 != null && surfaceControl3.isValid()) {
                OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.remove(this.mTotalDimSurface);
            }
            SurfaceControl surfaceControl4 = this.mSideDimSurface;
            if (surfaceControl4 != null && surfaceControl4.isValid()) {
                OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.remove(this.mSideDimSurface);
            }
            SurfaceControl surfaceControl5 = this.mMainDimSurface;
            if (surfaceControl5 != null && surfaceControl5.isValid()) {
                OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.remove(this.mMainDimSurface);
            }
            SurfaceControl surfaceControl6 = this.mTotalAinmationSurface;
            if (surfaceControl6 != null && surfaceControl6.isValid()) {
                SurfaceControl surfaceControl7 = this.mRootSplitSurface;
                if (surfaceControl7 != null && surfaceControl7.isValid()) {
                    OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager = OplusDragZoomFoldAnimationManager.this;
                    oplusDragZoomFoldAnimationManager.mSplitScreenController.attachToDisplayArea(0, this.mRootSplitSurface, oplusDragZoomFoldAnimationManager.mAnimationTransaction);
                }
                OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.remove(this.mTotalAinmationSurface);
            }
            SurfaceControl surfaceControl8 = this.mDragFullSurface;
            if (surfaceControl8 != null && surfaceControl8.isValid()) {
                SurfaceControl surfaceControl9 = this.mFullSurface;
                if (surfaceControl9 != null && surfaceControl9.isValid() && (i = this.mMoveOverMode) != 13 && i != 15) {
                    OplusDragZoomFoldAnimationManager oplusDragZoomFoldAnimationManager2 = OplusDragZoomFoldAnimationManager.this;
                    oplusDragZoomFoldAnimationManager2.mSplitScreenController.attachToDisplayArea(0, this.mFullSurface, oplusDragZoomFoldAnimationManager2.mAnimationTransaction);
                }
                OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.remove(this.mDragFullSurface);
            }
            SurfaceControl surfaceControl10 = this.mSideTopLeashSurface;
            if (surfaceControl10 != null && surfaceControl10.isValid()) {
                SurfaceControl surfaceControl11 = this.mSideTopSurface;
                if (surfaceControl11 != null && surfaceControl11.isValid() && ((!(z = this.mIsSideOnLeftOrTop) || this.mMoveOverMode != 13) && (z || this.mMoveOverMode != 15))) {
                    OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.reparent(this.mSideTopSurface, this.mSideSurface);
                }
                OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.remove(this.mSideTopLeashSurface);
            }
            SurfaceControl surfaceControl12 = this.mMainTopLeashSurface;
            if (surfaceControl12 != null && surfaceControl12.isValid()) {
                boolean z2 = this.mIsSideOnLeftOrTop;
                if ((!z2 || this.mMoveOverMode != 15) && (z2 || this.mMoveOverMode != 13)) {
                    OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.reparent(this.mMainTopSurface, this.mMainSurface);
                }
                OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.remove(this.mMainTopLeashSurface);
            }
            OplusDragZoomFoldAnimationManager.this.mAnimationTransaction.apply();
        }

        @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager.OplusDragZoomAnimationStateRecorder
        public void startGestureAnimation() {
            if (this.mCurrentAnimationState == 0) {
                this.mCurrentAnimationState = 1;
                resetAllState();
                try {
                    initialDragAnimation();
                    vibrateWidthSpecilEffect(1);
                    Slog.d(OplusDragZoomFoldAnimationManager.TAG, "initialDragAnimation over:" + getDragState());
                    if (getDragState()) {
                        finishDragAnimationUnCheck();
                    } else {
                        this.mCurrentAnimationState = 2;
                    }
                } catch (Exception e) {
                    this.mCurrentAnimationState = 0;
                    Slog.e(OplusDragZoomFoldAnimationManager.TAG, "###drag zoom error:" + e);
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

    public OplusDragZoomFoldAnimationManager(Context context, ZoomStateManager zoomStateManager, SplitScreenController splitScreenController) {
        super(context, zoomStateManager, splitScreenController);
        this.mRecorder = new OplusDragZoomFoldAnimationStateRecorder();
        this.mHandler = new Handler(OplusZoomAnimationControlThread.getInstance().getLooper()) { // from class: com.oplus.zoom.draganimation.OplusDragZoomFoldAnimationManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    if (OplusDragZoomFoldAnimationManager.this.allowEnterSplitMode()) {
                        OplusDragZoomFoldAnimationManager.this.mRecorder.startGestureAnimation();
                    }
                } else if (i == 1) {
                    OplusDragZoomFoldAnimationManager.this.mRecorder.transferToState(((Integer) message.obj).intValue());
                } else {
                    if (i != 2) {
                        return;
                    }
                    OplusDragZoomFoldAnimationManager.this.mRecorder.finishGestureAnimation();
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
        if (DividerOrientation.isForceHorizontalDivisionMode()) {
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
                    messageObtainMessage2.obj = 13;
                } else {
                    messageObtainMessage2.obj = 15;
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
        int i3 = this.mRemindLeftDistance;
        if (i3 <= i && i <= this.mRemindRightDistance) {
            this.mAllReadyInHotArea = false;
            Message messageObtainMessage = this.mHandler.obtainMessage();
            messageObtainMessage.what = 1;
            messageObtainMessage.obj = 3;
            this.mHandler.sendMessage(messageObtainMessage);
            return;
        }
        int i4 = this.mLeftDistance;
        if ((i4 <= i && i < i3) || (this.mRemindRightDistance < i && i <= this.mRightDistance)) {
            this.mAllReadyInHotArea = false;
            Message messageObtainMessage2 = this.mHandler.obtainMessage();
            messageObtainMessage2.what = 1;
            if (i < this.mRemindLeftDistance) {
                messageObtainMessage2.obj = 5;
            } else {
                messageObtainMessage2.obj = 7;
            }
            this.mHandler.sendMessage(messageObtainMessage2);
            return;
        }
        if (i < i4 && !this.mAllReadyInHotArea) {
            this.mAllReadyInHotArea = true;
            Message messageObtainMessage3 = this.mHandler.obtainMessage();
            messageObtainMessage3.what = 1;
            messageObtainMessage3.obj = 13;
            this.mHandler.sendMessageDelayed(messageObtainMessage3, 300L);
            return;
        }
        if (this.mRightDistance >= i || this.mAllReadyInHotArea) {
            return;
        }
        this.mAllReadyInHotArea = true;
        Message messageObtainMessage4 = this.mHandler.obtainMessage();
        messageObtainMessage4.what = 1;
        messageObtainMessage4.obj = 15;
        this.mHandler.sendMessageDelayed(messageObtainMessage4, 300L);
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
        if (!isInRemindMode() || DividerOrientation.isForceHorizontalDivisionMode()) {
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
            if (currentAnimationState == 13 || currentAnimationState == 14 || currentAnimationState == 15 || currentAnimationState == 16) {
                this.mRecorder.mLastMoveToSplit = true;
            }
            if (currentAnimationState == 6 || currentAnimationState == 5 || currentAnimationState == 8 || currentAnimationState == 7 || currentAnimationState == 3 || currentAnimationState == 4) {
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
        int i3 = this.mScreenWidth;
        this.mLeftDistance = (int) (i3 * HORIZONTAL_RATIO_FOLD);
        this.mRightDistance = (int) (i3 * 0.9533f);
        if (DividerOrientation.isForceHorizontalDivisionMode()) {
            int i4 = this.mScreenHeight;
            int i5 = (int) (i4 * CHANGE_REGION_RATIO_PHONE);
            this.mTopDistance = i5;
            this.mBottomDistance = i4 - i5;
        }
        int i6 = this.mScreenWidth;
        this.mRemindLeftDistance = (int) (i6 * 0.25f);
        this.mRemindRightDistance = (int) (i6 * 0.75f);
        this.mRecorder.setCurrentAnimationState(0);
        this.mRecorder.setDragState(false);
        int i7 = this.mScreenWidth;
        this.mTotalShift = (int) (i7 * FOLDER_HORIZONTAL_SHIFT_RATIO);
        float f = i7 * FOLDER_STABLE_WIDTH_PROPORTION;
        float f2 = this.mRecorder.mZoomScale;
        this.mStableSplitWidth = (int) (f / f2);
        this.mStableSplitHeight = (int) ((this.mScreenHeight * FOLDER_STABLE_HEIGHT_PROPORTION) / f2);
    }

    @Override // com.oplus.zoom.draganimation.OplusDragZoomBaseAnimationManager
    public boolean isInChangeState() {
        return false;
    }
}
