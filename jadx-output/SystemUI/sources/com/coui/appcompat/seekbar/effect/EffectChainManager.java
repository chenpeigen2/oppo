package com.coui.appcompat.seekbar.effect;

import android.graphics.Canvas;
import com.coui.appcompat.seekbar.core.SeekBarState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EffectChainManager {
    private final List<IEffectRenderer> mEffectRenderers = new ArrayList();

    public final void addEffect(IEffectRenderer iEffectRenderer) {
        if (iEffectRenderer == null || this.mEffectRenderers.contains(iEffectRenderer)) {
            return;
        }
        this.mEffectRenderers.add(iEffectRenderer);
    }

    public final void drawEffects(Canvas canvas, SeekBarState seekBarState, float f, DrawPhase drawPhase) {
        for (IEffectRenderer iEffectRenderer : this.mEffectRenderers) {
            if (iEffectRenderer.isEnabled() && iEffectRenderer.getDrawPhase() == drawPhase) {
                iEffectRenderer.drawEffect(canvas, seekBarState, f);
            }
        }
    }

    public final List<IEffectRenderer> getAllEffects() {
        return new ArrayList(this.mEffectRenderers);
    }

    public final <T extends IEffectRenderer> T getEffect(Class<T> cls) {
        Iterator<IEffectRenderer> it = this.mEffectRenderers.iterator();
        while (it.hasNext()) {
            T t = (T) it.next();
            if (cls.isInstance(t)) {
                return t;
            }
        }
        return null;
    }

    public final void removeEffect(IEffectRenderer iEffectRenderer) {
        TypeIntrinsics.asMutableCollection(this.mEffectRenderers).remove(iEffectRenderer);
    }

    public final void drawEffects(Canvas canvas, SeekBarState seekBarState, float f) {
        drawEffects(canvas, seekBarState, f, DrawPhase.POST_DRAW);
    }
}
