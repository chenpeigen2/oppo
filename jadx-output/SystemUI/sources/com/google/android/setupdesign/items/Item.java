package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupdesign.R$styleable;
import com.google.android.setupdesign.span.LinkSpan;
import com.google.android.setupdesign.util.ItemStyler;
import com.google.android.setupdesign.util.LayoutStyler;
import com.google.android.setupdesign.util.PartnerStyleHelper;
import com.google.android.setupdesign.util.TextViewPartnerStyler;
import com.google.android.setupdesign.view.RichTextView;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class Item extends AbstractItem implements LinkSpan.OnLinkClickListener {
    public CharSequence contentDescription;
    public boolean enabled;
    public ItemStyler.FocusIndicatorShape focusIndicatorShape;
    public Drawable icon;
    public int iconGravity;
    public int iconTint;
    public Boolean isClickable;
    public boolean isRecyclable;
    public int layoutRes;
    public CharSequence stateDescription;
    public CharSequence summary;
    public CharSequence title;
    public int titleColor;
    public boolean visible;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnItemTextLinkClickListener {
    }

    public Item(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isRecyclable = true;
        this.enabled = true;
        this.visible = true;
        this.iconTint = 0;
        this.titleColor = 0;
        this.iconGravity = 16;
        this.focusIndicatorShape = ItemStyler.FocusIndicatorShape.RECTANGLE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudItem);
        this.enabled = typedArrayObtainStyledAttributes.getBoolean(1, true);
        this.icon = typedArrayObtainStyledAttributes.getDrawable(0);
        this.title = typedArrayObtainStyledAttributes.getText(4);
        this.summary = typedArrayObtainStyledAttributes.getText(5);
        this.contentDescription = typedArrayObtainStyledAttributes.getText(6);
        this.layoutRes = typedArrayObtainStyledAttributes.getResourceId(2, getDefaultLayoutResource());
        this.visible = typedArrayObtainStyledAttributes.getBoolean(3, true);
        this.iconTint = typedArrayObtainStyledAttributes.getColor(8, 0);
        this.iconGravity = typedArrayObtainStyledAttributes.getInt(7, 16);
        this.isRecyclable = typedArrayObtainStyledAttributes.getBoolean(9, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public Boolean getClickable() {
        return this.isClickable;
    }

    public CharSequence getContentDescription() {
        return this.contentDescription;
    }

    @Override // com.google.android.setupdesign.items.AbstractItem, com.google.android.setupdesign.items.AbstractItemHierarchy, com.google.android.setupdesign.items.ItemHierarchy
    public int getCount() {
        return this.visible ? 1 : 0;
    }

    public int getDefaultLayoutResource() {
        return R.layout.sud_items_default;
    }

    public Drawable getIcon() {
        return this.icon;
    }

    public int getIconGravity() {
        return this.iconGravity;
    }

    public int getIconTint() {
        return this.iconTint;
    }

    @Override // com.google.android.setupdesign.items.AbstractItem, com.google.android.setupdesign.items.IItem
    public int getLayoutResource() {
        return this.layoutRes;
    }

    public CharSequence getStateDescription() {
        return this.stateDescription;
    }

    public CharSequence getSummary() {
        return this.summary;
    }

    public CharSequence getTitle() {
        return this.title;
    }

    public int getTitleColor() {
        return this.titleColor;
    }

    @Override // com.google.android.setupdesign.items.AbstractItemHierarchy
    public int getViewId() {
        return getId();
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    @Override // com.google.android.setupdesign.items.IItem
    public final boolean isRecyclable() {
        return this.isRecyclable;
    }

    public void onBindView(View view) {
        String string;
        TextView textView = (TextView) view.findViewById(R.id.sud_items_title);
        textView.setText(getTitle());
        Boolean bool = this.isClickable;
        if (bool != null) {
            view.setClickable(bool.booleanValue());
        }
        TextView textView2 = (TextView) view.findViewById(R.id.sud_items_summary);
        CharSequence summary = getSummary();
        if (summary == null || summary.length() <= 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(summary);
            if (textView2 instanceof RichTextView) {
                ((RichTextView) textView2).setOnLinkClickListener(this);
            }
            textView2.setVisibility(0);
        }
        view.setContentDescription(getContentDescription());
        view.setStateDescription(this.stateDescription);
        View viewFindViewById = view.findViewById(R.id.sud_items_icon_container);
        Drawable icon = getIcon();
        if (icon != null) {
            ImageView imageView = (ImageView) view.findViewById(R.id.sud_items_icon);
            imageView.setImageDrawable(null);
            imageView.setImageState(icon.getState(), false);
            imageView.setImageLevel(icon.getLevel());
            imageView.setImageDrawable(icon);
            int i = this.iconTint;
            if (i != 0) {
                imageView.setColorFilter(i);
            } else {
                imageView.clearColorFilter();
            }
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams).gravity = this.iconGravity;
            }
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
        int i2 = this.titleColor;
        if (i2 != 0) {
            textView.setTextColor(i2);
        }
        view.setId(getViewId());
        if (!(this instanceof ExpandableSwitchItem) && view.getId() != R.id.sud_layout_header && !PartnerConfigHelper.isGlifExpressiveEnabled(view.getContext())) {
            LayoutStyler.applyPartnerCustomizationLayoutPaddingStyle(view);
        }
        Logger logger = ItemStyler.LOG;
        if (PartnerStyleHelper.shouldApplyPartnerHeavyThemeResource(view)) {
            TextView textView3 = (TextView) view.findViewById(R.id.sud_items_title);
            if (PartnerStyleHelper.shouldApplyPartnerHeavyThemeResource(textView3)) {
                Context context = textView3.getContext();
                TextViewPartnerStyler.applyPartnerCustomizationStyle(textView3, new TextViewPartnerStyler.TextPartnerConfigs(null, null, PartnerConfig.CONFIG_ITEMS_TITLE_TEXT_SIZE, PartnerConfig.CONFIG_ITEMS_TITLE_FONT_FAMILY, null, null, null, null, PartnerStyleHelper.getLayoutGravity(textView3.getContext())));
                if (PartnerConfigHelper.isGlifExpressiveEnabled(context)) {
                    PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(context);
                    PartnerConfig partnerConfig = PartnerConfig.CONFIG_ITEMS_TITLE_FONT_VARIATION_SETTINGS;
                    if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig) && (string = PartnerConfigHelper.get(context).getString(context, partnerConfig)) != null && !string.isEmpty()) {
                        try {
                            textView3.setFontVariationSettings(string);
                        } catch (IllegalArgumentException e) {
                            ItemStyler.LOG.e("Failed to set font variation settings: ".concat(string), e);
                        }
                    }
                }
            }
            TextView textView4 = (TextView) view.findViewById(R.id.sud_items_summary);
            if (textView4.getVisibility() == 8 && (view instanceof LinearLayout)) {
                ((LinearLayout) view).setGravity(16);
            }
            if (PartnerStyleHelper.shouldApplyPartnerHeavyThemeResource(textView4)) {
                TextViewPartnerStyler.applyPartnerCustomizationStyle(textView4, new TextViewPartnerStyler.TextPartnerConfigs(null, null, PartnerConfig.CONFIG_ITEMS_SUMMARY_TEXT_SIZE, PartnerConfig.CONFIG_ITEMS_SUMMARY_FONT_FAMILY, null, null, PartnerConfig.CONFIG_ITEMS_SUMMARY_MARGIN_TOP, null, PartnerStyleHelper.getLayoutGravity(textView4.getContext())));
            }
            ItemStyler.applyPartnerCustomizationItemViewLayoutStyle(view);
            ItemStyler.applyPartnerCustomizationItemViewBackgroundColor(view);
        }
        ItemStyler.applyPartnerCustomizationItemViewBackgroundColor(view);
        if (isGroupDivider()) {
            return;
        }
        ItemStyler.applyFocusRingDrawable(view.getContext(), view, this.focusIndicatorShape);
    }

    @Override // com.google.android.setupdesign.span.LinkSpan.OnLinkClickListener
    public final boolean onLinkClick(LinkSpan linkSpan) {
        return false;
    }

    public void setClickable(Boolean bool) {
        this.isClickable = bool;
    }

    public void setContentDescription(CharSequence charSequence) {
        this.contentDescription = charSequence;
        notifyItemChanged();
    }

    public void setEnabled(boolean z) {
        if (this.enabled == z) {
            return;
        }
        this.enabled = z;
        notifyItemChanged();
    }

    public void setFocusIndicatorShape(ItemStyler.FocusIndicatorShape focusIndicatorShape) {
        this.focusIndicatorShape = focusIndicatorShape;
    }

    public void setIcon(Drawable drawable) {
        this.icon = drawable;
        notifyItemChanged();
    }

    public void setIconGravity(int i) {
        this.iconGravity = i;
    }

    public void setIconTint(int i) {
        this.iconTint = i;
    }

    public void setLayoutResource(int i) {
        this.layoutRes = i;
        notifyItemChanged();
    }

    public void setOnItemTextLinkClickListener(OnItemTextLinkClickListener onItemTextLinkClickListener) {
    }

    public void setRecyclable(boolean z) {
        this.isRecyclable = z;
    }

    public void setStateDescription(CharSequence charSequence) {
        this.stateDescription = charSequence;
        notifyItemChanged();
    }

    public void setSummary(CharSequence charSequence) {
        this.summary = charSequence;
        notifyItemChanged();
    }

    public void setTitle(CharSequence charSequence) {
        this.title = charSequence;
        notifyItemChanged();
    }

    public void setTitleColor(int i) {
        this.titleColor = i;
    }

    public void setVisible(boolean z) {
        if (this.visible == z) {
            return;
        }
        this.visible = z;
        if (z) {
            notifyItemRangeInserted(0, 1);
        } else {
            notifyItemRangeRemoved(0, 1);
        }
    }

    public Item() {
        this.observers = new ArrayList();
        this.id = -1;
        this.isRecyclable = true;
        this.enabled = true;
        this.visible = true;
        this.iconTint = 0;
        this.titleColor = 0;
        this.iconGravity = 16;
        this.focusIndicatorShape = ItemStyler.FocusIndicatorShape.RECTANGLE;
        this.layoutRes = getDefaultLayoutResource();
    }
}
