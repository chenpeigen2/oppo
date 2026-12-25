package com.android.systemui.statusbar.phone;

import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.statusbar.gesture.StatusBarLongPressGestureDetector;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.util.leak.RotationUtils;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class PhoneStatusBarView extends FrameLayout {
    public int mCutoutSideNudge;
    public View mCutoutSpace;
    public int mDensity;
    public DisplayCutout mDisplayCutout;
    public final Rect mDisplaySize;
    public float mFontScale;
    public HasCornerCutoutFetcher mHasCornerCutoutFetcher;
    public InsetsFetcher mInsetsFetcher;
    public BooleanSupplier mIsStatusBarInteractiveSupplier;
    public PhoneStatusBarViewEx mPhoneStatusBarViewEx;
    public Supplier mPhoneStatusBarViewExFactory;
    public int mRotationOrientation;
    public int mStatusBarHeight;
    public Gefingerpoken mTouchEventHandler;
    public final Region mTouchableRegion;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface HasCornerCutoutFetcher {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface InsetsFetcher {
    }

    public PhoneStatusBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRotationOrientation = -1;
        this.mDisplaySize = new Rect();
        this.mTouchableRegion = Region.obtain();
        this.mCutoutSideNudge = 0;
    }

    @Nullable
    private PhoneStatusBarViewEx getPhoneStatusBarViewEx() {
        Supplier supplier;
        if (this.mPhoneStatusBarViewEx == null && (supplier = this.mPhoneStatusBarViewExFactory) != null) {
            this.mPhoneStatusBarViewEx = (PhoneStatusBarViewEx) supplier.get();
        }
        return this.mPhoneStatusBarViewEx;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        BooleanSupplier booleanSupplier = this.mIsStatusBarInteractiveSupplier;
        if (booleanSupplier == null || booleanSupplier.getAsBoolean()) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        BooleanSupplier booleanSupplier = this.mIsStatusBarInteractiveSupplier;
        if (booleanSupplier != null && !booleanSupplier.getAsBoolean()) {
            return true;
        }
        PhoneStatusBarViewEx phoneStatusBarViewEx = getPhoneStatusBarViewEx();
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (phoneStatusBarViewEx != null) {
            phoneStatusBarViewEx.handleClockTouch(motionEvent);
        }
        if (zDispatchTouchEvent && motionEvent.getAction() == 1) {
            Log.d("PhoneStatusBarView", "the up motion event handled by client, just return");
            return true;
        }
        if (phoneStatusBarViewEx != null) {
            phoneStatusBarViewEx.handleClick(motionEvent);
        }
        return zDispatchTouchEvent;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) throws Resources.NotFoundException {
        if (updateDisplayParameters()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_STATUSBAR, "PhoneStatusBarView", "onApplyWindowInsets updateLayoutForCutout");
            }
            updateStatusBarHeight();
            updateCutoutLocation();
            updateSafeInsets();
            requestLayout();
            PhoneStatusBarViewEx phoneStatusBarViewEx = getPhoneStatusBarViewEx();
            if (phoneStatusBarViewEx != null) {
                phoneStatusBarViewEx.cancelRecoverAlphaMsg();
            }
        }
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        PhoneStatusBarViewEx phoneStatusBarViewEx = getPhoneStatusBarViewEx();
        if (phoneStatusBarViewEx != null) {
            phoneStatusBarViewEx.onAttachedToWindow();
        }
        if (updateDisplayParameters()) {
            updateStatusBarHeight();
            updateCutoutLocation();
            updateSafeInsets();
            if (phoneStatusBarViewEx != null) {
                phoneStatusBarViewEx.updateContentsPadding();
            }
        }
        getViewRootImpl().setForceInvertAllowed(false);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        this.mCutoutSideNudge = getResources().getDimensionPixelSize(R.dimen.display_cutout_margin_consumption);
        updateStatusBarHeight();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_STATUSBAR, "PhoneStatusBarView", "onConfigurationChanged pre update.");
        }
        PhoneStatusBarViewEx phoneStatusBarViewEx = getPhoneStatusBarViewEx();
        boolean z = phoneStatusBarViewEx != null && phoneStatusBarViewEx.updateRTL();
        if (updateDisplayParameters() || z) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_STATUSBAR, "PhoneStatusBarView", "onConfigurationChanged in update.");
            }
            updateStatusBarHeight();
            updateCutoutLocation();
            updateSafeInsets();
            if (phoneStatusBarViewEx != null) {
                phoneStatusBarViewEx.updateContentsPadding();
            }
            requestLayout();
            if (phoneStatusBarViewEx != null) {
                phoneStatusBarViewEx.cancelRecoverAlphaMsg();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PhoneStatusBarViewEx phoneStatusBarViewEx = getPhoneStatusBarViewEx();
        if (phoneStatusBarViewEx != null) {
            phoneStatusBarViewEx.onDetachedFromWindow();
        }
        this.mDisplayCutout = null;
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        this.mCutoutSpace = findViewById(R.id.cutout_space_view);
        this.mCutoutSideNudge = getResources().getDimensionPixelSize(R.dimen.display_cutout_margin_consumption);
        updateStatusBarHeight();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Gefingerpoken gefingerpoken = this.mTouchEventHandler;
        return gefingerpoken != null ? gefingerpoken.onInterceptTouchEvent(motionEvent) : super.onInterceptTouchEvent(motionEvent);
    }

    public final boolean onRequestSendAccessibilityEventInternal(View view, AccessibilityEvent accessibilityEvent) {
        if (!super.onRequestSendAccessibilityEventInternal(view, accessibilityEvent)) {
            return false;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        onInitializeAccessibilityEvent(accessibilityEventObtain);
        dispatchPopulateAccessibilityEvent(accessibilityEventObtain);
        accessibilityEvent.appendRecord(accessibilityEventObtain);
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && !this.mTouchableRegion.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        Gefingerpoken gefingerpoken = this.mTouchEventHandler;
        if (gefingerpoken != null) {
            return gefingerpoken.onTouchEvent(motionEvent);
        }
        Log.w("PhoneStatusBarView", String.format("onTouch: No touch handler provided; eating gesture at (%d,%d)", Integer.valueOf((int) motionEvent.getX()), Integer.valueOf((int) motionEvent.getY())));
        return true;
    }

    public void setHasCornerCutoutFetcher(HasCornerCutoutFetcher hasCornerCutoutFetcher) {
        this.mHasCornerCutoutFetcher = hasCornerCutoutFetcher;
        updateCutoutLocation();
    }

    public void setInsetsFetcher(InsetsFetcher insetsFetcher) {
        this.mInsetsFetcher = insetsFetcher;
        updateSafeInsets();
    }

    public void setIsStatusBarInteractiveSupplier(BooleanSupplier booleanSupplier) {
        this.mIsStatusBarInteractiveSupplier = booleanSupplier;
    }

    public void setLongPressGestureDetector(StatusBarLongPressGestureDetector statusBarLongPressGestureDetector) {
    }

    public void setPhoneStatusBarViewExFactory(@Nullable Supplier<PhoneStatusBarViewEx> supplier) {
        this.mPhoneStatusBarViewExFactory = supplier;
    }

    public void setTouchEventHandler(Gefingerpoken gefingerpoken) {
        this.mTouchEventHandler = gefingerpoken;
    }

    public final void updateCutoutLocation() {
        boolean zCurrentRotationHasCornerCutout;
        if (this.mCutoutSpace == null) {
            return;
        }
        HasCornerCutoutFetcher hasCornerCutoutFetcher = this.mHasCornerCutoutFetcher;
        if (hasCornerCutoutFetcher != null) {
            zCurrentRotationHasCornerCutout = ((StatusBarContentInsetsProviderImpl) ((PhoneStatusBarViewController$1$1) hasCornerCutoutFetcher).$it).currentRotationHasCornerCutout();
        } else {
            Log.e("PhoneStatusBarView", "mHasCornerCutoutFetcher unexpectedly null");
            zCurrentRotationHasCornerCutout = true;
        }
        DisplayCutout displayCutout = this.mDisplayCutout;
        if (displayCutout == null || displayCutout.isEmpty() || zCurrentRotationHasCornerCutout) {
            this.mCutoutSpace.setVisibility(8);
            return;
        }
        this.mCutoutSpace.setVisibility(0);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mCutoutSpace.getLayoutParams();
        Rect boundingRectTop = this.mDisplayCutout.getBoundingRectTop();
        int i = boundingRectTop.left;
        int i2 = this.mCutoutSideNudge;
        boundingRectTop.left = i + i2;
        boundingRectTop.right -= i2;
        layoutParams.width = boundingRectTop.width();
        layoutParams.height = boundingRectTop.height();
    }

    public final boolean updateDisplayParameters() {
        boolean z;
        int exactRotation = RotationUtils.getExactRotation(((FrameLayout) this).mContext);
        if (exactRotation != this.mRotationOrientation) {
            this.mRotationOrientation = exactRotation;
            z = true;
        } else {
            z = false;
        }
        WindowInsets rootWindowInsets = getRootWindowInsets();
        if (rootWindowInsets != null && !Objects.equals(rootWindowInsets.getDisplayCutout(), this.mDisplayCutout)) {
            this.mDisplayCutout = rootWindowInsets.getDisplayCutout();
            z = true;
        }
        Configuration configuration = ((FrameLayout) this).mContext.getResources().getConfiguration();
        Rect maxBounds = configuration.windowConfiguration.getMaxBounds();
        if (!Objects.equals(maxBounds, this.mDisplaySize)) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_STATUSBAR, "PhoneStatusBarView", "newSize = " + maxBounds + ", mDisplaySize = " + this.mDisplaySize);
            }
            this.mDisplaySize.set(maxBounds);
            PhoneStatusBarViewEx phoneStatusBarViewEx = getPhoneStatusBarViewEx();
            if (phoneStatusBarViewEx != null) {
                phoneStatusBarViewEx.updateStableDisplaySize();
            }
            z = true;
        }
        if (this.mDisplayCutout != null && LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_STATUSBAR, "PhoneStatusBarView", "mDisplayCutout = " + this.mDisplayCutout.getBoundingRects() + ", mDisplaySize = " + this.mDisplaySize);
        }
        PhoneStatusBarViewEx phoneStatusBarViewEx2 = getPhoneStatusBarViewEx();
        if (phoneStatusBarViewEx2 != null && phoneStatusBarViewEx2.updateDisplayParameters$1()) {
            z = true;
        }
        int i = configuration.densityDpi;
        if (i != this.mDensity) {
            this.mDensity = i;
            z = true;
        }
        float f = configuration.fontScale;
        if (f == this.mFontScale) {
            return z;
        }
        this.mFontScale = f;
        return true;
    }

    public final void updateLayout() throws Resources.NotFoundException {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_STATUSBAR, "PhoneStatusBarView", "updateLayout.");
        }
        if (updateDisplayParameters()) {
            updateStatusBarHeight();
            updateCutoutLocation();
            updateSafeInsets();
            PhoneStatusBarViewEx phoneStatusBarViewEx = getPhoneStatusBarViewEx();
            if (phoneStatusBarViewEx != null && phoneStatusBarViewEx.shouldRequestLayout()) {
                requestLayout();
            }
            if (phoneStatusBarViewEx != null) {
                phoneStatusBarViewEx.cancelRecoverAlphaMsg();
            }
        }
    }

    public final void updateSafeInsets() {
        if (this.mInsetsFetcher == null) {
            Log.e("PhoneStatusBarView", "mInsetsFetcher unexpectedly null");
            return;
        }
        PhoneStatusBarViewEx phoneStatusBarViewEx = getPhoneStatusBarViewEx();
        if (phoneStatusBarViewEx != null) {
            Pair<Integer, Integer> pairPaddingNeededForCutoutAndRoundedCorner = phoneStatusBarViewEx.paddingNeededForCutoutAndRoundedCorner(this.mDisplayCutout, PhoneStatusBarViewEx.statusBarCornerCutoutMargins(WindowManagerUtils.getWindowManager(((FrameLayout) this).mContext).getCurrentWindowMetrics().getBounds(), this.mDisplayCutout, getDisplay(), this.mRotationOrientation, this.mStatusBarHeight), phoneStatusBarViewEx.getRoundedCornerPadding(), getContext());
            if (this.mDisplaySize != null) {
                phoneStatusBarViewEx.updateSafeInsets(((Integer) pairPaddingNeededForCutoutAndRoundedCorner.first).intValue(), ((Integer) pairPaddingNeededForCutoutAndRoundedCorner.second).intValue(), this.mDisplaySize);
            }
        }
    }

    public final void updateStatusBarHeight() throws Resources.NotFoundException {
        DisplayCutout displayCutout = this.mDisplayCutout;
        int i = displayCutout == null ? 0 : displayCutout.getWaterfallInsets().top;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int statusBarHeight = SystemBarUtils.getStatusBarHeight(((FrameLayout) this).mContext);
        this.mStatusBarHeight = statusBarHeight;
        layoutParams.height = statusBarHeight - i;
        View viewFindViewById = findViewById(R.id.system_icons);
        ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.status_bar_icon_container_height);
        if (layoutParams2.height != dimensionPixelSize) {
            layoutParams2.height = dimensionPixelSize;
            viewFindViewById.setLayoutParams(layoutParams2);
        }
        setLayoutParams(layoutParams);
    }
}
