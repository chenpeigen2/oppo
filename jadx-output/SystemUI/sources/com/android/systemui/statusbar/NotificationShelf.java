package com.android.systemui.statusbar;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.MathUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.notification.stackednotification.StackedNotificationEx;
import com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx;
import com.android.systemui.scene.shared.flag.SceneContainerFlag;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.row.ActivatableNotificationView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.shelf.NotificationShelfBackgroundView;
import com.android.systemui.statusbar.notification.shelf.NotificationShelfIconContainer;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.NotificationRoundnessManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.android.systemui.util.ColorUtilKt;
import com.android.systemui.util.DumpUtilsKt;
import com.oplus.systemui.notification.row.OplusShelfEx;
import com.oplus.systemui.notification.row.OplusShelfExImpl;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationShelf extends ActivatableNotificationView {
    public float mActualWidth;
    public AmbientState mAmbientState;
    public boolean mAnimationsEnabled;

    @VisibleForTesting
    public NotificationShelfBackgroundView mBackgroundNormal;
    public boolean mCanInteract;
    public boolean mCanModifyColorOfNotifications;
    public final Rect mClipRect;
    public float mCornerAnimationDistance;
    public boolean mDisableNotificationShelfOnKeyguard;
    public boolean mEnableNotificationClipping;
    public boolean mHasItemsInStableShelf;
    public boolean mHideBackground;
    public NotificationStackScrollLayout mHostLayout;
    public int mIndexOfFirstViewInShelf;
    public boolean mInteractive;
    public int mMaxIconsOnLockscreen;
    public int mNotGoneIndex;
    public NotificationRowShowAnimationEx mNotificationRowShowAnimationEx;
    public int mPaddingBetweenElements;
    public int mRecordSetTransitionYWay;
    public NotificationRoundnessManager mRoundnessManager;
    public int mScrollFastThreshold;
    public OplusShelfEx mShelfEx;

    @VisibleForTesting
    public NotificationShelfIconContainer mShelfIcons;
    public boolean mShowNotificationShelf;
    public static final Interpolator ICON_ALPHA_INTERPOLATOR = new PathInterpolator(0.6f, 0.0f, 0.6f, 0.0f);
    public static final SourceType BASE_VALUE = SourceType.from("BaseValue");
    public static final SourceType SHELF_SCROLL = SourceType.from("ShelfScroll");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.NotificationShelf$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ NotificationShelf this$0;
        public /* synthetic */ StatusBarIconView val$icon;
        public /* synthetic */ ViewTreeObserver val$observer;
        public /* synthetic */ ExpandableNotificationRow val$row;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            if (!ViewState.isAnimatingY(this.val$icon)) {
                if (this.val$observer.isAlive()) {
                    this.val$observer.removeOnPreDrawListener(this);
                }
                StatusBarIconView statusBarIconView = this.val$icon;
                Interpolator interpolator = NotificationShelf.ICON_ALPHA_INTERPOLATOR;
                statusBarIconView.setTag(R.id.continuous_clipping_tag, null);
                return true;
            }
            NotificationShelf notificationShelf = this.this$0;
            ExpandableNotificationRow expandableNotificationRow = this.val$row;
            Interpolator interpolator2 = NotificationShelf.ICON_ALPHA_INTERPOLATOR;
            notificationShelf.getClass();
            float translationY = expandableNotificationRow.getTranslationY();
            int iMax = Math.max(notificationShelf.getClipTopAmount(), notificationShelf.mTopOverlap);
            if (iMax != 0) {
                translationY = Math.max(translationY, notificationShelf.getTranslationY() + iMax);
            }
            StatusBarIconView shelfIcon = expandableNotificationRow.getEntryAdapter().getIcons().getShelfIcon();
            if (shelfIcon == null) {
                return true;
            }
            float translationY2 = shelfIcon.getTranslationY() + notificationShelf.getTranslationY() + shelfIcon.getTop();
            if (translationY2 >= translationY || notificationShelf.mAmbientState.isFullyHidden()) {
                shelfIcon.setClipBounds(null);
                return true;
            }
            int i = (int) (translationY - translationY2);
            shelfIcon.setClipBounds(new Rect(0, i, shelfIcon.getWidth(), Math.max(i, shelfIcon.getHeight())));
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.NotificationShelf$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements View.OnAttachStateChangeListener {
        public /* synthetic */ StatusBarIconView val$icon;
        public /* synthetic */ ViewTreeObserver val$observer;
        public /* synthetic */ AnonymousClass1 val$predrawListener;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            if (view == this.val$icon) {
                if (this.val$observer.isAlive()) {
                    this.val$observer.removeOnPreDrawListener(this.val$predrawListener);
                }
                StatusBarIconView statusBarIconView = this.val$icon;
                Interpolator interpolator = NotificationShelf.ICON_ALPHA_INTERPOLATOR;
                statusBarIconView.setTag(R.id.continuous_clipping_tag, null);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShelfState extends ExpandableViewState {
        public ExpandableView firstViewInShelf;
        public boolean hasItemsInStableShelf;

        public ShelfState() {
        }

        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public final void animateTo(View view, AnimationProperties animationProperties) {
            NotificationShelf notificationShelf = NotificationShelf.this;
            if (notificationShelf.mShowNotificationShelf) {
                super.animateTo(view, animationProperties);
                notificationShelf.setIndexOfFirstViewInShelf(this.firstViewInShelf);
                notificationShelf.updateAppearance();
                notificationShelf.setHasItemsInStableShelf(this.hasItemsInStableShelf);
                notificationShelf.mShelfIcons.setAnimationsEnabled(notificationShelf.mAnimationsEnabled);
                notificationShelf.mShelfEx.tryForceDisableFeature(notificationShelf, notificationShelf.mShelfIcons);
                ((StackedNotificationEx) DependencyEx.sDependency.getDependency(StackedNotificationEx.class)).applyOverlayInfo(animationProperties);
            }
        }

        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public final void applyToView(View view) {
            NotificationShelf notificationShelf = NotificationShelf.this;
            if (notificationShelf.mShowNotificationShelf) {
                super.applyToView(view);
                notificationShelf.setIndexOfFirstViewInShelf(this.firstViewInShelf);
                notificationShelf.updateAppearance();
                notificationShelf.setHasItemsInStableShelf(this.hasItemsInStableShelf);
                notificationShelf.mShelfIcons.setAnimationsEnabled(notificationShelf.mAnimationsEnabled);
                ((StackedNotificationEx) DependencyEx.sDependency.getDependency(StackedNotificationEx.class)).applyOverlayInfo(null);
                notificationShelf.mShelfEx.tryForceDisableFeature(notificationShelf, notificationShelf.mShelfIcons);
            }
        }
    }

    @VisibleForTesting
    public NotificationShelf(Context context, AttributeSet attributeSet, boolean z) {
        super(context, attributeSet);
        this.mAnimationsEnabled = true;
        this.mClipRect = new Rect();
        this.mIndexOfFirstViewInShelf = -1;
        this.mActualWidth = -1.0f;
        this.mShowNotificationShelf = z;
    }

    private int getHostLayoutChildCount() {
        return this.mHostLayout.getChildCount();
    }

    private int getHostLayoutTransientViewCount() {
        return this.mHostLayout.getTransientViewCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHasItemsInStableShelf(boolean z) {
        if (this.mHasItemsInStableShelf != z) {
            this.mHasItemsInStableShelf = z;
            updateInteractiveness();
        }
    }

    private void setHideBackground(boolean z) {
        if (this.mHideBackground != z) {
            this.mHideBackground = z;
            if (this.mHasCustomOutline) {
                return;
            }
            setOutlineProvider(needsOutline() ? this.mProvider : null);
        }
    }

    public final void clipTransientViews() {
        for (int i = 0; i < getHostLayoutTransientViewCount(); i++) {
            View transientView = this.mHostLayout.getTransientView(i);
            if (transientView instanceof ExpandableView) {
                updateNotificationClipHeight((ExpandableView) transientView, getTranslationY(), -1);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final ExpandableViewState createExpandableViewState() {
        return new ShelfState();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        super.dump(DumpUtilsKt.asIndenting(printWriter), strArr);
    }

    public int getActualWidth() {
        float f = this.mActualWidth;
        return f > -1.0f ? (int) f : getWidth();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014f  */
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public float getAmountInShelf(int r11, com.android.systemui.statusbar.notification.row.ExpandableView r12, boolean r13, boolean r14, boolean r15, float r16) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.NotificationShelf.getAmountInShelf(int, com.android.systemui.statusbar.notification.row.ExpandableView, boolean, boolean, boolean, float):float");
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomCornerRadius() {
        return super.getBottomCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomRoundness() {
        return super.getBottomRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getBottomRoundnessSources() {
        return super.getBottomRoundnessSources();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void getBoundsOnScreen(Rect rect, boolean z) {
        super.getBoundsOnScreen(rect, z);
        int actualWidth = getActualWidth();
        if (isAlignedToRight()) {
            rect.left = rect.right - actualWidth;
        } else {
            rect.right = rect.left + actualWidth;
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public View getContentView() {
        return this.mShelfIcons;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getMaxRadius() {
        return super.getMaxRadius();
    }

    public int getNotGoneIndex() {
        return this.mNotGoneIndex;
    }

    public NotificationIconContainer getShelfIcons() {
        return this.mShelfIcons;
    }

    @VisibleForTesting
    public float getShelfLeftBound() {
        if (isAlignedToRight()) {
            return getWidth() - getActualWidth();
        }
        return 0.0f;
    }

    @VisibleForTesting
    public float getShelfRightBound() {
        return isAlignedToRight() ? getWidth() : getActualWidth();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopCornerRadius() {
        return super.getTopCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopRoundness() {
        return super.getTopRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getTopRoundnessSources() {
        return super.getTopRoundnessSources();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float[] getUpdatedRadii() {
        return super.getUpdatedRadii();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @VisibleForTesting
    public boolean isAlignedToEnd() {
        return this.mAmbientState.getUseSplitShade();
    }

    @VisibleForTesting
    public boolean isAlignedToRight() {
        return isLayoutRtl() ^ isAlignedToEnd();
    }

    @VisibleForTesting
    public boolean isXInView(float f, float f2, float f3, float f4) {
        return f3 - f2 <= f && f < f4 + f2;
    }

    @VisibleForTesting
    public boolean isYInView(float f, float f2, float f3, float f4) {
        return f3 - f2 <= f && f < f4 + f2;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView
    public final boolean needsOutline() {
        return !this.mHideBackground && super.needsOutline();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        updateResources$1();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, android.view.View
    @VisibleForTesting
    public void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        if (this.mShelfEx == null) {
            this.mShelfEx = (OplusShelfEx) DependencyEx.sDependency.createNewInstance(OplusShelfEx.class);
        }
        this.mShelfEx = this.mShelfEx;
        this.mNotificationRowShowAnimationEx = (NotificationRowShowAnimationEx) DependencyEx.sDependency.getDependency(NotificationRowShowAnimationEx.class);
        NotificationShelfIconContainer notificationShelfIconContainer = (NotificationShelfIconContainer) findViewById(R.id.content);
        this.mShelfIcons = notificationShelfIconContainer;
        notificationShelfIconContainer.setClipChildren(false);
        this.mShelfIcons.setClipToPadding(false);
        this.mShelfIcons.setLogTag("shelf");
        this.mBackgroundNormal = (NotificationShelfBackgroundView) super.mBackgroundNormal;
        setClipToActualHeight(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.mShelfIcons.setIsStaticLayout(false);
        requestRoundness(1.0f, 1.0f, BASE_VALUE, false);
        updateResources$1();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.mInteractive) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_EXPAND);
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, getContext().getString(R.string.accessibility_overflow_action)));
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = getResources().getDisplayMetrics().heightPixels;
        this.mClipRect.set(0, -i5, getWidth(), i5);
        NotificationShelfIconContainer notificationShelfIconContainer = this.mShelfIcons;
        if (notificationShelfIconContainer != null) {
            notificationShelfIconContainer.setClipBounds(this.mClipRect);
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return i == 262144 ? super.performAccessibilityAction(16, bundle) : super.performAccessibilityAction(i, bundle);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean pointInView(float f, float f2, float f3) {
        return isXInView(f, f3, getShelfLeftBound(), getShelfRightBound()) && isYInView(f2, f3, (float) Math.max(this.mClipTopAmount, this.mTopOverlap), (float) getActualHeight());
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType) {
        return super.requestBottomRoundness(f, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType) {
        return super.requestRoundness(f, f2, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType) {
        super.requestRoundnessReset(sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType) {
        return super.requestTopRoundness(f, sourceType);
    }

    @VisibleForTesting
    public void setActualWidth(float f) {
        int i = (int) f;
        setBackgroundWidth(i);
        NotificationShelfIconContainer notificationShelfIconContainer = this.mShelfIcons;
        if (notificationShelfIconContainer != null) {
            notificationShelfIconContainer.setAlignToEnd(isAlignedToEnd());
            this.mShelfIcons.setActualLayoutWidth(i);
        }
        this.mActualWidth = f;
    }

    public void setAlignedToEnd(boolean z) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setAnimationsEnabled(boolean z) {
        this.mAnimationsEnabled = z;
        if (z) {
            return;
        }
        this.mShelfIcons.setAnimationsEnabled(false);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public void setBackgroundWidth(int i) {
        super.setBackgroundWidth(i);
        NotificationShelfBackgroundView notificationShelfBackgroundView = this.mBackgroundNormal;
        if (notificationShelfBackgroundView != null) {
            notificationShelfBackgroundView.setAlignToEnd(isAlignedToEnd());
        }
    }

    public void setCanInteract(boolean z) {
        this.mCanInteract = z;
        updateInteractiveness();
    }

    public void setCanModifyColorOfNotifications(boolean z) {
        this.mCanModifyColorOfNotifications = z;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView
    public final void setFakeShadowIntensity(float f, float f2, int i, int i2) {
        if (!this.mHasItemsInStableShelf) {
            f = 0.0f;
        }
        super.setFakeShadowIntensity(f, f2, i, i2);
    }

    public void setIndexOfFirstViewInShelf(ExpandableView expandableView) {
        this.mIndexOfFirstViewInShelf = this.mHostLayout.indexOfChild(expandableView);
    }

    @Override // android.view.View
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" (hideBackground=");
        sb.append(this.mHideBackground);
        sb.append(" notGoneIndex=");
        sb.append(this.mNotGoneIndex);
        sb.append(" hasItemsInStableShelf=");
        sb.append(this.mHasItemsInStableShelf);
        sb.append(" interactive=");
        sb.append(this.mInteractive);
        sb.append(" animationsEnabled=");
        sb.append(this.mAnimationsEnabled);
        sb.append(" showNotificationShelf=");
        sb.append(this.mShowNotificationShelf);
        sb.append(" indexOfFirstViewInShelf=");
        sb.append(this.mIndexOfFirstViewInShelf);
        sb.append(" mRecordSetTransitionYWay=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.mRecordSetTransitionYWay, ')');
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateAppearance() {
        /*
            Method dump skipped, instructions count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.NotificationShelf.updateAppearance():void");
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final void updateBackgroundColors() {
        super.updateBackgroundColors();
        ColorUpdateLogger colorUpdateLogger = ColorUpdateLogger.getInstance();
        if (colorUpdateLogger != null) {
            colorUpdateLogger.logEvent("Shelf.updateBackgroundColors()", "normalBgColor=" + ColorUtilKt.hexColorString(Integer.valueOf(getNormalBgColor())) + " background=" + this.mBackgroundNormal.toDumpString());
        }
    }

    public final void updateCornerRoundnessOnScroll(ActivatableNotificationView activatableNotificationView, float f, float f2) {
        boolean z = !this.mAmbientState.isOnKeyguard() && !this.mAmbientState.mShadeExpanded && (activatableNotificationView instanceof ExpandableNotificationRow) && ((ExpandableNotificationRow) activatableNotificationView).mIsHeadsUp;
        AmbientState ambientState = this.mAmbientState;
        boolean z2 = ambientState.mShadeExpanded && activatableNotificationView == ambientState.getTrackedHeadsUpRow();
        if (f >= f2 || this.mRoundnessManager.mCurrentRoundables.contains(activatableNotificationView) || z || z2) {
            return;
        }
        AmbientState ambientState2 = this.mAmbientState;
        if (ambientState2.mPulsing || ambientState2.mDozing) {
            return;
        }
        float actualHeight = activatableNotificationView.getActualHeight() + f;
        float expansionFraction = this.mAmbientState.getExpansionFraction() * this.mCornerAnimationDistance;
        float f3 = f2 - expansionFraction;
        float fSaturate = 0.0f;
        float fSaturate2 = (f < f3 || expansionFraction == 0.0f) ? 0.0f : MathUtils.saturate((f - f3) / expansionFraction);
        SourceType sourceType = SHELF_SCROLL;
        activatableNotificationView.requestTopRoundness(fSaturate2, sourceType, false);
        if (actualHeight >= f3 && expansionFraction != 0.0f) {
            fSaturate = MathUtils.saturate((actualHeight - f3) / expansionFraction);
        }
        activatableNotificationView.requestBottomRoundness(fSaturate, sourceType, false);
    }

    public final void updateInteractiveness() {
        boolean z = this.mCanInteract && this.mHasItemsInStableShelf;
        this.mInteractive = z;
        setClickable(z);
        setFocusable(this.mInteractive);
        setImportantForAccessibility(this.mInteractive ? 1 : 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int updateNotificationClipHeight(com.android.systemui.statusbar.notification.row.ExpandableView r7, float r8, int r9) {
        /*
            r6 = this;
            float r0 = r7.getTranslationY()
            int r1 = r7.getActualHeight()
            float r1 = (float) r1
            float r0 = r0 + r1
            boolean r1 = r7.isPinned()
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L18
            boolean r1 = r7.isHeadsUpAnimatingAway()
            if (r1 == 0) goto L3d
        L18:
            com.android.systemui.statusbar.notification.stack.AmbientState r1 = r6.mAmbientState
            r1.getClass()
            boolean r4 = r7 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
            if (r4 == 0) goto L3f
            r4 = r7
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r4 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r4
            java.lang.String r4 = r4.getKey()
            com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository r5 = r1.mHeadsUpRepository
            boolean r4 = r5.isHeadsUpEntry(r4)
            boolean r5 = r1.mPulsing
            if (r5 == 0) goto L36
            if (r4 == 0) goto L36
            r4 = r2
            goto L37
        L36:
            r4 = r3
        L37:
            boolean r1 = r1.mDozing
            if (r1 == 0) goto L3f
            if (r4 != 0) goto L3f
        L3d:
            r1 = r3
            goto L40
        L3f:
            r1 = r2
        L40:
            com.android.systemui.statusbar.notification.stack.AmbientState r4 = r6.mAmbientState
            boolean r4 = r4.isPulseExpanding()
            if (r4 == 0) goto L4d
            if (r9 != 0) goto L4b
            goto L51
        L4b:
            r2 = r3
            goto L51
        L4d:
            boolean r2 = r7.showingPulsing()
        L51:
            if (r1 != 0) goto L69
            int r9 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r9 <= 0) goto L66
            if (r2 != 0) goto L66
            boolean r9 = r6.mEnableNotificationClipping
            if (r9 == 0) goto L61
            float r8 = r0 - r8
            int r8 = (int) r8
            goto L62
        L61:
            r8 = r3
        L62:
            r7.setClipBottomAmount(r8)
            goto L69
        L66:
            r7.setClipBottomAmount(r3)
        L69:
            if (r2 == 0) goto L72
            float r6 = r6.getTranslationY()
            float r0 = r0 - r6
            int r6 = (int) r0
            return r6
        L72:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.NotificationShelf.updateNotificationClipHeight(com.android.systemui.statusbar.notification.row.ExpandableView, float, int):int");
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void updateRadii(float f, float f2, float[] fArr) {
        super.updateRadii(f, f2, fArr);
    }

    public final void updateResources$1() throws Resources.NotFoundException {
        Resources resources = getResources();
        SystemBarUtils.getStatusBarHeight(((FrameLayout) this).mContext);
        this.mPaddingBetweenElements = resources.getDimensionPixelSize(R.dimen.notification_divider_height);
        this.mMaxIconsOnLockscreen = resources.getInteger(R.integer.max_notif_icons_on_lockscreen);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.notification_shelf_height);
        if (dimensionPixelOffset != layoutParams.height) {
            layoutParams.height = dimensionPixelOffset;
            setLayoutParams(layoutParams);
        }
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R.dimen.shelf_icon_container_padding);
        this.mShelfIcons.setPadding(dimensionPixelOffset2, 0, dimensionPixelOffset2, 0);
        this.mScrollFastThreshold = resources.getDimensionPixelOffset(R.dimen.scroll_fast_threshold);
        this.mShowNotificationShelf = resources.getBoolean(R.bool.config_showNotificationShelf);
        this.mCornerAnimationDistance = resources.getDimensionPixelSize(R.dimen.notification_corner_animation_distance);
        this.mEnableNotificationClipping = resources.getBoolean(R.bool.notification_enable_clipping);
        this.mDisableNotificationShelfOnKeyguard = resources.getBoolean(R.bool.config_disableNotificationShelfOnKeyguard);
        this.mShelfIcons.setOverrideIconColor(true);
        if (!this.mShowNotificationShelf) {
            setVisibility(8);
        }
        ((OplusShelfExImpl) this.mShelfEx).updateResource();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType, boolean z) {
        super.requestRoundnessReset(sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType, boolean z) {
        return super.requestRoundness(f, f2, sourceType, z);
    }

    public NotificationShelf(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mAnimationsEnabled = true;
        this.mClipRect = new Rect();
        this.mIndexOfFirstViewInShelf = -1;
        this.mActualWidth = -1.0f;
    }
}
