package com.android.systemui.volume.dialog.ringer.ui.binder;

import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.widget.ImageButton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class VolumeDialogRingerViewBinderKt {
    public static final GradientDrawable access$backgroundShape(ImageButton imageButton) {
        return (GradientDrawable) ((InsetDrawable) imageButton.getBackground()).getDrawable();
    }
}
