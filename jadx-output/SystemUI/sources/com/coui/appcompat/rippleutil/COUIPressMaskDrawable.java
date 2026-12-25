package com.coui.appcompat.rippleutil;

import android.graphics.Canvas;
import com.coui.appcompat.roundRect.COUIRoundDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIPressMaskDrawable extends COUIRoundDrawable {
    @Override // com.coui.appcompat.roundRect.COUIRoundDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        setRadius(0.0f);
        super.draw(canvas);
    }
}
