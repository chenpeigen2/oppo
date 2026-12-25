package com.android.systemui.statusbar.notification.row;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.FloatProperty;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import androidx.window.embedding.EmbeddingBounds$$ExternalSyntheticBUOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator;
import com.android.systemui.statusbar.notification.PhysicsProperty;
import com.android.systemui.statusbar.notification.Roundable;
import com.android.systemui.statusbar.notification.RoundableState;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.MagneticRowListener;
import com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView;
import com.android.systemui.statusbar.notification.stack.StackStateAnimator$$ExternalSyntheticLambda1;
import com.android.systemui.util.DumpUtilsKt;
import com.oplus.systemui.notification.NotificationExtFlag;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl;
import com.oplusos.systemui.common.BaseViewBinder;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ExpandableView extends FrameLayout implements Dumpable, Roundable {
    public static final PhysicsProperty HEIGHT_PROPERTY = new PhysicsProperty(R.id.height_animator_tag, new AnonymousClass1("ActualHeight"));
    public int mActualHeight;
    public int mBottomOverlap;
    public boolean mChangingPosition;
    public int mClipBottomAmount;
    public final Rect mClipRect;
    public boolean mClipToActualHeight;
    public int mClipTopAmount;
    public int mContentShift;
    public OplusExpandableViewEx mExpandableViewEx;
    public float mExtraWidthForClipping;
    public boolean mInRemovalAnimation;
    public boolean mInShelf;
    public SpringAnimation mMagneticAnimator;
    public MagneticRowListener mMagneticRowListener;
    public final ArrayList mMatchParentViews;
    public int mMinimumHeightForClipping;
    public OnHeightChangedListener mOnHeightChangedListener;
    public RoundableState mRoundableState;
    public int mTopOverlap;
    public boolean mTransformingInShelf;
    public ViewGroup mTransientContainer;
    public final ExpandableViewState mViewState;
    public boolean mWillBeGone;
    public String mYTranslationSource;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.ExpandableView$1, reason: invalid class name */
    public final class AnonymousClass1 extends FloatProperty {
        @Override // android.util.Property
        public final Float get(Object obj) {
            return Float.valueOf(((ExpandableView) ((View) obj)).getActualHeight());
        }

        @Override // android.util.FloatProperty
        public final void setValue(Object obj, float f) {
            ((ExpandableView) ((View) obj)).setActualHeight((int) f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.ExpandableView$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements MagneticRowListener {
        public /* synthetic */ ExpandableView this$0;

        public final void cancelMagneticAnimations() {
            this.this$0.mMagneticAnimator.cancel();
        }

        @Override // com.android.systemui.statusbar.notification.stack.MagneticRowListener
        public String getRowLoggingKey() {
            ExpandableView expandableView = this.this$0;
            return expandableView instanceof ExpandableNotificationRow ? ((ExpandableNotificationRow) expandableView).getLoggingKey() : "null";
        }

        @Override // com.android.systemui.statusbar.notification.stack.MagneticRowListener
        public void setMagneticTranslation(float f) {
            ExpandableView expandableView = this.this$0;
            SpringAnimation springAnimation = expandableView.mMagneticAnimator;
            if (springAnimation.mRunning) {
                springAnimation.animateToFinalPosition(f);
            } else {
                expandableView.setTranslation(f);
            }
        }

        @Override // com.android.systemui.statusbar.notification.stack.MagneticRowListener
        public final void triggerMagneticForce(float f, SpringForce springForce, float f2) {
            ExpandableView expandableView = this.this$0;
            expandableView.cancelTranslationAnimations();
            expandableView.mMagneticAnimator.setSpring(springForce);
            expandableView.mMagneticAnimator.setStartVelocity(f2);
            expandableView.mMagneticAnimator.animateToFinalPosition(f);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClipSide {
        public static final /* synthetic */ ClipSide[] $VALUES;
        public static final ClipSide BOTTOM;
        public static final ClipSide TOP;

        static {
            ClipSide clipSide = new ClipSide("TOP", 0);
            TOP = clipSide;
            ClipSide clipSide2 = new ClipSide("BOTTOM", 1);
            BOTTOM = clipSide2;
            $VALUES = new ClipSide[]{clipSide, clipSide2};
        }

        public static ClipSide valueOf(String str) {
            return (ClipSide) Enum.valueOf(ClipSide.class, str);
        }

        public static ClipSide[] values() {
            return (ClipSide[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnHeightChangedListener {
        void onHeightChanged(ExpandableView expandableView, boolean z, String str);

        void onReset(ExpandableView expandableView);
    }

    public ExpandableView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRoundableState = null;
        this.mTopOverlap = 0;
        this.mBottomOverlap = 0;
        this.mMinimumHeightForClipping = 0;
        this.mExtraWidthForClipping = 0.0f;
        this.mMatchParentViews = new ArrayList();
        this.mClipRect = new Rect();
        this.mClipToActualHeight = true;
        this.mChangingPosition = false;
        this.mMagneticAnimator = new SpringAnimation(DynamicAnimation.TRANSLATION_X, this);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMagneticRowListener = anonymousClass2;
        this.mExpandableViewEx = (OplusExpandableViewEx) makeEx();
        this.mViewState = createExpandableViewState();
        this.mContentShift = getResources().getDimensionPixelSize(R.dimen.shelf_transform_content_shift);
    }

    public final void applyViewState() {
        int state = ((StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class)).getState();
        ExpandableViewState expandableViewState = this.mViewState;
        if (!expandableViewState.gone || state == 2) {
            expandableViewState.applyToView(this);
        }
    }

    public boolean areChildrenExpanded() {
        return false;
    }

    public boolean canExpandableViewBeDismissed() {
        return false;
    }

    public void cancelTranslationAnimations() {
    }

    public ExpandableViewState createExpandableViewState() {
        return new ExpandableViewState();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.mExpandableViewEx.onDispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println(getClass().getSimpleName());
        ExpandableView$$ExternalSyntheticLambda0 expandableView$$ExternalSyntheticLambda0 = new ExpandableView$$ExternalSyntheticLambda0();
        expandableView$$ExternalSyntheticLambda0.f$0 = this;
        expandableView$$ExternalSyntheticLambda0.f$1 = indentingPrintWriterAsIndenting;
        expandableView$$ExternalSyntheticLambda0.f$2 = strArr;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, expandableView$$ExternalSyntheticLambda0);
    }

    public void fakeStartAppearAnimation(StackStateAnimator$$ExternalSyntheticLambda1 stackStateAnimator$$ExternalSyntheticLambda1) {
    }

    public int getActualHeight() {
        return this.mActualHeight;
    }

    public /* bridge */ /* synthetic */ float getBottomCornerRadius() {
        return super.getBottomCornerRadius();
    }

    public int getBottomOverlap() {
        return this.mBottomOverlap;
    }

    public /* bridge */ /* synthetic */ float getBottomRoundness() {
        return super.getBottomRoundness();
    }

    public /* bridge */ /* synthetic */ Set getBottomRoundnessSources() {
        return super.getBottomRoundnessSources();
    }

    public void getBoundsOnScreen(Rect rect, boolean z) {
        super.getBoundsOnScreen(rect, z);
        if (getTranslationY() + getTop() < 0.0f) {
            rect.top = (int) (getTranslationY() + getTop() + rect.top);
        }
        rect.bottom = getActualHeight() + rect.top;
        rect.top = Math.max(0, Math.max(getClipTopAmount(), this.mTopOverlap)) + rect.top;
    }

    public int getClipBottomAmount() {
        return this.mClipBottomAmount;
    }

    public int getClipHeight() {
        int iMax = Math.max(this.mClipTopAmount, this.mTopOverlap);
        return Math.max(Math.max((this.mActualHeight - iMax) - Math.max(this.mClipBottomAmount, this.mBottomOverlap), 0), this.mMinimumHeightForClipping);
    }

    public Rect getClipRect() {
        return this.mClipRect;
    }

    public int getClipTopAmount() {
        return this.mClipTopAmount;
    }

    public int getCollapsedHeight() {
        return getHeight();
    }

    public float getContentTransformationShift() {
        return this.mContentShift;
    }

    public float getContentTranslation() {
        return 0.0f;
    }

    @Override // android.view.View
    public final void getDrawingRect(Rect rect) {
        super.getDrawingRect(rect);
        rect.left = (int) (getTranslationX() + rect.left);
        rect.right = (int) (getTranslationX() + rect.right);
        rect.bottom = (int) (getTranslationY() + rect.top + getActualHeight());
        rect.top = (int) (getTranslationY() + Math.max(getClipTopAmount(), this.mTopOverlap) + rect.top);
    }

    public float getExtraWidthForClipping() {
        return this.mExtraWidthForClipping;
    }

    public float getHeaderVisibleAmount() {
        return 1.0f;
    }

    public int getHeadsUpHeightWithoutHeader() {
        return getHeight();
    }

    public int getHeightWithoutLockscreenConstraints() {
        return getHeight();
    }

    public int getIntrinsicHeight() {
        return getHeight();
    }

    public MagneticRowListener getMagneticRowListener() {
        return this.mMagneticRowListener;
    }

    public int getMaxContentHeight() {
        return getHeight();
    }

    public /* bridge */ /* synthetic */ float getMaxRadius() {
        return super.getMaxRadius();
    }

    public int getMinHeight() {
        return getMinHeight(false);
    }

    public int getMinimumHeightForClipping() {
        return this.mMinimumHeightForClipping;
    }

    public float getOutlineAlpha() {
        return 0.0f;
    }

    public int getOutlineTranslation() {
        return 0;
    }

    public int getPinnedHeadsUpHeight() {
        return getIntrinsicHeight();
    }

    public PinnedStatus getPinnedStatus() {
        return PinnedStatus.NotPinned;
    }

    public final int getRelativeTopPadding(View view) {
        int top = 0;
        while (view.getParent() instanceof ViewGroup) {
            top += view.getTop();
            view = (View) view.getParent();
            if (view == this) {
                break;
            }
        }
        return top;
    }

    public RoundableState getRoundableState() {
        if (this.mRoundableState == null) {
            this.mRoundableState = new RoundableState(this, this, 0.0f);
        }
        return this.mRoundableState;
    }

    public StatusBarIconView getShelfIcon() {
        return null;
    }

    public View getShelfTransformationTarget() {
        return null;
    }

    public /* bridge */ /* synthetic */ float getTopCornerRadius() {
        return super.getTopCornerRadius();
    }

    public int getTopOverlap() {
        return this.mTopOverlap;
    }

    public /* bridge */ /* synthetic */ float getTopRoundness() {
        return super.getTopRoundness();
    }

    public /* bridge */ /* synthetic */ Set getTopRoundnessSources() {
        return super.getTopRoundnessSources();
    }

    public ViewGroup getTransientContainer() {
        return this.mTransientContainer;
    }

    public float getTranslation() {
        return getTranslationX();
    }

    public /* bridge */ /* synthetic */ float[] getUpdatedRadii() {
        return super.getUpdatedRadii();
    }

    public ExpandableViewState getViewState() {
        return this.mViewState;
    }

    public String getYTranslationSource() {
        return this.mYTranslationSource;
    }

    public boolean hasExpandingChild() {
        return false;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return super.hasOverlappingRendering() && getActualHeight() <= getHeight();
    }

    public boolean isBackgroundOpaque() {
        return this instanceof OnboardingAffordanceView;
    }

    public boolean isChildInGroup() {
        return false;
    }

    public boolean isContentExpandable() {
        return false;
    }

    public boolean isExpandAnimationRunning() {
        return false;
    }

    public boolean isGroupExpanded() {
        return false;
    }

    public boolean isGroupExpansionChanging() {
        return false;
    }

    public boolean isHeadsUpAnimatingAway() {
        return false;
    }

    public boolean isHeadsUpAppearAnimationRunning() {
        return false;
    }

    public boolean isHeadsUpDisappearAnimationRunning() {
        return false;
    }

    public boolean isHeadsUpState() {
        return false;
    }

    public boolean isPinned() {
        return false;
    }

    public boolean isSummaryWithChildren() {
        return false;
    }

    public boolean isTransparent() {
        return false;
    }

    public BaseViewBinder makeEx() {
        if (this.mExpandableViewEx == null) {
            OplusExpandableViewEx oplusExpandableViewEx = (OplusExpandableViewEx) DependencyEx.sDependency.createNewInstance(OplusExpandableViewEx.class);
            this.mExpandableViewEx = oplusExpandableViewEx;
            oplusExpandableViewEx.bind(this);
        }
        return this.mExpandableViewEx;
    }

    public void markHeadsUpSeen() {
    }

    public boolean needsClippingToShelf() {
        return !(this instanceof NotificationShelf);
    }

    public void notifyHeightChanged(String str, boolean z) {
        OnHeightChangedListener onHeightChangedListener = this.mOnHeightChangedListener;
        if (onHeightChangedListener != null) {
            onHeightChangedListener.onHeightChanged(this, z, str.concat(" => EV.notifyHeightChanged"));
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mContentShift = getResources().getDimensionPixelSize(R.dimen.shelf_transform_content_shift);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updateClipping$1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int paddingEnd = getPaddingEnd() + getPaddingStart();
        int mode = View.MeasureSpec.getMode(i2);
        int iMin = Integer.MAX_VALUE;
        if (mode != 0 && size != 0) {
            iMin = Math.min(size, Integer.MAX_VALUE);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        int childCount = getChildCount();
        int i3 = 0;
        int iMax = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                int i5 = layoutParams.height;
                if (i5 != -1) {
                    childAt.measure(FrameLayout.getChildMeasureSpec(i, paddingEnd, layoutParams.width), i5 >= 0 ? View.MeasureSpec.makeMeasureSpec(Math.min(i5, iMin), 1073741824) : iMakeMeasureSpec);
                    iMax = Math.max(iMax, childAt.getMeasuredHeight());
                } else {
                    this.mMatchParentViews.add(childAt);
                }
            }
        }
        if (mode != 1073741824) {
            size = Math.min(iMin, iMax);
        }
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        ArrayList arrayList = this.mMatchParentViews;
        int size2 = arrayList.size();
        while (i3 < size2) {
            Object obj = arrayList.get(i3);
            i3++;
            View view = (View) obj;
            view.measure(FrameLayout.getChildMeasureSpec(i, paddingEnd, view.getLayoutParams().width), iMakeMeasureSpec2);
        }
        this.mMatchParentViews.clear();
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
    }

    public void performAddAnimation(long j, long j2) {
        performAddAnimation(j, j2, false, false, null);
    }

    public abstract void performAddAnimation(long j, long j2, boolean z, boolean z2, Runnable runnable);

    public abstract long performRemoveAnimation(long j, long j2, float f, boolean z, boolean z2, Runnable runnable, Runnable runnable2, AnimatorListenerAdapter animatorListenerAdapter, ClipSide clipSide);

    public boolean pointInView(float f, float f2, float f3) {
        return f >= (-f3) && f2 >= ((float) Math.max(Math.max(0, this.mClipTopAmount), this.mTopOverlap)) - f3 && f < ((float) (((FrameLayout) this).mRight - ((FrameLayout) this).mLeft)) + f3 && f2 < ((float) this.mActualHeight) + f3;
    }

    public void removeFromTransientContainer() {
        ViewGroup transientContainer = getTransientContainer();
        if (transientContainer == null) {
            return;
        }
        ViewParent parent = getParent();
        if (parent == transientContainer) {
            transientContainer.removeTransientView(this);
            setTransientContainer(null);
            return;
        }
        Log.w("ExpandableView", "Expandable view " + this + " has transient container " + transientContainer + " but different parent " + parent);
        setTransientContainer(null);
    }

    public final void removeFromTransientContainerForAdditionTo(ViewGroup viewGroup) {
        ViewParent parent = getParent();
        ViewGroup transientContainer = getTransientContainer();
        if (parent == null || parent == viewGroup) {
            removeFromTransientContainer();
            return;
        }
        if (transientContainer == null) {
            throw new IllegalStateException("Can't add view " + this + " to container " + viewGroup + "; current parent " + parent + " is not a transient container");
        }
        if (transientContainer != parent) {
            EmbeddingBounds$$ExternalSyntheticBUOutline0.m("Expandable view ", this, " has transient container ", transientContainer, " but different parent ", parent);
            return;
        }
        Log.w("ExpandableView", "Removing view " + this + " from transient container " + transientContainer + " in preparation for moving to parent " + viewGroup);
        transientContainer.removeTransientView(this);
        setTransientContainer(null);
    }

    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType) {
        return super.requestBottomRoundness(f, sourceType);
    }

    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType) {
        return super.requestRoundness(f, f2, sourceType);
    }

    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType) {
        super.requestRoundnessReset(sourceType);
    }

    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType) {
        return super.requestTopRoundness(f, sourceType);
    }

    public ExpandableViewState resetViewState() {
        ((OplusExpandableViewExImpl) this.mExpandableViewEx).invalidateResetPassCache(true);
        this.mViewState.gone = getVisibility() == 8;
        this.mViewState.setAlpha(1.0f, "reset");
        ExpandableViewState expandableViewState = this.mViewState;
        expandableViewState.notGoneIndex = -1;
        expandableViewState.setXTranslation(getTranslationX());
        ExpandableViewState expandableViewState2 = this.mViewState;
        expandableViewState2.hidden = false;
        expandableViewState2.setScaleX(getScaleX());
        this.mViewState.setScaleY(getScaleY());
        ExpandableViewState expandableViewState3 = this.mViewState;
        expandableViewState3.inShelf = false;
        expandableViewState3.headsUpIsVisible = false;
        if (this instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) this;
            List<ExpandableNotificationRow> attachedChildren = expandableNotificationRow.getAttachedChildren();
            if (expandableNotificationRow.mIsSummaryWithChildren && attachedChildren != null) {
                Iterator<ExpandableNotificationRow> it = attachedChildren.iterator();
                while (it.hasNext()) {
                    it.next().resetViewState();
                }
            }
        }
        this.mViewState.height = getIntrinsicHeight();
        ((OplusExpandableViewExImpl) this.mExpandableViewEx).putCachedIntrinsicHeight(this.mViewState.height);
        this.mExpandableViewEx.resetViewState(this.mViewState);
        return this.mViewState;
    }

    public void setActualHeight(int i, boolean z) {
        if (this.mActualHeight != i) {
            this.mActualHeight = i;
            updateClipping$1();
            this.mExpandableViewEx.setActualHeight(i);
            if (z) {
                notifyHeightChanged("EV.setActualHeight", false);
            }
        }
    }

    public void setActualHeightAnimating(boolean z) {
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        if (this.mExpandableViewEx.getOplusStyle()) {
            this.mExpandableViewEx.setAlpha(f);
        }
    }

    public void setBottomOverlap(int i) {
        if (i != this.mBottomOverlap) {
            this.mBottomOverlap = i;
            updateClipping$1();
        }
    }

    public void setChangingPosition(boolean z) {
        this.mChangingPosition = z;
    }

    public void setClipBottomAmount(int i) {
        Rect clipBounds = getClipBounds();
        if (this.mClipBottomAmount == 0 && i == 0 && (clipBounds == null || clipBounds.bottom >= getActualHeight())) {
            return;
        }
        this.mClipBottomAmount = i;
        updateClipping$1();
    }

    public void setClipToActualHeight(boolean z) {
        this.mClipToActualHeight = z;
        updateClipping$1();
    }

    public void setClipTopAmount(int i) {
        Rect clipBounds = getClipBounds();
        if (this.mClipTopAmount == 0 && i == 0 && (clipBounds == null || clipBounds.top == 0)) {
            return;
        }
        this.mClipTopAmount = i;
        updateClipping$1();
    }

    public void setExtraWidthForClipping(float f) {
        this.mExtraWidthForClipping = f;
    }

    public void setFakeShadowIntensity(float f, float f2, int i, int i2) {
    }

    public void setFinalActualHeight(int i) {
        if (NotificationExtFlag.USE_OPLUS_PHYSICAL) {
            OplusPhysicsPropertyAnimator.HEIGHT_PROPERTY.setFinalValue(this, i);
        } else {
            HEIGHT_PROPERTY.setFinalValue(this, i);
        }
    }

    public void setFirstInSection(boolean z) {
    }

    public void setHideSensitive(boolean z, boolean z2, long j, long j2) {
    }

    public void setHideSensitiveForIntrinsicHeight(boolean z) {
    }

    public void setInRemovalAnimation(boolean z) {
        this.mInRemovalAnimation = z;
    }

    public void setInShelf(boolean z) {
        this.mInShelf = z;
    }

    public void setLastInSection(boolean z) {
    }

    @Override // android.view.View
    public final void setLayerType(int i, Paint paint) {
        if (i == 0 || hasOverlappingRendering()) {
            super.setLayerType(i, paint);
        }
    }

    public void setMinimumHeightForClipping(int i) {
        this.mMinimumHeightForClipping = i;
        updateClipping$1();
    }

    public void setOnHeightChangedListener(OnHeightChangedListener onHeightChangedListener) {
        this.mOnHeightChangedListener = onHeightChangedListener;
    }

    public void setTopOverlap(int i) {
        if (i != this.mTopOverlap) {
            this.mTopOverlap = i;
            updateClipping$1();
        }
    }

    public void setTransformingInShelf(boolean z) {
        this.mTransformingInShelf = z;
    }

    public void setTransientContainer(ViewGroup viewGroup) {
        this.mTransientContainer = viewGroup;
    }

    public void setTranslation(float f) {
        setTranslationX(f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        if (this.mExpandableViewEx.getOplusStyle()) {
            this.mExpandableViewEx.setTranslationY(f);
        }
    }

    public void setWillBeGone(boolean z) {
        this.mWillBeGone = z;
    }

    public void setYTranslationSource(String str) {
        this.mYTranslationSource = str;
    }

    public boolean shouldClipToActualHeight() {
        return true;
    }

    public boolean showingPulsing() {
        return false;
    }

    public void updateClipping$1() {
        if (!(this.mClipToActualHeight && shouldClipToActualHeight()) && this.mExpandableViewEx.getClipWidth() == 0) {
            setClipBounds(null);
            return;
        }
        if (this.mExpandableViewEx.getOplusStyle()) {
            this.mExpandableViewEx.updateClipping();
            return;
        }
        int iMax = Math.max(this.mClipTopAmount, this.mTopOverlap);
        this.mClipRect.set(Integer.MIN_VALUE, iMax, Integer.MAX_VALUE, Math.max(Math.max(getActualHeight() - Math.max(this.mClipBottomAmount, this.mBottomOverlap), iMax), this.mMinimumHeightForClipping));
        setClipBounds(this.mClipRect);
    }

    public /* bridge */ /* synthetic */ void updateRadii(float f, float f2, float[] fArr) {
        super.updateRadii(f, f2, fArr);
    }

    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType, boolean z) {
        super.requestRoundnessReset(sourceType, z);
    }

    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestBottomRoundness(f, sourceType, z);
    }

    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType, boolean z) {
        return super.requestRoundness(f, f2, sourceType, z);
    }

    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestTopRoundness(f, sourceType, z);
    }

    public int getMinHeight(boolean z) {
        return getHeight();
    }

    public void setActualHeight(int i) {
        setActualHeight(i, true);
    }
}
