package com.google.android.setupdesign.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.android.systemui.R;
import com.google.android.setupdesign.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class InfoFooterView extends LinearLayout {
    public Boolean alignParentBottom;
    public Drawable icon;
    public ImageView iconView;
    public CharSequence title;
    public RichTextView titleView;

    public InfoFooterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.alignParentBottom = Boolean.TRUE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudInfoFooterView);
        this.icon = typedArrayObtainStyledAttributes.getDrawable(0);
        this.title = typedArrayObtainStyledAttributes.getText(1);
        this.alignParentBottom = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(2, true));
        typedArrayObtainStyledAttributes.recycle();
        init();
    }

    public Drawable getIcon() {
        return this.icon;
    }

    public CharSequence getTitle() {
        return this.title;
    }

    public final void init() {
        Drawable drawable;
        CharSequence charSequence;
        View.inflate(getContext(), R.layout.sud_info_footer_default, this);
        this.titleView = (RichTextView) findViewById(R.id.sud_info_footer_title);
        this.iconView = (ImageView) findViewById(R.id.sud_info_footer_icon);
        RichTextView richTextView = this.titleView;
        if (richTextView != null && (charSequence = this.title) != null) {
            richTextView.setText(charSequence);
            this.titleView.setVisibility(0);
        }
        ImageView imageView = this.iconView;
        if (imageView != null && (drawable = this.icon) != null) {
            imageView.setImageDrawable(drawable);
            this.iconView.setVisibility(0);
        }
        View viewFindViewById = findViewById(R.id.sud_info_footer_container);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams.addRule(12, this.alignParentBottom.booleanValue() ? 1 : 0);
        viewFindViewById.setLayoutParams(layoutParams);
    }

    public void setAlignParentBottom(boolean z) {
        if (this.alignParentBottom.booleanValue() != z) {
            this.alignParentBottom = Boolean.valueOf(z);
            View viewFindViewById = findViewById(R.id.sud_info_footer_container);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
            layoutParams.addRule(12, this.alignParentBottom.booleanValue() ? 1 : 0);
            viewFindViewById.setLayoutParams(layoutParams);
        }
    }

    public void setIcon(Drawable drawable) {
        this.icon = drawable;
        ImageView imageView = this.iconView;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
            this.iconView.setVisibility(0);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.title = charSequence;
        RichTextView richTextView = this.titleView;
        if (richTextView != null) {
            richTextView.setText(charSequence);
            this.titleView.setVisibility(0);
        }
    }

    public InfoFooterView(Context context) {
        super(context);
        this.alignParentBottom = Boolean.TRUE;
        init();
    }

    public InfoFooterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.alignParentBottom = Boolean.TRUE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudInfoFooterView);
        this.icon = typedArrayObtainStyledAttributes.getDrawable(0);
        this.title = typedArrayObtainStyledAttributes.getText(1);
        typedArrayObtainStyledAttributes.recycle();
        init();
    }
}
