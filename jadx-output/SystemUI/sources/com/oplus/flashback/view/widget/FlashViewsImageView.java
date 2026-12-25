package com.oplus.flashback.view.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable21;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.android.systemui.R;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;
import com.oplus.flashback.model.data.ViewState;
import com.oplus.flashback.utils.FlashViewUtil;
import com.oplus.flashback.utils.LogUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlashViewsImageView extends AppCompatImageView {
    public int mBackgroundResId;
    public int mForegroundResId;
    public int mPosition;
    public int mUiMode;

    public FlashViewsImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPosition = 0;
        this.mUiMode = context.getResources().getConfiguration().uiMode;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Configuration configuration2 = getContext().getApplicationContext().getResources().getConfiguration();
        LogUtils.d("FlashViewsImageView", "onConfigurationChanged mUiMode : " + this.mUiMode + " newUiMode : " + configuration2.uiMode);
        int i = this.mUiMode;
        int i2 = configuration2.uiMode;
        if (i != i2) {
            this.mUiMode = i2;
            getContext().getResources().updateConfiguration(configuration2, ((ImageView) this).mContext.getResources().getDisplayMetrics());
            updateBlurBackground();
            setBackground(AppCompatResources.getDrawable(getContext(), this.mForegroundResId));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public void setBackgroundResource(int i) {
        this.mBackgroundResId = i;
        super.setBackgroundResource(i);
    }

    public void setForegroundResource(int i) {
        this.mForegroundResId = i;
        setForeground(getContext().getDrawable(this.mForegroundResId));
    }

    public void setPosition(int i) {
        this.mPosition = i;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            updateBlurBackground();
        }
    }

    public final void updateBlurBackground() {
        FlashViewsWindowManager flashViewsWindowManager = FlashViewsWindowManager.getInstance(getContext());
        int i = this.mPosition;
        flashViewsWindowManager.getClass();
        try {
            if (flashViewsWindowManager.mRecyclerViewList.size() > i) {
                View view = ((ViewState) flashViewsWindowManager.mRecyclerViewList.get(i)).view;
                view.setDrawingCacheEnabled(true);
                Bitmap drawingCache = view.getDrawingCache(false);
                bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
                view.setDrawingCacheEnabled(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (bitmapCreateBitmap == null) {
                setBackgroundResource(this.mBackgroundResId);
                return;
            }
            try {
                RoundedBitmapDrawable21 roundedBitmapDrawable21Create = RoundedBitmapDrawableFactory.create(getContext().getResources(), FlashViewUtil.blurBitmap(getContext(), bitmapCreateBitmap));
                roundedBitmapDrawable21Create.setCornerRadius(getContext().getResources().getDimensionPixelSize(R.dimen.flash_item_background_radius));
                setBackground(roundedBitmapDrawable21Create);
            } catch (Exception e2) {
                setBackgroundResource(this.mBackgroundResId);
                e2.printStackTrace();
            }
        } finally {
            bitmapCreateBitmap.recycle();
        }
    }

    public FlashViewsImageView(Context context) {
        this(context, null);
    }

    public FlashViewsImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPosition = 0;
        this.mUiMode = context.getResources().getConfiguration().uiMode;
    }
}
