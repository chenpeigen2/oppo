package com.android.systemui.media.remedia.ui.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaCarouselVisibility {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MediaCarouselVisibility[] $VALUES;
    public static final MediaCarouselVisibility WhenAnyCardIsActive;
    public static final MediaCarouselVisibility WhenNotEmpty;

    static {
        MediaCarouselVisibility mediaCarouselVisibility = new MediaCarouselVisibility("WhenNotEmpty", 0);
        WhenNotEmpty = mediaCarouselVisibility;
        MediaCarouselVisibility mediaCarouselVisibility2 = new MediaCarouselVisibility("WhenAnyCardIsActive", 1);
        WhenAnyCardIsActive = mediaCarouselVisibility2;
        MediaCarouselVisibility[] mediaCarouselVisibilityArr = {mediaCarouselVisibility, mediaCarouselVisibility2};
        $VALUES = mediaCarouselVisibilityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaCarouselVisibilityArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MediaCarouselVisibility valueOf(String str) {
        return (MediaCarouselVisibility) Enum.valueOf(MediaCarouselVisibility.class, str);
    }

    public static MediaCarouselVisibility[] values() {
        return (MediaCarouselVisibility[]) $VALUES.clone();
    }
}
