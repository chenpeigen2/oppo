package com.oplus.systemui.keyguard.wallpaper.pictorial.tips;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageViewInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class PictorialTipsView extends AppCompatImageView {
    public boolean mAllowState;
    public boolean mCreate;
    public OnTipsListener mOnTipsListener;
    public boolean mShow;
    public PictorialMessageViewInfo mViewInfo;

    public PictorialTipsView(Context context) {
        this(context, null);
    }

    public void setAllowStates(boolean z) {
        this.mAllowState = z;
    }

    public void setOnTipsListener(OnTipsListener onTipsListener) {
        this.mOnTipsListener = onTipsListener;
    }

    public PictorialTipsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public PictorialTipsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
