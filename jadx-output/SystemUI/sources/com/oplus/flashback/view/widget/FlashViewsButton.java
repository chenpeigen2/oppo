package com.oplus.flashback.view.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.Button;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.ColorUtils;
import com.android.systemui.R;
import com.oplus.compat.utils.util.UnSupportedApiVersionException;
import com.oplus.compat.utils.util.VersionUtils;
import com.oplus.flashback.utils.LogUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlashViewsButton extends AppCompatButton {
    public int mLastFlipFont;
    public int mOriginBackgroundColor;
    public int mUiMode;

    public FlashViewsButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mUiMode = 0;
        this.mOriginBackgroundColor = -1;
        this.mUiMode = context.getResources().getConfiguration().uiMode;
        setGravity(17);
        setForceDarkAllowed(false);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        OplusBaseConfiguration configuration2 = getContext().getApplicationContext().getResources().getConfiguration();
        LogUtils.d("FlashViewsButton", "onConfigurationChanged mUiMode : " + this.mUiMode + " newUiMode : " + ((Configuration) configuration2).uiMode);
        int i = this.mUiMode;
        int i2 = ((Configuration) configuration2).uiMode;
        if (i != i2) {
            this.mUiMode = i2;
            getContext().getResources().updateConfiguration(configuration2, ((Button) this).mContext.getResources().getDisplayMetrics());
            setBackgroundDrawable(AppCompatResources.getDrawable(getContext(), R.drawable.button_bottom));
            int i3 = this.mOriginBackgroundColor;
            if (i3 != -1) {
                setBackgroundColor(ColorUtils.compositeColors(i3, -1));
            }
        }
        try {
            int i4 = VersionUtils.$r8$clinit;
            if (!OplusBaseConfiguration.class.isInstance(configuration2)) {
                configuration2 = null;
            }
            int i5 = configuration2 != null ? configuration2.getOplusExtraConfiguration().mFlipFont : -1;
            LogUtils.d("FlashViewsButton", "onConfigurationChanged mLastFlipFont : " + this.mLastFlipFont + " newFlipFont : " + i5);
            if (i5 != this.mLastFlipFont) {
                setTypeface(Typeface.DEFAULT);
                this.mLastFlipFont = i5;
            }
        } catch (UnSupportedApiVersionException e) {
            LogUtils.e("FlashViewsButton", "onConfigurationChanged get an exception :  " + e.getMessage());
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.mOriginBackgroundColor = i;
        super.setBackgroundColor(i);
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
    }

    public FlashViewsButton(Context context) {
        this(context, null);
    }

    public FlashViewsButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mUiMode = 0;
        this.mOriginBackgroundColor = -1;
        this.mUiMode = context.getResources().getConfiguration().uiMode;
        setGravity(17);
        setForceDarkAllowed(false);
    }
}
