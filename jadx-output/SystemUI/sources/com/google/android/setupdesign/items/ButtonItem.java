package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import com.android.systemui.R;
import com.google.android.setupdesign.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ButtonItem extends AbstractItem implements View.OnClickListener {
    public Button button;
    public boolean enabled;
    public Drawable icon;
    public CharSequence text;
    public int theme;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnClickListener {
    }

    public ButtonItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.enabled = true;
        this.theme = R.style.SudButtonItem;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudButtonItem);
        this.enabled = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.text = typedArrayObtainStyledAttributes.getText(4);
        this.theme = typedArrayObtainStyledAttributes.getResourceId(0, R.style.SudButtonItem);
        this.icon = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.setupdesign.items.AbstractItem, com.google.android.setupdesign.items.AbstractItemHierarchy, com.google.android.setupdesign.items.ItemHierarchy
    public int getCount() {
        return 0;
    }

    public Drawable getIcon() {
        return this.icon;
    }

    @Override // com.google.android.setupdesign.items.AbstractItem, com.google.android.setupdesign.items.IItem
    public int getLayoutResource() {
        return 0;
    }

    public CharSequence getText() {
        return this.text;
    }

    public int getTheme() {
        return this.theme;
    }

    @Override // com.google.android.setupdesign.items.IItem
    public final boolean isEnabled() {
        return this.enabled;
    }

    @Override // com.google.android.setupdesign.items.IItem
    public final void onBindView(View view) {
        throw new UnsupportedOperationException("Cannot bind to ButtonItem's view");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setIcon(Drawable drawable) {
        this.icon = drawable;
    }

    public void setOnClickListener(OnClickListener onClickListener) {
    }

    public void setText(CharSequence charSequence) {
        this.text = charSequence;
    }

    public void setTheme(int i) {
        this.theme = i;
        this.button = null;
    }
}
