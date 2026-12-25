package com.coui.appcompat.button;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.android.systemui.R;
import com.support.appcompat.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class COUILoadingButton extends COUIButton {
    public String mLoadingText;
    public boolean mShowLoadingText;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OnLoadingStateChangeListener {
    }

    public COUILoadingButton(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mLoadingText = "";
        new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIButton, i, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(15, false);
        this.mShowLoadingText = z;
        if (z) {
            String string = typedArrayObtainStyledAttributes.getString(16);
            this.mLoadingText = string;
            if (string == null) {
                this.mLoadingText = "";
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        getText().toString();
        context.getString(R.string.loading_button_dots);
        context.getResources().getDimensionPixelOffset(R.dimen.coui_loading_btn_circle_radius);
        context.getResources().getDimensionPixelOffset(R.dimen.coui_loading_btn_circle_spacing);
    }

    public int getButtonState() {
        return 0;
    }

    public String getLoadingText() {
        return this.mLoadingText;
    }

    public boolean getShowLoadingText() {
        return this.mShowLoadingText;
    }

    public void setLoadingText(String str) {
        if (str == null || !this.mShowLoadingText) {
            return;
        }
        this.mLoadingText = str;
    }

    public void setOnLoadingStateChangeListener(OnLoadingStateChangeListener onLoadingStateChangeListener) {
    }

    public void setOriginalText(String str) {
    }

    public void setShowLoadingText(boolean z) {
        this.mShowLoadingText = z;
    }

    public COUILoadingButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    public COUILoadingButton(Context context) {
        this(context, null);
    }
}
