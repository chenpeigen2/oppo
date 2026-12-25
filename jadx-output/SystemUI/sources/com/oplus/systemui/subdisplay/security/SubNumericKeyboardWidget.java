package com.oplus.systemui.subdisplay.security;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.android.systemui.R;
import com.oplus.systemui.subdisplay.security.SubCOUINumericKeyboard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubNumericKeyboardWidget extends SubCOUINumericKeyboard {
    public SubNumericKeyboardWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.oplus.systemui.subdisplay.security.SubCOUINumericKeyboard
    public int getDeleteIcon() {
        return R.drawable.ic_sub_coui_keyboard_delete;
    }

    public float getLineHeight(Context context) {
        return context.getResources().getDimension(R.dimen.sub_number_keyboard_line_height);
    }

    @Override // com.oplus.systemui.subdisplay.security.SubCOUINumericKeyboard
    public int getNumBackground(Context context) {
        return this.mStyle == 2132019625 ? context.getColor(R.color.sub_auth_num_bg) : context.getColor(R.color.sub_num_bg);
    }

    @Override // com.oplus.systemui.subdisplay.security.SubCOUINumericKeyboard
    public float getTextSize(TypedArray typedArray, Resources resources) {
        return resources.getDimension(R.dimen.sub_number_keyboard_number_size);
    }

    @Override // com.oplus.systemui.subdisplay.security.SubCOUINumericKeyboard, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        SubCOUINumericKeyboard.SideStyle sideStyle = this.mDeleteStyle;
        if (sideStyle != null) {
            setRightStyle(sideStyle);
        }
        SubCOUINumericKeyboard.SideStyle sideStyle2 = this.mFinishStyle;
        if (sideStyle2 != null) {
            setLeftStyle(sideStyle2);
        }
    }
}
