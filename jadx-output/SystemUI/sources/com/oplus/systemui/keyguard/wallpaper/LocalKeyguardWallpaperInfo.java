package com.oplus.systemui.keyguard.wallpaper;

import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LocalKeyguardWallpaperInfo extends KeyguardWallpaperInfo {
    public static final Companion Companion = new Companion();
    public static final String DEFINE_LOCAL_PATH = "default";
    private String filePath;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public LocalKeyguardWallpaperInfo() {
        setMType(0);
        setMColor(-1);
        this.filePath = "default";
    }

    @Override // com.android.keyguard.wallpaper.KeyguardWallpaperInfo
    public String getFilePath() {
        return "default";
    }

    @Override // com.android.keyguard.wallpaper.KeyguardWallpaperInfo
    public void setFilePath(String str) {
        this.filePath = str;
    }
}
