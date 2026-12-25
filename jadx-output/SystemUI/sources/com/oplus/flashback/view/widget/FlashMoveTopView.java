package com.oplus.flashback.view.widget;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashMoveTopView extends FrameLayout {
    public ImageView mBottomArrow;
    public boolean mIsTopView;
    public ImageView mLeftArrow;
    public ImageView mMoveTopImage;
    public MarqueeTextView mMoveTopText;
    public View mMoveTopView;
    public ImageView mRightArrow;
    public ImageView mTopArrow;

    public void setDirection(int i) {
        this.mLeftArrow.setVisibility(8);
        this.mRightArrow.setVisibility(8);
        this.mTopArrow.setVisibility(8);
        this.mBottomArrow.setVisibility(8);
        if (i == 0) {
            this.mLeftArrow.setVisibility(0);
            return;
        }
        if (i == 1) {
            this.mRightArrow.setVisibility(0);
        } else if (i == 2) {
            this.mTopArrow.setVisibility(0);
        } else {
            if (i != 3) {
                return;
            }
            this.mBottomArrow.setVisibility(0);
        }
    }

    public void setTop(boolean z) {
        this.mIsTopView = z;
        ImageView imageView = this.mMoveTopImage;
        if (z) {
            imageView.setImageResource(R.drawable.cancel_move_top_drawable);
            this.mMoveTopText.setText(R.string.cancel_move_top_str);
        } else {
            imageView.setImageResource(R.drawable.move_top_drawable);
            this.mMoveTopText.setText(R.string.move_top_str);
        }
    }
}
