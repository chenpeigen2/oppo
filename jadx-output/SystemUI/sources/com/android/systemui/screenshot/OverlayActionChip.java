package com.android.systemui.screenshot;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OverlayActionChip extends FrameLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public ImageView mIconView;
    public boolean mIsPending;
    public TextView mTextView;

    public OverlayActionChip(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mIsPending = false;
    }

    @Override // android.view.View
    public void onFinishInflate() throws Resources.NotFoundException {
        ImageView imageView = (ImageView) findViewById(R.id.overlay_action_chip_icon);
        Objects.requireNonNull(imageView);
        this.mIconView = imageView;
        TextView textView = (TextView) findViewById(R.id.overlay_action_chip_text);
        Objects.requireNonNull(textView);
        this.mTextView = textView;
        updatePadding$1(textView.getText().length() > 0);
    }

    public void setIsPending(boolean z) {
        this.mIsPending = z;
        setPressed(z);
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(this.mIsPending || z);
    }

    public void setText(CharSequence charSequence) throws Resources.NotFoundException {
        this.mTextView.setText(charSequence);
        updatePadding$1(charSequence.length() > 0);
    }

    public final void updatePadding$1(boolean z) throws Resources.NotFoundException {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mIconView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.mTextView.getLayoutParams();
        Context context = ((FrameLayout) this).mContext;
        if (z) {
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.overlay_action_chip_padding_start);
            int dimensionPixelSize2 = ((FrameLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.overlay_action_chip_spacing);
            int dimensionPixelSize3 = ((FrameLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.overlay_action_chip_padding_end);
            layoutParams.setMarginStart(dimensionPixelSize);
            layoutParams.setMarginEnd(dimensionPixelSize2);
            layoutParams2.setMarginEnd(dimensionPixelSize3);
        } else {
            int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R.dimen.overlay_action_chip_icon_only_padding_horizontal);
            layoutParams.setMarginStart(dimensionPixelSize4);
            layoutParams.setMarginEnd(dimensionPixelSize4);
        }
        this.mIconView.setLayoutParams(layoutParams);
        this.mTextView.setLayoutParams(layoutParams2);
    }

    public OverlayActionChip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OverlayActionChip(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public OverlayActionChip(Context context) {
        this(context, null);
    }
}
