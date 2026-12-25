package com.coui.appcompat.toolbar;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.ArrayMap;
import androidx.core.view.ViewCompat;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialBlurEffect;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.COUISubMenuClickListener;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.reddot.COUIHintRedDotHelper;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.UIUtil;
import com.support.reddot.R$styleable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class COUIActionMenuView extends ActionMenuView {
    private static final String EMPTY_TITLE = "";
    private static final int HUNDRED = 100;
    private static final int MAX_TEXT_MENU_ITEM_LINE = 2;
    private static final String OVER_FLOW_MENU_CLASS = "androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton";
    private static final String TAG = "COUIActionMenuView";
    private static final int TEN = 10;
    private AnimLevel mBlurMinAnimLevel;
    private int mEdgeIconItemMargin;
    private int mEdgeTextItemMargin;
    private boolean mEnableAddExtraWidth;
    private COUIHintRedDotHelper mHintRedDotHelper;
    private int mIconItemHorOffset;
    private boolean mIsFixTitleFontSize;
    private boolean mIsSameSide;
    private int mItemSpacing;
    private ArrayMap mItemSpecialColorMap;
    private int mItemVerOffset;
    private COUIMaskRippleDrawable mMaskRippleDrawable;
    private boolean mMaterialEffectOsSupported;
    private int mMaterialType;
    private MenuBuilder mMenu;
    private int mMenuIconBgRadius;
    private int mMenuIconTopPadding;
    private MenuItemImpl mMenuItem;
    private int mMenuViewPadding;
    private int mNonActionRedDotCount;
    private int mNonActionRedDotSum;
    private PopupWindow.OnDismissListener mOnDismissListener;
    private AdapterView.OnItemClickListener mOnSubMenuItemClickListener;
    private final OpenOverflowRunnable mOpenOverflowRunnable;
    private String mOverFlowButtonDescription;
    private int mOverFlowHorPadding;
    private View mOverFlowMenuButton;
    private int mOverFlowMinWidth;
    private ToolbarMaterialEffectDelegate mOverflowEffectDelegate;
    private ArrayList<PopupListItem> mOverflowItems;
    private OverflowMenuListener mOverflowMenuListener;
    public COUIPopupListWindow mOverflowPopup;
    private COUIMaterialBlurEffect.BaseBlurEffectParams mPendingItemBlurParams;
    private boolean mPendingItemIsDrawableMaterialEffect;
    private int mPendingItemNonBlurFallbackColor;
    private List<Class<?>> mPresenterClasses;
    private String mRedDotDescription;
    private int mRedDotHorizontalOffset;
    private HashMap<Integer, Integer> mRedDotMap;
    private int mRedDotVerticalOffset;
    private int mRedDotWithBigNumberHorizontalOffset;
    private int mRedDotWithNumberDescriptionId;
    private int mRedDotWithNumberHorizontalOffset;
    private int mRedDotWithNumberVerticalOffset;
    private int mRedDotWithSmallNumberHorizontalOffset;
    private ArrayMap mSubItemSpecialColorMap;
    private ArrayList<PopupListItem> mSubMenuList;
    private int mSubPosition;
    private int mTextExtarPadding;
    private int mTextMenuItemHorizontalPadding;
    private int mTextMenuItemMaxWidth;
    private int mToolbarTitleMinWidth;
    private boolean mUseBackgroundBlur;
    private int mUseMaterialEffectAttr;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class OpenOverflowRunnable implements Runnable {
        private OpenOverflowRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            COUIPopupListWindow cOUIPopupListWindow;
            if (COUIActionMenuView.this.mMenu != null) {
                COUIActionMenuView.this.mMenu.changeMenuMode();
            }
            if (COUIActionMenuView.this.getWindowToken() == null || (cOUIPopupListWindow = COUIActionMenuView.this.mOverflowPopup) == null || cOUIPopupListWindow.isShowing()) {
                return;
            }
            COUIActionMenuView cOUIActionMenuView = COUIActionMenuView.this;
            cOUIActionMenuView.mOverflowPopup.show(cOUIActionMenuView.mOverFlowMenuButton, false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OverflowMenuListener {
        void onOverflowMenuPreShow(COUIPopupListWindow cOUIPopupListWindow);
    }

    public COUIActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOpenOverflowRunnable = new OpenOverflowRunnable();
        this.mMenu = null;
        this.mPresenterClasses = new ArrayList();
        this.mIsSameSide = true;
        this.mMenuViewPadding = 0;
        this.mSubMenuList = null;
        this.mSubPosition = -1;
        this.mEnableAddExtraWidth = true;
        this.mOverflowMenuListener = null;
        this.mUseBackgroundBlur = false;
        this.mBlurMinAnimLevel = AnimLevel.MID_END;
        this.mUseMaterialEffectAttr = COUIToolbar.MaterialEffectState.FOLLOW_SYSTEM.getValue();
        this.mMaterialEffectOsSupported = false;
        this.mPendingItemNonBlurFallbackColor = 0;
        this.mPendingItemIsDrawableMaterialEffect = false;
        this.mMaterialType = 0;
        this.mOverFlowMinWidth = getResources().getDimensionPixelSize(R.dimen.coui_action_menu_item_min_width);
        this.mOverFlowHorPadding = getResources().getDimensionPixelSize(R.dimen.overflow_button_padding_horizontal);
        this.mEdgeIconItemMargin = getResources().getDimensionPixelSize(R.dimen.toolbar_edge_icon_menu_item_margin);
        this.mIconItemHorOffset = getResources().getDimensionPixelSize(R.dimen.toolbar_icon_item_horizontal_offset);
        this.mItemVerOffset = getResources().getDimensionPixelSize(R.dimen.toolbar_item_vertical_offset);
        this.mItemSpacing = getResources().getDimensionPixelSize(R.dimen.coui_actionbar_menuitemview_item_spacing);
        this.mRedDotMap = new HashMap<>();
        this.mRedDotHorizontalOffset = getResources().getDimensionPixelSize(R.dimen.coui_toolbar_menu_red_dot_horizontal_offset);
        this.mRedDotVerticalOffset = getResources().getDimensionPixelSize(R.dimen.coui_toolbar_menu_red_dot_vertical_offset);
        this.mRedDotWithNumberVerticalOffset = getResources().getDimensionPixelSize(R.dimen.coui_toolbar_menu_red_dot_with_number_vertical_offset);
        this.mRedDotWithNumberHorizontalOffset = getResources().getDimensionPixelSize(R.dimen.coui_toolbar_menu_red_dot_with_number_horizontal_offset);
        this.mRedDotWithSmallNumberHorizontalOffset = getResources().getDimensionPixelSize(R.dimen.coui_toolbar_menu_red_dot_with_small_number_horizontal_offset);
        this.mRedDotWithBigNumberHorizontalOffset = getResources().getDimensionPixelSize(R.dimen.coui_toolbar_menu_red_dot_with_big_number_horizontal_offset);
        this.mMenuIconTopPadding = getResources().getDimensionPixelSize(R.dimen.coui_toolbar_menu_icon_top_padding);
        this.mHintRedDotHelper = new COUIHintRedDotHelper(0, R.style.Widget_COUI_COUIHintRedDot_Small, getContext(), null, R$styleable.COUIHintRedDot);
        this.mOverFlowButtonDescription = getResources().getString(R.string.abc_action_menu_overflow_description);
        this.mRedDotDescription = getResources().getString(R.string.red_dot_description);
        this.mRedDotWithNumberDescriptionId = R.plurals.red_dot_with_number_description;
        this.mMenuIconBgRadius = getResources().getDimensionPixelSize(R.dimen.coui_toolbar_menu_bg_radius);
        this.mTextMenuItemMaxWidth = context.getResources().getDimensionPixelSize(R.dimen.coui_action_bar_text_menu_item_max_width);
        this.mToolbarTitleMinWidth = context.getResources().getDimensionPixelSize(R.dimen.coui_toolbar_title_min_width);
        this.mTextMenuItemHorizontalPadding = context.getResources().getDimensionPixelSize(R.dimen.coui_toolbar_text_menu_bg_padding_horizontal);
        this.mMaterialEffectOsSupported = ToolbarMaterialHelper.isMaterialEffectOsSupported();
    }

    private void configOverflowIconBackground() {
        COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(getContext());
        this.mMaskRippleDrawable = cOUIMaskRippleDrawable;
        cOUIMaskRippleDrawable.setCircleRippleMask(COUIMaskRippleDrawable.getMaskRippleRadiusByType(0, getContext()));
        this.mOverFlowMenuButton.setBackground(this.mMaskRippleDrawable);
        this.mOverFlowMenuButton.setForceDarkAllowed(false);
    }

    private void drawRedDot(View view, int i, Canvas canvas) {
        int i2;
        int i3;
        float x;
        float f;
        float y;
        float f2;
        float x2;
        int bgWidth = 0;
        int i4 = i != -1 ? i != 0 ? 2 : 1 : 0;
        if (view != null) {
            COUIHintRedDotHelper cOUIHintRedDotHelper = this.mHintRedDotHelper;
            cOUIHintRedDotHelper.getClass();
            if (i4 == 1) {
                bgWidth = cOUIHintRedDotHelper.mDotDiameter;
            } else if (i4 == 2) {
                bgWidth = cOUIHintRedDotHelper.getBgWidth(i);
            }
            int viewHeight = this.mHintRedDotHelper.getViewHeight(i4);
            if (i4 == 1) {
                i2 = this.mRedDotHorizontalOffset;
                i3 = this.mRedDotVerticalOffset;
            } else if (i < 10) {
                i2 = this.mRedDotWithSmallNumberHorizontalOffset;
                i3 = this.mRedDotWithNumberVerticalOffset;
            } else if (i < 100) {
                i2 = this.mRedDotWithNumberHorizontalOffset;
                i3 = this.mRedDotWithNumberVerticalOffset;
            } else {
                i2 = this.mRedDotWithBigNumberHorizontalOffset;
                i3 = this.mRedDotWithNumberVerticalOffset;
            }
            RectF rectF = new RectF();
            if ((view instanceof ActionMenuItemView) && ((ActionMenuItemView) view).getItemData().getIcon() == null) {
                if (isLayoutRTL()) {
                    x2 = (view.getX() + i2) - this.mMenuViewPadding;
                    f = x2 - bgWidth;
                } else {
                    float x3 = this.mMenuViewPadding + ((view.getX() + view.getWidth()) - i2);
                    x2 = x3 + bgWidth;
                    f = x3;
                }
                y = (this.mMenuIconTopPadding - i3) + this.mItemVerOffset;
                f2 = viewHeight + y;
            } else {
                if (isLayoutRTL()) {
                    float x4 = (view.getX() + ((view.getWidth() - this.mMenuIconBgRadius) / 2)) - i2;
                    x = bgWidth + x4;
                    f = x4;
                } else {
                    x = ((view.getX() + view.getWidth()) - ((view.getWidth() - this.mMenuIconBgRadius) / 2)) + i2;
                    f = x - bgWidth;
                }
                y = (view.getY() + ((view.getHeight() - this.mMenuIconBgRadius) / 2)) - i3;
                f2 = y + viewHeight;
                x2 = x;
            }
            rectF.left = f;
            rectF.top = y;
            rectF.right = x2;
            rectF.bottom = f2;
            canvas.save();
            canvas.scale(view.getScaleX(), view.getScaleY(), (view.getWidth() / 2.0f) + view.getLeft(), (view.getHeight() / 2.0f) + view.getTop());
            this.mHintRedDotHelper.drawRedPoint(canvas, i4, Integer.valueOf(i), rectF);
            canvas.restore();
        }
    }

    private void ensureOverflowMenu() {
        if (this.mOverflowPopup == null) {
            Context context = getContext();
            boolean z = false;
            if (context != null) {
                TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(com.support.appcompat.R$styleable.COUITheme);
                z = typedArrayObtainStyledAttributes.getBoolean(4, false);
                typedArrayObtainStyledAttributes.recycle();
            }
            if (!z) {
                Configuration configuration = getContext().getResources().getConfiguration();
                configuration.densityDpi = getContext().getResources().getDisplayMetrics().densityDpi;
                context = new ContextThemeWrapper(getContext().createConfigurationContext(configuration), R.style.Theme_COUI);
            }
            COUIPopupListWindow cOUIPopupListWindow = new COUIPopupListWindow(context);
            this.mOverflowPopup = cOUIPopupListWindow;
            cOUIPopupListWindow.setUseBackgroundBlur(this.mUseBackgroundBlur, this.mBlurMinAnimLevel);
            this.mOverflowPopup.setInputMethodMode(2);
            this.mOverflowPopup.setOnDismissListener(this.mOnDismissListener);
            this.mOverflowItems = new ArrayList<>();
        }
    }

    private boolean isLayoutRTL() {
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        return getLayoutDirection() == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int measureChild(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.toolbar.COUIActionMenuView.measureChild(int, int):int");
    }

    private int measureChildCollapseMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + i5 + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + i5;
    }

    private void resetItemMargin() {
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if (getChildAt(i4).getVisibility() != 8) {
                i3++;
                if (i3 == 1) {
                    i = i4;
                    i2 = i;
                } else {
                    i2 = i4;
                }
            }
        }
        if (i != -1 && !this.mIsSameSide && i3 > 1) {
            View childAt = getChildAt(i);
            if (childAt instanceof ActionMenuItemView) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                if (((ActionMenuItemView) childAt).getItemData().getIcon() == null) {
                    boolean zIsLayoutRTL = isLayoutRTL();
                    int i5 = this.mEdgeTextItemMargin;
                    if (zIsLayoutRTL) {
                        marginLayoutParams.rightMargin = i5;
                    } else {
                        marginLayoutParams.leftMargin = i5;
                    }
                } else {
                    boolean zIsLayoutRTL2 = isLayoutRTL();
                    int i6 = this.mEdgeIconItemMargin;
                    if (zIsLayoutRTL2) {
                        marginLayoutParams.rightMargin = i6;
                    } else {
                        marginLayoutParams.leftMargin = i6;
                    }
                }
            }
        }
        if (i2 != -1) {
            View childAt2 = getChildAt(i2);
            if (childAt2 instanceof ActionMenuItemView) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) childAt2.getLayoutParams();
                if (((ActionMenuItemView) childAt2).getItemData().getIcon() == null) {
                    boolean zIsLayoutRTL3 = isLayoutRTL();
                    int i7 = this.mEdgeTextItemMargin;
                    if (zIsLayoutRTL3) {
                        marginLayoutParams2.leftMargin = i7;
                        return;
                    } else {
                        marginLayoutParams2.rightMargin = i7;
                        return;
                    }
                }
                boolean zIsLayoutRTL4 = isLayoutRTL();
                int i8 = this.mEdgeIconItemMargin;
                if (zIsLayoutRTL4) {
                    marginLayoutParams2.leftMargin = i8;
                } else {
                    marginLayoutParams2.rightMargin = i8;
                }
            }
        }
    }

    private String setRedDotDescription(int i) {
        return i != -1 ? i != 0 ? getResources().getQuantityString(this.mRedDotWithNumberDescriptionId, i, Integer.valueOf(i)) : this.mRedDotDescription : "";
    }

    private boolean shouldUseStrictTextMeasure() {
        if (getChildCount() != 2 || this.mIsSameSide) {
            return false;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (!(childAt instanceof COUIActionMenuItemView) || !((COUIActionMenuItemView) childAt).isTextMenuItem()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryBuildOverflowMenu() {
        ArrayList<PopupListItem> arrayList;
        Integer num;
        ensureOverflowMenu();
        this.mOverflowItems.clear();
        if (this.mMenu != null) {
            PopupListItem.Builder builder = new PopupListItem.Builder();
            for (int i = 0; i < this.mMenu.getNonActionItems().size(); i++) {
                MenuItemImpl menuItemImpl = this.mMenu.getNonActionItems().get(i);
                this.mMenuItem = menuItemImpl;
                if (menuItemImpl.hasSubMenu()) {
                    arrayList = new ArrayList<>();
                    SubMenu subMenu = this.mMenuItem.getSubMenu();
                    for (int i2 = 0; i2 < subMenu.size(); i2++) {
                        MenuItem item = subMenu.getItem(i2);
                        builder.reset();
                        builder.setId(item.getItemId()).setIcon(item.getIcon()).setTitle(item.getTitle() != null ? item.getTitle().toString() : "").setGroupId(item.getGroupId()).setIsEnable(item.isEnabled());
                        arrayList.add(builder.build());
                    }
                } else {
                    arrayList = null;
                }
                int i3 = -1;
                int iIntValue = (!this.mRedDotMap.containsKey(Integer.valueOf(this.mMenuItem.getItemId())) || (num = this.mRedDotMap.get(Integer.valueOf(this.mMenuItem.getItemId()))) == null) ? -1 : num.intValue();
                builder.reset();
                PopupListItem.Builder redDotAmount = builder.setId(this.mMenuItem.getItemId()).setIcon(this.mMenuItem.getIcon()).setTitle(this.mMenuItem.getTitle() != null ? this.mMenuItem.getTitle().toString() : "").setIsChecked(this.mMenuItem.isChecked()).setGroupId(this.mMenuItem.getGroupId()).setRedDotAmount(iIntValue);
                if (iIntValue != -1) {
                    i3 = 0;
                }
                redDotAmount.setHintType(i3).setSubMenuItemList(arrayList).setIsEnable(this.mMenuItem.isEnabled());
                this.mOverflowItems.add(builder.build());
            }
            this.mOverflowPopup.setItemList(this.mOverflowItems);
            this.mOverflowPopup.setIsFixedFontSize(this.mIsFixTitleFontSize);
            this.mOverflowPopup.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.coui.appcompat.toolbar.COUIActionMenuView.2
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i4, long j) {
                    if (i4 >= COUIActionMenuView.this.mMenu.getNonActionItems().size()) {
                        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i4, "IndexOutOfBoundsException! position = ", " non action items size = ");
                        sbM.append(COUIActionMenuView.this.mMenu.getNonActionItems().size());
                        sbM.append("popup menu size = ");
                        sbM.append(COUIActionMenuView.this.mOverflowPopup.getItemList().size());
                        COUILog.e(COUIActionMenuView.TAG, sbM.toString());
                        return;
                    }
                    ArrayList<PopupListItem> subMenuItemList = ((PopupListItem) COUIActionMenuView.this.mOverflowItems.get(i4)).getSubMenuItemList();
                    COUIActionMenuView cOUIActionMenuView = COUIActionMenuView.this;
                    if (subMenuItemList != null) {
                        cOUIActionMenuView.mMenu.performItemAction(COUIActionMenuView.this.mMenu.getNonActionItems().get(i4), 4);
                        return;
                    }
                    MenuItemImpl menuItemImpl2 = cOUIActionMenuView.mMenu.getNonActionItems().get(i4);
                    boolean z = ((PopupListItem) COUIActionMenuView.this.mOverflowItems.get(i4)).mIsEnable;
                    boolean z2 = menuItemImpl2.getIntent() != null;
                    COUIActionMenuView.this.mMenu.performItemAction(menuItemImpl2, 0);
                    if (z) {
                        if (z2) {
                            COUIActionMenuView.this.mOverflowPopup.setDismissWithWindowAnimation(true);
                        }
                        COUIActionMenuView.this.mOverflowPopup.dismiss();
                    }
                }
            });
            this.mOverflowPopup.setSubMenuClickListener(this.mOnSubMenuItemClickListener);
            OverflowMenuListener overflowMenuListener = this.mOverflowMenuListener;
            if (overflowMenuListener != null) {
                overflowMenuListener.onOverflowMenuPreShow(this.mOverflowPopup);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        view.setHapticFeedbackEnabled(false);
        view.setTooltipText("");
        if (((ActionMenuView.LayoutParams) layoutParams).isOverflowButton) {
            this.mOverFlowMenuButton = view;
            if (this.mMaterialEffectOsSupported) {
                ToolbarMaterialHelper.applyIconButtonSize(view);
                this.mOverflowEffectDelegate = ToolbarMaterialEffectDelegate.forMenuOverflowButton(this.mOverFlowMenuButton);
            } else {
                configOverflowIconBackground();
                layoutParams.height = -1;
                this.mOverFlowMenuButton.setMinimumWidth(this.mOverFlowMinWidth);
                View view2 = this.mOverFlowMenuButton;
                view2.setPadding(this.mOverFlowHorPadding, view2.getPaddingTop(), this.mOverFlowHorPadding, this.mOverFlowMenuButton.getPaddingBottom());
                this.mOverFlowMenuButton.setOnTouchListener(null);
            }
            this.mOverFlowMenuButton.setLongClickable(false);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.toolbar.COUIActionMenuView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    COUIActionMenuView.this.tryBuildOverflowMenu();
                    COUIActionMenuView cOUIActionMenuView = COUIActionMenuView.this;
                    cOUIActionMenuView.post(cOUIActionMenuView.mOpenOverflowRunnable);
                }
            });
            if (this.mOverflowEffectDelegate != null) {
                if (this.mUseMaterialEffectAttr != COUIToolbar.MaterialEffectState.FOLLOW_SYSTEM.getValue()) {
                    this.mOverflowEffectDelegate.setUseMaterialEffectAttr(this.mUseMaterialEffectAttr);
                }
                if (this.mPendingItemIsDrawableMaterialEffect) {
                    this.mOverflowEffectDelegate.setIsDrawableMaterialEffect(true);
                }
                COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams = this.mPendingItemBlurParams;
                if (baseBlurEffectParams != null) {
                    this.mOverflowEffectDelegate.setCustomBlurParams(baseBlurEffectParams);
                }
                int i2 = this.mPendingItemNonBlurFallbackColor;
                if (i2 != 0) {
                    this.mOverflowEffectDelegate.setCustomNonBlurFallbackColor(i2);
                }
                this.mOverflowEffectDelegate.setMaterialEffectType(this.mMaterialType);
            }
        }
        if (view instanceof COUIActionMenuItemView) {
            if (this.mUseMaterialEffectAttr != COUIToolbar.MaterialEffectState.FOLLOW_SYSTEM.getValue()) {
                ((COUIActionMenuItemView) view).setItemUseMaterialEffectAttr(this.mUseMaterialEffectAttr);
            }
            if (this.mPendingItemIsDrawableMaterialEffect) {
                ((COUIActionMenuItemView) view).setItemIsDrawableMaterialEffect(true);
            }
            COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams2 = this.mPendingItemBlurParams;
            if (baseBlurEffectParams2 != null) {
                ((COUIActionMenuItemView) view).setItemBlurParams(baseBlurEffectParams2);
            }
            int i3 = this.mPendingItemNonBlurFallbackColor;
            if (i3 != 0) {
                ((COUIActionMenuItemView) view).setItemNonBlurFallbackColor(i3);
            }
            ((COUIActionMenuItemView) view).setItemMaterialEffectType(this.mMaterialType);
        }
        super.addView(view, i, layoutParams);
        if (this.mMaterialEffectOsSupported) {
            return;
        }
        configMenuItemViewAlignment();
    }

    public void clearRedDotInfo() {
        this.mNonActionRedDotSum = 0;
        this.mNonActionRedDotCount = 0;
        this.mRedDotMap.clear();
        postInvalidate();
    }

    public void configMenuItemViewAlignment() {
        if (getParent() instanceof COUIToolbar) {
            this.mIsSameSide = !((COUIToolbar) getParent()).getIsTitleCenterStyle();
        } else {
            this.mIsSameSide = true;
        }
        if (!this.mIsSameSide) {
            View view = null;
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = getChildAt(childCount);
                if (childAt instanceof ActionMenuItemView) {
                    if (view != null) {
                        childAt.setTextAlignment(5);
                        view.setTextAlignment(6);
                    } else {
                        childAt.setTextAlignment(6);
                    }
                    view = childAt;
                }
            }
            return;
        }
        int i = 0;
        for (int childCount2 = getChildCount() - 1; childCount2 >= 0; childCount2--) {
            View childAt2 = getChildAt(childCount2);
            if (childAt2 instanceof ActionMenuItemView) {
                i++;
                childAt2.setTextAlignment(4);
            }
        }
        if (i == 1 && (getChildAt(0) instanceof COUIActionMenuItemView)) {
            COUIActionMenuItemView cOUIActionMenuItemView = (COUIActionMenuItemView) getChildAt(0);
            if (cOUIActionMenuItemView.isTextMenuItem()) {
                cOUIActionMenuItemView.setTextAlignment(6);
            }
        }
    }

    public void dismissPopupMenus(boolean z) {
        COUIPopupListWindow cOUIPopupListWindow = this.mOverflowPopup;
        if (cOUIPopupListWindow != null) {
            if (z) {
                cOUIPopupListWindow.dismiss();
            } else {
                cOUIPopupListWindow.superDismiss();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (this.mRedDotMap.containsKey(Integer.valueOf(childAt.getId()))) {
                Integer num = this.mRedDotMap.get(Integer.valueOf(childAt.getId()));
                drawRedDot(childAt, num == null ? 0 : num.intValue(), canvas);
            }
            if (((ActionMenuView.LayoutParams) childAt.getLayoutParams()).isOverflowButton && this.mRedDotMap.size() > 0) {
                int i2 = this.mNonActionRedDotCount == 0 ? -1 : this.mNonActionRedDotSum;
                drawRedDot(childAt, i2, canvas);
                boolean zIsEmpty = TextUtils.isEmpty(setRedDotDescription(i2));
                String string = this.mOverFlowButtonDescription;
                if (!zIsEmpty) {
                    StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(string, ",");
                    sbM16m.append(setRedDotDescription(i2));
                    string = sbM16m.toString();
                }
                childAt.setContentDescription(string);
            }
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView
    public Menu getMenu() {
        MenuBuilder menuBuilder = (MenuBuilder) super.getMenu();
        this.mMenu = menuBuilder;
        return menuBuilder;
    }

    public View getOverFlowMenuButton() {
        return this.mOverFlowMenuButton;
    }

    public ToolbarMaterialEffectDelegate getOverflowButtonEffectDelegate() {
        return this.mOverflowEffectDelegate;
    }

    public COUIPopupListWindow getOverflowPopupWindow() {
        return this.mOverflowPopup;
    }

    @Override // androidx.appcompat.widget.ActionMenuView, androidx.appcompat.view.menu.MenuView
    public void initialize(MenuBuilder menuBuilder) {
        this.mMenu = menuBuilder;
        super.initialize(menuBuilder);
    }

    public boolean isMenuItemHasRedDot(View view) {
        if (this.mRedDotMap.containsKey(Integer.valueOf(view.getId()))) {
            return true;
        }
        return (view.getLayoutParams() instanceof ActionMenuView.LayoutParams) && ((ActionMenuView.LayoutParams) view.getLayoutParams()).isOverflowButton && this.mNonActionRedDotCount > 0;
    }

    @Override // androidx.appcompat.widget.ActionMenuView, androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            if (getChildAt(i7).getVisibility() != 8) {
                i6++;
            }
        }
        boolean z2 = getLayoutDirection() == 1;
        int i8 = (i4 - i2) / 2;
        if (this.mIsSameSide) {
            if (z2) {
                int width = getWidth() - getPaddingRight();
                while (i5 < childCount) {
                    View childAt = getChildAt(i5);
                    ActionMenuView.LayoutParams layoutParams = (ActionMenuView.LayoutParams) childAt.getLayoutParams();
                    if (childAt.getVisibility() != 8) {
                        int i9 = width - ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i10 = i8 - (measuredHeight / 2);
                        childAt.layout(i9 - measuredWidth, i10, i9, measuredHeight + i10);
                        width = i9 - ((measuredWidth + ((LinearLayout.LayoutParams) layoutParams).leftMargin) + this.mItemSpacing);
                    }
                    i5++;
                }
                return;
            }
            int paddingLeft = getPaddingLeft();
            while (i5 < childCount) {
                View childAt2 = getChildAt(i5);
                ActionMenuView.LayoutParams layoutParams2 = (ActionMenuView.LayoutParams) childAt2.getLayoutParams();
                if (childAt2.getVisibility() != 8) {
                    int i11 = paddingLeft + ((LinearLayout.LayoutParams) layoutParams2).leftMargin;
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight2 = childAt2.getMeasuredHeight();
                    int i12 = i8 - (measuredHeight2 / 2);
                    childAt2.layout(i11, i12, i11 + measuredWidth2, measuredHeight2 + i12);
                    paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) layoutParams2).rightMargin + this.mItemSpacing + i11;
                }
                i5++;
            }
            return;
        }
        if (z2) {
            int paddingLeft2 = getPaddingLeft();
            boolean z3 = true;
            for (int i13 = childCount - 1; i13 >= 0; i13--) {
                View childAt3 = getChildAt(i13);
                ActionMenuView.LayoutParams layoutParams3 = (ActionMenuView.LayoutParams) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8) {
                    paddingLeft2 += ((LinearLayout.LayoutParams) layoutParams3).leftMargin;
                    if (z3) {
                        if ((childAt3 instanceof TextView) && !TextUtils.isEmpty(((TextView) childAt3).getText())) {
                            paddingLeft2 += this.mTextExtarPadding;
                        }
                        z3 = false;
                    }
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i14 = i8 - (measuredHeight3 / 2);
                    if (i13 != 0 || i6 <= 1) {
                        childAt3.layout(paddingLeft2, i14, paddingLeft2 + measuredWidth3, measuredHeight3 + i14);
                        paddingLeft2 = measuredWidth3 + ((LinearLayout.LayoutParams) layoutParams3).rightMargin + this.mItemSpacing + paddingLeft2;
                    } else {
                        int width2 = ((getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) layoutParams3).rightMargin) - measuredWidth3;
                        if ((childAt3 instanceof TextView) && !TextUtils.isEmpty(((TextView) childAt3).getText())) {
                            width2 -= this.mMenuViewPadding;
                        }
                        childAt3.layout(width2, i14, measuredWidth3 + width2, measuredHeight3 + i14);
                    }
                }
            }
            return;
        }
        int width3 = getWidth() - getPaddingRight();
        boolean z4 = true;
        for (int i15 = childCount - 1; i15 >= 0; i15--) {
            View childAt4 = getChildAt(i15);
            ActionMenuView.LayoutParams layoutParams4 = (ActionMenuView.LayoutParams) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8) {
                width3 -= ((LinearLayout.LayoutParams) layoutParams4).rightMargin;
                if (z4) {
                    if ((childAt4 instanceof TextView) && !TextUtils.isEmpty(((TextView) childAt4).getText())) {
                        width3 -= this.mTextExtarPadding;
                    }
                    z4 = false;
                }
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i16 = i8 - (measuredHeight4 / 2);
                if (i15 != 0 || i6 <= 1) {
                    childAt4.layout(width3 - measuredWidth4, i16, width3, measuredHeight4 + i16);
                    width3 -= (measuredWidth4 + ((LinearLayout.LayoutParams) layoutParams4).leftMargin) + this.mItemSpacing;
                } else {
                    int paddingLeft3 = getPaddingLeft() + ((LinearLayout.LayoutParams) layoutParams4).leftMargin;
                    if ((childAt4 instanceof TextView) && !TextUtils.isEmpty(((TextView) childAt4).getText())) {
                        paddingLeft3 += this.mMenuViewPadding;
                    }
                    childAt4.layout(paddingLeft3, i16, measuredWidth4 + paddingLeft3, measuredHeight4 + i16);
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView, androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.mMenu == null) {
            super.onMeasure(i, i2);
            return;
        }
        this.mIsSameSide = true;
        if ((getParent() instanceof COUIToolbar) && ((COUIToolbar) getParent()).getIsTitleCenterStyle()) {
            this.mIsSameSide = false;
        }
        setPadding(0, getPaddingTop(), 0, getPaddingBottom());
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        boolean z = getLayoutDirection() == 1;
        int size = View.MeasureSpec.getSize(i);
        View.MeasureSpec.getSize(i2);
        resetItemMargin();
        int iMeasureChild = measureChild(i, i2);
        int measuredHeight = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getMeasuredHeight() > measuredHeight) {
                measuredHeight = childAt.getMeasuredHeight();
            }
        }
        if (this.mIsSameSide) {
            int childCount = getChildCount();
            if (childCount > 0) {
                int i4 = 0;
                int i5 = -1;
                for (int i6 = 0; i6 < childCount; i6++) {
                    if (getChildAt(i6).getVisibility() != 8) {
                        i4++;
                        i5 = i6;
                    }
                }
                int i7 = ((i4 - 1) * this.mItemSpacing) + iMeasureChild;
                if (i5 != -1) {
                    View childAt2 = getChildAt(i5);
                    if ((childAt2 instanceof TextView) && !TextUtils.isEmpty(((TextView) childAt2).getText())) {
                        i7 += this.mTextExtarPadding;
                    }
                }
                size = i7;
            } else {
                size = 0;
            }
            if (z) {
                setPadding(getPaddingLeft(), getPaddingTop(), 0, getPaddingBottom());
            }
        }
        setMeasuredDimension(size, measuredHeight);
    }

    public void refresh() {
        COUIPopupListWindow cOUIPopupListWindow = this.mOverflowPopup;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.refresh();
        }
        COUIMaskRippleDrawable cOUIMaskRippleDrawable = this.mMaskRippleDrawable;
        if (cOUIMaskRippleDrawable != null) {
            cOUIMaskRippleDrawable.refresh(getContext());
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mOverflowEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.refreshRipple(getContext());
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof COUIActionMenuItemView) {
                ((COUIActionMenuItemView) childAt).refresh();
            }
        }
    }

    public void setBlurMinAnimLevel(AnimLevel animLevel) {
        this.mBlurMinAnimLevel = animLevel;
    }

    public void setDismissMenuWithWindowAnimation(boolean z) {
        ensureOverflowMenu();
        this.mOverflowPopup.setDismissWithWindowAnimation(z);
    }

    @Deprecated
    public void setEnableAddExtraWidth(boolean z) {
    }

    @Deprecated
    public void setIfInBlurWindow(boolean z) {
        setMenuItemIsDrawableMaterialEffect(true);
        setMenuItemUseMaterialEffectAttr(z ? COUIToolbar.MaterialEffectState.FORCE_ENABLE.getValue() : COUIToolbar.MaterialEffectState.FORCE_DISABLE.getValue());
    }

    @Deprecated
    public void setIsFixTitleFontSize(boolean z) {
        this.mIsFixTitleFontSize = z;
    }

    @Deprecated
    public void setItemSpecialColor(int i, int i2) {
    }

    public void setMenuItemBlurParams(COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams) {
        this.mPendingItemBlurParams = baseBlurEffectParams;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof COUIActionMenuItemView) {
                ((COUIActionMenuItemView) childAt).setItemBlurParams(baseBlurEffectParams);
            }
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mOverflowEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setCustomBlurParams(baseBlurEffectParams);
        }
    }

    public void setMenuItemGap(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof COUIActionMenuItemView) {
                ((COUIActionMenuItemView) childAt).setItemWithGap(z);
            }
        }
    }

    public void setMenuItemIsDrawableMaterialEffect(boolean z) {
        this.mPendingItemIsDrawableMaterialEffect = z;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof COUIActionMenuItemView) {
                ((COUIActionMenuItemView) childAt).setItemIsDrawableMaterialEffect(z);
            }
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mOverflowEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setIsDrawableMaterialEffect(z);
        }
    }

    public void setMenuItemMaterialEffectType(int i) {
        if (this.mMaterialType == i) {
            return;
        }
        this.mMaterialType = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof COUIActionMenuItemView) {
                ((COUIActionMenuItemView) childAt).setItemMaterialEffectType(i);
            }
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mOverflowEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setMaterialEffectType(i);
        }
    }

    public void setMenuItemNonBlurFallbackColor(int i) {
        if (this.mPendingItemNonBlurFallbackColor == i) {
            return;
        }
        this.mPendingItemNonBlurFallbackColor = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof COUIActionMenuItemView) {
                ((COUIActionMenuItemView) childAt).setItemNonBlurFallbackColor(i);
            }
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mOverflowEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setCustomNonBlurFallbackColor(i);
        }
    }

    public void setMenuItemUseMaterialEffectAttr(int i) {
        if (this.mUseMaterialEffectAttr == i) {
            return;
        }
        this.mUseMaterialEffectAttr = i;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof COUIActionMenuItemView) {
                ((COUIActionMenuItemView) childAt).setItemUseMaterialEffectAttr(this.mUseMaterialEffectAttr);
            }
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mOverflowEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setUseMaterialEffectAttr(this.mUseMaterialEffectAttr);
        }
    }

    public void setOnSubMenuItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.mOnSubMenuItemClickListener = onItemClickListener;
    }

    public void setOverflowMenuListener(OverflowMenuListener overflowMenuListener) {
        this.mOverflowMenuListener = overflowMenuListener;
    }

    @Override // androidx.appcompat.widget.ActionMenuView
    public void setOverflowReserved(boolean z) {
        super.setOverflowReserved(z);
        COUIPopupListWindow cOUIPopupListWindow = this.mOverflowPopup;
        if (cOUIPopupListWindow == null || !cOUIPopupListWindow.isShowing()) {
            return;
        }
        if (this.mMenu.getNonActionItems().isEmpty()) {
            this.mOverflowPopup.dismiss();
        } else {
            tryBuildOverflowMenu();
        }
    }

    public void setPopupWindowOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public void setRedDot(int i, int i2) {
        MenuBuilder menuBuilder = this.mMenu;
        if (menuBuilder == null) {
            Log.e(TAG, "The MenuBuilder is null");
            return;
        }
        menuBuilder.flagActionItems();
        MenuItemImpl menuItemImpl = (MenuItemImpl) this.mMenu.findItem(i);
        if (menuItemImpl == null) {
            return;
        }
        if (i2 != -1) {
            if (!menuItemImpl.isActionButton()) {
                if (this.mRedDotMap.containsKey(Integer.valueOf(i))) {
                    Integer num = this.mRedDotMap.get(Integer.valueOf(i));
                    this.mNonActionRedDotSum = (this.mNonActionRedDotSum + i2) - (num != null ? num.intValue() : 0);
                } else {
                    this.mNonActionRedDotCount++;
                    this.mNonActionRedDotSum += i2;
                }
            }
            this.mRedDotMap.put(Integer.valueOf(i), Integer.valueOf(i2));
        } else if (this.mRedDotMap.containsKey(Integer.valueOf(i))) {
            if (!menuItemImpl.isActionButton()) {
                int i3 = this.mNonActionRedDotCount;
                this.mNonActionRedDotCount = i3 - (i3 == 0 ? 0 : 1);
                Integer num2 = this.mRedDotMap.get(Integer.valueOf(i));
                this.mNonActionRedDotSum -= num2 != null ? num2.intValue() : 0;
            }
            this.mRedDotMap.remove(Integer.valueOf(i));
        }
        CharSequence title = menuItemImpl.getTitle();
        if (i2 != -1) {
            title = ((Object) title) + "," + setRedDotDescription(i2);
        }
        menuItemImpl.setContentDescription(title);
        postInvalidate();
    }

    @Deprecated
    public void setSubItemSpecialColor(int i, int i2) {
    }

    @Deprecated
    public void setSubMenuClickListener(COUISubMenuClickListener cOUISubMenuClickListener) {
        this.mOnSubMenuItemClickListener = cOUISubMenuClickListener;
    }

    @Deprecated
    public void setSubMenuList(ArrayList<PopupListItem> arrayList, int i) {
    }

    public void setUseBackgroundBlur(boolean z) {
        this.mUseBackgroundBlur = z;
    }

    @Override // androidx.appcompat.widget.ActionMenuView
    public boolean showOverflowMenu() {
        View view;
        Activity activityContextToActivity = UIUtil.contextToActivity(getContext());
        if ((activityContextToActivity != null && (activityContextToActivity.isFinishing() || activityContextToActivity.isDestroyed())) || this.mOverflowPopup == null || (view = this.mOverFlowMenuButton) == null || view.getParent() == null) {
            return false;
        }
        tryBuildOverflowMenu();
        post(this.mOpenOverflowRunnable);
        return true;
    }

    @Override // androidx.appcompat.widget.ActionMenuView
    public void dismissPopupMenus() {
        COUIPopupListWindow cOUIPopupListWindow = this.mOverflowPopup;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.dismiss();
        }
        super.dismissPopupMenus();
    }

    public COUIActionMenuView(Context context) {
        this(context, null);
    }
}
