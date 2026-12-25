package com.android.launcher3.icons.mono;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.ClockDrawableWrapper;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import com.android.launcher3.icons.ThemedBitmap;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ClockThemedBitmap implements ThemedBitmap {
    private final ClockDrawableWrapper.ClockAnimationInfo animInfo;
    private final Function1 colorProvider;

    public ClockThemedBitmap(ClockDrawableWrapper.ClockAnimationInfo clockAnimationInfo, Function1 function1) {
        this.animInfo = clockAnimationInfo;
        this.colorProvider = function1;
    }

    @Override // com.android.launcher3.icons.ThemedBitmap
    public FastBitmapDrawableDelegate.DelegateFactory newDelegateFactory(BitmapInfo bitmapInfo, Context context) {
        ColorList colorList = (ColorList) this.colorProvider.invoke(context);
        return ClockDrawableWrapper.ClockAnimationInfo.copy$default(this.animInfo, null, colorList.getIconForegroundColor(), new LinearGradient(0.0f, 0.0f, 1.0f, 1.0f, colorList.getIconBackgroundColor(), colorList.getIconBackgroundColor(), Shader.TileMode.CLAMP), 127);
    }

    @Override // com.android.launcher3.icons.ThemedBitmap
    public byte[] serialize() {
        return new byte[0];
    }
}
