package com.oplus.systemui.keyguard.wallpaper;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.wallpapers.CanvasEngineWrapper;
import com.android.systemui.wallpapers.ImageWallpaper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WallpaperServiceInteract$foldStateListener$1 implements DeviceStateController.StateChangedListener {
    public /* synthetic */ WallpaperServiceInteract this$0;

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        CanvasEngineWrapper canvasEngineWrapper;
        LogUtil.i$default(LogUtil.TAG_WALLPAPER, WallpaperServiceInteract.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onStateChanged state: "), null, 8);
        WeakReference weakReference = this.this$0.engineWrapperReference;
        if (weakReference == null || (canvasEngineWrapper = (CanvasEngineWrapper) weakReference.get()) == null) {
            return;
        }
        ((ImageWallpaper.CanvasEngine.AnonymousClass1) canvasEngineWrapper).updateEngine(true);
    }
}
