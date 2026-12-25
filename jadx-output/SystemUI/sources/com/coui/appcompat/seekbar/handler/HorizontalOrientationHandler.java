package com.coui.appcompat.seekbar.handler;

import android.graphics.RectF;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import com.coui.appcompat.seekbar.core.SeekBarState;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HorizontalOrientationHandler implements IOrientationHandler {
    @Override // com.coui.appcompat.seekbar.handler.IOrientationHandler
    public void calculateBackgroundRect(RectF rectF, COUISeekBarCore cOUISeekBarCore, SeekBarState seekBarState) {
        int centerCoordinate = getCenterCoordinate(cOUISeekBarCore);
        float backgroundHorizontalInset = cOUISeekBarCore.getBackgroundHorizontalInset(seekBarState);
        float paddingHorizontal = (seekBarState.getPaddingHorizontal() + cOUISeekBarCore.getStart()) - backgroundHorizontalInset;
        float width = ((cOUISeekBarCore.getWidth() - cOUISeekBarCore.getEnd()) - seekBarState.getPaddingHorizontal()) + backgroundHorizontalInset;
        float widthDeformedValue = seekBarState.isSupportDeformation ? seekBarState.getWidthDeformedValue() : 0.0f;
        float f = centerCoordinate;
        float curBackgroundHeight = f - ((seekBarState.getCurBackgroundHeight() / 2.0f) - widthDeformedValue);
        float curBackgroundHeight2 = ((seekBarState.getCurBackgroundHeight() / 2.0f) - widthDeformedValue) + f;
        if (seekBarState.isSupportDeformation) {
            if (seekBarState.isRtl) {
                paddingHorizontal = (paddingHorizontal - seekBarState.getHeightTopDeformedUpValue()) + seekBarState.getHeightTopDeformedDownValue();
                width = (width - seekBarState.getHeightBottomDeformedUpValue()) + seekBarState.getHeightBottomDeformedDownValue();
            } else {
                paddingHorizontal = (paddingHorizontal - seekBarState.getHeightBottomDeformedDownValue()) + seekBarState.getHeightBottomDeformedUpValue();
                width = (seekBarState.getHeightTopDeformedUpValue() + width) - seekBarState.getHeightTopDeformedDownValue();
            }
        }
        rectF.set(paddingHorizontal, curBackgroundHeight, width, curBackgroundHeight2);
    }

    @Override // com.coui.appcompat.seekbar.handler.IOrientationHandler
    public void calculateProgressRect(RectF rectF, SeekBarState seekBarState) {
        float fCoerceIn;
        float fM;
        float fM2;
        float fM3;
        float heightTopDeformedUpValue;
        float heightBottomDeformedUpValue;
        float heightTopDeformedUpValue2;
        COUISeekBarCore view = seekBarState.getView();
        if (view == null) {
            return;
        }
        float seekBarLength = getSeekBarLength(view);
        float progressStart = getProgressStart(view);
        int centerCoordinate = getCenterCoordinate(view);
        float drawProgressScale = seekBarState.getDrawProgressScale();
        COUISeekBarCore.Companion companion = COUISeekBarCore.Companion;
        float fCoerceIn2 = RangesKt___RangesKt.coerceIn(drawProgressScale, 0.0f, 1.0f);
        if (seekBarState.getUseSeparateProgressAndThumbScale()) {
            int max = seekBarState.getMax() - seekBarState.getMin();
            fCoerceIn2 = RangesKt___RangesKt.coerceIn(max > 0 ? (seekBarState.getOldProgress() - seekBarState.getMin()) / max : 0.0f, 0.0f, 1.0f);
            fCoerceIn = RangesKt___RangesKt.coerceIn(seekBarState.getScale(), 0.0f, 1.0f);
        } else {
            fCoerceIn = fCoerceIn2;
        }
        if (seekBarState.isStartFromMiddle) {
            progressStart = view.getWidth() / 2.0f;
            if (seekBarState.isRtl) {
                fM3 = MonoSpline$$ExternalSyntheticOutline0.m(fCoerceIn2, 0.5f, seekBarLength, progressStart);
                fM2 = MonoSpline$$ExternalSyntheticOutline0.m(fCoerceIn, 0.5f, seekBarLength, progressStart);
                float f = fM3;
                fM = progressStart;
                progressStart = f;
            } else {
                fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(fCoerceIn2, 0.5f, seekBarLength, progressStart);
                fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(fCoerceIn, 0.5f, seekBarLength, progressStart);
            }
        } else if (seekBarState.isRtl) {
            progressStart += seekBarLength;
            fM3 = progressStart - (fCoerceIn2 * seekBarLength);
            fM2 = progressStart - (fCoerceIn * seekBarLength);
            float f2 = fM3;
            fM = progressStart;
            progressStart = f2;
        } else {
            fM = (fCoerceIn2 * seekBarLength) + progressStart;
            fM2 = (fCoerceIn * seekBarLength) + progressStart;
        }
        seekBarState.setThumbPosition(fM2);
        float f3 = centerCoordinate;
        float progressRectHeight = (view.getProgressRectHeight(seekBarState) / 2.0f) - (seekBarState.isSupportDeformation ? seekBarState.getWidthDeformedValue() : 0.0f);
        float f4 = f3 - progressRectHeight;
        float f5 = f3 + progressRectHeight;
        if (seekBarState.isStartFromMiddle && progressStart > fM) {
            boolean z = seekBarState.isRtl;
            boolean z2 = seekBarState.isSupportDeformation;
            if (z) {
                if (z2) {
                    heightBottomDeformedUpValue = seekBarState.getHeightBottomDeformedDownValue() + (fM - seekBarState.getHeightTopDeformedUpValue());
                    heightTopDeformedUpValue2 = (progressStart - seekBarState.getHeightBottomDeformedUpValue()) + seekBarState.getHeightBottomDeformedDownValue();
                    float f6 = heightTopDeformedUpValue2;
                    progressStart = heightBottomDeformedUpValue;
                    heightTopDeformedUpValue = f6;
                }
                heightTopDeformedUpValue = progressStart;
                progressStart = fM;
            } else {
                if (z2) {
                    heightBottomDeformedUpValue = seekBarState.getHeightBottomDeformedUpValue() + (fM - seekBarState.getHeightBottomDeformedDownValue());
                    heightTopDeformedUpValue2 = (seekBarState.getHeightTopDeformedUpValue() + progressStart) - seekBarState.getHeightBottomDeformedDownValue();
                    float f62 = heightTopDeformedUpValue2;
                    progressStart = heightBottomDeformedUpValue;
                    heightTopDeformedUpValue = f62;
                }
                heightTopDeformedUpValue = progressStart;
                progressStart = fM;
            }
        } else if (!seekBarState.isSupportDeformation) {
            heightTopDeformedUpValue = fM;
        } else if (seekBarState.isRtl) {
            progressStart = (progressStart - seekBarState.getHeightTopDeformedUpValue()) + seekBarState.getHeightBottomDeformedDownValue();
            heightTopDeformedUpValue = seekBarState.getHeightBottomDeformedDownValue() + (fM - seekBarState.getHeightBottomDeformedUpValue());
        } else {
            progressStart = (progressStart - seekBarState.getHeightBottomDeformedDownValue()) + seekBarState.getHeightBottomDeformedUpValue();
            heightTopDeformedUpValue = (seekBarState.getHeightTopDeformedUpValue() + fM) - seekBarState.getHeightBottomDeformedDownValue();
        }
        if (seekBarState.getExtendProgressRectForRoundCorner()) {
            progressStart -= seekBarState.getProgressHeight() / 2.0f;
            heightTopDeformedUpValue += seekBarState.getProgressHeight() / 2.0f;
        }
        if (seekBarState.isSupportDeformation) {
            float heightTopDeformedUpValue3 = seekBarState.getHeightTopDeformedUpValue() - seekBarState.getHeightBottomDeformedDownValue();
            if (seekBarState.isRtl) {
                heightTopDeformedUpValue3 = -heightTopDeformedUpValue3;
            }
            seekBarState.setThumbPosition(fM2 + heightTopDeformedUpValue3);
        }
        rectF.set(progressStart, f4, heightTopDeformedUpValue, f5);
    }

    @Override // com.coui.appcompat.seekbar.handler.IOrientationHandler
    public void calculateSecondaryProgressRect(RectF rectF, SeekBarState seekBarState) {
        COUISeekBarCore view = seekBarState.getView();
        if (view == null) {
            return;
        }
        int centerCoordinate = getCenterCoordinate(view);
        float backgroundHorizontalInset = view.getBackgroundHorizontalInset(seekBarState);
        float paddingHorizontal = (seekBarState.getPaddingHorizontal() + view.getStart()) - backgroundHorizontalInset;
        float width = ((view.getWidth() - view.getEnd()) - seekBarState.getPaddingHorizontal()) + backgroundHorizontalInset;
        if (seekBarState.isSupportDeformation) {
            if (seekBarState.isRtl) {
                paddingHorizontal = (paddingHorizontal - seekBarState.getHeightTopDeformedUpValue()) + seekBarState.getHeightTopDeformedDownValue();
                width = (width - seekBarState.getHeightBottomDeformedUpValue()) + seekBarState.getHeightBottomDeformedDownValue();
            } else {
                paddingHorizontal = (paddingHorizontal - seekBarState.getHeightBottomDeformedDownValue()) + seekBarState.getHeightBottomDeformedUpValue();
                width = (seekBarState.getHeightTopDeformedUpValue() + width) - seekBarState.getHeightTopDeformedDownValue();
            }
        }
        float f = width - paddingHorizontal;
        float fCoerceIn = RangesKt___RangesKt.coerceIn(seekBarState.getSecondaryProgressScale(), 0.0f, 1.0f);
        boolean z = seekBarState.isStartFromMiddle;
        boolean z2 = seekBarState.isRtl;
        if (z) {
            width = (paddingHorizontal + width) / 2.0f;
            if (z2) {
                paddingHorizontal = MonoSpline$$ExternalSyntheticOutline0.m(fCoerceIn, 0.5f, f, width);
            } else {
                paddingHorizontal = width;
                width = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(fCoerceIn, 0.5f, f, width);
            }
        } else if (z2) {
            paddingHorizontal = width - (fCoerceIn * f);
        } else {
            width = (fCoerceIn * f) + paddingHorizontal;
        }
        if (!z || paddingHorizontal <= width) {
            float f2 = paddingHorizontal;
            paddingHorizontal = width;
            width = f2;
        }
        float f3 = centerCoordinate;
        float progressRectHeight = (view.getProgressRectHeight(seekBarState) / 2.0f) - (seekBarState.isSupportDeformation ? seekBarState.getWidthDeformedValue() : 0.0f);
        rectF.set(width, f3 - progressRectHeight, paddingHorizontal, f3 + progressRectHeight);
    }

    @Override // com.coui.appcompat.seekbar.handler.IOrientationHandler
    public int getCenterCoordinate(COUISeekBarCore cOUISeekBarCore) {
        return cOUISeekBarCore.getSeekBarCenterY();
    }

    @Override // com.coui.appcompat.seekbar.handler.IOrientationHandler
    public float getProgressStart(COUISeekBarCore cOUISeekBarCore) {
        return cOUISeekBarCore.getState().getPaddingHorizontal() + cOUISeekBarCore.getStart();
    }

    @Override // com.coui.appcompat.seekbar.handler.IOrientationHandler
    public float getSeekBarLength(COUISeekBarCore cOUISeekBarCore) {
        return cOUISeekBarCore.getSeekBarWidth();
    }
}
