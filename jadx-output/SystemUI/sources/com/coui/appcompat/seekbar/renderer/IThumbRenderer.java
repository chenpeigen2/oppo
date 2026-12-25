package com.coui.appcompat.seekbar.renderer;

import android.graphics.Canvas;
import com.coui.appcompat.seekbar.core.SeekBarState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IThumbRenderer {
    float calculateThumbPosition(SeekBarState seekBarState);

    void drawThumb(Canvas canvas, SeekBarState seekBarState);

    void setThumbColor(int i);
}
