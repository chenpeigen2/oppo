package com.android.launcher3.icons.mono;

import android.content.Context;
import android.graphics.Bitmap;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import com.android.launcher3.icons.ThemedBitmap;
import java.nio.ByteBuffer;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MonoThemedBitmap implements ThemedBitmap {
    public static final Companion Companion = new Companion();
    private final Function1 colorProvider;
    private final Double luminanceDelta;
    private final Bitmap mono;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MonoThemedBitmap(Bitmap bitmap, Function1 function1, Double d) {
        this.mono = bitmap;
        this.colorProvider = function1;
        this.luminanceDelta = d;
    }

    public final Double getLuminanceDelta() {
        return this.luminanceDelta;
    }

    public final Bitmap getMono() {
        return this.mono;
    }

    public final ColorList getUpdatedColors(Context context) {
        return this.luminanceDelta != null ? (ColorList) new ColorAdapter().adaptedColorProvider(this.colorProvider).invoke(context) : (ColorList) this.colorProvider.invoke(context);
    }

    @Override // com.android.launcher3.icons.ThemedBitmap
    public FastBitmapDrawableDelegate.DelegateFactory newDelegateFactory(BitmapInfo bitmapInfo, Context context) {
        ColorList updatedColors = getUpdatedColors(context);
        return new ThemedIconInfo(this.mono, updatedColors.getIconBackgroundColor(), updatedColors.getIconForegroundColor());
    }

    @Override // com.android.launcher3.icons.ThemedBitmap
    public byte[] serialize() {
        int height = this.mono.getHeight() * this.mono.getWidth();
        if (this.luminanceDelta == null) {
            byte[] bArr = new byte[height];
            this.mono.copyPixelsToBuffer(ByteBuffer.wrap(bArr));
            return bArr;
        }
        byte[] bArr2 = new byte[height + 8];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr2);
        this.mono.copyPixelsToBuffer(byteBufferWrap);
        byteBufferWrap.asDoubleBuffer().put(this.luminanceDelta.doubleValue());
        return bArr2;
    }
}
