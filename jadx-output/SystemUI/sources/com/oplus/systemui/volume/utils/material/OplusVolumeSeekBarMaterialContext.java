package com.oplus.systemui.volume.utils.material;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusVolumeSeekBarMaterialContext {
    void copyBackgroundRect(Rect rect);

    void copyClipProgressRect(Rect rect);

    void copyProgressRect(Rect rect);

    Context getAppContext();

    float getBackgroundRoundCornerWeight();

    float getCurBackgroundRadius();

    View getMaterialHostView();

    Drawable getSeekBarBackground();
}
