package com.oplus.systemui.keyguard.anim;

import android.app.WallpaperColors;
import android.app.WallpaperManager;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusWallpaperAnimControllerImpl$wallpaperSystemChangeListener$2$1 implements WallpaperManager.OnColorsChangedListener {
    public /* synthetic */ OplusWallpaperAnimControllerImpl this$0;

    public final void onColorsChanged(WallpaperColors wallpaperColors, int i, int i2) {
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(currentUser, "OplusWallpaperAnimControllerImpl-->", "SystemUi--Keyguard", FloatList$$ExternalSyntheticOutline0.m("onColorsChanged w=", i, i2, " user=", " curUser="));
        }
        if (i2 == currentUser && (i & 2) == 2) {
            OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = this.this$0;
            OplusWallpaperAnimControllerImpl.Companion companion = OplusWallpaperAnimControllerImpl.Companion;
            oplusWallpaperAnimControllerImpl.onSystemWallpaperChange(i, false);
        }
    }

    @Override // android.app.WallpaperManager.OnColorsChangedListener
    public final void onColorsChanged(WallpaperColors wallpaperColors, int i) {
    }
}
