package com.oplus.systemui.keyguard.wallpaper.pictorial.glance;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VerticalPictorialWallpaperInfo extends PictorialWallpaperInfo {
    public int mCTColor;
    public int mCTMargin;
    public int mContentType;
    public String mTTContextBackgroundColor;
    public String mTTCtaBackgroundColor;
    public String mTTCtaText;
    public String mTTGlanceContextIcon;
    public String mTTGlanceContextText;
    public String mTTIconUrl;
    public boolean mTTIsRibbonTappable;
    public String mTTRibbonBackgroundColor;
    public String mTTSubText;
    public String mTTTitle;
    public long mUpdateTime;
    public String mUuid;

    public VerticalPictorialWallpaperInfo(PictorialWallpaperInfo pictorialWallpaperInfo) {
        super(pictorialWallpaperInfo);
        this.mCTColor = -1;
        setColor(pictorialWallpaperInfo.getMColor());
        setImageId(pictorialWallpaperInfo.getImageId());
        setGroupId(pictorialWallpaperInfo.getGroupId());
        setGroupType(pictorialWallpaperInfo.getGroupType());
        setFileUri(pictorialWallpaperInfo.getFileUri());
        setClickText(pictorialWallpaperInfo.getClickText());
        setTextTitle(pictorialWallpaperInfo.getTextTitle());
        setTextContent(pictorialWallpaperInfo.getTextContent());
        setWebUrl(pictorialWallpaperInfo.getWebUrl());
        setDeepLink(pictorialWallpaperInfo.getDeepLink());
        setInstantAppLink(pictorialWallpaperInfo.getInstantAppLink());
        setFilePath(pictorialWallpaperInfo.getFilePath());
        setCopyrightDesc(pictorialWallpaperInfo.getCopyrightDesc());
        setTitleSize(pictorialWallpaperInfo.getTitleSize());
        setTitleColor(pictorialWallpaperInfo.getTitleColor());
        setContentSize(pictorialWallpaperInfo.getContentSize());
        setContentColor(pictorialWallpaperInfo.getContentColor());
        setMoreButtonSize(pictorialWallpaperInfo.getMoreButtonSize());
        setMoreButtonColor(pictorialWallpaperInfo.getMoreButtonColor());
        setMoreButtonBgRes(pictorialWallpaperInfo.getMoreButtonBgRes());
        setMoreButtonBg(pictorialWallpaperInfo.getMoreButtonBg());
        setMoreButtonBgRes(pictorialWallpaperInfo.getMoreButtonPressedBgRes());
        setMoreButtonPressedBg(pictorialWallpaperInfo.getMoreButtonPressedBg());
        setMoreButtonMarginLeft(pictorialWallpaperInfo.getMoreButtonMarginLeft());
        setNextWallpaper(pictorialWallpaperInfo.getPreloadWallpaper());
        setWallpaperDrawable(pictorialWallpaperInfo.getWallpaperDrawable());
        setClickDetailIntent(pictorialWallpaperInfo.getClickDetailIntent());
        setSourceName(pictorialWallpaperInfo.getSourceName());
        if (pictorialWallpaperInfo instanceof VerticalPictorialWallpaperInfo) {
            VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo = (VerticalPictorialWallpaperInfo) pictorialWallpaperInfo;
            setContentType(verticalPictorialWallpaperInfo.getContentType());
            setUpdateTime(verticalPictorialWallpaperInfo.getUpdateTime());
            setUuid(verticalPictorialWallpaperInfo.getUuid());
            setContentTypeMargin(verticalPictorialWallpaperInfo.getContentTypeMargin());
            setContentTypeColor(verticalPictorialWallpaperInfo.getContentTypeColor());
            setTTIsRibbonTappable(verticalPictorialWallpaperInfo.mTTIsRibbonTappable);
            setTTTitle(verticalPictorialWallpaperInfo.getTTTitle());
            setTTRibbonBackgroundColor(verticalPictorialWallpaperInfo.getTTRibbonBackgroundColor());
            setTTCtaText(verticalPictorialWallpaperInfo.getTTCtaText());
            setTTCtaBackgroundColor(verticalPictorialWallpaperInfo.getTTCtaBackgroundColor());
            setTTIconUrl(verticalPictorialWallpaperInfo.getTTIconUrl());
            setTTGlanceContextIcon(verticalPictorialWallpaperInfo.getTTGlanceContextIcon());
            setTTGlanceContextText(verticalPictorialWallpaperInfo.getTTGlanceContextText());
            setTTContextBackgroundColor(verticalPictorialWallpaperInfo.getTTContextBackgroundColor());
            setTTSubText(verticalPictorialWallpaperInfo.getTTSubText());
        }
    }

    public int getContentType() {
        return this.mContentType;
    }

    public int getContentTypeColor() {
        return this.mCTColor;
    }

    public int getContentTypeMargin() {
        return this.mCTMargin;
    }

    public String getTTContextBackgroundColor() {
        return this.mTTContextBackgroundColor;
    }

    public String getTTCtaBackgroundColor() {
        return this.mTTCtaBackgroundColor;
    }

    public String getTTCtaText() {
        return this.mTTCtaText;
    }

    public String getTTGlanceContextIcon() {
        return this.mTTGlanceContextIcon;
    }

    public String getTTGlanceContextText() {
        return this.mTTGlanceContextText;
    }

    public String getTTIconUrl() {
        return this.mTTIconUrl;
    }

    public String getTTRibbonBackgroundColor() {
        return this.mTTRibbonBackgroundColor;
    }

    public String getTTSubText() {
        return this.mTTSubText;
    }

    public String getTTTitle() {
        return this.mTTTitle;
    }

    public long getUpdateTime() {
        return this.mUpdateTime;
    }

    public String getUuid() {
        return this.mUuid;
    }

    public void setContentType(int i) {
        this.mContentType = i;
    }

    public void setContentTypeColor(int i) {
        this.mCTColor = i;
    }

    public void setContentTypeMargin(int i) {
        this.mCTMargin = i;
    }

    public void setTTContextBackgroundColor(String str) {
        this.mTTContextBackgroundColor = str;
    }

    public void setTTCtaBackgroundColor(String str) {
        this.mTTCtaBackgroundColor = str;
    }

    public void setTTCtaText(String str) {
        this.mTTCtaText = str;
    }

    public void setTTGlanceContextIcon(String str) {
        this.mTTGlanceContextIcon = str;
    }

    public void setTTGlanceContextText(String str) {
        this.mTTGlanceContextText = str;
    }

    public void setTTIconUrl(String str) {
        this.mTTIconUrl = str;
    }

    public void setTTIsRibbonTappable(boolean z) {
        this.mTTIsRibbonTappable = z;
    }

    public void setTTRibbonBackgroundColor(String str) {
        this.mTTRibbonBackgroundColor = str;
    }

    public void setTTSubText(String str) {
        this.mTTSubText = str;
    }

    public void setTTTitle(String str) {
        this.mTTTitle = str;
    }

    public void setUpdateTime(long j) {
        this.mUpdateTime = j;
    }

    public void setUuid(String str) {
        this.mUuid = str;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo
    public final String toString() {
        StringBuilder sb = new StringBuilder("VerticalPictorialWallpaperInfo{mContentType=");
        sb.append(this.mContentType);
        sb.append(", mUpdateTime=");
        sb.append(this.mUpdateTime);
        sb.append(", mUuid='");
        sb.append(this.mUuid);
        sb.append("', mCTColor=");
        sb.append(this.mCTColor);
        sb.append(", mCTMargin=");
        sb.append(this.mCTMargin);
        sb.append(", mTTIsRibbonTappable=");
        sb.append(this.mTTIsRibbonTappable);
        sb.append(", mTTTitle='");
        sb.append(this.mTTTitle);
        sb.append("', mTTRibbonBackgroundColor=");
        sb.append(this.mTTRibbonBackgroundColor);
        sb.append(", mTTCtaText='");
        sb.append(this.mTTCtaText);
        sb.append("', mTTCtaBackgroundColor=");
        sb.append(this.mTTCtaBackgroundColor);
        sb.append(", mTTIconUrl='");
        sb.append(this.mTTIconUrl);
        sb.append("', mTTGlanceContextIcon='");
        sb.append(this.mTTGlanceContextIcon);
        sb.append("', mTTGlanceContextText='");
        sb.append(this.mTTGlanceContextText);
        sb.append("', mTTContextBackgroundColor=");
        sb.append(this.mTTContextBackgroundColor);
        sb.append(", mTTSubText='");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, this.mTTSubText, "'}");
    }
}
