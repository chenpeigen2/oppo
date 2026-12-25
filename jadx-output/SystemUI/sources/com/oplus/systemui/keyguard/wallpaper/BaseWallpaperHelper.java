package com.oplus.systemui.keyguard.wallpaper;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class BaseWallpaperHelper implements OnWallpaperChangeListener {
    protected Context mContext;
    private OnWallpaperChangeListener mWallpaperChangeListener;
    private Handler mHandler = new Handler(Looper.getMainLooper());
    protected final Object wallpaperLock = new Object();

    public BaseWallpaperHelper(Context context) {
        this.mContext = context;
    }

    public void clearWallpapers() {
    }

    public abstract Bitmap copyWallpaperBitmapSafely();

    public void disable(BaseWallpaperHelper baseWallpaperHelper) {
    }

    public void enable(BaseWallpaperHelper baseWallpaperHelper) {
    }

    public final Handler getMHandler() {
        return this.mHandler;
    }

    public abstract Drawable getWallpaper();

    public abstract KeyguardWallpaperInfo getWallpaperInfo();

    public void hide() {
    }

    public void onKeyguardDone() {
    }

    public void onSimStateChange(int i) {
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OnWallpaperChangeListener
    public void onWallpaperChange(int i) {
        OnWallpaperChangeListener onWallpaperChangeListener = this.mWallpaperChangeListener;
        if (onWallpaperChangeListener != null) {
            onWallpaperChangeListener.onWallpaperChange(i);
        }
    }

    public void releaseDrawable() {
    }

    public final void setMHandler(Handler handler) {
        this.mHandler = handler;
    }

    public final void setWallpaperChangeListener(OnWallpaperChangeListener onWallpaperChangeListener) {
        this.mWallpaperChangeListener = onWallpaperChangeListener;
    }

    public void show() {
    }

    public abstract int type();
}
