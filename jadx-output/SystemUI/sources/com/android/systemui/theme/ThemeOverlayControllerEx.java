package com.android.systemui.theme;

import android.app.WallpaperColors;
import android.content.Context;
import android.os.Handler;
import android.util.SparseArray;
import com.android.systemui.util.settings.SecureSettings;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ThemeOverlayControllerEx {
    private final List<OverlayCommitListener> commitListeners = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OverlayCommitListener {
    }

    public void addOverlayCommitListener(OverlayCommitListener overlayCommitListener) {
        this.commitListeners.add(overlayCommitListener);
    }

    public void initStart() {
    }

    public boolean isNeedDelayWallpaperHandle(Runnable runnable) {
        return false;
    }

    public boolean monoIcon(Context context) {
        return false;
    }

    public void notifyUxDesignMono(Context context, WallpaperColors wallpaperColors, int i, int i2) {
    }

    public boolean onUserChanged(Context context, SecureSettings secureSettings, int i) {
        return false;
    }

    public void removeOverlayCommitListener(OverlayCommitListener overlayCommitListener) {
        this.commitListeners.remove(overlayCommitListener);
    }

    public boolean scheduleReevaluate(Handler handler, boolean z, Consumer<Boolean> consumer) {
        return false;
    }

    public boolean start(Context context, SecureSettings secureSettings, int i, Function1 function1) {
        return false;
    }

    public boolean updateColorConfig(Context context, WallpaperColors wallpaperColors, int i, int i2, boolean z, int i3) {
        return true;
    }

    public boolean updateCurrentColorsIfNeed(Context context, int i, int i2, WallpaperColors wallpaperColors, SparseArray<WallpaperColors> sparseArray, int i3) {
        return false;
    }

    public void updateFoldState(int i) {
    }

    public void updateWallpaperId(int i, int i2) {
    }
}
