package com.oplus.flashback.view.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import com.android.systemui.R;
import com.oplus.flashback.utils.LogUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlashViewsTopIcon extends AppCompatImageView {
    public int mUiMode;

    public FlashViewsTopIcon(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mUiMode = context.getResources().getConfiguration().uiMode;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Configuration configuration2 = getContext().getApplicationContext().getResources().getConfiguration();
        LogUtils.d("FlashViewsTopIcon", "onConfigurationChanged mUiMode : " + this.mUiMode + " newUiMode : " + configuration2.uiMode);
        int i = this.mUiMode;
        int i2 = configuration2.uiMode;
        if (i != i2) {
            this.mUiMode = i2;
            getContext().getResources().updateConfiguration(configuration2, ((ImageView) this).mContext.getResources().getDisplayMetrics());
            setBackground(AppCompatResources.getDrawable(getContext(), R.drawable.move_top_icon));
        }
    }

    public FlashViewsTopIcon(Context context) {
        this(context, null);
    }

    public FlashViewsTopIcon(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mUiMode = context.getResources().getConfiguration().uiMode;
    }
}
