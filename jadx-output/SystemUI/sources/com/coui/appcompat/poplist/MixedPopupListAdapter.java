package com.coui.appcompat.poplist;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class MixedPopupListAdapter extends RecyclerView.Adapter {
    public final int mAlertColor;
    public RecyclerView mAttachedRecyclerView;
    public final Context mContext;
    public final int mDefaultDividerHeight;
    public final int mDefaultDividerMarginHorizontal;
    public final int mDescriptionColor;
    public final int mGroupDividerTotalHeight;
    public final int mHorizontalItemIconOnlyEdgeMargin;
    public final int mHorizontalItemIconOnlyHeight;
    public final int mHorizontalItemIconOnlyPaddingHorizontal;
    public final int mHorizontalItemIconOnlySpacingDefault;
    public final int mHorizontalItemIconOnlyWidth;
    public final int mHorizontalItemIconSizeIconOnly;
    public final int mHorizontalItemIconSizeWithText;
    public final int mHorizontalItemIconTitleGap;
    public final int mHorizontalItemMinWidth;
    public final int mHorizontalItemMinWidthWithText;
    public final int mHorizontalItemSpacingMin;
    public final int mHorizontalItemTextEdgeMargin;
    public final int mHorizontalItemTextMinHeight;
    public final int mHorizontalItemTextPaddingHorizontal;
    public final int mHorizontalItemTextPaddingVertical;
    public final int mHorizontalItemTextSpacingDefault;
    public final ColorStateList mItemTintList;
    public List mMenuItemList;
    public AdapterView.OnItemClickListener mOnItemClickListener;
    public AdapterView.OnItemLongClickListener mOnItemLongClickListener;
    public final int mPopupListItemMinHeight;
    public final int mPopupListItemPaddingVertical;
    public ListItemMaskEffectDrawable mSharedDrawable;
    public final ColorStateList mStateIconTintList;
    public static final Typeface MEDIUM_TYPEFACE = Typeface.create("sans-serif-medium", 0);
    public static final Drawable DEFAULT_TRANSPARENT_HOLDER = new ColorDrawable(0);
    public static final int[] STATE_SELECTED = {R.attr.state_enabled, R.attr.state_selected};
    public static final int[] STATE_DISABLED = {-16842910};
    public final AnonymousClass1 mAccessibilityDelegate = new AnonymousClass1();
    public int mHorizontalItemCount = 0;
    public boolean mHorizontalHasText = false;
    public boolean mHorizontalTitleForceTwoLines = false;
    public boolean mHorizontalTitleForceTwoLinesComputed = false;
    public boolean mIsAdaptiveFontSize = false;
    public boolean mIsFixedFontSize = false;
    public int mPrivateFlags = 0;
    public Set mGroupSets = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.MixedPopupListAdapter$1, reason: invalid class name */
    public final class AnonymousClass1 extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CustomViewHolder extends RecyclerView.ViewHolder {
        public FrameLayout mContainer;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DividerViewHolder extends RecyclerView.ViewHolder {
        public DividerViewHolder(View view) {
            super(view);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HeaderViewHolder extends RecyclerView.ViewHolder {
        public final float mBaseTitleTextSize;
        public final TextView mTitle;

        public HeaderViewHolder(View view) {
            super(view);
            TextView textView = (TextView) view.findViewById(com.android.systemui.R.id.popup_list_window_header_item_title);
            this.mTitle = textView;
            this.mBaseTitleTextSize = textView.getTextSize();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HorizontalViewHolder extends RecyclerView.ViewHolder {
        public boolean mBoundHasTitle;
        public PopupListItem mBoundItem;
        public final ImageView mIcon;
        public final VerticalViewHolder.AnonymousClass1 mLayoutChangeListener;
        public final TextView mTitle;

        public HorizontalViewHolder(View view) {
            super(view);
            this.mIcon = (ImageView) view.findViewById(com.android.systemui.R.id.popup_list_window_horizontal_item_icon);
            TextView textView = (TextView) view.findViewById(com.android.systemui.R.id.popup_list_window_horizontal_item_title);
            this.mTitle = textView;
            textView.getPaint().setLinearText(true);
            textView.getPaint().setSubpixelText(true);
            view.setClickable(true);
            view.setFocusable(true);
            view.setFocusableInTouchMode(false);
            view.setDefaultFocusHighlightEnabled(false);
            VerticalViewHolder.AnonymousClass1 anonymousClass1 = new VerticalViewHolder.AnonymousClass1(1);
            anonymousClass1.this$1 = this;
            anonymousClass1.val$itemView = view;
            VarHandle.storeStoreFence();
            this.mLayoutChangeListener = anonymousClass1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class VerticalViewHolder extends RecyclerView.ViewHolder {
        public PopupListItem mBoundItem;
        public final CheckBox mCheckbox;
        public final TextView mDescription;
        public final Space mHintEndGap;
        public final LinearLayout mHintLayout;
        public final ImageView mIcon;
        public final AnonymousClass1 mLayoutChangeListener;
        public final TextView mTitle;
        public final Space mTitleEndGap;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.poplist.MixedPopupListAdapter$VerticalViewHolder$1, reason: invalid class name */
        public final class AnonymousClass1 implements View.OnLayoutChangeListener {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ RecyclerView.ViewHolder this$1;
            public /* synthetic */ View val$itemView;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws Resources.NotFoundException {
                switch (this.$r8$classId) {
                    case 0:
                        VerticalViewHolder verticalViewHolder = (VerticalViewHolder) this.this$1;
                        PopupListItem popupListItem = verticalViewHolder.mBoundItem;
                        if (popupListItem != null) {
                            MixedPopupListAdapter.m8917$$Nest$mconfigStateEffectBackground(MixedPopupListAdapter.this, this.val$itemView, popupListItem);
                            break;
                        }
                        break;
                    default:
                        HorizontalViewHolder horizontalViewHolder = (HorizontalViewHolder) this.this$1;
                        PopupListItem popupListItem2 = horizontalViewHolder.mBoundItem;
                        if (popupListItem2 != null) {
                            MixedPopupListAdapter.m8917$$Nest$mconfigStateEffectBackground(MixedPopupListAdapter.this, this.val$itemView, popupListItem2);
                            HorizontalViewHolder horizontalViewHolder2 = (HorizontalViewHolder) this.this$1;
                            if (horizontalViewHolder2.mBoundHasTitle) {
                                MixedPopupListAdapter mixedPopupListAdapter = MixedPopupListAdapter.this;
                                if (!mixedPopupListAdapter.mHorizontalTitleForceTwoLinesComputed && i3 - i > 0) {
                                    boolean z = mixedPopupListAdapter.mHorizontalTitleForceTwoLines;
                                    MixedPopupListAdapter.m8919$$Nest$mupdateHorizontalTitleForceTwoLine(mixedPopupListAdapter, horizontalViewHolder2.mTitle, this.val$itemView);
                                    MixedPopupListAdapter mixedPopupListAdapter2 = MixedPopupListAdapter.this;
                                    if (mixedPopupListAdapter2.mHorizontalTitleForceTwoLinesComputed && z != mixedPopupListAdapter2.mHorizontalTitleForceTwoLines) {
                                        mixedPopupListAdapter2.notifyDataSetChanged();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        }

        public VerticalViewHolder(View view) {
            super(view);
            this.mIcon = (ImageView) view.findViewById(com.android.systemui.R.id.popup_list_window_item_icon);
            TextView textView = (TextView) view.findViewById(com.android.systemui.R.id.popup_list_window_item_title);
            this.mTitle = textView;
            textView.getPaint().setLinearText(true);
            textView.getPaint().setSubpixelText(true);
            this.mDescription = (TextView) view.findViewById(com.android.systemui.R.id.popup_list_window_item_description);
            this.mTitleEndGap = (Space) view.findViewById(com.android.systemui.R.id.popup_list_window_item_title_end_gap);
            this.mHintLayout = (LinearLayout) view.findViewById(com.android.systemui.R.id.popup_list_window_item_hint_layout);
            this.mHintEndGap = (Space) view.findViewById(com.android.systemui.R.id.popup_list_window_item_hint_end_gap);
            CheckBox checkBox = (CheckBox) view.findViewById(com.android.systemui.R.id.popup_list_window_item_state_icon);
            this.mCheckbox = checkBox;
            if (checkBox != null) {
                checkBox.setAccessibilityDelegate(MixedPopupListAdapter.this.mAccessibilityDelegate);
                checkBox.setBackground(null);
            }
            view.setClickable(true);
            view.setFocusable(true);
            view.setFocusableInTouchMode(false);
            view.setDefaultFocusHighlightEnabled(false);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$1 = this;
            anonymousClass1.val$itemView = view;
            VarHandle.storeStoreFence();
            this.mLayoutChangeListener = anonymousClass1;
        }
    }

    /* renamed from: -$$Nest$mconfigStateEffectBackground, reason: not valid java name */
    public static void m8917$$Nest$mconfigStateEffectBackground(MixedPopupListAdapter mixedPopupListAdapter, View view, PopupListItem popupListItem) throws Resources.NotFoundException {
        ListItemMaskEffectDrawable listItemMaskEffectDrawable;
        COUIMaskEffectDrawable cOUIMaskEffectDrawable;
        float dimensionPixelSize;
        boolean z;
        float f;
        if (popupListItem == null || popupListItem.getItemType() != 4) {
            if (popupListItem != null && popupListItem.hasSubMenu() && popupListItem.getGroupState() != 2 && !(view.getBackground() instanceof ListItemMaskEffectDrawable)) {
                view.setBackground(new ListItemMaskEffectDrawable(mixedPopupListAdapter.mContext, null));
            } else if (popupListItem != null && popupListItem.hasSubMenu() && popupListItem.getGroupState() == 2 && (listItemMaskEffectDrawable = mixedPopupListAdapter.mSharedDrawable) != null) {
                view.setBackground(listItemMaskEffectDrawable.getChild());
            } else if (!(view.getBackground() instanceof COUIMaskEffectDrawable)) {
                COUIMaskEffectDrawable cOUIMaskEffectDrawable2 = new COUIMaskEffectDrawable(mixedPopupListAdapter.mContext, 1);
                cOUIMaskEffectDrawable2.mEnableFocusedState = true;
                cOUIMaskEffectDrawable2.setIsRoundStyle(false);
                cOUIMaskEffectDrawable2.setTouchExited();
                configureMaskPath(cOUIMaskEffectDrawable2, view);
                view.setBackground(cOUIMaskEffectDrawable2);
            }
            Drawable background = view.getBackground();
            if (background instanceof COUIMaskEffectDrawable) {
                configureMaskPath((COUIMaskEffectDrawable) background, view);
                return;
            }
            return;
        }
        if (view.getBackground() instanceof COUIMaskEffectDrawable) {
            cOUIMaskEffectDrawable = (COUIMaskEffectDrawable) view.getBackground();
        } else {
            cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(mixedPopupListAdapter.mContext, 1);
            cOUIMaskEffectDrawable.mEnableFocusedState = true;
            cOUIMaskEffectDrawable.mEnableSelectedState = false;
            cOUIMaskEffectDrawable.setIsRoundStyle(false);
            cOUIMaskEffectDrawable.setTouchExited();
            view.setBackground(cOUIMaskEffectDrawable);
        }
        boolean zIsEmpty = TextUtils.isEmpty(popupListItem.getTitle());
        Context context = view.getContext();
        if (COUIVersionUtil.getOSVersionCode() <= 37 || !UIUtil.confirmLevelAnim(AnimLevel.MID_END)) {
            dimensionPixelSize = zIsEmpty ? context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_mask_radius_icon_only) : context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_mask_radius_with_text);
            z = false;
            f = 0.0f;
        } else {
            f = 3.0f;
            dimensionPixelSize = zIsEmpty ? context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_mask_radius_icon_only_16_1) : context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_mask_radius_with_text_16_1);
            z = true;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width > 0 && height > 0) {
            if (zIsEmpty) {
                height = Math.min(height, mixedPopupListAdapter.mHorizontalItemIconOnlyHeight);
            }
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            if (z) {
                Path path = new Path();
                COUIShapePath.getSmoothRoundRectPath(path, rectF, dimensionPixelSize, f);
                cOUIMaskEffectDrawable.setMaskPath(path);
            } else {
                cOUIMaskEffectDrawable.setMaskPath(null);
                cOUIMaskEffectDrawable.setMaskRect(rectF, dimensionPixelSize, dimensionPixelSize);
            }
        }
        view.setSelected(popupListItem.mIsChecked);
        if (view.getBackground() instanceof COUIMaskEffectDrawable) {
            COUIMaskEffectDrawable cOUIMaskEffectDrawable3 = (COUIMaskEffectDrawable) view.getBackground();
            if (popupListItem.mIsChecked) {
                cOUIMaskEffectDrawable3.setStateLocked(R.attr.state_focused, true, true, true);
            } else {
                cOUIMaskEffectDrawable3.setStateLocked(R.attr.state_focused, false, view.isFocused(), true);
            }
        }
    }

    /* renamed from: -$$Nest$msetIcon, reason: not valid java name */
    public static void m8918$$Nest$msetIcon(MixedPopupListAdapter mixedPopupListAdapter, ImageView imageView, PopupListItem popupListItem) throws Resources.NotFoundException {
        Drawable drawable;
        if ((mixedPopupListAdapter.mPrivateFlags & 1) != 0) {
            imageView.setVisibility(0);
            if (popupListItem.getIcon() != null) {
                drawable = popupListItem.getIcon();
            } else if (popupListItem.getIconId() != 0) {
                Resources resources = mixedPopupListAdapter.mContext.getResources();
                int iconId = popupListItem.getIconId();
                Resources.Theme theme = mixedPopupListAdapter.mContext.getTheme();
                ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
                drawable = resources.getDrawable(iconId, theme);
            } else {
                drawable = null;
            }
            if ((popupListItem.getForceTint() & 1) != 0) {
                ColorStateList colorStateList = mixedPopupListAdapter.mItemTintList;
                if (drawable != null) {
                    drawable.setTint(mixedPopupListAdapter.getTintColorByState(colorStateList, popupListItem, false));
                }
            }
            imageView.setSelected(popupListItem.mIsChecked);
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setVisibility(8);
        }
        imageView.setEnabled(popupListItem.mIsEnable);
    }

    /* renamed from: -$$Nest$mupdateHorizontalTitleForceTwoLine, reason: not valid java name */
    public static void m8919$$Nest$mupdateHorizontalTitleForceTwoLine(MixedPopupListAdapter mixedPopupListAdapter, TextView textView, View view) {
        if (mixedPopupListAdapter.mHorizontalTitleForceTwoLinesComputed) {
            return;
        }
        boolean z = false;
        if (!mixedPopupListAdapter.mHorizontalHasText || mixedPopupListAdapter.mHorizontalItemCount <= 0 || mixedPopupListAdapter.mMenuItemList == null || textView == null || view == null) {
            mixedPopupListAdapter.mHorizontalTitleForceTwoLines = false;
            mixedPopupListAdapter.mHorizontalTitleForceTwoLinesComputed = true;
            return;
        }
        int horizontalContainerWidth = mixedPopupListAdapter.getHorizontalContainerWidth(view);
        int measuredWidth = view.getMeasuredWidth();
        if (measuredWidth <= 0) {
            measuredWidth = view.getWidth();
        }
        if (measuredWidth <= 0 && horizontalContainerWidth > 0) {
            measuredWidth = horizontalContainerWidth / Math.max(1, mixedPopupListAdapter.mHorizontalItemCount);
        }
        int paddingStart = (measuredWidth - view.getPaddingStart()) - view.getPaddingEnd();
        if (paddingStart <= 0) {
            mixedPopupListAdapter.mHorizontalTitleForceTwoLines = false;
            return;
        }
        Iterator it = mixedPopupListAdapter.mMenuItemList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PopupListItem popupListItem = (PopupListItem) it.next();
            if (popupListItem != null && popupListItem.getItemType() == 4 && !TextUtils.isEmpty(popupListItem.getTitle()) && textView.getPaint().measureText(popupListItem.getTitle()) > paddingStart) {
                z = true;
                break;
            }
        }
        mixedPopupListAdapter.mHorizontalTitleForceTwoLines = z;
        mixedPopupListAdapter.mHorizontalTitleForceTwoLinesComputed = true;
    }

    public MixedPopupListAdapter(Context context) {
        this.mContext = context;
        Resources resources = context.getResources();
        this.mDefaultDividerHeight = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_divider_height);
        this.mPopupListItemPaddingVertical = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_item_padding_top_and_bottom);
        this.mPopupListItemMinHeight = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_item_min_height);
        this.mDefaultDividerMarginHorizontal = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_default_divider_margin_horizontal);
        this.mGroupDividerTotalHeight = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_group_divider_total_height);
        this.mHorizontalItemMinWidth = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_min_width);
        this.mHorizontalItemMinWidthWithText = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_min_width_with_text);
        this.mHorizontalItemIconOnlyWidth = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_icon_only_width);
        this.mHorizontalItemIconOnlyHeight = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_icon_only_height);
        this.mHorizontalItemTextMinHeight = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_text_min_height);
        this.mHorizontalItemIconOnlyPaddingHorizontal = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_icon_only_padding_horizontal);
        this.mHorizontalItemTextPaddingHorizontal = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_text_padding_horizontal);
        this.mHorizontalItemTextPaddingVertical = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_text_padding_vertical);
        this.mHorizontalItemIconOnlyEdgeMargin = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_icon_only_edge_margin);
        this.mHorizontalItemTextEdgeMargin = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_text_edge_margin);
        this.mHorizontalItemIconOnlySpacingDefault = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_icon_only_spacing_default);
        this.mHorizontalItemTextSpacingDefault = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_text_spacing_default);
        this.mHorizontalItemSpacingMin = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_spacing_min);
        this.mHorizontalItemIconSizeIconOnly = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_icon_size_icon_only);
        this.mHorizontalItemIconSizeWithText = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_icon_size_with_text);
        this.mHorizontalItemIconTitleGap = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_icon_title_gap);
        this.mItemTintList = context.getResources().getColorStateList(com.android.systemui.R.color.coui_popup_list_window_item_tint_selector, context.getTheme());
        this.mStateIconTintList = context.getResources().getColorStateList(com.android.systemui.R.color.coui_popup_list_window_item_status_icon_tint_selector, context.getTheme());
        this.mAlertColor = COUIContextUtil.getAttrColor(com.android.systemui.R.attr.couiColorError, com.android.systemui.R.color.coui_color_error, context);
        this.mDescriptionColor = COUIContextUtil.getAttrColor(com.android.systemui.R.attr.couiColorLabelSecondary, com.android.systemui.R.color.coui_color_secondary_neutral, context);
    }

    public static void configureMaskPath(COUIMaskEffectDrawable cOUIMaskEffectDrawable, View view) throws Resources.NotFoundException {
        float f;
        Context context = view.getContext();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_mask_margin_horizontal);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_vertical_mask_radius);
        int width = view.getWidth();
        int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        if (height == dimensionPixelSize2 * 2) {
            f = 1.0f;
        } else {
            if (COUIVersionUtil.getOSVersionCode() > 37) {
                dimensionPixelSize2 = context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_vertical_mask_radius_16_1);
            }
            f = 3.0f;
        }
        RectF rectF = new RectF(dimensionPixelSize, 0.0f, width - dimensionPixelSize, height);
        Path path = new Path();
        COUIShapePath.getSmoothRoundRectPath(path, rectF, dimensionPixelSize2, f);
        cOUIMaskEffectDrawable.setMaskPath(path);
    }

    public static boolean isHorizontalItem(PopupListItem popupListItem) {
        return popupListItem.getItemType() == 4;
    }

    public final int convertAdapterPositionToDataIndex(int i) {
        if (isDataIndex(i)) {
            return realPositionToDataIndex(i);
        }
        return -1;
    }

    public final int getHorizontalContainerWidth(View view) {
        if (view != null) {
            Object parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                int width = view2.getWidth();
                if (width <= 0) {
                    width = view2.getMeasuredWidth();
                }
                if (width > 0) {
                    return (width - view2.getPaddingStart()) - view2.getPaddingEnd();
                }
            }
        }
        RecyclerView recyclerView = this.mAttachedRecyclerView;
        if (recyclerView == null) {
            return 0;
        }
        int width2 = recyclerView.getWidth();
        if (width2 <= 0) {
            width2 = this.mAttachedRecyclerView.getMeasuredWidth();
        }
        if (width2 > 0) {
            return (width2 - this.mAttachedRecyclerView.getPaddingStart()) - this.mAttachedRecyclerView.getPaddingEnd();
        }
        return 0;
    }

    public final PopupListItem getItem(int i) {
        int iRealPositionToDataIndex;
        if (this.mMenuItemList != null && isDataIndex(i) && (iRealPositionToDataIndex = realPositionToDataIndex(i)) >= 0 && iRealPositionToDataIndex < this.mMenuItemList.size()) {
            return (PopupListItem) this.mMenuItemList.get(iRealPositionToDataIndex);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List list = this.mMenuItemList;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        Set set = this.mGroupSets;
        if (set == null || set.isEmpty()) {
            int i = 0;
            int i2 = 0;
            boolean z = false;
            boolean z2 = false;
            for (int i3 = 0; i3 < this.mMenuItemList.size(); i3++) {
                PopupListItem popupListItem = (PopupListItem) this.mMenuItemList.get(i3);
                if (popupListItem != null) {
                    if (isHorizontalItem(popupListItem)) {
                        i++;
                        z = true;
                        z2 = true;
                    } else {
                        if (z && z2) {
                            i2++;
                            z = false;
                        }
                        i++;
                        z2 = false;
                    }
                }
            }
            return i + i2;
        }
        int i4 = 0;
        int i5 = 0;
        boolean z3 = false;
        boolean z4 = false;
        for (int i6 = 0; i6 < this.mMenuItemList.size(); i6++) {
            PopupListItem popupListItem2 = (PopupListItem) this.mMenuItemList.get(i6);
            if (popupListItem2 != null) {
                if (isHorizontalItem(popupListItem2)) {
                    i4++;
                    z3 = true;
                    z4 = true;
                } else {
                    if (z3 && z4) {
                        i5++;
                        z3 = false;
                    }
                    if (this.mGroupSets.contains(Integer.valueOf(i6)) && i6 > 0) {
                        i5++;
                    }
                    i4++;
                    z4 = false;
                }
            }
        }
        return i4 + i5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.mMenuItemList == null) {
            ChildHelper$$ExternalSyntheticOutline0.m(i, "getItemViewType: position=", ", list is null", "MixedPopupListAdapter");
            return 1;
        }
        if (!isDataIndex(i)) {
            return 4;
        }
        int iRealPositionToDataIndex = realPositionToDataIndex(i);
        if (iRealPositionToDataIndex >= this.mMenuItemList.size()) {
            Log.w("MixedPopupListAdapter", MutableVectorKt$$ExternalSyntheticOutline0.m("getItemViewType: position=", i, iRealPositionToDataIndex, ", dataIndex=", " out of bounds"));
            return 1;
        }
        PopupListItem popupListItem = (PopupListItem) this.mMenuItemList.get(iRealPositionToDataIndex);
        if (popupListItem == null) {
            ChildHelper$$ExternalSyntheticOutline0.m(i, "getItemViewType: position=", ", item is null", "MixedPopupListAdapter");
            return 1;
        }
        int itemType = popupListItem.getItemType();
        if (itemType == 4) {
            return 0;
        }
        if (itemType == 2) {
            return 5;
        }
        return itemType == 3 ? 2 : 1;
    }

    public List<PopupListItem> getMenuItemList() {
        return this.mMenuItemList;
    }

    public final int getTintColorByState(ColorStateList colorStateList, PopupListItem popupListItem, boolean z) {
        if (!popupListItem.mIsEnable) {
            return colorStateList.getColorForState(STATE_DISABLED, com.android.systemui.R.color.coui_color_error);
        }
        if (popupListItem.getItemType() != 0) {
            return popupListItem.getItemType() == 1 ? this.mAlertColor : colorStateList.getDefaultColor();
        }
        int[] iArr = STATE_SELECTED;
        if ((!z || popupListItem.getGroupState() == 0) && !popupListItem.mIsChecked) {
            return colorStateList.getDefaultColor();
        }
        return colorStateList.getColorForState(iArr, com.android.systemui.R.color.coui_color_error);
    }

    public final boolean isDataIndex(int i) {
        List list = this.mMenuItemList;
        if (list != null && !list.isEmpty()) {
            Set set = this.mGroupSets;
            if (set == null || set.isEmpty()) {
                boolean z = false;
                int i2 = 0;
                int i3 = 0;
                boolean z2 = false;
                for (int i4 = 0; i4 < this.mMenuItemList.size(); i4++) {
                    PopupListItem popupListItem = (PopupListItem) this.mMenuItemList.get(i4);
                    if (popupListItem != null) {
                        if (!isHorizontalItem(popupListItem)) {
                            if (z && z2) {
                                if (i2 + i3 == i) {
                                    break;
                                }
                                i3++;
                                z = false;
                            }
                            if (i2 + i3 == i) {
                                return true;
                            }
                            i2++;
                            z2 = false;
                        } else {
                            if (i2 + i3 == i) {
                                return true;
                            }
                            i2++;
                            z = true;
                            z2 = true;
                        }
                    }
                }
            } else {
                boolean z3 = false;
                int i5 = 0;
                int i6 = 0;
                boolean z4 = false;
                for (int i7 = 0; i7 < this.mMenuItemList.size(); i7++) {
                    PopupListItem popupListItem2 = (PopupListItem) this.mMenuItemList.get(i7);
                    if (popupListItem2 != null) {
                        if (!isHorizontalItem(popupListItem2)) {
                            if (z3 && z4) {
                                if (i5 + i6 == i) {
                                    break;
                                }
                                i6++;
                                z3 = false;
                            }
                            if (this.mGroupSets.contains(Integer.valueOf(i7)) && i7 > 0) {
                                if (i5 + i6 == i) {
                                    break;
                                }
                                i6++;
                            }
                            if (i5 + i6 == i) {
                                return true;
                            }
                            i5++;
                            z4 = false;
                        } else {
                            if (i5 + i6 == i) {
                                return true;
                            }
                            i5++;
                            z3 = true;
                            z4 = true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.mAttachedRecyclerView = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        int i3;
        int i4;
        int iMax;
        List list;
        int iMax2;
        ViewGroup.LayoutParams layoutParams;
        int i5;
        if (this.mMenuItemList == null) {
            ChildHelper$$ExternalSyntheticOutline0.m(i, "onBindViewHolder: position=", ", list is null", "MixedPopupListAdapter");
            return;
        }
        if (viewHolder instanceof DividerViewHolder) {
            getItemViewType(i);
            new PopupListItem.Builder().build();
            DividerViewHolder dividerViewHolder = (DividerViewHolder) viewHolder;
            View view = dividerViewHolder.itemView;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            view.setImportantForAccessibility(2);
            dividerViewHolder.itemView.setForceDarkAllowed(false);
            MixedPopupListAdapter mixedPopupListAdapter = MixedPopupListAdapter.this;
            int i6 = mixedPopupListAdapter.mGroupDividerTotalHeight;
            int i7 = (i6 - mixedPopupListAdapter.mDefaultDividerHeight) / 2;
            int i8 = mixedPopupListAdapter.mDefaultDividerMarginHorizontal;
            dividerViewHolder.itemView.setLayoutParams(new RecyclerView.LayoutParams(-1, i6));
            dividerViewHolder.itemView.setBackground(new InsetDrawable((Drawable) new ColorDrawable(COUIContextUtil.getAttrColor(mixedPopupListAdapter.mContext, com.android.systemui.R.attr.couiColorDivider)), i8, i7, i8, i7));
            dividerViewHolder.itemView.setFocusable(false);
            dividerViewHolder.itemView.setClickable(false);
            return;
        }
        if (!isDataIndex(i)) {
            ChildHelper$$ExternalSyntheticOutline0.m(i, "onBindViewHolder: position=", " is not a data index", "MixedPopupListAdapter");
            return;
        }
        final int iRealPositionToDataIndex = realPositionToDataIndex(i);
        if (iRealPositionToDataIndex < 0 || iRealPositionToDataIndex >= this.mMenuItemList.size()) {
            Log.w("MixedPopupListAdapter", MutableVectorKt$$ExternalSyntheticOutline0.m("onBindViewHolder: position=", i, iRealPositionToDataIndex, ", dataIndex=", " out of bounds"));
            return;
        }
        PopupListItem popupListItem = (PopupListItem) this.mMenuItemList.get(iRealPositionToDataIndex);
        if (popupListItem == null) {
            ChildHelper$$ExternalSyntheticOutline0.m(i, "onBindViewHolder: position=", ", item is null", "MixedPopupListAdapter");
            return;
        }
        if (viewHolder instanceof HorizontalViewHolder) {
            HorizontalViewHolder horizontalViewHolder = (HorizontalViewHolder) viewHolder;
            VerticalViewHolder.AnonymousClass1 anonymousClass1 = horizontalViewHolder.mLayoutChangeListener;
            MixedPopupListAdapter mixedPopupListAdapter2 = MixedPopupListAdapter.this;
            horizontalViewHolder.mBoundItem = popupListItem;
            horizontalViewHolder.mBoundHasTitle = !TextUtils.isEmpty(popupListItem.getTitle());
            horizontalViewHolder.itemView.removeOnLayoutChangeListener(anonymousClass1);
            horizontalViewHolder.itemView.addOnLayoutChangeListener(anonymousClass1);
            boolean z = horizontalViewHolder.mBoundHasTitle;
            if (z) {
                horizontalViewHolder.mTitle.setTextAppearance(com.android.systemui.R.style.couiTextBodyXS);
            }
            if (z) {
                TextView textView = horizontalViewHolder.mTitle;
                List<PopupListItem> list2 = mixedPopupListAdapter2.mMenuItemList;
                if (list2 == null || textView == null) {
                    i4 = 2;
                    iMax = Math.max(mixedPopupListAdapter2.mHorizontalItemMinWidth, mixedPopupListAdapter2.mHorizontalItemMinWidthWithText);
                } else {
                    i4 = 2;
                    float fMax = 0.0f;
                    for (PopupListItem popupListItem2 : list2) {
                        if (popupListItem2 != null && popupListItem2.getItemType() == 4 && !TextUtils.isEmpty(popupListItem2.getTitle())) {
                            fMax = Math.max(fMax, textView.getPaint().measureText(popupListItem2.getTitle()));
                        }
                    }
                    int iCeil = (int) Math.ceil(fMax);
                    int i9 = mixedPopupListAdapter2.mHorizontalItemTextPaddingHorizontal * 2;
                    iMax = Math.max(Math.max(mixedPopupListAdapter2.mHorizontalItemMinWidth, mixedPopupListAdapter2.mHorizontalItemMinWidthWithText), Math.max(iCeil + i9, i9 + mixedPopupListAdapter2.mHorizontalItemIconSizeWithText));
                }
            } else {
                i4 = 2;
                iMax = 0;
            }
            View view2 = horizontalViewHolder.itemView;
            if (view2 != null && (list = mixedPopupListAdapter2.mMenuItemList) != null && iRealPositionToDataIndex >= 0 && iRealPositionToDataIndex < list.size()) {
                int i10 = 0;
                int i11 = -1;
                for (int i12 = 0; i12 < mixedPopupListAdapter2.mMenuItemList.size(); i12++) {
                    PopupListItem popupListItem3 = (PopupListItem) mixedPopupListAdapter2.mMenuItemList.get(i12);
                    if (popupListItem3 != null && popupListItem3.getItemType() == 4) {
                        if (i12 == iRealPositionToDataIndex) {
                            i11 = i10;
                        }
                        i10++;
                    }
                }
                if (i11 >= 0 && i10 > 0) {
                    int iMax3 = z ? mixedPopupListAdapter2.mHorizontalItemTextEdgeMargin : mixedPopupListAdapter2.mHorizontalItemIconOnlyEdgeMargin;
                    int i13 = z ? mixedPopupListAdapter2.mHorizontalItemTextSpacingDefault : mixedPopupListAdapter2.mHorizontalItemIconOnlySpacingDefault;
                    int i14 = mixedPopupListAdapter2.mHorizontalItemSpacingMin;
                    int horizontalContainerWidth = mixedPopupListAdapter2.getHorizontalContainerWidth(view2);
                    int iMax4 = i10 <= 1 ? 0 : i13;
                    if (i10 > 1 && horizontalContainerWidth > 0) {
                        int i15 = i10 - 1;
                        int i16 = (horizontalContainerWidth - (iMax3 * 2)) / i15;
                        int iMin = Math.min(i13, i16);
                        iMax4 = i16 >= i14 ? Math.max(i14, iMin) : Math.max(0, iMin);
                        iMax3 = Math.min(iMax3, Math.max(0, (horizontalContainerWidth - (i15 * iMax4)) / 2));
                    }
                    if (i10 == 1) {
                        iMax2 = iMax3;
                    } else {
                        int i17 = iMax3 * 2;
                        float f = i10;
                        int iRound = Math.round((((i10 - 1) * iMax4) + i17) / f);
                        iMax3 = Math.max(0, Math.round(((iMax3 * i10) - ((i17 - iMax4) * i11)) / f));
                        iMax2 = Math.max(0, iRound - iMax3);
                    }
                    int i18 = z ? mixedPopupListAdapter2.mHorizontalItemTextPaddingHorizontal : mixedPopupListAdapter2.mHorizontalItemIconOnlyPaddingHorizontal;
                    int i19 = z ? mixedPopupListAdapter2.mHorizontalItemTextPaddingVertical : 0;
                    view2.setPadding(i18, i19, i18, i19);
                    if (view2.getLayoutParams() instanceof RecyclerView.LayoutParams) {
                        layoutParams = view2.getLayoutParams();
                        i5 = -1;
                    } else {
                        i5 = -1;
                        layoutParams = new RecyclerView.LayoutParams(-1, -2);
                    }
                    RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = i5;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = z ? -2 : mixedPopupListAdapter2.mHorizontalItemIconOnlyHeight;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
                    layoutParams2.setMarginStart(iMax3);
                    layoutParams2.setMarginEnd(iMax2);
                    view2.setLayoutParams(layoutParams2);
                    if (z) {
                        view2.setMinimumWidth(Math.max(Math.max(mixedPopupListAdapter2.mHorizontalItemMinWidth, mixedPopupListAdapter2.mHorizontalItemMinWidthWithText), iMax));
                        view2.setMinimumHeight(mixedPopupListAdapter2.mHorizontalItemTextMinHeight);
                    } else {
                        view2.setMinimumWidth(mixedPopupListAdapter2.mHorizontalItemIconOnlyWidth);
                        view2.setMinimumHeight(mixedPopupListAdapter2.mHorizontalItemIconOnlyHeight);
                    }
                }
            }
            ViewGroup.LayoutParams layoutParams3 = horizontalViewHolder.mIcon.getLayoutParams();
            int i20 = z ? mixedPopupListAdapter2.mHorizontalItemIconSizeWithText : mixedPopupListAdapter2.mHorizontalItemIconSizeIconOnly;
            layoutParams3.width = i20;
            layoutParams3.height = i20;
            horizontalViewHolder.mIcon.setLayoutParams(layoutParams3);
            m8918$$Nest$msetIcon(mixedPopupListAdapter2, horizontalViewHolder.mIcon, popupListItem);
            TextView textView2 = horizontalViewHolder.mTitle;
            if (z) {
                m8919$$Nest$mupdateHorizontalTitleForceTwoLine(mixedPopupListAdapter2, textView2, horizontalViewHolder.itemView);
                TextView textView3 = horizontalViewHolder.mTitle;
                textView3.setTextAppearance(com.android.systemui.R.style.couiTextBodyXS);
                textView3.setText(popupListItem.getTitle());
                if (!TextUtils.isEmpty(popupListItem.getTitleContentDescription())) {
                    textView3.setContentDescription(popupListItem.getTitleContentDescription());
                }
                textView3.setMinLines(mixedPopupListAdapter2.mHorizontalTitleForceTwoLines ? i4 : 1);
                int i21 = i4;
                textView3.setMaxLines(i21);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                if ((i21 & popupListItem.getForceTint()) != 0) {
                    textView3.setTextColor(mixedPopupListAdapter2.getTintColorByState(mixedPopupListAdapter2.mItemTintList, popupListItem, false));
                } else if (popupListItem.getTitleColorList() != null) {
                    textView3.setTextColor(popupListItem.getTitleColorList());
                }
                textView3.setSelected(popupListItem.mIsChecked);
                textView3.setEnabled(popupListItem.mIsEnable);
                horizontalViewHolder.mTitle.setVisibility(0);
                ViewGroup.LayoutParams layoutParams4 = horizontalViewHolder.mTitle.getLayoutParams();
                if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = mixedPopupListAdapter2.mHorizontalItemIconTitleGap;
                }
            } else {
                textView2.setVisibility(8);
            }
            horizontalViewHolder.itemView.setEnabled(popupListItem.mIsEnable);
        } else if (viewHolder instanceof HeaderViewHolder) {
            HeaderViewHolder headerViewHolder = (HeaderViewHolder) viewHolder;
            MixedPopupListAdapter mixedPopupListAdapter3 = MixedPopupListAdapter.this;
            headerViewHolder.mTitle.setText(popupListItem.getTitle());
            if (!TextUtils.isEmpty(popupListItem.getTitleContentDescription())) {
                headerViewHolder.mTitle.setContentDescription(popupListItem.getTitleContentDescription());
            }
            boolean z2 = mixedPopupListAdapter3.mIsFixedFontSize;
            TextView textView4 = headerViewHolder.mTitle;
            if (z2) {
                textView4.setTextSize(1, 12.0f);
            } else {
                textView4.setTextSize(0, headerViewHolder.mBaseTitleTextSize);
                boolean z3 = mixedPopupListAdapter3.mIsAdaptiveFontSize;
                TextView textView5 = headerViewHolder.mTitle;
                if (z3) {
                    COUIChangeTextUtil.adaptFontSize(textView5, 4);
                } else {
                    COUIChangeTextUtil.adaptFontSize(textView5, 5);
                }
            }
            headerViewHolder.itemView.setClickable(false);
        } else if (viewHolder instanceof CustomViewHolder) {
            CustomViewHolder customViewHolder = (CustomViewHolder) viewHolder;
            View customItemView = popupListItem.getCustomItemView();
            if (customItemView == null) {
                Log.e("MixedPopupListAdapter", "CustomViewHolder: customItemView is null for MENU_ITEM_TYPE_CUSTOM item");
                customViewHolder.mContainer.removeAllViews();
                customViewHolder.mContainer.setEnabled(popupListItem.mIsEnable);
            } else {
                ViewParent parent = customItemView.getParent();
                FrameLayout frameLayout = customViewHolder.mContainer;
                if (parent == frameLayout) {
                    frameLayout.setEnabled(popupListItem.mIsEnable);
                } else {
                    ViewParent parent2 = customItemView.getParent();
                    if (parent2 instanceof ViewGroup) {
                        Log.w("MixedPopupListAdapter", "CustomViewHolder: customView already has a parent (" + parent2 + "). Make sure each PopupListItem owns a unique customView instance to avoid display artifacts.");
                        ((ViewGroup) parent2).removeView(customItemView);
                    }
                    customViewHolder.mContainer.removeAllViews();
                    customViewHolder.mContainer.addView(customItemView, new FrameLayout.LayoutParams(-1, -2));
                    customViewHolder.mContainer.setEnabled(popupListItem.mIsEnable);
                }
            }
        } else if (viewHolder instanceof VerticalViewHolder) {
            VerticalViewHolder verticalViewHolder = (VerticalViewHolder) viewHolder;
            VerticalViewHolder.AnonymousClass1 anonymousClass12 = verticalViewHolder.mLayoutChangeListener;
            verticalViewHolder.mBoundItem = popupListItem;
            verticalViewHolder.itemView.removeOnLayoutChangeListener(anonymousClass12);
            verticalViewHolder.itemView.addOnLayoutChangeListener(anonymousClass12);
            MixedPopupListAdapter mixedPopupListAdapter4 = MixedPopupListAdapter.this;
            View view3 = verticalViewHolder.itemView;
            if (view3 != null) {
                view3.setMinimumHeight(mixedPopupListAdapter4.mPopupListItemMinHeight);
                view3.setPadding(view3.getPaddingStart(), mixedPopupListAdapter4.mPopupListItemPaddingVertical, view3.getPaddingEnd(), mixedPopupListAdapter4.mPopupListItemPaddingVertical);
            }
            m8918$$Nest$msetIcon(mixedPopupListAdapter4, verticalViewHolder.mIcon, popupListItem);
            TextView textView6 = verticalViewHolder.mTitle;
            boolean zIsEmpty = TextUtils.isEmpty(popupListItem.getDescription());
            textView6.setTextAppearance(com.android.systemui.R.style.couiTextBodyL);
            if (popupListItem.getGroupState() == 2 && iRealPositionToDataIndex == 0) {
                textView6.setTypeface(MEDIUM_TYPEFACE);
            } else {
                textView6.setTypeface(null);
            }
            textView6.setText(popupListItem.getTitle());
            if (!TextUtils.isEmpty(popupListItem.getTitleContentDescription())) {
                textView6.setContentDescription(popupListItem.getTitleContentDescription());
            }
            if (mixedPopupListAdapter4.mIsFixedFontSize) {
                textView6.setTextSize(1, 16.0f);
            } else if (mixedPopupListAdapter4.mIsAdaptiveFontSize) {
                COUIChangeTextUtil.adaptFontSize(textView6, 4);
            } else {
                COUIChangeTextUtil.adaptFontSize(textView6, 5);
            }
            if (zIsEmpty) {
                i2 = 2;
                textView6.setMaxLines(3);
            } else {
                i2 = 2;
                textView6.setMaxLines(2);
            }
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView6.setEllipsize(truncateAt);
            if ((popupListItem.getForceTint() & i2) != 0) {
                textView6.setTextColor(mixedPopupListAdapter4.getTintColorByState(mixedPopupListAdapter4.mItemTintList, popupListItem, false));
            } else if (popupListItem.getTitleColorList() != null) {
                textView6.setTextColor(popupListItem.getTitleColorList());
            }
            textView6.setSelected(popupListItem.mIsChecked);
            textView6.setEnabled(popupListItem.mIsEnable);
            TextView textView7 = verticalViewHolder.mDescription;
            if (TextUtils.isEmpty(popupListItem.getDescription())) {
                textView7.setVisibility(8);
            } else {
                textView7.setVisibility(0);
                textView7.setTextAppearance(com.android.systemui.R.style.couiTextBodyXS);
                textView7.setText(popupListItem.getDescription());
                if (mixedPopupListAdapter4.mIsFixedFontSize) {
                    textView7.setTextSize(1, 12.0f);
                } else if (mixedPopupListAdapter4.mIsAdaptiveFontSize) {
                    COUIChangeTextUtil.adaptFontSize(textView7, 4);
                }
                textView7.setTextColor(mixedPopupListAdapter4.mDescriptionColor);
                textView7.setMaxLines(2);
                textView7.setEllipsize(truncateAt);
                if (!TextUtils.isEmpty(popupListItem.getDescriptionContentDescription())) {
                    textView7.setContentDescription(popupListItem.getDescriptionContentDescription());
                }
            }
            boolean z4 = popupListItem.getHintType() != -1;
            boolean z5 = popupListItem.getStateIcon() != null || popupListItem.getStateIconId() != 0 || popupListItem.hasSubMenu() || (popupListItem.getStateIcon() == null && popupListItem.getStateIconId() == 0 && popupListItem.mIsChecked);
            if (z4 || z5) {
                verticalViewHolder.mTitleEndGap.setVisibility(4);
                if (z4 && z5) {
                    verticalViewHolder.mHintEndGap.setVisibility(4);
                    i3 = 8;
                } else {
                    i3 = 8;
                    verticalViewHolder.mHintEndGap.setVisibility(8);
                }
            } else {
                i3 = 8;
                verticalViewHolder.mTitleEndGap.setVisibility(8);
            }
            LinearLayout linearLayout = verticalViewHolder.mHintLayout;
            if (popupListItem.mIsEnable) {
                linearLayout.setVisibility(0);
            } else {
                linearLayout.setVisibility(i3);
            }
            linearLayout.removeAllViews();
            if (popupListItem.getHintType() == 0) {
                COUIHintRedDot cOUIHintRedDot = new COUIHintRedDot(mixedPopupListAdapter4.mContext, null, com.android.systemui.R.style.Widget_COUI_COUIHintRedDot_Small);
                if (TextUtils.isEmpty(popupListItem.getRedDotText())) {
                    cOUIHintRedDot.setPointNumber(popupListItem.getRedDotAmount());
                    int redDotAmount = popupListItem.getRedDotAmount();
                    if (redDotAmount == -1) {
                        cOUIHintRedDot.setPointMode(0);
                    } else if (redDotAmount != 0) {
                        cOUIHintRedDot.setPointMode(2);
                    } else {
                        cOUIHintRedDot.setPointMode(1);
                    }
                    linearLayout.addView(cOUIHintRedDot, new ViewGroup.LayoutParams(-2, -2));
                } else {
                    cOUIHintRedDot.setPointMode(2);
                    cOUIHintRedDot.setPointText(popupListItem.getRedDotText());
                }
                linearLayout.addView(cOUIHintRedDot, new ViewGroup.LayoutParams(-2, -2));
            } else if (popupListItem.getHintType() == 1 && popupListItem.getCustomHintView() != null) {
                ViewParent parent3 = popupListItem.getCustomHintView().getParent();
                if (parent3 instanceof ViewGroup) {
                    ((ViewGroup) parent3).removeView(popupListItem.getCustomHintView());
                }
                linearLayout.addView(popupListItem.getCustomHintView());
            }
            CheckBox checkBox = verticalViewHolder.mCheckbox;
            if (popupListItem.getStateIcon() != null || popupListItem.getStateIconId() != 0 || popupListItem.hasSubMenu() || popupListItem.mIsChecked) {
                checkBox.setVisibility(0);
                Drawable drawable = DEFAULT_TRANSPARENT_HOLDER;
                if (popupListItem.hasSubMenu()) {
                    Resources resources = mixedPopupListAdapter4.mContext.getResources();
                    Resources.Theme theme = mixedPopupListAdapter4.mContext.getTheme();
                    ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
                    drawable = resources.getDrawable(com.android.systemui.R.drawable.coui_list_expandable_indicator, theme);
                    ColorStateList colorStateList = mixedPopupListAdapter4.mStateIconTintList;
                    if (drawable != null) {
                        drawable.setTint(mixedPopupListAdapter4.getTintColorByState(colorStateList, popupListItem, true));
                    }
                } else {
                    if (popupListItem.getStateIcon() != null) {
                        drawable = popupListItem.getStateIcon();
                    } else if (popupListItem.getStateIconId() != 0) {
                        Resources resources2 = mixedPopupListAdapter4.mContext.getResources();
                        int stateIconId = popupListItem.getStateIconId();
                        Resources.Theme theme2 = mixedPopupListAdapter4.mContext.getTheme();
                        ThreadLocal threadLocal2 = ResourcesCompat.sTempTypedValue;
                        drawable = resources2.getDrawable(stateIconId, theme2);
                    } else if (popupListItem.mIsChecked) {
                        Resources resources3 = mixedPopupListAdapter4.mContext.getResources();
                        Resources.Theme theme3 = mixedPopupListAdapter4.mContext.getTheme();
                        ThreadLocal threadLocal3 = ResourcesCompat.sTempTypedValue;
                        drawable = resources3.getDrawable(com.android.systemui.R.drawable.coui_menu_ic_checkbox, theme3);
                    }
                    if ((popupListItem.getForceTint() & 4) != 0) {
                        ColorStateList colorStateList2 = mixedPopupListAdapter4.mStateIconTintList;
                        if (drawable != null) {
                            drawable.setTint(mixedPopupListAdapter4.getTintColorByState(colorStateList2, popupListItem, true));
                        }
                    }
                }
                checkBox.setButtonDrawable(drawable);
                checkBox.setChecked(popupListItem.mIsChecked);
            } else {
                checkBox.setVisibility(8);
            }
            checkBox.setEnabled(popupListItem.mIsEnable);
            verticalViewHolder.itemView.setEnabled(popupListItem.mIsEnable);
        }
        View view4 = viewHolder.itemView;
        MixedPopupListAdapter$$ExternalSyntheticLambda0 mixedPopupListAdapter$$ExternalSyntheticLambda0 = new MixedPopupListAdapter$$ExternalSyntheticLambda0();
        mixedPopupListAdapter$$ExternalSyntheticLambda0.f$0 = this;
        mixedPopupListAdapter$$ExternalSyntheticLambda0.f$1 = iRealPositionToDataIndex;
        mixedPopupListAdapter$$ExternalSyntheticLambda0.f$2 = popupListItem;
        VarHandle.storeStoreFence();
        view4.setOnClickListener(mixedPopupListAdapter$$ExternalSyntheticLambda0);
        if (popupListItem.hasSubMenu()) {
            viewHolder.itemView.setOnLongClickListener(null);
            viewHolder.itemView.setOnTouchListener(null);
        } else {
            AdapterView.OnItemLongClickListener onItemLongClickListener = this.mOnItemLongClickListener;
            View view5 = viewHolder.itemView;
            if (onItemLongClickListener != null) {
                MixedPopupListAdapter$$ExternalSyntheticLambda1 mixedPopupListAdapter$$ExternalSyntheticLambda1 = new MixedPopupListAdapter$$ExternalSyntheticLambda1();
                mixedPopupListAdapter$$ExternalSyntheticLambda1.f$0 = this;
                mixedPopupListAdapter$$ExternalSyntheticLambda1.f$1 = iRealPositionToDataIndex;
                mixedPopupListAdapter$$ExternalSyntheticLambda1.f$2 = popupListItem;
                VarHandle.storeStoreFence();
                view5.setOnLongClickListener(mixedPopupListAdapter$$ExternalSyntheticLambda1);
                viewHolder.itemView.setOnTouchListener(null);
            } else {
                view5.setOnLongClickListener(null);
                viewHolder.itemView.setOnTouchListener(null);
            }
        }
        if ((viewHolder instanceof HorizontalViewHolder) || (viewHolder instanceof VerticalViewHolder) || (viewHolder instanceof HeaderViewHolder) || (viewHolder instanceof CustomViewHolder)) {
            viewHolder.itemView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.coui.appcompat.poplist.MixedPopupListAdapter.2
                /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
                @Override // android.view.View.AccessibilityDelegate
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onInitializeAccessibilityNodeInfo(android.view.View r6, android.view.accessibility.AccessibilityNodeInfo r7) {
                    /*
                        Method dump skipped, instructions count: 297
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.poplist.MixedPopupListAdapter.AnonymousClass2.onInitializeAccessibilityNodeInfo(android.view.View, android.view.accessibility.AccessibilityNodeInfo):void");
                }

                @Override // android.view.View.AccessibilityDelegate
                public final boolean performAccessibilityAction(View view6, int i22, Bundle bundle) {
                    List list3;
                    int i23;
                    PopupListItem popupListItem4;
                    if (i22 != 16) {
                        return super.performAccessibilityAction(view6, i22, bundle);
                    }
                    MixedPopupListAdapter mixedPopupListAdapter5 = MixedPopupListAdapter.this;
                    if (mixedPopupListAdapter5.mOnItemClickListener == null || (list3 = mixedPopupListAdapter5.mMenuItemList) == null || (i23 = iRealPositionToDataIndex) < 0 || i23 >= list3.size() || (popupListItem4 = (PopupListItem) MixedPopupListAdapter.this.mMenuItemList.get(iRealPositionToDataIndex)) == null) {
                        return false;
                    }
                    MixedPopupListAdapter.this.mOnItemClickListener.onItemClick(null, view6, iRealPositionToDataIndex, popupListItem4.getId());
                    return true;
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        if (i == 0) {
            return new HorizontalViewHolder(layoutInflaterFrom.inflate(com.android.systemui.R.layout.coui_popup_list_window_horizontal_item, viewGroup, false));
        }
        if (i == 2) {
            return new HeaderViewHolder(layoutInflaterFrom.inflate(com.android.systemui.R.layout.coui_popup_list_window_header_item, viewGroup, false));
        }
        if (i == 3 || i == 4) {
            View view = new View(viewGroup.getContext());
            view.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            return new DividerViewHolder(view);
        }
        if (i != 5) {
            return new VerticalViewHolder(layoutInflaterFrom.inflate(com.android.systemui.R.layout.coui_popup_list_window_item, viewGroup, false));
        }
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        CustomViewHolder customViewHolder = new CustomViewHolder(frameLayout);
        customViewHolder.mContainer = frameLayout;
        frameLayout.setClickable(true);
        frameLayout.setFocusable(true);
        frameLayout.setFocusableInTouchMode(false);
        frameLayout.setDefaultFocusHighlightEnabled(false);
        VarHandle.storeStoreFence();
        return customViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        if (this.mAttachedRecyclerView == recyclerView) {
            this.mAttachedRecyclerView = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
        if (viewHolder instanceof HorizontalViewHolder) {
            HorizontalViewHolder horizontalViewHolder = (HorizontalViewHolder) viewHolder;
            horizontalViewHolder.itemView.removeOnLayoutChangeListener(horizontalViewHolder.mLayoutChangeListener);
        } else if (viewHolder instanceof VerticalViewHolder) {
            VerticalViewHolder verticalViewHolder = (VerticalViewHolder) viewHolder;
            verticalViewHolder.itemView.removeOnLayoutChangeListener(verticalViewHolder.mLayoutChangeListener);
        }
    }

    public final int realPositionToDataIndex(int i) {
        List list = this.mMenuItemList;
        if (list == null || list.isEmpty()) {
            return -1;
        }
        Set set = this.mGroupSets;
        if (set == null || set.isEmpty()) {
            boolean z = false;
            int i2 = 0;
            int i3 = 0;
            boolean z2 = false;
            for (int i4 = 0; i4 < this.mMenuItemList.size(); i4++) {
                PopupListItem popupListItem = (PopupListItem) this.mMenuItemList.get(i4);
                if (popupListItem != null) {
                    if (!isHorizontalItem(popupListItem)) {
                        if (z && z2) {
                            if (i2 + i3 == i) {
                                return -1;
                            }
                            i3++;
                            z = false;
                        }
                        if (i2 + i3 == i) {
                            return i4;
                        }
                        i2++;
                        z2 = false;
                    } else {
                        if (i2 + i3 == i) {
                            return i4;
                        }
                        i2++;
                        z = true;
                        z2 = true;
                    }
                }
            }
            return -1;
        }
        boolean z3 = false;
        int i5 = 0;
        int i6 = 0;
        boolean z4 = false;
        for (int i7 = 0; i7 < this.mMenuItemList.size(); i7++) {
            PopupListItem popupListItem2 = (PopupListItem) this.mMenuItemList.get(i7);
            if (popupListItem2 != null) {
                if (!isHorizontalItem(popupListItem2)) {
                    if (z3 && z4) {
                        if (i5 + i6 == i) {
                            return -1;
                        }
                        i6++;
                        z3 = false;
                    }
                    if (this.mGroupSets.contains(Integer.valueOf(i7)) && i7 > 0) {
                        if (i5 + i6 == i) {
                            return -1;
                        }
                        i6++;
                    }
                    if (i5 + i6 == i) {
                        return i7;
                    }
                    i5++;
                    z4 = false;
                } else {
                    if (i5 + i6 == i) {
                        return i7;
                    }
                    i5++;
                    z3 = true;
                    z4 = true;
                }
            }
        }
        return -1;
    }

    public void setAdapterFontSize(boolean z) {
        this.mIsAdaptiveFontSize = z;
    }

    public void setGroupSets(Set<Integer> set) {
        this.mGroupSets = set;
    }

    public void setIsFixedFontSize(boolean z) {
        this.mIsFixedFontSize = z;
    }

    public void setItemList(List<PopupListItem> list) {
        if (list == null) {
            this.mMenuItemList = null;
            Log.w("MixedPopupListAdapter", "setItemList: itemList is null");
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        int size = arrayList.size();
        int i = 0;
        boolean z = false;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            PopupListItem popupListItem = (PopupListItem) obj;
            if (popupListItem != null && popupListItem.getItemType() == 4) {
                i++;
                if (!TextUtils.isEmpty(popupListItem.getTitle())) {
                    z = true;
                }
            }
        }
        if (i > 0) {
            int i3 = z ? 3 : 5;
            if (i > i3) {
                StringBuilder sb = new StringBuilder("setItemList: Horizontal items exceed limit! type=");
                ConstraintWidget$$ExternalSyntheticOutline0.m(i, z ? "with text" : "icon-only", ", count=", ", limit=", sb);
                Log.w("MixedPopupListAdapter", TimerSpan$$ExternalSyntheticOutline0.m(i3, i3, ", only first ", " items will be displayed", sb));
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayList.size();
                int i4 = 0;
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    PopupListItem popupListItem2 = (PopupListItem) obj2;
                    if (popupListItem2 == null || popupListItem2.getItemType() != 4) {
                        arrayList2.add(popupListItem2);
                    } else if (i4 < i3) {
                        arrayList2.add(popupListItem2);
                        i4++;
                    } else {
                        Log.w("MixedPopupListAdapter", "setItemList: Removing excess horizontal item: " + popupListItem2.getTitle());
                    }
                }
                arrayList = arrayList2;
            }
        }
        this.mMenuItemList = arrayList;
        this.mHorizontalItemCount = i;
        this.mHorizontalHasText = z;
        this.mHorizontalTitleForceTwoLines = false;
        this.mHorizontalTitleForceTwoLinesComputed = false;
        this.mPrivateFlags = 0;
        for (int i6 = 0; i6 < this.mMenuItemList.size(); i6++) {
            PopupListItem popupListItem3 = (PopupListItem) this.mMenuItemList.get(i6);
            if (popupListItem3 == null) {
                ChildHelper$$ExternalSyntheticOutline0.m(i6, "setItemList: index=", ", item is null", "MixedPopupListAdapter");
            } else {
                if (popupListItem3.getTitle() != null) {
                    popupListItem3.getTitle();
                }
                popupListItem3.getItemType();
                if (popupListItem3.getIconId() != 0 || popupListItem3.getIcon() != null) {
                    this.mPrivateFlags |= 1;
                }
                if (!TextUtils.isEmpty(popupListItem3.getDescription())) {
                    this.mPrivateFlags |= 2;
                }
                if (popupListItem3.getHintType() != -1) {
                    this.mPrivateFlags |= 4;
                }
                if (popupListItem3.getStateIconId() != 0 || popupListItem3.getStateIcon() != null) {
                    this.mPrivateFlags |= 8;
                }
                if (popupListItem3.hasSubMenu()) {
                    this.mPrivateFlags |= 16;
                }
            }
        }
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.mOnItemClickListener = onItemClickListener;
    }

    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.mOnItemLongClickListener = onItemLongClickListener;
    }

    public void setSharedBackground(ListItemMaskEffectDrawable listItemMaskEffectDrawable) {
        this.mSharedDrawable = listItemMaskEffectDrawable;
    }
}
