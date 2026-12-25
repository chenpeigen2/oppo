package com.coui.appcompat.seekbar.core;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.AbsSeekBar;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.seekbar.COUIIntentSeekBar;
import com.coui.appcompat.seekbar.TextDrawable;
import com.coui.appcompat.seekbar.animation.IAnimationHandler;
import com.coui.appcompat.seekbar.animation.StandardAnimationHandler;
import com.coui.appcompat.seekbar.effect.DeformationEffectRenderer;
import com.coui.appcompat.seekbar.effect.DrawPhase;
import com.coui.appcompat.seekbar.effect.EffectChainManager;
import com.coui.appcompat.seekbar.effect.IEffectRenderer;
import com.coui.appcompat.seekbar.handler.HorizontalOrientationHandler;
import com.coui.appcompat.seekbar.handler.IOrientationHandler;
import com.coui.appcompat.seekbar.listener.OnDeformedListener;
import com.coui.appcompat.seekbar.renderer.IProgressRenderer;
import com.coui.appcompat.seekbar.renderer.IThumbRenderer;
import com.coui.appcompat.seekbar.renderer.StandardProgressRenderer;
import com.coui.appcompat.seekbar.renderer.StandardThumbRenderer;
import com.coui.appcompat.statelistutil.COUIStateListUtil;
import com.coui.appcompat.view.DescendantOffsetUtil;
import com.oplus.graphics.OplusCanvas;
import com.oplus.graphics.OplusPathAdapter;
import com.support.seekbar.R$styleable;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class COUISeekBarCore extends AbsSeekBar implements ICOUISeekBar {
    public static final Companion Companion = new Companion();
    private IAnimationHandler mAnimationHandler;
    private Path mBackgroundPath;
    private RectF mBackgroundRect;
    private SmoothRoundCornerHelper mBackgroundSmoothRoundCornerHelper;
    private Locale mCachedLocale;
    private DeformationEffectRenderer mDeformationRenderer;
    private EffectChainManager mEffectManager;
    private COUISpringAnimation mHeightSpringAnim;
    public int mIncrement;
    public int mInternalProgress;
    public float mInvalidatePixelThreshold;
    public int mLastDrawnProgressForThrottle;
    public float mLastX;
    public float mMaxBackgroundHeight;
    public float mMoveDamping;
    private OnBackgroundHeightChangedListener mOnBackgroundHeightChangedListener;
    private OnDeformedListener mOnDeformedListener;
    private OnSeekBarChangeListener mOnSeekBarChangeListener;
    private OplusCanvas mOplusCanvas;
    private Canvas mOplusCanvasRef;
    private IOrientationHandler mOrientationHandler;
    private Paint mPaint;
    public boolean mPendingRelease;
    private NumberFormat mPercentFormat;
    public float mPixPerProgress;
    private Path mProgressPath;
    private IProgressRenderer mProgressRenderer;
    private SmoothRoundCornerHelper mProgressSmoothRoundCornerHelper;
    public int mRefreshStyle;
    private String mSeekBarRoleDescription;
    public boolean mStartDragging;
    private final Runnable mStartReleaseRunnable;
    private SeekBarState mState;
    public boolean mSuppressInvalidateForThrottle;
    private final RectF mTempRect;
    private TextDrawable mTextDrawable;
    private IThumbRenderer mThumbRenderer;
    public float mTouchDownX;
    public int mTouchSlop;
    private Integer pendingInteractionMinAttr;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OnBackgroundHeightChangedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnSeekBarChangeListener {
        void onProgressChanged(COUISeekBarCore cOUISeekBarCore, int i, boolean z);

        void onStartTrackingTouch(COUISeekBarCore cOUISeekBarCore);

        void onStopTrackingTouch(COUISeekBarCore cOUISeekBarCore);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class SavedState extends View.BaseSavedState {
        public int mSaveInteractionMin;
        public int mSaveProgress;
        public static final Companion Companion = new Companion();
        public static final Parcelable.Creator<SavedState> CREATOR = new COUISeekBarCore$SavedState$Companion$CREATOR$1();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public final int getMSaveInteractionMin() {
            return this.mSaveInteractionMin;
        }

        public final int getMSaveProgress() {
            return this.mSaveProgress;
        }

        public final void setMSaveInteractionMin(int i) {
            this.mSaveInteractionMin = i;
        }

        public final void setMSaveProgress(int i) {
            this.mSaveProgress = i;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mSaveProgress);
            parcel.writeInt(this.mSaveInteractionMin);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SmoothRoundCornerHelper {
        private OplusPathAdapter pathAdapter;
        public final int smoothStyleType;

        public SmoothRoundCornerHelper(COUISeekBarCore cOUISeekBarCore, Path path) {
            int smoothStyleType = RoundCornerUtil.getSmoothStyleType();
            this.smoothStyleType = smoothStyleType;
            if (smoothStyleType == 1) {
                this.pathAdapter = new OplusPathAdapter(path, smoothStyleType);
            }
        }

        public final OplusPathAdapter getPathAdapter() {
            return this.pathAdapter;
        }

        public final int getSmoothStyleType() {
            return this.smoothStyleType;
        }
    }

    public static void $r8$lambda$8LjSdPAFCVLEUf08axjYySxQ56o(COUISeekBarCore cOUISeekBarCore, boolean z) {
        if (z || !cOUISeekBarCore.mPendingRelease) {
            return;
        }
        cOUISeekBarCore.mPendingRelease = false;
        cOUISeekBarCore.post(cOUISeekBarCore.mStartReleaseRunnable);
    }

    public static void $r8$lambda$tH3Vsl8tFLIDsXLz_FnrOPZ01fU(COUISeekBarCore cOUISeekBarCore, float f) {
        cOUISeekBarCore.onHeightSpringUpdate(RangesKt___RangesKt.coerceIn(f / 100.0f, 0.0f, 1.0f));
        if (!cOUISeekBarCore.mPendingRelease || cOUISeekBarCore.mState.getCurBackgroundHeight() - cOUISeekBarCore.mState.getBackgroundHeight() < cOUISeekBarCore.getMinEnlargeHeight()) {
            return;
        }
        cOUISeekBarCore.mPendingRelease = false;
        cOUISeekBarCore.post(cOUISeekBarCore.mStartReleaseRunnable);
    }

    public COUISeekBarCore(Context context, AttributeSet attributeSet, int i, int i2) throws Throwable {
        super(context, attributeSet, i, i2);
        this.mState = new SeekBarState();
        this.mPaint = new Paint(1);
        this.mBackgroundRect = new RectF();
        this.mTempRect = new RectF();
        this.mBackgroundPath = new Path();
        this.mProgressPath = new Path();
        this.mIncrement = 1;
        if (this.mState == null) {
            this.mState = new SeekBarState();
        }
        this.mState.setMin(super.getMin());
        this.mState.setMax(super.getMax());
        this.mState.setProgress(super.getProgress());
        this.mPaint = new Paint(1);
        this.mBackgroundSmoothRoundCornerHelper = new SmoothRoundCornerHelper(this, this.mBackgroundPath);
        this.mProgressSmoothRoundCornerHelper = new SmoothRoundCornerHelper(this, this.mProgressPath);
        this.mOrientationHandler = createOrientationHandler();
        this.mProgressRenderer = createProgressRenderer();
        this.mThumbRenderer = createThumbRenderer();
        this.mAnimationHandler = createAnimationHandler();
        this.mEffectManager = new EffectChainManager();
        initState(context, attributeSet, i, i2);
        setClickable(true);
        setFocusable(true);
        this.mState.setView$coui_support_seekbar_release(this);
        this.mState.setOrientationHandler$coui_support_seekbar_release(this.mOrientationHandler);
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.mMaxBackgroundHeight = this.mState.getBackgroundEnlargeScale() * this.mState.getBackgroundHeight();
        initEnlargeAnim();
        this.mTextDrawable = new TextDrawable(context);
        this.mSeekBarRoleDescription = context.getString(R.string.coui_seek_bar_role_description);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: com.coui.appcompat.seekbar.core.COUISeekBarCore$initAccessibility$1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
                COUISeekBarCore cOUISeekBarCore = this.this$0;
                accessibilityNodeInfoCompat.setRangeInfo(new AccessibilityNodeInfoCompat.RangeInfoCompat(AccessibilityNodeInfo.RangeInfo.obtain(1, cOUISeekBarCore.getMin(), cOUISeekBarCore.getMax(), cOUISeekBarCore.getProgress())));
                accessibilityNodeInfoCompat.setRoleDescription(cOUISeekBarCore.mSeekBarRoleDescription);
                accessibilityNodeInfoCompat.setStateDescription(COUISeekBarCore.access$formatStateDescription(cOUISeekBarCore, cOUISeekBarCore.getProgress()));
                if (cOUISeekBarCore.isEnabled()) {
                    int progress = cOUISeekBarCore.getProgress();
                    if (progress > cOUISeekBarCore.getMin()) {
                        accessibilityNodeInfoCompat.addAction(8192);
                    }
                    if (progress < cOUISeekBarCore.getMax()) {
                        accessibilityNodeInfoCompat.addAction(4096);
                    }
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public boolean performAccessibilityAction(View view, int i3, Bundle bundle) {
                COUISeekBarCore cOUISeekBarCore = this.this$0;
                if (!cOUISeekBarCore.isEnabled()) {
                    return false;
                }
                if (i3 == 4096) {
                    cOUISeekBarCore.setProgress(cOUISeekBarCore.getProgress() + (cOUISeekBarCore.getMIncrement() > 0 ? cOUISeekBarCore.getMIncrement() : 1), false, true);
                    cOUISeekBarCore.announceForAccessibility(COUISeekBarCore.access$formatStateDescription(cOUISeekBarCore, cOUISeekBarCore.getProgress()));
                    return true;
                }
                if (i3 != 8192) {
                    return super.performAccessibilityAction(view, i3, bundle);
                }
                cOUISeekBarCore.setProgress(cOUISeekBarCore.getProgress() - (cOUISeekBarCore.getMIncrement() > 0 ? cOUISeekBarCore.getMIncrement() : 1), false, true);
                cOUISeekBarCore.announceForAccessibility(COUISeekBarCore.access$formatStateDescription(cOUISeekBarCore, cOUISeekBarCore.getProgress()));
                return true;
            }
        });
        setForceDarkAllowed(false);
        COUISeekBarCore$$ExternalSyntheticLambda2 cOUISeekBarCore$$ExternalSyntheticLambda2 = new COUISeekBarCore$$ExternalSyntheticLambda2();
        cOUISeekBarCore$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mStartReleaseRunnable = cOUISeekBarCore$$ExternalSyntheticLambda2;
        this.mLastDrawnProgressForThrottle = Integer.MIN_VALUE;
    }

    public static final String access$formatStateDescription(COUISeekBarCore cOUISeekBarCore, int i) {
        String str;
        Locale locale = cOUISeekBarCore.getResources().getConfiguration().getLocales().get(0);
        if (locale != null && !locale.equals(cOUISeekBarCore.mCachedLocale)) {
            cOUISeekBarCore.mCachedLocale = locale;
            cOUISeekBarCore.mPercentFormat = NumberFormat.getPercentInstance(locale);
        }
        NumberFormat numberFormat = cOUISeekBarCore.mPercentFormat;
        if (numberFormat != null) {
            float max = cOUISeekBarCore.getMax();
            float min = cOUISeekBarCore.getMin();
            float f = max - min;
            str = numberFormat.format(Float.valueOf(f > 0.0f ? RangesKt___RangesKt.coerceIn((i - min) / f, 0.0f, 1.0f) : 0.0f));
        } else {
            str = null;
        }
        return str == null ? String.valueOf(i) : str;
    }

    public void addEffect(IEffectRenderer iEffectRenderer) {
        EffectChainManager effectChainManager = this.mEffectManager;
        if (effectChainManager == null || iEffectRenderer == null) {
            return;
        }
        if (effectChainManager != null) {
            effectChainManager.addEffect(iEffectRenderer);
        }
        invalidate();
    }

    public final float calculateProgressPosition() {
        IOrientationHandler iOrientationHandler = this.mOrientationHandler;
        if (iOrientationHandler == null) {
            return 0.0f;
        }
        float seekBarLength = ((HorizontalOrientationHandler) iOrientationHandler).getSeekBarLength(this);
        float progress = (this.mState.getMax() - this.mState.getMin() > 0 ? (this.mState.getProgress() - this.mState.getMin()) / (this.mState.getMax() - this.mState.getMin()) : 0.0f) * seekBarLength;
        return this.mState.isRtl ? seekBarLength - progress : progress;
    }

    public final void calculateTouchDeformationValue() {
        DeformationEffectRenderer deformationEffectRenderer = this.mDeformationRenderer;
        if (deformationEffectRenderer != null) {
            deformationEffectRenderer.calculateTouchDeformationValue();
        }
    }

    public void cancelFlexibleFollowHandAnim() {
    }

    public IAnimationHandler createAnimationHandler() {
        return new StandardAnimationHandler(this);
    }

    public IOrientationHandler createOrientationHandler() {
        return new HorizontalOrientationHandler();
    }

    public IProgressRenderer createProgressRenderer() {
        return new StandardProgressRenderer();
    }

    public IThumbRenderer createThumbRenderer() {
        return new StandardThumbRenderer();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        drawOverlayEffects(canvas);
    }

    public void drawActiveTrack(Canvas canvas) {
        IThumbRenderer iThumbRenderer;
        IOrientationHandler iOrientationHandler;
        IProgressRenderer iProgressRenderer;
        if (this.mState.getShowProgress() && (iProgressRenderer = this.mProgressRenderer) != null && iProgressRenderer != null) {
            iProgressRenderer.drawProgress(canvas, this.mState);
        }
        if (this.mState.getShowThumb() && this.mOrientationHandler != null && ((!this.mState.getShowProgress() || this.mState.getProgress() <= this.mState.getMin()) && (iOrientationHandler = this.mOrientationHandler) != null)) {
            ((HorizontalOrientationHandler) iOrientationHandler).calculateProgressRect(this.mTempRect, this.mState);
        }
        if (!this.mState.getShowThumb() || (iThumbRenderer = this.mThumbRenderer) == null || iThumbRenderer == null) {
            return;
        }
        iThumbRenderer.drawThumb(canvas, this.mState);
    }

    public void drawBackground(Canvas canvas) {
        if (this.mOrientationHandler == null) {
            return;
        }
        float curBackgroundHeight = this.mState.getCurBackgroundHeight();
        float curBackgroundRadius = this.mState.getCurBackgroundRadius();
        boolean z = (curBackgroundHeight == this.mState.getBackgroundHeight() || curBackgroundHeight == this.mMaxBackgroundHeight) ? false : true;
        if (z) {
            float fRound = Math.round(curBackgroundHeight);
            this.mState.setCurBackgroundHeight(fRound);
            this.mState.setCurBackgroundRadius(fRound / 2.0f);
        }
        IOrientationHandler iOrientationHandler = this.mOrientationHandler;
        if (iOrientationHandler != null) {
            ((HorizontalOrientationHandler) iOrientationHandler).calculateBackgroundRect(this.mBackgroundRect, this, this.mState);
        }
        drawInactiveTrack(canvas);
        if (z) {
            this.mState.setCurBackgroundHeight(curBackgroundHeight);
            this.mState.setCurBackgroundRadius(curBackgroundRadius);
        }
    }

    public void drawEffects(Canvas canvas) {
        if (this.mEffectManager != null) {
            float fCalculateProgressPosition = calculateProgressPosition();
            EffectChainManager effectChainManager = this.mEffectManager;
            if (effectChainManager != null) {
                effectChainManager.drawEffects(canvas, this.mState, fCalculateProgressPosition);
            }
        }
    }

    public void drawInactiveTrack(Canvas canvas) {
        SmoothRoundCornerHelper smoothRoundCornerHelper = this.mBackgroundSmoothRoundCornerHelper;
        if (smoothRoundCornerHelper == null) {
            return;
        }
        float backgroundRadiusForDraw = getBackgroundRadiusForDraw();
        int smoothStyleType = smoothRoundCornerHelper.getSmoothStyleType();
        if (smoothStyleType != 0) {
            if (smoothStyleType != 1) {
                this.mPaint.setColor(this.mState.getBackgroundColor());
                canvas.drawRoundRect(this.mBackgroundRect, backgroundRadiusForDraw, backgroundRadiusForDraw, this.mPaint);
                return;
            }
            this.mBackgroundPath.reset();
            canvas.save();
            OplusPathAdapter pathAdapter = smoothRoundCornerHelper.getPathAdapter();
            if (pathAdapter != null) {
                pathAdapter.addSmoothRoundRect(this.mBackgroundRect, backgroundRadiusForDraw, backgroundRadiusForDraw, Path.Direction.CCW);
            }
            canvas.clipPath(this.mBackgroundPath);
            canvas.drawColor(this.mState.getBackgroundColor());
            canvas.restore();
            return;
        }
        this.mPaint.setColor(this.mState.getBackgroundColor());
        if (this.mState.getBackgroundRoundCornerWeight() == 0.0f) {
            canvas.drawRoundRect(this.mBackgroundRect, backgroundRadiusForDraw, backgroundRadiusForDraw, this.mPaint);
            return;
        }
        if (canvas != this.mOplusCanvasRef || this.mOplusCanvas == null) {
            this.mOplusCanvas = new OplusCanvas(canvas);
            this.mOplusCanvasRef = canvas;
        }
        OplusCanvas oplusCanvas = this.mOplusCanvas;
        oplusCanvas.getClass();
        RectF rectF = this.mBackgroundRect;
        oplusCanvas.drawSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, backgroundRadiusForDraw, backgroundRadiusForDraw, this.mPaint, this.mState.getBackgroundRoundCornerWeight());
    }

    public void drawOverlayEffects(Canvas canvas) {
        if (this.mEffectManager != null) {
            float fCalculateProgressPosition = calculateProgressPosition();
            EffectChainManager effectChainManager = this.mEffectManager;
            if (effectChainManager != null) {
                effectChainManager.drawEffects(canvas, this.mState, fCalculateProgressPosition, DrawPhase.OVERLAY);
            }
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        updateColors$1();
    }

    public final int effectiveLowerBound() {
        return this.mState.getInteractionMin();
    }

    public void ensureLabelsAdded(String str) {
        TextDrawable textDrawable = this.mTextDrawable;
        if (textDrawable == null) {
            return;
        }
        textDrawable.setText(str);
        if (isLayoutRtl()) {
            int start = getStart();
            textDrawable.setBounds(start, 0 - textDrawable.getIntrinsicHeight(), textDrawable.getIntrinsicWidth() + start, 0);
        } else {
            int width = getWidth() - getEnd();
            textDrawable.setBounds(width, 0 - textDrawable.getIntrinsicHeight(), width - textDrawable.getIntrinsicWidth(), 0);
        }
        Rect rect = new Rect(textDrawable.getBounds());
        View rootView = getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(android.R.id.content);
        if (viewGroup == null) {
            viewGroup = (rootView == this || !(rootView instanceof ViewGroup)) ? null : (ViewGroup) rootView;
        }
        if (viewGroup == null) {
            return;
        }
        ThreadLocal threadLocal = DescendantOffsetUtil.MATRIX;
        Matrix matrix = (Matrix) threadLocal.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal.set(matrix);
        } else {
            matrix.reset();
        }
        DescendantOffsetUtil.offsetDescendantMatrix(viewGroup, this, matrix);
        ThreadLocal threadLocal2 = DescendantOffsetUtil.RECT_F;
        RectF rectF = (RectF) threadLocal2.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal2.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
        textDrawable.setBounds(rect);
        View rootView2 = getRootView();
        ViewGroup viewGroup2 = (ViewGroup) rootView2.findViewById(android.R.id.content);
        if (viewGroup2 == null) {
            viewGroup2 = (rootView2 == this || !(rootView2 instanceof ViewGroup)) ? null : (ViewGroup) rootView2;
        }
        ViewOverlay overlay = viewGroup2 != null ? viewGroup2.getOverlay() : null;
        if (overlay != null) {
            overlay.add(textDrawable);
        }
    }

    public final void ensureThumbPositionForEffects() {
        IOrientationHandler iOrientationHandler = this.mOrientationHandler;
        if (iOrientationHandler == null || iOrientationHandler == null) {
            return;
        }
        ((HorizontalOrientationHandler) iOrientationHandler).calculateProgressRect(this.mTempRect, this.mState);
    }

    public final float getBackgroundDrawRadius() {
        return getBackgroundRadiusForDraw();
    }

    public float getBackgroundHorizontalInset(SeekBarState seekBarState) {
        return seekBarState.getCurBackgroundHeight() / 2.0f;
    }

    public float getBackgroundRadiusForDraw() {
        return this.mState.getCurBackgroundHeight() / 2.0f;
    }

    public final RectF getBackgroundRect() {
        return this.mBackgroundRect;
    }

    public int getColor(View view, ColorStateList colorStateList, int i) {
        return colorStateList == null ? i : colorStateList.getColorForState(view.getDrawableState(), i);
    }

    public float getDefaultBackgroundEnlargeScale() {
        return 1.4f;
    }

    public <T extends IEffectRenderer> T getEffect(Class<T> cls) {
        EffectChainManager effectChainManager = this.mEffectManager;
        if (effectChainManager != null) {
            return (T) effectChainManager.getEffect(cls);
        }
        return null;
    }

    public int getEnd() {
        return getPaddingEnd();
    }

    public final float getEnlargeFraction() {
        float backgroundHeight = this.mMaxBackgroundHeight - this.mState.getBackgroundHeight();
        if (backgroundHeight <= 0.0f) {
            return 0.0f;
        }
        return RangesKt___RangesKt.coerceIn((this.mState.getCurBackgroundHeight() - this.mState.getBackgroundHeight()) / backgroundHeight, 0.0f, 1.0f);
    }

    public int getIncrement() {
        return this.mIncrement;
    }

    public int getInteractionMin() {
        return this.mState.getInteractionMin();
    }

    public final float getInvalidatePixelThreshold() {
        return this.mInvalidatePixelThreshold;
    }

    public int getLabelHeight() {
        TextDrawable textDrawable = this.mTextDrawable;
        if (textDrawable != null) {
            return textDrawable.getIntrinsicHeight();
        }
        return 0;
    }

    public final IAnimationHandler getMAnimationHandler() {
        return this.mAnimationHandler;
    }

    public final RectF getMBackgroundRect() {
        return this.mBackgroundRect;
    }

    public final DeformationEffectRenderer getMDeformationRenderer() {
        return this.mDeformationRenderer;
    }

    public final COUISpringAnimation getMHeightSpringAnim() {
        return this.mHeightSpringAnim;
    }

    public final int getMIncrement() {
        return this.mIncrement;
    }

    public final int getMInternalProgress() {
        return this.mInternalProgress;
    }

    public final float getMLastX() {
        return this.mLastX;
    }

    public final float getMMaxBackgroundHeight() {
        return this.mMaxBackgroundHeight;
    }

    public final OnSeekBarChangeListener getMOnSeekBarChangeListener() {
        return this.mOnSeekBarChangeListener;
    }

    public final IOrientationHandler getMOrientationHandler() {
        return this.mOrientationHandler;
    }

    public final Paint getMPaint() {
        return this.mPaint;
    }

    public final boolean getMPendingRelease() {
        return this.mPendingRelease;
    }

    public final float getMPixPerProgress() {
        return this.mPixPerProgress;
    }

    public final Path getMProgressPath() {
        return this.mProgressPath;
    }

    public final IProgressRenderer getMProgressRenderer() {
        return this.mProgressRenderer;
    }

    public final SmoothRoundCornerHelper getMProgressSmoothRoundCornerHelper() {
        return this.mProgressSmoothRoundCornerHelper;
    }

    public final boolean getMStartDragging() {
        return this.mStartDragging;
    }

    public final SeekBarState getMState() {
        return this.mState;
    }

    public final RectF getMTempRect() {
        return this.mTempRect;
    }

    public final IThumbRenderer getMThumbRenderer() {
        return this.mThumbRenderer;
    }

    public final float getMTouchDownX() {
        return this.mTouchDownX;
    }

    public final int getMTouchSlop() {
        return this.mTouchSlop;
    }

    @Override // android.widget.ProgressBar, com.coui.appcompat.seekbar.core.ICOUISeekBar
    public int getMax() {
        return super.getMax();
    }

    @Override // android.widget.ProgressBar, com.coui.appcompat.seekbar.core.ICOUISeekBar
    public int getMin() {
        return super.getMin();
    }

    public float getMinEnlargeHeight() {
        return 0.0f;
    }

    public float getMoveDamping() {
        return this.mMoveDamping;
    }

    public int getMoveType() {
        return this.mState.getMoveType();
    }

    @Override // android.widget.ProgressBar, com.coui.appcompat.seekbar.core.ICOUISeekBar
    public int getProgress() {
        return super.getProgress();
    }

    public final int getProgressLimit(int i) {
        int max = this.mState.getMax() - this.mState.getMin();
        return RangesKt___RangesKt.coerceIn(i, this.mState.getMin() - max, this.mState.getMax() + max);
    }

    public float getProgressRectHeight(SeekBarState seekBarState) {
        return seekBarState.getCurProgressHeight();
    }

    public final float getProgressStart() {
        IOrientationHandler iOrientationHandler = this.mOrientationHandler;
        if (iOrientationHandler != null) {
            return ((HorizontalOrientationHandler) iOrientationHandler).getProgressStart(this);
        }
        return this.mState.getPaddingHorizontal() + getStart();
    }

    public final int getRealProgress(int i) {
        return RangesKt___RangesKt.coerceIn(i, this.mState.getInteractionMin(), this.mState.getMax());
    }

    public int getRefreshStyle() {
        return this.mRefreshStyle;
    }

    public int getSeekBarCenterX() {
        return getPaddingLeft() + (((getWidth() - getPaddingLeft()) - getPaddingRight()) >> 1);
    }

    public int getSeekBarCenterY() {
        return getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) >> 1);
    }

    public int getSeekBarHeight() {
        return 0;
    }

    public final float getSeekBarLength() {
        IOrientationHandler iOrientationHandler = this.mOrientationHandler;
        return iOrientationHandler != null ? ((HorizontalOrientationHandler) iOrientationHandler).getSeekBarLength(this) : getSeekBarWidth();
    }

    public int getSeekBarWidth() {
        return (int) (((getWidth() - getStart()) - getEnd()) - (this.mState.getPaddingHorizontal() * 2.0f));
    }

    public int getStart() {
        return getPaddingStart();
    }

    public SeekBarState getState() {
        return this.mState;
    }

    public float getTouchPrimaryCoordinate(MotionEvent motionEvent) {
        return motionEvent.getX();
    }

    public void handleMotionEventDown(MotionEvent motionEvent) {
    }

    public void handleMotionEventUp(MotionEvent motionEvent) {
        stopTrackingTouch(true, true);
    }

    public void handleMoveByMode(MotionEvent motionEvent) {
        int moveType = this.mState.getMoveType();
        if (moveType != 0) {
            if (moveType == 1) {
                trackTouchEventByFinger(motionEvent);
                return;
            } else if (moveType != 2) {
                trackTouchEvent(motionEvent);
                return;
            }
        }
        trackTouchEvent(motionEvent);
    }

    public final void initEnlargeAnim() {
        if (this.mHeightSpringAnim != null) {
            return;
        }
        FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
        COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(ChildHelper$$ExternalSyntheticOutline0.m(0.0f, 0.5f));
        this.mHeightSpringAnim = spring;
        if (spring != null) {
            COUISeekBarCore$$ExternalSyntheticLambda0 cOUISeekBarCore$$ExternalSyntheticLambda0 = new COUISeekBarCore$$ExternalSyntheticLambda0();
            cOUISeekBarCore$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            spring.addUpdateListener(cOUISeekBarCore$$ExternalSyntheticLambda0);
        }
        COUISpringAnimation cOUISpringAnimation = this.mHeightSpringAnim;
        if (cOUISpringAnimation != null) {
            COUISeekBarCore$$ExternalSyntheticLambda1 cOUISeekBarCore$$ExternalSyntheticLambda1 = new COUISeekBarCore$$ExternalSyntheticLambda1();
            cOUISeekBarCore$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addEndListener(cOUISeekBarCore$$ExternalSyntheticLambda1);
        }
    }

    public void initState(Context context, AttributeSet attributeSet, int i, int i2) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        TypedArray typedArray = null;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISeekBar, i, i2);
            } catch (Exception e) {
                throw e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.mState.setBackgroundColorStateList$coui_support_seekbar_release(typedArrayObtainStyledAttributes.getColorStateList(2));
            this.mState.setProgressColorStateList$coui_support_seekbar_release(typedArrayObtainStyledAttributes.getColorStateList(14));
            if (this.mState.getProgressColorStateList() == null) {
                this.mState.setProgressColorStateList$coui_support_seekbar_release(COUIStateListUtil.createColorStateList(COUIContextUtil.getAttrColor(R.attr.couiColorContainerTheme, 0, context), COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorDisable)));
            }
            this.mState.setThumbColorStateList$coui_support_seekbar_release(typedArrayObtainStyledAttributes.getColorStateList(32));
            SeekBarState seekBarState = this.mState;
            seekBarState.setBackgroundColor(getColor(this, seekBarState.getBackgroundColorStateList(), context.getColor(R.color.coui_seekbar_background_selector)));
            int color = context.getColor(R.color.coui_seekbar_progress_selector);
            SeekBarState seekBarState2 = this.mState;
            seekBarState2.setProgressColor(getColor(this, seekBarState2.getProgressColorStateList(), color));
            SeekBarState seekBarState3 = this.mState;
            seekBarState3.setThumbColor(getColor(this, seekBarState3.getThumbColorStateList(), context.getColor(R.color.coui_seekbar_thumb_selector)));
            this.mState.setThumbShadowColor(typedArrayObtainStyledAttributes.getColor(34, context.getColor(R.color.coui_seekbar_thumb_shadow_color)));
            this.mState.setProgressRadius(typedArrayObtainStyledAttributes.getDimension(19, context.getResources().getDimension(R.dimen.coui_seekbar_progress_radius)));
            this.mState.setThumbRadius(context.getResources().getDimension(R.dimen.coui_seekbar_thumb_radius));
            this.mState.setThumbMaxRadius(context.getResources().getDimension(R.dimen.coui_seekbar_thumb_max_radius));
            this.mState.setBackgroundRadius(typedArrayObtainStyledAttributes.getDimension(5, context.getResources().getDimension(R.dimen.coui_seekbar_background_radius)));
            this.mState.setProgressHeight(typedArrayObtainStyledAttributes.getDimension(17, context.getResources().getDimension(R.dimen.coui_seekbar_progress_height)));
            this.mState.setBackgroundHeight(typedArrayObtainStyledAttributes.getDimension(3, context.getResources().getDimension(R.dimen.coui_seekbar_background_height)));
            this.mState.setShowProgress(typedArrayObtainStyledAttributes.getBoolean(25, true));
            this.mState.setShowThumb(typedArrayObtainStyledAttributes.getBoolean(27, true));
            this.mState.setBackgroundEnlargeScale(typedArrayObtainStyledAttributes.getFloat(1, getDefaultBackgroundEnlargeScale()));
            this.mState.setSupportDeformation(typedArrayObtainStyledAttributes.getBoolean(7, true));
            this.pendingInteractionMinAttr = typedArrayObtainStyledAttributes.hasValue(10) ? Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(10, 0)) : null;
            this.mState.setBackgroundRoundCornerWeight(typedArrayObtainStyledAttributes.getFloat(6, 0.0f));
            this.mState.setProgressRoundCornerWeight(typedArrayObtainStyledAttributes.getFloat(20, 0.0f));
            this.mState.setThumbShadowRadiusSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(35, 0));
            this.mState.setThumbShadowOffsetY(context.getResources().getDimension(R.dimen.coui_seekbar_shadow_offset_y));
            typedArrayObtainStyledAttributes.recycle();
            SeekBarState seekBarState4 = this.mState;
            seekBarState4.setCurProgressRadius(seekBarState4.getProgressRadius());
            SeekBarState seekBarState5 = this.mState;
            seekBarState5.setCurProgressHeight(seekBarState5.getProgressHeight());
            SeekBarState seekBarState6 = this.mState;
            seekBarState6.setCurThumbRadius(seekBarState6.getThumbRadius());
            SeekBarState seekBarState7 = this.mState;
            seekBarState7.setCurBackgroundRadius(seekBarState7.getBackgroundRadius());
            SeekBarState seekBarState8 = this.mState;
            seekBarState8.setCurBackgroundHeight(seekBarState8.getBackgroundHeight());
            SeekBarState seekBarState9 = this.mState;
            seekBarState9.setThumbOutRadius(seekBarState9.getProgressHeight() / 2.0f);
            this.mState.setPaddingHorizontal((this.mState.getBackgroundEnlargeScale() * this.mState.getBackgroundHeight()) / 2.0f);
            this.mState.setMax(getMax());
            this.mState.setMin(getMin());
            this.mState.setProgress(getProgress());
            SeekBarState seekBarState10 = this.mState;
            seekBarState10.setOldProgress(seekBarState10.getProgress());
            Integer num = this.pendingInteractionMinAttr;
            if (num != null) {
                setInteractionMin(num.intValue());
                this.pendingInteractionMinAttr = null;
            }
            updateColors$1();
            IProgressRenderer iProgressRenderer = this.mProgressRenderer;
            if (iProgressRenderer != null) {
                iProgressRenderer.setProgressColor(this.mState.getProgressColor());
            }
            IThumbRenderer iThumbRenderer = this.mThumbRenderer;
            if (iThumbRenderer != null) {
                iThumbRenderer.setThumbColor(this.mState.getThumbColor());
            }
        } catch (Exception e2) {
        } catch (Throwable th2) {
            th = th2;
            typedArray = typedArrayObtainStyledAttributes;
            if (typedArray != null) {
                typedArray.recycle();
            }
            throw th;
        }
    }

    public final float interactionFloorScale() {
        int max = this.mState.getMax() - this.mState.getMin();
        if (max <= 0 || this.mState.getInteractionMin() <= this.mState.getMin()) {
            return 0.0f;
        }
        return (this.mState.getInteractionMin() - this.mState.getMin()) / max;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.mSuppressInvalidateForThrottle) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.ProgressBar, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (this.mSuppressInvalidateForThrottle) {
            return;
        }
        super.invalidateDrawable(drawable);
    }

    public final boolean isLayoutRtl() {
        return getLayoutDirection() == 1;
    }

    public final void notifyDeformedListener() {
        if (this.mDeformationRenderer != null) {
            this.mState.getProgress();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mState.setView$coui_support_seekbar_release(this);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        COUISpringAnimation cOUISpringAnimation = this.mHeightSpringAnim;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        this.mPendingRelease = false;
        removeCallbacks(this.mStartReleaseRunnable);
        IAnimationHandler iAnimationHandler = this.mAnimationHandler;
        if (iAnimationHandler != null) {
            ((StandardAnimationHandler) iAnimationHandler).stopAllAnimations();
        }
        this.mState.setView$coui_support_seekbar_release(null);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        updateState();
        drawBackground(canvas);
        drawActiveTrack(canvas);
        drawEffects(canvas);
    }

    public void onHeightSpringUpdate(float f) {
        SeekBarState seekBarState = this.mState;
        seekBarState.setCurBackgroundHeight(((this.mMaxBackgroundHeight - this.mState.getBackgroundHeight()) * f) + seekBarState.getBackgroundHeight());
        SeekBarState seekBarState2 = this.mState;
        seekBarState2.setCurBackgroundRadius(seekBarState2.getCurBackgroundHeight() / 2.0f);
        invalidate();
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            updateLayoutState();
        }
        refreshPixPerProgress();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int backgroundEnlargeScale = (int) ((this.mState.getBackgroundEnlargeScale() * this.mState.getBackgroundHeight()) + getPaddingTop() + getPaddingBottom());
        if (1073741824 != mode || size < backgroundEnlargeScale) {
            size = backgroundEnlargeScale;
        }
        setMeasuredDimension(size2, size);
    }

    public void onProgressAnimationEnd(int i, boolean z) {
        this.mState.setProgress(i);
        SeekBarState seekBarState = this.mState;
        seekBarState.setOldProgress(seekBarState.getProgress());
        float min = this.mState.getMax() - this.mState.getMin() > 0 ? (i - this.mState.getMin()) / (this.mState.getMax() - this.mState.getMin()) : 0.0f;
        this.mState.setScale(min);
        this.mState.setDrawProgressScale(min);
        super.setProgress(i);
        OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onProgressChanged(this, i, z);
        }
        stopTrackingTouch(z, false);
        invalidate();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setInteractionMin(savedState.getMSaveInteractionMin());
        setProgress(savedState.getMSaveProgress());
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        SeekBarState seekBarState = this.mState;
        if (seekBarState != null) {
            seekBarState.setRtl(getLayoutDirection() == 1);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.setMSaveProgress(this.mState.getProgress());
        savedState.setMSaveInteractionMin(this.mState.getInteractionMin());
        return savedState;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        updateLayoutState();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0026, code lost:
    
        if (r0 != 3) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
    
        if (java.lang.Math.abs(r10.getX() - r9.mLastX) < 20.0f) goto L32;
     */
    @Override // android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.seekbar.core.COUISeekBarCore.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void performFeedback() {
    }

    public final float primaryToHorizontalAbsoluteScale(float f, float f2) {
        return this.mState.isRtl ? (((getWidth() - f) - getEnd()) - this.mState.getPaddingHorizontal()) / f2 : (f - getProgressStart()) / f2;
    }

    public void refreshPixPerProgress() {
        float seekBarLength = getSeekBarLength();
        if (seekBarLength <= 0.0f || this.mState.getMax() - this.mState.getMin() <= 0) {
            this.mPixPerProgress = 0.0f;
            return;
        }
        this.mPixPerProgress = seekBarLength / (this.mState.getMax() - this.mState.getMin());
        SeekBarState seekBarState = this.mState;
        float fProgressToScale = seekBarState.progressToScale(seekBarState.getProgress());
        if (Math.abs(this.mState.getScale() - fProgressToScale) > 0.001f) {
            this.mState.setScale(fProgressToScale);
            this.mState.setDrawProgressScale(fProgressToScale);
        }
    }

    public final void releaseAnim() {
        COUISpringAnimation cOUISpringAnimation = this.mHeightSpringAnim;
        float minEnlargeHeight = getMinEnlargeHeight();
        float curBackgroundHeight = this.mState.getCurBackgroundHeight() - this.mState.getBackgroundHeight();
        if (cOUISpringAnimation == null || !cOUISpringAnimation.mRunning || minEnlargeHeight <= 0.0f) {
            startReleaseSpring();
        } else if (curBackgroundHeight >= minEnlargeHeight) {
            startReleaseSpring();
        } else {
            this.mPendingRelease = true;
        }
    }

    public void removeEffect(IEffectRenderer iEffectRenderer) {
        EffectChainManager effectChainManager = this.mEffectManager;
        if (effectChainManager != null) {
            if (effectChainManager != null) {
                effectChainManager.removeEffect(iEffectRenderer);
            }
            invalidate();
        }
    }

    public void resetDeformationValue() {
    }

    public final void runWithInvalidateSuppressed(boolean z, Function0 function0) {
        if (!z) {
            function0.invoke();
            return;
        }
        this.mSuppressInvalidateForThrottle = true;
        try {
            function0.invoke();
        } finally {
            this.mSuppressInvalidateForThrottle = false;
        }
    }

    @Deprecated
    public void setBackgroundEnlargeScale(float f) {
    }

    @Deprecated
    public void setBackgroundHeight(float f) {
    }

    @Deprecated
    public void setBackgroundRadius(float f) {
    }

    public void setBackgroundRoundCornerWeight(float f) {
        this.mState.setBackgroundRoundCornerWeight(f);
        invalidate();
    }

    @Deprecated
    public void setCustomProgressAnimDuration(float f) {
    }

    @Deprecated
    public void setCustomProgressAnimInterpolator(Interpolator interpolator) {
    }

    public void setDeformedListener(OnDeformedListener onDeformedListener) {
        DeformationEffectRenderer deformationEffectRenderer = this.mDeformationRenderer;
        if (deformationEffectRenderer != null) {
            deformationEffectRenderer.setDeformedListener(onDeformedListener);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors$1();
    }

    public void setIncrement(int i) {
        this.mIncrement = Math.abs(i);
    }

    public void setInteractionMin(int i) {
        if (this.mState == null) {
            SeekBarState seekBarState = new SeekBarState();
            this.mState = seekBarState;
            seekBarState.setMin(super.getMin());
            this.mState.setMax(super.getMax());
            this.mState.setProgress(super.getProgress());
        }
        int iCoerceIn = RangesKt___RangesKt.coerceIn(i, this.mState.getMin(), this.mState.getMax());
        if (iCoerceIn != this.mState.getInteractionMin()) {
            this.mState.setInteractionMin(iCoerceIn);
            if (this.mState.getProgress() < iCoerceIn) {
                setProgress(iCoerceIn);
            }
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    @Deprecated
    public void setInterpolator(Interpolator interpolator) {
    }

    public final void setInvalidatePixelThreshold(float f) {
        this.mInvalidatePixelThreshold = f;
    }

    public final void setMAnimationHandler(IAnimationHandler iAnimationHandler) {
        this.mAnimationHandler = iAnimationHandler;
    }

    public final void setMBackgroundRect(RectF rectF) {
        this.mBackgroundRect = rectF;
    }

    public final void setMDeformationRenderer(DeformationEffectRenderer deformationEffectRenderer) {
        this.mDeformationRenderer = deformationEffectRenderer;
    }

    public final void setMHeightSpringAnim(COUISpringAnimation cOUISpringAnimation) {
        this.mHeightSpringAnim = cOUISpringAnimation;
    }

    public final void setMIncrement(int i) {
        this.mIncrement = i;
    }

    public final void setMInternalProgress(int i) {
        this.mInternalProgress = i;
    }

    public final void setMLastX(float f) {
        this.mLastX = f;
    }

    public final void setMMaxBackgroundHeight(float f) {
        this.mMaxBackgroundHeight = f;
    }

    public final void setMOnSeekBarChangeListener(OnSeekBarChangeListener onSeekBarChangeListener) {
        this.mOnSeekBarChangeListener = onSeekBarChangeListener;
    }

    public final void setMOrientationHandler(IOrientationHandler iOrientationHandler) {
        this.mOrientationHandler = iOrientationHandler;
    }

    public final void setMPaint(Paint paint) {
        this.mPaint = paint;
    }

    public final void setMPendingRelease(boolean z) {
        this.mPendingRelease = z;
    }

    public final void setMPixPerProgress(float f) {
        this.mPixPerProgress = f;
    }

    public final void setMProgressPath(Path path) {
        this.mProgressPath = path;
    }

    public final void setMProgressRenderer(IProgressRenderer iProgressRenderer) {
        this.mProgressRenderer = iProgressRenderer;
    }

    public final void setMProgressSmoothRoundCornerHelper(SmoothRoundCornerHelper smoothRoundCornerHelper) {
        this.mProgressSmoothRoundCornerHelper = smoothRoundCornerHelper;
    }

    public final void setMStartDragging(boolean z) {
        this.mStartDragging = z;
    }

    public final void setMState(SeekBarState seekBarState) {
        this.mState = seekBarState;
    }

    public final void setMThumbRenderer(IThumbRenderer iThumbRenderer) {
        this.mThumbRenderer = iThumbRenderer;
    }

    public final void setMTouchDownX(float f) {
        this.mTouchDownX = f;
    }

    public final void setMTouchSlop(int i) {
        this.mTouchSlop = i;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, com.coui.appcompat.seekbar.core.ICOUISeekBar
    public void setMax(int i) {
        if (this.mState == null) {
            SeekBarState seekBarState = new SeekBarState();
            this.mState = seekBarState;
            seekBarState.setMin(super.getMin());
            this.mState.setProgress(super.getProgress());
        }
        if (i < this.mState.getMin()) {
            i = this.mState.getMin();
        }
        if (i != this.mState.getMax()) {
            this.mState.setMax(i);
            super.setMax(i);
            if (this.mState.getInteractionMin() > i) {
                this.mState.setInteractionMin(i);
            }
            if (this.mState.getProgress() > i) {
                setProgress(i);
            }
            invalidate();
            refreshPixPerProgress();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, com.coui.appcompat.seekbar.core.ICOUISeekBar
    public void setMin(int i) {
        if (this.mState == null) {
            SeekBarState seekBarState = new SeekBarState();
            this.mState = seekBarState;
            seekBarState.setMax(super.getMax());
            this.mState.setProgress(super.getProgress());
        }
        if (i < 0) {
            i = 0;
        }
        if (i > this.mState.getMax()) {
            i = this.mState.getMax();
        }
        if (i != this.mState.getMin()) {
            this.mState.setMin(i);
            super.setMin(i);
            if (this.mState.getInteractionMin() < i) {
                this.mState.setInteractionMin(i);
            }
            if (this.mState.getProgress() < i) {
                setProgress(i);
            }
            invalidate();
            refreshPixPerProgress();
        }
    }

    public void setMoveDamping(float f) {
        this.mMoveDamping = f;
    }

    public void setMoveType(int i) {
        this.mState.setMoveType(i);
    }

    public void setOnBackgroundHeightChangedListener(OnBackgroundHeightChangedListener onBackgroundHeightChangedListener) {
    }

    public void setOnSeekBarChangeListener(OnSeekBarChangeListener onSeekBarChangeListener) {
        this.mOnSeekBarChangeListener = onSeekBarChangeListener;
    }

    @Deprecated
    public void setPaddingHorizontal(float f) {
    }

    public void setProgress(int i, boolean z, boolean z2) {
        float min;
        if (this.mState == null) {
            SeekBarState seekBarState = new SeekBarState();
            this.mState = seekBarState;
            seekBarState.setMin(super.getMin());
            this.mState.setMax(super.getMax());
        }
        cancelFlexibleFollowHandAnim();
        int progress = this.mState.getProgress();
        final int iCoerceIn = RangesKt___RangesKt.coerceIn(i, this.mState.getInteractionMin(), this.mState.getMax());
        if (progress == iCoerceIn) {
            return;
        }
        SeekBarState seekBarState2 = this.mState;
        if (z) {
            int progress2 = seekBarState2.getProgress();
            IAnimationHandler iAnimationHandler = this.mAnimationHandler;
            if (iAnimationHandler != null) {
                iAnimationHandler.startProgressAnimation(progress2, iCoerceIn, z2, this);
            } else {
                this.mState.setProgress(iCoerceIn);
                SeekBarState seekBarState3 = this.mState;
                seekBarState3.setOldProgress(seekBarState3.getProgress());
                super.setProgress(iCoerceIn);
                min = this.mState.getMax() - this.mState.getMin() > 0 ? (iCoerceIn - this.mState.getMin()) / (this.mState.getMax() - this.mState.getMin()) : 0.0f;
                this.mState.setScale(min);
                this.mState.setDrawProgressScale(min);
                OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onProgressChanged(this, iCoerceIn, z2);
                }
                invalidate();
            }
        } else {
            seekBarState2.setProgress(iCoerceIn);
            this.mInternalProgress = iCoerceIn;
            min = this.mState.getMax() - this.mState.getMin() > 0 ? (iCoerceIn - this.mState.getMin()) / (this.mState.getMax() - this.mState.getMin()) : 0.0f;
            this.mState.setScale(min);
            SeekBarState seekBarState4 = this.mState;
            seekBarState4.setOldProgress(seekBarState4.getProgress());
            this.mState.setDrawProgressScale(min);
            boolean zShouldThrottleInvalidate = shouldThrottleInvalidate(iCoerceIn, this.mLastDrawnProgressForThrottle, z2);
            runWithInvalidateSuppressed(zShouldThrottleInvalidate, new Function0() { // from class: com.coui.appcompat.seekbar.core.COUISeekBarCore.setProgress.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    COUISeekBarCore.super.setProgress(iCoerceIn);
                    return Unit.INSTANCE;
                }
            });
            OnSeekBarChangeListener onSeekBarChangeListener2 = this.mOnSeekBarChangeListener;
            if (onSeekBarChangeListener2 != null) {
                onSeekBarChangeListener2.onProgressChanged(this, iCoerceIn, z2);
            }
            if (!zShouldThrottleInvalidate) {
                if (this instanceof COUIIntentSeekBar) {
                    this.mLastDrawnProgressForThrottle = iCoerceIn;
                }
                invalidate();
            }
        }
        resetDeformationValue();
    }

    public void setProgressColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mState.setProgressColorStateList$coui_support_seekbar_release(colorStateList);
            SeekBarState seekBarState = this.mState;
            seekBarState.setProgressColor(getColor(this, seekBarState.getProgressColorStateList(), getContext().getColor(R.color.coui_seekbar_progress_selector)));
            invalidate();
        }
    }

    @Deprecated
    public void setProgressContentDescription(String str) {
    }

    @Deprecated
    public void setProgressEnlargeScale(float f) {
    }

    @Deprecated
    public void setProgressHeight(float f) {
    }

    @Deprecated
    public void setProgressRadius(float f) {
    }

    public void setProgressRoundCornerWeight(float f) {
        this.mState.setProgressRoundCornerWeight(f);
        invalidate();
    }

    public void setRefreshStyle(int i) {
        this.mRefreshStyle = i;
    }

    public void setSeekBarBackgroundColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mState.setBackgroundColorStateList$coui_support_seekbar_release(colorStateList);
            SeekBarState seekBarState = this.mState;
            seekBarState.setBackgroundColor(getColor(this, seekBarState.getBackgroundColorStateList(), getContext().getColor(R.color.coui_seekbar_background_selector)));
            invalidate();
        }
    }

    @Deprecated
    public void setText(String str) {
    }

    public void setThumbColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mState.setThumbColorStateList$coui_support_seekbar_release(colorStateList);
            SeekBarState seekBarState = this.mState;
            seekBarState.setThumbColor(getColor(this, seekBarState.getThumbColorStateList(), getContext().getColor(R.color.coui_seekbar_thumb_selector)));
            invalidate();
        }
    }

    public void setTouchScale(float f, boolean z) {
        float fInteractionFloorScale = interactionFloorScale();
        SeekBarState seekBarState = this.mState;
        if (!seekBarState.isSupportDeformation) {
            seekBarState.setScale(RangesKt___RangesKt.coerceIn(f, fInteractionFloorScale, 1.0f));
            if (z) {
                SeekBarState seekBarState2 = this.mState;
                seekBarState2.setDrawProgressScale(seekBarState2.getScale());
                return;
            }
            return;
        }
        if (fInteractionFloorScale <= 0.0f) {
            fInteractionFloorScale = -1.0f;
        }
        seekBarState.setScale(RangesKt___RangesKt.coerceIn(f, fInteractionFloorScale, 2.0f));
        if (z) {
            SeekBarState seekBarState3 = this.mState;
            seekBarState3.setDrawProgressScale(seekBarState3.getScale());
        }
        calculateTouchDeformationValue();
        notifyDeformedListener();
    }

    public final boolean shouldThrottleInvalidate(int i, int i2, boolean z) {
        if (!(this instanceof COUIIntentSeekBar) || z) {
            return false;
        }
        float f = this.mInvalidatePixelThreshold;
        if (f <= 0.0f) {
            return false;
        }
        int min = this.mState.getMin();
        int max = this.mState.getMax();
        if (i <= min || i >= max) {
            return false;
        }
        float seekBarLength = getSeekBarLength();
        float f2 = max - min;
        if (seekBarLength <= 0.0f || f2 <= 0.0f || i2 == Integer.MIN_VALUE) {
            return false;
        }
        return ((float) Math.abs(i - i2)) / (f2 / seekBarLength) < f;
    }

    public final void startReleaseSpring() {
        this.mPendingRelease = false;
        initEnlargeAnim();
        COUISpringAnimation cOUISpringAnimation = this.mHeightSpringAnim;
        if (cOUISpringAnimation == null) {
            return;
        }
        COUISpringForce spring = cOUISpringAnimation.getSpring();
        if (spring != null) {
            spring.setBounce(0.0f);
        }
        if (!cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.setStartValue(getEnlargeFraction() * 100.0f);
        }
        cOUISpringAnimation.animateToFinalPosition(0.0f);
    }

    public final void startTrackingTouch(boolean z, boolean z2) {
        OnSeekBarChangeListener onSeekBarChangeListener;
        if (z2) {
            this.mState.setDragging(true);
            this.mStartDragging = true;
        }
        if (!z || (onSeekBarChangeListener = this.mOnSeekBarChangeListener) == null) {
            return;
        }
        onSeekBarChangeListener.onStartTrackingTouch(this);
    }

    public void stopTrackingTouch(boolean z, boolean z2) {
        OnSeekBarChangeListener onSeekBarChangeListener;
        if (z2) {
            this.mState.setDragging(false);
            this.mStartDragging = false;
        }
        if (!z || (onSeekBarChangeListener = this.mOnSeekBarChangeListener) == null) {
            return;
        }
        onSeekBarChangeListener.onStopTrackingTouch(this);
    }

    public final void superSetProgress(int i) {
        if (this.mState == null) {
            SeekBarState seekBarState = new SeekBarState();
            this.mState = seekBarState;
            seekBarState.setMin(super.getMin());
            this.mState.setMax(super.getMax());
        }
        int iCoerceIn = RangesKt___RangesKt.coerceIn(i, this.mState.getMin(), this.mState.getMax());
        this.mState.setProgress(iCoerceIn);
        SeekBarState seekBarState2 = this.mState;
        seekBarState2.setOldProgress(seekBarState2.getProgress());
        float fProgressToScale = this.mState.progressToScale(iCoerceIn);
        this.mState.setScale(fProgressToScale);
        this.mState.setDrawProgressScale(fProgressToScale);
        super.setProgress(iCoerceIn);
        invalidate();
    }

    public final void syncProgressToParent(int i) {
        super.setProgress(i);
    }

    public void touchAnim() {
        COUISpringForce spring;
        this.mPendingRelease = false;
        removeCallbacks(this.mStartReleaseRunnable);
        initEnlargeAnim();
        COUISpringAnimation cOUISpringAnimation = this.mHeightSpringAnim;
        if (cOUISpringAnimation != null && (spring = cOUISpringAnimation.getSpring()) != null) {
            spring.setBounce(0.0f);
        }
        float enlargeFraction = getEnlargeFraction();
        COUISpringAnimation cOUISpringAnimation2 = this.mHeightSpringAnim;
        if (cOUISpringAnimation2 != null) {
        }
        COUISpringAnimation cOUISpringAnimation3 = this.mHeightSpringAnim;
        if (cOUISpringAnimation3 != null) {
            cOUISpringAnimation3.animateToFinalPosition(100.0f);
        }
        IAnimationHandler iAnimationHandler = this.mAnimationHandler;
        if (iAnimationHandler != null) {
            ((StandardAnimationHandler) iAnimationHandler).startThumbScaleAnimation(true);
        }
    }

    public void trackTouchEvent(MotionEvent motionEvent) {
        float fPrimaryToHorizontalAbsoluteScale;
        float touchPrimaryCoordinate = getTouchPrimaryCoordinate(motionEvent);
        float seekBarLength = getSeekBarLength();
        if (seekBarLength <= 0.0f) {
            return;
        }
        int max = this.mState.getMax() - this.mState.getMin();
        if (this.mState.getMoveType() == 2) {
            float f = touchPrimaryCoordinate - this.mLastX;
            if (this.mState.isRtl) {
                f = -f;
            }
            fPrimaryToHorizontalAbsoluteScale = (((getMoveDamping() == 0.0f ? 1.0f : getMoveDamping()) * f) / seekBarLength) + this.mState.progressToScale(this.mInternalProgress);
        } else {
            fPrimaryToHorizontalAbsoluteScale = primaryToHorizontalAbsoluteScale(touchPrimaryCoordinate, seekBarLength);
        }
        setTouchScale(fPrimaryToHorizontalAbsoluteScale, false);
        int progressLimit = getProgressLimit(MathKt.roundToInt((this.mState.getScale() * max) + this.mState.getMin()));
        int i = this.mInternalProgress;
        int progress = this.mState.getProgress();
        this.mInternalProgress = progressLimit;
        this.mState.setProgress(getRealProgress(progressLimit));
        super.setProgress(this.mState.getProgress());
        if (i != this.mInternalProgress) {
            this.mLastX = touchPrimaryCoordinate;
            if (progress != this.mState.getProgress()) {
                OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onProgressChanged(this, this.mState.getProgress(), true);
                }
                performFeedback();
            }
        }
    }

    public void trackTouchEventByFinger(MotionEvent motionEvent) {
        int iRoundToInt = MathKt.roundToInt(((getMoveDamping() == 0.0f ? 1.0f : getMoveDamping()) * (getTouchPrimaryCoordinate(motionEvent) - this.mLastX)) + this.mLastX);
        float seekBarLength = getSeekBarLength();
        if (seekBarLength <= 0.0f) {
            return;
        }
        float f = iRoundToInt;
        setTouchScale(primaryToHorizontalAbsoluteScale(f, seekBarLength), false);
        int progressLimit = getProgressLimit(MathKt.roundToInt((this.mState.getScale() * (this.mState.getMax() - this.mState.getMin())) + this.mState.getMin()));
        int i = this.mInternalProgress;
        int progress = this.mState.getProgress();
        this.mInternalProgress = progressLimit;
        this.mState.setProgress(getRealProgress(progressLimit));
        super.setProgress(this.mState.getProgress());
        if (i != this.mInternalProgress) {
            this.mLastX = f;
            if (progress != this.mState.getProgress()) {
                OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onProgressChanged(this, this.mState.getProgress(), true);
                }
                performFeedback();
            }
        }
    }

    public void updateColors$1() {
        if (this.mState == null) {
            return;
        }
        int color = getContext().getColor(R.color.coui_seekbar_progress_selector);
        SeekBarState seekBarState = this.mState;
        seekBarState.setBackgroundColor(getColor(this, seekBarState.getBackgroundColorStateList(), getContext().getColor(R.color.coui_seekbar_background_selector)));
        SeekBarState seekBarState2 = this.mState;
        seekBarState2.setProgressColor(getColor(this, seekBarState2.getProgressColorStateList(), color));
        SeekBarState seekBarState3 = this.mState;
        seekBarState3.setThumbColor(getColor(this, seekBarState3.getThumbColorStateList(), getContext().getColor(R.color.coui_seekbar_thumb_selector)));
        IProgressRenderer iProgressRenderer = this.mProgressRenderer;
        if (iProgressRenderer != null) {
            iProgressRenderer.setProgressColor(this.mState.getProgressColor());
        }
        IThumbRenderer iThumbRenderer = this.mThumbRenderer;
        if (iThumbRenderer != null) {
            iThumbRenderer.setThumbColor(this.mState.getThumbColor());
        }
    }

    public final void updateLayoutState() {
        if (this.mOrientationHandler == null) {
            return;
        }
        this.mState.setRtl(getLayoutDirection() == 1);
        this.mState.setVertical(false);
        this.mState.setCenterX(getSeekBarCenterX());
        this.mState.setCenterY(getSeekBarCenterY());
        SeekBarState seekBarState = this.mState;
        IOrientationHandler iOrientationHandler = this.mOrientationHandler;
        seekBarState.setProgressStart(iOrientationHandler != null ? ((HorizontalOrientationHandler) iOrientationHandler).getProgressStart(this) : 0.0f);
    }

    public void updateState() {
        float f;
        IOrientationHandler iOrientationHandler = this.mOrientationHandler;
        if (iOrientationHandler == null) {
            return;
        }
        float seekBarLength = ((HorizontalOrientationHandler) iOrientationHandler).getSeekBarLength(this);
        SeekBarState seekBarState = this.mState;
        if (this.mOrientationHandler != null) {
            float drawProgressScale = seekBarState.getDrawProgressScale();
            f = this.mState.isRtl ? seekBarLength - (drawProgressScale * seekBarLength) : seekBarLength * drawProgressScale;
        } else {
            f = 0.0f;
        }
        seekBarState.setThumbPosition(f);
    }

    public COUISeekBarCore(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public COUISeekBarCore(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ COUISeekBarCore(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.attr.couiSeekBarStyle : i, R.style.COUISeekBar);
    }

    public COUISeekBarCore(Context context) {
        this(context, null, 0, 14, 0);
    }

    @Override // android.widget.ProgressBar
    public final void setProgress(int i, boolean z) {
        setProgress(i, z, false);
    }

    @Override // android.widget.ProgressBar, com.coui.appcompat.seekbar.core.ICOUISeekBar
    public void setProgress(int i) {
        setProgress(i, false, false);
    }
}
