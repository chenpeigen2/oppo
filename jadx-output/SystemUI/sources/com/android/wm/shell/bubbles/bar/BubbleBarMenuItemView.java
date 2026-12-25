package com.android.wm.shell.bubbles.bar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.TypefaceUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleBarMenuItemView extends LinearLayout {
    private ImageView mImageView;
    private TextView mTextView;

    public BubbleBarMenuItemView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mImageView = (ImageView) findViewById(R.id.bubble_bar_menu_item_icon);
        TextView textView = (TextView) findViewById(R.id.bubble_bar_menu_item_title);
        this.mTextView = textView;
        TypefaceUtils.setTypeface(textView, TypefaceUtils.FontFamily.GSF_TITLE_MEDIUM);
    }

    public void update(DrawableProvider drawableProvider, String str, int i) {
        Drawable drawable = drawableProvider == null ? null : drawableProvider.getDrawable(getContext());
        if (i == 0) {
            this.mTextView.setTextColor(getContext().getColor(android.R.color.primary_text_holo_light));
        } else {
            if (drawable != null) {
                drawable.mutate();
                drawable.setTint(i);
            }
            this.mTextView.setTextColor(i);
        }
        this.mImageView.setImageDrawable(drawable);
        this.mTextView.setText(str);
    }

    public BubbleBarMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleBarMenuItemView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public BubbleBarMenuItemView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
