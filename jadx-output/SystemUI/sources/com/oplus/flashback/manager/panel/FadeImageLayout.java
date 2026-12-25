package com.oplus.flashback.manager.panel;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.oplus.flashback.view.widget.FlashViewsImageView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FadeImageLayout extends FrameLayout {
    public static final int[] DRAG_VIEW_FOREGROUND = {R.drawable.recycler_item_foreground_dark_1, R.drawable.recycler_item_foreground_dark_2, R.drawable.recycler_item_foreground_dark_3};
    public final ArrayList mFadeViewList;

    public FadeImageLayout(Context context) {
        super(context);
        this.mFadeViewList = new ArrayList();
        setClipChildren(false);
        for (int i = 2; i >= 0; i--) {
            FlashViewsImageView flashViewsImageView = new FlashViewsImageView(((FrameLayout) this).mContext);
            flashViewsImageView.setPosition(i + 1);
            flashViewsImageView.setBackgroundResource(R.drawable.recycler_item_background);
            flashViewsImageView.setForegroundResource(DRAG_VIEW_FOREGROUND[i]);
            flashViewsImageView.setLayoutParams(new ViewGroup.LayoutParams(152, 52));
            flashViewsImageView.setVisibility(4);
            addView(flashViewsImageView);
            this.mFadeViewList.add(flashViewsImageView);
        }
    }

    public List<FlashViewsImageView> getFadeViewList() {
        return this.mFadeViewList;
    }

    public final void showFadeView(int i) {
        int size = this.mFadeViewList.size() - Math.min(i - 1, this.mFadeViewList.size());
        for (int size2 = this.mFadeViewList.size() - 1; size2 >= size; size2--) {
            ((FlashViewsImageView) this.mFadeViewList.get(size2)).setVisibility(0);
        }
    }
}
