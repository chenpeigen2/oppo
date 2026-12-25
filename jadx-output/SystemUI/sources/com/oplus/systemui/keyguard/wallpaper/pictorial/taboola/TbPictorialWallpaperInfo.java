package com.oplus.systemui.keyguard.wallpaper.pictorial.taboola;

import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TbPictorialWallpaperInfo extends PictorialWallpaperInfo {
    public int mContentType;
    public String mLiftImg;
    public String mLogoImg;
    public String mLogoText;
    public String mSubtitle;
    public String mTaglineBackgroundColor;
    public String mTaglineCtaBackgroundColor;
    public String mUuid;

    public int getContentType() {
        return this.mContentType;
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

    public String getSubtitle() {
        return this.mSubtitle;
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

    public void setContentType(int i) {
        this.mContentType = i;
    }

    public void setLiftIcon(String str) {
        this.mLiftImg = str;
    }

    public void setLogoImg(String str) {
        this.mLogoImg = str;
    }

    public void setLogoText(String str) {
        this.mLogoText = str;
    }

    public void setSubtitle(String str) {
        this.mSubtitle = str;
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
}
