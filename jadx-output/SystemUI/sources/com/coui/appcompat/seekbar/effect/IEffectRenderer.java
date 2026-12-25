package com.coui.appcompat.seekbar.effect;

import android.graphics.Canvas;
import com.coui.appcompat.seekbar.core.SeekBarState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IEffectRenderer {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class DefaultImpls {
        public static DrawPhase getDrawPhase(IEffectRenderer iEffectRenderer) {
            return DrawPhase.POST_DRAW;
        }
    }

    void drawEffect(Canvas canvas, SeekBarState seekBarState, float f);

    DrawPhase getDrawPhase();

    EffectParams getEffectParams();

    boolean isEnabled();

    void setEffectParams(EffectParams effectParams);
}
