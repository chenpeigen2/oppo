package com.android.wm.shell.bubbles;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.WindowManager;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconNormalizer;
import com.android.wm.shell.bubbles.BubbleStackView;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.BubbleDropTargetBoundsProvider;
import com.android.wm.shell.shared.bubbles.DeviceConfig;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class BubblePositioner implements BubbleDropTargetBoundsProvider {
    private static final float EXPANDED_VIEW_SMALL_TABLET_WIDTH_PERCENT = 0.72f;
    public static final float FLYOUT_MAX_WIDTH_PERCENT = 0.6f;
    public static final float FLYOUT_MAX_WIDTH_PERCENT_LARGE_SCREEN = 0.3f;
    public static final int MAX_HEIGHT = -1;
    public static final int NUM_VISIBLE_WHEN_RESTING = 2;
    private int mBarDropTargetHeight;
    private int mBarDropTargetWidth;
    private int mBarExpViewDropTargetHeight;
    private int mBarExpViewDropTargetPaddingBottom;
    private int mBarExpViewDropTargetWidth;
    private BubbleBarLocation mBubbleBarLocation;
    private int mBubbleBarTopOnScreen;
    private int mBubbleElevation;
    private int mBubbleOffscreenAmount;
    private int mBubblePaddingTop;
    private int mBubbleSize;
    private Context mContext;
    private float mCornerRadius;
    private int mDefaultMaxBubbles;
    private DeviceConfig mDeviceConfig;
    private int mExpandedViewBubbleBarWidth;
    private int mExpandedViewLargeScreenInsetClosestEdge;
    private int mExpandedViewLargeScreenInsetFurthestEdge;
    private int mExpandedViewLargeScreenWidth;
    private int mExpandedViewMinHeight;
    private int mExpandedViewPadding;
    private int mImeHeight;
    private boolean mImeVisible;
    private Insets mInsets;
    private int mManageButtonHeight;
    private int mManageButtonHeightIncludingMargins;
    private int mMaxBubbles;
    private int mMinimumFlyoutWidthLargeScreen;
    private int mOverflowHeight;
    private int mOverflowWidth;
    private boolean mPendingBubbleBarTopOnScreenUpdate;
    private int mPointerHeight;
    private int mPointerMargin;
    private int mPointerOverlap;
    private int mPointerWidth;
    private Rect mPositionRect;
    private PointF mRestingStackPosition;
    private Rect mScreenRect;
    private boolean mShowingInBubbleBar;
    private int mSpacingBetweenBubbles;
    private int mStackOffset;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public enum StackPinnedEdge {
        LEFT,
        RIGHT
    }

    public BubblePositioner(Context context, DeviceConfig deviceConfig) {
        this.mBubbleBarLocation = BubbleBarLocation.DEFAULT;
        this.mPendingBubbleBarTopOnScreenUpdate = false;
        this.mContext = context;
        this.mDeviceConfig = deviceConfig;
        update(deviceConfig);
    }

    private int calculateMaxBubbles() {
        int iMin = Math.min(this.mPositionRect.width(), this.mPositionRect.height()) - (showBubblesVertically() ? 0 : this.mExpandedViewPadding * 2);
        int i = this.mBubbleSize;
        int i2 = (iMin - i) / (i + this.mSpacingBetweenBubbles);
        int i3 = this.mDefaultMaxBubbles;
        return i2 < i3 ? i2 : i3;
    }

    private int getBubbleBarExpandedViewHeight() {
        return ((Math.min(this.mScreenRect.width(), this.mScreenRect.height()) - (this.mScreenRect.height() - getExpandedViewBottomForBubbleBar())) - this.mInsets.top) - this.mExpandedViewPadding;
    }

    private float getBubbleRowStart(BubbleStackView.StackViewState stackViewState) {
        float fCenterY;
        float expandedStackSize = getExpandedStackSize(stackViewState.numberOfBubbles);
        if (areBubblesBottomAligned()) {
            float expandedViewHeightForLargeScreen = getExpandedViewHeightForLargeScreen();
            int i = this.mScreenRect.bottom;
            Insets insets = this.mInsets;
            fCenterY = (((i - Math.max(insets.bottom, insets.top)) - this.mManageButtonHeight) - this.mPointerWidth) - (expandedViewHeightForLargeScreen / 2.0f);
        } else {
            boolean zShowBubblesVertically = showBubblesVertically();
            Rect rect = this.mPositionRect;
            fCenterY = zShowBubblesVertically ? rect.centerY() : rect.centerX();
        }
        return fCenterY - (expandedStackSize / 2.0f);
    }

    private float getExpandedBubbleYForIme(int i, BubbleStackView.StackViewState stackViewState) {
        float f = getAvailableRect().top + this.mExpandedViewPadding;
        if (!showBubblesVertically()) {
            return f;
        }
        float imeHeight = this.mScreenRect.bottom - ((this.mSpacingBetweenBubbles * 2) + (getImeHeight() + this.mInsets.bottom));
        float expandedStackSize = getExpandedStackSize(stackViewState.numberOfBubbles);
        float bubbleRowStart = getBubbleRowStart(stackViewState);
        float f2 = expandedStackSize + bubbleRowStart;
        if (f2 > imeHeight) {
            float f3 = bubbleRowStart - (f2 - imeHeight);
            float fMax = Math.max(f3, f);
            if (f3 < f) {
                float expandedStackSize2 = getExpandedStackSize(stackViewState.numberOfBubbles - 1);
                boolean zShowBubblesVertically = showBubblesVertically();
                Rect rect = this.mPositionRect;
                float fCenterY = zShowBubblesVertically ? rect.centerY() : rect.centerX();
                float f4 = expandedStackSize2 / 2.0f;
                bubbleRowStart = (fCenterY - f4) - ((fCenterY + f4) - imeHeight);
            } else {
                bubbleRowStart = fMax;
            }
        }
        int i2 = stackViewState.selectedIndex;
        int i3 = this.mBubbleSize;
        int i4 = this.mSpacingBetweenBubbles;
        if (((i3 + i4) * i2) + bubbleRowStart >= f) {
            f = bubbleRowStart;
        }
        return f + ((i3 + i4) * i);
    }

    private int getExpandedStackSize(int i) {
        return ((i - 1) * this.mSpacingBetweenBubbles) + (this.mBubbleSize * i);
    }

    private int getExpandedViewLargeScreenInsetFurthestEdge(boolean z) {
        return (z && this.mDeviceConfig.isLargeScreen()) ? (this.mScreenRect.width() - this.mExpandedViewLargeScreenInsetClosestEdge) - this.mOverflowWidth : this.mExpandedViewLargeScreenInsetFurthestEdge;
    }

    public boolean areBubblesBottomAligned() {
        return (!isLargeScreen() || this.mDeviceConfig.isSmallTablet() || isLandscape()) ? false : true;
    }

    public void dump(PrintWriter printWriter) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("BubblePositioner state:", "  mScreenRect= ", printWriter);
        sbM.append(this.mScreenRect);
        printWriter.println(sbM.toString());
        printWriter.println("  mPositionRect= " + this.mPositionRect);
        printWriter.println("  mInsets= " + this.mInsets);
        StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mImeVisible= "), this.mImeVisible, printWriter, "  mImeHeight= "), this.mImeHeight, printWriter, "  mMaxBubbles= "), this.mMaxBubbles, printWriter, "  mRestingStackPosition= ");
        sbM2.append(this.mRestingStackPosition);
        printWriter.println(sbM2.toString());
        StringBuilder sbM3 = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mShowingInBubbleBar= "), this.mShowingInBubbleBar, printWriter, "  mBubbleBarLocation= ");
        sbM3.append(this.mBubbleBarLocation);
        printWriter.println(sbM3.toString());
        printWriter.println("  mBubbleBarTopOnScreen= " + this.mBubbleBarTopOnScreen);
        printWriter.println();
    }

    public RectF getAllowableStackPositionRegion(int i) {
        RectF rectF = new RectF(getAvailableRect());
        int imeHeight = getImeHeight();
        int i2 = this.mBubblePaddingTop;
        if (i > 1) {
            i2 += this.mStackOffset;
        }
        float f = i2;
        rectF.left = rectF.left - this.mBubbleOffscreenAmount;
        rectF.top += this.mBubblePaddingTop;
        float f2 = rectF.right;
        int i3 = this.mBubbleSize;
        rectF.right = f2 + (r3 - i3);
        rectF.bottom -= (imeHeight + f) + i3;
        return rectF;
    }

    public Rect getAvailableRect() {
        return this.mPositionRect;
    }

    @Override // com.android.wm.shell.shared.bubbles.BubbleDropTargetBoundsProvider
    public Rect getBarDropTargetBounds(boolean z) {
        Rect bubbleBarExpandedViewDropTargetBounds = getBubbleBarExpandedViewDropTargetBounds(z);
        int bubbleBarTopOnScreen = getBubbleBarTopOnScreen();
        bubbleBarExpandedViewDropTargetBounds.top = bubbleBarTopOnScreen;
        bubbleBarExpandedViewDropTargetBounds.bottom = bubbleBarTopOnScreen + this.mBarDropTargetHeight;
        if (z) {
            bubbleBarExpandedViewDropTargetBounds.right = bubbleBarExpandedViewDropTargetBounds.left + this.mBarDropTargetWidth;
            return bubbleBarExpandedViewDropTargetBounds;
        }
        bubbleBarExpandedViewDropTargetBounds.left = bubbleBarExpandedViewDropTargetBounds.right - this.mBarDropTargetWidth;
        return bubbleBarExpandedViewDropTargetBounds;
    }

    public void getBubbleBarExpandedViewBounds(boolean z, boolean z2, Rect rect) {
        int bubbleBarExpandedViewPadding = getBubbleBarExpandedViewPadding();
        int expandedViewWidthForBubbleBar = getExpandedViewWidthForBubbleBar(z2);
        int expandedViewHeightForBubbleBar = getExpandedViewHeightForBubbleBar(z2);
        rect.set(0, 0, expandedViewWidthForBubbleBar, expandedViewHeightForBubbleBar);
        rect.offsetTo(z ? getInsets().left + bubbleBarExpandedViewPadding : (getAvailableRect().right - expandedViewWidthForBubbleBar) - bubbleBarExpandedViewPadding, getExpandedViewBottomForBubbleBar() - expandedViewHeightForBubbleBar);
    }

    @Override // com.android.wm.shell.shared.bubbles.BubbleDropTargetBoundsProvider
    public Rect getBubbleBarExpandedViewDropTargetBounds(boolean z) {
        Rect rect = new Rect();
        getBubbleBarExpandedViewBounds(z, false, rect);
        if (z) {
            rect.right = rect.left + this.mBarExpViewDropTargetWidth;
        } else {
            rect.left = rect.right - this.mBarExpViewDropTargetWidth;
        }
        int i = this.mScreenRect.bottom - this.mBarExpViewDropTargetPaddingBottom;
        rect.bottom = i;
        rect.top = i - this.mBarExpViewDropTargetHeight;
        return rect;
    }

    public int getBubbleBarExpandedViewPadding() {
        return this.mExpandedViewPadding;
    }

    public BubbleBarLocation getBubbleBarLocation() {
        return this.mBubbleBarLocation;
    }

    public int getBubbleBarTopFromScreenBottom() {
        return getScreenRect().bottom - getBubbleBarTopOnScreen();
    }

    public int getBubbleBarTopOnScreen() {
        return this.mBubbleBarTopOnScreen;
    }

    public int getBubbleElevation() {
        return this.mBubbleElevation;
    }

    public int getBubblePaddingTop() {
        return this.mBubblePaddingTop;
    }

    public int getBubbleSize() {
        return this.mBubbleSize;
    }

    public float getCornerRadius() {
        return this.mCornerRadius;
    }

    public DeviceConfig getCurrentConfig() {
        return this.mDeviceConfig;
    }

    public PointF getDefaultStartPosition(boolean z) {
        DeviceConfig deviceConfig = this.mDeviceConfig;
        return getStartPosition(z ? deviceConfig.isRtl() : !deviceConfig.isRtl() ? StackPinnedEdge.LEFT : StackPinnedEdge.RIGHT);
    }

    public PointF getExpandedBubbleXY(int i, BubbleStackView.StackViewState stackViewState) {
        float f;
        float f2;
        boolean zShowBubblesVertically = showBubblesVertically();
        if (!zShowBubblesVertically && this.mDeviceConfig.isRtl()) {
            i = (stackViewState.numberOfBubbles - 1) - i;
        }
        float f3 = (this.mBubbleSize + this.mSpacingBetweenBubbles) * i;
        float bubbleRowStart = getBubbleRowStart(stackViewState);
        if (zShowBubblesVertically) {
            f2 = bubbleRowStart + f3;
            int i2 = this.mDeviceConfig.isLargeScreen() ? (this.mExpandedViewLargeScreenInsetClosestEdge - this.mExpandedViewPadding) - this.mBubbleSize : this.mPositionRect.left;
            boolean zIsLargeScreen = this.mDeviceConfig.isLargeScreen();
            Rect rect = this.mPositionRect;
            f = stackViewState.onLeft ? i2 : zIsLargeScreen ? (rect.right - r3) + this.mExpandedViewPadding : rect.right - this.mBubbleSize;
        } else {
            f = f3 + bubbleRowStart;
            f2 = this.mPositionRect.top + this.mExpandedViewPadding;
        }
        return (zShowBubblesVertically && this.mImeVisible) ? new PointF(f, getExpandedBubbleYForIme(i, stackViewState)) : new PointF(f, f2);
    }

    public int getExpandedViewBottomForBubbleBar() {
        return this.mBubbleBarTopOnScreen - this.mExpandedViewPadding;
    }

    public int[] getExpandedViewContainerPadding(boolean z, boolean z2) {
        int pointerSize = getPointerSize();
        int expandedViewLargeScreenInsetFurthestEdge = getExpandedViewLargeScreenInsetFurthestEdge(z2);
        int[] iArr = new int[4];
        if (this.mDeviceConfig.isLargeScreen()) {
            iArr[0] = z ? this.mExpandedViewLargeScreenInsetClosestEdge - pointerSize : expandedViewLargeScreenInsetFurthestEdge;
            iArr[1] = 0;
            if (!z) {
                expandedViewLargeScreenInsetFurthestEdge = this.mExpandedViewLargeScreenInsetClosestEdge - pointerSize;
            }
            iArr[2] = expandedViewLargeScreenInsetFurthestEdge;
            iArr[3] = z2 ? this.mExpandedViewPadding : 0;
            return iArr;
        }
        Insets insets = this.mInsets;
        int i = insets.left;
        int i2 = this.mExpandedViewPadding;
        int iWidth = i + i2;
        int iWidth2 = insets.right + i2;
        if (showBubblesVertically()) {
            int i3 = this.mBubbleSize;
            if (z) {
                iWidth += i3 - pointerSize;
                iWidth2 += z2 ? (this.mPositionRect.width() - iWidth) - this.mOverflowWidth : 0;
            } else {
                iWidth2 += i3 - pointerSize;
                iWidth += z2 ? (this.mPositionRect.width() - iWidth2) - this.mOverflowWidth : 0;
            }
        }
        iArr[0] = iWidth;
        iArr[1] = showBubblesVertically() ? 0 : this.mPointerMargin;
        iArr[2] = iWidth2;
        iArr[3] = 0;
        return iArr;
    }

    public float getExpandedViewHeight(BubbleViewProvider bubbleViewProvider) {
        boolean z = bubbleViewProvider == null || BubbleOverflow.KEY.equals(bubbleViewProvider.getKey());
        if (z && showBubblesVertically() && !this.mDeviceConfig.isLargeScreen()) {
            return -1.0f;
        }
        float fMax = Math.max(z ? this.mOverflowHeight : ((Bubble) bubbleViewProvider).getDesiredHeight(this.mContext), this.mExpandedViewMinHeight);
        if (fMax > getMaxExpandedViewHeight(z)) {
            return -1.0f;
        }
        return fMax;
    }

    public int getExpandedViewHeightForBubbleBar(boolean z) {
        return z ? this.mOverflowHeight : getBubbleBarExpandedViewHeight();
    }

    public int getExpandedViewHeightForLargeScreen() {
        Insets insets = this.mInsets;
        return (((Math.min(getScreenRect().height(), getScreenRect().width()) - (Math.max(insets.top, insets.bottom) * 2)) - this.mManageButtonHeight) - this.mPointerWidth) - (this.mExpandedViewPadding * 2);
    }

    public int getExpandedViewWidthForBubbleBar(boolean z) {
        return z ? this.mOverflowWidth : this.mExpandedViewBubbleBarWidth;
    }

    public float getExpandedViewY(BubbleViewProvider bubbleViewProvider, float f) {
        boolean z = bubbleViewProvider == null || BubbleOverflow.KEY.equals(bubbleViewProvider.getKey());
        float expandedViewHeight = getExpandedViewHeight(bubbleViewProvider);
        int expandedViewYTopAligned = getExpandedViewYTopAligned();
        int i = z ? this.mExpandedViewPadding : this.mManageButtonHeightIncludingMargins;
        if (areBubblesBottomAligned() && expandedViewHeight == -1.0f) {
            return ((this.mPositionRect.bottom - i) - getExpandedViewHeightForLargeScreen()) - this.mPointerWidth;
        }
        if (!showBubblesVertically() || expandedViewHeight == -1.0f) {
            return expandedViewYTopAligned;
        }
        float pointerPosition = getPointerPosition(f);
        float f2 = expandedViewHeight / 2.0f;
        float f3 = pointerPosition + f2 + i;
        float f4 = pointerPosition - f2;
        Rect rect = this.mPositionRect;
        int i2 = rect.top;
        return (f4 <= ((float) i2) || ((float) rect.bottom) <= f3) ? f4 <= ((float) i2) ? expandedViewYTopAligned : ((rect.bottom - i) - expandedViewHeight) - this.mPointerWidth : (pointerPosition - this.mPointerWidth) - f2;
    }

    public int getExpandedViewYTopAligned() {
        int i;
        int i2;
        int i3 = getAvailableRect().top;
        if (showBubblesVertically()) {
            i = i3 - this.mPointerWidth;
            i2 = this.mExpandedViewPadding;
        } else {
            i = i3 + this.mBubbleSize;
            i2 = this.mPointerMargin;
        }
        return i + i2;
    }

    public int getImeHeight() {
        if (this.mImeVisible) {
            return this.mImeHeight;
        }
        return 0;
    }

    public int getImeTop() {
        if (this.mImeVisible) {
            return (getScreenRect().bottom - getImeHeight()) - getInsets().bottom;
        }
        return 0;
    }

    public Insets getInsets() {
        return this.mInsets;
    }

    public int getLargestAvailableRectOffset() {
        return Math.max(getAvailableRect().left - getScreenRect().left, Math.max(getAvailableRect().top - getScreenRect().top, Math.max(getScreenRect().right - getAvailableRect().right, getScreenRect().bottom - getAvailableRect().bottom)));
    }

    public int getMaxBubbles() {
        return this.mMaxBubbles;
    }

    public int getMaxExpandedViewHeight(boolean z) {
        if (this.mDeviceConfig.isLargeScreen() && !this.mDeviceConfig.isSmallTablet() && !z) {
            return getExpandedViewHeightForLargeScreen();
        }
        int expandedViewYTopAligned = getExpandedViewYTopAligned() - getInsets().top;
        int i = showBubblesVertically() ? 0 : this.mPointerHeight;
        return (((getAvailableRect().height() - expandedViewYTopAligned) - i) - (showBubblesVertically() ? this.mPointerWidth : this.mPointerHeight + this.mPointerMargin)) - (z ? this.mExpandedViewPadding : this.mManageButtonHeightIncludingMargins);
    }

    public float getMaxFlyoutSize() {
        boolean zIsLargeScreen = isLargeScreen();
        Rect rect = this.mScreenRect;
        return zIsLargeScreen ? Math.max(rect.width() * 0.3f, this.mMinimumFlyoutWidthLargeScreen) : rect.width() * 0.6f;
    }

    public Rect getNavBarGestureZone() throws Resources.NotFoundException {
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.notification_right_icon_big_margin_top);
        Rect screenRect = getScreenRect();
        int i = screenRect.left;
        int i2 = screenRect.bottom;
        return new Rect(i, i2 - dimensionPixelSize, screenRect.right, i2);
    }

    public float getPointerPosition(float f) {
        return showBubblesVertically() ? (getBubbleSize() / 2.0f) + f : ((Math.round(IconNormalizer.ICON_VISIBLE_AREA_FACTOR * getBubbleSize()) / 2.0f) + f) - this.mPointerWidth;
    }

    public int getPointerSize() {
        return this.mPointerHeight - this.mPointerOverlap;
    }

    public PointF getRestingPosition() {
        PointF pointF = this.mRestingStackPosition;
        return pointF == null ? getDefaultStartPosition() : pointF;
    }

    public Rect getScreenRect() {
        return this.mScreenRect;
    }

    public int getStackOffScreenAmount() {
        return this.mBubbleOffscreenAmount;
    }

    public int getStackOffset() {
        return this.mStackOffset;
    }

    public PointF getStartPosition(StackPinnedEdge stackPinnedEdge) {
        RectF allowableStackPositionRegion = getAllowableStackPositionRegion(1);
        if (isLargeScreen()) {
            return new BubbleStackView.RelativeStackPosition(stackPinnedEdge == StackPinnedEdge.LEFT, ((this.mScreenRect.height() / 2.0f) - (this.mBubbleSize / 2.0f)) / this.mScreenRect.height()).getAbsolutePositionInRegion(allowableStackPositionRegion);
        }
        return new BubbleStackView.RelativeStackPosition(stackPinnedEdge == StackPinnedEdge.LEFT, this.mContext.getResources().getDimensionPixelOffset(com.android.wm.shell.R.dimen.bubble_stack_starting_offset_y) / this.mPositionRect.height()).getAbsolutePositionInRegion(allowableStackPositionRegion);
    }

    public int getTaskViewContentWidth(boolean z) {
        int[] expandedViewContainerPadding = getExpandedViewContainerPadding(z, false);
        return ((this.mScreenRect.width() - expandedViewContainerPadding[0]) - expandedViewContainerPadding[2]) - (showBubblesVertically() ? getPointerSize() : 0);
    }

    public void getTaskViewRestBounds(Rect rect) {
        if (isShowingInBubbleBar()) {
            getBubbleBarExpandedViewBounds(isBubbleBarOnLeft(), false, rect);
            return;
        }
        int expandedViewYTopAligned = getExpandedViewYTopAligned();
        int taskViewContentWidth = getTaskViewContentWidth(false);
        int maxExpandedViewHeight = getMaxExpandedViewHeight(false);
        int i = getExpandedViewContainerPadding(false, false)[0];
        rect.set(i, expandedViewYTopAligned, taskViewContentWidth + i, maxExpandedViewHeight + expandedViewYTopAligned);
    }

    public float getZTranslation(int i, boolean z, boolean z2) {
        if (z) {
            return 0.0f;
        }
        if (z2) {
            return getMaxBubbles() - i;
        }
        if (i < 2) {
            return (getMaxBubbles() * this.mBubbleElevation) - i;
        }
        return 0.0f;
    }

    public boolean hasUserModifiedDefaultPosition() {
        PointF defaultStartPosition = getDefaultStartPosition();
        PointF pointF = this.mRestingStackPosition;
        return (pointF == null || pointF.equals(defaultStartPosition)) ? false : true;
    }

    public boolean isBubbleBarOnLeft() {
        return this.mBubbleBarLocation.isOnLeft(this.mDeviceConfig.isRtl());
    }

    public boolean isImeVisible() {
        return this.mImeVisible;
    }

    public boolean isLandscape() {
        return this.mDeviceConfig.isLandscape();
    }

    public boolean isLargeScreen() {
        return this.mDeviceConfig.isLargeScreen();
    }

    public boolean isPendingBubbleBarTopOnScreenUpdate() {
        return this.mPendingBubbleBarTopOnScreenUpdate && isShowingInBubbleBar();
    }

    public boolean isShowingInBubbleBar() {
        return this.mShowingInBubbleBar;
    }

    public boolean isStackOnLeft(PointF pointF) {
        if (pointF == null) {
            pointF = getRestingPosition();
        }
        return (this.mBubbleSize / 2) + ((int) pointF.x) < this.mScreenRect.width() / 2;
    }

    public void setBubbleBarLocation(BubbleBarLocation bubbleBarLocation) {
        this.mBubbleBarLocation = bubbleBarLocation;
    }

    public void setImeVisible(boolean z, int i) {
        this.mImeVisible = z;
        this.mImeHeight = z ? Math.max(i - getInsets().bottom, 0) : 0;
    }

    public void setRestingPosition(PointF pointF) {
        PointF pointF2 = this.mRestingStackPosition;
        if (pointF2 == null) {
            this.mRestingStackPosition = new PointF(pointF);
        } else {
            pointF2.set(pointF);
        }
    }

    public void setShowingInBubbleBar(boolean z) {
        this.mShowingInBubbleBar = z;
    }

    public boolean showBubblesVertically() {
        return isLandscape() || this.mDeviceConfig.isLargeScreen();
    }

    public void update(DeviceConfig deviceConfig) {
        this.mDeviceConfig = deviceConfig;
        BubbleLog.d("BubblePositioner.update() insets=%s largeScreen=%b smallTablet=%b isBubbleBar=%b bounds=%s", deviceConfig.getInsets(), Boolean.valueOf(deviceConfig.isLargeScreen()), Boolean.valueOf(deviceConfig.isSmallTablet()), Boolean.valueOf(this.mShowingInBubbleBar), deviceConfig.getWindowBounds());
        updateInternal(deviceConfig.getInsets(), deviceConfig.getWindowBounds());
        this.mPendingBubbleBarTopOnScreenUpdate = isShowingInBubbleBar();
    }

    public void updateBubbleBarTopOnScreen(int i) {
        this.mBubbleBarTopOnScreen = getScreenRect().bottom - i;
        this.mPendingBubbleBarTopOnScreenUpdate = false;
    }

    public void updateInternal(Insets insets, Rect rect) throws Resources.NotFoundException {
        Rect rect2;
        BubbleStackView.RelativeStackPosition relativeStackPosition = (this.mRestingStackPosition == null || (rect2 = this.mScreenRect) == null || rect2.equals(rect)) ? null : new BubbleStackView.RelativeStackPosition(getRestingPosition(), getAllowableStackPositionRegion(1));
        this.mInsets = insets;
        this.mScreenRect = new Rect(rect);
        Rect rect3 = new Rect(rect);
        this.mPositionRect = rect3;
        int i = rect3.left;
        Insets insets2 = this.mInsets;
        rect3.left = i + insets2.left;
        rect3.top += insets2.top;
        rect3.right -= insets2.right;
        rect3.bottom -= insets2.bottom;
        Resources resources = this.mContext.getResources();
        this.mBubbleSize = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_size);
        this.mSpacingBetweenBubbles = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_spacing);
        this.mDefaultMaxBubbles = resources.getInteger(com.android.wm.shell.R.integer.bubbles_max_rendered);
        this.mExpandedViewPadding = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_expanded_view_padding);
        this.mBubblePaddingTop = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_padding_top);
        this.mBubbleOffscreenAmount = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_stack_offscreen);
        this.mStackOffset = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_stack_offset);
        this.mBubbleElevation = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_elevation);
        if (this.mShowingInBubbleBar) {
            this.mCornerRadius = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_bar_expanded_view_corner_radius);
        } else if (ScreenDecorationsUtils.supportsRoundedCornersOnWindows(resources)) {
            TypedArray typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(new int[]{R.attr.dialogCornerRadius});
            this.mCornerRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.mCornerRadius = 0.0f;
        }
        this.mExpandedViewBubbleBarWidth = Math.min(resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_bar_expanded_view_width), this.mPositionRect.width() - (this.mExpandedViewPadding * 2));
        this.mBarExpViewDropTargetWidth = resources.getDimensionPixelSize(com.android.wm.shell.shared.R.dimen.drop_target_expanded_view_width);
        this.mBarExpViewDropTargetHeight = resources.getDimensionPixelSize(com.android.wm.shell.shared.R.dimen.drop_target_expanded_view_height);
        this.mBarExpViewDropTargetPaddingBottom = resources.getDimensionPixelSize(com.android.wm.shell.shared.R.dimen.drop_target_expanded_view_padding_bottom);
        this.mBarDropTargetWidth = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_bar_drop_target_width);
        this.mBarDropTargetHeight = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_bar_drop_target_height);
        if (this.mShowingInBubbleBar) {
            this.mExpandedViewLargeScreenWidth = this.mExpandedViewBubbleBarWidth;
        } else if (this.mDeviceConfig.isSmallTablet()) {
            this.mExpandedViewLargeScreenWidth = (int) (rect.width() * EXPANDED_VIEW_SMALL_TABLET_WIDTH_PERCENT);
        } else {
            this.mExpandedViewLargeScreenWidth = Math.min(resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_expanded_view_largescreen_width), rect.width() - (resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_expanded_view_largescreen_landscape_padding) * 2));
        }
        if (!this.mDeviceConfig.isLargeScreen()) {
            int i2 = this.mExpandedViewPadding;
            this.mExpandedViewLargeScreenInsetClosestEdge = i2;
            this.mExpandedViewLargeScreenInsetFurthestEdge = i2;
        } else if (this.mDeviceConfig.isSmallTablet()) {
            int iWidth = (rect.width() - this.mExpandedViewLargeScreenWidth) / 2;
            this.mExpandedViewLargeScreenInsetClosestEdge = iWidth;
            this.mExpandedViewLargeScreenInsetFurthestEdge = iWidth;
        } else {
            this.mExpandedViewLargeScreenInsetClosestEdge = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_expanded_view_largescreen_landscape_padding);
            this.mExpandedViewLargeScreenInsetFurthestEdge = (rect.width() - this.mExpandedViewLargeScreenInsetClosestEdge) - this.mExpandedViewLargeScreenWidth;
        }
        this.mOverflowWidth = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_expanded_view_overflow_width);
        this.mPointerWidth = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_pointer_width);
        this.mPointerHeight = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_pointer_height);
        this.mPointerMargin = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_pointer_margin);
        this.mPointerOverlap = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_pointer_overlap);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_manage_button_height);
        this.mManageButtonHeight = dimensionPixelSize;
        this.mManageButtonHeightIncludingMargins = (resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_manage_button_margin) * 2) + dimensionPixelSize;
        this.mExpandedViewMinHeight = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_expanded_default_height);
        this.mOverflowHeight = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_overflow_height);
        this.mMinimumFlyoutWidthLargeScreen = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubbles_flyout_min_width_large_screen);
        this.mMaxBubbles = calculateMaxBubbles();
        if (relativeStackPosition != null) {
            this.mRestingStackPosition = relativeStackPosition.getAbsolutePositionInRegion(getAllowableStackPositionRegion(1));
        }
    }

    public BubblePositioner(Context context, WindowManager windowManager) {
        this(context, DeviceConfig.create(context, windowManager));
    }

    public PointF getDefaultStartPosition() {
        return getDefaultStartPosition(false);
    }
}
