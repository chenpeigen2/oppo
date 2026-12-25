package com.coui.appcompat.seekbar.handler;

import android.graphics.RectF;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import com.coui.appcompat.seekbar.core.SeekBarState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IOrientationHandler {
    void calculateBackgroundRect(RectF rectF, COUISeekBarCore cOUISeekBarCore, SeekBarState seekBarState);

    void calculateProgressRect(RectF rectF, SeekBarState seekBarState);

    void calculateSecondaryProgressRect(RectF rectF, SeekBarState seekBarState);

    int getCenterCoordinate(COUISeekBarCore cOUISeekBarCore);

    float getProgressStart(COUISeekBarCore cOUISeekBarCore);

    float getSeekBarLength(COUISeekBarCore cOUISeekBarCore);
}
