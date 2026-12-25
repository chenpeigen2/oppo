package com.android.wm.shell.windowdecor;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.android.wm.shell.R;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HandleMenuActionButton extends LinearLayout {
    private final ImageView iconView;
    private final MarqueedTextView textView;

    public HandleMenuActionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R.layout.desktop_mode_window_decor_handle_menu_action_button, (ViewGroup) this, true);
        ImageView imageView = (ImageView) findViewById(R.id.image);
        this.iconView = imageView;
        MarqueedTextView marqueedTextView = (MarqueedTextView) findViewById(R.id.label);
        this.textView = marqueedTextView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.HandleMenuActionButton, 0, 0);
        setContentDescription(typedArrayObtainStyledAttributes.getString(R.styleable.HandleMenuActionButton_android_text));
        marqueedTextView.setText(typedArrayObtainStyledAttributes.getString(R.styleable.HandleMenuActionButton_android_text));
        marqueedTextView.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.HandleMenuActionButton_android_textColor, 0));
        imageView.setImageResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.HandleMenuActionButton_android_src, 0));
        imageView.setImageTintList(typedArrayObtainStyledAttributes.getColorStateList(R.styleable.HandleMenuActionButton_android_drawableTint));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final ColorStateList getCompoundDrawableTintList() {
        return this.iconView.getImageTintList();
    }

    public final ImageView getIconView() {
        return this.iconView;
    }

    public final MarqueedTextView getTextView() {
        return this.textView;
    }

    public final void setCompoundDrawableTintList(ColorStateList colorStateList) {
        this.iconView.setImageTintList(colorStateList);
    }

    public final void setDrawableTint(int i) {
        this.iconView.setImageTintList(ColorStateList.valueOf(i));
    }

    public final void setIconResource(int i) {
        this.iconView.setImageResource(i);
    }

    public final void setText(CharSequence charSequence) {
        this.textView.setText(charSequence);
    }

    public final void setTextColor(int i) {
        this.textView.setTextColor(i);
    }

    public HandleMenuActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ HandleMenuActionButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public HandleMenuActionButton(Context context) {
        this(context, null, 0, 6, null);
    }
}
