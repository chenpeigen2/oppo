package com.oplus.systemui.keyguard.wallpaper;

import android.app.WallpaperColors;
import android.app.WallpaperManager;
import com.android.systemui.DependencyEx;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LocalWallpaperHelper$colorChangeListener$1 implements WallpaperManager.OnColorsChangedListener {
    public /* synthetic */ LocalWallpaperHelper this$0;

    public final void onColorsChanged(WallpaperColors wallpaperColors, int i, int i2) {
        LocalWallpaperHelper localWallpaperHelper = this.this$0;
        if (localWallpaperHelper.mDisable) {
            KgdLogUtil.i("LocalWallpaperHelper", "onWallpaperChanged: disable");
            return;
        }
        boolean z = false;
        boolean z2 = (131074 & i) != 0;
        if (KeyguardUtils.Companion.isDefaultKeyguardInSettings(localWallpaperHelper.mContext) && !((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isAutoPlaySwitchOn()) {
            z = true;
        }
        StringBuilder sb = new StringBuilder("onWallpaperChanged: ");
        sb.append(wallpaperColors);
        sb.append(", which: ");
        sb.append(i);
        sb.append(", userId: ");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i2, " isEnable: ", " lockWallpaperUpdate:", sb, z);
        OplusChargeAnimController$$ExternalSyntheticOutline0.m("LocalWallpaperHelper", sb, z2);
        if (z2) {
            FeatureOption.INSTANCE.getClass();
            boolean zIsFoldDevice = FeatureOption.isFoldDevice();
            LocalWallpaperHelper localWallpaperHelper2 = this.this$0;
            if (zIsFoldDevice) {
                LocalWallpaperHelper.access$handleFoldWallpaperChange(localWallpaperHelper2);
            } else {
                localWallpaperHelper2.updateAndSetWallpaper();
            }
        }
    }

    @Override // android.app.WallpaperManager.OnColorsChangedListener
    public final void onColorsChanged(WallpaperColors wallpaperColors, int i) {
    }
}
