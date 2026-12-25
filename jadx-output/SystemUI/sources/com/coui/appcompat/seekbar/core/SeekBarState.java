package com.coui.appcompat.seekbar.core;

import android.content.res.ColorStateList;
import com.coui.appcompat.seekbar.handler.IOrientationHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SeekBarState {
    public static final Companion Companion = new Companion();
    public int backgroundColor;
    private ColorStateList backgroundColorStateList;
    public float backgroundEnlargeScale;
    public float backgroundHeight;
    public float backgroundRadius;
    public float backgroundRadiusEnlargeScale;
    public float backgroundRoundCornerWeight;
    public int centerX;
    public int centerY;
    public float curBackgroundHeight;
    public float curBackgroundRadius;
    public float curPaddingVertical;
    public float curProgressHeight;
    public float curProgressRadius;
    public float curThumbRadius;
    public float drawProgressScale;
    public float heightBottomDeformedDownValue;
    public float heightBottomDeformedUpValue;
    public float heightTopDeformedDownValue;
    public float heightTopDeformedUpValue;
    public int interactionMin;
    public boolean isBumpingEdges;
    public boolean isDragging;
    public boolean isRtl;
    public boolean isStartFromMiddle;
    public boolean isVertical;
    public int maxHeight;
    public int min;
    public int moveType;
    public int oldProgress;
    private IOrientationHandler orientationHandler;
    public float padding;
    public float paddingHorizontal;
    public float paddingVertical;
    public int progress;
    public int progressColor;
    private ColorStateList progressColorStateList;
    public float progressEnd;
    public float progressEnlargeScale;
    public float progressHeight;
    public float progressRadius;
    public float progressRadiusEnlargeScale;
    public float progressRoundCornerWeight;
    public float progressStart;
    public float scale;
    public int secondaryProgress;
    public int secondaryProgressColor;
    public float secondaryProgressScale;
    public int sectionActiveMarkColor;
    public int sectionInactiveMarkColor;
    public float sectionMarkRadius;
    public int seekbarMinWidth;
    public boolean showGlitterEffect;
    public boolean showText;
    public int textColor;
    private String textContent;
    public float textMarginTop;
    public int thumbColor;
    private ColorStateList thumbColorStateList;
    public float thumbMaxRadius;
    public float thumbOutRadius;
    public float thumbPosition;
    public float thumbRadius;
    public int thumbShadowColor;
    public float thumbShadowOffsetY;
    public int thumbShadowRadiusSize;
    public boolean useSeparateProgressAndThumbScale;
    private COUISeekBarCore view;
    public float widthDeformedValue;
    public int max = 100;
    public float sectionThumbX = -1.0f;
    public boolean showProgress = true;
    public boolean showThumb = true;
    public boolean showSecondaryProgress = true;
    public boolean isSupportDeformation = true;
    public boolean extendProgressRectForRoundCorner = true;
    public boolean isPhysicalEnabled = true;
    public boolean enableVibrator = true;
    public boolean enableAdaptiveVibrator = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final ColorStateList getBackgroundColorStateList() {
        return this.backgroundColorStateList;
    }

    public final float getBackgroundEnlargeScale() {
        return this.backgroundEnlargeScale;
    }

    public final float getBackgroundHeight() {
        return this.backgroundHeight;
    }

    public final float getBackgroundRadius() {
        return this.backgroundRadius;
    }

    public final float getBackgroundRadiusEnlargeScale() {
        return this.backgroundRadiusEnlargeScale;
    }

    public final float getBackgroundRoundCornerWeight() {
        return this.backgroundRoundCornerWeight;
    }

    public final int getCenterX() {
        return this.centerX;
    }

    public final int getCenterY() {
        return this.centerY;
    }

    public final float getCurBackgroundHeight() {
        return this.curBackgroundHeight;
    }

    public final float getCurBackgroundRadius() {
        return this.curBackgroundRadius;
    }

    public final float getCurPaddingVertical() {
        return this.curPaddingVertical;
    }

    public final float getCurProgressHeight() {
        return this.curProgressHeight;
    }

    public final float getCurProgressRadius() {
        return this.curProgressRadius;
    }

    public final float getCurThumbRadius() {
        return this.curThumbRadius;
    }

    public final float getDrawProgressScale() {
        return this.drawProgressScale;
    }

    public final boolean getEnableAdaptiveVibrator() {
        return this.enableAdaptiveVibrator;
    }

    public final boolean getEnableVibrator() {
        return this.enableVibrator;
    }

    public final boolean getExtendProgressRectForRoundCorner() {
        return this.extendProgressRectForRoundCorner;
    }

    public final float getHeightBottomDeformedDownValue() {
        return this.heightBottomDeformedDownValue;
    }

    public final float getHeightBottomDeformedUpValue() {
        return this.heightBottomDeformedUpValue;
    }

    public final float getHeightTopDeformedDownValue() {
        return this.heightTopDeformedDownValue;
    }

    public final float getHeightTopDeformedUpValue() {
        return this.heightTopDeformedUpValue;
    }

    public final int getInteractionMin() {
        return this.interactionMin;
    }

    public final int getMax() {
        return this.max;
    }

    public final int getMaxHeight() {
        return this.maxHeight;
    }

    public final int getMin() {
        return this.min;
    }

    public final int getMoveType() {
        return this.moveType;
    }

    public final int getOldProgress() {
        return this.oldProgress;
    }

    public final IOrientationHandler getOrientationHandler() {
        return this.orientationHandler;
    }

    public final float getPadding() {
        return this.padding;
    }

    public final float getPaddingHorizontal() {
        return this.paddingHorizontal;
    }

    public final float getPaddingVertical() {
        return this.paddingVertical;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final int getProgressColor() {
        return this.progressColor;
    }

    public final ColorStateList getProgressColorStateList() {
        return this.progressColorStateList;
    }

    public final float getProgressEnd() {
        return this.progressEnd;
    }

    public final float getProgressEnlargeScale() {
        return this.progressEnlargeScale;
    }

    public final float getProgressHeight() {
        return this.progressHeight;
    }

    public final float getProgressRadius() {
        return this.progressRadius;
    }

    public final float getProgressRadiusEnlargeScale() {
        return this.progressRadiusEnlargeScale;
    }

    public final float getProgressRoundCornerWeight() {
        return this.progressRoundCornerWeight;
    }

    public final float getProgressStart() {
        return this.progressStart;
    }

    public final float getScale() {
        return this.scale;
    }

    public final int getSecondaryProgress() {
        return this.secondaryProgress;
    }

    public final int getSecondaryProgressColor() {
        return this.secondaryProgressColor;
    }

    public final float getSecondaryProgressScale() {
        return this.secondaryProgressScale;
    }

    public final int getSectionActiveMarkColor() {
        return this.sectionActiveMarkColor;
    }

    public final int getSectionInactiveMarkColor() {
        return this.sectionInactiveMarkColor;
    }

    public final float getSectionMarkRadius() {
        return this.sectionMarkRadius;
    }

    public final float getSectionThumbX() {
        return this.sectionThumbX;
    }

    public final int getSeekbarMinWidth() {
        return this.seekbarMinWidth;
    }

    public final boolean getShowGlitterEffect() {
        return this.showGlitterEffect;
    }

    public final boolean getShowProgress() {
        return this.showProgress;
    }

    public final boolean getShowSecondaryProgress() {
        return this.showSecondaryProgress;
    }

    public final boolean getShowText() {
        return this.showText;
    }

    public final boolean getShowThumb() {
        return this.showThumb;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final String getTextContent() {
        return this.textContent;
    }

    public final float getTextMarginTop() {
        return this.textMarginTop;
    }

    public final int getThumbColor() {
        return this.thumbColor;
    }

    public final ColorStateList getThumbColorStateList() {
        return this.thumbColorStateList;
    }

    public final float getThumbMaxRadius() {
        return this.thumbMaxRadius;
    }

    public final float getThumbOutRadius() {
        return this.thumbOutRadius;
    }

    public final float getThumbPosition() {
        return this.thumbPosition;
    }

    public final float getThumbRadius() {
        return this.thumbRadius;
    }

    public final int getThumbShadowColor() {
        return this.thumbShadowColor;
    }

    public final float getThumbShadowOffsetY() {
        return this.thumbShadowOffsetY;
    }

    public final int getThumbShadowRadiusSize() {
        return this.thumbShadowRadiusSize;
    }

    public final boolean getUseSeparateProgressAndThumbScale() {
        return this.useSeparateProgressAndThumbScale;
    }

    public final COUISeekBarCore getView() {
        return this.view;
    }

    public final float getWidthDeformedValue() {
        return this.widthDeformedValue;
    }

    public final float progressToScale(int i) {
        if (this.max > this.min) {
            return (i - r1) / (r0 - r1);
        }
        return 0.0f;
    }

    public final void setBackgroundColor(int i) {
        this.backgroundColor = i;
    }

    public final void setBackgroundColorStateList$coui_support_seekbar_release(ColorStateList colorStateList) {
        this.backgroundColorStateList = colorStateList;
    }

    public final void setBackgroundEnlargeScale(float f) {
        this.backgroundEnlargeScale = f;
    }

    public final void setBackgroundHeight(float f) {
        this.backgroundHeight = f;
    }

    public final void setBackgroundRadius(float f) {
        this.backgroundRadius = f;
    }

    public final void setBackgroundRadiusEnlargeScale(float f) {
        this.backgroundRadiusEnlargeScale = f;
    }

    public final void setBackgroundRoundCornerWeight(float f) {
        this.backgroundRoundCornerWeight = f;
    }

    public final void setBumpingEdges(boolean z) {
        this.isBumpingEdges = z;
    }

    public final void setCenterX(int i) {
        this.centerX = i;
    }

    public final void setCenterY(int i) {
        this.centerY = i;
    }

    public final void setCurBackgroundHeight(float f) {
        this.curBackgroundHeight = f;
    }

    public final void setCurBackgroundRadius(float f) {
        this.curBackgroundRadius = f;
    }

    public final void setCurPaddingVertical(float f) {
        this.curPaddingVertical = f;
    }

    public final void setCurProgressHeight(float f) {
        this.curProgressHeight = f;
    }

    public final void setCurProgressRadius(float f) {
        this.curProgressRadius = f;
    }

    public final void setCurThumbRadius(float f) {
        this.curThumbRadius = f;
    }

    public final void setDragging(boolean z) {
        this.isDragging = z;
    }

    public final void setDrawProgressScale(float f) {
        this.drawProgressScale = f;
    }

    public final void setEnableAdaptiveVibrator(boolean z) {
        this.enableAdaptiveVibrator = z;
    }

    public final void setEnableVibrator(boolean z) {
        this.enableVibrator = z;
    }

    public final void setExtendProgressRectForRoundCorner(boolean z) {
        this.extendProgressRectForRoundCorner = z;
    }

    public final void setFollowThumb(boolean z) {
    }

    public final void setHeightBottomDeformedDownValue(float f) {
        this.heightBottomDeformedDownValue = f;
    }

    public final void setHeightBottomDeformedUpValue(float f) {
        this.heightBottomDeformedUpValue = f;
    }

    public final void setHeightTopDeformedDownValue(float f) {
        this.heightTopDeformedDownValue = f;
    }

    public final void setHeightTopDeformedUpValue(float f) {
        this.heightTopDeformedUpValue = f;
    }

    public final void setInteractionMin(int i) {
        this.interactionMin = i;
    }

    public final void setMax(int i) {
        this.max = i;
    }

    public final void setMaxHeight(int i) {
        this.maxHeight = i;
    }

    public final void setMin(int i) {
        this.min = i;
    }

    public final void setMoveType(int i) {
        this.moveType = i;
    }

    public final void setOldProgress(int i) {
        this.oldProgress = i;
    }

    public final void setOrientationHandler$coui_support_seekbar_release(IOrientationHandler iOrientationHandler) {
        this.orientationHandler = iOrientationHandler;
    }

    public final void setPadding(float f) {
        this.padding = f;
    }

    public final void setPaddingHorizontal(float f) {
        this.paddingHorizontal = f;
    }

    public final void setPaddingVertical(float f) {
        this.paddingVertical = f;
    }

    public final void setPhysicalEnabled(boolean z) {
        this.isPhysicalEnabled = z;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    public final void setProgressColor(int i) {
        this.progressColor = i;
    }

    public final void setProgressColorStateList$coui_support_seekbar_release(ColorStateList colorStateList) {
        this.progressColorStateList = colorStateList;
    }

    public final void setProgressEnd(float f) {
        this.progressEnd = f;
    }

    public final void setProgressEnlargeScale(float f) {
        this.progressEnlargeScale = f;
    }

    public final void setProgressHeight(float f) {
        this.progressHeight = f;
    }

    public final void setProgressRadius(float f) {
        this.progressRadius = f;
    }

    public final void setProgressRadiusEnlargeScale(float f) {
        this.progressRadiusEnlargeScale = f;
    }

    public final void setProgressRoundCornerWeight(float f) {
        this.progressRoundCornerWeight = f;
    }

    public final void setProgressStart(float f) {
        this.progressStart = f;
    }

    public final void setRtl(boolean z) {
        this.isRtl = z;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setSecondaryProgress(int i) {
        this.secondaryProgress = i;
    }

    public final void setSecondaryProgressColor(int i) {
        this.secondaryProgressColor = i;
    }

    public final void setSecondaryProgressScale(float f) {
        this.secondaryProgressScale = f;
    }

    public final void setSectionActiveMarkColor(int i) {
        this.sectionActiveMarkColor = i;
    }

    public final void setSectionInactiveMarkColor(int i) {
        this.sectionInactiveMarkColor = i;
    }

    public final void setSectionMarkRadius(float f) {
        this.sectionMarkRadius = f;
    }

    public final void setSectionThumbX(float f) {
        this.sectionThumbX = f;
    }

    public final void setSeekbarMinWidth(int i) {
        this.seekbarMinWidth = i;
    }

    public final void setShowGlitterEffect(boolean z) {
        this.showGlitterEffect = z;
    }

    public final void setShowProgress(boolean z) {
        this.showProgress = z;
    }

    public final void setShowSecondaryProgress(boolean z) {
        this.showSecondaryProgress = z;
    }

    public final void setShowText(boolean z) {
        this.showText = z;
    }

    public final void setShowThumb(boolean z) {
        this.showThumb = z;
    }

    public final void setStartFromMiddle(boolean z) {
        this.isStartFromMiddle = z;
    }

    public final void setSupportDeformation(boolean z) {
        this.isSupportDeformation = z;
    }

    public final void setTextColor(int i) {
        this.textColor = i;
    }

    public final void setTextContent(String str) {
        this.textContent = str;
    }

    public final void setTextMarginTop(float f) {
        this.textMarginTop = f;
    }

    public final void setThumbColor(int i) {
        this.thumbColor = i;
    }

    public final void setThumbColorStateList$coui_support_seekbar_release(ColorStateList colorStateList) {
        this.thumbColorStateList = colorStateList;
    }

    public final void setThumbMaxRadius(float f) {
        this.thumbMaxRadius = f;
    }

    public final void setThumbOutRadius(float f) {
        this.thumbOutRadius = f;
    }

    public final void setThumbPosition(float f) {
        this.thumbPosition = f;
    }

    public final void setThumbRadius(float f) {
        this.thumbRadius = f;
    }

    public final void setThumbShadowColor(int i) {
        this.thumbShadowColor = i;
    }

    public final void setThumbShadowOffsetY(float f) {
        this.thumbShadowOffsetY = f;
    }

    public final void setThumbShadowRadiusSize(int i) {
        this.thumbShadowRadiusSize = i;
    }

    public final void setUseSeparateProgressAndThumbScale(boolean z) {
        this.useSeparateProgressAndThumbScale = z;
    }

    public final void setVertical(boolean z) {
        this.isVertical = z;
    }

    public final void setView$coui_support_seekbar_release(COUISeekBarCore cOUISeekBarCore) {
        this.view = cOUISeekBarCore;
    }

    public final void setWidthDeformedValue(float f) {
        this.widthDeformedValue = f;
    }

    public final SeekBarState snapshot() {
        SeekBarState seekBarState = new SeekBarState();
        seekBarState.progress = this.progress;
        seekBarState.max = this.max;
        seekBarState.min = this.min;
        seekBarState.interactionMin = this.interactionMin;
        seekBarState.oldProgress = this.oldProgress;
        seekBarState.secondaryProgress = this.secondaryProgress;
        seekBarState.progressColor = this.progressColor;
        seekBarState.backgroundColor = this.backgroundColor;
        seekBarState.thumbColor = this.thumbColor;
        seekBarState.secondaryProgressColor = this.secondaryProgressColor;
        seekBarState.thumbShadowColor = this.thumbShadowColor;
        seekBarState.scale = this.scale;
        seekBarState.drawProgressScale = this.drawProgressScale;
        seekBarState.progressRadius = this.progressRadius;
        seekBarState.curProgressRadius = this.curProgressRadius;
        seekBarState.progressHeight = this.progressHeight;
        seekBarState.curProgressHeight = this.curProgressHeight;
        seekBarState.thumbRadius = this.thumbRadius;
        seekBarState.curThumbRadius = this.curThumbRadius;
        seekBarState.thumbMaxRadius = this.thumbMaxRadius;
        seekBarState.thumbOutRadius = this.thumbOutRadius;
        seekBarState.backgroundRadius = this.backgroundRadius;
        seekBarState.curBackgroundRadius = this.curBackgroundRadius;
        seekBarState.backgroundHeight = this.backgroundHeight;
        seekBarState.curBackgroundHeight = this.curBackgroundHeight;
        seekBarState.backgroundEnlargeScale = this.backgroundEnlargeScale;
        seekBarState.progressEnlargeScale = this.progressEnlargeScale;
        seekBarState.backgroundRadiusEnlargeScale = this.backgroundRadiusEnlargeScale;
        seekBarState.progressRadiusEnlargeScale = this.progressRadiusEnlargeScale;
        seekBarState.seekbarMinWidth = this.seekbarMinWidth;
        seekBarState.maxHeight = this.maxHeight;
        seekBarState.showText = this.showText;
        seekBarState.textContent = this.textContent;
        seekBarState.textColor = this.textColor;
        seekBarState.textMarginTop = this.textMarginTop;
        seekBarState.padding = this.padding;
        seekBarState.paddingHorizontal = this.paddingHorizontal;
        seekBarState.paddingVertical = this.paddingVertical;
        seekBarState.curPaddingVertical = this.curPaddingVertical;
        seekBarState.sectionThumbX = this.sectionThumbX;
        seekBarState.sectionActiveMarkColor = this.sectionActiveMarkColor;
        seekBarState.sectionInactiveMarkColor = this.sectionInactiveMarkColor;
        seekBarState.sectionMarkRadius = this.sectionMarkRadius;
        seekBarState.thumbShadowOffsetY = this.thumbShadowOffsetY;
        seekBarState.thumbShadowRadiusSize = this.thumbShadowRadiusSize;
        seekBarState.centerX = this.centerX;
        seekBarState.centerY = this.centerY;
        seekBarState.thumbPosition = this.thumbPosition;
        seekBarState.progressStart = this.progressStart;
        seekBarState.progressEnd = this.progressEnd;
        seekBarState.isRtl = this.isRtl;
        seekBarState.isVertical = this.isVertical;
        seekBarState.isDragging = this.isDragging;
        seekBarState.showProgress = this.showProgress;
        seekBarState.showThumb = this.showThumb;
        seekBarState.showSecondaryProgress = this.showSecondaryProgress;
        seekBarState.isSupportDeformation = this.isSupportDeformation;
        seekBarState.showGlitterEffect = this.showGlitterEffect;
        seekBarState.isBumpingEdges = this.isBumpingEdges;
        seekBarState.isStartFromMiddle = this.isStartFromMiddle;
        seekBarState.useSeparateProgressAndThumbScale = this.useSeparateProgressAndThumbScale;
        seekBarState.extendProgressRectForRoundCorner = this.extendProgressRectForRoundCorner;
        seekBarState.isPhysicalEnabled = this.isPhysicalEnabled;
        seekBarState.enableVibrator = this.enableVibrator;
        seekBarState.enableAdaptiveVibrator = this.enableAdaptiveVibrator;
        seekBarState.moveType = this.moveType;
        seekBarState.heightTopDeformedUpValue = this.heightTopDeformedUpValue;
        seekBarState.heightBottomDeformedDownValue = this.heightBottomDeformedDownValue;
        seekBarState.widthDeformedValue = this.widthDeformedValue;
        seekBarState.heightBottomDeformedUpValue = this.heightBottomDeformedUpValue;
        seekBarState.heightTopDeformedDownValue = this.heightTopDeformedDownValue;
        seekBarState.backgroundRoundCornerWeight = this.backgroundRoundCornerWeight;
        seekBarState.progressRoundCornerWeight = this.progressRoundCornerWeight;
        seekBarState.view = null;
        seekBarState.orientationHandler = null;
        return seekBarState;
    }
}
