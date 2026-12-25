package com.coui.appcompat.searchview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.CollapsibleActionView;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialBlurEffect;
import com.coui.appcompat.COUIMaterialEffect;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.COUIMaterialStrokeEffect;
import com.coui.appcompat.OnMaterialStateChangeListener;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.rippleutil.COUIRippleDrawableUtil;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.searchview.SearchBarParamProvider;
import com.coui.appcompat.searchview.params.IconCollapseToNormalParams;
import com.coui.appcompat.searchview.params.IconExpandToEditParams;
import com.coui.appcompat.searchview.params.StateChangedToEditParams;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.toolbar.ToolbarMaterialEffectResolver;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.graphics.OplusPathAdapter;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUISearchBar extends ViewGroup implements CollapsibleActionView, OnMaterialStateChangeListener {
    public static final String[] TYPE_NAME;
    public final ColorDrawable mBackgroundColor;
    public final Rect mBackgroundRect;
    public ArraySet mBallArraySet;
    public final float mButtonOffsetAnimationDistance;
    public final StateChangedToEditParams mChangedToEditParams;
    public final int mCollapsedMinHeight;
    public final COUISpringForce mExpandSpringForceX;
    public final COUISpringAnimation mFadeInFadeOutAnimation;
    public boolean mFunBtnAnimEnded;
    public final COUISpringAnimation mFunBtnSpringAnimation;
    public final int mFunctionButtonMaxWidth;
    public final int mFunctionButtonStartGap;
    public SearchBarFunctionButton mFunctionalButton;
    public final int mFunctionalButtonStartX;
    public final float mFunctionalInitScale;
    public float mFunctionalInitScaleExpand;
    public boolean mHideFunctionalButton;
    public final IconCollapseToNormalParams mIconCollapseToNormalParams;
    public final COUISpringAnimation mIconExpandAnimation;
    public final IconExpandToEditParams mIconExpandToEditParams;
    public final int mIconMaxHeight;
    public final int mIconMaxWidth;
    public final int mInnerIconSize;
    public boolean mInputMethodAnimationEnabled;
    public boolean mIsDrawableMaterialEffect;
    public int mLastOrientation;
    public int mLastScreenWidthDp;
    public int mLastSmallestScreenWidthDp;
    public float mLastStateAnimEndValue;
    public int mMaterialType;
    public MenuItem mMenuItem;
    public final int mNavigationButtonEndGap;
    public final int mNavigationButtonWidth;
    public SearchBarIconButton mNavigationView;
    public int mNoBlurSolidColor;
    public boolean mNoMaterialInContent;
    public boolean mNoShadowInNormalState;
    public int mNormalBackgroundColor;
    public final int mNormalBackgroundHeight;
    public boolean mOuterBtnAnimEnded;
    public final COUISpringAnimation mOuterBtnSpringAnimation;
    public final int mOuterButtonGap;
    public final float mOuterButtonInitScale;
    public final int mOuterButtonWidth;
    public SearchBarIconButton mOuterPrimaryButton;
    public SearchBarIconButton mOuterSecondaryButton;
    public final SearchBarParamProvider.Default mParamProvider;
    public final int[] mResponsiveHorizontalPadding;
    public int mResponsiveWidthSize;
    public final SearchBarBackgroundView mSearchBarBackgroundView;
    public final String mSearchBarContentDesc;
    public final String mSearchBarHintTitleDesc;
    public int mSearchViewBackgroundMaxWidth;
    public int mSearchViewBackgroundMinWidth;
    public int mSearchViewType;
    public final AtomicInteger mState;
    public boolean mStateAnimEnded;
    public final COUISpringAnimation mStateChangedAnimation;
    public boolean mStrokeEffectForceDark;
    public final int mStyle;
    public boolean mSystemBlurState;
    public boolean mSystemCausticShadowState;
    public boolean mSystemSpotLightState;
    public boolean mSystemStrokeState;
    public COUISpringAnimation mToolbarIconSpringAnimation;
    public final COUISpringForce mToolbarIconSpringForce;
    public final FloatValueHolder mToolbarIconSpringValue;
    public boolean mTouchAnimationEnabled;
    public int mUseMaterialEffectAttr;
    public boolean mUseResponsivePadding;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.searchview.COUISearchBar$1, reason: invalid class name */
    public final class AnonymousClass1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
        public /* synthetic */ COUISearchBar this$0;

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
        public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) throws Resources.NotFoundException {
            float f3 = f / 1000.0f;
            COUISearchBar cOUISearchBar = this.this$0;
            String[] strArr = COUISearchBar.TYPE_NAME;
            if (cOUISearchBar.mNoShadowInNormalState) {
                cOUISearchBar.updateDropShadow(f3);
            }
            COUISearchBar.setAlpha2Child(f3, cOUISearchBar);
            float f4 = 1.0f - f3;
            cOUISearchBar.setToolBarAlpha(f4);
            cOUISearchBar.setToolBarScale(f4);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnAnimationListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnSearchBarBackgroundBoundsChangedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SmoothRoundCornerHelper {
        public final OplusPathAdapter mPathAdapter;
        public final int mSmoothStyleType;

        public SmoothRoundCornerHelper(Path path) {
            this.mPathAdapter = null;
            int smoothStyleType = RoundCornerUtil.getSmoothStyleType();
            this.mSmoothStyleType = smoothStyleType;
            if (smoothStyleType == 1) {
                this.mPathAdapter = new OplusPathAdapter(path, smoothStyleType);
            }
        }

        public OplusPathAdapter getPathAdapter() {
            return this.mPathAdapter;
        }

        public int getSmoothStyleType() {
            return this.mSmoothStyleType;
        }
    }

    /* renamed from: $r8$lambda$F0AWWp7JHDB72u1-idYzv82t9EE, reason: not valid java name */
    public static void m8921$r8$lambda$F0AWWp7JHDB72u1idYzv82t9EE(COUISearchBar cOUISearchBar) {
        SearchBarFunctionButton searchBarFunctionButton;
        SearchBarFunctionButton searchBarFunctionButton2;
        COUISpringAnimation cOUISpringAnimation = cOUISearchBar.mToolbarIconSpringAnimation;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        if (cOUISearchBar.mState.get() == 1) {
            cOUISearchBar.setToolBarChildVisibility(8);
            SearchBarBackgroundView searchBarBackgroundView = cOUISearchBar.mSearchBarBackgroundView;
            searchBarBackgroundView.mIsAnimating = false;
            searchBarBackgroundView.mIsIconExpandClipping = false;
            searchBarBackgroundView.invalidate();
            cOUISearchBar.mSearchBarBackgroundView.setTranslationX(0.0f);
            View searchEditOrAnimationLayout = cOUISearchBar.getSearchEditOrAnimationLayout();
            if (searchEditOrAnimationLayout != null) {
                searchEditOrAnimationLayout.setAlpha(1.0f);
            }
            if (cOUISearchBar.functionalButtonShouldShow() && (searchBarFunctionButton2 = cOUISearchBar.mFunctionalButton) != null) {
                searchBarFunctionButton2.setTranslationX(0.0f);
                cOUISearchBar.mFunctionalButton.setScaleX(1.0f);
                cOUISearchBar.mFunctionalButton.setScaleY(1.0f);
                cOUISearchBar.mFunctionalButton.setAlpha(1.0f);
            }
        } else {
            cOUISearchBar.setToolbarSearchIconAlpha(1.0f);
            SearchBarBackgroundView searchBarBackgroundView2 = cOUISearchBar.mSearchBarBackgroundView;
            searchBarBackgroundView2.mIsAnimating = false;
            searchBarBackgroundView2.mIsIconExpandClipping = false;
            searchBarBackgroundView2.invalidate();
            cOUISearchBar.mSearchBarBackgroundView.setTranslationX(0.0f);
            View searchEditOrAnimationLayout2 = cOUISearchBar.getSearchEditOrAnimationLayout();
            if (searchEditOrAnimationLayout2 != null) {
                searchEditOrAnimationLayout2.setAlpha(1.0f);
            }
            if (cOUISearchBar.functionalButtonShouldShow() && (searchBarFunctionButton = cOUISearchBar.mFunctionalButton) != null) {
                searchBarFunctionButton.setTranslationX(0.0f);
                cOUISearchBar.mFunctionalButton.setScaleX(1.0f);
                cOUISearchBar.mFunctionalButton.setScaleY(1.0f);
                cOUISearchBar.mFunctionalButton.setAlpha(1.0f);
                cOUISearchBar.mFunctionalButton.setRenderEffect(null);
            }
            cOUISearchBar.setVisibility(8);
            cOUISearchBar.setAlpha(1.0f);
            cOUISearchBar.setToolBarAlpha(1.0f);
            cOUISearchBar.setToolBarScale(1.0f);
            cOUISearchBar.setToolBarChildVisibility(0);
        }
        cOUISearchBar.updateSearchBackgroundTouchDeformation();
        cOUISearchBar.updateButtonTouchDeformation();
        SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.mSearchBarBackgroundView;
        if (searchBarBackgroundView3 != null) {
            searchBarBackgroundView3.setRenderEffect(null);
        }
        SearchBarFunctionButton searchBarFunctionButton3 = cOUISearchBar.mFunctionalButton;
        if (searchBarFunctionButton3 == null) {
            return;
        }
        searchBarFunctionButton3.setRenderEffect(null);
    }

    public static /* synthetic */ void $r8$lambda$Fotax5wj8AO0Si1hALnYiquYOqs(COUISearchBar cOUISearchBar, float f) {
        float f2 = 1.0f - (f / 1000.0f);
        cOUISearchBar.setToolBarAlpha(f2);
        cOUISearchBar.setToolBarScale(f2);
        cOUISearchBar.setToolbarSearchIconAlpha(0.0f);
    }

    public static void $r8$lambda$iOvC4MVlmzFm02sQJnQ2Qgv5Hjs(COUISearchBar cOUISearchBar, float f) throws Resources.NotFoundException {
        SearchBarFunctionButton searchBarFunctionButton;
        float f2 = f / 1000.0f;
        float f3 = (0.0f * f2) + 0.0f;
        SearchBarBackgroundView searchBarBackgroundView = cOUISearchBar.mSearchBarBackgroundView;
        float fMax = Math.max(0.0f, f3);
        searchBarBackgroundView.mIsAnimating = true;
        boolean zIsRtl = searchBarBackgroundView.isRtl();
        RectF rectF = searchBarBackgroundView.mIconExpandClipBounds;
        if (zIsRtl) {
            rectF.left = 0.0f - fMax;
            rectF.right = 0.0f;
        } else {
            rectF.left = 0.0f;
            rectF.right = fMax;
        }
        searchBarBackgroundView.invalidate();
        cOUISearchBar.setToolbarSearchIconAlpha(0.0f);
        cOUISearchBar.mSearchBarBackgroundView.setTranslationX(f3);
        float f4 = 1.0f - f2;
        updateBlurWithAnimationProgress(1.0f - (Math.abs(f4 - 0.5f) * 2.0f), cOUISearchBar.mSearchBarBackgroundView);
        if (cOUISearchBar.mNoShadowInNormalState) {
            cOUISearchBar.updateDropShadow(f2);
        }
        View searchEditOrAnimationLayout = cOUISearchBar.getSearchEditOrAnimationLayout();
        if (searchEditOrAnimationLayout != null) {
            searchEditOrAnimationLayout.setAlpha(f2);
        }
        if (!cOUISearchBar.functionalButtonShouldShow() || (searchBarFunctionButton = cOUISearchBar.mFunctionalButton) == null) {
            return;
        }
        searchBarFunctionButton.setTranslationX(((0 - r3) * f2) + cOUISearchBar.mFunctionalButtonStartX);
        float f5 = cOUISearchBar.mFunctionalInitScaleExpand;
        float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, f5, f2, f5);
        cOUISearchBar.mFunctionalButton.setScaleX(fM);
        cOUISearchBar.mFunctionalButton.setScaleY(fM);
        cOUISearchBar.mFunctionalButton.setAlpha(f2);
        updateBlurWithAnimationProgress(f4, cOUISearchBar.mFunctionalButton);
    }

    /* renamed from: $r8$lambda$mA-1t2V8z87LzP0l6C2KMRsUfyc, reason: not valid java name */
    public static void m8922$r8$lambda$mA1t2V8z87LzP0l6C2KMRsUfyc(COUISearchBar cOUISearchBar, float f) {
        if (f >= 500.0f) {
            cOUISearchBar.setSearchBarToolbarFadeAnimating(false);
            cOUISearchBar.setVisibility(0);
            setAlpha2Child(1.0f, cOUISearchBar);
            cOUISearchBar.setToolBarAlpha(0.0f);
            cOUISearchBar.setToolBarScale(0.0f);
            cOUISearchBar.setToolBarChildVisibility(8);
            cOUISearchBar.endAnimateToEditState();
        } else if (f < 500.0f) {
            cOUISearchBar.setSearchBarToolbarFadeAnimating(false);
            cOUISearchBar.setVisibility(8);
            setAlpha2Child(1.0f, cOUISearchBar);
            cOUISearchBar.setToolBarAlpha(1.0f);
            cOUISearchBar.setToolBarScale(1.0f);
            cOUISearchBar.setToolBarChildVisibility(0);
            cOUISearchBar.endAnimateToNormalState();
        }
        cOUISearchBar.updateSearchBackgroundTouchDeformation();
        cOUISearchBar.updateButtonTouchDeformation();
    }

    static {
        new COUIMoveEaseInterpolator();
        TYPE_NAME = new String[]{"TYPE_INSTANT_SEARCH", "TYPE_NON_INSTANT_SEARCH"};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0626  */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public COUISearchBar(android.content.Context r26, android.util.AttributeSet r27, int r28, int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.searchview.COUISearchBar.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    public static int calculateRelativeTop(int i, int i2, int i3) {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(i2, i3, 2, i);
    }

    public static void configImageViewDrawable(ImageView imageView, Drawable drawable, int i) {
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
            imageView.setClickable(true);
            if (drawable != null) {
                int intrinsicWidth = (i - drawable.getIntrinsicWidth()) / 2;
                imageView.setPadding(intrinsicWidth, 0, intrinsicWidth, 0);
            }
        }
    }

    private int getInternalPaddingEnd() {
        return this.mUseResponsivePadding ? this.mResponsiveHorizontalPadding[this.mResponsiveWidthSize] : getPaddingEnd();
    }

    private int getInternalPaddingStart() {
        return this.mUseResponsivePadding ? this.mResponsiveHorizontalPadding[this.mResponsiveWidthSize] : getPaddingStart();
    }

    private int getMeltBallParamThirdPx() {
        return Math.round(TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics()));
    }

    private int getOuterButtonCount() {
        boolean zShouldLayoutOut = shouldLayoutOut(this.mOuterPrimaryButton);
        boolean zShouldLayoutOut2 = shouldLayoutOut(this.mOuterSecondaryButton);
        return (zShouldLayoutOut2 ? 1 : 0) + (zShouldLayoutOut ? 1 : 0);
    }

    private View getSearchEditOrAnimationLayout() {
        COUIHintAnimationLayout hintLayoutMayBeNull = this.mSearchBarBackgroundView.getHintLayoutMayBeNull();
        SearchBarBackgroundView searchBarBackgroundView = this.mSearchBarBackgroundView;
        return hintLayoutMayBeNull != null ? searchBarBackgroundView.getHintLayoutMayBeNull() : searchBarBackgroundView.getSearchEditText();
    }

    private float getToolbarTitleBaseAlpha() {
        return 1.0f;
    }

    public static int measureView(View view, int i, int i2) {
        view.measure(i, i2);
        return view.getMeasuredWidth();
    }

    public static void resetViewState$1(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationX(0.0f);
        view.setRenderEffect(null);
    }

    public static void setAlpha2Child(float f, View view) {
        ViewGroup viewGroup;
        int childCount;
        if (!(view instanceof ViewGroup) || (childCount = (viewGroup = (ViewGroup) view).getChildCount()) <= 0) {
            view.setAlpha(f);
            return;
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null && childAt.getVisibility() == 0) {
                childAt.setAlpha(f);
            }
        }
    }

    private void setBlurEffectEnable(boolean z) {
        SearchBarFunctionButton searchBarFunctionButton = this.mFunctionalButton;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setBlurEffectEnable(z);
        }
        this.mSearchBarBackgroundView.setBlurEffectEnable(z);
        SearchBarIconButton searchBarIconButton = this.mNavigationView;
        if (searchBarIconButton != null) {
            searchBarIconButton.setBlurEffectEnable(z);
        }
        SearchBarIconButton searchBarIconButton2 = this.mOuterPrimaryButton;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setBlurEffectEnable(z);
        }
        SearchBarIconButton searchBarIconButton3 = this.mOuterSecondaryButton;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setBlurEffectEnable(z);
        }
    }

    private void setCausticShadowEffectEnable(boolean z) throws Resources.NotFoundException {
        updateDropShadow(1.0f);
    }

    private void setMenuItem(MenuItem menuItem) {
        this.mMenuItem = menuItem;
        if (menuItem == null || menuItem.getActionView() != this) {
            return;
        }
        this.mMenuItem.setActionView((View) null);
    }

    private void setOuterButtonVisibility(int i) {
        if (i == 0 || i == 4 || i == 8) {
            SearchBarIconButton searchBarIconButton = this.mOuterPrimaryButton;
            if (searchBarIconButton != null) {
                searchBarIconButton.setVisibility(i);
            }
            SearchBarIconButton searchBarIconButton2 = this.mOuterSecondaryButton;
            if (searchBarIconButton2 != null) {
                searchBarIconButton2.setVisibility(i);
            }
        }
    }

    private void setSearchBarToolbarFadeAnimating(boolean z) {
        this.mSearchBarBackgroundView.setToolbarFadeAnimating(z);
    }

    private void setSpotlightEffectEnable(boolean z) {
        SearchBarFunctionButton searchBarFunctionButton = this.mFunctionalButton;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setSpotLightEnabled(z);
        }
        this.mSearchBarBackgroundView.setSpotLightEnabled(z);
        SearchBarIconButton searchBarIconButton = this.mNavigationView;
        if (searchBarIconButton != null) {
            searchBarIconButton.setSpotLightEnabled(z);
        }
        SearchBarIconButton searchBarIconButton2 = this.mOuterPrimaryButton;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setSpotLightEnabled(z);
        }
        SearchBarIconButton searchBarIconButton3 = this.mOuterSecondaryButton;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setSpotLightEnabled(z);
        }
    }

    private void setStrokeEffectEnable(boolean z) {
        SearchBarFunctionButton searchBarFunctionButton = this.mFunctionalButton;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setStrokeEffectEnable(z);
        }
        this.mSearchBarBackgroundView.setStrokeEffectEnable(z);
        SearchBarIconButton searchBarIconButton = this.mNavigationView;
        if (searchBarIconButton != null) {
            searchBarIconButton.setStrokeEffectEnable(z);
        }
        SearchBarIconButton searchBarIconButton2 = this.mOuterPrimaryButton;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setStrokeEffectEnable(z);
        }
        SearchBarIconButton searchBarIconButton3 = this.mOuterSecondaryButton;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setStrokeEffectEnable(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setToolBarAlpha(float f) {
    }

    private void setToolBarChildVisibility(int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setToolBarScale(float f) {
    }

    private void setToolbarSearchIconAlpha(float f) {
    }

    public static boolean shouldLayoutOut(View view) {
        if (view == null) {
            return false;
        }
        return view instanceof ImageView ? (((ImageView) view).getDrawable() == null || view.getVisibility() == 8) ? false : true : view.getVisibility() != 8;
    }

    public static void updateBlurWithAnimationProgress(float f, View view) {
        if (view != null && MaterialUtils.isBlurEnable(view.getContext())) {
            float f2 = f * 30.0f;
            view.setRenderEffect(RenderEffect.createBlurEffect(f2, f2, Shader.TileMode.DECAL));
        }
    }

    public static Drawable zoomDrawable(Drawable drawable, int i, int i2) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return new BitmapDrawable(Bitmap.createScaledBitmap(bitmapCreateBitmap, i, i2, true));
    }

    public final void checkAllStateAnimationsEnded() {
        if (this.mStateAnimEnded && this.mFunBtnAnimEnded && this.mOuterBtnAnimEnded) {
            updateButtonTouchDeformation();
            SearchBarBackgroundView searchBarBackgroundView = this.mSearchBarBackgroundView;
            if (searchBarBackgroundView != null) {
                searchBarBackgroundView.setRenderEffect(null);
            }
            float f = this.mLastStateAnimEndValue;
            if (f >= 500.0f) {
                endAnimateToEditState();
            } else if (f < 500.0f) {
                endAnimateToNormalState();
                SearchBarFunctionButton searchBarFunctionButton = this.mFunctionalButton;
                if (searchBarFunctionButton != null) {
                    searchBarFunctionButton.setScaleX(0.0f);
                    this.mFunctionalButton.setScaleY(0.0f);
                }
                COUIMaterialEffect.setMetaBallParams(this.mSearchBarBackgroundView, null);
                if (this.mBallArraySet == null) {
                    this.mBallArraySet = new ArraySet();
                }
                this.mBallArraySet.clear();
                this.mBallArraySet.add(this.mSearchBarBackgroundView);
                COUIMaterialEffect.setMetaBallChain(this.mBallArraySet);
            }
            SearchBarBackgroundView searchBarBackgroundView2 = this.mSearchBarBackgroundView;
            searchBarBackgroundView2.mIsAnimating = false;
            searchBarBackgroundView2.mAnimEditFrameMaxWidth = -1;
            searchBarBackgroundView2.mAnimEditFrameMinWidth = -1;
            searchBarBackgroundView2.mCurrentAnimClipWidth = -1;
            View searchEditOrAnimationLayout = searchBarBackgroundView2.getSearchEditOrAnimationLayout();
            if (searchEditOrAnimationLayout != null) {
                searchEditOrAnimationLayout.setClipBounds(null);
            }
            searchBarBackgroundView2.requestLayout();
            if (SearchBarBackgroundView.shouldLayoutOut(searchBarBackgroundView2.mInnerPrimaryButton)) {
                searchBarBackgroundView2.mInnerPrimaryButton.setTranslationX(0.0f);
            }
            if (SearchBarBackgroundView.shouldLayoutOut(searchBarBackgroundView2.mInnerSecondaryButton)) {
                searchBarBackgroundView2.mInnerSecondaryButton.setTranslationX(0.0f);
            }
        }
    }

    public final void dispatchMaterialEffectType() {
        SearchBarBackgroundView searchBarBackgroundView = this.mSearchBarBackgroundView;
        if (searchBarBackgroundView != null) {
            searchBarBackgroundView.setMaterialEffectType(this.mMaterialType);
        }
        SearchBarFunctionButton searchBarFunctionButton = this.mFunctionalButton;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setMaterialEffectType(this.mMaterialType);
        }
        SearchBarIconButton searchBarIconButton = this.mNavigationView;
        if (searchBarIconButton != null) {
            searchBarIconButton.setMaterialEffectType(this.mMaterialType);
        }
        SearchBarIconButton searchBarIconButton2 = this.mOuterPrimaryButton;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setMaterialEffectType(this.mMaterialType);
        }
        SearchBarIconButton searchBarIconButton3 = this.mOuterSecondaryButton;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setMaterialEffectType(this.mMaterialType);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void endAnimateToEditState() {
        int i = this.mSearchViewType;
        if (i != 0) {
            if (i == 1) {
                this.mSearchBarBackgroundView.setDividerAlpha(1.0f);
                if (functionalButtonShouldShow()) {
                    resetViewState$1(this.mFunctionalButton);
                    return;
                }
                return;
            }
            return;
        }
        if (shouldLayoutOut(this.mOuterPrimaryButton)) {
            resetViewState$1(this.mOuterPrimaryButton);
        }
        if (shouldLayoutOut(this.mOuterSecondaryButton)) {
            resetViewState$1(this.mOuterSecondaryButton);
        }
        if (functionalButtonShouldShow()) {
            resetViewState$1(this.mFunctionalButton);
        }
        setOuterButtonVisibility(8);
    }

    public final void endAnimateToNormalState() {
        int i = this.mSearchViewType;
        if (i == 0) {
            if (shouldLayoutOut(this.mOuterPrimaryButton)) {
                resetViewState$1(this.mOuterPrimaryButton);
            }
            if (shouldLayoutOut(this.mOuterSecondaryButton)) {
                resetViewState$1(this.mOuterSecondaryButton);
            }
        } else if (i == 1) {
            this.mSearchBarBackgroundView.setDividerAlpha(0.0f);
        }
        if (functionalButtonShouldShow()) {
            resetViewState$1(this.mFunctionalButton);
            this.mFunctionalButton.setVisibility(8);
        }
        requestLayout();
    }

    public final ImageView ensureImageView(int i, Drawable drawable) {
        ImageView imageView = new ImageView(getContext());
        COUIRippleDrawableUtil.setIconPressRippleDrawable(i, imageView);
        this.mSearchBarBackgroundView.addView(imageView);
        return imageView;
    }

    public final boolean functionalButtonShouldShow() {
        SearchBarFunctionButton searchBarFunctionButton = this.mFunctionalButton;
        if (searchBarFunctionButton == null) {
            return false;
        }
        return (searchBarFunctionButton.getVisibility() == 8 && this.mHideFunctionalButton) ? false : true;
    }

    public TextView getFunctionalButton() {
        return this.mFunctionalButton;
    }

    public COUIHintAnimationLayout getHintAnimationLayout() {
        return this.mSearchBarBackgroundView.getHintAnimationLayout();
    }

    public View getInnerPrimaryButton() {
        return this.mSearchBarBackgroundView.getInnerPrimaryButton();
    }

    public View getInnerSecondaryButton() {
        return this.mSearchBarBackgroundView.getInnerSecondaryButton();
    }

    public boolean getInputMethodAnimationEnabled() {
        return this.mInputMethodAnimationEnabled;
    }

    public View getNavigationView() {
        return this.mNavigationView;
    }

    public View getOuterPrimaryButton() {
        return this.mOuterPrimaryButton;
    }

    public View getOuterSecondaryButton() {
        return this.mOuterSecondaryButton;
    }

    public View getQuickDeleteButton() {
        return this.mSearchBarBackgroundView.getQuickDeleteButton();
    }

    public EditText getSearchEditText() {
        return this.mSearchBarBackgroundView.getSearchEditText();
    }

    public int getSearchState() {
        return this.mState.get();
    }

    @Deprecated
    public float getSearchViewAnimateHeightPercent() {
        return 1.0f;
    }

    public final void initFunctionButton() {
        if (this.mHideFunctionalButton) {
            COUILog.i("COUISearchBar", "mHideFunctionalButton is true");
            return;
        }
        SearchBarFunctionButton searchBarFunctionButton = new SearchBarFunctionButton(getContext());
        this.mFunctionalButton = searchBarFunctionButton;
        searchBarFunctionButton.setMaxLines(1);
        this.mFunctionalButton.setEllipsize(TextUtils.TruncateAt.END);
        this.mFunctionalButton.setTextAppearance(getContext(), R.style.couiTextAppearanceButton);
        this.mFunctionalButton.setText(R.string.coui_search_view_cancel);
        SearchBarFunctionButton searchBarFunctionButton2 = this.mFunctionalButton;
        Resources resources = getResources();
        Resources.Theme theme = getContext().getTheme();
        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
        searchBarFunctionButton2.setTextColor(resources.getColor(R.color.coui_searchview_cancel_button_color, theme));
        this.mFunctionalButton.setClickable(true);
        this.mFunctionalButton.setFocusable(true);
        this.mFunctionalButton.setAlpha(0.0f);
        this.mFunctionalButton.setVisibility(8);
        this.mFunctionalButton.setTextSize(0, COUIChangeTextUtil.getSuitableFontSize(this.mFunctionalButton.getTextSize(), getContext().getResources().getConfiguration().fontScale, 2));
        addView(this.mFunctionalButton);
        this.mSearchBarBackgroundView.mFunctionalButton = this.mFunctionalButton;
    }

    public final boolean isRtl$1() {
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        return getLayoutDirection() == 1;
    }

    public final void layoutOuterButton() {
        boolean zIsRtl$1 = isRtl$1();
        SearchBarBackgroundView searchBarBackgroundView = this.mSearchBarBackgroundView;
        if (!zIsRtl$1) {
            int right = searchBarBackgroundView.getRight() + this.mOuterButtonGap;
            if (shouldLayoutOut(this.mOuterPrimaryButton)) {
                int iCalculateRelativeTop = calculateRelativeTop(0, getMeasuredHeight(), this.mOuterPrimaryButton.getMeasuredHeight());
                SearchBarIconButton searchBarIconButton = this.mOuterPrimaryButton;
                searchBarIconButton.layout(right, iCalculateRelativeTop, searchBarIconButton.getMeasuredWidth() + right, this.mOuterPrimaryButton.getMeasuredHeight() + iCalculateRelativeTop);
                right += this.mOuterPrimaryButton.getMeasuredWidth() + this.mOuterButtonGap;
            }
            if (shouldLayoutOut(this.mOuterSecondaryButton)) {
                int iCalculateRelativeTop2 = calculateRelativeTop(0, getMeasuredHeight(), this.mOuterSecondaryButton.getMeasuredHeight());
                SearchBarIconButton searchBarIconButton2 = this.mOuterSecondaryButton;
                searchBarIconButton2.layout(right, iCalculateRelativeTop2, searchBarIconButton2.getMeasuredWidth() + right, this.mOuterSecondaryButton.getMeasuredHeight() + iCalculateRelativeTop2);
                return;
            }
            return;
        }
        int left = searchBarBackgroundView.getLeft() - this.mOuterButtonGap;
        if (shouldLayoutOut(this.mOuterPrimaryButton)) {
            int iCalculateRelativeTop3 = calculateRelativeTop(0, getMeasuredHeight(), this.mOuterPrimaryButton.getMeasuredHeight());
            SearchBarIconButton searchBarIconButton3 = this.mOuterPrimaryButton;
            searchBarIconButton3.layout(left - searchBarIconButton3.getMeasuredWidth(), iCalculateRelativeTop3, left, this.mOuterPrimaryButton.getMeasuredHeight() + iCalculateRelativeTop3);
            left -= this.mOuterPrimaryButton.getMeasuredWidth();
        }
        if (shouldLayoutOut(this.mOuterSecondaryButton)) {
            int i = left - this.mOuterButtonGap;
            int iCalculateRelativeTop4 = calculateRelativeTop(0, getMeasuredHeight(), this.mOuterSecondaryButton.getMeasuredHeight());
            SearchBarIconButton searchBarIconButton4 = this.mOuterSecondaryButton;
            searchBarIconButton4.layout(i - searchBarIconButton4.getMeasuredWidth(), iCalculateRelativeTop4, i, this.mOuterSecondaryButton.getMeasuredHeight() + iCalculateRelativeTop4);
        }
    }

    public final void materialSpotLightStateChanged() {
        int i = this.mUseMaterialEffectAttr;
        if (i == 0) {
            setSpotlightEffectEnable(false);
        } else if (i != 1) {
            setSpotlightEffectEnable(this.mSystemSpotLightState);
        } else {
            COUIMaterialStateManager.INSTANCE.getClass();
            setSpotlightEffectEnable(COUIMaterialStateManager.MATERIAL_FEATURE_ENABLE);
        }
    }

    @Override // android.view.CollapsibleActionView
    public final void onActionViewCollapsed() {
    }

    @Override // android.view.CollapsibleActionView
    public final void onActionViewExpanded() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        COUIMaterialStateManager.INSTANCE.addOnMaterialStateChangedListener(this);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        boolean z = this.mLastOrientation != configuration.orientation;
        boolean z2 = (this.mLastScreenWidthDp == configuration.screenWidthDp && this.mLastSmallestScreenWidthDp == configuration.smallestScreenWidthDp) ? false : true;
        if (z || z2) {
            this.mIconExpandAnimation.cancelComplete();
            this.mStateChangedAnimation.cancelComplete();
            this.mFunBtnSpringAnimation.cancelComplete();
            this.mOuterBtnSpringAnimation.cancelComplete();
            this.mFadeInFadeOutAnimation.cancelComplete();
        }
        this.mLastOrientation = configuration.orientation;
        this.mLastScreenWidthDp = configuration.screenWidthDp;
        this.mLastSmallestScreenWidthDp = configuration.smallestScreenWidthDp;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        COUIMaterialStateManager.INSTANCE.removeOnMaterialStateChangedListener(this);
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final CharSequence onDump() {
        return toString();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.mSearchBarBackgroundView.getSearchEditText().getImportantForAccessibility() == 1) {
            return;
        }
        String string = "";
        if (!TextUtils.isEmpty(this.mSearchBarContentDesc)) {
            string = "" + this.mSearchBarContentDesc;
        }
        if (this.mSearchBarBackgroundView.getHintLayoutMayBeNull() != null && this.mSearchBarBackgroundView.getHintLayoutMayBeNull().getCurrentHintTextView() != null) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(string, ",");
            sbM16m.append(this.mSearchBarHintTitleDesc);
            sbM16m.append((Object) this.mSearchBarBackgroundView.getHintLayoutMayBeNull().getCurrentHintTextView().getText());
            string = sbM16m.toString();
        }
        accessibilityNodeInfo.setContentDescription(string);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        int right;
        int iWidth;
        int measuredWidth;
        int internalPaddingStart;
        if (this.mStateChangedAnimation.mRunning || this.mFunBtnSpringAnimation.mRunning || this.mOuterBtnSpringAnimation.mRunning || this.mIconExpandAnimation.mRunning || this.mToolbarIconSpringAnimation.mRunning || this.mFadeInFadeOutAnimation.mRunning) {
            return;
        }
        if (this.mSearchViewType == 1 && shouldLayoutOut(this.mNavigationView)) {
            int iCalculateRelativeTop = calculateRelativeTop(0, getMeasuredHeight(), this.mNavigationView.getMeasuredHeight());
            if (isRtl$1()) {
                int measuredWidth2 = getMeasuredWidth() - getInternalPaddingEnd();
                SearchBarIconButton searchBarIconButton = this.mNavigationView;
                searchBarIconButton.layout(measuredWidth2 - searchBarIconButton.getMeasuredWidth(), iCalculateRelativeTop, measuredWidth2, this.mNavigationView.getMeasuredHeight() + iCalculateRelativeTop);
            } else {
                int internalPaddingStart2 = getInternalPaddingStart();
                SearchBarIconButton searchBarIconButton2 = this.mNavigationView;
                searchBarIconButton2.layout(internalPaddingStart2, iCalculateRelativeTop, searchBarIconButton2.getMeasuredWidth() + internalPaddingStart2, this.mNavigationView.getMeasuredHeight() + iCalculateRelativeTop);
            }
        }
        int iCalculateRelativeTop2 = calculateRelativeTop(0, getMeasuredHeight(), this.mBackgroundRect.height());
        int iHeight = this.mBackgroundRect.height() + iCalculateRelativeTop2;
        boolean zIsRtl$1 = isRtl$1();
        SearchBarIconButton searchBarIconButton3 = this.mNavigationView;
        if (zIsRtl$1) {
            if (shouldLayoutOut(searchBarIconButton3)) {
                measuredWidth = this.mNavigationView.getLeft();
                internalPaddingStart = this.mNavigationButtonEndGap;
            } else {
                measuredWidth = getMeasuredWidth();
                internalPaddingStart = getInternalPaddingStart();
            }
            iWidth = measuredWidth - internalPaddingStart;
            right = iWidth - this.mBackgroundRect.width();
        } else {
            right = shouldLayoutOut(searchBarIconButton3) ? this.mNavigationView.getRight() + this.mNavigationButtonEndGap : getInternalPaddingStart();
            iWidth = this.mBackgroundRect.width() + right;
        }
        this.mBackgroundRect.set(right, iCalculateRelativeTop2, iWidth, iHeight);
        this.mSearchBarBackgroundView.layout(right, iCalculateRelativeTop2, iWidth, iHeight);
        int i5 = this.mSearchViewType;
        if (i5 == 0) {
            int internalPaddingStart3 = isRtl$1() ? getInternalPaddingStart() : getMeasuredWidth() - getInternalPaddingEnd();
            if (shouldLayoutOut(this.mFunctionalButton)) {
                Rect rect = this.mBackgroundRect;
                int iCalculateRelativeTop3 = calculateRelativeTop(rect.top, rect.height(), this.mFunctionalButton.getMeasuredHeight());
                boolean zIsRtl$12 = isRtl$1();
                SearchBarFunctionButton searchBarFunctionButton = this.mFunctionalButton;
                if (zIsRtl$12) {
                    searchBarFunctionButton.layout(internalPaddingStart3, iCalculateRelativeTop3, searchBarFunctionButton.getMeasuredWidth() + internalPaddingStart3, this.mFunctionalButton.getMeasuredHeight() + iCalculateRelativeTop3);
                } else {
                    searchBarFunctionButton.layout(internalPaddingStart3 - searchBarFunctionButton.getMeasuredWidth(), iCalculateRelativeTop3, internalPaddingStart3, this.mFunctionalButton.getMeasuredHeight() + iCalculateRelativeTop3);
                }
            }
            if (getOuterButtonCount() == 1) {
                layoutOuterButton();
            }
        } else if (i5 == 1) {
            layoutOuterButton();
        }
        SearchBarBackgroundView searchBarBackgroundView = this.mSearchBarBackgroundView;
        Rect rect2 = this.mBackgroundRect;
        searchBarBackgroundView.mDrawingBounds.set(0.0f, 0.0f, rect2.right - rect2.left, rect2.bottom - rect2.top);
        boolean z2 = this.mNoShadowInNormalState;
        if (!z2) {
            updateDropShadow(1.0f);
        } else if (z2 && this.mState.get() == 0) {
            updateDropShadow(0.0f);
        }
        if (this.mNoMaterialInContent && this.mState.get() == 0) {
            updateMaterial(0.0f);
        }
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final void onMaterialStateChange(int i, boolean z) throws Resources.NotFoundException {
        if (i == 1) {
            this.mSystemStrokeState = z;
            int i2 = this.mUseMaterialEffectAttr;
            if (i2 == 0) {
                setStrokeEffectEnable(false);
                return;
            } else if (i2 != 1) {
                setStrokeEffectEnable(z);
                return;
            } else {
                setStrokeEffectEnable(true);
                return;
            }
        }
        if (i == 2) {
            this.mSystemBlurState = z;
            int i3 = this.mUseMaterialEffectAttr;
            if (i3 == 0) {
                setBlurEffectEnable(false);
                return;
            } else if (i3 != 1) {
                setBlurEffectEnable(z);
                return;
            } else {
                setBlurEffectEnable(true);
                return;
            }
        }
        if (i == 4) {
            this.mSystemSpotLightState = z;
            materialSpotLightStateChanged();
            return;
        }
        if (i == 8) {
            this.mSystemCausticShadowState = z;
            int i4 = this.mUseMaterialEffectAttr;
            if (i4 == 0) {
                setCausticShadowEffectEnable(false);
            } else if (i4 != 1) {
                setCausticShadowEffectEnable(z);
            } else {
                COUIMaterialStateManager.INSTANCE.getClass();
                setCausticShadowEffectEnable(COUIMaterialStateManager.MATERIAL_FEATURE_ENABLE);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredWidth;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            this.mResponsiveWidthSize = 0;
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
            this.mResponsiveWidthSize = 1;
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
            this.mResponsiveWidthSize = 2;
        }
        int measuredWidth2 = (getMeasuredWidth() - getInternalPaddingStart()) - getInternalPaddingEnd();
        if (shouldLayoutOut(this.mNavigationView) && this.mSearchViewType == 1) {
            measuredWidth2 = (measuredWidth2 - measureView(this.mNavigationView, View.MeasureSpec.makeMeasureSpec(this.mNavigationButtonWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mNavigationButtonWidth, 1073741824))) - this.mNavigationButtonEndGap;
        }
        int outerButtonCount = getOuterButtonCount();
        if (this.mSearchViewType == 1 || outerButtonCount == 1) {
            if (shouldLayoutOut(this.mOuterPrimaryButton)) {
                measuredWidth2 = (measuredWidth2 - measureView(this.mOuterPrimaryButton, View.MeasureSpec.makeMeasureSpec(this.mOuterButtonWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mOuterButtonWidth, 1073741824))) - this.mOuterButtonGap;
            }
            if (shouldLayoutOut(this.mOuterSecondaryButton)) {
                measuredWidth2 = (measuredWidth2 - measureView(this.mOuterSecondaryButton, View.MeasureSpec.makeMeasureSpec(this.mOuterButtonWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mOuterButtonWidth, 1073741824))) - this.mOuterButtonGap;
            }
        }
        if (shouldLayoutOut(this.mFunctionalButton)) {
            measureView(this.mFunctionalButton, View.MeasureSpec.makeMeasureSpec(this.mFunctionButtonMaxWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
        }
        int i3 = this.mSearchViewType;
        if (i3 != 0) {
            if (i3 == 1) {
                Rect rect = this.mBackgroundRect;
                int iMax = (int) Float.max(this.mCollapsedMinHeight, this.mNormalBackgroundHeight);
                if (rect != null) {
                    rect.set(0, 0, measuredWidth2, iMax);
                }
                measureView(this.mSearchBarBackgroundView, View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mNormalBackgroundHeight, 1073741824));
                return;
            }
            return;
        }
        int internalPaddingEnd = !functionalButtonShouldShow() ? getInternalPaddingEnd() : this.mFunctionalButton.getMeasuredWidth() + this.mFunctionButtonStartGap + getInternalPaddingEnd();
        if (this.mState.get() != 1) {
            measuredWidth = measuredWidth2;
        } else {
            measuredWidth = (getMeasuredWidth() - getInternalPaddingStart()) - internalPaddingEnd;
            this.mSearchViewBackgroundMinWidth = measuredWidth;
        }
        this.mSearchViewBackgroundMaxWidth = measuredWidth2;
        Rect rect2 = this.mBackgroundRect;
        int iMax2 = (int) Float.max(this.mCollapsedMinHeight, this.mNormalBackgroundHeight);
        if (rect2 != null) {
            rect2.set(0, 0, measuredWidth, iMax2);
        }
        measureView(this.mSearchBarBackgroundView, View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mNormalBackgroundHeight, 1073741824));
    }

    public final void setCausticShadow(float f, View view) throws Resources.NotFoundException {
        ShadowUtils.setElevationToView(view, 6, 0, 0, f);
        int color = getResources().getColor(R.color.coui_caustic_color_1);
        COUIMaterialEffect.setOutlineCausticShadowColor(view, Color.argb((int) (Color.alpha(color) * f), Color.red(color), Color.green(color), Color.blue(color)));
        COUIMaterialEffect.setOutlineCausticShadowLayout(view, getResources().getDimensionPixelOffset(R.dimen.coui_caustic_layout_l_level2), getResources().getDimensionPixelOffset(R.dimen.coui_caustic_layout_t_level2), getResources().getDimensionPixelOffset(R.dimen.coui_caustic_layout_r_level2), getResources().getDimensionPixelOffset(R.dimen.coui_caustic_layout_b_level2));
        COUIMaterialEffect.setOutlineCausticShadowParams(view, getResources().getDimensionPixelOffset(R.dimen.coui_caustic_layout_sdf_level2));
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        SearchBarFunctionButton searchBarFunctionButton = this.mFunctionalButton;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setEnabled(z);
        }
        this.mSearchBarBackgroundView.setEnabled(z);
        SearchBarIconButton searchBarIconButton = this.mNavigationView;
        if (searchBarIconButton != null) {
            searchBarIconButton.setEnabled(z);
        }
        SearchBarIconButton searchBarIconButton2 = this.mOuterPrimaryButton;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setEnabled(z);
        }
        SearchBarIconButton searchBarIconButton3 = this.mOuterSecondaryButton;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setEnabled(z);
        }
    }

    @Deprecated
    public void setExtraActivateMarginTop(int i) {
    }

    public void setFunctionalButtonText(String str) {
        if (functionalButtonShouldShow()) {
            this.mFunctionalButton.setText(str);
        }
    }

    public void setHideFunctionalButton(boolean z) {
        if (this.mHideFunctionalButton != z) {
            this.mHideFunctionalButton = z;
            SearchBarFunctionButton searchBarFunctionButton = this.mFunctionalButton;
            if (z) {
                searchBarFunctionButton.setVisibility(8);
            } else {
                if (searchBarFunctionButton == null) {
                    initFunctionButton();
                }
                this.mFunctionalButton.setVisibility(0);
            }
            requestLayout();
        }
    }

    public void setInnerPrimaryButton(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i = this.mIconMaxWidth;
        if (intrinsicWidth > i) {
            drawable = zoomDrawable(drawable, (int) (i * getResources().getDisplayMetrics().density), (int) (this.mIconMaxHeight * getResources().getDisplayMetrics().density));
        }
        if (this.mSearchBarBackgroundView.getInnerPrimaryButton() == null) {
            this.mSearchBarBackgroundView.setInnerPrimaryButton(ensureImageView(this.mInnerIconSize / 2, drawable));
        }
        if (this.mSearchBarBackgroundView.getInnerPrimaryButton() != null) {
            configImageViewDrawable(this.mSearchBarBackgroundView.getInnerPrimaryButton(), drawable, this.mInnerIconSize);
        }
    }

    public void setInnerSecondaryButton(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i = this.mIconMaxWidth;
        if (intrinsicWidth > i) {
            drawable = zoomDrawable(drawable, (int) (i * getResources().getDisplayMetrics().density), (int) (this.mIconMaxHeight * getResources().getDisplayMetrics().density));
        }
        if (this.mSearchBarBackgroundView.getInnerSecondaryButton() == null) {
            this.mSearchBarBackgroundView.setInnerSecondaryButton(ensureImageView(this.mInnerIconSize / 2, drawable));
        }
        if (this.mSearchBarBackgroundView.getInnerSecondaryButton() != null) {
            configImageViewDrawable(this.mSearchBarBackgroundView.getInnerSecondaryButton(), drawable, this.mInnerIconSize);
        }
    }

    public void setInputMethodAnimationEnabled(boolean z) {
        this.mInputMethodAnimationEnabled = z;
    }

    public void setIsDrawableMaterialEffect(boolean z) {
        if (this.mIsDrawableMaterialEffect == z) {
            return;
        }
        this.mIsDrawableMaterialEffect = z;
        syncNoBlurMaterialToChildren();
    }

    public void setMaterialEffectType(int i) {
        if (this.mMaterialType == i) {
            return;
        }
        this.mMaterialType = i;
        dispatchMaterialEffectType();
    }

    @Deprecated
    public void setMaterialForceState(int i) {
        setUseMaterialEffectAttr(i);
    }

    public void setNavigationViewDrawable(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i = this.mIconMaxWidth;
        if (intrinsicWidth > i) {
            drawable = zoomDrawable(drawable, (int) (i * getResources().getDisplayMetrics().density), (int) (this.mIconMaxHeight * getResources().getDisplayMetrics().density));
        }
        if (this.mNavigationView == null) {
            SearchBarIconButton searchBarIconButton = new SearchBarIconButton(getContext(), this.mIsDrawableMaterialEffect, this.mStrokeEffectForceDark);
            this.mNavigationView = searchBarIconButton;
            searchBarIconButton.setMaterialEffectType(this.mMaterialType);
            addView(this.mNavigationView);
        }
        SearchBarIconButton searchBarIconButton2 = this.mNavigationView;
        if (searchBarIconButton2 != null) {
            configImageViewDrawable(searchBarIconButton2, drawable, this.mOuterButtonWidth);
        }
    }

    @Deprecated
    public void setNoBlurEffect(boolean z) {
        setIsDrawableMaterialEffect(z);
    }

    public void setNoBlurSolidColor(int i) {
        if (this.mNoBlurSolidColor == i) {
            return;
        }
        this.mNoBlurSolidColor = i;
        if (this.mIsDrawableMaterialEffect) {
            syncNoBlurMaterialToChildren();
        }
    }

    public void setNoMaterialInContent(boolean z) {
        this.mNoMaterialInContent = z;
        this.mSearchBarBackgroundView.setNoMaterialInContent(z);
        setOuterButtonInContent(z);
    }

    public void setNoShadowInNormalState(boolean z) {
        this.mNoShadowInNormalState = z;
    }

    public void setOnAnimationListener(OnAnimationListener onAnimationListener) {
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mSearchBarBackgroundView.setOnClickListener(onClickListener);
    }

    public void setOnSearchBarBackgroundBoundsChangedListener(OnSearchBarBackgroundBoundsChangedListener onSearchBarBackgroundBoundsChangedListener) {
    }

    public void setOuterButtonInContent(boolean z) {
        SearchBarIconButton searchBarIconButton = this.mOuterPrimaryButton;
        if (searchBarIconButton != null) {
            searchBarIconButton.setNoMaterialInContent(z);
        }
        SearchBarIconButton searchBarIconButton2 = this.mOuterSecondaryButton;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setNoMaterialInContent(z);
        }
    }

    public final void setOuterButtonNoBlurConfig() {
        SearchBarIconButton searchBarIconButton = this.mNavigationView;
        if (searchBarIconButton != null) {
            searchBarIconButton.setCrossWindowBlurEffect(this.mNoBlurSolidColor, this.mIsDrawableMaterialEffect, this.mStrokeEffectForceDark);
        }
        SearchBarIconButton searchBarIconButton2 = this.mOuterPrimaryButton;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setCrossWindowBlurEffect(this.mNoBlurSolidColor, this.mIsDrawableMaterialEffect, this.mStrokeEffectForceDark);
        }
        SearchBarIconButton searchBarIconButton3 = this.mOuterSecondaryButton;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setCrossWindowBlurEffect(this.mNoBlurSolidColor, this.mIsDrawableMaterialEffect, this.mStrokeEffectForceDark);
        }
    }

    public void setOuterPrimaryButton(Drawable drawable) {
        SearchBarIconButton searchBarIconButton = this.mOuterPrimaryButton;
        if (drawable != null) {
            if (searchBarIconButton == null) {
                SearchBarIconButton searchBarIconButton2 = new SearchBarIconButton(getContext(), this.mIsDrawableMaterialEffect, this.mStrokeEffectForceDark);
                this.mOuterPrimaryButton = searchBarIconButton2;
                searchBarIconButton2.setMaterialEffectType(this.mMaterialType);
                addView(this.mOuterPrimaryButton);
            }
            SearchBarIconButton searchBarIconButton3 = this.mOuterPrimaryButton;
            if (searchBarIconButton3 != null) {
                configImageViewDrawable(searchBarIconButton3, drawable, this.mOuterButtonWidth);
                setOuterButtonNoBlurConfig();
            }
        } else if (searchBarIconButton != null) {
            removeView(searchBarIconButton);
            this.mOuterPrimaryButton = null;
        }
        setOuterButtonInContent(this.mNoMaterialInContent);
    }

    public void setOuterSecondaryButton(Drawable drawable) {
        SearchBarIconButton searchBarIconButton = this.mOuterSecondaryButton;
        if (drawable != null) {
            if (searchBarIconButton == null) {
                SearchBarIconButton searchBarIconButton2 = new SearchBarIconButton(getContext(), this.mIsDrawableMaterialEffect, this.mStrokeEffectForceDark);
                this.mOuterSecondaryButton = searchBarIconButton2;
                searchBarIconButton2.setMaterialEffectType(this.mMaterialType);
                addView(this.mOuterSecondaryButton);
            }
            SearchBarIconButton searchBarIconButton3 = this.mOuterSecondaryButton;
            if (searchBarIconButton3 != null) {
                configImageViewDrawable(searchBarIconButton3, drawable, this.mOuterButtonWidth);
                setOuterButtonNoBlurConfig();
            }
        } else if (searchBarIconButton != null) {
            removeView(searchBarIconButton);
            this.mOuterSecondaryButton = null;
        }
        setOuterButtonInContent(this.mNoMaterialInContent);
    }

    public void setSearchAnimateType(int i) {
        if (this.mState.get() == 1) {
            COUILog.d("COUISearchBar", "setSearchAnimateType to " + TYPE_NAME[i] + " is not allowed in STATE_EDIT");
            return;
        }
        this.mSearchViewType = i;
        this.mSearchBarBackgroundView.setSearchAnimateType(i);
        SearchBarFunctionButton searchBarFunctionButton = this.mFunctionalButton;
        if (searchBarFunctionButton != null) {
            int i2 = this.mSearchViewType;
            SearchBarBackgroundView searchBarBackgroundView = this.mSearchBarBackgroundView;
            if (i2 == 0) {
                searchBarBackgroundView.removeView(searchBarFunctionButton);
                removeView(this.mFunctionalButton);
                addView(this.mFunctionalButton);
            } else {
                searchBarBackgroundView.removeView(searchBarFunctionButton);
                removeView(this.mFunctionalButton);
                this.mSearchBarBackgroundView.addView(this.mFunctionalButton);
            }
            this.mFunctionalButton.setSearchAnimateType(this.mSearchViewType);
        }
        requestLayout();
    }

    public void setSearchBackgroundColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            int i = this.mNormalBackgroundColor;
            this.mNormalBackgroundColor = colorStateList.getDefaultColor();
            if (this.mSearchBarBackgroundView.getCurrentBackgroundColor() == i) {
                this.mSearchBarBackgroundView.setCurrentBackgroundColor(this.mNormalBackgroundColor);
            }
            this.mBackgroundColor.setColor(this.mNormalBackgroundColor);
            if (this.mIsDrawableMaterialEffect) {
                setNoBlurSolidColor(i);
            }
            invalidate();
        }
    }

    @Deprecated
    public void setSearchViewAnimateHeightPercent(float f) {
    }

    public void setSearchViewIcon(Drawable drawable) {
        configImageViewDrawable(this.mSearchBarBackgroundView.getSearchIconView(), drawable, this.mInnerIconSize);
    }

    public void setStrokeEffectForceDark(boolean z) {
        if (this.mStrokeEffectForceDark == z) {
            return;
        }
        this.mStrokeEffectForceDark = z;
        syncNoBlurMaterialToChildren();
    }

    public void setTouchAnimationEnabled(boolean z) {
        this.mTouchAnimationEnabled = z;
        if (!z) {
            SearchBarBackgroundView searchBarBackgroundView = this.mSearchBarBackgroundView;
            if (searchBarBackgroundView != null) {
                searchBarBackgroundView.setTouchAnimationReset(false);
                this.mSearchBarBackgroundView.setTouchAnimationEnable(false);
            }
            SearchBarFunctionButton searchBarFunctionButton = this.mFunctionalButton;
            if (searchBarFunctionButton != null) {
                searchBarFunctionButton.setTouchAnimationReset(false);
                this.mFunctionalButton.setTouchAnimationEnable(false);
            }
            SearchBarIconButton searchBarIconButton = this.mNavigationView;
            if (searchBarIconButton != null) {
                searchBarIconButton.setTouchAnimationReset(false);
                this.mNavigationView.setTouchAnimationEnable(false);
            }
            SearchBarIconButton searchBarIconButton2 = this.mOuterPrimaryButton;
            if (searchBarIconButton2 != null) {
                searchBarIconButton2.setTouchAnimationReset(false);
                this.mOuterPrimaryButton.setTouchAnimationEnable(false);
            }
            SearchBarIconButton searchBarIconButton3 = this.mOuterSecondaryButton;
            if (searchBarIconButton3 != null) {
                searchBarIconButton3.setTouchAnimationReset(false);
                this.mOuterSecondaryButton.setTouchAnimationEnable(false);
                return;
            }
            return;
        }
        COUISpringAnimation cOUISpringAnimation = this.mIconExpandAnimation;
        if (cOUISpringAnimation == null || !cOUISpringAnimation.mRunning) {
            COUISpringAnimation cOUISpringAnimation2 = this.mFadeInFadeOutAnimation;
            if (cOUISpringAnimation2 == null || !cOUISpringAnimation2.mRunning) {
                COUISpringAnimation cOUISpringAnimation3 = this.mStateChangedAnimation;
                if (cOUISpringAnimation3 != null && cOUISpringAnimation3.mRunning) {
                    updateSearchBackgroundTouchDeformation();
                    return;
                }
                COUISpringAnimation cOUISpringAnimation4 = this.mFunBtnSpringAnimation;
                if (cOUISpringAnimation4 != null && cOUISpringAnimation4.mRunning) {
                    updateSearchBackgroundTouchDeformation();
                    return;
                }
                COUISpringAnimation cOUISpringAnimation5 = this.mOuterBtnSpringAnimation;
                if (cOUISpringAnimation5 != null && cOUISpringAnimation5.mRunning) {
                    updateSearchBackgroundTouchDeformation();
                } else {
                    updateSearchBackgroundTouchDeformation();
                    updateButtonTouchDeformation();
                }
            }
        }
    }

    public void setUseMaterialEffectAttr(int i) {
        if (this.mUseMaterialEffectAttr == i) {
            return;
        }
        this.mUseMaterialEffectAttr = i;
        if (i == 0) {
            setStrokeEffectEnable(false);
        } else if (i != 1) {
            setStrokeEffectEnable(this.mSystemStrokeState);
        } else {
            setStrokeEffectEnable(true);
        }
        int i2 = this.mUseMaterialEffectAttr;
        if (i2 == 0) {
            setBlurEffectEnable(false);
        } else if (i2 != 1) {
            setBlurEffectEnable(this.mSystemBlurState);
        } else {
            setBlurEffectEnable(true);
        }
        materialSpotLightStateChanged();
    }

    public void setUseResponsivePadding(boolean z) {
        this.mUseResponsivePadding = z;
        requestLayout();
    }

    public final void syncNoBlurMaterialToChildren() {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable;
        SearchBarBackgroundView searchBarBackgroundView = this.mSearchBarBackgroundView;
        boolean z = this.mIsDrawableMaterialEffect;
        boolean z2 = this.mStrokeEffectForceDark;
        int i = this.mNoBlurSolidColor;
        boolean z3 = true;
        if (searchBarBackgroundView.mIsDrawableMaterialEffect != z || searchBarBackgroundView.mStrokeEffectForceDark != z2 || searchBarBackgroundView.mNoBlurSolidColor != i) {
            searchBarBackgroundView.mIsDrawableMaterialEffect = z;
            if (!z) {
                searchBarBackgroundView.mBackgroundColor.setColor(searchBarBackgroundView.mCurrentBackgroundColor);
                COUIShadowEdgeDrawable cOUIShadowEdgeDrawable2 = searchBarBackgroundView.mNoBlurShadowEdge;
                if (cOUIShadowEdgeDrawable2 != null) {
                    cOUIShadowEdgeDrawable2.setCallback(null);
                    searchBarBackgroundView.mNoBlurShadowEdge = null;
                }
            }
            searchBarBackgroundView.mStrokeEffectForceDark = z2;
            COUIShadowEdgeDrawable cOUIShadowEdgeDrawable3 = searchBarBackgroundView.mNoBlurShadowEdge;
            if (cOUIShadowEdgeDrawable3 != null) {
                cOUIShadowEdgeDrawable3.setIsDarkMode(z2 || COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(searchBarBackgroundView.getContext()));
            }
            searchBarBackgroundView.mNoBlurSolidColor = i;
            if (searchBarBackgroundView.mIsDrawableMaterialEffect) {
                searchBarBackgroundView.mBackgroundColor.setColor(i);
                searchBarBackgroundView.refreshMaterialSurfaceEffects();
            }
        }
        SearchBarFunctionButton searchBarFunctionButton = this.mFunctionalButton;
        if (searchBarFunctionButton != null) {
            boolean z4 = this.mIsDrawableMaterialEffect;
            boolean z5 = this.mStrokeEffectForceDark;
            int i2 = this.mNoBlurSolidColor;
            if (searchBarFunctionButton.mIsDrawableMaterialEffect != z4 || searchBarFunctionButton.mStrokeEffectForceDark != z5 || searchBarFunctionButton.mNoBlurSolidColor != i2) {
                searchBarFunctionButton.mIsDrawableMaterialEffect = z4;
                if (!z4 && (cOUIShadowEdgeDrawable = searchBarFunctionButton.mNoBlurShadowEdge) != null) {
                    cOUIShadowEdgeDrawable.setCallback(null);
                    searchBarFunctionButton.mNoBlurShadowEdge = null;
                }
                searchBarFunctionButton.mStrokeEffectForceDark = z5;
                COUIShadowEdgeDrawable cOUIShadowEdgeDrawable4 = searchBarFunctionButton.mNoBlurShadowEdge;
                if (cOUIShadowEdgeDrawable4 != null) {
                    if (!z5 && !COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(searchBarFunctionButton.getContext())) {
                        z3 = false;
                    }
                    cOUIShadowEdgeDrawable4.setIsDarkMode(z3);
                }
                searchBarFunctionButton.mNoBlurSolidColor = i2;
                if (searchBarFunctionButton.isNoBlurMaterialActive() && searchBarFunctionButton.mSearchViewType == 0) {
                    searchBarFunctionButton.mBackgroundColor.setColor(searchBarFunctionButton.mNoBlurSolidColor);
                    searchBarFunctionButton.refreshInstantSearchMaterialSurface();
                }
            }
        }
        setOuterButtonNoBlurConfig();
    }

    public final void updateButtonTouchDeformation() {
        SearchBarFunctionButton searchBarFunctionButton = this.mFunctionalButton;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setTouchAnimationEnable(this.mTouchAnimationEnabled);
        }
        SearchBarIconButton searchBarIconButton = this.mNavigationView;
        if (searchBarIconButton != null) {
            searchBarIconButton.setTouchAnimationEnable(this.mTouchAnimationEnabled);
        }
        SearchBarIconButton searchBarIconButton2 = this.mOuterPrimaryButton;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setTouchAnimationEnable(this.mTouchAnimationEnabled);
        }
        SearchBarIconButton searchBarIconButton3 = this.mOuterSecondaryButton;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setTouchAnimationEnable(this.mTouchAnimationEnabled);
        }
    }

    public final void updateDropShadow(float f) throws Resources.NotFoundException {
        SearchBarFunctionButton searchBarFunctionButton;
        SearchBarFunctionButton searchBarFunctionButton2;
        COUIMaterialStateManager.INSTANCE.getClass();
        if (COUIMaterialStateManager.materialVersionCheck()) {
            float fMax = Math.max(0.0f, Math.min(f, 1.0f));
            boolean z = this.mSystemCausticShadowState;
            SearchBarIconButton searchBarIconButton = this.mNavigationView;
            if (z) {
                setCausticShadow(fMax, searchBarIconButton);
                if (this.mSearchViewType == 0 && (searchBarFunctionButton2 = this.mFunctionalButton) != null) {
                    setCausticShadow(fMax, searchBarFunctionButton2);
                }
                setCausticShadow(fMax, this.mOuterPrimaryButton);
                setCausticShadow(fMax, this.mOuterSecondaryButton);
                setCausticShadow(fMax, this.mSearchBarBackgroundView);
                return;
            }
            COUIMaterialEffect.clearCausticShadow(searchBarIconButton);
            SearchBarFunctionButton searchBarFunctionButton3 = this.mFunctionalButton;
            if (searchBarFunctionButton3 != null) {
                COUIMaterialEffect.clearCausticShadow(searchBarFunctionButton3);
            }
            COUIMaterialEffect.clearCausticShadow(this.mOuterPrimaryButton);
            COUIMaterialEffect.clearCausticShadow(this.mOuterSecondaryButton);
            COUIMaterialEffect.clearCausticShadow(this.mSearchBarBackgroundView);
            ShadowUtils.setElevationToView(this.mNavigationView, 5, 0, 0, fMax);
            if (this.mSearchViewType == 0 && (searchBarFunctionButton = this.mFunctionalButton) != null) {
                ShadowUtils.setElevationToView(searchBarFunctionButton, 5, 0, 0, fMax);
            }
            ShadowUtils.setElevationToView(this.mOuterPrimaryButton, 5, 0, 0, fMax);
            ShadowUtils.setElevationToView(this.mOuterSecondaryButton, 5, 0, 0, fMax);
            ShadowUtils.setElevationToView(this.mSearchBarBackgroundView, 5, 0, 0, fMax);
        }
    }

    public final void updateMaterial(float f) {
        COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeParamsByType;
        COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeParamsByType2;
        COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeParamsByType3;
        COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeParamsByType4;
        if (this.mIsDrawableMaterialEffect) {
            return;
        }
        Context context = getContext();
        if (MaterialUtils.isStrokeEnable(context)) {
            strokeParamsByType = COUIMaterialEffect.getStrokeParamsByType(context, ToolbarMaterialEffectResolver.getCapsuleStrokeEffectType(this.mMaterialType));
            strokeParamsByType3 = COUIMaterialEffect.getStrokeParamsByType(context, strokeParamsByType.getStrokeType() == 2 ? COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT_BASE_2 : strokeParamsByType.getStrokeType() == 1 ? COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT_BASE_1 : COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT);
            strokeParamsByType4 = COUIMaterialEffect.getStrokeParamsByType(context, ToolbarMaterialEffectResolver.getCircleStrokeEffectType(this.mMaterialType));
            strokeParamsByType2 = COUIMaterialEffect.getStrokeParamsByType(context, strokeParamsByType4.getStrokeType() == 2 ? COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT_BASE_2 : strokeParamsByType4.getStrokeType() == 1 ? COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT_BASE_1 : COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT);
        } else {
            strokeParamsByType = null;
            strokeParamsByType2 = null;
            strokeParamsByType3 = null;
            strokeParamsByType4 = null;
        }
        updateMaterialWithResolvedTypes(this.mSearchBarBackgroundView, f, strokeParamsByType3, strokeParamsByType);
        updateMaterialWithResolvedTypes(this.mOuterPrimaryButton, f, strokeParamsByType2, strokeParamsByType4);
        updateMaterialWithResolvedTypes(this.mOuterSecondaryButton, f, strokeParamsByType2, strokeParamsByType4);
        COUIMaterialStateManager.INSTANCE.getClass();
        if (COUIMaterialStateManager.materialVersionCheck()) {
            this.mSearchBarBackgroundView.mBackgroundPaint.setAlpha((int) ((1.0f - Math.max(0.0f, Math.min(f, 1.0f))) * r0.mNormalBackgroundColorAlpha));
            SearchBarIconButton searchBarIconButton = this.mOuterPrimaryButton;
            if (searchBarIconButton != null) {
                searchBarIconButton.mBackgroundPaint.setAlpha((int) ((1.0f - Math.max(0.0f, Math.min(f, 1.0f))) * searchBarIconButton.mNormalBackgroundColorAlpha));
                searchBarIconButton.invalidate();
            }
            SearchBarIconButton searchBarIconButton2 = this.mOuterSecondaryButton;
            if (searchBarIconButton2 != null) {
                searchBarIconButton2.mBackgroundPaint.setAlpha((int) ((1.0f - Math.max(0.0f, Math.min(f, 1.0f))) * searchBarIconButton2.mNormalBackgroundColorAlpha));
                searchBarIconButton2.invalidate();
            }
        }
    }

    public final void updateMaterialWithResolvedTypes(View view, float f, COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeEffectParams, COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeEffectParams2) {
        if (view == null) {
            COUILog.e("COUISearchBar", "updateMaterial view is null");
            return;
        }
        float fMax = Math.max(0.0f, Math.min(f, 1.0f));
        if (MaterialUtils.isBlurEnable(getContext())) {
            COUIMaterialBlurEffect.BlurEffectParams blurParamsByType = COUIMaterialEffect.getBlurParamsByType(view.getContext(), COUIMaterialBlurEffect.BlurEffectType.TYPE_NO_EFFECT);
            COUIMaterialBlurEffect.BlurEffectParams blurParamsByType2 = COUIMaterialEffect.getBlurParamsByType(view.getContext(), ToolbarMaterialEffectResolver.getBlurEffectType(this.mMaterialType));
            COUIMaterialEffect.setViewBlurEffect(view, blurParamsByType, blurParamsByType2, blurParamsByType2, fMax);
        }
        if (!MaterialUtils.isStrokeEnable(getContext()) || strokeEffectParams == null || strokeEffectParams2 == null) {
            return;
        }
        COUIMaterialEffect.setViewStrokeEffect(view, strokeEffectParams, strokeEffectParams2, null, fMax);
    }

    public final void updateSearchBackgroundTouchDeformation() {
        SearchBarBackgroundView searchBarBackgroundView = this.mSearchBarBackgroundView;
        if (searchBarBackgroundView != null) {
            searchBarBackgroundView.setTouchAnimationEnable(this.mTouchAnimationEnabled);
        }
    }

    public COUISearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiSearchBarStyle);
    }

    public COUISearchBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? R.style.Widget_COUI_COUISearchBar_Dark : R.style.Widget_COUI_COUISearchBar);
    }

    public COUISearchBar(Context context) {
        this(context, null);
    }
}
