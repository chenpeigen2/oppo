package com.android.wm.shell.draganddrop;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.oplus.splitscreen.DividerUtils;
import com.oplus.splitscreen.SplitToggleHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DropZoneViewExt {
    private static final float ALPHA_SHOW = 1.0f;
    private static final int HALF = 2;
    private static final int ICON_MARGIN = 8;
    private static final int ICON_SIZE_PAD = 64;
    private final Context mContext;
    private final int mPadBottomMargin;

    public DropZoneViewExt(Context context) {
        this.mContext = context;
        if (SplitToggleHelper.getInstance().mIsTabletDevice) {
            this.mPadBottomMargin = DividerUtils.dpToPx(8.0f, context.getResources());
        } else {
            this.mPadBottomMargin = 0;
        }
    }

    public FrameLayout.LayoutParams getIconLayoutParams(int i) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i, 17);
        if (SplitToggleHelper.getInstance().mIsTabletDevice) {
            layoutParams.bottomMargin = this.mPadBottomMargin;
        }
        return layoutParams;
    }

    public int getIconSizePad(int i) {
        return SplitToggleHelper.getInstance().mIsTabletDevice ? DividerUtils.dpToPx(64.0f, this.mContext.getResources()) : i;
    }

    public int getPadBottomMargin() {
        return this.mPadBottomMargin;
    }

    public void setShowIcon(ImageView imageView, boolean z, boolean z2) {
        if (imageView == null) {
            return;
        }
        if (!z2) {
            imageView.animate().alpha(z ? 1.0f : 0.0f).start();
        } else {
            imageView.animate().cancel();
            imageView.setAlpha(z ? 1.0f : 0.0f);
        }
    }

    public boolean setShowingHighlight(ImageView imageView, boolean z, boolean z2, boolean z3) {
        if (imageView == null) {
            return false;
        }
        if (z3) {
            setShowIcon(imageView, false, true);
            return true;
        }
        if (!z2) {
            return false;
        }
        setShowIcon(imageView, z, true);
        return true;
    }
}
