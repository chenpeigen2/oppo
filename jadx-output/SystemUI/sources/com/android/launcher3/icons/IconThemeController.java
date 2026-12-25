package com.android.launcher3.icons;

import android.content.Context;
import android.graphics.drawable.AdaptiveIconDrawable;
import com.android.launcher3.BadgeProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface IconThemeController {
    AdaptiveIconDrawable createThemedAdaptiveIcon(Context context, AdaptiveIconDrawable adaptiveIconDrawable, BitmapInfo bitmapInfo);

    ThemedBitmap createThemedBitmap(AdaptiveIconDrawable adaptiveIconDrawable, BitmapInfo bitmapInfo, BaseIconFactory baseIconFactory, SourceHint sourceHint);

    ThemedBitmap decode(byte[] bArr, BitmapInfo bitmapInfo, BaseIconFactory baseIconFactory, SourceHint sourceHint);

    default BadgeProvider getBadgeProvider() {
        return BadgeProvider.DefaultBadgeProvider.INSTANCE;
    }

    String getThemeID();
}
