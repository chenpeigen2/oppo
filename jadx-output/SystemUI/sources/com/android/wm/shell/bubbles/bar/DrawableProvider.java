package com.android.wm.shell.bubbles.bar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.launcher3.icons.BitmapInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface DrawableProvider {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final DrawableProvider forInfo(final BitmapInfo bitmapInfo) {
            return new DrawableProvider() { // from class: com.android.wm.shell.bubbles.bar.DrawableProvider$Companion$forInfo$1
                @Override // com.android.wm.shell.bubbles.bar.DrawableProvider
                public final Drawable getDrawable(Context context) {
                    return BitmapInfo.newIcon$default(bitmapInfo, context, 0, 6);
                }
            };
        }

        @SuppressLint({"UseCompatLoadingForDrawables"})
        public final DrawableProvider forResource(final int i) {
            return new DrawableProvider() { // from class: com.android.wm.shell.bubbles.bar.DrawableProvider$Companion$forResource$1
                @Override // com.android.wm.shell.bubbles.bar.DrawableProvider
                public final Drawable getDrawable(Context context) {
                    Drawable drawable = context.getDrawable(i);
                    drawable.getClass();
                    return drawable;
                }
            };
        }
    }

    static DrawableProvider forInfo(BitmapInfo bitmapInfo) {
        return Companion.forInfo(bitmapInfo);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    static DrawableProvider forResource(int i) {
        return Companion.forResource(i);
    }

    Drawable getDrawable(Context context);
}
