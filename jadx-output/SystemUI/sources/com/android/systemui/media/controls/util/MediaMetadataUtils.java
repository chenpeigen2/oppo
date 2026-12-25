package com.android.systemui.media.controls.util;

import android.media.MediaMetadata;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaMetadataUtils {
    public static final MediaMetadataUtils INSTANCE = new MediaMetadataUtils();
    private static final String[] ARTWORK_BITMAP_KEYS = {"android.media.metadata.ART", "android.media.metadata.ALBUM_ART", "android.media.metadata.DISPLAY_ICON"};

    public static final MediaMetadata copyWithoutArtworkBitmaps(MediaMetadata mediaMetadata) {
        if (mediaMetadata == null) {
            return null;
        }
        MediaMetadata.Builder builder = new MediaMetadata.Builder(mediaMetadata);
        for (String str : ARTWORK_BITMAP_KEYS) {
            builder.putBitmap(str, null);
        }
        return builder.build();
    }
}
