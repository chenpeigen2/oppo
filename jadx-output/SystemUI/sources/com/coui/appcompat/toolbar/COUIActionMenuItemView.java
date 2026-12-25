package com.coui.appcompat.toolbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.MenuItemImpl;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialBlurEffect;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.coui.appcompat.toolbar.COUIToolbar;
import java.lang.reflect.Field;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@SuppressLint({"RestrictedApi"})
/* loaded from: classes4.dex */
public class COUIActionMenuItemView extends ActionMenuItemView {
    private static final String TAG = "COUIActionMenuItem";
    private ToolbarMaterialEffectDelegate mEffectDelegate;
    private int mIconMenuMinHeight;
    private int mIconMenuMinWidth;
    private boolean mIsText;
    private boolean mItemIsDrawableMaterialEffect;
    private int mItemNonBlurFallbackColor;
    private View.OnTouchListener mItemOnTouchListener;
    private int mItemUseMaterialEffectAttr;
    private int mMarginEnd;
    private COUIMaskRippleDrawable mMaskRippleDrawable;
    private boolean mMaterialEffectEnabled;
    private boolean mMaterialEffectOsSupported;
    private int mMaterialType;
    private int mPaddingHorizontal;
    private int mPaddingVertical;
    private int mTextMenuItemMaxWidth;
    private int mTextMenuItemMinWidth;
    private int mTextPaddingHorizontal;
    private int mTextPaddingVertical;

    public COUIActionMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMaterialEffectEnabled = true;
        this.mItemIsDrawableMaterialEffect = false;
        this.mItemUseMaterialEffectAttr = COUIToolbar.MaterialEffectState.FOLLOW_SYSTEM.getValue();
        this.mItemNonBlurFallbackColor = 0;
        this.mMaterialType = 0;
        this.mMaterialEffectOsSupported = false;
        this.mPaddingHorizontal = context.getResources().getDimensionPixelSize(R.dimen.coui_toolbar_menu_bg_padding_horizontal);
        this.mPaddingVertical = context.getResources().getDimensionPixelSize(R.dimen.coui_toolbar_menu_bg_padding_vertical);
        this.mTextPaddingHorizontal = context.getResources().getDimensionPixelSize(R.dimen.coui_toolbar_text_menu_bg_padding_horizontal);
        this.mTextPaddingVertical = context.getResources().getDimensionPixelSize(R.dimen.coui_toolbar_text_menu_bg_padding_vertical);
        this.mMarginEnd = context.getResources().getDimensionPixelSize(R.dimen.coui_action_menu_item_view_margin_end);
        this.mIconMenuMinWidth = context.getResources().getDimensionPixelSize(R.dimen.coui_action_menu_item_min_width);
        this.mIconMenuMinHeight = context.getResources().getDimensionPixelSize(R.dimen.coui_action_menu_item_min_height);
        this.mTextMenuItemMinWidth = context.getResources().getDimensionPixelSize(R.dimen.coui_action_text_menu_item_min_width);
        this.mTextMenuItemMaxWidth = context.getResources().getDimensionPixelSize(R.dimen.coui_action_bar_text_menu_item_max_width);
        this.mMaterialEffectOsSupported = ToolbarMaterialHelper.isMaterialEffectOsSupported();
    }

    private void configMenuIconBackground() {
        COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(getContext());
        this.mMaskRippleDrawable = cOUIMaskRippleDrawable;
        cOUIMaskRippleDrawable.setCircleRippleMask(COUIMaskRippleDrawable.getMaskRippleRadiusByType(0, getContext()));
        setBackground(this.mMaskRippleDrawable);
        setForceDarkAllowed(false);
    }

    private void ensureEffectDelegate() {
        if (this.mEffectDelegate == null && hasVisualContent(getItemData())) {
            this.mEffectDelegate = ToolbarMaterialEffectDelegate.forMenuItem(this);
            if (this.mItemUseMaterialEffectAttr != COUIToolbar.MaterialEffectState.FOLLOW_SYSTEM.getValue()) {
                this.mEffectDelegate.setUseMaterialEffectAttr(this.mItemUseMaterialEffectAttr);
            }
            if (this.mItemIsDrawableMaterialEffect) {
                this.mEffectDelegate.setIsDrawableMaterialEffect(true);
            }
            int i = this.mItemNonBlurFallbackColor;
            if (i != 0) {
                this.mEffectDelegate.setCustomNonBlurFallbackColor(i);
            }
            this.mEffectDelegate.setMaterialEffectType(this.mMaterialType);
            View.OnTouchListener onTouchListener = this.mItemOnTouchListener;
            if (onTouchListener != null) {
                this.mEffectDelegate.setItemOnTouchListener(onTouchListener);
            }
        }
    }

    private boolean hasVisualContent(MenuItemImpl menuItemImpl) {
        return (menuItemImpl != null && menuItemImpl.getIcon() != null) || (TextUtils.getTrimmedLength(getText()) > 0 || (menuItemImpl != null && !TextUtils.isEmpty(menuItemImpl.getTitle())));
    }

    private void setReflectField(Class cls, Object obj, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(obj, obj2);
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("setReflectField error: "), TAG);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.drawSpotLight(canvas);
        }
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "android.widget.Button";
    }

    public ToolbarMaterialEffectDelegate getEffectDelegate() {
        return this.mEffectDelegate;
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, androidx.appcompat.view.menu.MenuView.ItemView
    public void initialize(MenuItemImpl menuItemImpl, int i) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        setReflectField(ActionMenuItemView.class, this, "mMaxIconSize", Integer.valueOf(this.mIconMenuMinWidth));
        super.initialize(menuItemImpl, i);
        boolean z = menuItemImpl.getIcon() == null;
        this.mIsText = z;
        if (z) {
            setMaxWidth(this.mTextMenuItemMaxWidth);
            if (this.mMaterialEffectOsSupported) {
                setReflectField(ActionMenuItemView.class, this, "mMinWidth", Integer.valueOf(this.mTextMenuItemMinWidth));
                int i2 = this.mTextPaddingHorizontal;
                setPadding(i2, 0, i2, 0);
            } else {
                COUITextViewCompatUtil.setPressRippleDrawable((TextView) this);
            }
        } else {
            setReflectField(ActionMenuItemView.class, this, "mMinWidth", Integer.valueOf(this.mIconMenuMinWidth));
            int i3 = this.mPaddingHorizontal;
            int i4 = this.mPaddingVertical;
            setPadding(i3, i4, i3, i4);
            if (!this.mMaterialEffectOsSupported) {
                configMenuIconBackground();
            }
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (this.mMaterialEffectOsSupported) {
            setGravity(17);
            ensureEffectDelegate();
        } else {
            layoutParams.height = this.mIsText ? -2 : -1;
        }
        if (!this.mIsText && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(this.mMarginEnd);
        }
        setLayoutParams(layoutParams);
    }

    public boolean isTextMenuItem() {
        return this.mIsText;
    }

    @Override // android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        MenuItemImpl itemData = getItemData();
        if (itemData == null || itemData.getIcon() == null) {
            return;
        }
        this.mMarginEnd = getContext().createConfigurationContext(configuration).getResources().getDimensionPixelSize(R.dimen.coui_action_menu_item_view_margin_end);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(this.mMarginEnd);
        }
        setTooltipText(null);
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mMaterialEffectOsSupported) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            int measuredHeight = getMeasuredHeight();
            int iMin = this.mIconMenuMinHeight;
            if (mode == Integer.MIN_VALUE) {
                iMin = Math.min(size, iMin);
            }
            if (mode == 1073741824 || this.mIconMenuMinHeight <= 0 || measuredHeight >= iMin) {
                return;
            }
            setMeasuredDimension(getMeasuredWidth(), iMin);
        }
    }

    public void refresh() {
        COUIMaskRippleDrawable cOUIMaskRippleDrawable = this.mMaskRippleDrawable;
        if (cOUIMaskRippleDrawable != null) {
            cOUIMaskRippleDrawable.refresh(getContext());
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.refreshRipple(getContext());
        }
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, androidx.appcompat.view.menu.MenuView.ItemView
    public void setIcon(Drawable drawable) throws Resources.NotFoundException {
        super.setIcon(drawable);
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setEnabled(hasVisualContent(getItemData()));
        }
        setTooltipText(null);
    }

    @Deprecated
    public void setIfInBlurWindow(boolean z) {
        setItemIsDrawableMaterialEffect(true);
        setItemUseMaterialEffectAttr(z ? COUIToolbar.MaterialEffectState.FORCE_ENABLE.getValue() : COUIToolbar.MaterialEffectState.FORCE_DISABLE.getValue());
    }

    public void setItemBlurParams(COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams) {
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setCustomBlurParams(baseBlurEffectParams);
        }
    }

    public void setItemIsDrawableMaterialEffect(boolean z) {
        this.mItemIsDrawableMaterialEffect = z;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setIsDrawableMaterialEffect(z);
        }
    }

    public void setItemMaterialEffectType(int i) {
        if (this.mMaterialType == i) {
            return;
        }
        this.mMaterialType = i;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setMaterialEffectType(i);
        }
    }

    public void setItemNonBlurFallbackColor(int i) {
        if (this.mItemNonBlurFallbackColor == i) {
            return;
        }
        this.mItemNonBlurFallbackColor = i;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setCustomNonBlurFallbackColor(i);
        }
    }

    public void setItemOnTouchListener(View.OnTouchListener onTouchListener) {
        this.mItemOnTouchListener = onTouchListener;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setItemOnTouchListener(onTouchListener);
        }
    }

    public void setItemUseMaterialEffectAttr(int i) {
        if (this.mItemUseMaterialEffectAttr == i) {
            return;
        }
        this.mItemUseMaterialEffectAttr = i;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setUseMaterialEffectAttr(i);
        }
    }

    public void setItemWithGap(boolean z) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (!this.mIsText && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            if (z) {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(this.mMarginEnd);
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(0);
            }
        }
        setLayoutParams(layoutParams);
    }

    public void setMaterialEffectsEnabled(boolean z) {
        if (this.mMaterialEffectEnabled != z) {
            this.mMaterialEffectEnabled = z;
            ensureEffectDelegate();
            ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
            if (toolbarMaterialEffectDelegate != null) {
                toolbarMaterialEffectDelegate.setBlurOn(z);
                this.mEffectDelegate.setStrokeOn(z);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, androidx.appcompat.view.menu.MenuView.ItemView
    public void setTitle(CharSequence charSequence) throws Resources.NotFoundException {
        super.setTitle(charSequence);
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setEnabled(hasVisualContent(getItemData()));
        }
        setTooltipText(null);
    }

    public COUIActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIActionMenuItemView(Context context) {
        this(context, null);
    }
}
