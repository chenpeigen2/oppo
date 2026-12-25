package com.oplus.flashback.view.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.android.systemui.R;
import com.oplus.compat.utils.util.UnSupportedApiVersionException;
import com.oplus.compat.utils.util.VersionUtils;
import com.oplus.flashback.R$styleable;
import com.oplus.flashback.utils.LogUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class MarqueeTextView extends AppCompatTextView {
    public int mLastFlipFont;
    public int mOriginTextColor;
    public int mTextColorId;
    public int mUiMode;

    public MarqueeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOriginTextColor = -1;
        this.mTextColorId = R.color.flash_view_primary_text_color;
        initMarqueeSet(context, attributeSet);
    }

    public final void initMarqueeSet(Context context, AttributeSet attributeSet) {
        setFocusable(true);
        setFocusableInTouchMode(true);
        setSingleLine(true);
        setEllipsize(TextUtils.TruncateAt.MARQUEE);
        setMarqueeRepeatLimit(-1);
        this.mUiMode = context.getResources().getConfiguration().uiMode;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MarqueeTextView);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, this.mTextColorId);
        this.mTextColorId = resourceId;
        setTextColor(context.getColor(resourceId));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        OplusBaseConfiguration configuration2 = getContext().getApplicationContext().getResources().getConfiguration();
        LogUtils.d("cjcConfig", "onConfigurationChanged mUiMode : " + this.mUiMode + " newUiMode : " + ((Configuration) configuration2).uiMode);
        int i = this.mUiMode;
        int i2 = ((Configuration) configuration2).uiMode;
        if (i != i2) {
            this.mUiMode = i2;
            getContext().getResources().updateConfiguration(configuration2, ((TextView) this).mContext.getResources().getDisplayMetrics());
            if (32 == (this.mUiMode & 48)) {
                this.mOriginTextColor = getCurrentTextColor();
                setTextColor(getContext().getColor(this.mTextColorId));
            } else {
                if (this.mOriginTextColor == -1) {
                    this.mOriginTextColor = getContext().getColor(this.mTextColorId);
                }
                setTextColor(this.mOriginTextColor);
            }
        }
        try {
            int i3 = VersionUtils.$r8$clinit;
            if (!OplusBaseConfiguration.class.isInstance(configuration2)) {
                configuration2 = null;
            }
            int i4 = configuration2 != null ? configuration2.getOplusExtraConfiguration().mFlipFont : -1;
            LogUtils.d("MarqueeTextView", "onConfigurationChanged mLastFlipFont : " + this.mLastFlipFont + " newFlipFont : " + i4);
            if (i4 != this.mLastFlipFont) {
                setTypeface(Typeface.DEFAULT);
                this.mLastFlipFont = i4;
            }
        } catch (UnSupportedApiVersionException e) {
            LogUtils.e("MarqueeTextView", "onConfigurationChanged get an exception : " + e.getMessage());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            super.onFocusChanged(true, i, rect);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        if (z) {
            super.onWindowFocusChanged(true);
        }
    }

    public MarqueeTextView(Context context) {
        this(context, null);
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mOriginTextColor = -1;
        this.mTextColorId = R.color.flash_view_primary_text_color;
        initMarqueeSet(context, attributeSet);
    }
}
