package com.oplus.systemui.keyguard.wallpaper.pictorial.haokan;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HKPictorialWallpaperInfo extends PictorialWallpaperInfo {
    public boolean mIsValidWallpaper;
    public String mLiftImg;
    public String mLogoImg;
    public String mLogoText;
    public boolean mNeedPWD;
    public int mShowTagline;
    public String mSubTitle;
    public String mTaglineBackgroundColor;
    public String mTaglineCtaBackgroundColor;
    public String mUuid;

    public boolean getIsValidWallpaper() {
        return this.mIsValidWallpaper;
    }

    public String getLiftImg() {
        return this.mLiftImg;
    }

    public String getLogoImg() {
        return this.mLogoImg;
    }

    public String getLogoText() {
        return this.mLogoText;
    }

    public boolean getNeedPWD() {
        return this.mNeedPWD;
    }

    public int getShowTagline() {
        return this.mShowTagline;
    }

    public String getSubTitle() {
        return this.mSubTitle;
    }

    public String getTaglineBackgroundColor() {
        return this.mTaglineBackgroundColor;
    }

    public String getTaglineCtaBackgroundColor() {
        return this.mTaglineCtaBackgroundColor;
    }

    public String getUuid() {
        return this.mUuid;
    }

    public void setIsValidWallpaper(boolean z) {
        this.mIsValidWallpaper = z;
    }

    public void setLiftImg(String str) {
        this.mLiftImg = str;
    }

    public void setLogoImg(String str) {
        this.mLogoImg = str;
    }

    public void setLogoText(String str) {
        this.mLogoText = str;
    }

    public void setNeedPWD(boolean z) {
        this.mNeedPWD = z;
    }

    public void setShowTagline(int i) {
        this.mShowTagline = i;
    }

    public void setSubTitle(String str) {
        this.mSubTitle = str;
    }

    public void setTaglineBackgroundColor(String str) {
        this.mTaglineBackgroundColor = str;
    }

    public void setTaglineCtaBackgroundColor(String str) {
        this.mTaglineCtaBackgroundColor = str;
    }

    public void setUuid(String str) {
        this.mUuid = str;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo
    public final String toString() {
        StringBuilder sb = new StringBuilder("HKPictorialWallpaperInfo{");
        sb.append(super.toString());
        sb.append("mUuid='");
        sb.append(this.mUuid);
        sb.append("', mIsValidWallpaper=");
        sb.append(this.mIsValidWallpaper);
        sb.append(", mNeedPWD=");
        sb.append(this.mNeedPWD);
        sb.append(", mShowTagline=");
        sb.append(this.mShowTagline);
        sb.append(", mLogoImg='");
        sb.append(this.mLogoImg);
        sb.append("', mLiftImg='");
        sb.append(this.mLiftImg);
        sb.append("', mLogoText='");
        sb.append(this.mLogoText);
        sb.append("', mSubTitle='");
        sb.append(this.mSubTitle);
        sb.append("', mTaglineBackgroundColor='");
        sb.append(this.mTaglineBackgroundColor);
        sb.append("', mTaglineCtaBackgroundColor='");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, this.mTaglineCtaBackgroundColor, "'}");
    }
}
