package com.android.wm.shell.common;

import android.R;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.Size;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.DisplayInfo;
import android.view.InsetsState;
import android.view.WindowInsets;
import com.android.internal.policy.SystemBarUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class DisplayLayout {
    public static final int NAV_BAR_BOTTOM = 4;
    public static final int NAV_BAR_LEFT = 1;
    public static final int NAV_BAR_RIGHT = 2;
    private static final String TAG = "DisplayLayout";

    @Nullable
    private DisplayCutout mCutout;
    private int mDensityDpi;
    private RectF mGlobalBoundsDp;
    private int mHeight;
    private int mRotation;
    private int mUiMode;
    private int mWidth;
    private final Rect mNonDecorInsets = new Rect();
    private final Rect mStableInsets = new Rect();
    private boolean mHasNavigationBar = false;
    private boolean mHasStatusBar = false;
    private int mNavBarFrameHeight = 0;
    private int mTaskbarFrameHeight = 0;
    private int mCaptionBarHeight = 0;
    private boolean mAllowSeamlessRotationDespiteNavBarMoving = false;
    private boolean mNavigationBarCanMove = false;
    private boolean mReverseDefaultRotation = false;
    InsetsState mInsetsState = new InsetsState();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface NavBarPosition {
    }

    public DisplayLayout(@NonNull Context context, @NonNull Display display) {
        int displayId = display.getDisplayId();
        DisplayInfo displayInfo = new DisplayInfo();
        display.getDisplayInfo(displayInfo);
        init(displayInfo, context.getResources(), hasNavigationBar(displayInfo, context, displayId), hasStatusBar(displayId));
    }

    public static void computeNonDecorInsets(InsetsState insetsState, Rect rect, boolean z, @Nullable Rect rect2) {
        int iNavigationBars = z ? WindowInsets.Type.navigationBars() : 0;
        Rect displayFrame = insetsState.getDisplayFrame();
        rect.set(insetsState.calculateInsets(displayFrame, displayFrame, iNavigationBars, true).toRect());
        if (rect2 != null) {
            mergeInsets(rect, rect2);
        }
    }

    private void convertNonDecorInsetsToStableInsets(Resources resources, Rect rect, DisplayCutout displayCutout, boolean z) {
        if (z) {
            rect.top = Math.max(rect.top, SystemBarUtils.getStatusBarHeight(resources, displayCutout));
        }
    }

    public static boolean hasNavigationBar(DisplayInfo displayInfo, Context context, int i) {
        if (i != 0) {
            return (displayInfo.flags & 64) != 0 || ((Settings.Global.getInt(context.getContentResolver(), "force_desktop_mode_on_external_displays", 0) != 0) && !(displayInfo.type == 5 && displayInfo.ownerUid != 1000));
        }
        String str = SystemProperties.get("qemu.hw.mainkeys");
        if ("1".equals(str)) {
            return false;
        }
        if ("0".equals(str)) {
            return true;
        }
        return context.getResources().getBoolean(R.bool.config_wallpaperTopApp);
    }

    public static boolean hasStatusBar(int i) {
        return i == 0;
    }

    private void init(DisplayInfo displayInfo, Resources resources, boolean z, boolean z2) {
        this.mUiMode = resources.getConfiguration().uiMode;
        this.mWidth = displayInfo.logicalWidth;
        this.mHeight = displayInfo.logicalHeight;
        this.mRotation = displayInfo.rotation;
        this.mCutout = displayInfo.displayCutout;
        this.mDensityDpi = displayInfo.logicalDensityDpi;
        this.mGlobalBoundsDp = new RectF();
        this.mHasNavigationBar = z;
        this.mHasStatusBar = z2;
        this.mAllowSeamlessRotationDespiteNavBarMoving = resources.getBoolean(R.bool.config_allowTheaterModeWakeFromMotion);
        this.mNavigationBarCanMove = resources.getBoolean(R.bool.config_strongAuthRequiredOnBoot);
        this.mReverseDefaultRotation = resources.getBoolean(R.bool.config_useAutoSuspend);
        recalcInsets(resources);
    }

    private static void mergeInsets(Rect rect, Rect rect2) {
        rect.left = Math.max(rect.left, rect2.left);
        rect.top = Math.max(rect.top, rect2.top);
        rect.right = Math.max(rect.right, rect2.right);
        rect.bottom = Math.max(rect.bottom, rect2.bottom);
    }

    public static int navigationBarPosition(Resources resources, int i, int i2, int i3) {
        if (i == i2 || !resources.getBoolean(R.bool.config_strongAuthRequiredOnBoot) || i <= i2) {
            return 4;
        }
        return i3 == 1 ? 2 : 1;
    }

    public boolean allowSeamlessRotationDespiteNavBarMoving() {
        return this.mAllowSeamlessRotationDespiteNavBarMoving;
    }

    public int captionBarHeight() {
        return this.mCaptionBarHeight;
    }

    public float density() {
        return this.mDensityDpi * 0.00625f;
    }

    public int densityDpi() {
        return this.mDensityDpi;
    }

    public float dpToPx(Number number) {
        return (number.floatValue() * this.mDensityDpi) / 160.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayLayout)) {
            return false;
        }
        DisplayLayout displayLayout = (DisplayLayout) obj;
        return this.mUiMode == displayLayout.mUiMode && this.mWidth == displayLayout.mWidth && this.mHeight == displayLayout.mHeight && Objects.equals(this.mGlobalBoundsDp, displayLayout.mGlobalBoundsDp) && Objects.equals(this.mCutout, displayLayout.mCutout) && this.mRotation == displayLayout.mRotation && this.mDensityDpi == displayLayout.mDensityDpi && Objects.equals(this.mNonDecorInsets, displayLayout.mNonDecorInsets) && Objects.equals(this.mStableInsets, displayLayout.mStableInsets) && this.mHasNavigationBar == displayLayout.mHasNavigationBar && this.mHasStatusBar == displayLayout.mHasStatusBar && this.mAllowSeamlessRotationDespiteNavBarMoving == displayLayout.mAllowSeamlessRotationDespiteNavBarMoving && this.mNavigationBarCanMove == displayLayout.mNavigationBarCanMove && this.mReverseDefaultRotation == displayLayout.mReverseDefaultRotation && this.mNavBarFrameHeight == displayLayout.mNavBarFrameHeight && this.mTaskbarFrameHeight == displayLayout.mTaskbarFrameHeight && this.mCaptionBarHeight == displayLayout.mCaptionBarHeight && Objects.equals(this.mInsetsState, displayLayout.mInsetsState);
    }

    @Nullable
    public DisplayCutout getDisplayCutout() {
        return this.mCutout;
    }

    public int getNavigationBarFrameHeight(Resources resources, int i, int i2, int i3, InsetsState insetsState) {
        int iNavigationBarPosition = navigationBarPosition(resources, i, i2, i3);
        Rect displayFrame = insetsState.getDisplayFrame();
        Insets insetsCalculateInsets = insetsState.calculateInsets(displayFrame, displayFrame, WindowInsets.Type.navigationBars(), true);
        return iNavigationBarPosition != 1 ? iNavigationBarPosition != 2 ? insetsCalculateInsets.bottom : insetsCalculateInsets.right : insetsCalculateInsets.left;
    }

    public int getOrientation() {
        return this.mWidth > this.mHeight ? 2 : 1;
    }

    public void getStableBounds(Rect rect) {
        rect.set(0, 0, this.mWidth, this.mHeight);
        rect.inset(this.mStableInsets);
    }

    public void getStableBoundsForDesktopMode(Rect rect) {
        getStableBounds(rect);
        int i = this.mNavBarFrameHeight;
        int i2 = this.mTaskbarFrameHeight;
        if (i != i2) {
            rect.bottom = this.mHeight - i2;
        }
    }

    public int getUpsideDownRotation() {
        boolean z = this.mWidth > this.mHeight;
        if (this.mRotation % 2 != 0) {
            z = !z;
        }
        if (z) {
            return this.mReverseDefaultRotation ? 3 : 1;
        }
        return 2;
    }

    public RectF globalBoundsDp() {
        return this.mGlobalBoundsDp;
    }

    public PointF globalDpToLocalPx(Number number, Number number2) {
        return new PointF(dpToPx(Float.valueOf(number.floatValue() - this.mGlobalBoundsDp.left)), dpToPx(Float.valueOf(number2.floatValue() - this.mGlobalBoundsDp.top)));
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mUiMode), Integer.valueOf(this.mWidth), Integer.valueOf(this.mHeight), this.mGlobalBoundsDp, this.mCutout, Integer.valueOf(this.mRotation), Integer.valueOf(this.mDensityDpi), this.mNonDecorInsets, this.mStableInsets, Boolean.valueOf(this.mHasNavigationBar), Boolean.valueOf(this.mHasStatusBar), Integer.valueOf(this.mNavBarFrameHeight), Integer.valueOf(this.mTaskbarFrameHeight), Boolean.valueOf(this.mAllowSeamlessRotationDespiteNavBarMoving), Boolean.valueOf(this.mNavigationBarCanMove), Boolean.valueOf(this.mReverseDefaultRotation), this.mInsetsState, Integer.valueOf(this.mCaptionBarHeight));
    }

    public int height() {
        return this.mHeight;
    }

    public boolean isLandscape() {
        return this.mWidth > this.mHeight;
    }

    public boolean isSameGeometry(@NonNull DisplayLayout displayLayout) {
        return this.mWidth == displayLayout.mWidth && this.mHeight == displayLayout.mHeight && this.mRotation == displayLayout.mRotation && this.mDensityDpi == displayLayout.mDensityDpi && Objects.equals(this.mCutout, displayLayout.mCutout);
    }

    public boolean isSameRotatedGeometry(@NonNull DisplayLayout displayLayout) {
        int i = this.mRotation;
        int i2 = displayLayout.mRotation;
        if (i != i2 && this.mDensityDpi == displayLayout.mDensityDpi) {
            DisplayCutout rotated = this.mCutout.getRotated(this.mWidth, this.mHeight, i, i2);
            int i3 = this.mRotation;
            int i4 = this.mWidth;
            if (i3 == 2) {
                return i4 == displayLayout.mWidth && this.mHeight == displayLayout.mHeight && Objects.equals(rotated, displayLayout.mCutout);
            }
            if (i4 == displayLayout.mHeight && this.mHeight == displayLayout.mWidth && Objects.equals(rotated, displayLayout.mCutout)) {
                return true;
            }
        }
        return false;
    }

    public PointF localPxToGlobalDp(Number number, Number number2) {
        return new PointF(pxToDp(number) + this.mGlobalBoundsDp.left, pxToDp(number2) + this.mGlobalBoundsDp.top);
    }

    public int navBarFrameHeight() {
        return this.mNavBarFrameHeight;
    }

    public boolean navigationBarCanMove() {
        return this.mNavigationBarCanMove && this.mWidth != this.mHeight;
    }

    public Rect nonDecorInsets() {
        return this.mNonDecorInsets;
    }

    public float pxToDp(Number number) {
        return (number.floatValue() * 160.0f) / this.mDensityDpi;
    }

    public void recalcInsets(Resources resources) {
        DisplayCutout displayCutout = this.mCutout;
        computeNonDecorInsets(this.mInsetsState, this.mNonDecorInsets, this.mHasNavigationBar, displayCutout == null ? null : displayCutout.getSafeInsets());
        this.mStableInsets.set(this.mNonDecorInsets);
        boolean z = this.mHasStatusBar;
        if (z) {
            convertNonDecorInsetsToStableInsets(resources, this.mStableInsets, this.mCutout, z);
        }
        this.mNavBarFrameHeight = getNavigationBarFrameHeight(resources, this.mWidth, this.mHeight, this.mRotation, this.mInsetsState);
        this.mTaskbarFrameHeight = SystemBarUtils.getTaskbarHeight(resources);
        this.mCaptionBarHeight = resources.getDimensionPixelSize(SystemBarUtils.getDesktopViewAppHeaderHeightId());
    }

    public void resizeTo(Resources resources, Size size) {
        this.mWidth = size.getWidth();
        this.mHeight = size.getHeight();
        recalcInsets(resources);
    }

    public void rotateAndResizeTo(Resources resources, int i, @NonNull Size size) {
        rotateTo(resources, i);
        resizeTo(resources, size);
    }

    public void rotateTo(Resources resources, int i) {
        int i2 = this.mWidth;
        int i3 = this.mHeight;
        int i4 = this.mRotation;
        boolean z = (((i - i4) + 4) % 4) % 2 != 0;
        this.mRotation = i;
        if (z) {
            this.mWidth = i3;
            this.mHeight = i2;
        }
        DisplayCutout displayCutout = this.mCutout;
        if (displayCutout != null) {
            this.mCutout = displayCutout.getRotated(i2, i3, i4, i);
        }
        recalcInsets(resources);
    }

    public int rotation() {
        return this.mRotation;
    }

    public void set(DisplayLayout displayLayout) {
        this.mUiMode = displayLayout.mUiMode;
        this.mWidth = displayLayout.mWidth;
        this.mHeight = displayLayout.mHeight;
        this.mGlobalBoundsDp = displayLayout.mGlobalBoundsDp;
        this.mCutout = displayLayout.mCutout;
        this.mRotation = displayLayout.mRotation;
        this.mDensityDpi = displayLayout.mDensityDpi;
        this.mHasNavigationBar = displayLayout.mHasNavigationBar;
        this.mHasStatusBar = displayLayout.mHasStatusBar;
        this.mAllowSeamlessRotationDespiteNavBarMoving = displayLayout.mAllowSeamlessRotationDespiteNavBarMoving;
        this.mNavigationBarCanMove = displayLayout.mNavigationBarCanMove;
        this.mReverseDefaultRotation = displayLayout.mReverseDefaultRotation;
        this.mNavBarFrameHeight = displayLayout.mNavBarFrameHeight;
        this.mTaskbarFrameHeight = displayLayout.mTaskbarFrameHeight;
        this.mCaptionBarHeight = displayLayout.mCaptionBarHeight;
        this.mNonDecorInsets.set(displayLayout.mNonDecorInsets);
        this.mStableInsets.set(displayLayout.mStableInsets);
        this.mInsetsState.set(displayLayout.mInsetsState, true);
    }

    public void setGlobalBoundsDp(RectF rectF) {
        this.mGlobalBoundsDp = rectF;
    }

    public void setInsets(Resources resources, InsetsState insetsState) {
        this.mInsetsState = insetsState;
        recalcInsets(resources);
    }

    public Rect stableInsets() {
        return this.mStableInsets;
    }

    public int width() {
        return this.mWidth;
    }

    public DisplayLayout(DisplayInfo displayInfo, Resources resources, boolean z, boolean z2) {
        init(displayInfo, resources, z, z2);
    }

    public DisplayLayout(@NonNull Context context, @NonNull Display display, boolean z, boolean z2) {
        DisplayInfo displayInfo = new DisplayInfo();
        display.getDisplayInfo(displayInfo);
        init(displayInfo, context.getResources(), z, z2);
    }

    public DisplayLayout() {
    }

    public DisplayLayout(DisplayLayout displayLayout) {
        set(displayLayout);
    }
}
