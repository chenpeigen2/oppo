package com.android.keyguard.wallpaper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class KeyguardWallpaperInfo {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardWallpaperInfo";
    public int brightnessClockValue;
    public int brightnessLeftValue;
    public int brightnessRightValue;
    private String fileUnzipUri;
    public int mColor = -1;
    public int mType;
    public int pictorialImageType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public int getBrightnessClockValue() {
        return this.brightnessClockValue;
    }

    public int getBrightnessLeftValue() {
        return this.brightnessLeftValue;
    }

    public int getBrightnessRightValue() {
        return this.brightnessRightValue;
    }

    public abstract String getFilePath();

    public String getFileUnzipUri() {
        return this.fileUnzipUri;
    }

    public final int getMColor() {
        return this.mColor;
    }

    public final int getMType() {
        return this.mType;
    }

    public int getPictorialImageType() {
        return this.pictorialImageType;
    }

    public final boolean isEngineType() {
        return this.mType == 2;
    }

    public final boolean isPictorialType() {
        return this.mType == 1;
    }

    public void setBrightnessClockValue(int i) {
        this.brightnessClockValue = i;
    }

    public void setBrightnessLeftValue(int i) {
        this.brightnessLeftValue = i;
    }

    public void setBrightnessRightValue(int i) {
        this.brightnessRightValue = i;
    }

    public final KeyguardWallpaperInfo setColor(int i) {
        this.mColor = i;
        return this;
    }

    public abstract void setFilePath(String str);

    public void setFileUnzipUri(String str) {
        this.fileUnzipUri = str;
    }

    public final void setMColor(int i) {
        this.mColor = i;
    }

    public final void setMType(int i) {
        this.mType = i;
    }

    public void setPictorialImageType(int i) {
        this.pictorialImageType = i;
    }
}
