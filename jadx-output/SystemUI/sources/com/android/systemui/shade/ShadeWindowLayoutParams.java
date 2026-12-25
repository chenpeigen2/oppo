package com.android.systemui.shade;

import android.content.Context;
import android.os.Binder;
import android.view.WindowManager;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeWindowLayoutParams {
    public static final ShadeWindowLayoutParams INSTANCE = new ShadeWindowLayoutParams();

    public final WindowManager.LayoutParams create(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2040, -2147221432, -3);
        layoutParams.token = new Binder();
        layoutParams.gravity = 48;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.setTitle(KeyguardRapidUnlockUtils.KEYGUARD_LAYER_NAME);
        layoutParams.packageName = context.getPackageName();
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.privateFlags |= 512;
        return layoutParams;
    }
}
