package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.android.systemui.R;
import com.google.android.setupdesign.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class IllustrationItem extends Item {
    public Drawable illustration;

    public IllustrationItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudIllustrationItem);
        this.illustration = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.setupdesign.items.Item
    public int getDefaultLayoutResource() {
        return R.layout.sud_illustration_item;
    }

    public Drawable getIllustration() {
        return this.illustration;
    }

    @Override // com.google.android.setupdesign.items.Item, com.google.android.setupdesign.items.IItem
    public final boolean isEnabled() {
        return false;
    }

    @Override // com.google.android.setupdesign.items.IItem
    public final boolean isGroupDivider() {
        return true;
    }

    @Override // com.google.android.setupdesign.items.Item, com.google.android.setupdesign.items.IItem
    public void onBindView(View view) {
        if (view != null) {
            view.setContentDescription(getContentDescription());
            ((ImageView) view.findViewById(R.id.sud_item_illustration)).setImageDrawable(getIllustration());
        }
    }

    public void setIllustration(Drawable drawable) {
        this.illustration = drawable;
        notifyItemChanged();
    }
}
