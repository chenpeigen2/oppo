package com.coui.appcompat.toolbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.ToolbarActionBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ToolbarWidgetWrapper;
import androidx.core.view.ViewCompat;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialBlurEffect;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.COUISubMenuClickListener;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.poplist.PopupMenuConfigRule;
import com.coui.appcompat.searchview.COUISearchBar;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.coui.appcompat.uiutil.UIUtil;
import com.heytap.accessory.constant.AFConstants;
import com.support.toolbar.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@SuppressLint({"RestrictedApi"})
/* loaded from: classes4.dex */
public class COUIToolbar extends Toolbar implements PopupMenuConfigRule {
    private static final int DEFAULT_TEXT_MAX = 24;
    private static final int DEFAULT_TEXT_MIN = 16;
    private static final int SHADOW_CLIP_EXPAND_SIZE_PX = 120;
    private static final String TAG = "Toolbar";
    public static final int TITLE_TYPE_HEAD = 0;
    public static final int TITLE_TYPE_SECONDARY = 1;
    private static final Rect TOOLBAR_OUTSETS = new Rect();
    private MenuPresenter.Callback mActionMenuPresenterCallback;
    private int mButtonGravity;
    private ImageButton mCollapseButtonView;
    private CharSequence mCollapseDescription;
    private Drawable mCollapseIcon;
    private boolean mCollapsible;
    private final COUIRtlSpacingHelper mContentInsets;
    private int mCustomNonBlurFallbackColor;
    private Rect mDisplayFrame;
    private View mDummyView;
    private boolean mEatingHover;
    private boolean mEatingTouch;
    private View mExpandedActionView;
    private ExpandedActionViewMenuPresenter mExpandedMenuPresenter;
    private final int mGapBeforeMenuView;
    private int mGapBetweenNavigationAndTitle;
    private int mGapBetweenSearchViewAndMenu;
    private final int mGapBetweenTextButtonAndMenuView;
    private int mGravity;
    private ToolbarGroupTransitionController mGroupTransitionController;
    private ViewTreeObserver.OnPreDrawListener mGroupTransitionPreDraw;
    private boolean mHasCustomViewBeforeTitle;
    private boolean mHasSearchViewFlag;
    private boolean mIsDrawableMaterialEffect;
    boolean mIsInsidePanel;
    private boolean mIsInsideSideNavigationBar;
    private boolean mIsTiny;
    private boolean mIsTitleCenterStyle;
    private ImageView mLogoView;
    private COUIMaskRippleDrawable mMaskRippleDrawable;
    private int mMaterialType;
    private int mMaxButtonHeight;
    private MenuBuilder.Callback mMenuBuilderCallback;
    private COUIActionMenuView mMenuView;
    private final ActionMenuView.OnMenuItemClickListener mMenuViewItemClickListener;
    private int mMinHeight;
    private ToolbarMaterialEffectDelegate mNavButtonEffectDelegate;
    private ImageButton mNavButtonView;
    private Toolbar.OnMenuItemClickListener mOnMenuItemClickListener;
    private Context mPopupContext;
    private boolean mPopupRuleEnable;
    private int mPopupTheme;
    private int mResId;
    private final int[] mSearchCollapsingMargins;
    private boolean mSearchFullWidthFlag;
    private int mSectionGap;
    private int mSectionGapMediumLarge;
    private final int mSectionGapSmall;
    private View mSegmentButton;
    private final int mSegmentButtonHeight;
    private final int mSegmentButtonMaxWidth;
    private final int mSegmentButtonMinWidth;
    private final Runnable mShowOverflowMenuRunnable;
    private int mStyle;
    private CharSequence mSubtitleText;
    private int mSubtitleTextAppearance;
    private int mSubtitleTextColor;
    private TextView mSubtitleTextView;
    private final int[] mTempMargins;
    private final ArrayList<View> mTempViews;
    private View mTextButton;
    private ToolbarMaterialEffectDelegate mTextButtonEffectDelegate;
    private float mTextMaxSize;
    private float mTextMinSize;
    private ToolbarTextTransitionController mTextTransitionController;
    private ViewTreeObserver.OnPreDrawListener mTextTransitionPreDraw;
    private final RectF mTitleExitOverlayOldRect;
    private CharSequence mTitleExitOverlayOldTitle;
    private boolean mTitleExitOverlayPrepared;
    private TextView mTitleExitOverlayView;
    private int mTitleMarginBottom;
    private int mTitleMarginEnd;
    private int mTitleMarginStart;
    private int mTitleMarginTop;
    private int mTitleMinWidth;
    private int mTitlePaddingBottom;
    private int mTitlePaddingTop;
    private int[] mTitlePosition;
    private CharSequence mTitleText;
    private int mTitleTextAppearance;
    private int mTitleTextColor;
    private final int mTitleTextMinWidth;
    private float mTitleTextSize;
    private TextView mTitleTextView;
    private int mTitleType;
    private int mToolbarCenterTitlePaddingLeft;
    private int mToolbarCenterTitlePaddingRight;
    private int mToolbarHeight;
    private int mToolbarNormalPaddingLeft;
    private int mToolbarNormalPaddingRight;
    private int mToolbarOverFlowPadding;
    private int mUseMaterialEffectAttr;
    private boolean mUseResponsivePadding;
    private Rect mWindowFrame;
    private ToolbarWidgetWrapper mWrapper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.toolbar.COUIToolbar$4, reason: invalid class name */
    /* loaded from: classes7.dex */
    class AnonymousClass4 implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ boolean val$enterOnlyAfterParallelTitleExit;
        final /* synthetic */ CharSequence val$targetTitle;

        public AnonymousClass4(CharSequence charSequence, boolean z) {
            this.val$targetTitle = charSequence;
            this.val$enterOnlyAfterParallelTitleExit = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPreDraw$0() {
            COUIToolbar.this.resetTitleExitOverlayState();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPreDraw$1() {
            COUIToolbar.this.resetTitleExitOverlayState();
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() throws Resources.NotFoundException {
            ViewTreeObserver viewTreeObserver = COUIToolbar.this.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            COUIToolbar.this.mTextTransitionPreDraw = null;
            CharSequence charSequence = this.val$targetTitle;
            if (charSequence != null) {
                COUIToolbar.this.setTitle(charSequence);
            }
            ToolbarTextTransitionController toolbarTextTransitionControllerEnsureTextTransitionController = COUIToolbar.this.ensureTextTransitionController();
            boolean z = this.val$enterOnlyAfterParallelTitleExit;
            COUIToolbar cOUIToolbar = COUIToolbar.this;
            int i = 1;
            if (z) {
                if (cOUIToolbar.mTitleTextView != null) {
                    COUIToolbar.this.mTitleTextView.setAlpha(0.0f);
                }
                TextView textView = COUIToolbar.this.mTitleTextView;
                COUIToolbar$$ExternalSyntheticLambda1 cOUIToolbar$$ExternalSyntheticLambda1 = new COUIToolbar$$ExternalSyntheticLambda1(i);
                cOUIToolbar$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                toolbarTextTransitionControllerEnsureTextTransitionController.startCrossFade(null, textView, cOUIToolbar$$ExternalSyntheticLambda1);
            } else {
                View preparedTitleExitOverlayForAnimation = cOUIToolbar.getPreparedTitleExitOverlayForAnimation();
                TextView textView2 = COUIToolbar.this.mTitleTextView;
                COUIToolbar$$ExternalSyntheticLambda1 cOUIToolbar$$ExternalSyntheticLambda12 = new COUIToolbar$$ExternalSyntheticLambda1(2);
                cOUIToolbar$$ExternalSyntheticLambda12.f$0 = this;
                VarHandle.storeStoreFence();
                toolbarTextTransitionControllerEnsureTextTransitionController.startCrossFade(preparedTitleExitOverlayForAnimation, textView2, cOUIToolbar$$ExternalSyntheticLambda12);
            }
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @FunctionalInterface
    /* loaded from: classes7.dex */
    public interface EditModeTitleExitStarter {
        void startTitleExit(Runnable runnable);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class ExpandedActionViewMenuPresenter implements MenuPresenter {
        MenuItemImpl mCurrentExpandedItem;
        MenuBuilder mMenu;

        private ExpandedActionViewMenuPresenter() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean collapseItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
            if (COUIToolbar.this.mExpandedActionView instanceof CollapsibleActionView) {
                ((CollapsibleActionView) COUIToolbar.this.mExpandedActionView).onActionViewCollapsed();
            }
            COUIToolbar cOUIToolbar = COUIToolbar.this;
            cOUIToolbar.removeView(cOUIToolbar.mExpandedActionView);
            COUIToolbar cOUIToolbar2 = COUIToolbar.this;
            cOUIToolbar2.removeView(cOUIToolbar2.mCollapseButtonView);
            COUIToolbar.this.mExpandedActionView = null;
            COUIToolbar.this.setChildVisibilityForExpandedActionView(false);
            this.mCurrentExpandedItem = null;
            COUIToolbar.this.requestLayout();
            menuItemImpl.setActionViewExpanded(false);
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean expandItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
            COUIToolbar.this.ensureCollapseButtonView();
            ViewParent parent = COUIToolbar.this.mCollapseButtonView.getParent();
            COUIToolbar cOUIToolbar = COUIToolbar.this;
            if (parent != cOUIToolbar) {
                cOUIToolbar.addView(cOUIToolbar.mCollapseButtonView);
            }
            COUIToolbar.this.mExpandedActionView = menuItemImpl.getActionView();
            this.mCurrentExpandedItem = menuItemImpl;
            ViewParent parent2 = COUIToolbar.this.mExpandedActionView.getParent();
            COUIToolbar cOUIToolbar2 = COUIToolbar.this;
            if (parent2 != cOUIToolbar2) {
                LayoutParams layoutParamsGenerateDefaultLayoutParams = cOUIToolbar2.generateDefaultLayoutParams();
                layoutParamsGenerateDefaultLayoutParams.gravity = (COUIToolbar.this.mButtonGravity & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 8388611;
                layoutParamsGenerateDefaultLayoutParams.mViewType = 2;
                COUIToolbar.this.mExpandedActionView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
                COUIToolbar cOUIToolbar3 = COUIToolbar.this;
                cOUIToolbar3.addView(cOUIToolbar3.mExpandedActionView);
            }
            COUIToolbar.this.setChildVisibilityForExpandedActionView(true);
            COUIToolbar.this.requestLayout();
            menuItemImpl.setActionViewExpanded(true);
            if (COUIToolbar.this.mExpandedActionView instanceof CollapsibleActionView) {
                ((CollapsibleActionView) COUIToolbar.this.mExpandedActionView).onActionViewExpanded();
            }
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean flagActionItems() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public MenuView getMenuView(ViewGroup viewGroup) {
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void initForMenu(Context context, MenuBuilder menuBuilder) {
            MenuItemImpl menuItemImpl;
            MenuBuilder menuBuilder2 = this.mMenu;
            if (menuBuilder2 != null && (menuItemImpl = this.mCurrentExpandedItem) != null) {
                menuBuilder2.collapseItemActionView(menuItemImpl);
            }
            this.mMenu = menuBuilder;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void onCloseMenu(MenuBuilder menuBuilder, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public Parcelable onSaveInstanceState() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
            return subMenuBuilder != null && subMenuBuilder.size() > 0;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void setCallback(MenuPresenter.Callback callback) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void updateMenuView(boolean z) {
            if (this.mCurrentExpandedItem != null) {
                MenuBuilder menuBuilder = this.mMenu;
                if (menuBuilder != null) {
                    int size = menuBuilder.size();
                    for (int i = 0; i < size; i++) {
                        if (this.mMenu.getItem(i) == this.mCurrentExpandedItem) {
                            return;
                        }
                    }
                }
                collapseItemActionView(this.mMenu, this.mCurrentExpandedItem);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public enum MaterialEffectState {
        FORCE_ENABLE(1),
        FORCE_DISABLE(-1),
        FOLLOW_SYSTEM(0);

        private final int mValue;

        MaterialEffectState(int i) {
            this.mValue = i;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    public COUIToolbar(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        int i3;
        super(context, attributeSet, i);
        COUIRtlSpacingHelper cOUIRtlSpacingHelper = new COUIRtlSpacingHelper();
        this.mContentInsets = cOUIRtlSpacingHelper;
        this.mTempViews = new ArrayList<>();
        this.mTempMargins = new int[2];
        this.mMenuViewItemClickListener = new ActionMenuView.OnMenuItemClickListener() { // from class: com.coui.appcompat.toolbar.COUIToolbar.1
            @Override // androidx.appcompat.widget.ActionMenuView.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                if (COUIToolbar.this.mOnMenuItemClickListener != null) {
                    return ((ToolbarActionBar.AnonymousClass2) COUIToolbar.this.mOnMenuItemClickListener).this$0.mWindowCallback.onMenuItemSelected(0, menuItem);
                }
                return false;
            }
        };
        this.mSearchCollapsingMargins = new int[2];
        this.mShowOverflowMenuRunnable = new Runnable() { // from class: com.coui.appcompat.toolbar.COUIToolbar.2
            @Override // java.lang.Runnable
            public void run() {
                COUIToolbar.this.showOverflowMenu();
            }
        };
        this.mTitleExitOverlayOldRect = new RectF();
        this.mTitleExitOverlayPrepared = false;
        this.mDisplayFrame = null;
        this.mWindowFrame = null;
        this.mHasCustomViewBeforeTitle = false;
        this.mGravity = 8388627;
        this.mIsTitleCenterStyle = false;
        this.mTitlePosition = new int[2];
        this.mTitleTextSize = 0.0f;
        this.mHasSearchViewFlag = false;
        this.mSearchFullWidthFlag = false;
        this.mIsInsideSideNavigationBar = false;
        this.mPopupRuleEnable = true;
        this.mUseResponsivePadding = true;
        this.mDummyView = null;
        this.mUseMaterialEffectAttr = MaterialEffectState.FOLLOW_SYSTEM.getValue();
        this.mIsDrawableMaterialEffect = false;
        this.mCustomNonBlurFallbackColor = 0;
        this.mMaterialType = 0;
        setClipToPadding(false);
        setClipChildren(false);
        if (attributeSet != null) {
            int styleAttribute = attributeSet.getStyleAttribute();
            this.mStyle = styleAttribute;
            if (styleAttribute == 0) {
                this.mStyle = i;
            }
        } else {
            this.mStyle = 0;
        }
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(R.attr.couiToolbarStyle, i2, getContext(), attributeSet, R$styleable.COUIToolbar);
        if (tintTypedArrayObtainStyledAttributes.mWrapped.hasValue(30)) {
            this.mTitleType = tintTypedArrayObtainStyledAttributes.mWrapped.getInt(30, 0);
        }
        this.mTitleTextAppearance = tintTypedArrayObtainStyledAttributes.mWrapped.getResourceId(27, 0);
        this.mSubtitleTextAppearance = tintTypedArrayObtainStyledAttributes.mWrapped.getResourceId(18, 0);
        this.mGravity = tintTypedArrayObtainStyledAttributes.mWrapped.getInteger(0, this.mGravity);
        this.mButtonGravity = tintTypedArrayObtainStyledAttributes.mWrapped.getInteger(2, 48);
        this.mTitleMarginStart = tintTypedArrayObtainStyledAttributes.mWrapped.getDimensionPixelOffset(24, 0);
        this.mIsTiny = tintTypedArrayObtainStyledAttributes.mWrapped.getBoolean(9, false);
        this.mIsInsidePanel = tintTypedArrayObtainStyledAttributes.mWrapped.getBoolean(15, false);
        int i4 = this.mTitleMarginStart;
        this.mTitleMarginEnd = i4;
        this.mTitleMarginTop = i4;
        this.mTitleMarginBottom = i4;
        int dimensionPixelOffset = tintTypedArrayObtainStyledAttributes.mWrapped.getDimensionPixelOffset(22, getContext().getResources().getDimensionPixelSize(R.dimen.coui_toolbar_support_margin_start));
        if (dimensionPixelOffset >= 0) {
            this.mTitleMarginStart = dimensionPixelOffset;
        }
        int dimensionPixelOffset2 = tintTypedArrayObtainStyledAttributes.mWrapped.getDimensionPixelOffset(21, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.mTitleMarginEnd = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = tintTypedArrayObtainStyledAttributes.mWrapped.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.mTitleMarginTop = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = tintTypedArrayObtainStyledAttributes.mWrapped.getDimensionPixelOffset(20, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.mTitleMarginBottom = dimensionPixelOffset4;
        }
        this.mTitlePaddingTop = tintTypedArrayObtainStyledAttributes.mWrapped.getDimensionPixelSize(26, 0);
        this.mTitlePaddingBottom = tintTypedArrayObtainStyledAttributes.mWrapped.getDimensionPixelSize(25, 0);
        this.mMaxButtonHeight = tintTypedArrayObtainStyledAttributes.mWrapped.getDimensionPixelSize(11, -1);
        int dimensionPixelOffset5 = tintTypedArrayObtainStyledAttributes.mWrapped.getDimensionPixelOffset(8, Integer.MIN_VALUE);
        int dimensionPixelOffset6 = tintTypedArrayObtainStyledAttributes.mWrapped.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        cOUIRtlSpacingHelper.setAbsolute(tintTypedArrayObtainStyledAttributes.mWrapped.getDimensionPixelSize(6, 0), tintTypedArrayObtainStyledAttributes.mWrapped.getDimensionPixelSize(7, 0));
        if (dimensionPixelOffset5 != Integer.MIN_VALUE || dimensionPixelOffset6 != Integer.MIN_VALUE) {
            cOUIRtlSpacingHelper.setRelative(dimensionPixelOffset5, dimensionPixelOffset6);
        }
        this.mCollapseIcon = tintTypedArrayObtainStyledAttributes.getDrawable(4);
        this.mCollapseDescription = tintTypedArrayObtainStyledAttributes.mWrapped.getText(3);
        CharSequence text = tintTypedArrayObtainStyledAttributes.mWrapped.getText(19);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = tintTypedArrayObtainStyledAttributes.mWrapped.getText(17);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.mPopupContext = getContext();
        setPopupTheme(tintTypedArrayObtainStyledAttributes.mWrapped.getResourceId(16, 0));
        Drawable drawable = tintTypedArrayObtainStyledAttributes.getDrawable(14);
        if (drawable != null) {
            setNavigationIcon(drawable);
        }
        CharSequence text3 = tintTypedArrayObtainStyledAttributes.mWrapped.getText(13);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        this.mMinHeight = tintTypedArrayObtainStyledAttributes.mWrapped.getDimensionPixelSize(1, 0);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (tintTypedArrayObtainStyledAttributes.mWrapped.hasValue(1)) {
            this.mTextMinSize = tintTypedArrayObtainStyledAttributes.mWrapped.getDimensionPixelSize(1, (int) (displayMetrics.scaledDensity * 16.0f));
        } else {
            this.mTextMinSize = displayMetrics.scaledDensity * 16.0f;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{android.R.attr.textSize});
        if (typedArrayObtainStyledAttributes != null) {
            this.mTextMaxSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, (int) (displayMetrics.scaledDensity * 24.0f));
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mTitleType == 1) {
            this.mTextMaxSize = COUIChangeTextUtil.getSuitableFontSize(this.mTextMaxSize, getResources().getConfiguration().fontScale, 2);
            this.mTextMinSize = COUIChangeTextUtil.getSuitableFontSize(this.mTextMinSize, getResources().getConfiguration().fontScale, 2);
        }
        this.mSegmentButtonMaxWidth = getContext().getResources().getDimensionPixelSize(R.dimen.coui_toolbar_segment_button_max_width);
        this.mSegmentButtonMinWidth = getContext().getResources().getDimensionPixelSize(R.dimen.coui_toolbar_segment_button_min_width);
        this.mSectionGapMediumLarge = getContext().getResources().getDimensionPixelSize(R.dimen.coui_toolbar_section_gap);
        this.mSectionGapSmall = getContext().getResources().getDimensionPixelSize(R.dimen.coui_toolbar_section_gap_small);
        this.mTitleTextMinWidth = getContext().getResources().getDimensionPixelSize(R.dimen.coui_toolbar_title_text_min_width);
        this.mToolbarHeight = getContext().getResources().getDimensionPixelSize(R.dimen.toolbar_min_height);
        this.mSegmentButtonHeight = getContext().getResources().getDimensionPixelSize(R.dimen.segment_button_height);
        this.mToolbarNormalPaddingLeft = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_menu_padding_left);
        this.mGapBeforeMenuView = getContext().getResources().getDimensionPixelSize(R.dimen.coui_toolbar_gap_before_menu);
        this.mGapBetweenTextButtonAndMenuView = getContext().getResources().getDimensionPixelSize(R.dimen.coui_actionbar_menuitemview_item_spacing);
        if (this.mIsTiny) {
            this.mToolbarNormalPaddingRight = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_menu_padding_tiny_right);
            changeBackViewParams();
        } else {
            this.mToolbarNormalPaddingRight = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_menu_padding_right);
        }
        this.mToolbarCenterTitlePaddingLeft = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_center_title_padding_left);
        this.mToolbarCenterTitlePaddingRight = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_center_title_padding_right);
        this.mToolbarOverFlowPadding = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_overflow_menu_padding);
        this.mTitleMinWidth = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.coui_toolbar_title_min_width);
        this.mGapBetweenSearchViewAndMenu = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.coui_toolbar_gap_between_search_and_menu);
        this.mGapBetweenNavigationAndTitle = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.coui_toolbar_gap_between_navigation_and_title);
        if (tintTypedArrayObtainStyledAttributes.mWrapped.hasValue(29)) {
            this.mIsTitleCenterStyle = tintTypedArrayObtainStyledAttributes.mWrapped.getBoolean(29, false);
        }
        TextView textView = this.mSubtitleTextView;
        if (textView != null && (i3 = this.mSubtitleTextAppearance) != 0) {
            textView.setTextAppearance(context, i3);
        }
        if (tintTypedArrayObtainStyledAttributes.mWrapped.hasValue(10)) {
            int integer = tintTypedArrayObtainStyledAttributes.mWrapped.getInteger(10, 0);
            this.mMaterialType = integer;
            setMaterialEffectType(integer);
        }
        setWillNotDraw(false);
        tintTypedArrayObtainStyledAttributes.recycle();
        UIUtil.setViewClipExpandSize(this, 120, 120, 120, 120);
    }

    private void addCustomCenterViews(List<View> list) {
        int childCount = getChildCount();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        int absoluteGravity = Gravity.getAbsoluteGravity(1, getLayoutDirection());
        list.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.mViewType == 0 && shouldLayout(childAt) && getChildHorizontalGravity(layoutParams.gravity) == absoluteGravity) {
                list.add(childAt);
            }
        }
    }

    private void addCustomViewsWithGravity(List<View> list, int i) {
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        list.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.mViewType == 0 && shouldLayout(childAt) && getChildHorizontalGravity(layoutParams.gravity) == absoluteGravity) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.mViewType == 0 && shouldLayout(childAt2) && getChildHorizontalGravity(layoutParams2.gravity) == absoluteGravity) {
                list.add(childAt2);
            }
        }
    }

    private void addSystemView(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        LayoutParams layoutParamsGenerateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (LayoutParams) layoutParams;
        layoutParamsGenerateDefaultLayoutParams.mViewType = 1;
        addView(view, layoutParamsGenerateDefaultLayoutParams);
    }

    public static void attachTitleOverlayForCrossFade(ViewGroup viewGroup, View view, RectF rectF, int i) {
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        view.setLayoutDirection(viewGroup.getLayoutDirection());
        int iMax = Math.max(Math.round(rectF.width()), 1);
        int iMax2 = Math.max(Math.round(rectF.height()), 1);
        view.measure(View.MeasureSpec.makeMeasureSpec(iMax, 1073741824), View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824));
        view.layout(0, 0, iMax, iMax2);
        view.setX(rectF.left);
        view.setY(rectF.top);
        view.setAlpha(1.0f);
        view.setVisibility(i);
        viewGroup.getOverlay().remove(view);
        viewGroup.getOverlay().add(view);
    }

    private EditModeTitleExitStarter buildEditModeTitleExitStarter(boolean z) {
        if (!z || !this.mTitleExitOverlayPrepared) {
            return null;
        }
        COUIToolbar$$ExternalSyntheticLambda3 cOUIToolbar$$ExternalSyntheticLambda3 = new COUIToolbar$$ExternalSyntheticLambda3();
        cOUIToolbar$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        return cOUIToolbar$$ExternalSyntheticLambda3;
    }

    private Runnable buildRegisterTitleCrossFadePreDrawRunnable(boolean z, CharSequence charSequence, boolean z2) {
        COUIToolbar$$ExternalSyntheticLambda5 cOUIToolbar$$ExternalSyntheticLambda5 = new COUIToolbar$$ExternalSyntheticLambda5();
        cOUIToolbar$$ExternalSyntheticLambda5.f$0 = this;
        cOUIToolbar$$ExternalSyntheticLambda5.f$1 = z;
        cOUIToolbar$$ExternalSyntheticLambda5.f$2 = charSequence;
        cOUIToolbar$$ExternalSyntheticLambda5.f$3 = z2;
        VarHandle.storeStoreFence();
        return cOUIToolbar$$ExternalSyntheticLambda5;
    }

    private void calculateTitlePosition(int[] iArr) throws Resources.NotFoundException {
        int measuredWidth;
        int measuredWidth2;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        boolean z = getLayoutDirection() == 1;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.coui_actionbar_menuitemview_item_spacing);
        iArr[0] = Math.max(this.mContentInsets.getLeft(), getPaddingLeft());
        iArr[1] = getMeasuredWidth() - Math.max(this.mContentInsets.getRight(), getPaddingRight());
        if (!shouldLayout(this.mMenuView) || this.mMenuView.getChildCount() == 0) {
            return;
        }
        int childCount = this.mMenuView.getChildCount();
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (childCount == 1) {
            measuredWidth2 = cOUIActionMenuView.getChildAt(0).getMeasuredWidth() + dimensionPixelSize;
            measuredWidth = 0;
        } else {
            measuredWidth = cOUIActionMenuView.getChildAt(0).getMeasuredWidth() + dimensionPixelSize;
            measuredWidth2 = 0;
            for (int i = 1; i < this.mMenuView.getChildCount(); i++) {
                measuredWidth2 += this.mMenuView.getChildAt(i).getMeasuredWidth() + dimensionPixelSize;
            }
        }
        if (z) {
            iArr[0] = iArr[0] + measuredWidth2;
            iArr[1] = iArr[1] - measuredWidth;
        } else {
            iArr[0] = iArr[0] + measuredWidth;
            iArr[1] = iArr[1] - measuredWidth2;
        }
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.coui_toolbar_action_menu_inner_padding) + Math.max(iArr[0], getMeasuredWidth() - iArr[1]);
        if (this.mIsInsidePanel || COUIChangeTextUtil.measureTextLineCount(this.mTitleTextView, getMeasuredWidth(), dimensionPixelSize2 * 2) > 1) {
            return;
        }
        iArr[0] = dimensionPixelSize2;
        iArr[1] = getMeasuredWidth() - dimensionPixelSize2;
    }

    private void calculateToolbarPadding(MenuBuilder menuBuilder, int i, boolean z) {
        boolean z2 = true;
        boolean z3 = this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView);
        if (!hasMenuItem(menuBuilder) && !z) {
            z2 = false;
        }
        boolean zIsMaterialEffectOsSupported = ToolbarMaterialHelper.isMaterialEffectOsSupported();
        if (COUIResponsiveUtils.isSmallScreen(getContext(), View.MeasureSpec.getSize(i))) {
            int i2 = R.dimen.toolbar_normal_padding_left_compat;
            if (zIsMaterialEffectOsSupported) {
                this.mToolbarNormalPaddingLeft = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_padding_left_compat);
                this.mToolbarNormalPaddingRight = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_padding_right_compat);
            } else {
                Resources resources = getContext().getResources();
                if (z3) {
                    i2 = R.dimen.toolbar_normal_menu_padding_left_compat;
                }
                this.mToolbarNormalPaddingLeft = resources.getDimensionPixelOffset(i2);
                this.mToolbarNormalPaddingRight = z2 ? COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_menu_padding_right_compat) : COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_padding_right_compat);
            }
            this.mToolbarCenterTitlePaddingLeft = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_center_menu_padding_horizontal_compat);
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), View.MeasureSpec.getSize(i), UIUtil.getScreenHeightMetrics(getContext()))) {
            int i3 = R.dimen.toolbar_normal_padding_left_medium;
            if (zIsMaterialEffectOsSupported) {
                this.mToolbarNormalPaddingLeft = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_padding_left_medium);
                this.mToolbarNormalPaddingRight = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_padding_right_medium);
            } else {
                Resources resources2 = getContext().getResources();
                if (z3) {
                    i3 = R.dimen.toolbar_normal_menu_padding_left_medium;
                }
                this.mToolbarNormalPaddingLeft = resources2.getDimensionPixelOffset(i3);
                this.mToolbarNormalPaddingRight = z2 ? COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_menu_padding_right_medium) : COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_padding_right_medium);
            }
            this.mToolbarCenterTitlePaddingLeft = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_center_menu_padding_horizontal_medium);
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), View.MeasureSpec.getSize(i), UIUtil.getScreenHeightMetrics(getContext()))) {
            int i4 = R.dimen.toolbar_normal_padding_left_expanded;
            if (zIsMaterialEffectOsSupported) {
                this.mToolbarNormalPaddingLeft = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_padding_left_expanded);
                this.mToolbarNormalPaddingRight = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_padding_right_expanded);
            } else {
                Resources resources3 = getContext().getResources();
                if (z3) {
                    i4 = R.dimen.toolbar_normal_menu_padding_left_expanded;
                }
                this.mToolbarNormalPaddingLeft = resources3.getDimensionPixelOffset(i4);
                this.mToolbarNormalPaddingRight = z2 ? COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_menu_padding_right_expanded) : COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_padding_right_expanded);
            }
            this.mToolbarCenterTitlePaddingLeft = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_center_menu_padding_horizontal_expanded);
        }
        if (this.mIsInsideSideNavigationBar) {
            this.mToolbarCenterTitlePaddingLeft = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_center_menu_padding_horizontal_medium);
        }
        this.mToolbarCenterTitlePaddingRight = this.mToolbarCenterTitlePaddingLeft;
        if (this.mIsTiny) {
            this.mToolbarNormalPaddingLeft = z3 ? 0 : COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_menu_padding_tiny_left);
            this.mToolbarNormalPaddingRight = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.toolbar_normal_menu_padding_tiny_right);
        }
    }

    private void captureTitleExitOldPosition() {
        TextView textView = this.mTitleTextView;
        if (textView == null) {
            this.mTitleExitOverlayOldRect.setEmpty();
            return;
        }
        this.mTitleExitOverlayOldTitle = textView.getText();
        this.mTitleExitOverlayOldRect.set(this.mTitleTextView.getLeft(), this.mTitleTextView.getTop(), r0 + Math.max(this.mTitleTextView.getWidth(), 1), r1 + Math.max(this.mTitleTextView.getHeight(), 1));
    }

    private void changeBackViewParams() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton == null || !this.mIsTiny) {
            return;
        }
        LayoutParams layoutParams = (LayoutParams) imageButton.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = COUIToolbar$$ExternalSyntheticOutline0.m(this, R.dimen.coui_toolbar_back_view_tiny_width);
        this.mNavButtonView.setLayoutParams(layoutParams);
        this.mNavButtonView.setPadding(0, 0, 0, 0);
    }

    private void changeToolbarPadding(MenuBuilder menuBuilder, ImageButton imageButton, boolean z, int i, boolean z2) {
        if (menuBuilder == null && imageButton == null && !z2) {
            return;
        }
        calculateToolbarPadding(menuBuilder, i, z2);
        if (this.mUseResponsivePadding) {
            boolean z3 = hasMenuItem(menuBuilder) || z2;
            boolean z4 = this.mIsTitleCenterStyle;
            int i2 = z4 ? this.mToolbarCenterTitlePaddingLeft : this.mToolbarNormalPaddingLeft;
            int i3 = z3 ? z4 ? this.mToolbarCenterTitlePaddingLeft : this.mToolbarNormalPaddingLeft : useTextMenuItemPaddingEnd() ? this.mToolbarCenterTitlePaddingRight : this.mToolbarNormalPaddingRight;
            if (z) {
                setPadding(i3, getPaddingTop(), i2, getPaddingBottom());
            } else {
                setPadding(i2, getPaddingTop(), i3, getPaddingBottom());
            }
        }
    }

    private List<View> collectToolbarActionViewsForEditTransition() {
        ArrayList arrayList = new ArrayList();
        if (shouldLayout(this.mNavButtonView)) {
            arrayList.add(this.mNavButtonView);
        }
        arrayList.addAll(resolveVisibleMenuItemViews());
        return arrayList;
    }

    private void configNavigationButtonBackground() {
        COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(getContext());
        this.mMaskRippleDrawable = cOUIMaskRippleDrawable;
        cOUIMaskRippleDrawable.setCircleRippleMask(COUIMaskRippleDrawable.getMaskRippleRadiusByType(0, getContext()));
        this.mNavButtonView.setBackground(this.mMaskRippleDrawable);
    }

    private Runnable createStructureSwitchOnceRunnable(Runnable runnable) {
        COUIToolbar$$ExternalSyntheticLambda4 cOUIToolbar$$ExternalSyntheticLambda4 = new COUIToolbar$$ExternalSyntheticLambda4(0);
        cOUIToolbar$$ExternalSyntheticLambda4.f$0 = new boolean[]{false};
        cOUIToolbar$$ExternalSyntheticLambda4.f$1 = runnable;
        VarHandle.storeStoreFence();
        return cOUIToolbar$$ExternalSyntheticLambda4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ensureCollapseButtonView() {
        if (this.mCollapseButtonView == null) {
            ImageButton imageButton = new ImageButton(getContext(), null, R.attr.couiToolbarNavigationButtonStyle, R.style.Widget_COUI_Toolbar_Button_Navigation);
            this.mCollapseButtonView = imageButton;
            imageButton.setImageDrawable(this.mCollapseIcon);
            this.mCollapseButtonView.setContentDescription(this.mCollapseDescription);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 8388611;
            layoutParamsGenerateDefaultLayoutParams.mViewType = 2;
            this.mCollapseButtonView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            this.mCollapseButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.toolbar.COUIToolbar.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    COUIToolbar.this.collapseActionView();
                }
            });
        }
    }

    private ToolbarGroupTransitionController ensureGroupTransitionController() {
        if (this.mGroupTransitionController == null) {
            this.mGroupTransitionController = new ToolbarGroupTransitionController();
        }
        return this.mGroupTransitionController;
    }

    private void ensureLogoView() {
        if (this.mLogoView == null) {
            this.mLogoView = new ImageView(getContext());
        }
    }

    private void ensureMenu() {
        ensureMenuView();
        if (this.mMenuView.peekMenu() == null) {
            MenuBuilder menuBuilder = (MenuBuilder) this.mMenuView.getMenu();
            if (this.mExpandedMenuPresenter == null) {
                this.mExpandedMenuPresenter = new ExpandedActionViewMenuPresenter();
            }
            this.mMenuView.setExpandedActionViewsExclusive(true);
            menuBuilder.addMenuPresenter(this.mExpandedMenuPresenter, this.mPopupContext);
        }
    }

    private void ensureMenuView() {
        if (this.mMenuView == null) {
            COUIActionMenuView cOUIActionMenuView = new COUIActionMenuView(getContext());
            this.mMenuView = cOUIActionMenuView;
            cOUIActionMenuView.setMenuItemUseMaterialEffectAttr(this.mUseMaterialEffectAttr);
            if (this.mIsDrawableMaterialEffect) {
                this.mMenuView.setMenuItemIsDrawableMaterialEffect(true);
            }
            int i = this.mCustomNonBlurFallbackColor;
            if (i != 0) {
                this.mMenuView.setMenuItemNonBlurFallbackColor(i);
            }
            this.mMenuView.setMenuItemMaterialEffectType(this.mMaterialType);
            this.mMenuView.setId(R.id.coui_toolbar_more_view);
            this.mMenuView.setPopupTheme(this.mPopupTheme);
            this.mMenuView.setOnMenuItemClickListener(this.mMenuViewItemClickListener);
            this.mMenuView.setMenuCallbacks(this.mActionMenuPresenterCallback, this.mMenuBuilderCallback);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            if (this.mIsTitleCenterStyle) {
                ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).width = -1;
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).width = -2;
            }
            layoutParamsGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 8388613;
            this.mMenuView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            addSystemView(this.mMenuView);
        }
    }

    private void ensureNavButtonView() {
        if (this.mNavButtonView == null) {
            ImageButton imageButton = new ImageButton(getContext(), null, R.attr.couiToolbarNavigationButtonStyle, R.style.Widget_COUI_Toolbar_Button_Navigation);
            this.mNavButtonView = imageButton;
            imageButton.setId(R.id.coui_toolbar_back_view);
            this.mNavButtonView.setForceDarkAllowed(false);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 8388611;
            this.mNavButtonView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            if (ToolbarMaterialHelper.isMaterialEffectOsSupported()) {
                ToolbarMaterialHelper.applyIconButtonSize(this.mNavButtonView);
                this.mNavButtonEffectDelegate = ToolbarMaterialEffectDelegate.forToolbarButton(this.mNavButtonView);
                if (this.mUseMaterialEffectAttr != MaterialEffectState.FOLLOW_SYSTEM.getValue()) {
                    this.mNavButtonEffectDelegate.setUseMaterialEffectAttr(this.mUseMaterialEffectAttr);
                }
                if (this.mIsDrawableMaterialEffect) {
                    this.mNavButtonEffectDelegate.setIsDrawableMaterialEffect(true);
                }
                int i = this.mCustomNonBlurFallbackColor;
                if (i != 0) {
                    this.mNavButtonEffectDelegate.setCustomNonBlurFallbackColor(i);
                }
                this.mNavButtonEffectDelegate.setMaterialEffectType(this.mMaterialType);
            } else {
                configNavigationButtonBackground();
            }
            changeBackViewParams();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ToolbarTextTransitionController ensureTextTransitionController() {
        if (this.mTextTransitionController == null) {
            this.mTextTransitionController = new ToolbarTextTransitionController();
        }
        return this.mTextTransitionController;
    }

    private void ensureTitleExitOverlayView() {
        if (this.mTitleExitOverlayView == null) {
            TextView textView = new TextView(getContext());
            this.mTitleExitOverlayView = textView;
            textView.setSingleLine();
            this.mTitleExitOverlayView.setEllipsize(TextUtils.TruncateAt.END);
            this.mTitleExitOverlayView.setVisibility(8);
            this.mTitleExitOverlayView.setIncludeFontPadding(false);
            this.mTitleExitOverlayView.setImportantForAccessibility(2);
        }
    }

    private void ensureTitleTextView() throws Resources.NotFoundException {
        if (this.mTitleTextView == null) {
            Context context = getContext();
            TextView textView = new TextView(context);
            this.mTitleTextView = textView;
            textView.setPaddingRelative(0, this.mTitlePaddingTop, 0, this.mTitlePaddingBottom);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.mTypeTitle = true;
            ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).bottomMargin = this.mIsTiny ? 0 : this.mTitleMarginBottom;
            layoutParamsGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 8388613;
            this.mTitleTextView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            this.mTitleTextView.setSingleLine();
            this.mTitleTextView.setEllipsize(TextUtils.TruncateAt.END);
            int i = this.mTitleTextAppearance;
            if (i != 0) {
                setTitleTextAppearance(context, i);
            }
            int i2 = this.mTitleTextColor;
            if (i2 != 0) {
                this.mTitleTextView.setTextColor(i2);
            }
            this.mTitleTextView.setTextAlignment(this.mIsTitleCenterStyle ? 4 : 5);
            if (this.mTitleType == 1) {
                this.mTitleTextView.setTextSize(0, COUIChangeTextUtil.getSuitableFontSize(this.mTitleTextView.getTextSize(), getContext().getResources().getConfiguration().fontScale, 2));
            }
        }
    }

    private int getChildHorizontalGravity(int i) {
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        int layoutDirection = getLayoutDirection();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, layoutDirection) & 7;
        return (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) ? absoluteGravity : layoutDirection == 1 ? 5 : 3;
    }

    private int getChildTop(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int childVerticalGravity = getChildVerticalGravity(layoutParams.gravity);
        if (childVerticalGravity == 48) {
            return getPaddingTop() - i2;
        }
        if (childVerticalGravity == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        if (iMax < i3) {
            iMax = i3;
        } else {
            int i4 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            if (i4 < i5) {
                iMax = Math.max(0, iMax - (i5 - i4));
            }
        }
        return paddingTop + iMax;
    }

    private int getChildVerticalGravity(int i) {
        int i2 = i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        return (i2 == 16 || i2 == 48 || i2 == 80) ? i2 : this.mGravity & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
    }

    private int getHorizontalMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    private int getMinimumHeightCompat() {
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        return getMinimumHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View getPreparedTitleExitOverlayForAnimation() {
        if (!this.mTitleExitOverlayPrepared || this.mTitleExitOverlayView == null || this.mTitleExitOverlayOldRect.isEmpty()) {
            return null;
        }
        attachTitleOverlayForCrossFade(this, this.mTitleExitOverlayView, this.mTitleExitOverlayOldRect, 0);
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setAlpha(0.0f);
        }
        return this.mTitleExitOverlayView;
    }

    private int getVerticalMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int getViewListMeasuredWidth(List<View> list, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int size = list.size();
        int i3 = 0;
        int measuredWidth = 0;
        while (i3 < size) {
            View view = list.get(i3);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - i;
            int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - i2;
            int iMax = Math.max(0, i4);
            int iMax2 = Math.max(0, i5);
            int iMax3 = Math.max(0, -i4);
            int iMax4 = Math.max(0, -i5);
            measuredWidth += view.getMeasuredWidth() + iMax + iMax2;
            i3++;
            i2 = iMax4;
            i = iMax3;
        }
        return measuredWidth;
    }

    private boolean hasMenuItem(MenuBuilder menuBuilder) {
        if (menuBuilder != null) {
            return (menuBuilder.getNonActionItems().isEmpty() && menuBuilder.getActionItems().isEmpty()) ? false : true;
        }
        return false;
    }

    private boolean isDummyView(View view, LayoutParams layoutParams) {
        if (view == null || view.getClass() != View.class) {
            return false;
        }
        this.mDummyView = view;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildEditModeTitleExitStarter$1(Runnable runnable) {
        resetTitleExitOverlayState();
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildEditModeTitleExitStarter$2(Runnable runnable) {
        View preparedTitleExitOverlayForAnimation = getPreparedTitleExitOverlayForAnimation();
        if (preparedTitleExitOverlayForAnimation == null) {
            runnable.run();
            return;
        }
        ToolbarTextTransitionController toolbarTextTransitionControllerEnsureTextTransitionController = ensureTextTransitionController();
        COUIToolbar$$ExternalSyntheticLambda2 cOUIToolbar$$ExternalSyntheticLambda2 = new COUIToolbar$$ExternalSyntheticLambda2(1);
        cOUIToolbar$$ExternalSyntheticLambda2.f$0 = this;
        cOUIToolbar$$ExternalSyntheticLambda2.f$1 = runnable;
        VarHandle.storeStoreFence();
        toolbarTextTransitionControllerEnsureTextTransitionController.startCrossFade(preparedTitleExitOverlayForAnimation, null, cOUIToolbar$$ExternalSyntheticLambda2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildRegisterTitleCrossFadePreDrawRunnable$3(boolean z, CharSequence charSequence, boolean z2) {
        if (z) {
            removeTextTransitionPreDraw();
            this.mTextTransitionPreDraw = new AnonymousClass4(charSequence, z2);
            getViewTreeObserver().addOnPreDrawListener(this.mTextTransitionPreDraw);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createStructureSwitchOnceRunnable$0(boolean[] zArr, Runnable runnable) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleEditModeButtonGroupSequence$4(Runnable runnable, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        }
        schedulePhaseInIncomingMenuTransitionAfterStructure(runnable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$scheduleEditModeButtonGroupSequence$5(int[] iArr, Runnable runnable) {
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleEditModeButtonGroupSequence$6(Runnable runnable, Runnable runnable2, EditModeTitleExitStarter editModeTitleExitStarter, ToolbarGroupTransitionController toolbarGroupTransitionController) {
        List<View> listCollectToolbarActionViewsForEditTransition = collectToolbarActionViewsForEditTransition();
        COUIToolbar$$ExternalSyntheticLambda6 cOUIToolbar$$ExternalSyntheticLambda6 = new COUIToolbar$$ExternalSyntheticLambda6();
        cOUIToolbar$$ExternalSyntheticLambda6.f$0 = this;
        cOUIToolbar$$ExternalSyntheticLambda6.f$1 = runnable;
        cOUIToolbar$$ExternalSyntheticLambda6.f$2 = runnable2;
        VarHandle.storeStoreFence();
        int i = 1;
        int i2 = !listCollectToolbarActionViewsForEditTransition.isEmpty() ? 1 : 0;
        if (editModeTitleExitStarter != null) {
            i2++;
        }
        if (i2 == 0) {
            cOUIToolbar$$ExternalSyntheticLambda6.run();
            return;
        }
        COUIToolbar$$ExternalSyntheticLambda4 cOUIToolbar$$ExternalSyntheticLambda4 = new COUIToolbar$$ExternalSyntheticLambda4(i);
        cOUIToolbar$$ExternalSyntheticLambda4.f$0 = new int[]{i2};
        cOUIToolbar$$ExternalSyntheticLambda4.f$1 = cOUIToolbar$$ExternalSyntheticLambda6;
        VarHandle.storeStoreFence();
        if (!listCollectToolbarActionViewsForEditTransition.isEmpty()) {
            toolbarGroupTransitionController.startTransition(listCollectToolbarActionViewsForEditTransition, false, cOUIToolbar$$ExternalSyntheticLambda4);
        }
        if (editModeTitleExitStarter != null) {
            editModeTitleExitStarter.startTitleExit(cOUIToolbar$$ExternalSyntheticLambda4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$schedulePhaseInIncomingMenuTransition$8() {
        ensureGroupTransitionController().startTransition(collectToolbarActionViewsForEditTransition(), true, null);
    }

    private int layoutChildLeft(View view, int i, int i2, int[] iArr, int i3) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - iArr[0];
        int iMax = Math.max(0, i4) + i;
        iArr[0] = Math.max(0, -i4);
        int childTop = getChildTop(view, i3);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, childTop, Math.min(i2, iMax + measuredWidth), view.getMeasuredHeight() + childTop);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + iMax;
    }

    private int layoutChildRight(View view, int i, int i2, int[] iArr, int i3) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - iArr[1];
        int iMax = i2 - Math.max(0, i4);
        iArr[1] = Math.max(0, -i4);
        int childTop = getChildTop(view, i3);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(Math.max(i, iMax - measuredWidth), childTop, iMax, view.getMeasuredHeight() + childTop);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
    }

    private int measureChildCollapseMargins(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i6 = marginLayoutParams.leftMargin - iArr[0];
        boolean z2 = true;
        int i7 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i7) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i6);
        iArr[1] = Math.max(0, -i7);
        if (marginLayoutParams instanceof LayoutParams) {
            LayoutParams layoutParams = (LayoutParams) marginLayoutParams;
            z = layoutParams.mTypeSearch && this.mHasSearchViewFlag;
            if (!layoutParams.mTypeTitle || !this.mIsTitleCenterStyle) {
                z2 = false;
            }
        } else {
            z = false;
            z2 = false;
        }
        int childMeasureSpec = (z || z2) ? ViewGroup.getChildMeasureSpec(i, iMax, marginLayoutParams.width) : ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i5, marginLayoutParams.height);
        int minimumWidth = marginLayoutParams.width;
        if (minimumWidth <= 0) {
            minimumWidth = -1;
        }
        int i8 = marginLayoutParams.height;
        int minimumHeight = i8 > 0 ? i8 : -1;
        if (minimumWidth <= 0 && minimumHeight <= 0 && view.getMinimumWidth() > 0 && view.getMinimumHeight() > 0 && (marginLayoutParams.width == -2 || marginLayoutParams.height == -2)) {
            minimumWidth = view.getMinimumWidth();
            minimumHeight = view.getMinimumHeight();
        }
        if (minimumWidth <= 0 || minimumHeight <= 0) {
            view.measure(childMeasureSpec, childMeasureSpec2);
        } else {
            view.measure(View.MeasureSpec.makeMeasureSpec(minimumWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(minimumHeight, 1073741824));
        }
        if (!z) {
            if (view.getMeasuredWidth() > i3) {
                view.measure(View.MeasureSpec.makeMeasureSpec(Math.max(i3, 0), 1073741824), childMeasureSpec2);
            }
            return view.getMeasuredWidth() + iMax;
        }
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null && cOUIActionMenuView.getVisibility() != 8 && !this.mSearchFullWidthFlag) {
            view.measure(ViewGroup.getChildMeasureSpec(i, iMax, ((view.getMeasuredWidth() - this.mMenuView.getMeasuredWidth()) - (this.mMenuView.getMeasuredWidth() != 0 ? getPaddingEnd() : 0)) - this.mGapBetweenSearchViewAndMenu), childMeasureSpec2);
        }
        return iMax;
    }

    private void measureChildConstrained(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void measureChildMaxWidthConstrained(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
        if (i3 <= 0 || view.getMeasuredWidth() <= i3) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), childMeasureSpec2);
    }

    private void prepareAttachedSearchBarForStructureChange() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof COUISearchBar) {
                return;
            }
        }
    }

    private void prepareExitOverlayBeforeStructureSwitch() {
        this.mTitleExitOverlayPrepared = false;
        if (TextUtils.isEmpty(this.mTitleExitOverlayOldTitle) || this.mTitleTextView == null || this.mTitleExitOverlayOldRect.isEmpty()) {
            return;
        }
        ensureTitleExitOverlayView();
        TextView textView = this.mTitleExitOverlayView;
        if (textView == null) {
            return;
        }
        textView.setText(this.mTitleExitOverlayOldTitle);
        copyTitleAppearance(this.mTitleExitOverlayView, this.mTitleTextView);
        attachTitleOverlayForCrossFade(this, this.mTitleExitOverlayView, this.mTitleExitOverlayOldRect, 4);
        this.mTitleExitOverlayPrepared = true;
    }

    private void prepareTitleExitOverlayForEditTransitionIfNeeded(boolean z) {
        if (z) {
            captureTitleExitOldPosition();
            prepareExitOverlayBeforeStructureSwitch();
        }
    }

    private void refreshWidthLimits(int i) {
        if (COUIResponsiveUtils.isSmallScreen(getContext(), i)) {
            this.mSectionGap = this.mSectionGapSmall;
        } else {
            this.mSectionGap = this.mSectionGapMediumLarge;
        }
    }

    private void releaseTransitionControllers() {
        ToolbarTextTransitionController toolbarTextTransitionController = this.mTextTransitionController;
        if (toolbarTextTransitionController != null) {
            toolbarTextTransitionController.release();
            this.mTextTransitionController = null;
        }
        ToolbarGroupTransitionController toolbarGroupTransitionController = this.mGroupTransitionController;
        if (toolbarGroupTransitionController != null) {
            toolbarGroupTransitionController.release();
            this.mGroupTransitionController = null;
        }
    }

    private void removeGroupTransitionPreDraw() {
        if (this.mGroupTransitionPreDraw != null) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.mGroupTransitionPreDraw);
            }
            this.mGroupTransitionPreDraw = null;
        }
    }

    private void removeTextTransitionPreDraw() {
        if (this.mTextTransitionPreDraw != null) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.mTextTransitionPreDraw);
            }
            this.mTextTransitionPreDraw = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetTitleExitOverlayState() {
        this.mTitleExitOverlayOldTitle = null;
        this.mTitleExitOverlayPrepared = false;
        this.mTitleExitOverlayOldRect.setEmpty();
        if (this.mTitleExitOverlayView != null) {
            getOverlay().remove(this.mTitleExitOverlayView);
            this.mTitleExitOverlayView.setVisibility(8);
            this.mTitleExitOverlayView.setAlpha(1.0f);
        }
    }

    private List<View> resolveVisibleMenuItemViews() {
        ArrayList arrayList = new ArrayList();
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null && cOUIActionMenuView.getVisibility() == 0) {
            int childCount = this.mMenuView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.mMenuView.getChildAt(i);
                if (childAt != null && childAt.getVisibility() == 0) {
                    arrayList.add(childAt);
                }
            }
        }
        return arrayList;
    }

    private void scheduleEditModeButtonGroupSequence(Runnable runnable, EditModeTitleExitStarter editModeTitleExitStarter, Runnable runnable2) {
        ToolbarGroupTransitionController toolbarGroupTransitionControllerEnsureGroupTransitionController = ensureGroupTransitionController();
        COUIToolbar$$ExternalSyntheticLambda9 cOUIToolbar$$ExternalSyntheticLambda9 = new COUIToolbar$$ExternalSyntheticLambda9();
        cOUIToolbar$$ExternalSyntheticLambda9.f$0 = this;
        cOUIToolbar$$ExternalSyntheticLambda9.f$1 = runnable;
        cOUIToolbar$$ExternalSyntheticLambda9.f$2 = runnable2;
        cOUIToolbar$$ExternalSyntheticLambda9.f$3 = editModeTitleExitStarter;
        cOUIToolbar$$ExternalSyntheticLambda9.f$4 = toolbarGroupTransitionControllerEnsureGroupTransitionController;
        VarHandle.storeStoreFence();
        if (isAttachedToWindow()) {
            cOUIToolbar$$ExternalSyntheticLambda9.run();
        } else {
            post(cOUIToolbar$$ExternalSyntheticLambda9);
        }
    }

    private void scheduleGroupTransitionPreDraw(final Runnable runnable) {
        removeGroupTransitionPreDraw();
        this.mGroupTransitionPreDraw = new ViewTreeObserver.OnPreDrawListener() { // from class: com.coui.appcompat.toolbar.COUIToolbar.5
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                ViewTreeObserver viewTreeObserver = COUIToolbar.this.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                COUIToolbar.this.mGroupTransitionPreDraw = null;
                runnable.run();
                return true;
            }
        };
        getViewTreeObserver().addOnPreDrawListener(this.mGroupTransitionPreDraw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: schedulePhaseInIncomingMenuTransition, reason: merged with bridge method [inline-methods] */
    public void lambda$schedulePhaseInIncomingMenuTransitionAfterStructure$7(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
        COUIToolbar$$ExternalSyntheticLambda1 cOUIToolbar$$ExternalSyntheticLambda1 = new COUIToolbar$$ExternalSyntheticLambda1(0);
        cOUIToolbar$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        scheduleGroupTransitionPreDraw(cOUIToolbar$$ExternalSyntheticLambda1);
    }

    private void schedulePhaseInIncomingMenuTransitionAfterStructure(Runnable runnable) {
        if (isAttachedToWindow()) {
            lambda$schedulePhaseInIncomingMenuTransitionAfterStructure$7(runnable);
            return;
        }
        COUIToolbar$$ExternalSyntheticLambda2 cOUIToolbar$$ExternalSyntheticLambda2 = new COUIToolbar$$ExternalSyntheticLambda2(0);
        cOUIToolbar$$ExternalSyntheticLambda2.f$0 = this;
        cOUIToolbar$$ExternalSyntheticLambda2.f$1 = runnable;
        VarHandle.storeStoreFence();
        post(cOUIToolbar$$ExternalSyntheticLambda2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChildVisibilityForExpandedActionView(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (((LayoutParams) childAt.getLayoutParams()).mViewType != 2 && childAt != this.mMenuView) {
                childAt.setVisibility(z ? 8 : 0);
            }
        }
    }

    private void setTextButton(View view, LayoutParams layoutParams) {
        this.mTextButton = view;
        LayoutParams layoutParams2 = new LayoutParams(layoutParams);
        layoutParams2.mViewType = 0;
        layoutParams2.mTypeTextButton = true;
        layoutParams2.gravity = 8388613;
        if (ToolbarMaterialHelper.isMaterialEffectOsSupported()) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
            if (view instanceof TextView) {
                ((TextView) this.mTextButton).setGravity(17);
            }
            ToolbarMaterialHelper.applyTextButtonSize(view);
            this.mTextButtonEffectDelegate = ToolbarMaterialEffectDelegate.forToolbarButton(view);
            if (this.mUseMaterialEffectAttr != MaterialEffectState.FOLLOW_SYSTEM.getValue()) {
                this.mTextButtonEffectDelegate.setUseMaterialEffectAttr(this.mUseMaterialEffectAttr);
            }
            if (this.mIsDrawableMaterialEffect) {
                this.mTextButtonEffectDelegate.setIsDrawableMaterialEffect(true);
            }
            int i = this.mCustomNonBlurFallbackColor;
            if (i != 0) {
                this.mTextButtonEffectDelegate.setCustomNonBlurFallbackColor(i);
            }
            this.mTextButtonEffectDelegate.setMaterialEffectType(this.mMaterialType);
        } else {
            View view2 = this.mTextButton;
            if (view2 instanceof TextView) {
                COUITextViewCompatUtil.setPressRippleDrawable((TextView) view2);
            }
        }
        addView(view, layoutParams2);
    }

    private boolean shouldCollapse() {
        if (!this.mCollapsible) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (shouldLayout(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean shouldLayout(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void softCancelTitleContentTransition() {
        removeTextTransitionPreDraw();
        resetTitleExitOverlayState();
        ToolbarTextTransitionController toolbarTextTransitionController = this.mTextTransitionController;
        if (toolbarTextTransitionController != null) {
            toolbarTextTransitionController.cancelAll();
        }
    }

    private void updateChildVisibilityForExpandedActionView(View view) {
        if (((LayoutParams) view.getLayoutParams()).mViewType == 2 || view == this.mMenuView) {
            return;
        }
        view.setVisibility(this.mExpandedActionView != null ? 8 : 0);
    }

    private boolean useTextMenuItemPaddingEnd() {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        return this.mIsTitleCenterStyle || ((cOUIActionMenuView == null || cOUIActionMenuView.getChildCount() != 1 || !(this.mMenuView.getChildAt(0) instanceof COUIActionMenuItemView)) ? false : ((COUIActionMenuItemView) this.mMenuView.getChildAt(0)).isTextMenuItem());
    }

    public void cancelTransition() {
        softCancelTitleContentTransition();
        removeGroupTransitionPreDraw();
        ToolbarGroupTransitionController toolbarGroupTransitionController = this.mGroupTransitionController;
        if (toolbarGroupTransitionController != null) {
            toolbarGroupTransitionController.cancelAll();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    public void clearMenu() {
        this.mResId = 0;
        getMenu().clear();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void collapseActionView() {
        ExpandedActionViewMenuPresenter expandedActionViewMenuPresenter = this.mExpandedMenuPresenter;
        MenuItemImpl menuItemImpl = expandedActionViewMenuPresenter == null ? null : expandedActionViewMenuPresenter.mCurrentExpandedItem;
        if (menuItemImpl != null) {
            menuItemImpl.collapseActionView();
        }
    }

    public void copyTitleAppearance(TextView textView, TextView textView2) {
        if (textView2 == null) {
            return;
        }
        textView.setTextSize(0, textView2.getTextSize());
        textView.setTypeface(textView2.getTypeface());
        textView.setTextColor(textView2.getCurrentTextColor());
        textView.setGravity(textView2.getGravity());
        textView.setIncludeFontPadding(textView2.getIncludeFontPadding());
        textView.setPadding(textView2.getPaddingLeft(), textView2.getPaddingTop(), textView2.getPaddingRight(), textView2.getPaddingBottom());
        textView.setTextAlignment(textView2.getTextAlignment());
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void dismissPopupMenus() {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            cOUIActionMenuView.dismissPopupMenus();
        }
    }

    public void editModeGroupTransition(Runnable runnable, EditModeTitleExitStarter editModeTitleExitStarter, Runnable runnable2) {
        prepareAttachedSearchBarForStructureChange();
        scheduleEditModeButtonGroupSequence(runnable, editModeTitleExitStarter, runnable2);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ActionBar.LayoutParams ? new LayoutParams((ActionBar.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public int getBarrierDirection() {
        if (this.mWindowFrame == null) {
            this.mWindowFrame = new Rect();
        }
        getRootView().getGlobalVisibleRect(this.mWindowFrame);
        return this.mWindowFrame.height() <= getContext().getResources().getDimensionPixelSize(R.dimen.coui_popup_list_window_min_window_height_to_apply_vertical_barrier) ? -1 : 1;
    }

    public TextView getCOUITitleTextView() throws Resources.NotFoundException {
        ensureTitleTextView();
        return this.mTitleTextView;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public int getContentInsetEnd() {
        return this.mContentInsets.getEnd();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public int getContentInsetLeft() {
        return this.mContentInsets.getLeft();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public int getContentInsetRight() {
        return this.mContentInsets.getRight();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public int getContentInsetStart() {
        return this.mContentInsets.getStart();
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public Rect getDisplayFrame() {
        if (this.mDisplayFrame == null) {
            this.mDisplayFrame = new Rect();
        }
        getGlobalVisibleRect(this.mDisplayFrame);
        return this.mDisplayFrame;
    }

    public boolean getIsTitleCenterStyle() {
        return this.mIsTitleCenterStyle;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public Drawable getLogo() {
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getLogoDescription() {
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public Menu getMenu() {
        ensureMenu();
        return this.mMenuView.getMenu();
    }

    public COUIActionMenuView getMenuView() {
        ensureMenuView();
        return this.mMenuView;
    }

    public ToolbarMaterialEffectDelegate getNavButtonEffectDelegate() {
        return this.mNavButtonEffectDelegate;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public Rect getOutsets() {
        return TOOLBAR_OUTSETS;
    }

    public View getOverFlowMenuButton() {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            return cOUIActionMenuView.getOverFlowMenuButton();
        }
        return null;
    }

    public ToolbarMaterialEffectDelegate getOverflowButtonEffectDelegate() {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            return cOUIActionMenuView.getOverflowButtonEffectDelegate();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public Drawable getOverflowIcon() {
        ensureMenu();
        return this.mMenuView.getOverflowIcon();
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public boolean getPopupMenuRuleEnabled() {
        return this.mPopupRuleEnable;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public /* bridge */ /* synthetic */ boolean getPopupMenuVerticalRuleEnabled() {
        return super.getPopupMenuVerticalRuleEnabled();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public int getPopupTheme() {
        return this.mPopupTheme;
    }

    public int getSectionGapMediumLarge() {
        return this.mSectionGapMediumLarge;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getSubtitle() {
        return this.mSubtitleText;
    }

    public ToolbarMaterialEffectDelegate getTextButtonEffectDelegate() {
        return this.mTextButtonEffectDelegate;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getTitle() {
        return this.mTitleText;
    }

    public View getTitleView() {
        return this.mTitleTextView;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public int getType() {
        return 2;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void inflateMenu(int i) {
        super.inflateMenu(i);
        this.mResId = i;
        if (this.mMenuView != null) {
            this.mMenuView.clearRedDotInfo();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.mShowOverflowMenuRunnable);
        releaseTransitionControllers();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.mEatingHover = false;
        }
        if (!this.mEatingHover) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.mEatingHover = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.mEatingHover = false;
        }
        return true;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int iLayoutChildRight;
        int[] iArr2;
        int i8;
        int iLayoutChildLeft;
        int[] iArr3;
        int i9;
        int[] iArr4;
        int i10;
        int i11;
        int iMax;
        int measuredHeight;
        boolean z2;
        int paddingTop;
        int i12;
        int i13;
        int iMax2;
        int i14;
        int i15;
        int i16;
        int[] iArr5;
        int i17;
        int i18;
        int[] iArr6;
        int i19;
        int i20;
        int i21;
        COUIToolbar cOUIToolbar = this;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        int i22 = 1;
        boolean z3 = cOUIToolbar.getLayoutDirection() == 1;
        int width = cOUIToolbar.getWidth();
        int height = cOUIToolbar.getHeight();
        int paddingLeft = cOUIToolbar.getPaddingLeft();
        int paddingRight = cOUIToolbar.getPaddingRight();
        int paddingTop2 = cOUIToolbar.getPaddingTop();
        int paddingBottom = cOUIToolbar.getPaddingBottom();
        int iLayoutChildLeft2 = width - paddingRight;
        int[] iArr7 = cOUIToolbar.mTempMargins;
        iArr7[0] = 0;
        iArr7[1] = 0;
        int minimumHeightCompat = cOUIToolbar.getMinimumHeightCompat();
        if (cOUIToolbar.shouldLayout(cOUIToolbar.mNavButtonView)) {
            ImageButton imageButton = cOUIToolbar.mNavButtonView;
            if (z3) {
                int iLayoutChildRight2 = cOUIToolbar.layoutChildRight(imageButton, paddingLeft, iLayoutChildLeft2, iArr7, minimumHeightCompat);
                cOUIToolbar = this;
                i5 = iLayoutChildLeft2;
                iLayoutChildLeft2 = iLayoutChildRight2;
            } else {
                paddingLeft = cOUIToolbar.layoutChildLeft(imageButton, paddingLeft, iLayoutChildLeft2, iArr7, minimumHeightCompat);
                i5 = iLayoutChildLeft2;
            }
        } else {
            i5 = iLayoutChildLeft2;
        }
        if (cOUIToolbar.shouldLayout(cOUIToolbar.mCollapseButtonView)) {
            ImageButton imageButton2 = cOUIToolbar.mCollapseButtonView;
            if (z3) {
                iLayoutChildLeft2 = cOUIToolbar.layoutChildRight(imageButton2, paddingLeft, iLayoutChildLeft2, iArr7, minimumHeightCompat);
                cOUIToolbar = this;
            } else {
                paddingLeft = cOUIToolbar.layoutChildLeft(imageButton2, paddingLeft, iLayoutChildLeft2, iArr7, minimumHeightCompat);
            }
        }
        if (cOUIToolbar.shouldLayout(cOUIToolbar.mTextButton)) {
            View view = cOUIToolbar.mTextButton;
            if (z3) {
                paddingLeft = cOUIToolbar.layoutChildLeft(view, paddingLeft, iLayoutChildLeft2, iArr7, minimumHeightCompat);
                if (cOUIToolbar.shouldLayout(cOUIToolbar.mMenuView)) {
                    paddingLeft += cOUIToolbar.mGapBetweenTextButtonAndMenuView;
                }
            } else {
                iLayoutChildLeft2 = cOUIToolbar.layoutChildRight(view, paddingLeft, iLayoutChildLeft2, iArr7, minimumHeightCompat);
                if (cOUIToolbar.shouldLayout(cOUIToolbar.mMenuView)) {
                    iLayoutChildLeft2 -= cOUIToolbar.mGapBetweenTextButtonAndMenuView;
                }
            }
        }
        boolean zIsSmallScreen = COUIResponsiveUtils.isSmallScreen(cOUIToolbar.getContext(), cOUIToolbar.getMeasuredWidth());
        if (cOUIToolbar.shouldLayout(cOUIToolbar.mMenuView)) {
            COUIActionMenuView cOUIActionMenuView = cOUIToolbar.mMenuView;
            if (z3) {
                paddingLeft = cOUIToolbar.layoutChildLeft(cOUIActionMenuView, paddingLeft, iLayoutChildLeft2, iArr7, minimumHeightCompat);
                if (!zIsSmallScreen) {
                    paddingLeft += cOUIToolbar.mGapBeforeMenuView;
                }
            } else {
                iLayoutChildLeft2 = cOUIToolbar.layoutChildRight(cOUIActionMenuView, paddingLeft, iLayoutChildLeft2, iArr7, minimumHeightCompat);
                if (!zIsSmallScreen) {
                    iLayoutChildLeft2 -= cOUIToolbar.mGapBeforeMenuView;
                }
            }
        }
        int iLayoutChildLeft3 = paddingLeft;
        if (cOUIToolbar.shouldLayout(cOUIToolbar.mSegmentButton) && !cOUIToolbar.mIsTitleCenterStyle) {
            int measuredWidth = cOUIToolbar.mSegmentButton.getMeasuredWidth();
            int i23 = (width / 2) - (measuredWidth / 2);
            int i24 = measuredWidth + i23;
            if (i23 < iLayoutChildLeft3) {
                i23 = iLayoutChildLeft3;
            } else if (i24 > iLayoutChildLeft2) {
                i23 -= i24 - iLayoutChildLeft2;
            }
            LayoutParams layoutParams = (LayoutParams) cOUIToolbar.mSegmentButton.getLayoutParams();
            View view2 = cOUIToolbar.mSegmentButton;
            if (z3) {
                iLayoutChildLeft3 = cOUIToolbar.layoutChildLeft(view2, i23, iLayoutChildLeft2, iArr7, minimumHeightCompat);
                cOUIToolbar = this;
            } else {
                iLayoutChildLeft2 = cOUIToolbar.layoutChildLeft(view2, i23, iLayoutChildLeft2, iArr7, minimumHeightCompat) - (cOUIToolbar.mSegmentButton.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
            }
        }
        if (cOUIToolbar.shouldLayout(cOUIToolbar.mTitleTextView)) {
            cOUIToolbar.addCustomViewsWithGravity(cOUIToolbar.mTempViews, 1);
            int viewListMeasuredWidth = cOUIToolbar.getViewListMeasuredWidth(cOUIToolbar.mTempViews, iArr7);
            int iLayoutChildLeft4 = (width / 2) - (viewListMeasuredWidth / 2);
            int i25 = viewListMeasuredWidth + iLayoutChildLeft4;
            if (iLayoutChildLeft4 < iLayoutChildLeft3) {
                iLayoutChildLeft4 = iLayoutChildLeft3;
            } else if (i25 > iLayoutChildLeft2) {
                iLayoutChildLeft4 -= i25 - iLayoutChildLeft2;
            }
            int size = cOUIToolbar.mTempViews.size();
            int i26 = 0;
            while (i26 < size) {
                int i27 = i22;
                ViewGroup.LayoutParams layoutParams2 = cOUIToolbar.mTempViews.get(i26).getLayoutParams();
                if (layoutParams2 != null && (layoutParams2 instanceof LayoutParams) && ((LayoutParams) layoutParams2).mTypeSegmentButton) {
                    i21 = i26;
                } else {
                    i21 = i26;
                    iLayoutChildLeft4 = cOUIToolbar.layoutChildLeft(cOUIToolbar.mTempViews.get(i26), iLayoutChildLeft4, iLayoutChildLeft2, iArr7, minimumHeightCompat);
                }
                i26 = i21 + 1;
                i22 = i27;
            }
        }
        int i28 = i22;
        iArr7[0] = Math.max(0, cOUIToolbar.getContentInsetLeft() - iLayoutChildLeft3);
        iArr7[i28] = Math.max(0, cOUIToolbar.getContentInsetRight() - (i5 - iLayoutChildLeft2));
        int iMax3 = Math.max(iLayoutChildLeft3, cOUIToolbar.getContentInsetLeft());
        int iMin = Math.min(iLayoutChildLeft2, width - cOUIToolbar.getContentInsetRight());
        if (cOUIToolbar.shouldLayout(cOUIToolbar.mExpandedActionView)) {
            View view3 = cOUIToolbar.mExpandedActionView;
            if (z3) {
                iMin = cOUIToolbar.layoutChildRight(view3, iMax3, iMin, iArr7, minimumHeightCompat);
                cOUIToolbar = this;
            } else {
                iMax3 = cOUIToolbar.layoutChildLeft(view3, iMax3, iMin, iArr7, minimumHeightCompat);
            }
        }
        if (cOUIToolbar.shouldLayout(cOUIToolbar.mLogoView)) {
            ImageView imageView = cOUIToolbar.mLogoView;
            if (z3) {
                int iLayoutChildRight3 = cOUIToolbar.layoutChildRight(imageView, iMax3, iMin, iArr7, minimumHeightCompat);
                cOUIToolbar = this;
                i7 = iLayoutChildRight3;
                iArr = iArr7;
                i6 = minimumHeightCompat;
            } else {
                iMax3 = cOUIToolbar.layoutChildLeft(imageView, iMax3, iMin, iArr7, minimumHeightCompat);
                iArr = iArr7;
                i6 = minimumHeightCompat;
                i7 = iMin;
            }
        } else {
            iArr = iArr7;
            i6 = minimumHeightCompat;
            i7 = iMin;
        }
        cOUIToolbar.addCustomViewsWithGravity(cOUIToolbar.mTempViews, 3);
        int size2 = cOUIToolbar.mTempViews.size();
        if (cOUIToolbar.mHasSearchViewFlag) {
            iLayoutChildLeft = iMax3;
            int i29 = 0;
            while (i29 < size2) {
                ViewGroup.LayoutParams layoutParams3 = cOUIToolbar.mTempViews.get(i29).getLayoutParams();
                if (cOUIToolbar.isDummyView(cOUIToolbar.mTempViews.get(i29), (LayoutParams) layoutParams3)) {
                    iArr6 = iArr;
                    i19 = i6;
                    i20 = i7;
                } else if (layoutParams3 != null && (layoutParams3 instanceof LayoutParams) && ((LayoutParams) layoutParams3).mTypeSearch) {
                    cOUIToolbar.layoutChildLeft(cOUIToolbar.mTempViews.get(i29), 0, width, cOUIToolbar.mSearchCollapsingMargins, 0);
                    iArr6 = iArr;
                    i19 = i6;
                    i20 = i7;
                } else {
                    iArr6 = iArr;
                    i19 = i6;
                    i20 = i7;
                    iLayoutChildLeft = cOUIToolbar.layoutChildLeft(cOUIToolbar.mTempViews.get(i29), iLayoutChildLeft, i20, iArr6, i19);
                }
                i29++;
                i7 = i20;
                iArr = iArr6;
                i6 = i19;
            }
            iLayoutChildRight = i7;
            i8 = i6;
            iArr2 = iArr;
        } else {
            int[] iArr8 = iArr;
            int i30 = i6;
            iLayoutChildRight = i7;
            int i31 = 0;
            while (i31 < size2) {
                View view4 = cOUIToolbar.mTempViews.get(i31);
                LayoutParams layoutParams4 = (LayoutParams) view4.getLayoutParams();
                if (layoutParams4.mTypeTextButton || cOUIToolbar.isDummyView(view4, layoutParams4)) {
                    iArr3 = iArr8;
                    i9 = i30;
                } else {
                    iArr3 = iArr8;
                    i9 = i30;
                    iMax3 = cOUIToolbar.layoutChildLeft(view4, iMax3, iLayoutChildRight, iArr8, i30);
                }
                i31++;
                iArr8 = iArr3;
                i30 = i9;
            }
            iArr2 = iArr8;
            i8 = i30;
            iLayoutChildLeft = iMax3;
        }
        cOUIToolbar.addCustomViewsWithGravity(cOUIToolbar.mTempViews, 5);
        int size3 = cOUIToolbar.mTempViews.size();
        if (cOUIToolbar.mHasSearchViewFlag) {
            int iLayoutChildRight4 = iLayoutChildRight;
            int i32 = 0;
            while (i32 < size3) {
                ViewGroup.LayoutParams layoutParams5 = cOUIToolbar.mTempViews.get(i32).getLayoutParams();
                if (cOUIToolbar.isDummyView(cOUIToolbar.mTempViews.get(i32), (LayoutParams) layoutParams5)) {
                    iArr5 = iArr2;
                    i17 = i8;
                    i18 = iLayoutChildLeft;
                } else if (layoutParams5 != null && (layoutParams5 instanceof LayoutParams) && ((LayoutParams) layoutParams5).mTypeSearch) {
                    cOUIToolbar.layoutChildRight(cOUIToolbar.mTempViews.get(i32), 0, width, cOUIToolbar.mSearchCollapsingMargins, 0);
                    iArr5 = iArr2;
                    i17 = i8;
                    i18 = iLayoutChildLeft;
                } else {
                    iArr5 = iArr2;
                    i17 = i8;
                    i18 = iLayoutChildLeft;
                    iLayoutChildRight4 = cOUIToolbar.layoutChildRight(cOUIToolbar.mTempViews.get(i32), i18, iLayoutChildRight4, iArr5, i17);
                }
                i32++;
                iLayoutChildLeft = i18;
                iArr2 = iArr5;
                i8 = i17;
            }
            iLayoutChildRight = iLayoutChildRight4;
            iArr4 = iArr2;
            i10 = i8;
            iMax = iLayoutChildLeft;
        } else {
            iArr4 = iArr2;
            i10 = i8;
            int i33 = iLayoutChildLeft;
            if (z3) {
                for (int i34 = size3 - 1; i34 >= 0; i34--) {
                    View view5 = cOUIToolbar.mTempViews.get(i34);
                    LayoutParams layoutParams6 = (LayoutParams) view5.getLayoutParams();
                    if (!layoutParams6.mTypeTextButton && !cOUIToolbar.isDummyView(view5, layoutParams6)) {
                        iLayoutChildRight = cOUIToolbar.layoutChildRight(view5, i33, iLayoutChildRight, iArr4, i10);
                    }
                }
            } else {
                int i35 = 0;
                while (i35 < size3) {
                    View view6 = cOUIToolbar.mTempViews.get(i35);
                    LayoutParams layoutParams7 = (LayoutParams) view6.getLayoutParams();
                    if (layoutParams7.mTypeTextButton || cOUIToolbar.isDummyView(view6, layoutParams7)) {
                        i11 = i33;
                    } else {
                        i11 = i33;
                        iLayoutChildRight = cOUIToolbar.layoutChildRight(view6, i33, iLayoutChildRight, iArr4, i10);
                    }
                    i35++;
                    i33 = i11;
                }
            }
            iMax = i33;
        }
        if (!cOUIToolbar.shouldLayout(cOUIToolbar.mTitleTextView)) {
            cOUIToolbar.addCustomViewsWithGravity(cOUIToolbar.mTempViews, i28);
            int viewListMeasuredWidth2 = cOUIToolbar.getViewListMeasuredWidth(cOUIToolbar.mTempViews, iArr4);
            int i36 = (width / 2) - (viewListMeasuredWidth2 / 2);
            int i37 = viewListMeasuredWidth2 + i36;
            int i38 = cOUIToolbar.mSectionGap;
            if (i36 < iMax + i38) {
                i36 = iMax + i38;
            } else if (i37 > iLayoutChildRight - i38) {
                i36 -= i37 - (iLayoutChildRight - i38);
            }
            int size4 = cOUIToolbar.mTempViews.size();
            int iLayoutChildLeft5 = i36;
            for (int i39 = 0; i39 < size4; i39++) {
                ViewGroup.LayoutParams layoutParams8 = cOUIToolbar.mTempViews.get(i39).getLayoutParams();
                if (layoutParams8 == null || !(layoutParams8 instanceof LayoutParams) || !((LayoutParams) layoutParams8).mTypeSegmentButton) {
                    iLayoutChildLeft5 = cOUIToolbar.layoutChildLeft(cOUIToolbar.mTempViews.get(i39), iLayoutChildLeft5, iLayoutChildRight, iArr4, i10);
                }
            }
        }
        cOUIToolbar.mTempViews.clear();
        boolean zShouldLayout = cOUIToolbar.shouldLayout(cOUIToolbar.mTitleTextView);
        boolean zShouldLayout2 = cOUIToolbar.shouldLayout(cOUIToolbar.mSubtitleTextView);
        if (zShouldLayout) {
            LayoutParams layoutParams9 = (LayoutParams) cOUIToolbar.mTitleTextView.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams9).bottomMargin + cOUIToolbar.mTitleTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin;
        } else {
            measuredHeight = 0;
        }
        if (zShouldLayout2) {
            LayoutParams layoutParams10 = (LayoutParams) cOUIToolbar.mSubtitleTextView.getLayoutParams();
            measuredHeight += cOUIToolbar.mSubtitleTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams10).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams10).bottomMargin;
        }
        if (zShouldLayout || zShouldLayout2) {
            TextView textView = zShouldLayout ? cOUIToolbar.mTitleTextView : cOUIToolbar.mSubtitleTextView;
            TextView textView2 = zShouldLayout2 ? cOUIToolbar.mSubtitleTextView : cOUIToolbar.mTitleTextView;
            LayoutParams layoutParams11 = (LayoutParams) textView.getLayoutParams();
            LayoutParams layoutParams12 = (LayoutParams) textView2.getLayoutParams();
            boolean z4 = (zShouldLayout && cOUIToolbar.mTitleTextView.getMeasuredWidth() > 0) || (zShouldLayout2 && cOUIToolbar.mSubtitleTextView.getMeasuredWidth() > 0);
            int i40 = cOUIToolbar.mGravity & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
            if (i40 == 48) {
                z2 = zShouldLayout2;
                paddingTop = cOUIToolbar.getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams11).topMargin + cOUIToolbar.mTitleMarginTop;
            } else if (i40 != 80) {
                int iMax4 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                int i41 = ((ViewGroup.MarginLayoutParams) layoutParams11).topMargin;
                z2 = zShouldLayout2;
                int i42 = cOUIToolbar.mTitleMarginTop;
                if (iMax4 < i41 + i42) {
                    iMax4 = i41 + i42;
                } else {
                    int i43 = (((height - paddingBottom) - measuredHeight) - iMax4) - paddingTop2;
                    int i44 = ((ViewGroup.MarginLayoutParams) layoutParams11).bottomMargin;
                    int i45 = cOUIToolbar.mTitleMarginBottom;
                    if (i43 < i44 + i45) {
                        iMax4 = Math.max(0, iMax4 - ((((ViewGroup.MarginLayoutParams) layoutParams12).bottomMargin + i45) - i43));
                    }
                }
                paddingTop = paddingTop2 + iMax4;
            } else {
                z2 = zShouldLayout2;
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams12).bottomMargin) - cOUIToolbar.mTitleMarginBottom) - measuredHeight;
            }
            if (cOUIToolbar.mIsTitleCenterStyle) {
                int iMax5 = Math.max(zShouldLayout ? cOUIToolbar.mTitleTextView.getMeasuredWidth() : 0, z2 ? cOUIToolbar.mSubtitleTextView.getMeasuredWidth() : 0);
                int width2 = cOUIToolbar.getWidth() - (Math.max(cOUIToolbar.mTitlePosition[0], cOUIToolbar.getWidth() - cOUIToolbar.mTitlePosition[1]) * 2);
                int[] iArr9 = cOUIToolbar.mTitlePosition;
                int i46 = iArr9[1] - iArr9[0];
                if (zShouldLayout) {
                    LayoutParams layoutParams13 = (LayoutParams) cOUIToolbar.mTitleTextView.getLayoutParams();
                    int measuredWidth2 = cOUIToolbar.mTitleTextView.getMeasuredWidth();
                    int width3 = (cOUIToolbar.getWidth() - measuredWidth2) / 2;
                    int i47 = width3 + measuredWidth2;
                    int measuredHeight2 = cOUIToolbar.mTitleTextView.getMeasuredHeight() + paddingTop;
                    if (width2 < iMax5) {
                        int[] iArr10 = cOUIToolbar.mTitlePosition;
                        if (measuredWidth2 >= i46) {
                            int i48 = iArr10[0];
                            i47 = iArr10[1];
                            width3 = i48;
                        } else {
                            width3 = iArr10[0] + ((i46 - measuredWidth2) / 2);
                            i47 = width3 + measuredWidth2;
                        }
                    }
                    cOUIToolbar.mTitleTextView.layout(width3, paddingTop, i47, measuredHeight2);
                    paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) layoutParams13).bottomMargin;
                }
                if (z2) {
                    int i49 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) cOUIToolbar.mSubtitleTextView.getLayoutParams())).topMargin;
                    int measuredWidth3 = cOUIToolbar.mSubtitleTextView.getMeasuredWidth();
                    int width4 = (cOUIToolbar.getWidth() - measuredWidth3) / 2;
                    int i50 = width4 + measuredWidth3;
                    int measuredHeight3 = cOUIToolbar.mSubtitleTextView.getMeasuredHeight() + i49;
                    if (width2 < iMax5) {
                        int[] iArr11 = cOUIToolbar.mTitlePosition;
                        if (measuredWidth3 >= i46) {
                            width4 = iArr11[0];
                            i50 = iArr11[1];
                        } else {
                            width4 = iArr11[0] + ((i46 - measuredWidth3) / 2);
                            i50 = width4 + measuredWidth3;
                        }
                    }
                    cOUIToolbar.mSubtitleTextView.layout(width4, i49, i50, measuredHeight3);
                }
            } else if (z3) {
                int i51 = ((z4 ? cOUIToolbar.mTitleMarginStart : 0) - iArr4[1]) + ((cOUIToolbar.mHasCustomViewBeforeTitle || cOUIToolbar.shouldLayout(cOUIToolbar.mNavButtonView)) ? cOUIToolbar.mGapBetweenNavigationAndTitle : 0);
                if (cOUIToolbar.mIsTiny) {
                    i14 = 0;
                } else {
                    i14 = 0;
                    iLayoutChildRight -= Math.max(0, i51);
                }
                iArr4[1] = Math.max(i14, -i51);
                if (zShouldLayout) {
                    LayoutParams layoutParams14 = (LayoutParams) cOUIToolbar.mTitleTextView.getLayoutParams();
                    int iMax6 = Math.max(iMax, iLayoutChildRight - cOUIToolbar.mTitleTextView.getMeasuredWidth());
                    int measuredHeight4 = cOUIToolbar.mTitleTextView.getMeasuredHeight() + paddingTop;
                    cOUIToolbar.mTitleTextView.layout(iMax6, paddingTop, iLayoutChildRight, measuredHeight4);
                    i15 = iMax6 - cOUIToolbar.mTitleMarginEnd;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) layoutParams14).bottomMargin;
                } else {
                    i15 = iLayoutChildRight;
                }
                if (z2) {
                    int i52 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) cOUIToolbar.mSubtitleTextView.getLayoutParams())).topMargin;
                    cOUIToolbar.mSubtitleTextView.layout(iLayoutChildRight - cOUIToolbar.mSubtitleTextView.getMeasuredWidth(), i52, iLayoutChildRight, cOUIToolbar.mSubtitleTextView.getMeasuredHeight() + i52);
                    i16 = iLayoutChildRight - cOUIToolbar.mTitleMarginEnd;
                } else {
                    i16 = iLayoutChildRight;
                }
                if (z4) {
                    iLayoutChildRight = Math.min(i15, i16);
                }
            } else {
                int i53 = ((z4 ? cOUIToolbar.mTitleMarginStart : 0) - iArr4[0]) + ((cOUIToolbar.mHasCustomViewBeforeTitle || cOUIToolbar.shouldLayout(cOUIToolbar.mNavButtonView)) ? cOUIToolbar.mGapBetweenNavigationAndTitle : 0);
                if (!cOUIToolbar.mIsTiny) {
                    iMax = Math.max(0, i53) + iMax;
                }
                iArr4[0] = Math.max(0, -i53);
                if (zShouldLayout) {
                    LayoutParams layoutParams15 = (LayoutParams) cOUIToolbar.mTitleTextView.getLayoutParams();
                    int iMin2 = Math.min(cOUIToolbar.mTitleTextView.getMeasuredWidth() + iMax, iLayoutChildRight);
                    int measuredHeight5 = cOUIToolbar.mTitleTextView.getMeasuredHeight() + paddingTop;
                    cOUIToolbar.mTitleTextView.layout(iMax, paddingTop, iMin2, measuredHeight5);
                    i12 = iMin2 + cOUIToolbar.mTitleMarginEnd;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) layoutParams15).bottomMargin;
                } else {
                    i12 = iMax;
                }
                if (z2) {
                    int i54 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) cOUIToolbar.mSubtitleTextView.getLayoutParams())).topMargin;
                    int measuredWidth4 = cOUIToolbar.mSubtitleTextView.getMeasuredWidth() + iMax;
                    cOUIToolbar.mSubtitleTextView.layout(iMax, i54, measuredWidth4, cOUIToolbar.mSubtitleTextView.getMeasuredHeight() + i54);
                    i13 = measuredWidth4 + cOUIToolbar.mTitleMarginEnd;
                } else {
                    i13 = iMax;
                }
                if (z4) {
                    iMax2 = Math.max(i12, i13);
                }
            }
            iMax2 = iMax;
        } else {
            iMax2 = iMax;
        }
        if (cOUIToolbar.shouldLayout(cOUIToolbar.mDummyView)) {
            View view7 = cOUIToolbar.mDummyView;
            if (z3) {
                cOUIToolbar.layoutChildRight(view7, iMax2, iLayoutChildRight, iArr4, i10);
            } else {
                cOUIToolbar.layoutChildLeft(view7, iMax2, iLayoutChildRight, iArr4, i10);
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        char c;
        char c2;
        boolean z;
        int i3;
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int i4;
        int iCombineMeasuredStates2;
        int iMax2;
        int i5;
        int iCombineMeasuredStates3;
        int iMax3;
        int measuredWidth2;
        boolean z2;
        MenuBuilder menuBuilder;
        int[] iArr;
        int i6;
        int measuredWidth3;
        int iCombineMeasuredStates4;
        int i7;
        int iMax4;
        int i8;
        int i9;
        int iMax5;
        int measuredHeight;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr2;
        int i15;
        int iMeasureText;
        int i16;
        int i17;
        char c3;
        char c4;
        int measuredWidth4;
        int iMax6;
        int iCombineMeasuredStates5;
        int[] iArr3;
        int i18;
        int iMax7;
        int iCombineMeasuredStates6;
        int i19;
        int i20;
        int i21;
        int i22;
        int size = View.MeasureSpec.getSize(i);
        refreshWidthLimits(size);
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        boolean z3 = getLayoutDirection() == 1;
        boolean z4 = this.mIsTitleCenterStyle;
        int[] iArr4 = this.mTempMargins;
        if (z4) {
            if (getLayoutDirection() == 1) {
                c4 = 0;
                c3 = 1;
            } else {
                c3 = 0;
                c4 = 1;
            }
            int contentInsetStart = getContentInsetStart();
            int iMax8 = Math.max(contentInsetStart, 0);
            iArr4[c3] = Math.max(0, contentInsetStart);
            if (shouldLayout(this.mMenuView)) {
                changeToolbarPadding((MenuBuilder) this.mMenuView.getMenu(), null, z3, i, false);
                measureChildConstrained(this.mMenuView, i, 0, i2, 0, this.mMaxButtonHeight);
                measuredWidth4 = this.mMenuView.getMeasuredWidth() + getHorizontalMargins(this.mMenuView);
                iMax6 = Math.max(0, this.mMenuView.getMeasuredHeight() + getVerticalMargins(this.mMenuView));
                iCombineMeasuredStates5 = View.combineMeasuredStates(0, this.mMenuView.getMeasuredState());
            } else {
                measuredWidth4 = 0;
                iMax6 = 0;
                iCombineMeasuredStates5 = 0;
            }
            int contentInsetEnd = getContentInsetEnd();
            int iMax9 = Math.max(contentInsetEnd, measuredWidth4) + iMax8;
            iArr4[c4] = Math.max(0, contentInsetEnd - measuredWidth4);
            if (shouldLayout(this.mExpandedActionView)) {
                iArr3 = iArr4;
                iMax9 += measureChildCollapseMargins(this.mExpandedActionView, i, iMax9, i2, 0, iArr3);
                iMax6 = Math.max(iMax6, this.mExpandedActionView.getMeasuredHeight() + getVerticalMargins(this.mExpandedActionView));
                iCombineMeasuredStates5 = View.combineMeasuredStates(iCombineMeasuredStates5, this.mExpandedActionView.getMeasuredState());
            } else {
                iArr3 = iArr4;
            }
            int childCount = getChildCount();
            for (int i23 = 0; i23 < childCount; i23++) {
                View childAt = getChildAt(i23);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.mViewType == 0 && shouldLayout(childAt) && !layoutParams.mTypeSegmentButton) {
                    iMax9 += measureChildCollapseMargins(childAt, i, iMax9, i2, 0, iArr3);
                    int iMax10 = Math.max(iMax6, childAt.getMeasuredHeight() + getVerticalMargins(childAt));
                    iCombineMeasuredStates5 = View.combineMeasuredStates(iCombineMeasuredStates5, childAt.getMeasuredState());
                    iMax6 = iMax10;
                } else {
                    iMax9 = iMax9;
                }
            }
            int i24 = iMax9;
            int i25 = this.mTitleMarginTop + this.mTitleMarginBottom;
            if (shouldLayout(this.mTitleTextView)) {
                this.mTitleTextView.getLayoutParams().width = -2;
                this.mTitleTextView.setTextSize(0, this.mTitleTextSize);
                measureChildCollapseMargins(this.mTitleTextView, i, 0, i2, i25, iArr3);
                i18 = i25;
                int measuredWidth5 = this.mTitleTextView.getMeasuredWidth() + getHorizontalMargins(this.mTitleTextView);
                int measuredHeight2 = this.mTitleTextView.getMeasuredHeight() + getVerticalMargins(this.mTitleTextView);
                iMax7 = measuredWidth5;
                iCombineMeasuredStates6 = View.combineMeasuredStates(iCombineMeasuredStates5, this.mTitleTextView.getMeasuredState());
                i19 = measuredHeight2;
            } else {
                i18 = i25;
                iMax7 = 0;
                iCombineMeasuredStates6 = iCombineMeasuredStates5;
                i19 = 0;
            }
            if (shouldLayout(this.mSubtitleTextView)) {
                this.mSubtitleTextView.getLayoutParams().width = -2;
                i21 = i2;
                i20 = i;
                iMax7 = Math.max(iMax7, measureChildCollapseMargins(this.mSubtitleTextView, i20, 0, i21, i19 + i18, iArr3));
                iCombineMeasuredStates6 = View.combineMeasuredStates(iCombineMeasuredStates6, this.mSubtitleTextView.getMeasuredState());
            } else {
                i20 = i;
                i21 = i2;
            }
            int iMax11 = Math.max(iMax6, i19);
            int paddingRight = getPaddingRight() + getPaddingLeft() + i24 + iMax7;
            int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax11;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i20, iCombineMeasuredStates6 & (-16777216));
            int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i21, iCombineMeasuredStates6 << 16);
            if (shouldCollapse()) {
                iResolveSizeAndState2 = 0;
            }
            setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
            calculateTitlePosition(this.mTitlePosition);
            int[] iArr5 = this.mTitlePosition;
            int i26 = iArr5[1] - iArr5[0];
            if (shouldLayout(this.mTitleTextView)) {
                this.mTitleTextView.setMaxWidth(i26);
                i22 = i18;
                measureChildCollapseMargins(this.mTitleTextView, View.MeasureSpec.makeMeasureSpec(i26, Integer.MIN_VALUE), 0, i21, i22, iArr3);
            } else {
                i22 = i18;
            }
            if (shouldLayout(this.mSubtitleTextView)) {
                this.mSubtitleTextView.setMaxWidth(i26);
                measureChildCollapseMargins(this.mSubtitleTextView, View.MeasureSpec.makeMeasureSpec(i26, Integer.MIN_VALUE), 0, i2, i22 + i19, iArr3);
                return;
            }
            return;
        }
        if (getLayoutDirection() == 1) {
            c2 = 0;
            c = 1;
        } else {
            c = 0;
            c2 = 1;
        }
        if (shouldLayout(this.mNavButtonView)) {
            changeToolbarPadding(null, this.mNavButtonView, z3, i, false);
            z = z3;
            i3 = 0;
            measureChildConstrained(this.mNavButtonView, i, 0, i2, 0, -1);
            measuredWidth = this.mNavButtonView.getMeasuredWidth() + getHorizontalMargins(this.mNavButtonView);
            iMax = Math.max(0, this.mNavButtonView.getMeasuredHeight() + getVerticalMargins(this.mNavButtonView));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.mNavButtonView.getMeasuredState());
        } else {
            z = z3;
            i3 = 0;
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (shouldLayout(this.mCollapseButtonView)) {
            i4 = -16777216;
            measureChildConstrained(this.mCollapseButtonView, i, i3, i2, 0, this.mMaxButtonHeight);
            measuredWidth = this.mCollapseButtonView.getMeasuredWidth() + getHorizontalMargins(this.mCollapseButtonView);
            iMax2 = Math.max(iMax, this.mCollapseButtonView.getMeasuredHeight() + getVerticalMargins(this.mCollapseButtonView));
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.mCollapseButtonView.getMeasuredState());
        } else {
            i4 = -16777216;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = iMax;
        }
        int contentInsetStart2 = getContentInsetStart();
        int iMax12 = Math.max(contentInsetStart2, measuredWidth);
        iArr4[c] = Math.max(0, contentInsetStart2 - measuredWidth);
        if (shouldLayout(this.mTextButton)) {
            measureChildCollapseMargins(this.mTextButton, i, iMax12, i2, 0, iArr4);
            i5 = iMax12;
            int measuredWidth6 = this.mTextButton.getMeasuredWidth() + getHorizontalMargins(this.mTextButton);
            int iMax13 = Math.max(iMax2, this.mTextButton.getMeasuredHeight() + getVerticalMargins(this.mTextButton));
            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates2, this.mTextButton.getMeasuredState());
            iMax3 = iMax13;
            measuredWidth2 = measuredWidth6;
        } else {
            i5 = iMax12;
            iCombineMeasuredStates3 = iCombineMeasuredStates2;
            iMax3 = iMax2;
            measuredWidth2 = 0;
        }
        boolean zIsSmallScreen = COUIResponsiveUtils.isSmallScreen(getContext(), View.MeasureSpec.getSize(i));
        if (shouldLayout(this.mMenuView)) {
            MenuBuilder menuBuilder2 = (MenuBuilder) this.mMenuView.getMenu();
            boolean z5 = z;
            changeToolbarPadding(menuBuilder2, this.mNavButtonView, z5, i, false);
            menuBuilder = menuBuilder2;
            z2 = z5;
            int i27 = i5;
            measureChildConstrained(this.mMenuView, i, i27, i2, 0, this.mMaxButtonHeight);
            i5 = i27;
            measuredWidth2 += this.mMenuView.getMeasuredWidth() + getHorizontalMargins(this.mMenuView);
            iMax3 = Math.max(iMax3, this.mMenuView.getMeasuredHeight() + getVerticalMargins(this.mMenuView));
            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, this.mMenuView.getMeasuredState());
            if (shouldLayout(this.mTextButton)) {
                measuredWidth2 += this.mGapBetweenTextButtonAndMenuView;
            }
        } else {
            z2 = z;
            menuBuilder = null;
        }
        if (measuredWidth2 > 0) {
            changeToolbarPadding(null, this.mNavButtonView, z2, i, true);
            if (!zIsSmallScreen) {
                measuredWidth2 += this.mGapBeforeMenuView;
            }
        }
        addCustomViewsWithGravity(this.mTempViews, 8388611);
        this.mHasCustomViewBeforeTitle = (this.mTempViews.isEmpty() || zIsSmallScreen) ? false : true;
        int size2 = this.mTempViews.size();
        int i28 = 0;
        int iCombineMeasuredStates7 = iCombineMeasuredStates3;
        int iMax14 = iMax3;
        int iMeasureChildCollapseMargins = i5;
        while (true) {
            if (i28 >= size2) {
                iArr = iArr4;
                i6 = iCombineMeasuredStates7;
                break;
            }
            View view = this.mTempViews.get(i28);
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            if (layoutParams2.mViewType != 0 || layoutParams2.mTypeTextButton || layoutParams2.mTypeSegmentButton || isDummyView(view, layoutParams2) || !shouldLayout(view)) {
                i16 = size2;
                i17 = i28;
                iArr = iArr4;
                i6 = iCombineMeasuredStates7;
                if (isDummyView(view, layoutParams2) && this.mTempViews.size() == 1) {
                    this.mHasCustomViewBeforeTitle = false;
                    break;
                }
                iCombineMeasuredStates7 = i6;
            } else {
                i16 = size2;
                i17 = i28;
                int[] iArr6 = iArr4;
                iArr = iArr6;
                iMeasureChildCollapseMargins += measureChildCollapseMargins(view, i, iMeasureChildCollapseMargins + measuredWidth2, i2, 0, iArr6);
                iMax14 = Math.max(iMax14, view.getMeasuredHeight() + getVerticalMargins(view));
                iCombineMeasuredStates7 = View.combineMeasuredStates(iCombineMeasuredStates7, view.getMeasuredState());
            }
            i28 = i17 + 1;
            size2 = i16;
            iArr4 = iArr;
        }
        boolean z6 = z2;
        changeToolbarPadding(menuBuilder, this.mNavButtonView, z6, i, this.mHasCustomViewBeforeTitle || measuredWidth2 > 0);
        int i29 = this.mTitleMarginTop + this.mTitleMarginBottom;
        int i30 = this.mTitleMarginStart + this.mTitleMarginEnd;
        if (!shouldLayout(this.mSegmentButton) || this.mIsTitleCenterStyle) {
            measuredWidth3 = 0;
            iCombineMeasuredStates4 = i6;
        } else {
            if (shouldLayout(this.mTitleTextView)) {
                this.mTitleTextView.getLayoutParams().width = -2;
                this.mTitleTextView.setTextSize(0, this.mTitleTextSize);
                TextPaint paint = this.mTitleTextView.getPaint();
                CharSequence charSequence = this.mTitleText;
                iMeasureText = (int) paint.measureText(charSequence, 0, charSequence.length());
            } else {
                iMeasureText = 0;
            }
            int i31 = (size / 2) - iMeasureChildCollapseMargins;
            if (iMeasureText <= ((i31 - (this.mSegmentButtonMinWidth / 2)) - this.mSectionGap) - getPaddingStart()) {
                int paddingStart = ((i31 - iMeasureText) - this.mSectionGap) - getPaddingStart();
                measureChildMaxWidthConstrained(this.mSegmentButton, i, iMeasureChildCollapseMargins, zIsSmallScreen ? Math.min(paddingStart * 2, this.mSegmentButtonMaxWidth) : paddingStart * 2, i2, this.mSegmentButtonHeight);
            } else {
                measureChildMaxWidthConstrained(this.mSegmentButton, i, iMeasureChildCollapseMargins, (((i31 - getPaddingStart()) - this.mSectionGap) / 2) * 2, i2, this.mSegmentButtonHeight);
            }
            measuredWidth3 = this.mSegmentButton.getMeasuredWidth() + getHorizontalMargins(this.mSegmentButton);
            iMax14 = Math.max(iMax14, this.mSegmentButton.getMeasuredHeight() + getVerticalMargins(this.mSegmentButton));
            iCombineMeasuredStates4 = View.combineMeasuredStates(i6, this.mSegmentButton.getMeasuredState());
        }
        int i32 = this.mSectionGap;
        int iMax15 = iMeasureChildCollapseMargins == 0 ? i32 + measuredWidth2 : (i32 * 2) + iMeasureChildCollapseMargins + measuredWidth2;
        if (shouldLayout(this.mTitleTextView)) {
            this.mTitleTextView.getLayoutParams().width = -2;
            this.mTitleTextView.setTextSize(0, this.mTitleTextSize);
            TextPaint paint2 = this.mTitleTextView.getPaint();
            CharSequence charSequence2 = this.mTitleText;
            int iMin = Math.min((int) paint2.measureText(charSequence2, 0, charSequence2.length()), this.mTitleTextMinWidth) + ((this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) ? this.mGapBetweenNavigationAndTitle : 0);
            int i33 = this.mSectionGap;
            i7 = iMin;
            iMax15 = Math.max((iMeasureChildCollapseMargins + iMin + i33) * 2, (i33 + measuredWidth2) * 2);
        } else {
            i7 = 0;
        }
        addCustomCenterViews(this.mTempViews);
        int size3 = this.mTempViews.size();
        int i34 = iMax14;
        int iMeasureChildCollapseMargins2 = measuredWidth3;
        int i35 = i34;
        int i36 = 0;
        while (i36 < size3) {
            View view2 = this.mTempViews.get(i36);
            LayoutParams layoutParams3 = (LayoutParams) view2.getLayoutParams();
            int i37 = i35;
            if (layoutParams3.mViewType != 0 || layoutParams3.mTypeSegmentButton || !shouldLayout(view2) || isDummyView(view2, layoutParams3)) {
                i13 = size3;
                i14 = i36;
                iArr2 = iArr;
                i15 = size;
                iCombineMeasuredStates4 = iCombineMeasuredStates4;
                i35 = i37;
            } else {
                i13 = size3;
                i14 = i36;
                iArr2 = iArr;
                i15 = size;
                int i38 = iCombineMeasuredStates4;
                iMeasureChildCollapseMargins2 += measureChildCollapseMargins(view2, i, iMax15, i2, 0, iArr2);
                iMax15 += iMeasureChildCollapseMargins2;
                int iMax16 = Math.max(i37, view2.getMeasuredHeight() + getVerticalMargins(view2));
                iCombineMeasuredStates4 = View.combineMeasuredStates(i38, view2.getMeasuredState());
                i35 = iMax16;
            }
            i36 = i14 + 1;
            iArr = iArr2;
            size = i15;
            size3 = i13;
        }
        int iMax17 = i35;
        int i39 = size;
        int[] iArr7 = iArr;
        int iCombineMeasuredStates8 = iCombineMeasuredStates4;
        int i40 = i39 / 2;
        int i41 = (iMeasureChildCollapseMargins2 / 2) + i40;
        int paddingStart2 = (this.mSectionGap + i41) - getPaddingStart();
        int paddingEnd = (i41 + this.mSectionGap) - getPaddingEnd();
        int contentInsetEnd2 = getContentInsetEnd();
        if (iMeasureChildCollapseMargins2 > 0) {
            if (!z6) {
                paddingStart2 = paddingEnd;
            }
            iMax4 = iMeasureChildCollapseMargins + paddingStart2;
        } else {
            iMax4 = iMeasureChildCollapseMargins + Math.max(contentInsetEnd2, measuredWidth2);
            if (measuredWidth2 > 0) {
                iMax4 += this.mSectionGap;
            }
        }
        iArr7[c2] = Math.max(0, contentInsetEnd2 - measuredWidth2);
        if (shouldLayout(this.mExpandedActionView)) {
            int i42 = iMax4;
            iMax4 = i42 + measureChildCollapseMargins(this.mExpandedActionView, i, i42, i2, 0, iArr7);
            iMax17 = Math.max(iMax17, this.mExpandedActionView.getMeasuredHeight() + getVerticalMargins(this.mExpandedActionView));
            iCombineMeasuredStates8 = View.combineMeasuredStates(iCombineMeasuredStates8, this.mExpandedActionView.getMeasuredState());
        }
        int iMeasureChildCollapseMargins3 = iMax4;
        if (shouldLayout(this.mLogoView)) {
            iMeasureChildCollapseMargins3 += measureChildCollapseMargins(this.mLogoView, i, iMeasureChildCollapseMargins3, i2, 0, iArr7);
            iMax17 = Math.max(iMax17, this.mLogoView.getMeasuredHeight() + getVerticalMargins(this.mLogoView));
            iCombineMeasuredStates8 = View.combineMeasuredStates(iCombineMeasuredStates8, this.mLogoView.getMeasuredState());
        }
        addCustomViewsWithGravity(this.mTempViews, 8388613);
        int size4 = this.mTempViews.size();
        int paddingEnd2 = iMeasureChildCollapseMargins2 > 0 ? ((i40 - (((this.mSectionGap * 2) + iMeasureChildCollapseMargins2) / 2)) - getPaddingEnd()) - measuredWidth2 : (((i39 - iMeasureChildCollapseMargins3) - i7) - getPaddingEnd()) - getPaddingStart();
        int measuredWidth7 = iMeasureChildCollapseMargins3;
        int iCombineMeasuredStates9 = iCombineMeasuredStates8;
        int i43 = iMax17;
        int i44 = 0;
        while (i44 < size4) {
            View view3 = this.mTempViews.get(i44);
            LayoutParams layoutParams4 = (LayoutParams) view3.getLayoutParams();
            if (layoutParams4.mViewType != 0 || layoutParams4.mTypeSegmentButton || layoutParams4.mTypeTextButton || !shouldLayout(view3) || isDummyView(view3, layoutParams4)) {
                i12 = i44;
                i43 = i43;
            } else {
                int[] iArr8 = iArr7;
                i12 = i44;
                int i45 = i43;
                int iMeasureChildCollapseMargins4 = measureChildCollapseMargins(view3, i, measuredWidth7 + i7, paddingEnd2, i2, 0, iArr8);
                iArr7 = iArr8;
                if (iMeasureChildCollapseMargins2 == 0) {
                    measuredWidth7 += iMeasureChildCollapseMargins4;
                }
                int iMax18 = Math.max(i45, view3.getMeasuredHeight() + getVerticalMargins(view3));
                iCombineMeasuredStates9 = View.combineMeasuredStates(iCombineMeasuredStates9, view3.getMeasuredState());
                i43 = iMax18;
            }
            i44 = i12 + 1;
        }
        int i46 = i43;
        if (shouldLayout(this.mDummyView)) {
            int i47 = measuredWidth7;
            measureChildCollapseMargins(this.mDummyView, i, i47, i2, 0, iArr7);
            measuredWidth7 = this.mDummyView.getMeasuredWidth() + getHorizontalMargins(this.mDummyView) + i47;
        }
        if (shouldLayout(this.mTitleTextView)) {
            this.mTitleTextView.getLayoutParams().width = -1;
            i9 = 0;
            this.mTitleTextView.setTextSize(0, this.mTitleTextSize);
            i8 = i29;
            measureChildCollapseMargins(this.mTitleTextView, i, ((this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) ? this.mGapBetweenNavigationAndTitle : 0) + measuredWidth7 + i30, i2, i8, iArr7);
            int measuredWidth8 = this.mTitleTextView.getMeasuredWidth() + getHorizontalMargins(this.mTitleTextView);
            int measuredHeight3 = this.mTitleTextView.getMeasuredHeight() + getVerticalMargins(this.mTitleTextView);
            iCombineMeasuredStates9 = View.combineMeasuredStates(iCombineMeasuredStates9, this.mTitleTextView.getMeasuredState());
            iMax5 = measuredWidth8;
            measuredHeight = measuredHeight3;
        } else {
            i8 = i29;
            i9 = 0;
            iMax5 = 0;
            measuredHeight = 0;
        }
        if (shouldLayout(this.mSubtitleTextView)) {
            this.mSubtitleTextView.getLayoutParams().width = -1;
            i10 = i;
            i11 = i2;
            iMax5 = Math.max(iMax5, measureChildCollapseMargins(this.mSubtitleTextView, i10, i30 + measuredWidth7 + ((this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) ? this.mGapBetweenNavigationAndTitle : i9), i11, i8 + measuredHeight, iArr7));
            measuredHeight += this.mSubtitleTextView.getMeasuredHeight() + getVerticalMargins(this.mSubtitleTextView);
            iCombineMeasuredStates9 = View.combineMeasuredStates(iCombineMeasuredStates9, this.mSubtitleTextView.getMeasuredState());
        } else {
            i10 = i;
            i11 = i2;
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + measuredWidth7 + iMax5, getSuggestedMinimumWidth()), i10, iCombineMeasuredStates9 & i4), shouldCollapse() ? i9 : View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + Math.max(i46, measuredHeight), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates9 << 16));
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        COUIRtlSpacingHelper cOUIRtlSpacingHelper = this.mContentInsets;
        if (cOUIRtlSpacingHelper != null) {
            cOUIRtlSpacingHelper.setDirection(i == 1);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mEatingTouch = false;
        }
        if (!this.mEatingTouch) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.mEatingTouch = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.mEatingTouch = false;
        }
        return true;
    }

    public void performEditModeTransition(CharSequence charSequence, Runnable runnable) {
        cancelTransition();
        boolean zShouldLayout = shouldLayout(this.mTitleTextView);
        Runnable runnableCreateStructureSwitchOnceRunnable = createStructureSwitchOnceRunnable(runnable);
        prepareTitleExitOverlayForEditTransitionIfNeeded(zShouldLayout);
        EditModeTitleExitStarter editModeTitleExitStarterBuildEditModeTitleExitStarter = buildEditModeTitleExitStarter(zShouldLayout);
        editModeGroupTransition(runnableCreateStructureSwitchOnceRunnable, editModeTitleExitStarterBuildEditModeTitleExitStarter, buildRegisterTitleCrossFadePreDrawRunnable(zShouldLayout, charSequence, editModeTitleExitStarterBuildEditModeTitleExitStarter != null));
    }

    public void refresh() throws Resources.NotFoundException {
        int i;
        int i2;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, androidx.appcompat.R$styleable.ActionBar, R.attr.actionBarStyle, 0);
        setOverflowIcon(getResources().getDrawable(R.drawable.coui_toolbar_menu_icon_more, getContext().getTheme()));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(15);
        if (drawable != null) {
            setNavigationIcon(drawable);
        }
        COUIMaskRippleDrawable cOUIMaskRippleDrawable = this.mMaskRippleDrawable;
        if (cOUIMaskRippleDrawable != null) {
            cOUIMaskRippleDrawable.refresh(getContext());
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mNavButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.refreshRipple(getContext());
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.mTextButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate2 != null) {
            toolbarMaterialEffectDelegate2.refreshRipple(getContext());
        }
        if (this.mMenuView != null) {
            COUIActionMenuView cOUIActionMenuView = this.mMenuView;
            cOUIActionMenuView.refresh();
            COUIPopupListWindow cOUIPopupListWindow = cOUIActionMenuView.mOverflowPopup;
            if (cOUIPopupListWindow != null && cOUIPopupListWindow.isShowing()) {
                cOUIActionMenuView.mOverflowPopup.dismiss();
            }
            cOUIActionMenuView.mOverflowPopup = null;
        }
        if (this.mTitleTextView != null && this.mTitleTextAppearance != 0) {
            setTitleTextAppearance(getContext(), this.mTitleTextAppearance);
        }
        TextView textView = this.mTitleTextView;
        if (textView != null && (i2 = this.mTitleTextColor) != 0) {
            textView.setTextColor(i2);
        }
        TextView textView2 = this.mSubtitleTextView;
        if (textView2 != null && this.mSubtitleTextAppearance != 0) {
            textView2.setTextAppearance(getContext(), this.mSubtitleTextAppearance);
        }
        TextView textView3 = this.mSubtitleTextView;
        if (textView3 != null && (i = this.mSubtitleTextColor) != 0) {
            textView3.setTextColor(i);
        }
        if (this.mResId != 0) {
            getMenu().clear();
            inflateMenu(this.mResId);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setCollapsible(boolean z) {
        this.mCollapsible = z;
        requestLayout();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setContentInsetsAbsolute(int i, int i2) {
        this.mContentInsets.setAbsolute(i, i2);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setContentInsetsRelative(int i, int i2) {
        this.mContentInsets.setRelative(i, i2);
    }

    public void setCustomNonBlurFallbackColor(int i) {
        if (this.mCustomNonBlurFallbackColor == i) {
            return;
        }
        this.mCustomNonBlurFallbackColor = i;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mNavButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setCustomNonBlurFallbackColor(i);
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.mTextButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate2 != null) {
            toolbarMaterialEffectDelegate2.setCustomNonBlurFallbackColor(i);
        }
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            cOUIActionMenuView.setMenuItemNonBlurFallbackColor(i);
        }
    }

    @Deprecated
    public void setEnableAddExtraWidth(boolean z) {
    }

    @Deprecated
    public void setIfInBlurWindow(boolean z) {
        setIsDrawableMaterialEffect(true);
        setUseMaterialEffectAttr(z ? MaterialEffectState.FORCE_ENABLE : MaterialEffectState.FORCE_DISABLE);
    }

    public void setIsDrawableMaterialEffect(boolean z) {
        if (this.mIsDrawableMaterialEffect == z) {
            return;
        }
        this.mIsDrawableMaterialEffect = z;
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            cOUIActionMenuView.setMenuItemIsDrawableMaterialEffect(z);
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mNavButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setIsDrawableMaterialEffect(z);
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.mTextButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate2 != null) {
            toolbarMaterialEffectDelegate2.setIsDrawableMaterialEffect(z);
        }
    }

    @Deprecated
    public void setIsFixTitleFontSize(boolean z) {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            cOUIActionMenuView.setIsFixTitleFontSize(z);
        } else {
            Log.e(TAG, "setIsFixTitleFontSize when mMenuView is null");
        }
    }

    public void setIsInsideSideNavigationBar(boolean z) {
        if (this.mIsInsideSideNavigationBar != z) {
            this.mIsInsideSideNavigationBar = z;
            requestLayout();
        }
    }

    public void setIsTitleCenterStyle(boolean z) {
        ensureMenuView();
        this.mIsTitleCenterStyle = z;
        LayoutParams layoutParams = (LayoutParams) this.mMenuView.getLayoutParams();
        boolean z2 = this.mIsTitleCenterStyle;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
        }
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextAlignment(z2 ? 4 : 5);
        }
        this.mMenuView.setLayoutParams(layoutParams);
        requestLayout();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            ensureLogoView();
            if (this.mLogoView.getParent() == null) {
                addSystemView(this.mLogoView);
                updateChildVisibilityForExpandedActionView(this.mLogoView);
            }
        } else {
            ImageView imageView = this.mLogoView;
            if (imageView != null && imageView.getParent() != null) {
                removeView(this.mLogoView);
            }
        }
        ImageView imageView2 = this.mLogoView;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ensureLogoView();
        }
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setMaterialEffectType(int i) {
        this.mMaterialType = i;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mNavButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setMaterialEffectType(i);
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.mTextButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate2 != null) {
            toolbarMaterialEffectDelegate2.setMaterialEffectType(i);
        }
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            cOUIActionMenuView.setMenuItemMaterialEffectType(i);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setMenuCallbacks(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.mActionMenuPresenterCallback = callback;
        this.mMenuBuilderCallback = callback2;
    }

    public void setMenuItemBlurParams(COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams) {
        if (this.mMenuView == null || !ToolbarMaterialHelper.isMaterialEffectOsSupported()) {
            return;
        }
        this.mMenuView.setMenuItemBlurParams(baseBlurEffectParams);
    }

    public void setMenuViewColor(int i) {
        Drawable overflowIcon;
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView == null || (overflowIcon = cOUIActionMenuView.getOverflowIcon()) == null) {
            return;
        }
        overflowIcon.setTint(i);
        this.mMenuView.setOverflowIcon(overflowIcon);
    }

    public void setMinTitleTextSize(float f) {
        float f2 = this.mTextMaxSize;
        if (f > f2) {
            f = f2;
        }
        this.mTextMinSize = f;
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.mMinHeight = i;
        super.setMinimumHeight(i);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ensureNavButtonView();
        }
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            ensureNavButtonView();
            if (this.mNavButtonView.getParent() == null) {
                addSystemView(this.mNavButtonView);
                updateChildVisibilityForExpandedActionView(this.mNavButtonView);
            }
        } else {
            ImageButton imageButton = this.mNavButtonView;
            if (imageButton != null && imageButton.getParent() != null) {
                removeView(this.mNavButtonView);
            }
        }
        ImageButton imageButton2 = this.mNavButtonView;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        ensureNavButtonView();
        this.mNavButtonView.setOnClickListener(onClickListener);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setOnMenuItemClickListener(Toolbar.OnMenuItemClickListener onMenuItemClickListener) {
        this.mOnMenuItemClickListener = onMenuItemClickListener;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setOverflowIcon(Drawable drawable) {
        ensureMenu();
        this.mMenuView.setOverflowIcon(drawable);
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public void setPopupMenuRuleEnabled(boolean z) {
        this.mPopupRuleEnable = z;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public /* bridge */ /* synthetic */ void setPopupMenuVerticalRuleEnabled(boolean z) {
        super.setPopupMenuVerticalRuleEnabled(z);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setPopupTheme(int i) {
        if (this.mPopupTheme != i) {
            this.mPopupTheme = i;
            if (i == 0) {
                this.mPopupContext = getContext();
            } else {
                this.mPopupContext = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPopupWindowOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        if (this.mMenuView != null) {
            this.mMenuView.setPopupWindowOnDismissListener(onDismissListener);
        }
    }

    public void setRedDot(int i, int i2) {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView == null) {
            Log.e(TAG, "The COUIActionMenuView is null");
        } else {
            cOUIActionMenuView.setRedDot(i, i2);
        }
    }

    public void setSearchFullWidthFlag(boolean z) {
        this.mSearchFullWidthFlag = z;
    }

    public void setSearchView(View view) {
        setSearchView(view, view != null ? view.getLayoutParams() == null ? new LayoutParams(new LayoutParams(-1, this.mToolbarHeight)) : new LayoutParams(view.getLayoutParams()) : null);
    }

    public void setSectionGapMediumLarge(int i) {
        if (this.mSectionGapMediumLarge != i) {
            this.mSectionGapMediumLarge = i;
            requestLayout();
        }
    }

    public void setSegmentButtons(View view) {
        View view2 = this.mSegmentButton;
        if (view2 != null) {
            removeView(view2);
        }
        if (view != null) {
            setSegmentButtons(view, view.getLayoutParams() == null ? new LayoutParams(new LayoutParams(-2, this.mSegmentButtonHeight)) : new LayoutParams(view.getLayoutParams()));
        } else {
            this.mSegmentButton = null;
        }
    }

    @Deprecated
    public void setSubMenuList(ArrayList<PopupListItem> arrayList, int i, COUISubMenuClickListener cOUISubMenuClickListener) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.mSubtitleTextView;
        if (!zIsEmpty) {
            if (textView == null) {
                Context context = getContext();
                this.mSubtitleTextView = new TextView(context);
                LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
                layoutParamsGenerateDefaultLayoutParams.mTypeTitle = true;
                this.mSubtitleTextView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
                this.mSubtitleTextView.setSingleLine();
                this.mSubtitleTextView.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.mSubtitleTextAppearance;
                if (i != 0) {
                    this.mSubtitleTextView.setTextAppearance(context, i);
                }
                int i2 = this.mSubtitleTextColor;
                if (i2 != 0) {
                    this.mSubtitleTextView.setTextColor(i2);
                }
            }
            if (this.mSubtitleTextView.getParent() == null) {
                addSystemView(this.mSubtitleTextView);
                updateChildVisibilityForExpandedActionView(this.mSubtitleTextView);
            }
        } else if (textView != null && textView.getParent() != null) {
            removeView(this.mSubtitleTextView);
        }
        TextView textView2 = this.mSubtitleTextView;
        if (textView2 != null) {
            textView2.setTextAlignment(5);
            this.mSubtitleTextView.setText(charSequence);
        }
        this.mSubtitleText = charSequence;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitleTextAppearance(Context context, int i) {
        this.mSubtitleTextAppearance = i;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitleTextColor(int i) {
        this.mSubtitleTextColor = i;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) throws Resources.NotFoundException {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.mTitleTextView;
            if (textView != null && textView.getParent() != null) {
                removeView(this.mTitleTextView);
            }
        } else {
            ensureTitleTextView();
            if (this.mTitleTextView.getParent() == null) {
                addSystemView(this.mTitleTextView);
                updateChildVisibilityForExpandedActionView(this.mTitleTextView);
            }
        }
        TextView textView2 = this.mTitleTextView;
        if (textView2 != null) {
            textView2.setText(charSequence);
            this.mTitleTextSize = this.mTitleTextView.getTextSize();
        }
        this.mTitleText = charSequence;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleMarginStart(int i) {
        this.mTitleMarginStart = i;
        requestLayout();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleTextAppearance(Context context, int i) throws Resources.NotFoundException {
        this.mTitleTextAppearance = i;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i);
            if (this.mTitleType == 1) {
                this.mTitleTextView.setTextSize(0, COUIChangeTextUtil.getSuitableFontSize(this.mTitleTextView.getTextSize(), getContext().getResources().getConfiguration().fontScale, 2));
            }
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{android.R.attr.minHeight});
            if (typedArrayObtainStyledAttributes != null) {
                this.mTitleTextView.setMinHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
                typedArrayObtainStyledAttributes.recycle();
            }
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{android.R.attr.lineSpacingMultiplier});
            if (typedArrayObtainStyledAttributes2 != null) {
                float f = typedArrayObtainStyledAttributes2.getFloat(0, 1.4f);
                TextView textView2 = this.mTitleTextView;
                textView2.setLineSpacing(textView2.getLineSpacingExtra(), f);
                typedArrayObtainStyledAttributes2.recycle();
            }
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{android.R.attr.textAlignment});
            if (typedArrayObtainStyledAttributes3 != null) {
                int integer = typedArrayObtainStyledAttributes3.getInteger(0, 5);
                if (integer >= 0) {
                    this.mTitleTextView.setTextAlignment(integer);
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{android.R.attr.maxLines});
            if (typedArrayObtainStyledAttributes4 != null) {
                int integer2 = typedArrayObtainStyledAttributes4.getInteger(0, 1);
                if (integer2 >= 1) {
                    this.mTitleTextView.setSingleLine(false);
                    this.mTitleTextView.setMaxLines(integer2);
                }
                typedArrayObtainStyledAttributes4.recycle();
            }
            this.mTextMaxSize = this.mTitleTextView.getTextSize();
            this.mTitleTextSize = this.mTitleTextView.getTextSize();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleTextColor(int i) {
        this.mTitleTextColor = i;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public void setTitleTextSize(float f) {
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextSize(f);
            this.mTitleTextSize = TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
        }
    }

    public void setTitleTextViewTypeface(Typeface typeface) throws Resources.NotFoundException {
        ensureTitleTextView();
        this.mTitleTextView.setTypeface(typeface);
    }

    public void setUseMaterialEffectAttr(MaterialEffectState materialEffectState) {
        int value = materialEffectState.getValue();
        if (this.mUseMaterialEffectAttr == value) {
            return;
        }
        this.mUseMaterialEffectAttr = value;
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            cOUIActionMenuView.setMenuItemUseMaterialEffectAttr(value);
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mNavButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setUseMaterialEffectAttr(value);
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.mTextButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate2 != null) {
            toolbarMaterialEffectDelegate2.setUseMaterialEffectAttr(value);
        }
    }

    public void setUseResponsivePadding(boolean z) {
        this.mUseResponsivePadding = z;
        requestLayout();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public boolean showOverflowMenu() {
        return (this.mMenuView == null || this.mMenuView.getWindowToken() == null) ? super.showOverflowMenu() : this.mMenuView.showOverflowMenu();
    }

    public void tintNavigationIconDrawable(int i) {
        Drawable drawable;
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton == null || (drawable = imageButton.getDrawable()) == null) {
            return;
        }
        drawable.setTint(i);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class LayoutParams extends Toolbar.LayoutParams {
        static final int CUSTOM = 0;
        static final int EXPANDED = 2;
        static final int SYSTEM = 1;
        boolean mTypeSearch;
        boolean mTypeSegmentButton;
        boolean mTypeTextButton;
        boolean mTypeTitle;
        int mViewType;

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
            this.gravity = 8388627;
        }

        public void copyMarginsFromCompat(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
        }

        public LayoutParams(int i, int i2, int i3) {
            super(i, i2);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
            this.gravity = i3;
        }

        public LayoutParams(int i) {
            this(-2, -1, i);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((Toolbar.LayoutParams) layoutParams);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
            this.mViewType = layoutParams.mViewType;
        }

        public LayoutParams(ActionBar.LayoutParams layoutParams) {
            super(layoutParams);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
            copyMarginsFromCompat(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
        }
    }

    public void setSearchView(View view, LayoutParams layoutParams) {
        if (view == null) {
            this.mHasSearchViewFlag = false;
            return;
        }
        this.mHasSearchViewFlag = true;
        LayoutParams layoutParams2 = new LayoutParams(layoutParams);
        layoutParams2.mTypeSearch = true;
        layoutParams2.mViewType = 0;
        addView(view, 0, layoutParams2);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    private void setSegmentButtons(View view, LayoutParams layoutParams) {
        this.mSegmentButton = view;
        LayoutParams layoutParams2 = new LayoutParams(layoutParams);
        layoutParams2.mViewType = 0;
        layoutParams2.mTypeSegmentButton = true;
        layoutParams2.gravity = 1;
        addView(view, 0, layoutParams2);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setLogo(int i) {
        setLogo(AppCompatResources.getDrawable(getContext(), i));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(int i) {
        setNavigationIcon(AppCompatResources.getDrawable(getContext(), i));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(int i) throws Resources.NotFoundException {
        setTitle(getContext().getText(i));
    }

    public void setTextButton(View view) {
        LayoutParams layoutParams;
        View view2 = this.mTextButton;
        if (view2 != null) {
            removeView(view2);
            ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mTextButtonEffectDelegate;
            if (toolbarMaterialEffectDelegate != null) {
                toolbarMaterialEffectDelegate.detach();
                this.mTextButtonEffectDelegate = null;
            }
        }
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
            if (view.getLayoutParams() == null) {
                layoutParams = new LayoutParams(new LayoutParams(-2, -2));
            } else {
                layoutParams = new LayoutParams(view.getLayoutParams());
            }
            setTextButton(view, layoutParams);
            return;
        }
        this.mTextButton = null;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.mTextButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate2 != null) {
            toolbarMaterialEffectDelegate2.detach();
            this.mTextButtonEffectDelegate = null;
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    private int measureChildCollapseMargins(View view, int i, int i2, int i3, int i4, int[] iArr) {
        return measureChildCollapseMargins(view, i, i2, Integer.MAX_VALUE, i3, i4, iArr);
    }

    public COUIToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public COUIToolbar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.Widget_COUI_Toolbar);
    }

    public COUIToolbar(Context context) {
        this(context, null);
    }
}
