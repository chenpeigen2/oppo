package com.oplus.systemui.keyguard.wallpaper.uiengine;

import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class EngineWallpaperInfo extends KeyguardWallpaperInfo {
    public static final Companion Companion = new Companion();
    private static final String DEFINE_ENGINE_PATH = "engine";
    private String filePath;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public EngineWallpaperInfo() {
        setMType(2);
        setMColor(-1);
        this.filePath = DEFINE_ENGINE_PATH;
    }

    @Override // com.android.keyguard.wallpaper.KeyguardWallpaperInfo
    public String getFilePath() {
        return DEFINE_ENGINE_PATH;
    }

    @Override // com.android.keyguard.wallpaper.KeyguardWallpaperInfo
    public void setFilePath(String str) {
        this.filePath = str;
    }
}
