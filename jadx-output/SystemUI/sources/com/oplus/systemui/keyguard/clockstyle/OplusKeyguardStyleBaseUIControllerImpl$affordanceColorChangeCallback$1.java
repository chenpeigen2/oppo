package com.oplus.systemui.keyguard.clockstyle;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.android.systemui.keyguard.helper.ColorChangeCallback;
import com.oplus.keyguard.plugin.BaseUIPlugin;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardStyleBaseUIControllerImpl$affordanceColorChangeCallback$1 implements ColorChangeCallback {
    public /* synthetic */ OplusKeyguardStyleBaseUIControllerImpl this$0;

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public /* bridge */ /* synthetic */ void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        super.onColorBitmapChanged(z, bitmap);
    }

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public final void onColorChanged(int i, boolean z) {
        BaseUIPlugin baseUIPlugin = this.this$0.baseUIPlugin;
        baseUIPlugin.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isLight", z);
        bundle.putInt(LauncherMessenger.KEY_COLOR, i);
        baseUIPlugin.sendCommand("setBottomAreaColor", bundle);
    }
}
