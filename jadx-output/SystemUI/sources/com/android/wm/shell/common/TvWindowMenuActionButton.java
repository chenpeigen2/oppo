package com.android.wm.shell.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvWindowMenuActionButton extends RelativeLayout {
    private final View mButtonBackgroundView;
    private Icon mCurrentIcon;
    private final ImageView mIconImageView;

    public TvWindowMenuActionButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.tv_window_menu_action_button, this);
        this.mIconImageView = (ImageView) findViewById(R.id.icon);
        this.mButtonBackgroundView = findViewById(R.id.background);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.src, android.R.attr.text}, i, i2);
        setImageResource(typedArrayObtainStyledAttributes.getResourceId(0, 0));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        if (resourceId != 0) {
            setTextAndDescription(resourceId);
        }
        typedArrayObtainStyledAttributes.recycle();
        setIsCustomCloseAction(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setImageIconAsync$0(Icon icon, Drawable drawable) {
        if (this.mIconImageView.getDrawable() == null && this.mCurrentIcon == icon) {
            this.mIconImageView.setImageDrawable(drawable);
        }
    }

    public void setImageDrawable(Drawable drawable) {
        this.mIconImageView.setImageDrawable(drawable);
    }

    public void setImageIconAsync(Icon icon, Handler handler) {
        this.mCurrentIcon = icon;
        this.mIconImageView.setImageDrawable(null);
        if (icon.getType() == 4 || icon.getType() == 6) {
            return;
        }
        Context context = ((RelativeLayout) this).mContext;
        TvWindowMenuActionButton$$ExternalSyntheticLambda0 tvWindowMenuActionButton$$ExternalSyntheticLambda0 = new TvWindowMenuActionButton$$ExternalSyntheticLambda0();
        tvWindowMenuActionButton$$ExternalSyntheticLambda0.f$0 = this;
        tvWindowMenuActionButton$$ExternalSyntheticLambda0.f$1 = icon;
        VarHandle.storeStoreFence();
        icon.loadDrawableAsync(context, tvWindowMenuActionButton$$ExternalSyntheticLambda0, handler);
    }

    public void setImageResource(int i) {
        if (i != 0) {
            this.mIconImageView.setImageResource(i);
        }
    }

    public void setIsCustomCloseAction(boolean z) {
        this.mIconImageView.setImageTintList(getResources().getColorStateList(z ? R.color.tv_window_menu_close_icon : R.color.tv_window_menu_icon));
        this.mButtonBackgroundView.setBackgroundTintList(getResources().getColorStateList(z ? R.color.tv_window_menu_close_icon_bg : R.color.tv_window_menu_icon_bg));
    }

    public void setTextAndDescription(int i) {
        setTextAndDescription(getContext().getString(i));
    }

    @Override // android.view.View
    public String toString() {
        return getContentDescription() == null ? "TvWindowMenuActionButton" : getContentDescription().toString();
    }

    public void setTextAndDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
    }

    public TvWindowMenuActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }

    public TvWindowMenuActionButton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public TvWindowMenuActionButton(Context context) {
        this(context, null, 0, 0);
    }
}
