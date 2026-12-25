package com.oplus.systemui.keyguard.wallpaper.pictorial.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.RelativeLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.keyguard.widget.LockscreenWidget;
import com.android.systemui.R;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SpaceWidget extends PictorialMessageView {
    public static final Companion Companion = new Companion();
    public static final String TAG = "SpaceWidget";
    public final Context context;
    private RelativeLayout spaceWidgets;
    private ViewPager2 widgetPager;
    private WidgetViewPagerAdapter widgetViewPagerAdapter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SpaceWidget(Context context) {
        super(context);
        this.context = context;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView
    public void applyWallpaperChange(KeyguardWallpaperInfo keyguardWallpaperInfo, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "SpaceWidget-->applyWallpaperChange");
        }
        if (keyguardWallpaperInfo == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "SpaceWidget-->wallpaperInfo is null");
            }
            setGoneAndClearState$6();
            return;
        }
        if (!(keyguardWallpaperInfo instanceof PictorialWallpaperInfo)) {
            setGoneAndClearState$6();
            return;
        }
        if (((PictorialWallpaperInfo) keyguardWallpaperInfo).getLockscreenWidget() == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "SpaceWidget-->updateUI error info.lockscreenWidget is null");
            }
            setGoneAndClearState$6();
            return;
        }
        try {
            updateUI(((PictorialWallpaperInfo) keyguardWallpaperInfo).getLockscreenWidget());
        } catch (Exception unused) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "SpaceWidget-->updateUI error");
            }
            setGoneAndClearState$6();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.widgetPager = (ViewPager2) findViewById(R.id.widget_pager);
        this.spaceWidgets = (RelativeLayout) findViewById(R.id.space_widget_layout);
    }

    public final void setGoneAndClearState$6() {
        setVisibility(8);
        if (this.widgetViewPagerAdapter != null) {
            this.widgetViewPagerAdapter = null;
        }
    }

    public final void updateUI(LockscreenWidget lockscreenWidget) {
        setVisibility(0);
        RelativeLayout relativeLayout = this.spaceWidgets;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        WidgetViewPagerAdapter widgetViewPagerAdapter = null;
        Context context = null;
        if (lockscreenWidget != null) {
            try {
                Context context2 = this.context;
                if (context2 != null) {
                    context = context2;
                }
                widgetViewPagerAdapter = new WidgetViewPagerAdapter(context, lockscreenWidget);
            } catch (Exception e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    Log.d("SystemUi--Keyguard", "SpaceWidget-->".concat(message));
                    return;
                }
                return;
            }
        }
        this.widgetViewPagerAdapter = widgetViewPagerAdapter;
        ViewPager2 viewPager2 = this.widgetPager;
        if (viewPager2 != null) {
            viewPager2.setVisibility(8);
        }
        ViewPager2 viewPager22 = this.widgetPager;
        if (viewPager22 != null) {
            viewPager22.setAdapter(this.widgetViewPagerAdapter);
        }
        ViewPager2 viewPager23 = this.widgetPager;
        if (viewPager23 != null) {
            viewPager23.setVisibility(0);
        }
    }

    public SpaceWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.context = context;
    }

    public SpaceWidget(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.context = context;
    }

    public SpaceWidget(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.context = context;
    }
}
