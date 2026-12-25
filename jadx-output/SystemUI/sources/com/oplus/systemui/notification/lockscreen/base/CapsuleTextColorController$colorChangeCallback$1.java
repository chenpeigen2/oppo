package com.oplus.systemui.notification.lockscreen.base;

import android.graphics.Bitmap;
import android.util.Log;
import com.android.systemui.keyguard.helper.ColorChangeCallback;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleTextColorController$colorChangeCallback$1 implements ColorChangeCallback {
    public /* synthetic */ CapsuleTextColorController this$0;

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public /* bridge */ /* synthetic */ void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        super.onColorBitmapChanged(z, bitmap);
    }

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public final void onColorChanged(int i, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m("onColorChanged isLight: ", " color: #", Integer.toHexString(i).toUpperCase(Locale.ROOT), z, "CapsuleTextColorController-->"));
        }
        CapsuleTextColorController capsuleTextColorController = this.this$0;
        capsuleTextColorController.keyguardLightColor = z;
        capsuleTextColorController.applyNewTextColorModel("keyguardColorChange");
    }
}
