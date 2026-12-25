package com.coui.appcompat.poplist;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Space;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DefaultAdapter extends BaseAdapter {
    public final int mAlertColor;
    public final Context mContext;
    public final int mDefaultDividerHeight;
    public final int mDefaultDividerMarginHorizontal;
    public final int mDefaultDividerMarginStartWithIcon;
    public final int mDescriptionColor;
    public final int mGroupDividerHeight;
    public boolean mHasSubMenuHeader;
    public final ColorStateList mItemTintList;
    public List mMenuItemList;
    public final int mPopupListItemMinHeight;
    public final int mPopupListItemPaddingVertical;
    public final int mPopupListMenuItemMinHeight;
    public final int mPopupListPaddingVertical;
    public ListItemMaskEffectDrawable mSharedDrawable;
    public final ColorStateList mStateIconTintList;
    public static final int[] STATE_SELECTED = {R.attr.state_enabled, R.attr.state_selected};
    public static final int[] STATE_DISABLED = {-16842910};
    public static final Drawable DEFAULT_TRANSPARENT_HOLDER = new ColorDrawable(0);
    public static final Typeface MEDIUM_TYPEFACE = Typeface.create("sans-serif-medium", 0);
    public final AnonymousClass1 mAccessibilityDelegate = new AnonymousClass1();
    public int mPrivateFlags = 0;
    public boolean mIsAdaptiveFontSize = false;
    public boolean mIsFixedFontSize = false;
    public Set mGroupSets = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.DefaultAdapter$1, reason: invalid class name */
    public final class AnonymousClass1 extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HeaderViewHolder {
        public TextView mTitle;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewHolder {
        public CheckBox mCheckbox;
        public TextView mDescription;
        public Space mHintEndGap;
        public LinearLayout mHintLayout;
        public ImageView mIcon;
        public TextView mTitle;
        public Space mTitleEndGap;
    }

    public DefaultAdapter(Context context, List list) {
        this.mContext = context;
        setItemList(list);
        Resources resources = context.getResources();
        this.mDefaultDividerHeight = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_divider_height);
        this.mGroupDividerHeight = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_group_divider_height);
        this.mPopupListPaddingVertical = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_padding_vertical);
        this.mPopupListItemPaddingVertical = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_item_padding_top_and_bottom);
        this.mPopupListMenuItemMinHeight = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_header_item_min_height);
        this.mPopupListItemMinHeight = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_item_min_height);
        this.mDefaultDividerMarginStartWithIcon = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_default_divider_margin_start_with_icon);
        this.mDefaultDividerMarginHorizontal = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_default_divider_margin_horizontal);
        this.mItemTintList = context.getResources().getColorStateList(com.android.systemui.R.color.coui_popup_list_window_item_tint_selector, context.getTheme());
        this.mStateIconTintList = context.getResources().getColorStateList(com.android.systemui.R.color.coui_popup_list_window_item_status_icon_tint_selector, context.getTheme());
        this.mAlertColor = COUIContextUtil.getAttrColor(com.android.systemui.R.attr.couiColorError, com.android.systemui.R.color.coui_color_error, context);
        this.mDescriptionColor = COUIContextUtil.getAttrColor(com.android.systemui.R.attr.couiColorLabelSecondary, com.android.systemui.R.color.coui_color_secondary_neutral, context);
    }

    public static boolean isDataIndex(int i) {
        return i % 2 == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        return false;
    }

    public final void configItemVerticalPadding(int i, View view) {
        if (this.mMenuItemList.size() == 1) {
            view.setMinimumHeight((this.mPopupListPaddingVertical * 2) + this.mPopupListItemMinHeight);
            view.setPadding(view.getPaddingStart(), this.mPopupListItemPaddingVertical + this.mPopupListPaddingVertical, view.getPaddingEnd(), this.mPopupListItemPaddingVertical + this.mPopupListPaddingVertical);
        } else {
            if (i == 0) {
                view.setMinimumHeight(this.mPopupListItemMinHeight + this.mPopupListPaddingVertical);
                view.setPadding(view.getPaddingStart(), this.mPopupListItemPaddingVertical + this.mPopupListPaddingVertical, view.getPaddingEnd(), this.mPopupListItemPaddingVertical);
                return;
            }
            int size = this.mMenuItemList.size() - 1;
            int i2 = this.mPopupListItemMinHeight;
            if (i == size) {
                view.setMinimumHeight(i2 + this.mPopupListPaddingVertical);
                view.setPadding(view.getPaddingStart(), this.mPopupListItemPaddingVertical, view.getPaddingEnd(), this.mPopupListItemPaddingVertical + this.mPopupListPaddingVertical);
            } else {
                view.setMinimumHeight(i2);
                view.setPadding(view.getPaddingStart(), this.mPopupListItemPaddingVertical, view.getPaddingEnd(), this.mPopupListItemPaddingVertical);
            }
        }
    }

    public final void configStateEffectBackground(View view, PopupListItem popupListItem) {
        ListItemMaskEffectDrawable listItemMaskEffectDrawable;
        if (popupListItem.hasSubMenu() && popupListItem.getGroupState() != 2 && !(view.getBackground() instanceof ListItemMaskEffectDrawable)) {
            view.setBackground(new ListItemMaskEffectDrawable(this.mContext, null));
        } else if (popupListItem.hasSubMenu() && popupListItem.getGroupState() == 2 && (listItemMaskEffectDrawable = this.mSharedDrawable) != null) {
            view.setBackground(listItemMaskEffectDrawable.getChild());
        } else if (!(view.getBackground() instanceof COUIMaskEffectDrawable)) {
            COUIMaskEffectDrawable cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(this.mContext, 1);
            cOUIMaskEffectDrawable.mEnableFocusedState = false;
            cOUIMaskEffectDrawable.setIsRoundStyle(false);
            cOUIMaskEffectDrawable.setTouchExited();
            view.setBackground(cOUIMaskEffectDrawable);
        }
        view.setOnTouchListener(new DefaultAdapter$$ExternalSyntheticLambda0());
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.mMenuItemList;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return (this.mMenuItemList.size() * 2) - 1;
    }

    public final View getDefaultDividerView(View view, boolean z) {
        if (view == null) {
            view = new View(this.mContext);
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            view.setImportantForAccessibility(2);
            view.setForceDarkAllowed(false);
            boolean z2 = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
            int i = (z2 || z || (this.mPrivateFlags & 1) == 0) ? this.mDefaultDividerMarginHorizontal : this.mDefaultDividerMarginStartWithIcon;
            int i2 = i;
            int i3 = (!z2 || z || (this.mPrivateFlags & 1) == 0) ? this.mDefaultDividerMarginHorizontal : this.mDefaultDividerMarginStartWithIcon;
            view.setBackground(new InsetDrawable((Drawable) new ColorDrawable(COUIContextUtil.getAttrColor(this.mContext, com.android.systemui.R.attr.couiColorDivider)), i2, 0, i3, 0));
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, this.mDefaultDividerHeight));
            view.setFocusable(false);
        }
        return view;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        int i2 = i / 2;
        if (i2 >= this.mMenuItemList.size()) {
            return null;
        }
        return this.mMenuItemList.get(i2);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i) {
        if (!isDataIndex(i)) {
            if (isHeaderPosition(i)) {
                return 5;
            }
            Set set = this.mGroupSets;
            return (set == null || !set.contains(Integer.valueOf((i + 1) / 2)) || isHeaderPosition(i)) ? 1 : 2;
        }
        int i2 = i / 2;
        List list = this.mMenuItemList;
        if (list == null || list.isEmpty() || i2 >= this.mMenuItemList.size()) {
            return 0;
        }
        int itemType = ((PopupListItem) this.mMenuItemList.get(i2)).getItemType();
        if (itemType != 2) {
            return itemType != 3 ? 0 : 4;
        }
        return 3;
    }

    public final int getTintColorByState(ColorStateList colorStateList, PopupListItem popupListItem, boolean z) {
        int[] iArr = STATE_SELECTED;
        if (!popupListItem.mIsEnable) {
            return colorStateList.getColorForState(STATE_DISABLED, com.android.systemui.R.color.coui_color_error);
        }
        if (popupListItem.getItemType() != 0) {
            return popupListItem.getItemType() == 1 ? this.mAlertColor : colorStateList.getDefaultColor();
        }
        if ((!z || popupListItem.getGroupState() == 0) && !popupListItem.mIsChecked) {
            return colorStateList.getDefaultColor();
        }
        return colorStateList.getColorForState(iArr, com.android.systemui.R.color.coui_color_error);
    }

    @Override // android.widget.Adapter
    public final View getView(final int i, View view, ViewGroup viewGroup) {
        HeaderViewHolder headerViewHolder;
        ViewHolder viewHolder;
        Drawable drawable;
        View view2;
        View defaultDividerView;
        View view3 = view;
        int itemViewType = getItemViewType(i);
        if (itemViewType != 0) {
            if (itemViewType != 1 && itemViewType != 2) {
                if (itemViewType != 3 && itemViewType != 4) {
                    if (itemViewType != 5) {
                        Log.e("DefaultAdapter", "View type error!");
                        return null;
                    }
                }
            }
            if (itemViewType != 2) {
                defaultDividerView = itemViewType != 5 ? getDefaultDividerView(view3, false) : getDefaultDividerView(view3, true);
            } else if (this.mHasSubMenuHeader && i == 1) {
                defaultDividerView = getDefaultDividerView(view3, false);
            } else {
                if (view3 == null) {
                    view2 = new View(this.mContext);
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    view2.setImportantForAccessibility(2);
                    view2.setForceDarkAllowed(false);
                    Resources resources = this.mContext.getResources();
                    Resources.Theme theme = this.mContext.getTheme();
                    ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
                    view2.setBackgroundColor(resources.getColor(com.android.systemui.R.color.coui_popup_list_group_divider_color, theme));
                    view2.setLayoutParams(new ViewGroup.LayoutParams(-1, this.mGroupDividerHeight));
                } else {
                    view2 = view3;
                }
                defaultDividerView = view2;
            }
            defaultDividerView.setFocusable(false);
            return defaultDividerView;
        }
        if (itemViewType == 3) {
            PopupListItem popupListItem = (PopupListItem) this.mMenuItemList.get(i / 2);
            View customItemView = popupListItem.getCustomItemView();
            if (customItemView == null) {
                Log.e("DefaultAdapter", "Popup list item custom view is null! Return an empty view.");
                customItemView = new View(viewGroup.getContext());
            }
            if (view3 == null) {
                customItemView.setClickable(true);
                view3 = customItemView;
            }
            view3.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.coui.appcompat.poplist.DefaultAdapter.2
                @Override // android.view.View.AccessibilityDelegate
                public final boolean performAccessibilityAction(View view4, int i2, Bundle bundle) {
                    super.performAccessibilityAction(view4, i2, bundle);
                    if (i2 != 16) {
                        return true;
                    }
                    ViewParent parent = view4.getParent();
                    if (!(parent instanceof COUITouchListView)) {
                        return true;
                    }
                    COUITouchListView cOUITouchListView = (COUITouchListView) parent;
                    int firstVisiblePosition = i - cOUITouchListView.getFirstVisiblePosition();
                    cOUITouchListView.performItemClick(cOUITouchListView.getChildAt(firstVisiblePosition), firstVisiblePosition, cOUITouchListView.getItemIdAtPosition(firstVisiblePosition));
                    return true;
                }
            });
            configStateEffectBackground(view3, popupListItem);
            view3.setEnabled(popupListItem.mIsEnable);
            return customItemView;
        }
        if (itemViewType == 4) {
            int i2 = i / 2;
            if (view3 == null || !(view3.getTag() instanceof HeaderViewHolder)) {
                HeaderViewHolder headerViewHolder2 = new HeaderViewHolder();
                View viewInflate = LayoutInflater.from(this.mContext).inflate(com.android.systemui.R.layout.coui_popup_list_window_header_item, viewGroup, false);
                headerViewHolder2.mTitle = (TextView) viewInflate.findViewById(com.android.systemui.R.id.popup_list_window_header_item_title);
                viewInflate.setClickable(false);
                viewInflate.setTag(headerViewHolder2);
                headerViewHolder = headerViewHolder2;
                view3 = viewInflate;
            } else {
                headerViewHolder = (HeaderViewHolder) view3.getTag();
            }
            view3.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.coui.appcompat.poplist.DefaultAdapter.2
                @Override // android.view.View.AccessibilityDelegate
                public final boolean performAccessibilityAction(View view4, int i22, Bundle bundle) {
                    super.performAccessibilityAction(view4, i22, bundle);
                    if (i22 != 16) {
                        return true;
                    }
                    ViewParent parent = view4.getParent();
                    if (!(parent instanceof COUITouchListView)) {
                        return true;
                    }
                    COUITouchListView cOUITouchListView = (COUITouchListView) parent;
                    int firstVisiblePosition = i - cOUITouchListView.getFirstVisiblePosition();
                    cOUITouchListView.performItemClick(cOUITouchListView.getChildAt(firstVisiblePosition), firstVisiblePosition, cOUITouchListView.getItemIdAtPosition(firstVisiblePosition));
                    return true;
                }
            });
            configItemVerticalPadding(i2, view3);
            view3.setMinimumHeight(this.mPopupListMenuItemMinHeight);
            PopupListItem popupListItem2 = (PopupListItem) this.mMenuItemList.get(i2);
            headerViewHolder.mTitle.setText(popupListItem2.getTitle());
            if (!TextUtils.isEmpty(popupListItem2.getTitleContentDescription())) {
                headerViewHolder.mTitle.setContentDescription(popupListItem2.getTitleContentDescription());
            }
            if (this.mIsFixedFontSize) {
                headerViewHolder.mTitle.setTextSize(1, 12.0f);
                return view3;
            }
            boolean z = this.mIsAdaptiveFontSize;
            TextView textView = headerViewHolder.mTitle;
            if (z) {
                COUIChangeTextUtil.adaptFontSize(textView, 4);
                return view3;
            }
            COUIChangeTextUtil.adaptFontSize(textView, 5);
            return view3;
        }
        int i3 = i / 2;
        if (view3 == null || !(view3.getTag() instanceof ViewHolder)) {
            ViewHolder viewHolder2 = new ViewHolder();
            View viewInflate2 = LayoutInflater.from(this.mContext).inflate(com.android.systemui.R.layout.coui_popup_list_window_item, viewGroup, false);
            viewHolder2.mIcon = (ImageView) viewInflate2.findViewById(com.android.systemui.R.id.popup_list_window_item_icon);
            viewHolder2.mTitle = (TextView) viewInflate2.findViewById(com.android.systemui.R.id.popup_list_window_item_title);
            viewHolder2.mDescription = (TextView) viewInflate2.findViewById(com.android.systemui.R.id.popup_list_window_item_description);
            viewHolder2.mTitleEndGap = (Space) viewInflate2.findViewById(com.android.systemui.R.id.popup_list_window_item_title_end_gap);
            viewHolder2.mHintLayout = (LinearLayout) viewInflate2.findViewById(com.android.systemui.R.id.popup_list_window_item_hint_layout);
            viewHolder2.mHintEndGap = (Space) viewInflate2.findViewById(com.android.systemui.R.id.popup_list_window_item_hint_end_gap);
            viewHolder2.mCheckbox = (CheckBox) viewInflate2.findViewById(com.android.systemui.R.id.popup_list_window_item_state_icon);
            viewInflate2.setClickable(true);
            CheckBox checkBox = viewHolder2.mCheckbox;
            if (checkBox != null) {
                checkBox.setAccessibilityDelegate(this.mAccessibilityDelegate);
                viewHolder2.mCheckbox.setBackground(null);
            }
            viewInflate2.setTag(viewHolder2);
            viewHolder = viewHolder2;
            view3 = viewInflate2;
        } else {
            viewHolder = (ViewHolder) view3.getTag();
        }
        view3.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.coui.appcompat.poplist.DefaultAdapter.2
            @Override // android.view.View.AccessibilityDelegate
            public final boolean performAccessibilityAction(View view4, int i22, Bundle bundle) {
                super.performAccessibilityAction(view4, i22, bundle);
                if (i22 != 16) {
                    return true;
                }
                ViewParent parent = view4.getParent();
                if (!(parent instanceof COUITouchListView)) {
                    return true;
                }
                COUITouchListView cOUITouchListView = (COUITouchListView) parent;
                int firstVisiblePosition = i - cOUITouchListView.getFirstVisiblePosition();
                cOUITouchListView.performItemClick(cOUITouchListView.getChildAt(firstVisiblePosition), firstVisiblePosition, cOUITouchListView.getItemIdAtPosition(firstVisiblePosition));
                return true;
            }
        });
        configItemVerticalPadding(i3, view3);
        PopupListItem popupListItem3 = (PopupListItem) this.mMenuItemList.get(i3);
        ImageView imageView = viewHolder.mIcon;
        if ((this.mPrivateFlags & 1) != 0) {
            imageView.setVisibility(0);
            if (popupListItem3.getIcon() != null) {
                drawable = popupListItem3.getIcon();
            } else if (popupListItem3.getIconId() != 0) {
                Resources resources2 = this.mContext.getResources();
                int iconId = popupListItem3.getIconId();
                Resources.Theme theme2 = this.mContext.getTheme();
                ThreadLocal threadLocal2 = ResourcesCompat.sTempTypedValue;
                drawable = resources2.getDrawable(iconId, theme2);
            } else {
                drawable = null;
            }
            if ((popupListItem3.getForceTint() & 1) != 0) {
                ColorStateList colorStateList = this.mItemTintList;
                if (drawable != null) {
                    drawable.setTint(getTintColorByState(colorStateList, popupListItem3, false));
                }
            }
            imageView.setSelected(popupListItem3.mIsChecked);
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setVisibility(8);
        }
        imageView.setEnabled(popupListItem3.mIsEnable);
        TextView textView2 = viewHolder.mTitle;
        boolean zIsEmpty = TextUtils.isEmpty(popupListItem3.getDescription());
        textView2.setTextAppearance(com.android.systemui.R.style.couiTextBodyL);
        if (popupListItem3.getGroupState() == 2 && i == 0) {
            textView2.setTypeface(MEDIUM_TYPEFACE);
        } else {
            textView2.setTypeface(null);
        }
        textView2.setText(popupListItem3.getTitle());
        if (!TextUtils.isEmpty(popupListItem3.getTitleContentDescription())) {
            textView2.setContentDescription(popupListItem3.getTitleContentDescription());
        }
        if (this.mIsFixedFontSize) {
            textView2.setTextSize(1, 16.0f);
        } else if (this.mIsAdaptiveFontSize) {
            COUIChangeTextUtil.adaptFontSize(textView2, 4);
        } else {
            COUIChangeTextUtil.adaptFontSize(textView2, 5);
        }
        if (zIsEmpty) {
            textView2.setMaxLines(3);
        } else {
            textView2.setMaxLines(2);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        if ((popupListItem3.getForceTint() & 2) != 0) {
            textView2.setTextColor(getTintColorByState(this.mItemTintList, popupListItem3, false));
        } else if (popupListItem3.getTitleColorList() != null) {
            textView2.setTextColor(popupListItem3.getTitleColorList());
        }
        textView2.setSelected(popupListItem3.mIsChecked);
        textView2.setEnabled(popupListItem3.mIsEnable);
        TextView textView3 = viewHolder.mDescription;
        if (TextUtils.isEmpty(popupListItem3.getDescription())) {
            textView3.setVisibility(8);
        } else {
            textView3.setVisibility(0);
            textView3.setTextAppearance(com.android.systemui.R.style.couiTextBodyXS);
            textView3.setText(popupListItem3.getDescription());
            if (this.mIsFixedFontSize) {
                textView3.setTextSize(1, 12.0f);
            } else if (this.mIsAdaptiveFontSize) {
                COUIChangeTextUtil.adaptFontSize(textView3, 4);
            }
            textView3.setTextColor(this.mDescriptionColor);
            textView3.setMaxLines(2);
            textView3.setEllipsize(truncateAt);
            if (!TextUtils.isEmpty(popupListItem3.getDescriptionContentDescription())) {
                textView3.setContentDescription(popupListItem3.getDescriptionContentDescription());
            }
        }
        boolean z2 = popupListItem3.getHintType() != -1;
        boolean z3 = popupListItem3.getStateIcon() != null || popupListItem3.getStateIconId() != 0 || popupListItem3.hasSubMenu() || (popupListItem3.getStateIcon() == null && popupListItem3.getStateIconId() == 0 && popupListItem3.mIsChecked);
        if (z2 || z3) {
            viewHolder.mTitleEndGap.setVisibility(4);
            if (z2 && z3) {
                viewHolder.mHintEndGap.setVisibility(4);
            } else {
                viewHolder.mHintEndGap.setVisibility(8);
            }
        } else {
            viewHolder.mTitleEndGap.setVisibility(8);
        }
        LinearLayout linearLayout = viewHolder.mHintLayout;
        if (popupListItem3.mIsEnable) {
            linearLayout.setVisibility(0);
        } else {
            linearLayout.setVisibility(8);
        }
        linearLayout.removeAllViews();
        if (popupListItem3.getHintType() == 0) {
            COUIHintRedDot cOUIHintRedDot = new COUIHintRedDot(new ContextThemeWrapper(this.mContext, com.android.systemui.R.style.Widget_COUI_COUIHintRedDot_Small));
            if (TextUtils.isEmpty(popupListItem3.getRedDotText())) {
                cOUIHintRedDot.setPointNumber(popupListItem3.getRedDotAmount());
                int redDotAmount = popupListItem3.getRedDotAmount();
                if (redDotAmount == -1) {
                    cOUIHintRedDot.setPointMode(0);
                } else if (redDotAmount != 0) {
                    cOUIHintRedDot.setPointMode(2);
                } else {
                    cOUIHintRedDot.setPointMode(1);
                }
            } else {
                cOUIHintRedDot.setPointMode(2);
                cOUIHintRedDot.setPointText(popupListItem3.getRedDotText());
            }
            linearLayout.addView(cOUIHintRedDot, new ViewGroup.LayoutParams(-2, -2));
        } else if (popupListItem3.getHintType() == 1 && popupListItem3.getCustomHintView() != null) {
            ViewParent parent = popupListItem3.getCustomHintView().getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(popupListItem3.getCustomHintView());
            }
            linearLayout.addView(popupListItem3.getCustomHintView());
        }
        CheckBox checkBox2 = viewHolder.mCheckbox;
        if (popupListItem3.getStateIcon() != null || popupListItem3.getStateIconId() != 0 || popupListItem3.hasSubMenu() || popupListItem3.mIsChecked) {
            checkBox2.setVisibility(0);
            Drawable drawable2 = DEFAULT_TRANSPARENT_HOLDER;
            if (popupListItem3.hasSubMenu()) {
                Resources resources3 = this.mContext.getResources();
                Resources.Theme theme3 = this.mContext.getTheme();
                ThreadLocal threadLocal3 = ResourcesCompat.sTempTypedValue;
                drawable2 = resources3.getDrawable(com.android.systemui.R.drawable.coui_list_expandable_indicator, theme3);
                ColorStateList colorStateList2 = this.mStateIconTintList;
                if (drawable2 != null) {
                    drawable2.setTint(getTintColorByState(colorStateList2, popupListItem3, true));
                }
            } else {
                if (popupListItem3.getStateIcon() != null) {
                    drawable2 = popupListItem3.getStateIcon();
                } else if (popupListItem3.getStateIconId() != 0) {
                    Resources resources4 = this.mContext.getResources();
                    int stateIconId = popupListItem3.getStateIconId();
                    Resources.Theme theme4 = this.mContext.getTheme();
                    ThreadLocal threadLocal4 = ResourcesCompat.sTempTypedValue;
                    drawable2 = resources4.getDrawable(stateIconId, theme4);
                } else if (popupListItem3.mIsChecked) {
                    Resources resources5 = this.mContext.getResources();
                    Resources.Theme theme5 = this.mContext.getTheme();
                    ThreadLocal threadLocal5 = ResourcesCompat.sTempTypedValue;
                    drawable2 = resources5.getDrawable(com.android.systemui.R.drawable.coui_menu_ic_checkbox, theme5);
                }
                if ((popupListItem3.getForceTint() & 4) != 0) {
                    ColorStateList colorStateList3 = this.mStateIconTintList;
                    if (drawable2 != null) {
                        drawable2.setTint(getTintColorByState(colorStateList3, popupListItem3, true));
                    }
                }
            }
            checkBox2.setButtonDrawable(drawable2);
            checkBox2.setChecked(popupListItem3.mIsChecked);
        } else {
            checkBox2.setVisibility(8);
        }
        checkBox2.setEnabled(popupListItem3.mIsEnable);
        view3.setEnabled(popupListItem3.mIsEnable);
        configStateEffectBackground(view3, popupListItem3);
        return view3;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 6;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        return isDataIndex(i);
    }

    public final boolean isHeaderPosition(int i) {
        if (i > 0) {
            int i2 = (i - 1) / 2;
            List list = this.mMenuItemList;
            if (list != null && !list.isEmpty() && ((PopupListItem) this.mMenuItemList.get(i2)).getItemType() == 3) {
                return true;
            }
        }
        return false;
    }

    public void setAdapterFontSize(boolean z) {
        this.mIsAdaptiveFontSize = z;
    }

    @Deprecated
    public void setGroup(int[] iArr) {
    }

    public void setGroupSets(Set<Integer> set) {
        this.mGroupSets = set;
    }

    public void setIsFixedFontSize(boolean z) {
        this.mIsFixedFontSize = z;
    }

    public void setItemList(List<PopupListItem> list) {
        this.mMenuItemList = list;
        if (list == null) {
            return;
        }
        PopupListItem popupListItem = list.get(0);
        this.mHasSubMenuHeader = (popupListItem == null || popupListItem.getGroupState() == 0) ? false : true;
        this.mPrivateFlags = 0;
        for (PopupListItem popupListItem2 : this.mMenuItemList) {
            if (popupListItem2 != null) {
                if (popupListItem2.getIconId() != 0 || popupListItem2.getIcon() != null) {
                    this.mPrivateFlags |= 1;
                }
                if (!TextUtils.isEmpty(popupListItem2.getDescription())) {
                    this.mPrivateFlags |= 2;
                }
                if (popupListItem2.getHintType() != -1) {
                    this.mPrivateFlags |= 4;
                }
                if (popupListItem2.getStateIconId() != 0 || popupListItem2.getStateIcon() != null) {
                    this.mPrivateFlags |= 8;
                }
                if (popupListItem2.hasSubMenu()) {
                    this.mPrivateFlags |= 16;
                }
            }
        }
    }

    @Deprecated
    public void setItemTextColor(ColorStateList colorStateList) {
    }

    @Deprecated
    public void setListView(ListView listView) {
    }

    @Deprecated
    public void setMaxLine(int i) {
    }

    @Deprecated
    public void setSelectItemColor(int i) {
    }

    public void setSharedBackground(ListItemMaskEffectDrawable listItemMaskEffectDrawable) {
        this.mSharedDrawable = listItemMaskEffectDrawable;
    }
}
