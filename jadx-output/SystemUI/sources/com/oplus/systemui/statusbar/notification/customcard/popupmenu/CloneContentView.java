package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.ImageView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CloneContentView extends ImageView {
    public CloneContentView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (canvas.isHardwareAccelerated()) {
            super.draw(canvas);
        }
    }
}
