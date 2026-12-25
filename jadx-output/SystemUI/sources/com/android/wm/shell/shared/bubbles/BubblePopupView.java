package com.android.wm.shell.shared.bubbles;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.android.wm.shell.shared.bubbles.BubblePopupDrawable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubblePopupView extends LinearLayout {
    private BubblePopupDrawable popupDrawable;

    public /* synthetic */ BubblePopupView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public final BubblePopupDrawable getPopupDrawable() {
        return this.popupDrawable;
    }

    public final void setArrowDirection(BubblePopupDrawable.ArrowDirection arrowDirection) {
        BubblePopupDrawable bubblePopupDrawable = this.popupDrawable;
        if (bubblePopupDrawable != null) {
            bubblePopupDrawable.setArrowDirection(arrowDirection);
            Rect rect = new Rect();
            if (bubblePopupDrawable.getPadding(rect)) {
                setPadding(rect.left, rect.top, rect.right, rect.bottom);
            }
        }
    }

    public final void setArrowPosition(BubblePopupDrawable.ArrowPosition arrowPosition) {
        BubblePopupDrawable bubblePopupDrawable = this.popupDrawable;
        if (bubblePopupDrawable != null) {
            bubblePopupDrawable.setArrowPosition(arrowPosition);
            invalidate();
        }
    }

    public final void setupBackground(BubblePopupDrawable.Config config) {
        BubblePopupDrawable bubblePopupDrawable = new BubblePopupDrawable(config);
        this.popupDrawable = bubblePopupDrawable;
        setBackground(bubblePopupDrawable);
        forceLayout();
    }

    public BubblePopupView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public BubblePopupView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public BubblePopupView(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public BubblePopupView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
