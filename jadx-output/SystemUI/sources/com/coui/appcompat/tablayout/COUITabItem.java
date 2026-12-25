package com.coui.appcompat.tablayout;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.TintTypedArray;
import com.support.tablayout.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUITabItem extends View {
    public final int mCustomLayout;
    public final Drawable mIcon;
    public final CharSequence mText;

    public COUITabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, R$styleable.COUITabItem);
        this.mText = tintTypedArrayObtainStyledAttributes.mWrapped.getText(2);
        this.mIcon = tintTypedArrayObtainStyledAttributes.getDrawable(0);
        this.mCustomLayout = tintTypedArrayObtainStyledAttributes.mWrapped.getResourceId(1, 0);
        tintTypedArrayObtainStyledAttributes.recycle();
    }

    public COUITabItem(Context context) {
        this(context, null);
    }
}
