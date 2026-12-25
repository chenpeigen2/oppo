package com.android.systemui.wallpapers.domain.interactor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DisplayWallpaperPresentationInteractor {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WallpaperPresentationType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WallpaperPresentationType[] $VALUES;
        public static final WallpaperPresentationType KEYGUARD;
        public static final WallpaperPresentationType NONE;
        public static final WallpaperPresentationType PROVISIONING;

        static {
            WallpaperPresentationType wallpaperPresentationType = new WallpaperPresentationType("NONE", 0);
            NONE = wallpaperPresentationType;
            WallpaperPresentationType wallpaperPresentationType2 = new WallpaperPresentationType("PROVISIONING", 1);
            PROVISIONING = wallpaperPresentationType2;
            WallpaperPresentationType wallpaperPresentationType3 = new WallpaperPresentationType("KEYGUARD", 2);
            KEYGUARD = wallpaperPresentationType3;
            WallpaperPresentationType[] wallpaperPresentationTypeArr = {wallpaperPresentationType, wallpaperPresentationType2, wallpaperPresentationType3};
            $VALUES = wallpaperPresentationTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(wallpaperPresentationTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static WallpaperPresentationType valueOf(String str) {
            return (WallpaperPresentationType) Enum.valueOf(WallpaperPresentationType.class, str);
        }

        public static WallpaperPresentationType[] values() {
            return (WallpaperPresentationType[]) $VALUES.clone();
        }
    }

    StateFlow getPresentationFactoryFlow();
}
