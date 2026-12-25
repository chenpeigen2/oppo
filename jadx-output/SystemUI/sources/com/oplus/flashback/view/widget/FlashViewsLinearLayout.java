package com.oplus.flashback.view.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import com.android.systemui.R;
import com.oplus.flashback.utils.LogUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlashViewsLinearLayout extends LinearLayout {
    public int mUiMode;

    public FlashViewsLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initLinearLayout(context);
    }

    public final void initLinearLayout(Context context) {
        this.mUiMode = context.getResources().getConfiguration().uiMode;
        Configuration configuration = context.getApplicationContext().getResources().getConfiguration();
        LogUtils.d("cjcConfig", "initLinearLayout mUiMode : " + this.mUiMode + " newUiMode : " + configuration.uiMode);
        maybeAlignConfiguration(configuration);
    }

    public final void maybeAlignConfiguration(Configuration configuration) {
        int i = this.mUiMode;
        int i2 = configuration.uiMode;
        if (i != i2) {
            this.mUiMode = i2;
            LogUtils.d("FlashViewsLinearLayout", "maybeAlignConfiguration to updateConfiguration !");
            getContext().getResources().updateConfiguration(configuration, ((LinearLayout) this).mContext.getResources().getDisplayMetrics());
            setBackground(AppCompatResources.getDrawable(getContext(), R.drawable.recycler_item_background));
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Configuration configuration2 = getContext().getApplicationContext().getResources().getConfiguration();
        LogUtils.d("FlashViewsLinearLayout", "onConfigurationChanged mUiMode : " + this.mUiMode + " newUiMode : " + configuration2.uiMode);
        if (this.mUiMode != configuration2.uiMode) {
            maybeAlignConfiguration(configuration2);
        }
    }

    public FlashViewsLinearLayout(Context context) {
        this(context, null);
    }

    public FlashViewsLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initLinearLayout(context);
    }
}
