package com.android.wm.shell.bubbles;

import android.R;
import android.content.res.Resources;
import android.content.res.TypedArray;
import com.android.wm.shell.shared.bubbles.BubblePopupDrawable;
import com.android.wm.shell.shared.bubbles.BubblePopupView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubblePopupViewExtKt {
    public static final void setup(BubblePopupView bubblePopupView) {
        TypedArray typedArrayObtainStyledAttributes = bubblePopupView.getContext().obtainStyledAttributes(new int[]{R.attr.dialogCornerRadius});
        Resources resources = bubblePopupView.getContext().getResources();
        BubblePopupDrawable.Config config = new BubblePopupDrawable.Config(bubblePopupView.getContext().getColor(R.color.ripple_material_light), typedArrayObtainStyledAttributes.getDimension(0, 0.0f), resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_popup_padding), resources.getDimension(com.android.wm.shell.R.dimen.bubble_popup_arrow_width), resources.getDimension(com.android.wm.shell.R.dimen.bubble_popup_arrow_height), resources.getDimension(com.android.wm.shell.R.dimen.bubble_popup_arrow_corner_radius));
        typedArrayObtainStyledAttributes.recycle();
        bubblePopupView.setupBackground(config);
    }
}
