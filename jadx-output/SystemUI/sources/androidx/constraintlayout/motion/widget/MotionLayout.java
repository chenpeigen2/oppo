package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.motion.utils.ArcCurveFit;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Flow;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.core.widgets.Placeholder;
import androidx.constraintlayout.core.widgets.VirtualLayout;
import androidx.constraintlayout.core.widgets.WidgetContainer;
import androidx.constraintlayout.motion.utils.StopLogic;
import androidx.constraintlayout.motion.utils.ViewOscillator;
import androidx.constraintlayout.motion.widget.MotionController;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.motion.widget.TouchResponse;
import androidx.constraintlayout.motion.widget.ViewTransition;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayoutStates;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.R$styleable;
import androidx.constraintlayout.widget.StateSet;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.widget.NestedScrollView;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplus.zoom.common.ZoomDCSManager;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class MotionLayout extends ConstraintLayout implements NestedScrollingParent3 {
    public static boolean IS_IN_EDIT_MODE;
    public long mAnimationStartTime;
    public int mBeginState;
    public final RectF mBoundsCheck;
    public int mCurrentState;
    public int mDebugPath;
    public final DecelerateInterpolator mDecelerateLogic;
    public boolean mDelayedApply;
    public DesignTool mDesignTool;
    public DevModeDraw mDevModeDraw;
    public int mEndState;
    public int mEndWrapHeight;
    public int mEndWrapWidth;
    public final HashMap mFrameArrayList;
    public int mFrames;
    public int mHeightMeasureMode;
    public boolean mInLayout;
    public boolean mInTransition;
    public boolean mInteractionEnabled;
    public MotionInterpolator mInterpolator;
    public Matrix mInverseMatrix;
    public boolean mKeepAnimating;
    public final KeyCache mKeyCache;
    public long mLastDrawTime;
    public float mLastFps;
    public int mLastHeightMeasureSpec;
    public int mLastLayoutHeight;
    public int mLastLayoutWidth;
    public float mLastVelocity;
    public int mLastWidthMeasureSpec;
    public float mListenerPosition;
    public int mListenerState;
    public boolean mMeasureDuringTransition;
    public final Model mModel;
    public boolean mNeedsFireTransitionCompleted;
    public ViewTransition$$ExternalSyntheticLambda0 mOnComplete;
    public ArrayList mOnHideHelpers;
    public ArrayList mOnShowHelpers;
    public float mPostInterpolationPosition;
    public final HashMap mPreRotate;
    public Interpolator mProgressInterpolator;
    public View mRegionView;
    public MotionScene mScene;
    public float mScrollTargetDT;
    public float mScrollTargetDX;
    public float mScrollTargetDY;
    public long mScrollTargetTime;
    public int mStartWrapHeight;
    public int mStartWrapWidth;
    public StateCache mStateCache;
    public final StopLogic mStopLogic;
    public final Rect mTempRect;
    public boolean mTemporalInterpolator;
    public final ArrayList mTransitionCompleted;
    public float mTransitionDuration;
    public float mTransitionGoalPosition;
    public boolean mTransitionInstantly;
    public float mTransitionLastPosition;
    public long mTransitionLastTime;
    public TransitionListener mTransitionListener;
    public CopyOnWriteArrayList mTransitionListeners;
    public float mTransitionPosition;
    public TransitionState mTransitionState;
    public boolean mUndergoingMotion;
    public int mWidthMeasureMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
            switch (this.$r8$classId) {
                case 0:
                    ((MotionLayout) this.this$0).mStateCache.apply();
                    break;
                case 1:
                    ((MotionLayout) this.this$0).mStateCache.apply();
                    break;
                default:
                    ((View) this.this$0).setNestedScrollingEnabled(true);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class DecelerateInterpolator extends MotionInterpolator {
        public float mMaxA;
        public float mInitialV = 0.0f;
        public float mCurrentP = 0.0f;

        public DecelerateInterpolator() {
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = this.mInitialV;
            float f3 = this.mMaxA;
            if (f2 > 0.0f) {
                float f4 = f2 / f3;
                if (f4 < f) {
                    f = f4;
                }
                float f5 = f3 * f;
                MotionLayout.this.mLastVelocity = f2 - f5;
                return ((f2 * f) - ((f5 * f) / 2.0f)) + this.mCurrentP;
            }
            float f6 = (-f2) / f3;
            if (f6 < f) {
                f = f6;
            }
            float f7 = f3 * f;
            MotionLayout.this.mLastVelocity = f7 + f2;
            return Cam$$ExternalSyntheticOutline0.m$1(f7, f, 2.0f, f2 * f) + this.mCurrentP;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionInterpolator
        public float getVelocity() {
            return MotionLayout.this.mLastVelocity;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class DevModeDraw {
        public Rect mBounds;
        public Paint mFillPaint;
        public int mKeyFrameCount;
        public float[] mKeyFramePoints;
        public Paint mPaint;
        public Paint mPaintGraph;
        public Paint mPaintKeyframes;
        public Path mPath;
        public int[] mPathMode;
        public float[] mPoints;
        public float[] mRectangle;
        public int mShadowTranslate;
        public Paint mTextPaint;
        public /* synthetic */ MotionLayout this$0;

        public final void drawAll(Canvas canvas, int i, int i2, MotionController motionController) {
            Canvas canvas2;
            int width;
            int height;
            boolean z;
            float f;
            float f2;
            int[] iArr = this.mPathMode;
            boolean z2 = false;
            if (i == 4) {
                int i3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (i3 < this.mKeyFrameCount) {
                    int i4 = iArr[i3];
                    boolean z5 = z3;
                    if (i4 == 1) {
                        z5 = true;
                    }
                    if (i4 == 0) {
                        z4 = true;
                    }
                    i3++;
                    z3 = z5;
                    z4 = z4;
                }
                if (z3) {
                    float[] fArr = this.mPoints;
                    canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.mPaintGraph);
                }
                if (z4) {
                    drawPathCartesian(canvas);
                }
            }
            if (i == 2) {
                float[] fArr2 = this.mPoints;
                canvas2 = canvas;
                canvas2.drawLine(fArr2[0], fArr2[1], fArr2[fArr2.length - 2], fArr2[fArr2.length - 1], this.mPaintGraph);
            } else {
                canvas2 = canvas;
            }
            if (i == 3) {
                drawPathCartesian(canvas);
            }
            canvas2.drawLines(this.mPoints, this.mPaint);
            View view = motionController.mView;
            if (view != null) {
                width = view.getWidth();
                height = motionController.mView.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            int i5 = 1;
            while (i5 < i2 - 1) {
                if (i == 4 && iArr[i5 - 1] == 0) {
                    z = z2;
                } else {
                    float[] fArr3 = this.mKeyFramePoints;
                    int i6 = i5 * 2;
                    float f3 = fArr3[i6];
                    float f4 = fArr3[i6 + 1];
                    this.mPath.reset();
                    z = z2;
                    this.mPath.moveTo(f3, f4 + 10.0f);
                    this.mPath.lineTo(f3 + 10.0f, f4);
                    this.mPath.lineTo(f3, f4 - 10.0f);
                    this.mPath.lineTo(f3 - 10.0f, f4);
                    this.mPath.close();
                    int i7 = i5 - 1;
                    if (i == 4) {
                        int i8 = iArr[i7];
                        if (i8 == 1) {
                            f = 0.0f;
                            drawPathRelativeTicks(canvas2, f3 - 0.0f, f4 - 0.0f);
                        } else {
                            f = 0.0f;
                            if (i8 == 0) {
                                drawPathCartesianTicks(canvas2, f3 - 0.0f, f4 - 0.0f);
                            } else {
                                if (i8 == 2) {
                                    f2 = f4;
                                    drawPathScreenTicks(canvas2, f3 - 0.0f, f2 - 0.0f, width, height);
                                }
                                canvas2.drawPath(this.mPath, this.mFillPaint);
                            }
                        }
                        f2 = f4;
                        canvas2.drawPath(this.mPath, this.mFillPaint);
                    } else {
                        f = 0.0f;
                        f2 = f4;
                    }
                    if (i == 2) {
                        drawPathRelativeTicks(canvas2, f3 - f, f2 - f);
                    }
                    if (i == 3) {
                        drawPathCartesianTicks(canvas2, f3 - f, f2 - f);
                    }
                    if (i == 6) {
                        drawPathScreenTicks(canvas2, f3 - f, f2 - f, width, height);
                    }
                    canvas2.drawPath(this.mPath, this.mFillPaint);
                }
                i5++;
                z2 = z;
            }
            boolean z6 = z2;
            float[] fArr4 = this.mPoints;
            if (fArr4.length > 1) {
                canvas2.drawCircle(fArr4[z6 ? 1 : 0], fArr4[1], 8.0f, this.mPaintKeyframes);
                float[] fArr5 = this.mPoints;
                canvas2.drawCircle(fArr5[fArr5.length - 2], fArr5[fArr5.length - 1], 8.0f, this.mPaintKeyframes);
            }
        }

        public final void drawPathCartesian(Canvas canvas) {
            float[] fArr = this.mPoints;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.mPaintGraph);
            canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.mPaintGraph);
        }

        public final void drawPathCartesianTicks(Canvas canvas, float f, float f2) {
            float[] fArr = this.mPoints;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float fMin = Math.min(f3, f5);
            float fMax = Math.max(f4, f6);
            float fMin2 = f - Math.min(f3, f5);
            float fMax2 = Math.max(f4, f6) - f2;
            String str = "" + (((int) (((fMin2 * 100.0f) / Math.abs(f5 - f3)) + 0.5d)) / 100.0f);
            this.mTextPaint.getTextBounds(str, 0, str.length(), this.mBounds);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.mBounds.width() / 2)) + fMin, f2 - 20.0f, this.mTextPaint);
            canvas.drawLine(f, f2, Math.min(f3, f5), f2, this.mPaintGraph);
            String str2 = "" + (((int) (((fMax2 * 100.0f) / Math.abs(f6 - f4)) + 0.5d)) / 100.0f);
            this.mTextPaint.getTextBounds(str2, 0, str2.length(), this.mBounds);
            canvas.drawText(str2, f + 5.0f, fMax - ((fMax2 / 2.0f) - (this.mBounds.height() / 2)), this.mTextPaint);
            canvas.drawLine(f, f2, f, Math.max(f4, f6), this.mPaintGraph);
        }

        public final void drawPathRelativeTicks(Canvas canvas, float f, float f2) {
            float[] fArr = this.mPoints;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f3 - f5, f4 - f6);
            float f7 = f5 - f3;
            float f8 = f6 - f4;
            float f9 = (((f2 - f4) * f8) + ((f - f3) * f7)) / (fHypot * fHypot);
            float f10 = (f7 * f9) + f3;
            float f11 = (f9 * f8) + f4;
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f10, f11);
            float fHypot2 = (float) Math.hypot(f10 - f, f11 - f2);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            this.mTextPaint.getTextBounds(str, 0, str.length(), this.mBounds);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.mBounds.width() / 2), -20.0f, this.mTextPaint);
            canvas.drawLine(f, f2, f10, f11, this.mPaintGraph);
        }

        public final void drawPathScreenTicks(Canvas canvas, float f, float f2, int i, int i2) {
            StringBuilder sb = new StringBuilder("");
            MotionLayout motionLayout = this.this$0;
            sb.append(((int) ((((f - (i / 2)) * 100.0f) / (motionLayout.getWidth() - i)) + 0.5d)) / 100.0f);
            String string = sb.toString();
            this.mTextPaint.getTextBounds(string, 0, string.length(), this.mBounds);
            canvas.drawText(string, ((f / 2.0f) - (this.mBounds.width() / 2)) + 0.0f, f2 - 20.0f, this.mTextPaint);
            canvas.drawLine(f, f2, Math.min(0.0f, 1.0f), f2, this.mPaintGraph);
            String str = "" + (((int) ((((f2 - (i2 / 2)) * 100.0f) / (motionLayout.getHeight() - i2)) + 0.5d)) / 100.0f);
            this.mTextPaint.getTextBounds(str, 0, str.length(), this.mBounds);
            canvas.drawText(str, f + 5.0f, 0.0f - ((f2 / 2.0f) - (this.mBounds.height() / 2)), this.mTextPaint);
            canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), this.mPaintGraph);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Model {
        public int mEndId;
        public int mStartId;
        public ConstraintWidgetContainer mLayoutStart = new ConstraintWidgetContainer();
        public ConstraintWidgetContainer mLayoutEnd = new ConstraintWidgetContainer();
        public ConstraintSet mStart = null;
        public ConstraintSet mEnd = null;

        public Model() {
        }

        public static void copy(ConstraintWidgetContainer constraintWidgetContainer, ConstraintWidgetContainer constraintWidgetContainer2) {
            ArrayList<ConstraintWidget> children = constraintWidgetContainer.getChildren();
            HashMap map = new HashMap();
            map.put(constraintWidgetContainer, constraintWidgetContainer2);
            constraintWidgetContainer2.getChildren().clear();
            constraintWidgetContainer2.copy(constraintWidgetContainer, map);
            int size = children.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                ConstraintWidget constraintWidget = children.get(i2);
                i2++;
                ConstraintWidget constraintWidget2 = constraintWidget;
                ConstraintWidget barrier = constraintWidget2 instanceof Barrier ? new Barrier() : constraintWidget2 instanceof Guideline ? new Guideline() : constraintWidget2 instanceof Flow ? new Flow() : constraintWidget2 instanceof Placeholder ? new Placeholder() : constraintWidget2 instanceof HelperWidget ? new HelperWidget() : new ConstraintWidget();
                constraintWidgetContainer2.mChildren.add(barrier);
                if (barrier.getParent() != null) {
                    ((WidgetContainer) barrier.getParent()).mChildren.remove(barrier);
                    barrier.reset();
                }
                barrier.setParent(constraintWidgetContainer2);
                map.put(constraintWidget2, barrier);
            }
            int size2 = children.size();
            while (i < size2) {
                ConstraintWidget constraintWidget3 = children.get(i);
                i++;
                ConstraintWidget constraintWidget4 = constraintWidget3;
                ((ConstraintWidget) map.get(constraintWidget4)).copy(constraintWidget4, map);
            }
        }

        public static ConstraintWidget getWidget(ConstraintWidgetContainer constraintWidgetContainer, View view) {
            if (constraintWidgetContainer.getCompanionWidget() == view) {
                return constraintWidgetContainer;
            }
            ArrayList<ConstraintWidget> children = constraintWidgetContainer.getChildren();
            int size = children.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = children.get(i);
                if (constraintWidget.getCompanionWidget() == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        public final void build() throws Resources.NotFoundException {
            int i;
            SparseArray sparseArray;
            int[] iArr;
            int i2;
            Interpolator interpolatorLoadInterpolator;
            MotionLayout motionLayout = MotionLayout.this;
            int childCount = motionLayout.getChildCount();
            motionLayout.mFrameArrayList.clear();
            SparseArray sparseArray2 = new SparseArray();
            int[] iArr2 = new int[childCount];
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = motionLayout.getChildAt(i3);
                MotionController motionController = new MotionController(childAt);
                int id = childAt.getId();
                iArr2[i3] = id;
                sparseArray2.put(id, motionController);
                motionLayout.mFrameArrayList.put(childAt, motionController);
            }
            int i4 = 0;
            while (i4 < childCount) {
                View childAt2 = motionLayout.getChildAt(i4);
                MotionController motionController2 = (MotionController) motionLayout.mFrameArrayList.get(childAt2);
                if (motionController2 == null) {
                    i = childCount;
                    sparseArray = sparseArray2;
                    iArr = iArr2;
                    i2 = i4;
                } else {
                    MotionPaths motionPaths = motionController2.mStartMotionPath;
                    if (this.mStart != null) {
                        ConstraintWidget widget = getWidget(this.mLayoutStart, childAt2);
                        if (widget != null) {
                            Rect rectAccess$2000 = MotionLayout.access$2000(motionLayout, widget);
                            ConstraintSet constraintSet = this.mStart;
                            int width = motionLayout.getWidth();
                            iArr = iArr2;
                            int height = motionLayout.getHeight();
                            i2 = i4;
                            int i5 = constraintSet.mRotate;
                            sparseArray = sparseArray2;
                            if (i5 != 0) {
                                MotionController.rotate(rectAccess$2000, motionController2.mTempRect, i5, width, height);
                            }
                            motionPaths.mTime = 0.0f;
                            motionPaths.mPosition = 0.0f;
                            motionController2.readView(motionPaths);
                            i = childCount;
                            motionPaths.setBounds(rectAccess$2000.left, rectAccess$2000.top, rectAccess$2000.width(), rectAccess$2000.height());
                            ConstraintSet.Constraint parameters = constraintSet.getParameters(motionController2.mId);
                            motionPaths.applyParameters(parameters);
                            motionController2.mMotionStagger = parameters.motion.mMotionStagger;
                            motionController2.mStartPoint.setState(rectAccess$2000, constraintSet, i5, motionController2.mId);
                            motionController2.mTransformPivotTarget = parameters.transform.transformPivotTarget;
                            ConstraintSet.Motion motion = parameters.motion;
                            motionController2.mQuantizeMotionSteps = motion.mQuantizeMotionSteps;
                            motionController2.mQuantizeMotionPhase = motion.mQuantizeMotionPhase;
                            Context context = motionController2.mView.getContext();
                            ConstraintSet.Motion motion2 = parameters.motion;
                            int i6 = motion2.mQuantizeInterpolatorType;
                            String str = motion2.mQuantizeInterpolatorString;
                            int i7 = motion2.mQuantizeInterpolatorID;
                            if (i6 == -2) {
                                interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, i7);
                            } else if (i6 != -1) {
                                interpolatorLoadInterpolator = i6 != 0 ? i6 != 1 ? i6 != 2 ? i6 != 4 ? i6 != 5 ? null : new OvershootInterpolator() : new BounceInterpolator() : new android.view.animation.DecelerateInterpolator() : new AccelerateInterpolator() : new AccelerateDecelerateInterpolator();
                            } else {
                                Easing interpolator = Easing.getInterpolator(str);
                                MotionController.AnonymousClass1 anonymousClass1 = new MotionController.AnonymousClass1();
                                anonymousClass1.val$easing = interpolator;
                                VarHandle.storeStoreFence();
                                interpolatorLoadInterpolator = anonymousClass1;
                            }
                            motionController2.mQuantizeMotionInterpolator = interpolatorLoadInterpolator;
                        } else {
                            i = childCount;
                            sparseArray = sparseArray2;
                            iArr = iArr2;
                            i2 = i4;
                            if (motionLayout.mDebugPath != 0) {
                                Log.e("MotionLayout", Debug.getLocation() + "no widget for  " + Debug.getName(childAt2) + " (" + childAt2.getClass().getName() + ")");
                            }
                        }
                    } else {
                        i = childCount;
                        sparseArray = sparseArray2;
                        iArr = iArr2;
                        i2 = i4;
                    }
                    if (this.mEnd != null) {
                        ConstraintWidget widget2 = getWidget(this.mLayoutEnd, childAt2);
                        if (widget2 != null) {
                            Rect rectAccess$20002 = MotionLayout.access$2000(motionLayout, widget2);
                            ConstraintSet constraintSet2 = this.mEnd;
                            int width2 = motionLayout.getWidth();
                            int height2 = motionLayout.getHeight();
                            MotionPaths motionPaths2 = motionController2.mEndMotionPath;
                            int i8 = constraintSet2.mRotate;
                            if (i8 != 0) {
                                MotionController.rotate(rectAccess$20002, motionController2.mTempRect, i8, width2, height2);
                                rectAccess$20002 = motionController2.mTempRect;
                            }
                            motionPaths2.mTime = 1.0f;
                            motionPaths2.mPosition = 1.0f;
                            motionController2.readView(motionPaths2);
                            motionPaths2.setBounds(rectAccess$20002.left, rectAccess$20002.top, rectAccess$20002.width(), rectAccess$20002.height());
                            motionPaths2.applyParameters(constraintSet2.getParameters(motionController2.mId));
                            motionController2.mEndPoint.setState(rectAccess$20002, constraintSet2, i8, motionController2.mId);
                        } else if (motionLayout.mDebugPath != 0) {
                            Log.e("MotionLayout", Debug.getLocation() + "no widget for  " + Debug.getName(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                }
                i4 = i2 + 1;
                iArr2 = iArr;
                sparseArray2 = sparseArray;
                childCount = i;
            }
            SparseArray sparseArray3 = sparseArray2;
            int[] iArr3 = iArr2;
            int i9 = childCount;
            int i10 = 0;
            while (i10 < i9) {
                SparseArray sparseArray4 = sparseArray3;
                MotionController motionController3 = (MotionController) sparseArray4.get(iArr3[i10]);
                int animateRelativeTo = motionController3.getAnimateRelativeTo();
                if (animateRelativeTo != -1) {
                    motionController3.setupRelative((MotionController) sparseArray4.get(animateRelativeTo));
                }
                i10++;
                sparseArray3 = sparseArray4;
            }
        }

        public final void computeStartEndSize(int i, int i2) {
            MotionLayout motionLayout = MotionLayout.this;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            if (motionLayout.mCurrentState == motionLayout.getStartState()) {
                ConstraintWidgetContainer constraintWidgetContainer = this.mLayoutEnd;
                ConstraintSet constraintSet = this.mEnd;
                motionLayout.resolveSystem(constraintWidgetContainer, optimizationLevel, (constraintSet == null || constraintSet.mRotate == 0) ? i : i2, (constraintSet == null || constraintSet.mRotate == 0) ? i2 : i);
                ConstraintSet constraintSet2 = this.mStart;
                if (constraintSet2 != null) {
                    ConstraintWidgetContainer constraintWidgetContainer2 = this.mLayoutStart;
                    int i3 = constraintSet2.mRotate;
                    int i4 = i3 == 0 ? i : i2;
                    if (i3 == 0) {
                        i = i2;
                    }
                    motionLayout.resolveSystem(constraintWidgetContainer2, optimizationLevel, i4, i);
                    return;
                }
                return;
            }
            ConstraintSet constraintSet3 = this.mStart;
            if (constraintSet3 != null) {
                ConstraintWidgetContainer constraintWidgetContainer3 = this.mLayoutStart;
                int i5 = constraintSet3.mRotate;
                motionLayout.resolveSystem(constraintWidgetContainer3, optimizationLevel, i5 == 0 ? i : i2, i5 == 0 ? i2 : i);
            }
            ConstraintWidgetContainer constraintWidgetContainer4 = this.mLayoutEnd;
            ConstraintSet constraintSet4 = this.mEnd;
            int i6 = (constraintSet4 == null || constraintSet4.mRotate == 0) ? i : i2;
            if (constraintSet4 == null || constraintSet4.mRotate == 0) {
                i = i2;
            }
            motionLayout.resolveSystem(constraintWidgetContainer4, optimizationLevel, i6, i);
        }

        public final void initFrom(ConstraintSet constraintSet, ConstraintSet constraintSet2) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
            this.mStart = constraintSet;
            this.mEnd = constraintSet2;
            this.mLayoutStart = new ConstraintWidgetContainer();
            this.mLayoutEnd = new ConstraintWidgetContainer();
            ConstraintWidgetContainer constraintWidgetContainer = this.mLayoutStart;
            MotionLayout motionLayout = MotionLayout.this;
            constraintWidgetContainer.setMeasurer(((ConstraintLayout) motionLayout).mLayoutWidget.getMeasurer());
            this.mLayoutEnd.setMeasurer(((ConstraintLayout) motionLayout).mLayoutWidget.getMeasurer());
            this.mLayoutStart.mChildren.clear();
            this.mLayoutEnd.mChildren.clear();
            copy(((ConstraintLayout) motionLayout).mLayoutWidget, this.mLayoutStart);
            copy(((ConstraintLayout) motionLayout).mLayoutWidget, this.mLayoutEnd);
            if (motionLayout.mTransitionLastPosition > 0.5d) {
                if (constraintSet != null) {
                    setupConstraintWidget(this.mLayoutStart, constraintSet);
                }
                setupConstraintWidget(this.mLayoutEnd, constraintSet2);
            } else {
                setupConstraintWidget(this.mLayoutEnd, constraintSet2);
                if (constraintSet != null) {
                    setupConstraintWidget(this.mLayoutStart, constraintSet);
                }
            }
            this.mLayoutStart.setRtl(motionLayout.isRtl());
            ConstraintWidgetContainer constraintWidgetContainer2 = this.mLayoutStart;
            constraintWidgetContainer2.mBasicMeasureSolver.updateHierarchy(constraintWidgetContainer2);
            this.mLayoutEnd.setRtl(motionLayout.isRtl());
            ConstraintWidgetContainer constraintWidgetContainer3 = this.mLayoutEnd;
            constraintWidgetContainer3.mBasicMeasureSolver.updateHierarchy(constraintWidgetContainer3);
            ViewGroup.LayoutParams layoutParams = motionLayout.getLayoutParams();
            if (layoutParams != null) {
                int i = layoutParams.width;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (i == -2) {
                    this.mLayoutStart.setHorizontalDimensionBehaviour(dimensionBehaviour);
                    this.mLayoutEnd.setHorizontalDimensionBehaviour(dimensionBehaviour);
                }
                if (layoutParams.height == -2) {
                    this.mLayoutStart.setVerticalDimensionBehaviour(dimensionBehaviour);
                    this.mLayoutEnd.setVerticalDimensionBehaviour(dimensionBehaviour);
                }
            }
        }

        public final void reEvaluateState() throws Resources.NotFoundException {
            ConstraintWidgetContainer constraintWidgetContainer;
            boolean z;
            MotionLayout motionLayout = MotionLayout.this;
            int i = motionLayout.mLastWidthMeasureSpec;
            int i2 = motionLayout.mLastHeightMeasureSpec;
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            motionLayout.mWidthMeasureMode = mode;
            motionLayout.mHeightMeasureMode = mode2;
            computeStartEndSize(i, i2);
            int i3 = 0;
            if (!(motionLayout.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                computeStartEndSize(i, i2);
                motionLayout.mStartWrapWidth = this.mLayoutStart.getWidth();
                motionLayout.mStartWrapHeight = this.mLayoutStart.getHeight();
                motionLayout.mEndWrapWidth = this.mLayoutEnd.getWidth();
                int height = this.mLayoutEnd.getHeight();
                motionLayout.mEndWrapHeight = height;
                motionLayout.mMeasureDuringTransition = (motionLayout.mStartWrapWidth == motionLayout.mEndWrapWidth && motionLayout.mStartWrapHeight == height) ? false : true;
            }
            int i4 = motionLayout.mStartWrapWidth;
            int i5 = motionLayout.mStartWrapHeight;
            int i6 = motionLayout.mWidthMeasureMode;
            if (i6 == Integer.MIN_VALUE || i6 == 0) {
                i4 = (int) ((motionLayout.mPostInterpolationPosition * (motionLayout.mEndWrapWidth - i4)) + i4);
            }
            int i7 = motionLayout.mHeightMeasureMode;
            if (i7 == Integer.MIN_VALUE || i7 == 0) {
                i5 = (int) ((motionLayout.mPostInterpolationPosition * (motionLayout.mEndWrapHeight - i5)) + i5);
            }
            ConstraintWidgetContainer constraintWidgetContainer2 = this.mLayoutStart;
            if (constraintWidgetContainer2.mWidthMeasuredTooSmall || this.mLayoutEnd.mWidthMeasuredTooSmall) {
                constraintWidgetContainer = constraintWidgetContainer2;
                z = true;
            } else {
                constraintWidgetContainer = constraintWidgetContainer2;
                z = false;
            }
            motionLayout.resolveMeasuredDimension(i, i2, i4, i5, z, constraintWidgetContainer.mHeightMeasuredTooSmall || this.mLayoutEnd.mHeightMeasuredTooSmall);
            int childCount = motionLayout.getChildCount();
            motionLayout.mModel.build();
            motionLayout.mInTransition = true;
            SparseArray sparseArray = new SparseArray();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = motionLayout.getChildAt(i8);
                sparseArray.put(childAt.getId(), (MotionController) motionLayout.mFrameArrayList.get(childAt));
            }
            int width = motionLayout.getWidth();
            int height2 = motionLayout.getHeight();
            MotionScene.Transition transition = motionLayout.mScene.mCurrentTransition;
            int i9 = transition != null ? transition.mPathMotionArc : -1;
            if (i9 != -1) {
                for (int i10 = 0; i10 < childCount; i10++) {
                    MotionController motionController = (MotionController) motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i10));
                    if (motionController != null) {
                        motionController.setPathMotionArc(i9);
                    }
                }
            }
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = new int[motionLayout.mFrameArrayList.size()];
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                MotionController motionController2 = (MotionController) motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i12));
                if (motionController2.getAnimateRelativeTo() != -1) {
                    sparseBooleanArray.put(motionController2.getAnimateRelativeTo(), true);
                    iArr[i11] = motionController2.getAnimateRelativeTo();
                    i11++;
                }
            }
            for (int i13 = 0; i13 < i11; i13++) {
                MotionController motionController3 = (MotionController) motionLayout.mFrameArrayList.get(motionLayout.findViewById(iArr[i13]));
                if (motionController3 != null) {
                    motionLayout.mScene.getKeyFrames(motionController3);
                    motionController3.setup(width, height2, motionLayout.getNanoTime());
                }
            }
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt2 = motionLayout.getChildAt(i14);
                MotionController motionController4 = (MotionController) motionLayout.mFrameArrayList.get(childAt2);
                if (!sparseBooleanArray.get(childAt2.getId()) && motionController4 != null) {
                    motionLayout.mScene.getKeyFrames(motionController4);
                    motionController4.setup(width, height2, motionLayout.getNanoTime());
                }
            }
            float staggered = motionLayout.mScene.getStaggered();
            if (staggered != 0.0f) {
                boolean z2 = ((double) staggered) < 0.0d;
                float fAbs = Math.abs(staggered);
                float fMax = -3.4028235E38f;
                float fMin = Float.MAX_VALUE;
                float fMax2 = -3.4028235E38f;
                float fMin2 = Float.MAX_VALUE;
                for (int i15 = 0; i15 < childCount; i15++) {
                    MotionController motionController5 = (MotionController) motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i15));
                    if (!Float.isNaN(motionController5.mMotionStagger)) {
                        for (int i16 = 0; i16 < childCount; i16++) {
                            MotionController motionController6 = (MotionController) motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i16));
                            if (!Float.isNaN(motionController6.mMotionStagger)) {
                                fMin = Math.min(fMin, motionController6.mMotionStagger);
                                fMax = Math.max(fMax, motionController6.mMotionStagger);
                            }
                        }
                        while (i3 < childCount) {
                            MotionController motionController7 = (MotionController) motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i3));
                            if (!Float.isNaN(motionController7.mMotionStagger)) {
                                motionController7.mStaggerScale = 1.0f / (1.0f - fAbs);
                                float f = motionController7.mMotionStagger;
                                if (z2) {
                                    motionController7.mStaggerOffset = fAbs - (((fMax - f) / (fMax - fMin)) * fAbs);
                                } else {
                                    motionController7.mStaggerOffset = fAbs - (((f - fMin) * fAbs) / (fMax - fMin));
                                }
                            }
                            i3++;
                        }
                        return;
                    }
                    float finalX = motionController5.getFinalX();
                    float finalY = motionController5.getFinalY();
                    float f2 = z2 ? finalY - finalX : finalY + finalX;
                    fMin2 = Math.min(fMin2, f2);
                    fMax2 = Math.max(fMax2, f2);
                }
                while (i3 < childCount) {
                    MotionController motionController8 = (MotionController) motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i3));
                    float finalX2 = motionController8.getFinalX();
                    float finalY2 = motionController8.getFinalY();
                    float f3 = z2 ? finalY2 - finalX2 : finalY2 + finalX2;
                    motionController8.mStaggerScale = 1.0f / (1.0f - fAbs);
                    motionController8.mStaggerOffset = fAbs - (((f3 - fMin2) * fAbs) / (fMax2 - fMin2));
                    i3++;
                }
            }
        }

        public final void setupConstraintWidget(ConstraintWidgetContainer constraintWidgetContainer, ConstraintSet constraintSet) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
            SparseArray<ConstraintWidget> sparseArray = new SparseArray<>();
            Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, constraintWidgetContainer);
            MotionLayout motionLayout = MotionLayout.this;
            sparseArray.put(motionLayout.getId(), constraintWidgetContainer);
            if (constraintSet != null && constraintSet.mRotate != 0) {
                ConstraintWidgetContainer constraintWidgetContainer2 = this.mLayoutEnd;
                int optimizationLevel = motionLayout.getOptimizationLevel();
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(motionLayout.getHeight(), 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(motionLayout.getWidth(), 1073741824);
                boolean z = MotionLayout.IS_IN_EDIT_MODE;
                motionLayout.resolveSystem(constraintWidgetContainer2, optimizationLevel, iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            ArrayList<ConstraintWidget> children = constraintWidgetContainer.getChildren();
            int size = children.size();
            int i = 0;
            while (i < size) {
                ConstraintWidget constraintWidget = children.get(i);
                i++;
                ConstraintWidget constraintWidget2 = constraintWidget;
                constraintWidget2.setAnimated(true);
                sparseArray.put(((View) constraintWidget2.getCompanionWidget()).getId(), constraintWidget2);
            }
            ArrayList<ConstraintWidget> children2 = constraintWidgetContainer.getChildren();
            int size2 = children2.size();
            int i2 = 0;
            while (i2 < size2) {
                int i3 = i2 + 1;
                ConstraintWidget constraintWidget3 = children2.get(i2);
                View view = (View) constraintWidget3.getCompanionWidget();
                constraintSet.applyToLayoutParams(view.getId(), layoutParams);
                constraintWidget3.setWidth(constraintSet.getWidth(view.getId()));
                constraintWidget3.setHeight(constraintSet.getHeight(view.getId()));
                if (view instanceof ConstraintHelper) {
                    constraintSet.applyToHelper((ConstraintHelper) view, constraintWidget3, layoutParams, sparseArray);
                    if (view instanceof androidx.constraintlayout.widget.Barrier) {
                        ((androidx.constraintlayout.widget.Barrier) view).validateParams();
                    }
                }
                layoutParams.resolveLayoutDirection(motionLayout.getLayoutDirection());
                boolean z2 = MotionLayout.IS_IN_EDIT_MODE;
                motionLayout.applyConstraintsFromLayoutParams(false, view, constraintWidget3, layoutParams, sparseArray);
                if (constraintSet.getVisibilityMode(view.getId()) == 1) {
                    constraintWidget3.setVisibility(view.getVisibility());
                } else {
                    constraintWidget3.setVisibility(constraintSet.getVisibility(view.getId()));
                }
                i2 = i3;
            }
            ArrayList<ConstraintWidget> children3 = constraintWidgetContainer.getChildren();
            int size3 = children3.size();
            int i4 = 0;
            while (i4 < size3) {
                ConstraintWidget constraintWidget4 = children3.get(i4);
                i4++;
                ConstraintWidget constraintWidget5 = constraintWidget4;
                if (constraintWidget5 instanceof VirtualLayout) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) constraintWidget5.getCompanionWidget();
                    HelperWidget helperWidget = (HelperWidget) constraintWidget5;
                    constraintHelper.getClass();
                    helperWidget.mWidgetsCount = 0;
                    Arrays.fill(helperWidget.mWidgets, (Object) null);
                    for (int i5 = 0; i5 < constraintHelper.mCount; i5++) {
                        helperWidget.add(sparseArray.get(constraintHelper.mIds[i5]));
                    }
                    VirtualLayout virtualLayout = (VirtualLayout) helperWidget;
                    for (int i6 = 0; i6 < virtualLayout.mWidgetsCount; i6++) {
                        ConstraintWidget constraintWidget6 = virtualLayout.mWidgets[i6];
                        if (constraintWidget6 != null) {
                            constraintWidget6.setInVirtualLayout(true);
                        }
                    }
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface MotionTracker {
        float getXVelocity();

        float getYVelocity();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class MyTracker implements MotionTracker {
        public static final MyTracker sMe = new MyTracker();
        public VelocityTracker mTracker;

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public float getXVelocity() {
            VelocityTracker velocityTracker = this.mTracker;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public float getYVelocity() {
            VelocityTracker velocityTracker = this.mTracker;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StateCache {
        public float mProgress = Float.NaN;
        public float mVelocity = Float.NaN;
        public int mStartState = -1;
        public int mEndState = -1;

        public StateCache() {
        }

        public final void apply() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
            int i = this.mStartState;
            MotionLayout motionLayout = MotionLayout.this;
            if (i != -1 || this.mEndState != -1) {
                int i2 = this.mEndState;
                if (i == -1) {
                    motionLayout.transitionToState(i2);
                } else if (i2 == -1) {
                    motionLayout.setState(i, -1, -1);
                } else {
                    motionLayout.setTransition(i, i2);
                }
                motionLayout.setState(TransitionState.SETUP);
            }
            boolean zIsNaN = Float.isNaN(this.mVelocity);
            float f = this.mProgress;
            if (zIsNaN) {
                if (Float.isNaN(f)) {
                    return;
                }
                motionLayout.setProgress(this.mProgress);
                return;
            }
            float f2 = this.mVelocity;
            if (motionLayout.isAttachedToWindow()) {
                motionLayout.setProgress(f);
                motionLayout.setState(TransitionState.MOVING);
                motionLayout.mLastVelocity = f2;
                if (f2 != 0.0f) {
                    motionLayout.animateTo(f2 > 0.0f ? 1.0f : 0.0f);
                } else if (f != 0.0f && f != 1.0f) {
                    motionLayout.animateTo(f > 0.5f ? 1.0f : 0.0f);
                }
            } else {
                if (motionLayout.mStateCache == null) {
                    motionLayout.mStateCache = motionLayout.new StateCache();
                }
                motionLayout.mStateCache.setProgress(f);
                motionLayout.mStateCache.setVelocity(f2);
            }
            this.mProgress = Float.NaN;
            this.mVelocity = Float.NaN;
            this.mStartState = -1;
            this.mEndState = -1;
        }

        public Bundle getTransitionState() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.mProgress);
            bundle.putFloat("motion.velocity", this.mVelocity);
            bundle.putInt("motion.StartState", this.mStartState);
            bundle.putInt("motion.EndState", this.mEndState);
            return bundle;
        }

        public void setEndState(int i) {
            this.mEndState = i;
        }

        public void setProgress(float f) {
            this.mProgress = f;
        }

        public void setStartState(int i) {
            this.mStartState = i;
        }

        public void setTransitionState(Bundle bundle) {
            this.mProgress = bundle.getFloat("motion.progress");
            this.mVelocity = bundle.getFloat("motion.velocity");
            this.mStartState = bundle.getInt("motion.StartState");
            this.mEndState = bundle.getInt("motion.EndState");
        }

        public void setVelocity(float f) {
            this.mVelocity = f;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface TransitionListener {
        void onTransitionChange(MotionLayout motionLayout, int i, int i2, float f);

        void onTransitionCompleted(MotionLayout motionLayout, int i);

        void onTransitionStarted(MotionLayout motionLayout, int i, int i2);

        void onTransitionTrigger(MotionLayout motionLayout, int i, boolean z, float f);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    final class TransitionState {
        public static final /* synthetic */ TransitionState[] $VALUES;
        public static final TransitionState FINISHED;
        public static final TransitionState MOVING;
        public static final TransitionState SETUP;
        public static final TransitionState UNDEFINED;

        static {
            TransitionState transitionState = new TransitionState("UNDEFINED", 0);
            UNDEFINED = transitionState;
            TransitionState transitionState2 = new TransitionState("SETUP", 1);
            SETUP = transitionState2;
            TransitionState transitionState3 = new TransitionState("MOVING", 2);
            MOVING = transitionState3;
            TransitionState transitionState4 = new TransitionState("FINISHED", 3);
            FINISHED = transitionState4;
            $VALUES = new TransitionState[]{transitionState, transitionState2, transitionState3, transitionState4};
        }

        public static TransitionState valueOf(String str) {
            return (TransitionState) Enum.valueOf(TransitionState.class, str);
        }

        public static TransitionState[] values() {
            return (TransitionState[]) $VALUES.clone();
        }
    }

    public MotionLayout(Context context) throws Resources.NotFoundException {
        super(context);
        this.mProgressInterpolator = null;
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap();
        this.mAnimationStartTime = 0L;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = false;
        this.mStopLogic = new StopLogic();
        this.mDecelerateLogic = new DecelerateInterpolator();
        this.mUndergoingMotion = false;
        this.mKeepAnimating = false;
        this.mOnShowHelpers = null;
        this.mOnHideHelpers = null;
        this.mTransitionListeners = null;
        this.mFrames = 0;
        this.mLastDrawTime = -1L;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mMeasureDuringTransition = false;
        this.mKeyCache = new KeyCache();
        this.mInLayout = false;
        this.mOnComplete = null;
        this.mPreRotate = new HashMap();
        this.mTempRect = new Rect();
        this.mDelayedApply = false;
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new Model();
        this.mNeedsFireTransitionCompleted = false;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mInverseMatrix = null;
        this.mTransitionCompleted = new ArrayList();
        init(null);
    }

    public static Rect access$2000(MotionLayout motionLayout, ConstraintWidget constraintWidget) {
        motionLayout.mTempRect.top = constraintWidget.getY();
        motionLayout.mTempRect.left = constraintWidget.getX();
        Rect rect = motionLayout.mTempRect;
        int width = constraintWidget.getWidth();
        Rect rect2 = motionLayout.mTempRect;
        rect.right = width + rect2.left;
        int height = constraintWidget.getHeight();
        Rect rect3 = motionLayout.mTempRect;
        rect2.bottom = height + rect3.top;
        return rect3;
    }

    public final void animateTo(float f) {
        if (this.mScene == null) {
            return;
        }
        float f2 = this.mTransitionLastPosition;
        float f3 = this.mTransitionPosition;
        if (f2 != f3 && this.mTransitionInstantly) {
            this.mTransitionLastPosition = f3;
        }
        float f4 = this.mTransitionLastPosition;
        if (f4 == f) {
            return;
        }
        this.mTemporalInterpolator = false;
        this.mTransitionGoalPosition = f;
        this.mTransitionDuration = r0.getDuration() / 1000.0f;
        setProgress(this.mTransitionGoalPosition);
        this.mInterpolator = null;
        this.mProgressInterpolator = this.mScene.getInterpolator();
        this.mTransitionInstantly = false;
        this.mAnimationStartTime = getNanoTime();
        this.mInTransition = true;
        this.mTransitionPosition = f4;
        this.mTransitionLastPosition = f4;
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i;
        float f;
        int i2;
        int i3;
        Iterator it;
        int i4;
        int i5;
        float f2;
        float f3;
        MotionController motionController;
        float fCos;
        float[] fArr;
        float f4;
        float fMin;
        int i6;
        double d;
        int i7;
        float f5;
        ViewTransitionController viewTransitionController;
        ArrayList arrayList;
        evaluate(false);
        MotionScene motionScene = this.mScene;
        if (motionScene != null && (viewTransitionController = motionScene.mViewTransitionController) != null && (arrayList = viewTransitionController.mAnimations) != null) {
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                ((ViewTransition.Animate) obj).mutate();
            }
            viewTransitionController.mAnimations.removeAll(viewTransitionController.mRemoveList);
            viewTransitionController.mRemoveList.clear();
            if (viewTransitionController.mAnimations.isEmpty()) {
                viewTransitionController.mAnimations = null;
            }
        }
        super.dispatchDraw(canvas);
        if (this.mScene == null) {
            return;
        }
        int i9 = 1;
        if ((this.mDebugPath & 1) == 1 && !isInEditMode()) {
            this.mFrames++;
            long nanoTime = getNanoTime();
            long j = this.mLastDrawTime;
            if (j != -1) {
                if (nanoTime - j > 200000000) {
                    this.mLastFps = ((int) ((this.mFrames / (r10 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.mFrames = 0;
                    this.mLastDrawTime = nanoTime;
                }
            } else {
                this.mLastDrawTime = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(this.mLastFps);
            sb.append(" fps ");
            int i10 = this.mBeginState;
            StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(DebugInfo$$ExternalSyntheticOutline0.m(sb, i10 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i10), " -> "));
            int i11 = this.mEndState;
            sbM.append(i11 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i11));
            sbM.append(" (progress: ");
            sbM.append(progress);
            sbM.append(" ) state=");
            int i12 = this.mCurrentState;
            sbM.append(i12 == -1 ? "undefined" : i12 != -1 ? getContext().getResources().getResourceEntryName(i12) : "UNDEFINED");
            String string = sbM.toString();
            paint.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.mDebugPath > 1) {
            if (this.mDevModeDraw == null) {
                DevModeDraw devModeDraw = new DevModeDraw();
                devModeDraw.this$0 = this;
                devModeDraw.mBounds = new Rect();
                devModeDraw.mShadowTranslate = 1;
                Paint paint2 = new Paint();
                devModeDraw.mPaint = paint2;
                paint2.setAntiAlias(true);
                paint2.setColor(-21965);
                paint2.setStrokeWidth(2.0f);
                i = 0;
                Paint.Style style = Paint.Style.STROKE;
                paint2.setStyle(style);
                Paint paint3 = new Paint();
                devModeDraw.mPaintKeyframes = paint3;
                paint3.setAntiAlias(true);
                paint3.setColor(-2067046);
                paint3.setStrokeWidth(2.0f);
                paint3.setStyle(style);
                Paint paint4 = new Paint();
                devModeDraw.mPaintGraph = paint4;
                paint4.setAntiAlias(true);
                paint4.setColor(-13391360);
                paint4.setStrokeWidth(2.0f);
                paint4.setStyle(style);
                Paint paint5 = new Paint();
                devModeDraw.mTextPaint = paint5;
                paint5.setAntiAlias(true);
                paint5.setColor(-13391360);
                f = 2.0f;
                paint5.setTextSize(getContext().getResources().getDisplayMetrics().density * 12.0f);
                devModeDraw.mRectangle = new float[8];
                Paint paint6 = new Paint();
                devModeDraw.mFillPaint = paint6;
                paint6.setAntiAlias(true);
                paint4.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f));
                devModeDraw.mKeyFramePoints = new float[100];
                devModeDraw.mPathMode = new int[50];
                VarHandle.storeStoreFence();
                this.mDevModeDraw = devModeDraw;
            } else {
                i = 0;
                f = 2.0f;
            }
            DevModeDraw devModeDraw2 = this.mDevModeDraw;
            HashMap map = this.mFrameArrayList;
            int duration = this.mScene.getDuration();
            int i13 = this.mDebugPath;
            int i14 = devModeDraw2.mShadowTranslate;
            MotionLayout motionLayout = devModeDraw2.this$0;
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!motionLayout.isInEditMode() && (i13 & 1) == 2) {
                String str = motionLayout.getContext().getResources().getResourceName(motionLayout.mEndState) + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + motionLayout.getProgress();
                canvas.drawText(str, 10.0f, motionLayout.getHeight() - 30, devModeDraw2.mTextPaint);
                canvas.drawText(str, 11.0f, motionLayout.getHeight() - 29, devModeDraw2.mPaint);
            }
            Iterator it2 = map.values().iterator();
            while (it2.hasNext()) {
                MotionController motionController2 = (MotionController) it2.next();
                int drawPath = motionController2.getDrawPath();
                MotionPaths motionPaths = motionController2.mStartMotionPath;
                if (i13 > 0 && drawPath == 0) {
                    drawPath = i9;
                }
                if (drawPath != 0) {
                    float[] fArr2 = devModeDraw2.mKeyFramePoints;
                    int[] iArr = devModeDraw2.mPathMode;
                    if (fArr2 != null) {
                        double[] timePoints = motionController2.mSpline[i].getTimePoints();
                        if (iArr != null) {
                            ArrayList arrayList2 = motionController2.mMotionPaths;
                            int size2 = arrayList2.size();
                            int i15 = i;
                            int i16 = i15;
                            while (i15 < size2) {
                                Object obj2 = arrayList2.get(i15);
                                i15++;
                                iArr[i16] = ((MotionPaths) obj2).mMode;
                                i16++;
                            }
                        }
                        int i17 = i;
                        int i18 = i17;
                        while (i17 < timePoints.length) {
                            motionController2.mSpline[i].getPos(timePoints[i17], motionController2.mInterpolateData);
                            motionController2.mStartMotionPath.getCenter(timePoints[i17], motionController2.mInterpolateVariables, motionController2.mInterpolateData, fArr2, i18);
                            i18 += 2;
                            i17++;
                        }
                        i2 = i18 / 2;
                    } else {
                        i2 = i;
                    }
                    devModeDraw2.mKeyFrameCount = i2;
                    if (drawPath >= 1) {
                        int i19 = duration / 16;
                        float[] fArr3 = devModeDraw2.mPoints;
                        if (fArr3 == null || fArr3.length != i19 * 2) {
                            devModeDraw2.mPoints = new float[i19 * 2];
                            devModeDraw2.mPath = new Path();
                        }
                        float f6 = i14;
                        canvas.translate(f6, f6);
                        devModeDraw2.mPaint.setColor(1996488704);
                        devModeDraw2.mFillPaint.setColor(1996488704);
                        devModeDraw2.mPaintKeyframes.setColor(1996488704);
                        devModeDraw2.mPaintGraph.setColor(1996488704);
                        float[] fArr4 = devModeDraw2.mPoints;
                        float f7 = 1.0f / (i19 - 1);
                        HashMap map2 = motionController2.mAttributesMap;
                        SplineSet splineSet = map2 == null ? null : (SplineSet) map2.get(MultiAnimViewDelegate.PROPERTY_TRANSLATION_X);
                        HashMap map3 = motionController2.mAttributesMap;
                        float f8 = 1.0f;
                        SplineSet splineSet2 = map3 == null ? null : (SplineSet) map3.get(MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y);
                        i3 = i13;
                        HashMap map4 = motionController2.mCycleMap;
                        ViewOscillator viewOscillator = map4 == null ? null : (ViewOscillator) map4.get(MultiAnimViewDelegate.PROPERTY_TRANSLATION_X);
                        HashMap map5 = motionController2.mCycleMap;
                        ViewOscillator viewOscillator2 = map5 == null ? null : (ViewOscillator) map5.get(MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y);
                        int i20 = i;
                        while (true) {
                            float f9 = Float.NaN;
                            if (i20 >= i19) {
                                break;
                            }
                            Iterator it3 = it2;
                            float f10 = i20 * f7;
                            float f11 = motionController2.mStaggerScale;
                            if (f11 != f8) {
                                float f12 = motionController2.mStaggerOffset;
                                if (f10 < f12) {
                                    f5 = f12;
                                    fMin = 0.0f;
                                } else {
                                    f5 = f12;
                                    fMin = f10;
                                }
                                fArr = fArr4;
                                f4 = f7;
                                if (fMin > f5 && fMin < 1.0d) {
                                    fMin = Math.min((fMin - f5) * f11, f8);
                                }
                            } else {
                                fArr = fArr4;
                                f4 = f7;
                                fMin = f10;
                            }
                            double d2 = fMin;
                            int i21 = i19;
                            Easing easing = motionPaths.mKeyFrameEasing;
                            ArrayList arrayList3 = motionController2.mMotionPaths;
                            int size3 = arrayList3.size();
                            int i22 = i20;
                            int i23 = i;
                            Easing easing2 = easing;
                            float f13 = 0.0f;
                            while (i23 < size3) {
                                Object obj3 = arrayList3.get(i23);
                                i23++;
                                ArrayList arrayList4 = arrayList3;
                                MotionPaths motionPaths2 = (MotionPaths) obj3;
                                int i24 = size3;
                                Easing easing3 = motionPaths2.mKeyFrameEasing;
                                if (easing3 != null) {
                                    float f14 = motionPaths2.mTime;
                                    if (f14 < fMin) {
                                        f13 = f14;
                                        easing2 = easing3;
                                    } else if (Float.isNaN(f9)) {
                                        f9 = motionPaths2.mTime;
                                    }
                                }
                                size3 = i24;
                                arrayList3 = arrayList4;
                            }
                            if (easing2 != null) {
                                if (Float.isNaN(f9)) {
                                    f9 = 1.0f;
                                }
                                i6 = duration;
                                d = (((float) easing2.get((fMin - f13) / r22)) * (f9 - f13)) + f13;
                            } else {
                                i6 = duration;
                                d = d2;
                            }
                            motionController2.mSpline[i].getPos(d, motionController2.mInterpolateData);
                            ArcCurveFit arcCurveFit = motionController2.mArcSpline;
                            if (arcCurveFit != null) {
                                double[] dArr = motionController2.mInterpolateData;
                                i7 = i6;
                                if (dArr.length > 0) {
                                    arcCurveFit.getPos(d, dArr);
                                }
                            } else {
                                i7 = i6;
                            }
                            int i25 = i22 * 2;
                            motionController2.mStartMotionPath.getCenter(d, motionController2.mInterpolateVariables, motionController2.mInterpolateData, fArr, i25);
                            if (viewOscillator != null) {
                                fArr[i25] = viewOscillator.get(fMin) + fArr[i25];
                            } else if (splineSet != null) {
                                fArr[i25] = splineSet.get(fMin) + fArr[i25];
                            }
                            if (viewOscillator2 != null) {
                                int i26 = i25 + 1;
                                fArr[i26] = viewOscillator2.get(fMin) + fArr[i26];
                            } else if (splineSet2 != null) {
                                int i27 = i25 + 1;
                                fArr[i27] = splineSet2.get(fMin) + fArr[i27];
                            }
                            i20 = i22 + 1;
                            fArr4 = fArr;
                            it2 = it3;
                            f7 = f4;
                            i19 = i21;
                            duration = i7;
                            f8 = 1.0f;
                        }
                        it = it2;
                        i5 = duration;
                        devModeDraw2.drawAll(canvas, drawPath, devModeDraw2.mKeyFrameCount, motionController2);
                        devModeDraw2.mPaint.setColor(-21965);
                        devModeDraw2.mPaintKeyframes.setColor(-2067046);
                        devModeDraw2.mFillPaint.setColor(-2067046);
                        devModeDraw2.mPaintGraph.setColor(-13391360);
                        float f15 = -i14;
                        canvas.translate(f15, f15);
                        devModeDraw2.drawAll(canvas, drawPath, devModeDraw2.mKeyFrameCount, motionController2);
                        char c = 5;
                        if (drawPath == 5) {
                            float[] fArr5 = devModeDraw2.mRectangle;
                            devModeDraw2.mPath.reset();
                            int i28 = i;
                            while (i28 <= 50) {
                                float[] fArr6 = fArr5;
                                motionController2.mSpline[i].getPos(motionController2.getAdjustedPosition(i28 / 50.0f, null), motionController2.mInterpolateData);
                                int[] iArr2 = motionController2.mInterpolateVariables;
                                double[] dArr2 = motionController2.mInterpolateData;
                                float f16 = motionPaths.mX;
                                float f17 = motionPaths.mY;
                                char c2 = c;
                                float f18 = motionPaths.mWidth;
                                float f19 = motionPaths.mHeight;
                                for (int i29 = i; i29 < iArr2.length; i29++) {
                                    float f20 = f17;
                                    float f21 = (float) dArr2[i29];
                                    int i30 = iArr2[i29];
                                    float f22 = f18;
                                    if (i30 == 1) {
                                        f17 = f20;
                                        f16 = f21;
                                    } else if (i30 == 2) {
                                        f17 = f21;
                                    } else if (i30 == 3) {
                                        f17 = f20;
                                        f18 = f21;
                                    } else if (i30 != 4) {
                                        f17 = f20;
                                    } else {
                                        f17 = f20;
                                        f19 = f21;
                                    }
                                    f18 = f22;
                                }
                                float f23 = f18;
                                float f24 = f17;
                                MotionController motionController3 = motionPaths.mRelativeToController;
                                if (motionController3 != null) {
                                    float centerX = motionController3.getCenterX();
                                    float centerY = motionPaths.mRelativeToController.getCenterY();
                                    double d3 = centerX;
                                    f3 = f19;
                                    motionController = motionController2;
                                    double d4 = f16;
                                    double d5 = f24;
                                    float fSin = (float) (((Math.sin(d5) * d4) + d3) - (f23 / f));
                                    fCos = (float) ((centerY - (Math.cos(d5) * d4)) - (f3 / f));
                                    f16 = fSin;
                                } else {
                                    f3 = f19;
                                    motionController = motionController2;
                                    fCos = f24;
                                }
                                float f25 = f16 + f23;
                                float f26 = fCos + f3;
                                Float.isNaN(Float.NaN);
                                Float.isNaN(Float.NaN);
                                float f27 = f16 + 0.0f;
                                float f28 = fCos + 0.0f;
                                float f29 = f25 + 0.0f;
                                float f30 = f26 + 0.0f;
                                fArr6[i] = f27;
                                fArr6[1] = f28;
                                fArr6[2] = f29;
                                fArr6[3] = f28;
                                fArr6[4] = f29;
                                fArr6[c2] = f30;
                                fArr6[6] = f27;
                                fArr6[7] = f30;
                                devModeDraw2.mPath.moveTo(f27, f28);
                                devModeDraw2.mPath.lineTo(fArr6[2], fArr6[3]);
                                devModeDraw2.mPath.lineTo(fArr6[4], fArr6[c2]);
                                devModeDraw2.mPath.lineTo(fArr6[6], fArr6[7]);
                                devModeDraw2.mPath.close();
                                i28++;
                                motionController2 = motionController;
                                fArr5 = fArr6;
                                c = c2;
                            }
                            i4 = 1;
                            devModeDraw2.mPaint.setColor(1140850688);
                            f2 = f;
                            canvas.translate(f2, f2);
                            canvas.drawPath(devModeDraw2.mPath, devModeDraw2.mPaint);
                            canvas.translate(-2.0f, -2.0f);
                            devModeDraw2.mPaint.setColor(-65536);
                            canvas.drawPath(devModeDraw2.mPath, devModeDraw2.mPaint);
                        } else {
                            f2 = f;
                            i4 = 1;
                        }
                    } else {
                        i3 = i13;
                        it = it2;
                        i4 = 1;
                        i5 = duration;
                        f2 = f;
                    }
                    f = f2;
                    i9 = i4;
                    i13 = i3;
                    it2 = it;
                    duration = i5;
                }
            }
            canvas.restore();
        }
    }

    public final void endTrigger(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            MotionController motionController = (MotionController) this.mFrameArrayList.get(getChildAt(i));
            if (motionController != null && ZoomDCSManager.CLOSE_BUTTON.equals(Debug.getName(motionController.mView)) && motionController.mKeyTriggers != null) {
                int i2 = 0;
                while (true) {
                    KeyTrigger[] keyTriggerArr = motionController.mKeyTriggers;
                    if (i2 < keyTriggerArr.length) {
                        keyTriggerArr[i2].conditionallyFire(z ? -100.0f : 100.0f, motionController.mView);
                        i2++;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e0 A[PHI: r3
  0x00e0: PHI (r3v13 float) = (r3v12 float), (r3v14 float), (r3v14 float) binds: [B:49:0x00ae, B:60:0x00d4, B:62:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void evaluate(boolean r22) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.evaluate(boolean):void");
    }

    public final void fireTransitionChange() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.mTransitionListener == null && ((copyOnWriteArrayList = this.mTransitionListeners) == null || copyOnWriteArrayList.isEmpty())) || this.mListenerPosition == this.mTransitionPosition) {
            return;
        }
        if (this.mListenerState != -1) {
            TransitionListener transitionListener = this.mTransitionListener;
            if (transitionListener != null) {
                transitionListener.onTransitionStarted(this, this.mBeginState, this.mEndState);
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.mTransitionListeners;
            if (copyOnWriteArrayList2 != null) {
                Iterator it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    ((TransitionListener) it.next()).onTransitionStarted(this, this.mBeginState, this.mEndState);
                }
            }
        }
        this.mListenerState = -1;
        float f = this.mTransitionPosition;
        this.mListenerPosition = f;
        TransitionListener transitionListener2 = this.mTransitionListener;
        if (transitionListener2 != null) {
            transitionListener2.onTransitionChange(this, this.mBeginState, this.mEndState, f);
        }
        CopyOnWriteArrayList copyOnWriteArrayList3 = this.mTransitionListeners;
        if (copyOnWriteArrayList3 != null) {
            Iterator it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                ((TransitionListener) it2.next()).onTransitionChange(this, this.mBeginState, this.mEndState, this.mTransitionPosition);
            }
        }
    }

    public final void fireTransitionCompleted() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.mTransitionListener != null || ((copyOnWriteArrayList = this.mTransitionListeners) != null && !copyOnWriteArrayList.isEmpty())) && this.mListenerState == -1) {
            this.mListenerState = this.mCurrentState;
            int iIntValue = !this.mTransitionCompleted.isEmpty() ? ((Integer) OpaqueKey$$ExternalSyntheticOutline0.m(this.mTransitionCompleted, 1)).intValue() : -1;
            int i = this.mCurrentState;
            if (iIntValue != i && i != -1) {
                this.mTransitionCompleted.add(Integer.valueOf(i));
            }
        }
        processTransitionCompleted();
        ViewTransition$$ExternalSyntheticLambda0 viewTransition$$ExternalSyntheticLambda0 = this.mOnComplete;
        if (viewTransition$$ExternalSyntheticLambda0 != null) {
            viewTransition$$ExternalSyntheticLambda0.run();
            this.mOnComplete = null;
        }
    }

    public final void getAnchorDpDt(float f, float f2, float f3, int i, float[] fArr) {
        double[] dArr;
        HashMap map = this.mFrameArrayList;
        View viewById = getViewById(i);
        MotionController motionController = (MotionController) map.get(viewById);
        if (motionController == null) {
            MotionLayout$$ExternalSyntheticOutline0.m("WARNING could not find view id ", viewById == null ? ListPopupWindow$$ExternalSyntheticOutline0.m(i, "") : viewById.getContext().getResources().getResourceName(i), "MotionLayout");
            return;
        }
        MotionPaths motionPaths = motionController.mStartMotionPath;
        float[] fArr2 = motionController.mVelocity;
        float adjustedPosition = motionController.getAdjustedPosition(f, fArr2);
        CurveFit[] curveFitArr = motionController.mSpline;
        int i2 = 0;
        if (curveFitArr != null) {
            double d = adjustedPosition;
            curveFitArr[0].getSlope(d, motionController.mInterpolateVelocity);
            motionController.mSpline[0].getPos(d, motionController.mInterpolateData);
            float f4 = fArr2[0];
            while (true) {
                dArr = motionController.mInterpolateVelocity;
                if (i2 >= dArr.length) {
                    break;
                }
                dArr[i2] = dArr[i2] * f4;
                i2++;
            }
            ArcCurveFit arcCurveFit = motionController.mArcSpline;
            if (arcCurveFit != null) {
                double[] dArr2 = motionController.mInterpolateData;
                if (dArr2.length > 0) {
                    arcCurveFit.getPos(d, dArr2);
                    motionController.mArcSpline.getSlope(d, motionController.mInterpolateVelocity);
                    int[] iArr = motionController.mInterpolateVariables;
                    double[] dArr3 = motionController.mInterpolateVelocity;
                    double[] dArr4 = motionController.mInterpolateData;
                    motionPaths.getClass();
                    MotionPaths.setDpDt(f2, f3, fArr, iArr, dArr3, dArr4);
                }
            } else {
                int[] iArr2 = motionController.mInterpolateVariables;
                double[] dArr5 = motionController.mInterpolateData;
                motionPaths.getClass();
                MotionPaths.setDpDt(f2, f3, fArr, iArr2, dArr, dArr5);
            }
        } else {
            MotionPaths motionPaths2 = motionController.mEndMotionPath;
            float f5 = motionPaths2.mX - motionPaths.mX;
            float f6 = motionPaths2.mY - motionPaths.mY;
            float f7 = motionPaths2.mWidth - motionPaths.mWidth;
            float f8 = (motionPaths2.mHeight - motionPaths.mHeight) + f6;
            fArr[0] = ((f7 + f5) * f2) + ((1.0f - f2) * f5);
            fArr[1] = (f8 * f3) + ((1.0f - f3) * f6);
        }
        viewById.getY();
    }

    public int[] getConstraintSetIds() {
        MotionScene motionScene = this.mScene;
        if (motionScene == null) {
            return null;
        }
        return motionScene.getConstraintSetIds();
    }

    public int getCurrentState() {
        return this.mCurrentState;
    }

    public ArrayList<MotionScene.Transition> getDefinedTransitions() {
        MotionScene motionScene = this.mScene;
        if (motionScene == null) {
            return null;
        }
        return motionScene.getDefinedTransitions();
    }

    public DesignTool getDesignTool() {
        if (this.mDesignTool == null) {
            DesignTool designTool = new DesignTool();
            designTool.mLastStartState = null;
            designTool.mLastEndState = null;
            designTool.mLastStartStateId = -1;
            designTool.mLastEndStateId = -1;
            designTool.mMotionLayout = this;
            VarHandle.storeStoreFence();
            this.mDesignTool = designTool;
        }
        return this.mDesignTool;
    }

    public int getEndState() {
        return this.mEndState;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.mTransitionLastPosition;
    }

    public MotionScene getScene() {
        return this.mScene;
    }

    public int getStartState() {
        return this.mBeginState;
    }

    public float getTargetPosition() {
        return this.mTransitionGoalPosition;
    }

    public final MotionScene.Transition getTransition(int i) {
        ArrayList arrayList = this.mScene.mTransitionList;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            MotionScene.Transition transition = (MotionScene.Transition) obj;
            if (transition.mId == i) {
                return transition;
            }
        }
        return null;
    }

    public Bundle getTransitionState() {
        if (this.mStateCache == null) {
            this.mStateCache = new StateCache();
        }
        StateCache stateCache = this.mStateCache;
        MotionLayout motionLayout = MotionLayout.this;
        stateCache.mEndState = motionLayout.mEndState;
        stateCache.mStartState = motionLayout.mBeginState;
        stateCache.mVelocity = motionLayout.getVelocity();
        stateCache.mProgress = motionLayout.getProgress();
        return this.mStateCache.getTransitionState();
    }

    public long getTransitionTimeMs() {
        if (this.mScene != null) {
            this.mTransitionDuration = r0.getDuration() / 1000.0f;
        }
        return (long) (this.mTransitionDuration * 1000.0f);
    }

    public float getVelocity() {
        return this.mLastVelocity;
    }

    public final boolean handlesTouchEvent(View view, MotionEvent motionEvent, float f, float f2) {
        boolean z;
        boolean zOnTouchEvent;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if (handlesTouchEvent(viewGroup.getChildAt(childCount), motionEvent, (r3.getLeft() + f) - view.getScrollX(), (r3.getTop() + f2) - view.getScrollY())) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        if (!z) {
            this.mBoundsCheck.set(f, f2, (view.getRight() + f) - view.getLeft(), (view.getBottom() + f2) - view.getTop());
            if (motionEvent.getAction() != 0 || this.mBoundsCheck.contains(motionEvent.getX(), motionEvent.getY())) {
                float f3 = -f;
                float f4 = -f2;
                Matrix matrix = view.getMatrix();
                if (matrix.isIdentity()) {
                    motionEvent.offsetLocation(f3, f4);
                    zOnTouchEvent = view.onTouchEvent(motionEvent);
                    motionEvent.offsetLocation(-f3, -f4);
                } else {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(f3, f4);
                    if (this.mInverseMatrix == null) {
                        this.mInverseMatrix = new Matrix();
                    }
                    matrix.invert(this.mInverseMatrix);
                    motionEventObtain.transform(this.mInverseMatrix);
                    zOnTouchEvent = view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zOnTouchEvent) {
                    return true;
                }
            }
        }
        return z;
    }

    public final void init(AttributeSet attributeSet) throws Resources.NotFoundException {
        MotionScene motionScene;
        IS_IN_EDIT_MODE = isInEditMode();
        int i = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionLayout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 2) {
                    this.mScene = new MotionScene(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == 1) {
                    this.mCurrentState = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == 4) {
                    this.mTransitionGoalPosition = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.mInTransition = true;
                } else if (index == 0) {
                    z = typedArrayObtainStyledAttributes.getBoolean(index, z);
                } else if (index == 5) {
                    if (this.mDebugPath == 0) {
                        this.mDebugPath = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == 3) {
                    this.mDebugPath = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (this.mScene == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z) {
                this.mScene = null;
            }
        }
        if (this.mDebugPath != 0) {
            MotionScene motionScene2 = this.mScene;
            if (motionScene2 == null) {
                Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            } else {
                int startId = motionScene2.getStartId();
                MotionScene motionScene3 = this.mScene;
                ConstraintSet constraintSet = motionScene3.getConstraintSet(motionScene3.getStartId());
                String name = Debug.getName(startId, getContext());
                int childCount = getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    int id = childAt.getId();
                    if (id == -1) {
                        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("CHECK: ", name, " ALL VIEWS SHOULD HAVE ID's ");
                        sbM.append(childAt.getClass().getName());
                        sbM.append(" does not!");
                        Log.w("MotionLayout", sbM.toString());
                    }
                    if (constraintSet.getConstraint(id) == null) {
                        StringBuilder sbM2 = ActivityResultRegistry$$ExternalSyntheticOutline0.m("CHECK: ", name, " NO CONSTRAINTS for ");
                        sbM2.append(Debug.getName(childAt));
                        Log.w("MotionLayout", sbM2.toString());
                    }
                }
                int[] knownIds = constraintSet.getKnownIds();
                for (int i4 = 0; i4 < knownIds.length; i4++) {
                    int i5 = knownIds[i4];
                    String name2 = Debug.getName(i5, getContext());
                    if (findViewById(knownIds[i4]) == null) {
                        Log.w("MotionLayout", "CHECK: " + name + " NO View matches id " + name2);
                    }
                    if (constraintSet.getHeight(i5) == -1) {
                        Log.w("MotionLayout", CarZone$$ExternalSyntheticOutline0.m("CHECK: ", name, "(", name2, ") no LAYOUT_HEIGHT"));
                    }
                    if (constraintSet.getWidth(i5) == -1) {
                        Log.w("MotionLayout", CarZone$$ExternalSyntheticOutline0.m("CHECK: ", name, "(", name2, ") no LAYOUT_HEIGHT"));
                    }
                }
                SparseIntArray sparseIntArray = new SparseIntArray();
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                ArrayList<MotionScene.Transition> definedTransitions = this.mScene.getDefinedTransitions();
                int size = definedTransitions.size();
                while (i < size) {
                    MotionScene.Transition transition = definedTransitions.get(i);
                    i++;
                    MotionScene.Transition transition2 = transition;
                    MotionScene.Transition transition3 = this.mScene.mCurrentTransition;
                    if (transition2.getStartConstraintSetId() == transition2.getEndConstraintSetId()) {
                        Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
                    }
                    int startConstraintSetId = transition2.getStartConstraintSetId();
                    int endConstraintSetId = transition2.getEndConstraintSetId();
                    String name3 = Debug.getName(startConstraintSetId, getContext());
                    String name4 = Debug.getName(endConstraintSetId, getContext());
                    if (sparseIntArray.get(startConstraintSetId) == endConstraintSetId) {
                        Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + name3 + "->" + name4);
                    }
                    if (sparseIntArray2.get(endConstraintSetId) == startConstraintSetId) {
                        Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + name3 + "->" + name4);
                    }
                    sparseIntArray.put(startConstraintSetId, endConstraintSetId);
                    sparseIntArray2.put(endConstraintSetId, startConstraintSetId);
                    if (this.mScene.getConstraintSet(startConstraintSetId) == null) {
                        Log.e("MotionLayout", " no such constraintSetStart " + name3);
                    }
                    if (this.mScene.getConstraintSet(endConstraintSetId) == null) {
                        Log.e("MotionLayout", " no such constraintSetEnd " + name3);
                    }
                }
            }
        }
        if (this.mCurrentState != -1 || (motionScene = this.mScene) == null) {
            return;
        }
        this.mCurrentState = motionScene.getStartId();
        this.mBeginState = this.mScene.getStartId();
        this.mEndState = this.mScene.getEndId();
    }

    public final void jumpToState(int i) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        if (!isAttachedToWindow()) {
            this.mCurrentState = i;
        }
        if (this.mBeginState == i) {
            setProgress(0.0f);
        } else if (this.mEndState == i) {
            setProgress(1.0f);
        } else {
            setTransition(i, i);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void loadLayoutDescription(int i) {
        MotionScene.Transition transition;
        if (i == 0) {
            this.mScene = null;
            return;
        }
        try {
            MotionScene motionScene = new MotionScene(getContext(), this, i);
            this.mScene = motionScene;
            if (this.mCurrentState == -1) {
                this.mCurrentState = motionScene.getStartId();
                this.mBeginState = this.mScene.getStartId();
                this.mEndState = this.mScene.getEndId();
            }
            if (!isAttachedToWindow()) {
                this.mScene = null;
                return;
            }
            try {
                Display display = getDisplay();
                if (display != null) {
                    display.getRotation();
                }
                MotionScene motionScene2 = this.mScene;
                if (motionScene2 != null) {
                    ConstraintSet constraintSet = motionScene2.getConstraintSet(this.mCurrentState);
                    this.mScene.readFallback(this);
                    if (constraintSet != null) {
                        constraintSet.applyTo(this);
                    }
                    this.mBeginState = this.mCurrentState;
                }
                onNewStateAttachHandlers();
                StateCache stateCache = this.mStateCache;
                if (stateCache != null) {
                    if (!this.mDelayedApply) {
                        stateCache.apply();
                        return;
                    }
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.this$0 = this;
                    VarHandle.storeStoreFence();
                    post(anonymousClass1);
                    return;
                }
                MotionScene motionScene3 = this.mScene;
                if (motionScene3 == null || (transition = motionScene3.mCurrentTransition) == null || transition.getAutoTransition() != 4) {
                    return;
                }
                transitionToEnd();
                setState(TransitionState.SETUP);
                setState(TransitionState.MOVING);
            } catch (Exception e) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e);
            }
        } catch (Exception e2) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        MotionScene.Transition transition;
        int i;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            display.getRotation();
        }
        MotionScene motionScene = this.mScene;
        if (motionScene != null && (i = this.mCurrentState) != -1) {
            ConstraintSet constraintSet = motionScene.getConstraintSet(i);
            this.mScene.readFallback(this);
            if (constraintSet != null) {
                constraintSet.applyTo(this);
            }
            this.mBeginState = this.mCurrentState;
        }
        onNewStateAttachHandlers();
        StateCache stateCache = this.mStateCache;
        if (stateCache != null) {
            if (!this.mDelayedApply) {
                stateCache.apply();
                return;
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            post(anonymousClass1);
            return;
        }
        MotionScene motionScene2 = this.mScene;
        if (motionScene2 == null || (transition = motionScene2.mCurrentTransition) == null || transition.getAutoTransition() != 4) {
            return;
        }
        transitionToEnd();
        setState(TransitionState.SETUP);
        setState(TransitionState.MOVING);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00fd  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.mInLayout = true;
        try {
            if (this.mScene == null) {
                super.onLayout(z, i, i2, i3, i4);
                this.mInLayout = false;
                return;
            }
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (this.mLastLayoutWidth != i5 || this.mLastLayoutHeight != i6) {
                rebuildScene();
                evaluate(true);
            }
            this.mLastLayoutWidth = i5;
            this.mLastLayoutHeight = i6;
            this.mInLayout = false;
        } catch (Throwable th) {
            this.mInLayout = false;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r18, int r19) throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r21v0, types: [android.view.View, java.lang.Object] */
    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        MotionScene.Transition transition;
        boolean z;
        float f;
        float f2;
        boolean z2;
        TouchResponse touchResponse;
        float f3;
        TouchResponse touchResponse2;
        TouchResponse touchResponse3;
        int touchRegionId;
        MotionScene motionScene = this.mScene;
        if (motionScene == null || (transition = motionScene.mCurrentTransition) == null || (z = transition.mDisable)) {
            return;
        }
        int i4 = -1;
        if (z || (touchResponse3 = transition.getTouchResponse()) == null || (touchRegionId = touchResponse3.getTouchRegionId()) == -1 || view.getId() == touchRegionId) {
            if (motionScene.getMoveWhenScrollAtTop()) {
                TouchResponse touchResponse4 = transition.getTouchResponse();
                if (touchResponse4 != null && (touchResponse4.getFlags() & 4) != 0) {
                    i4 = i2;
                }
                float f4 = this.mTransitionPosition;
                if ((f4 == 1.0f || f4 == 0.0f) && view.canScrollVertically(i4)) {
                    return;
                }
            }
            if (transition.getTouchResponse() == null || (transition.getTouchResponse().getFlags() & 1) == 0) {
                f = 1.0f;
                f2 = 0.0f;
            } else {
                float f5 = i;
                float f6 = i2;
                MotionScene.Transition transition2 = motionScene.mCurrentTransition;
                if (transition2 == null || (touchResponse2 = transition2.mTouchResponse) == null) {
                    f = 1.0f;
                    f2 = 0.0f;
                    f3 = 0.0f;
                } else {
                    f2 = 0.0f;
                    f = 1.0f;
                    touchResponse2.mMotionLayout.getAnchorDpDt(touchResponse2.mMotionLayout.getProgress(), touchResponse2.mTouchAnchorX, touchResponse2.mTouchAnchorY, touchResponse2.mTouchAnchorId, touchResponse2.mAnchorDpDt);
                    float f7 = touchResponse2.mTouchDirectionX;
                    float[] fArr = touchResponse2.mAnchorDpDt;
                    if (f7 != 0.0f) {
                        if (fArr[0] == 0.0f) {
                            fArr[0] = 1.0E-7f;
                        }
                        f3 = (f5 * f7) / fArr[0];
                    } else {
                        if (fArr[1] == 0.0f) {
                            fArr[1] = 1.0E-7f;
                        }
                        f3 = (f6 * touchResponse2.mTouchDirectionY) / fArr[1];
                    }
                }
                float f8 = this.mTransitionLastPosition;
                if ((f8 <= f2 && f3 < f2) || (f8 >= f && f3 > f2)) {
                    view.setNestedScrollingEnabled(false);
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
                    anonymousClass1.this$0 = view;
                    VarHandle.storeStoreFence();
                    view.post(anonymousClass1);
                    return;
                }
            }
            float f9 = this.mTransitionPosition;
            long nanoTime = getNanoTime();
            float f10 = i;
            this.mScrollTargetDX = f10;
            float f11 = i2;
            this.mScrollTargetDY = f11;
            this.mScrollTargetDT = (float) ((nanoTime - this.mScrollTargetTime) * 1.0E-9d);
            this.mScrollTargetTime = nanoTime;
            MotionScene.Transition transition3 = motionScene.mCurrentTransition;
            if (transition3 == null || (touchResponse = transition3.mTouchResponse) == null) {
                z2 = 1;
            } else {
                float[] fArr2 = touchResponse.mAnchorDpDt;
                MotionLayout motionLayout = touchResponse.mMotionLayout;
                float progress = motionLayout.getProgress();
                if (!touchResponse.mDragStarted) {
                    touchResponse.mDragStarted = true;
                    motionLayout.setProgress(progress);
                }
                boolean z3 = true;
                touchResponse.mMotionLayout.getAnchorDpDt(progress, touchResponse.mTouchAnchorX, touchResponse.mTouchAnchorY, touchResponse.mTouchAnchorId, touchResponse.mAnchorDpDt);
                if (Math.abs((touchResponse.mTouchDirectionY * fArr2[1]) + (touchResponse.mTouchDirectionX * fArr2[0])) < 0.01d) {
                    fArr2[0] = 0.01f;
                    fArr2[1] = 0.01f;
                }
                float f12 = touchResponse.mTouchDirectionX;
                float fMax = Math.max(Math.min(progress + (f12 != f2 ? (f10 * f12) / fArr2[0] : (f11 * touchResponse.mTouchDirectionY) / fArr2[1]), f), f2);
                z2 = z3;
                if (fMax != motionLayout.getProgress()) {
                    motionLayout.setProgress(fMax);
                    z2 = z3;
                }
            }
            if (f9 != this.mTransitionPosition) {
                iArr[0] = i;
                iArr[z2] = i2;
            }
            evaluate(false);
            if (iArr[0] == 0 && iArr[z2] == 0) {
                return;
            }
            this.mUndergoingMotion = z2;
        }
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.mUndergoingMotion || i != 0 || i2 != 0) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
        }
        this.mUndergoingMotion = false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        this.mScrollTargetTime = getNanoTime();
        this.mScrollTargetDT = 0.0f;
        this.mScrollTargetDX = 0.0f;
        this.mScrollTargetDY = 0.0f;
    }

    public final void onNewStateAttachHandlers() {
        MotionScene.Transition transition;
        TouchResponse touchResponse;
        View viewFindViewById;
        MotionScene motionScene = this.mScene;
        if (motionScene == null) {
            return;
        }
        if (motionScene.autoTransition(this, this.mCurrentState)) {
            requestLayout();
            return;
        }
        int i = this.mCurrentState;
        if (i != -1) {
            MotionScene motionScene2 = this.mScene;
            ArrayList arrayList = motionScene2.mTransitionList;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                MotionScene.Transition transition2 = (MotionScene.Transition) obj;
                if (transition2.mOnClicks.size() > 0) {
                    ArrayList arrayList2 = transition2.mOnClicks;
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        ((MotionScene.Transition.TransitionOnClick) obj2).removeOnClickListeners(this);
                    }
                }
            }
            ArrayList arrayList3 = motionScene2.mAbstractTransitionList;
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                MotionScene.Transition transition3 = (MotionScene.Transition) obj3;
                if (transition3.mOnClicks.size() > 0) {
                    ArrayList arrayList4 = transition3.mOnClicks;
                    int size4 = arrayList4.size();
                    int i5 = 0;
                    while (i5 < size4) {
                        Object obj4 = arrayList4.get(i5);
                        i5++;
                        ((MotionScene.Transition.TransitionOnClick) obj4).removeOnClickListeners(this);
                    }
                }
            }
            ArrayList arrayList5 = motionScene2.mTransitionList;
            int size5 = arrayList5.size();
            int i6 = 0;
            while (i6 < size5) {
                Object obj5 = arrayList5.get(i6);
                i6++;
                MotionScene.Transition transition4 = (MotionScene.Transition) obj5;
                if (transition4.mOnClicks.size() > 0) {
                    ArrayList arrayList6 = transition4.mOnClicks;
                    int size6 = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size6) {
                        Object obj6 = arrayList6.get(i7);
                        i7++;
                        ((MotionScene.Transition.TransitionOnClick) obj6).addOnClickListeners(this, i, transition4);
                    }
                }
            }
            ArrayList arrayList7 = motionScene2.mAbstractTransitionList;
            int size7 = arrayList7.size();
            int i8 = 0;
            while (i8 < size7) {
                Object obj7 = arrayList7.get(i8);
                i8++;
                MotionScene.Transition transition5 = (MotionScene.Transition) obj7;
                if (transition5.mOnClicks.size() > 0) {
                    ArrayList arrayList8 = transition5.mOnClicks;
                    int size8 = arrayList8.size();
                    int i9 = 0;
                    while (i9 < size8) {
                        Object obj8 = arrayList8.get(i9);
                        i9++;
                        ((MotionScene.Transition.TransitionOnClick) obj8).addOnClickListeners(this, i, transition5);
                    }
                }
            }
        }
        if (!this.mScene.supportTouch() || (transition = this.mScene.mCurrentTransition) == null || (touchResponse = transition.mTouchResponse) == null) {
            return;
        }
        MotionLayout motionLayout = touchResponse.mMotionLayout;
        int i10 = touchResponse.mTouchAnchorId;
        if (i10 != -1) {
            viewFindViewById = motionLayout.findViewById(i10);
            if (viewFindViewById == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + Debug.getName(touchResponse.mTouchAnchorId, motionLayout.getContext()));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new TouchResponse.AnonymousClass1());
            nestedScrollView.setOnScrollChangeListener(new TouchResponse.AnonymousClass2());
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            motionScene.setRtl(isRtl());
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        MotionScene.Transition transition;
        MotionScene motionScene = this.mScene;
        return (motionScene == null || (transition = motionScene.mCurrentTransition) == null || transition.getTouchResponse() == null || (this.mScene.mCurrentTransition.getTouchResponse().getFlags() & 2) != 0) ? false : true;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View view, int i) {
        TouchResponse touchResponse;
        int i2;
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            float f = this.mScrollTargetDT;
            if (f == 0.0f) {
                return;
            }
            float f2 = this.mScrollTargetDX / f;
            float f3 = this.mScrollTargetDY / f;
            MotionScene.Transition transition = motionScene.mCurrentTransition;
            if (transition == null || (touchResponse = transition.mTouchResponse) == null) {
                return;
            }
            touchResponse.mDragStarted = false;
            MotionLayout motionLayout = touchResponse.mMotionLayout;
            float progress = motionLayout.getProgress();
            touchResponse.mMotionLayout.getAnchorDpDt(progress, touchResponse.mTouchAnchorX, touchResponse.mTouchAnchorY, touchResponse.mTouchAnchorId, touchResponse.mAnchorDpDt);
            float f4 = touchResponse.mTouchDirectionX;
            float[] fArr = touchResponse.mAnchorDpDt;
            float f5 = f4 != 0.0f ? (f2 * f4) / fArr[0] : (f3 * touchResponse.mTouchDirectionY) / fArr[1];
            if (!Float.isNaN(f5)) {
                progress += f5 / 3.0f;
            }
            if (progress == 0.0f || progress == 1.0f || (i2 = touchResponse.mOnTouchUp) == 3) {
                return;
            }
            motionLayout.touchAnimateTo(((double) progress) >= 0.5d ? 1.0f : 0.0f, f5, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x057a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r37) throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 2028
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.mTransitionListeners == null) {
                this.mTransitionListeners = new CopyOnWriteArrayList();
            }
            this.mTransitionListeners.add(motionHelper);
            if (motionHelper.mUseOnShow) {
                if (this.mOnShowHelpers == null) {
                    this.mOnShowHelpers = new ArrayList();
                }
                this.mOnShowHelpers.add(motionHelper);
            }
            if (motionHelper.mUseOnHide) {
                if (this.mOnHideHelpers == null) {
                    this.mOnHideHelpers = new ArrayList();
                }
                this.mOnHideHelpers.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.mOnShowHelpers;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.mOnHideHelpers;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void parseLayoutDescription(int i) {
        this.mConstraintLayoutSpec = null;
    }

    public final void processTransitionCompleted() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (this.mTransitionListener == null && ((copyOnWriteArrayList = this.mTransitionListeners) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        ArrayList arrayList = this.mTransitionCompleted;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Integer num = (Integer) obj;
            TransitionListener transitionListener = this.mTransitionListener;
            if (transitionListener != null) {
                transitionListener.onTransitionCompleted(this, num.intValue());
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.mTransitionListeners;
            if (copyOnWriteArrayList2 != null) {
                Iterator it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    ((TransitionListener) it.next()).onTransitionCompleted(this, num.intValue());
                }
            }
        }
        this.mTransitionCompleted.clear();
    }

    public final void rebuildScene() throws Resources.NotFoundException {
        this.mModel.reEvaluateState();
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        MotionScene motionScene;
        MotionScene.Transition transition;
        if (!this.mMeasureDuringTransition && this.mCurrentState == -1 && (motionScene = this.mScene) != null && (transition = motionScene.mCurrentTransition) != null) {
            int layoutDuringTransition = transition.getLayoutDuringTransition();
            if (layoutDuringTransition == 0) {
                return;
            }
            if (layoutDuringTransition == 2) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    ((MotionController) this.mFrameArrayList.get(getChildAt(i))).mForceMeasure = true;
                }
                return;
            }
        }
        super.requestLayout();
    }

    public void setDebugMode(int i) {
        this.mDebugPath = i;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z) {
        this.mDelayedApply = z;
    }

    public void setInteractionEnabled(boolean z) {
        this.mInteractionEnabled = z;
    }

    public void setInterpolatedProgress(float f) {
        if (this.mScene != null) {
            setState(TransitionState.MOVING);
            Interpolator interpolator = this.mScene.getInterpolator();
            if (interpolator != null) {
                setProgress(interpolator.getInterpolation(f));
                return;
            }
        }
        setProgress(f);
    }

    public void setOnHide(float f) {
        ArrayList arrayList = this.mOnHideHelpers;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((MotionHelper) this.mOnHideHelpers.get(i)).setProgress(f);
            }
        }
    }

    public void setOnShow(float f) {
        ArrayList arrayList = this.mOnShowHelpers;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((MotionHelper) this.mOnShowHelpers.get(i)).setProgress(f);
            }
        }
    }

    public void setProgress(float f) {
        if (f < 0.0f || f > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new StateCache();
            }
            this.mStateCache.setProgress(f);
            return;
        }
        TransitionState transitionState = TransitionState.FINISHED;
        TransitionState transitionState2 = TransitionState.MOVING;
        if (f <= 0.0f) {
            if (this.mTransitionLastPosition == 1.0f && this.mCurrentState == this.mEndState) {
                setState(transitionState2);
            }
            this.mCurrentState = this.mBeginState;
            if (this.mTransitionLastPosition == 0.0f) {
                setState(transitionState);
            }
        } else if (f >= 1.0f) {
            if (this.mTransitionLastPosition == 0.0f && this.mCurrentState == this.mBeginState) {
                setState(transitionState2);
            }
            this.mCurrentState = this.mEndState;
            if (this.mTransitionLastPosition == 1.0f) {
                setState(transitionState);
            }
        } else {
            this.mCurrentState = -1;
            setState(transitionState2);
        }
        if (this.mScene == null) {
            return;
        }
        this.mTransitionInstantly = true;
        this.mTransitionGoalPosition = f;
        this.mTransitionPosition = f;
        this.mTransitionLastTime = -1L;
        this.mAnimationStartTime = -1L;
        this.mInterpolator = null;
        this.mInTransition = true;
        invalidate();
    }

    public void setScene(MotionScene motionScene) throws Resources.NotFoundException {
        this.mScene = motionScene;
        motionScene.setRtl(isRtl());
        rebuildScene();
    }

    public void setStartState(int i) {
        if (isAttachedToWindow()) {
            this.mCurrentState = i;
            return;
        }
        if (this.mStateCache == null) {
            this.mStateCache = new StateCache();
        }
        this.mStateCache.setStartState(i);
        this.mStateCache.setEndState(i);
    }

    public void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.mCurrentState == -1) {
            return;
        }
        TransitionState transitionState3 = this.mTransitionState;
        this.mTransitionState = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            fireTransitionChange();
        }
        int iOrdinal = transitionState3.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 && transitionState == transitionState2) {
                fireTransitionCompleted();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            fireTransitionChange();
        }
        if (transitionState == transitionState2) {
            fireTransitionCompleted();
        }
    }

    public void setTransition(int i) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        if (this.mScene != null) {
            MotionScene.Transition transition = getTransition(i);
            this.mBeginState = transition.getStartConstraintSetId();
            this.mEndState = transition.getEndConstraintSetId();
            if (!isAttachedToWindow()) {
                if (this.mStateCache == null) {
                    this.mStateCache = new StateCache();
                }
                this.mStateCache.setStartState(this.mBeginState);
                this.mStateCache.setEndState(this.mEndState);
                return;
            }
            int i2 = this.mCurrentState;
            float f = i2 == this.mBeginState ? 0.0f : i2 == this.mEndState ? 1.0f : Float.NaN;
            this.mScene.setTransition(transition);
            this.mModel.initFrom(this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
            rebuildScene();
            if (this.mTransitionLastPosition != f) {
                if (f == 0.0f) {
                    endTrigger(true);
                    this.mScene.getConstraintSet(this.mBeginState).applyTo(this);
                } else if (f == 1.0f) {
                    endTrigger(false);
                    this.mScene.getConstraintSet(this.mEndState).applyTo(this);
                }
            }
            this.mTransitionLastPosition = Float.isNaN(f) ? 0.0f : f;
            if (!Float.isNaN(f)) {
                setProgress(f);
            } else {
                Debug.getLocation();
                animateTo(0.0f);
            }
        }
    }

    public void setTransitionDuration(int i) {
        MotionScene motionScene = this.mScene;
        if (motionScene == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            motionScene.setDuration(i);
        }
    }

    public void setTransitionListener(TransitionListener transitionListener) {
        this.mTransitionListener = transitionListener;
    }

    public void setTransitionState(Bundle bundle) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        if (this.mStateCache == null) {
            this.mStateCache = new StateCache();
        }
        this.mStateCache.setTransitionState(bundle);
        if (isAttachedToWindow()) {
            this.mStateCache.apply();
        }
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return Debug.getName(this.mBeginState, context) + "->" + Debug.getName(this.mEndState, context) + " (pos:" + this.mTransitionLastPosition + " Dpos/Dt:" + this.mLastVelocity;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void touchAnimateTo(float r14, float r15, int r16) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.touchAnimateTo(float, float, int):void");
    }

    public final void transitionToEnd() {
        animateTo(1.0f);
        this.mOnComplete = null;
    }

    public final void transitionToState(int i) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        StateSet stateSet;
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new StateCache();
            }
            this.mStateCache.setEndState(i);
            return;
        }
        MotionScene motionScene = this.mScene;
        if (motionScene != null && (stateSet = motionScene.mStateSet) != null) {
            int i2 = this.mCurrentState;
            StateSet.State state = (StateSet.State) stateSet.mStateList.get(i);
            if (state == null) {
                i2 = i;
            } else {
                int i3 = state.mConstraintID;
                if (i3 != i2) {
                    ArrayList arrayList = state.mVariants;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size) {
                            i2 = i3;
                            break;
                        }
                        Object obj = arrayList.get(i4);
                        i4++;
                        if (i2 == ((StateSet.Variant) obj).mConstraintID) {
                            break;
                        }
                    }
                }
            }
            if (i2 != -1) {
                i = i2;
            }
        }
        int i5 = this.mCurrentState;
        if (i5 == i) {
            return;
        }
        if (this.mBeginState == i) {
            animateTo(0.0f);
            return;
        }
        if (this.mEndState == i) {
            animateTo(1.0f);
            return;
        }
        this.mEndState = i;
        if (i5 != -1) {
            setTransition(i5, i);
            animateTo(1.0f);
            this.mTransitionLastPosition = 0.0f;
            transitionToEnd();
            return;
        }
        this.mTemporalInterpolator = false;
        this.mTransitionGoalPosition = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionLastTime = getNanoTime();
        this.mAnimationStartTime = getNanoTime();
        this.mTransitionInstantly = false;
        this.mInterpolator = null;
        this.mTransitionDuration = this.mScene.getDuration() / 1000.0f;
        this.mBeginState = -1;
        this.mScene.setTransition(-1, this.mEndState);
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        this.mFrameArrayList.clear();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            this.mFrameArrayList.put(childAt, new MotionController(childAt));
            sparseArray.put(childAt.getId(), (MotionController) this.mFrameArrayList.get(childAt));
        }
        this.mInTransition = true;
        this.mModel.initFrom(null, this.mScene.getConstraintSet(i));
        rebuildScene();
        this.mModel.build();
        int childCount2 = getChildCount();
        for (int i7 = 0; i7 < childCount2; i7++) {
            View childAt2 = getChildAt(i7);
            MotionController motionController = (MotionController) this.mFrameArrayList.get(childAt2);
            if (motionController != null) {
                motionController.setStartCurrentState(childAt2);
            }
        }
        int width = getWidth();
        int height = getHeight();
        for (int i8 = 0; i8 < childCount; i8++) {
            MotionController motionController2 = (MotionController) this.mFrameArrayList.get(getChildAt(i8));
            if (motionController2 != null) {
                this.mScene.getKeyFrames(motionController2);
                motionController2.setup(width, height, getNanoTime());
            }
        }
        float staggered = this.mScene.getStaggered();
        if (staggered != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i9 = 0; i9 < childCount; i9++) {
                MotionController motionController3 = (MotionController) this.mFrameArrayList.get(getChildAt(i9));
                float finalY = motionController3.getFinalY() + motionController3.getFinalX();
                fMin = Math.min(fMin, finalY);
                fMax = Math.max(fMax, finalY);
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                MotionController motionController4 = (MotionController) this.mFrameArrayList.get(getChildAt(i10));
                float finalX = motionController4.getFinalX();
                float finalY2 = motionController4.getFinalY();
                motionController4.mStaggerScale = 1.0f / (1.0f - staggered);
                motionController4.mStaggerOffset = staggered - ((((finalX + finalY2) - fMin) * staggered) / (fMax - fMin));
            }
        }
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mInTransition = true;
        invalidate();
    }

    public final void updateState(ConstraintSet constraintSet, int i) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            motionScene.mConstraintSetMap.put(i, constraintSet);
        }
        this.mModel.initFrom(this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
        rebuildScene();
        if (this.mCurrentState == i) {
            constraintSet.applyTo(this);
        }
    }

    public final void viewTransition(int i, View... viewArr) {
        MotionScene motionScene = this.mScene;
        if (motionScene == null) {
            Log.e("MotionLayout", " no motionScene");
            return;
        }
        ViewTransitionController viewTransitionController = motionScene.mViewTransitionController;
        String str = viewTransitionController.mTAG;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = viewTransitionController.mViewTransitions;
        int size = arrayList2.size();
        ViewTransition viewTransition = null;
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            ViewTransition viewTransition2 = (ViewTransition) arrayList2.get(i2);
            if (viewTransition2.getId() == i) {
                for (View view : viewArr) {
                    if (viewTransition2.checkTags(view)) {
                        arrayList.add(view);
                    }
                }
                if (arrayList.isEmpty()) {
                    viewTransition = viewTransition2;
                } else {
                    View[] viewArr2 = (View[]) arrayList.toArray(new View[0]);
                    MotionLayout motionLayout = viewTransitionController.mMotionLayout;
                    viewTransition = viewTransition2;
                    int currentState = motionLayout.getCurrentState();
                    if (viewTransition.mViewTransitionMode == 2) {
                        viewTransition.applyTransition(viewTransitionController, viewTransitionController.mMotionLayout, currentState, null, viewArr2);
                    } else if (currentState == -1) {
                        Log.w(str, "No support for ViewTransition within transition yet. Currently: ".concat(motionLayout.toString()));
                    } else {
                        MotionScene motionScene2 = motionLayout.mScene;
                        ConstraintSet constraintSet = motionScene2 == null ? null : motionScene2.getConstraintSet(currentState);
                        if (constraintSet != null) {
                            viewTransition.applyTransition(viewTransitionController, viewTransitionController.mMotionLayout, currentState, constraintSet, viewArr2);
                        }
                    }
                    arrayList.clear();
                }
            }
            i2 = i3;
        }
        if (viewTransition == null) {
            Log.e(str, " Could not find ViewTransition");
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void setState(int i, int i2, int i3) {
        setState(TransitionState.SETUP);
        this.mCurrentState = i;
        this.mBeginState = -1;
        this.mEndState = -1;
        ConstraintLayoutStates constraintLayoutStates = this.mConstraintLayoutSpec;
        if (constraintLayoutStates != null) {
            constraintLayoutStates.updateConstraints(i2, i3, i);
            return;
        }
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            motionScene.getConstraintSet(i).applyTo(this);
        }
    }

    public MotionLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.mProgressInterpolator = null;
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap();
        this.mAnimationStartTime = 0L;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = false;
        this.mStopLogic = new StopLogic();
        this.mDecelerateLogic = new DecelerateInterpolator();
        this.mUndergoingMotion = false;
        this.mKeepAnimating = false;
        this.mOnShowHelpers = null;
        this.mOnHideHelpers = null;
        this.mTransitionListeners = null;
        this.mFrames = 0;
        this.mLastDrawTime = -1L;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mMeasureDuringTransition = false;
        this.mKeyCache = new KeyCache();
        this.mInLayout = false;
        this.mOnComplete = null;
        this.mPreRotate = new HashMap();
        this.mTempRect = new Rect();
        this.mDelayedApply = false;
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new Model();
        this.mNeedsFireTransitionCompleted = false;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mInverseMatrix = null;
        this.mTransitionCompleted = new ArrayList();
        init(attributeSet);
    }

    public final void setTransition(int i, int i2) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new StateCache();
            }
            this.mStateCache.setStartState(i);
            this.mStateCache.setEndState(i2);
            return;
        }
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            this.mBeginState = i;
            this.mEndState = i2;
            motionScene.setTransition(i, i2);
            this.mModel.initFrom(this.mScene.getConstraintSet(i), this.mScene.getConstraintSet(i2));
            rebuildScene();
            this.mTransitionLastPosition = 0.0f;
            animateTo(0.0f);
        }
    }

    public void setTransition(MotionScene.Transition transition) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        this.mScene.setTransition(transition);
        setState(TransitionState.SETUP);
        if (this.mCurrentState == this.mScene.getEndId()) {
            this.mTransitionLastPosition = 1.0f;
            this.mTransitionPosition = 1.0f;
            this.mTransitionGoalPosition = 1.0f;
        } else {
            this.mTransitionLastPosition = 0.0f;
            this.mTransitionPosition = 0.0f;
            this.mTransitionGoalPosition = 0.0f;
        }
        this.mTransitionLastTime = (transition.mTransitionFlags & 1) != 0 ? -1L : getNanoTime();
        int startId = this.mScene.getStartId();
        int endId = this.mScene.getEndId();
        if (startId == this.mBeginState && endId == this.mEndState) {
            return;
        }
        this.mBeginState = startId;
        this.mEndState = endId;
        this.mScene.setTransition(startId, endId);
        this.mModel.initFrom(this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
        Model model = this.mModel;
        int i = this.mBeginState;
        int i2 = this.mEndState;
        model.mStartId = i;
        model.mEndId = i2;
        model.reEvaluateState();
        rebuildScene();
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mProgressInterpolator = null;
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap();
        this.mAnimationStartTime = 0L;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = false;
        this.mStopLogic = new StopLogic();
        this.mDecelerateLogic = new DecelerateInterpolator();
        this.mUndergoingMotion = false;
        this.mKeepAnimating = false;
        this.mOnShowHelpers = null;
        this.mOnHideHelpers = null;
        this.mTransitionListeners = null;
        this.mFrames = 0;
        this.mLastDrawTime = -1L;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mMeasureDuringTransition = false;
        this.mKeyCache = new KeyCache();
        this.mInLayout = false;
        this.mOnComplete = null;
        this.mPreRotate = new HashMap();
        this.mTempRect = new Rect();
        this.mDelayedApply = false;
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new Model();
        this.mNeedsFireTransitionCompleted = false;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mInverseMatrix = null;
        this.mTransitionCompleted = new ArrayList();
        init(attributeSet);
    }
}
