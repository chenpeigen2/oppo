package com.android.launcher3.icons.mono;

import android.graphics.Bitmap;
import android.graphics.Paint;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.FastBitmapDrawable;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import com.android.launcher3.icons.IconShape;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ThemedIconInfo implements FastBitmapDrawableDelegate.DelegateFactory {
    public final int colorBg;
    public final int colorFg;
    private final Bitmap mono;

    public ThemedIconInfo(Bitmap bitmap, int i, int i2) {
        this.mono = bitmap;
        this.colorBg = i;
        this.colorFg = i2;
    }

    public final int getColorBg() {
        return this.colorBg;
    }

    public final int getColorFg() {
        return this.colorFg;
    }

    public final Bitmap getMono() {
        return this.mono;
    }

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate.DelegateFactory
    public ThemedIconDelegate newDelegate(BitmapInfo bitmapInfo, IconShape iconShape, Paint paint, FastBitmapDrawable fastBitmapDrawable) {
        return new ThemedIconDelegate(this, bitmapInfo, paint);
    }
}
