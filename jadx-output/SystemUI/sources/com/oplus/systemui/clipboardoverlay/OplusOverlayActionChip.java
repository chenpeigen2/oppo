package com.oplus.systemui.clipboardoverlay;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.screenshot.OverlayActionChip;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusOverlayActionChip extends OverlayActionChip {
    public TextView mTextView;

    public OplusOverlayActionChip(Context context) {
        this(context, null);
    }

    @Override // com.android.systemui.screenshot.OverlayActionChip, android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        TextView textView = (TextView) findViewById(R.id.overlay_action_chip_text);
        Objects.requireNonNull(textView);
        this.mTextView = textView;
        updatePadding(textView.getText().length() > 0);
    }

    @Override // com.android.systemui.screenshot.OverlayActionChip
    public void setText(CharSequence charSequence) throws Resources.NotFoundException {
        this.mTextView.setText(charSequence);
        updatePadding(charSequence.length() > 0);
    }

    public final void updatePadding(boolean z) throws Resources.NotFoundException {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mTextView.getLayoutParams();
        if (z) {
            int dimensionPixelSize = ((FrameLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.overlay_action_chip_padding_horizontal);
            layoutParams.setMarginStart(dimensionPixelSize);
            layoutParams.setMarginEnd(dimensionPixelSize);
        }
        this.mTextView.setLayoutParams(layoutParams);
    }

    public OplusOverlayActionChip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OplusOverlayActionChip(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public OplusOverlayActionChip(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
