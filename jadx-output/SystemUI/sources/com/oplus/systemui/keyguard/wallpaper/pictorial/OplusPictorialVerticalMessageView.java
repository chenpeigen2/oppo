package com.oplus.systemui.keyguard.wallpaper.pictorial;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.observer.FocusModeSettingsObserver;
import com.oplusos.systemui.common.util.ChangeTextSizeUtil;
import com.oplusos.systemui.common.utils.Util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusPictorialVerticalMessageView extends PictorialHorizontalMessageView implements View.OnClickListener {
    public OplusPictorialVerticalMessageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(KeyguardUtils.Companion.updateDisplayConfiguration(context), attributeSet, i, i2);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialHorizontalMessageView
    public final void applyContentView(PictorialWallpaperInfo pictorialWallpaperInfo) {
        StringBuilder sb = new StringBuilder();
        if (SystemProperties.getBoolean("debug.pictorial.vertical.message", false)) {
            sb.append(SystemProperties.get("debug.pictorial.vertical.message.description", "default description"));
        } else if (!TextUtils.isEmpty(pictorialWallpaperInfo.getTextTitle())) {
            sb.append(pictorialWallpaperInfo.getTextTitle().replace("  |", ""));
        } else if (!TextUtils.isEmpty(pictorialWallpaperInfo.getTextContent())) {
            sb.append(pictorialWallpaperInfo.getTextContent());
        }
        this.mTvDescribeContent.setTextColor(pictorialWallpaperInfo.getContentColor());
        this.mTvDescribeContent.setTextSize(0, ChangeTextSizeUtil.getG3FontSize(pictorialWallpaperInfo.getContentSize(), getResources().getConfiguration().fontScale));
        this.mClickMoreTextView.setTextColor(pictorialWallpaperInfo.getMoreButtonColor());
        this.mClickMoreTextView.setTextSize(0, ChangeTextSizeUtil.getG3FontSize(pictorialWallpaperInfo.getMoreButtonSize(), getResources().getConfiguration().fontScale));
        String string = sb.toString();
        this.mTvDescribeContent.setVisibility(8);
        this.mClickMoreTextView.setVisibility(8);
        if (TextUtils.isEmpty(string)) {
            this.mContentString = null;
            return;
        }
        this.mContentString = string;
        setDescribeText(pictorialWallpaperInfo);
        updateViewsLp(pictorialWallpaperInfo);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialHorizontalMessageView
    public final void initViews() {
        super.initViews();
        ((LinearLayout) findViewById(R.id.linear_describe)).setOnClickListener(this);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialHorizontalMessageView, android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == null || this.mClickMoreTextView.getVisibility() != 0 || TextUtils.isEmpty(this.mContentString)) {
            return;
        }
        clickDetail();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialHorizontalMessageView, com.android.systemui.keyguard.helper.ColorChangeCallback
    public /* bridge */ /* synthetic */ void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        super.onColorBitmapChanged(z, bitmap);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialHorizontalMessageView
    public final void updateViewsLp(PictorialWallpaperInfo pictorialWallpaperInfo) {
        if (pictorialWallpaperInfo == null) {
            return;
        }
        if (pictorialWallpaperInfo.getClickDetailIntent() == null || TextUtils.isEmpty(pictorialWallpaperInfo.getClickText())) {
            StringBuilder sb = new StringBuilder("detail Intent is ");
            sb.append(pictorialWallpaperInfo.getClickDetailIntent() == null ? "null" : "not null");
            sb.append(",Click Text ");
            sb.append(pictorialWallpaperInfo.getClickText() == null ? " is null" : " not null");
            KgdLogUtil.w("OplusPictorialVerticalMessageView", sb.toString());
            this.mClickMoreTextView.setVisibility(8);
            this.mClickMoreWidth = 0;
        } else {
            int intExtra = pictorialWallpaperInfo.getClickDetailIntent().getIntExtra("type", -1);
            if (((intExtra == 3 || intExtra == 2) && Util.isChildrenOrStudyCenterMode()) || FocusModeSettingsObserver.getsInstance().mIsFocusMode) {
                KgdLogUtil.w("OplusPictorialVerticalMessageView", "gone for other reason");
                this.mClickMoreTextView.setVisibility(8);
                this.mClickMoreWidth = 0;
            } else {
                this.mClickMoreTextView.setVisibility(0);
                if (this.mBaseDisplayScreenWidth >= 1080.0d) {
                    this.mBaseDisplayScreenWidth = 1080.0d;
                }
                this.mClickMoreWidth = (int) ((this.mPhysicScreenWidth / this.mBaseDisplayScreenWidth) * this.mClickMoreTextView.getMeasuredHeight());
            }
        }
        this.mFirstContentMaxWidth = getMeasuredWidth() != 0 ? getMeasuredWidth() : this.mDescribeMaxLength;
        if (this.mClickMoreTextView.getVisibility() == 0) {
            this.mFirstContentMaxWidth -= this.mClickMoreWidth;
        }
        ((LinearLayout.LayoutParams) this.mTvDescribeContent.getLayoutParams()).width = -2;
        this.mTvDescribeContent.setMaxWidth(this.mFirstContentMaxWidth);
    }

    public OplusPictorialVerticalMessageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public OplusPictorialVerticalMessageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, -1, -1);
    }

    public OplusPictorialVerticalMessageView(Context context) {
        this(context, null);
    }
}
