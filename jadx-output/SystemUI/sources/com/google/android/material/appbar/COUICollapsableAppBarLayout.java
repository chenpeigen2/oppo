package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.uiutil.UIUtil;
import com.google.android.material.appbar.COUIAppBarLayout;
import com.google.android.material.appbar.COUIDividerAppBarLayout;
import com.google.android.material.appbar.olivelink.COUICollapsableAppBarLayoutParams;
import com.google.android.material.appbar.olivelink.COUICollapsableAppBarLayoutParamsExtKt;
import com.support.toolbar.R$styleable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUICollapsableAppBarLayout extends COUIDividerAppBarLayout {
    private static boolean DEBUG = false;
    public static final int DEFAULT_SCROLL_FLAG = 19;
    public static final int MODE_COLLAPSABLE = 0;
    public static final int MODE_FIXED_COLLAPSED = 1;
    public static final int MODE_FIXED_EXPANDED = 2;
    private static final String MODE_STATE_KEY = "MODE_STATE_KEY";
    private static final String OFFSET_STATE_KEY = "OFFSET_STATE_KEY";
    private static final String SUPER_STATE_KEY = "SUPER_STATE_KEY";
    private static final String TAG = "COUICollAppBarLayout";
    private static final String TITLE_FRACTION_STATE_KEY = "TITLE_FRACTION_STATE_KEY";
    private boolean mAutoExpand;
    private int mCollapsingToolbarHeight;
    private int mEndPaddingBottom;
    private final RecyclerView.OnScrollListener mFixedModeDividerScrollListener;
    private RecyclerView mFixedModeScrollTarget;
    private int mMode;
    private boolean mNeedUpdateModeAfterOffsetChanged;
    private int mOffset;
    private int mStartPaddingBottom;
    private boolean mSubtitleHideEnable;
    private Integer mSubtitleOriginalLpWidth;
    private int mSubtitleViewHeight;
    private boolean mUpdateOffset;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    static {
        DEBUG = COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3);
    }

    public COUICollapsableAppBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMode = 0;
        this.mCollapsingToolbarHeight = 0;
        this.mSubtitleViewHeight = 0;
        this.mAutoExpand = true;
        this.mUpdateOffset = false;
        this.mNeedUpdateModeAfterOffsetChanged = false;
        this.mFixedModeDividerScrollListener = new RecyclerView.OnScrollListener() { // from class: com.google.android.material.appbar.COUICollapsableAppBarLayout.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                if (COUICollapsableAppBarLayout.this.usesFixedModeListScrollDivider()) {
                    COUICollapsableAppBarLayout.this.onDividerChanged();
                }
            }
        };
        init(attributeSet);
    }

    private void adjustPaddingBottom(int i, boolean z) {
        float totalScrollRange = getTotalScrollRange();
        if (z || !(totalScrollRange == 0.0f || this.mStartPaddingBottom == this.mEndPaddingBottom)) {
            int i2 = this.mStartPaddingBottom;
            translateDivider(-(i2 + ((int) ((this.mEndPaddingBottom - i2) * (Math.abs(i) / totalScrollRange)))));
        }
    }

    private void adjustSubtitleIfNeed(int i) throws Resources.NotFoundException {
        View viewFindSubtitleContentView = findSubtitleContentView();
        int dimensionPixelOffset = 0;
        boolean z = viewFindSubtitleContentView != null && viewFindSubtitleContentView.getVisibility() == 0;
        if (findCollapsingToolbarLayout() == null || !z) {
            return;
        }
        float fAbs = Math.abs(i) / getTotalScrollRange();
        float f = this.mSubtitleHideEnable ? 1.0f - fAbs : 1.0f;
        ViewGroup.LayoutParams layoutParams = viewFindSubtitleContentView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
                dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.toolbar_normal_padding_left_compat);
            } else if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
                dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.toolbar_normal_padding_left_medium);
            } else if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
                dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.toolbar_normal_padding_left_expanded);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.getMarginStart() != dimensionPixelOffset) {
                marginLayoutParams.setMarginStart(dimensionPixelOffset);
                viewFindSubtitleContentView.setLayoutParams(layoutParams);
            }
        }
        if (!Float.isNaN(fAbs)) {
            viewFindSubtitleContentView.setTranslationY((1.0f - fAbs) * (this.mEndPaddingBottom - this.mStartPaddingBottom));
            viewFindSubtitleContentView.setAlpha(f);
        }
        applySubtitleMaxWidthToMatchToolbarTitle();
    }

    private void adjustSubtitleWithAlpha(int i) {
        View viewFindSubtitleContentView = findSubtitleContentView();
        boolean z = viewFindSubtitleContentView != null && viewFindSubtitleContentView.getVisibility() == 0;
        if (findCollapsingToolbarLayout() == null || !z) {
            return;
        }
        float fAbs = Math.abs(i) / getTotalScrollRange();
        float f = this.mSubtitleHideEnable ? 1.0f - fAbs : 1.0f;
        if (Float.isNaN(fAbs)) {
            return;
        }
        viewFindSubtitleContentView.setTranslationY((1.0f - fAbs) * (this.mEndPaddingBottom - this.mStartPaddingBottom));
        viewFindSubtitleContentView.setAlpha(f);
    }

    private void applySubtitleMaxWidthToMatchToolbarTitle() {
        View viewFindSubtitleContentView = findSubtitleContentView();
        if (viewFindSubtitleContentView == null) {
            restoreSubtitleLpWidth(null);
            return;
        }
        if (viewFindSubtitleContentView.getVisibility() == 8) {
            restoreSubtitleLpWidth(viewFindSubtitleContentView);
            return;
        }
        int[] iArr = new int[2];
        if (!resolveTitleBoundsInAppBar(iArr)) {
            restoreSubtitleLpWidth(viewFindSubtitleContentView);
            return;
        }
        int left = iArr[0];
        int right = iArr[1];
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        if (getLayoutDirection() == 1) {
            right = viewFindSubtitleContentView.getRight();
        } else {
            left = viewFindSubtitleContentView.getLeft();
        }
        int iMax = Math.max(0, right - left);
        ViewGroup.LayoutParams layoutParams = viewFindSubtitleContentView.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (iMax == 0) {
            restoreSubtitleLpWidth(viewFindSubtitleContentView);
            return;
        }
        if (this.mSubtitleOriginalLpWidth == null) {
            this.mSubtitleOriginalLpWidth = Integer.valueOf(layoutParams.width);
        }
        if (layoutParams.width != iMax) {
            layoutParams.width = iMax;
            viewFindSubtitleContentView.setLayoutParams(layoutParams);
        }
    }

    private int computeFixedModeListScrollOffset(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || recyclerView.getChildCount() == 0) {
            return 0;
        }
        View childAt = recyclerView.getChildAt(0);
        int position = layoutManager.getPosition(childAt);
        int dividerScrollRange = getDividerScrollRange();
        return position > 0 ? dividerScrollRange : Math.min(Math.max(0, recyclerView.getPaddingTop() - childAt.getTop()), dividerScrollRange);
    }

    private View findCollapsingToolbarLayout() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof COUICollapsingToolbarLayout) {
                return childAt;
            }
        }
        return null;
    }

    private float getExpansionFraction() {
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (viewFindCollapsingToolbarLayout instanceof COUICollapsingToolbarLayout) {
            return ((COUICollapsingToolbarLayout) viewFindCollapsingToolbarLayout).mCollapsingTextHelper.getExpansionFraction();
        }
        return 0.0f;
    }

    private boolean getUpdateOffset() {
        return this.mUpdateOffset;
    }

    private void init(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUICollapsableAppBarLayout);
        this.mMode = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.mSubtitleHideEnable = typedArrayObtainStyledAttributes.getBoolean(3, true);
        this.mStartPaddingBottom = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, getContext().getResources().getDimensionPixelOffset(R.dimen.coui_appbar_start_padding_bottom));
        this.mEndPaddingBottom = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, getContext().getResources().getDimensionPixelOffset(R.dimen.coui_appbar_end_padding_bottom));
        if (this.mMode == 0) {
            this.mCollapsable = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private boolean isCollapsed() {
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (viewFindCollapsingToolbarLayout instanceof COUICollapsingToolbarLayout) {
            return ((COUICollapsingToolbarLayout) viewFindCollapsingToolbarLayout).isCollapsed();
        }
        return false;
    }

    private boolean isExpanded() {
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (viewFindCollapsingToolbarLayout instanceof COUICollapsingToolbarLayout) {
            return ((COUICollapsingToolbarLayout) viewFindCollapsingToolbarLayout).isExpanded();
        }
        return false;
    }

    private boolean resolveTitleBoundsInAppBar(int[] iArr) {
        if (iArr.length < 2) {
            return false;
        }
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (!(viewFindCollapsingToolbarLayout instanceof COUICollapsingToolbarLayout)) {
            return false;
        }
        COUICollapsingToolbarLayout cOUICollapsingToolbarLayout = (COUICollapsingToolbarLayout) viewFindCollapsingToolbarLayout;
        if (!cOUICollapsingToolbarLayout.isTitleEnabled()) {
            return false;
        }
        RectF rectF = cOUICollapsingToolbarLayout.getCollapsingTextHelper().currentBounds;
        if (rectF.right <= rectF.left) {
            return false;
        }
        int iRound = Math.round(rectF.left) + cOUICollapsingToolbarLayout.getLeft();
        int iRound2 = Math.round(rectF.right) + cOUICollapsingToolbarLayout.getLeft();
        if (iRound2 <= iRound) {
            return false;
        }
        iArr[0] = iRound;
        iArr[1] = iRound2;
        return true;
    }

    private void restoreSubtitleLpWidth(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (this.mSubtitleOriginalLpWidth != null && view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width != this.mSubtitleOriginalLpWidth.intValue()) {
            layoutParams.width = this.mSubtitleOriginalLpWidth.intValue();
            view.setLayoutParams(layoutParams);
        }
        this.mSubtitleOriginalLpWidth = null;
    }

    private void setScrollFlags(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            COUIAppBarLayout.LayoutParams layoutParams = (COUIAppBarLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.setScrollFlags(i);
            childAt.setLayoutParams(layoutParams);
        }
    }

    private void setUpdateOffset(boolean z) {
        this.mUpdateOffset = z;
    }

    private void unbindFixedModeDividerScrollListener() {
        RecyclerView recyclerView = this.mFixedModeScrollTarget;
        if (recyclerView != null) {
            recyclerView.removeOnScrollListener(this.mFixedModeDividerScrollListener);
            this.mFixedModeScrollTarget = null;
        }
    }

    private void updateIconViewLocationIfNeed(float f) {
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (viewFindCollapsingToolbarLayout instanceof COUICollapsingToolbarLayout) {
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout = (COUICollapsingToolbarLayout) viewFindCollapsingToolbarLayout;
            cOUICollapsingToolbarLayout.mCollapsingTextHelper.setExpansionFraction(f);
            cOUICollapsingToolbarLayout.updateIconViewLocationIfNeed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean usesFixedModeListScrollDivider() {
        int i = this.mMode;
        return i == 1 || i == 2;
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout
    public void bindRecyclerView(RecyclerView recyclerView) {
        unbindFixedModeDividerScrollListener();
        super.bindRecyclerView(recyclerView);
        if (recyclerView != null) {
            this.mFixedModeScrollTarget = recyclerView;
            recyclerView.addOnScrollListener(this.mFixedModeDividerScrollListener);
            onDividerChanged();
        }
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout
    public int computeDividerTotalScrollDy() {
        if (!usesFixedModeListScrollDivider()) {
            return super.computeDividerTotalScrollDy();
        }
        RecyclerView recyclerView = this.mTargetView;
        if (recyclerView != null) {
            return Math.min(computeFixedModeListScrollOffset(recyclerView), getDividerScrollRange());
        }
        return 0;
    }

    public void enableAutoExpand(boolean z) {
        this.mAutoExpand = z;
    }

    public View findSubtitleContentView() {
        return findViewById(R.id.coui_appbar_subtitle_content);
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout, com.google.android.material.appbar.COUIAppBarLayout, androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    public CoordinatorLayout.Behavior getBehavior() {
        return new ScrollBehavior();
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout
    public int getDividerScrollRange() {
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (viewFindCollapsingToolbarLayout != null) {
            int i = this.mMode;
            if (i == 0) {
                return getTotalScrollRange();
            }
            if (i == 1) {
                return viewFindCollapsingToolbarLayout.getMinimumHeight();
            }
            if (i == 2) {
                return viewFindCollapsingToolbarLayout.getMinimumHeight();
            }
        }
        return getMeasuredHeight();
    }

    public int getEndPaddingBottom() {
        return this.mEndPaddingBottom;
    }

    public int getMode() {
        return this.mMode;
    }

    public int getStartPaddingBottom() {
        return this.mStartPaddingBottom;
    }

    public boolean isSubtitleHideEnable() {
        return this.mSubtitleHideEnable;
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout, com.google.android.material.appbar.COUIAppBarLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setMode(this.mMode);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        COUICollapsableAppBarLayout$$ExternalSyntheticLambda0 cOUICollapsableAppBarLayout$$ExternalSyntheticLambda0 = new COUICollapsableAppBarLayout$$ExternalSyntheticLambda0();
        cOUICollapsableAppBarLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        post(cOUICollapsableAppBarLayout$$ExternalSyntheticLambda0);
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout, com.google.android.material.appbar.COUIAppBarLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        unbindFixedModeDividerScrollListener();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (findSubtitleContentView() != null) {
            findSubtitleContentView().setTranslationY(-this.mStartPaddingBottom);
        }
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        applySubtitleMaxWidthToMatchToolbarTitle();
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout, android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        View viewFindSubtitleContentView = findSubtitleContentView();
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        boolean z = false;
        setUpdateOffset(this.mSubtitleHideEnable && isCollapsed());
        boolean z2 = viewFindSubtitleContentView != null && viewFindSubtitleContentView.getVisibility() == 0;
        if (viewFindCollapsingToolbarLayout != null) {
            ViewGroup.LayoutParams layoutParams = viewFindCollapsingToolbarLayout.getLayoutParams();
            if (this.mCollapsingToolbarHeight == 0) {
                this.mCollapsingToolbarHeight = layoutParams.height;
            }
            int i3 = this.mCollapsingToolbarHeight;
            if (i3 != 0) {
                if (z2) {
                    viewFindSubtitleContentView.measure(i, i2);
                    ViewGroup.LayoutParams layoutParams2 = viewFindSubtitleContentView.getLayoutParams();
                    int i4 = this.mSubtitleViewHeight;
                    boolean z3 = (i4 == 0 || i4 == viewFindSubtitleContentView.getMeasuredHeight()) ? false : true;
                    if (this.mUpdateOffset || (z3 && isCollapsed())) {
                        z = true;
                    }
                    setUpdateOffset(z);
                    if (layoutParams.height == this.mCollapsingToolbarHeight || z3) {
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            int measuredHeight = viewFindSubtitleContentView.getMeasuredHeight();
                            this.mSubtitleViewHeight = measuredHeight;
                            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = -measuredHeight;
                            viewFindSubtitleContentView.setLayoutParams(layoutParams2);
                        }
                        layoutParams.height = this.mCollapsingToolbarHeight + this.mSubtitleViewHeight;
                        viewFindCollapsingToolbarLayout.setLayoutParams(layoutParams);
                    }
                } else {
                    layoutParams.height = i3;
                    viewFindCollapsingToolbarLayout.setLayoutParams(layoutParams);
                }
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout
    public void onOffsetChanged(int i) {
        super.onOffsetChanged(i);
        if (i == this.mOffset) {
            return;
        }
        if (this.mMode == 0) {
            this.mScrollDyByOffset = Math.max(0, -i);
        }
        this.mOffset = i;
        onDividerChanged();
        adjustPaddingBottom(i, false);
        adjustSubtitleWithAlpha(i);
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (viewFindCollapsingToolbarLayout instanceof COUICollapsingToolbarLayout) {
            ((COUICollapsingToolbarLayout) viewFindCollapsingToolbarLayout).updateIconViewLocationIfNeed();
            viewFindCollapsingToolbarLayout.invalidate();
        }
        if (this.mNeedUpdateModeAfterOffsetChanged) {
            int i2 = this.mMode;
            if (i2 == 0) {
                this.mNeedUpdateModeAfterOffsetChanged = false;
            } else if (i2 == 1 && this.mOffset == (-getDividerScrollRange())) {
                updateIconViewLocationIfNeed(1.0f);
                this.mNeedUpdateModeAfterOffsetChanged = false;
            } else if (this.mMode == 2 && this.mOffset == 0) {
                setScrollFlags(0);
                updateIconViewLocationIfNeed(0.0f);
                this.mNeedUpdateModeAfterOffsetChanged = false;
            }
        }
        if (this.mTargetViewState == 2 && this.mOffset == (-getDividerScrollRange()) && !this.mTargetView.canScrollVertically(1) && !this.mTargetView.canScrollVertically(-1) && this.mMode == 0) {
            setExpanded(true);
        }
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.mOffset = bundle.getInt(OFFSET_STATE_KEY);
            this.mMode = bundle.getInt(MODE_STATE_KEY);
            updateIconViewLocationIfNeed(bundle.getFloat(TITLE_FRACTION_STATE_KEY, 0.0f));
            parcelable = bundle.getParcelable(SUPER_STATE_KEY);
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout, android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(SUPER_STATE_KEY, super.onSaveInstanceState());
        bundle.putInt(OFFSET_STATE_KEY, this.mOffset);
        bundle.putInt(MODE_STATE_KEY, this.mMode);
        bundle.putFloat(TITLE_FRACTION_STATE_KEY, getExpansionFraction());
        return bundle;
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout
    public boolean refreshAppBar(View view) {
        boolean z;
        boolean zRefreshAppBar = super.refreshAppBar(view);
        if (!view.canScrollVertically(1) && !view.canScrollVertically(-1) && this.mMode == 0 && isCollapsed() && this.mTargetViewState == 2) {
            setExpanded(true);
            z = true;
        } else {
            z = false;
        }
        return zRefreshAppBar || z;
    }

    @Deprecated
    public void refreshExpand(View view) {
        if (view.canScrollVertically(1) || view.canScrollVertically(-1) || this.mMode != 0 || !isCollapsed()) {
            return;
        }
        setExpanded(true);
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout
    public void reset() {
        super.reset();
        this.mCollapsable = true;
        setMode(0);
        setExpanded(true);
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout
    public void setDebug(boolean z) {
        super.setDebug(z);
        DEBUG = z;
    }

    public void setEndPaddingBottom(int i) {
        this.mEndPaddingBottom = i;
        adjustPaddingBottom(this.mOffset, true);
    }

    public void setMode(int i) {
        if (this.mMode == i) {
            return;
        }
        if (i == 0) {
            this.mCollapsable = true;
            setScrollFlags(19);
            if (this.mMode == 1) {
                if (this.mScrollDyByScroll > 0) {
                    this.mScrollDyByOffset -= this.mOffset;
                    onDividerChanged();
                } else {
                    setExpanded(true);
                }
            }
            if (this.mMode == 2 && this.mScrollDyByScroll > 0) {
                this.mScrollDyByOffset -= this.mOffset;
                setExpanded(false);
            }
        } else if (i == 1) {
            this.mCollapsable = false;
            setExpanded(false);
            setScrollFlags(19);
            this.mScrollDyByOffset = 0;
            this.mScrollDyByOverScroll = 0;
            if (isCollapsed()) {
                updateIconViewLocationIfNeed(1.0f);
            } else {
                this.mNeedUpdateModeAfterOffsetChanged = true;
            }
            onDividerChanged();
        } else if (i == 2) {
            this.mCollapsable = false;
            setExpanded(true);
            this.mScrollDyByOffset = 0;
            this.mScrollDyByOverScroll = 0;
            if (isExpanded()) {
                setScrollFlags(0);
                updateIconViewLocationIfNeed(0.0f);
            } else {
                this.mNeedUpdateModeAfterOffsetChanged = true;
            }
            onDividerChanged();
        }
        this.mMode = i;
    }

    public void setStartPaddingBottom(int i) {
        this.mStartPaddingBottom = i;
        adjustPaddingBottom(this.mOffset, true);
    }

    public void setSubtitleHideEnable(boolean z) {
        if (this.mSubtitleHideEnable != z) {
            this.mSubtitleHideEnable = z;
            updateSubtitle();
        }
    }

    public void updateSubtitle() {
        adjustSubtitleIfNeed(this.mOffset);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class ScrollBehavior extends COUIDividerAppBarLayout.DividerBehavior {
        private static final float SNAP_APP_BAR_OFFSET_SPAN_EPSILON = 1.0E-4f;
        private float mAttachBounce;
        private float mAttachResponse;
        private float mFollowBounce;
        private float mFollowHeaderBounce;
        private float mFollowHeaderResponse;
        private float mFollowListResponseDown;
        private float mFollowListResponseUp;
        private float mFollowResponse;
        private int mLastStartedType;
        private boolean mShouldSnapToBottom;
        private boolean mUseSpring = true;

        public ScrollBehavior() {
            COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams = COUICollapsableAppBarLayoutParamsExtKt.get(COUICollapsableAppBarLayoutParams.Companion);
            this.mAttachResponse = cOUICollapsableAppBarLayoutParams.getAttachResponse();
            this.mAttachBounce = cOUICollapsableAppBarLayoutParams.getAttachBounce();
            this.mFollowResponse = cOUICollapsableAppBarLayoutParams.getFollowResponse();
            this.mFollowListResponseUp = cOUICollapsableAppBarLayoutParams.getFollowListResponseUp();
            this.mFollowListResponseDown = cOUICollapsableAppBarLayoutParams.getFollowListResponseDown();
            this.mFollowBounce = cOUICollapsableAppBarLayoutParams.getFollowBounce();
            this.mFollowHeaderResponse = cOUICollapsableAppBarLayoutParams.getFollowHeaderResponse();
            this.mFollowHeaderBounce = cOUICollapsableAppBarLayoutParams.getFollowHeaderBounce();
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public void animateOffsetWithDuration(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i, int i2) {
            if (!this.mUseSpring) {
                super.animateOffsetWithDuration(coordinatorLayout, cOUIAppBarLayout, i, i2);
                return;
            }
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling();
            if (COUICollapsableAppBarLayout.DEBUG) {
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("animateOffsetWithDuration offset: ", i, i2, " (spring; duration=", " ignored) currentOffset=");
                sbM.append(topBottomOffsetForScrollingSibling);
                COUILog.d(COUICollapsableAppBarLayout.TAG, sbM.toString());
            }
            if (topBottomOffsetForScrollingSibling == i) {
                return;
            }
            setHeaderTopBottomOffsetInternal(coordinatorLayout, cOUIAppBarLayout, i, Integer.MIN_VALUE, Integer.MAX_VALUE, true, this.mAttachBounce, this.mAttachResponse, true, false);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, com.google.android.material.appbar.COUIHeaderBehavior
        public boolean canDragView(COUIAppBarLayout cOUIAppBarLayout) {
            return super.canDragView((ScrollBehavior) cOUIAppBarLayout) && (!(cOUIAppBarLayout instanceof COUICollapsableAppBarLayout) || ((COUICollapsableAppBarLayout) cOUIAppBarLayout).getMode() == 0);
        }

        public boolean contentInScreen(View view) {
            return (view.canScrollVertically(1) || view.canScrollVertically(-1)) ? false : true;
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public boolean fling(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i, int i2, float f) {
            if (COUICollapsableAppBarLayout.DEBUG) {
                COUILog.d(COUICollapsableAppBarLayout.TAG, "COUIAppBarLayout.fling : ");
            }
            if (!this.mUseSpring) {
                return super.fling(coordinatorLayout, (CoordinatorLayout) cOUIAppBarLayout, i, i2, f);
            }
            snapToChildIfNeeded(coordinatorLayout, cOUIAppBarLayout);
            return false;
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, com.google.android.material.appbar.COUIHeaderBehavior
        public int getTopBottomOffsetForScrollingSibling() {
            if (!this.mShouldSnapToBottom) {
                return super.getTopBottomOffsetForScrollingSibling();
            }
            this.mShouldSnapToBottom = false;
            return 0;
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public boolean isUseSpring() {
            return this.mUseSpring;
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            if ((view instanceof COUIRecyclerView) && view.getScrollY() < 0) {
                i2 = 0;
            }
            super.onNestedPreScroll(coordinatorLayout, cOUIAppBarLayout, view, i, i2, iArr, i3);
        }

        @Override // com.google.android.material.appbar.COUIDividerAppBarLayout.DividerBehavior, com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            int i6;
            ScrollBehavior scrollBehavior;
            CoordinatorLayout coordinatorLayout2;
            COUIAppBarLayout cOUIAppBarLayout2;
            View view2;
            int i7;
            int i8;
            int i9;
            int i10;
            int[] iArr2;
            if ((cOUIAppBarLayout instanceof COUICollapsableAppBarLayout) && ((COUICollapsableAppBarLayout) cOUIAppBarLayout).mMode == 1) {
                i6 = 0;
                coordinatorLayout2 = coordinatorLayout;
                cOUIAppBarLayout2 = cOUIAppBarLayout;
                view2 = view;
                i7 = i;
                i8 = i2;
                i9 = i3;
                i10 = i5;
                iArr2 = iArr;
                scrollBehavior = this;
            } else {
                i6 = i4;
                scrollBehavior = this;
                coordinatorLayout2 = coordinatorLayout;
                cOUIAppBarLayout2 = cOUIAppBarLayout;
                view2 = view;
                i7 = i;
                i8 = i2;
                i9 = i3;
                i10 = i5;
                iArr2 = iArr;
            }
            super.onNestedScroll(coordinatorLayout2, cOUIAppBarLayout2, view2, i7, i8, i9, i6, i10, iArr2);
        }

        @Override // com.google.android.material.appbar.COUIDividerAppBarLayout.DividerBehavior, com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i) {
            if (cOUIAppBarLayout.getChildCount() > 0) {
                if (cOUIAppBarLayout.getChildAt(0) instanceof COUICollapsingToolbarLayout) {
                    int scrollFlags = ((COUIAppBarLayout.LayoutParams) cOUIAppBarLayout.getChildAt(0).getLayoutParams()).getScrollFlags() & 17;
                    boolean z = scrollFlags == 17 && contentInScreen(view) && ((COUICollapsableAppBarLayout) cOUIAppBarLayout).mCollapsable;
                    this.mShouldSnapToBottom = z;
                    this.mShouldSnapToBottom = z && ((COUICollapsableAppBarLayout) cOUIAppBarLayout).mAutoExpand;
                    if (COUICollapsableAppBarLayout.DEBUG) {
                        StringBuilder sb = new StringBuilder("((mLastStartedType == ViewCompat.TYPE_TOUCH) || (type == ViewCompat.TYPE_NON_TOUCH)) = ");
                        sb.append(this.mLastStartedType == 0 || i == 1);
                        sb.append("\n((snapFlag & LayoutParams.FLAG_SNAP) == LayoutParams.FLAG_SNAP) = ");
                        sb.append(scrollFlags == 17);
                        sb.append("\n(contentInScreen(target)) = ");
                        sb.append(contentInScreen(view));
                        sb.append("\n(((COUICollapsableAppBarLayout) abl).mCollapsable = ");
                        sb.append(((COUICollapsableAppBarLayout) cOUIAppBarLayout).mCollapsable);
                        sb.append("\nmShouldSnapToBottom = ");
                        sb.append(this.mShouldSnapToBottom);
                        COUILog.d(COUICollapsableAppBarLayout.TAG, sb.toString());
                    }
                }
            }
            super.onStopNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, i);
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int scroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i, int i2, int i3, int i4) {
            float f;
            float f2;
            if (COUICollapsableAppBarLayout.DEBUG) {
                COUILog.d(COUICollapsableAppBarLayout.TAG, "COUICollapsableAppBarLayout.scroll dy : " + i);
            }
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling() - i;
            if (i4 == 1) {
                f2 = this.mFollowHeaderBounce;
                f = this.mFollowHeaderResponse;
            } else {
                float f3 = this.mFollowBounce;
                f = i > 0 ? this.mFollowListResponseUp : this.mFollowListResponseDown;
                f2 = f3;
            }
            return setHeaderTopBottomOffset(coordinatorLayout, cOUIAppBarLayout, topBottomOffsetForScrollingSibling, i2, i3, this.mUseSpring, f2, f, false);
        }

        @Override // com.google.android.material.appbar.COUIDividerAppBarLayout.DividerBehavior, com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, View view2, int i, int i2) {
            this.mLastStartedType = i2;
            return super.onStartNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, view2, i, i2);
        }
    }

    public COUICollapsableAppBarLayout(Context context) {
        this(context, null);
    }

    public COUICollapsableAppBarLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMode = 0;
        this.mCollapsingToolbarHeight = 0;
        this.mSubtitleViewHeight = 0;
        this.mAutoExpand = true;
        this.mUpdateOffset = false;
        this.mNeedUpdateModeAfterOffsetChanged = false;
        this.mFixedModeDividerScrollListener = new RecyclerView.OnScrollListener() { // from class: com.google.android.material.appbar.COUICollapsableAppBarLayout.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i2, int i22) {
                if (COUICollapsableAppBarLayout.this.usesFixedModeListScrollDivider()) {
                    COUICollapsableAppBarLayout.this.onDividerChanged();
                }
            }
        };
        init(attributeSet);
    }
}
