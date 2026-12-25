package com.oplus.systemui.keyguard.helper;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import com.android.systemui.keyguard.helper.ColorChangeCallback;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardTopAreaColorHelper implements OplusWallpaperColorManagerCallback {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardTopAreaColorHelper";
    private final Context context;
    public boolean isColorChangeRegister;
    public boolean isLightScene;
    public int currChangeColor = -1;
    private final CopyOnWriteArrayList<ColorChangeCallback> callBacks = new CopyOnWriteArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusKeyguardTopAreaColorHelper(Context context) {
        this.context = context;
    }

    private final Rect getTopAreaRect() {
        Rect rect = new Rect(0, 0, KeyguardUtils.Companion.getRealScreenWidth(), this.context.getResources().getDimensionPixelSize(17105798));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardTopAreaColorHelper-->".concat("rect = " + rect));
        }
        return rect;
    }

    public final void addCallback(ColorChangeCallback colorChangeCallback) {
        if (!this.isColorChangeRegister) {
            OplusWallpaperColorManager.INSTANCE.addCallback(this.context, this);
            this.isColorChangeRegister = true;
        }
        if (this.callBacks.contains(colorChangeCallback)) {
            return;
        }
        this.callBacks.add(colorChangeCallback);
        colorChangeCallback.onColorChanged(this.currChangeColor, this.isLightScene);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public Rect getColorRect() {
        return getTopAreaRect();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ int getWallpaperColorScene() {
        return super.getWallpaperColorScene();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        Iterator<T> it = this.callBacks.iterator();
        while (it.hasNext()) {
            ((ColorChangeCallback) it.next()).onColorBitmapChanged(z, bitmap);
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public final void onColorChanged(int i, boolean z) {
        this.isLightScene = z;
        this.currChangeColor = i;
        Iterator<T> it = this.callBacks.iterator();
        while (it.hasNext()) {
            ((ColorChangeCallback) it.next()).onColorChanged(i, z);
        }
    }

    public final void removeCallback(ColorChangeCallback colorChangeCallback) {
        if (this.callBacks.contains(colorChangeCallback)) {
            this.callBacks.remove(colorChangeCallback);
            if (this.callBacks.isEmpty()) {
                OplusWallpaperColorManager.INSTANCE.removeCallback(this);
                this.isColorChangeRegister = false;
            }
        }
    }
}
