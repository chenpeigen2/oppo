package com.coui.appcompat.seekbar.renderer;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import com.coui.appcompat.seekbar.core.SeekBarState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IProgressRenderer {
    void drawProgress(Canvas canvas, SeekBarState seekBarState);

    void setProgressColor(int i);

    void setProgressColor(ColorStateList colorStateList);
}
