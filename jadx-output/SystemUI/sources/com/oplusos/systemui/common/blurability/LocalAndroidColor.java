package com.oplusos.systemui.common.blurability;

import android.graphics.Color;
import com.oplusos.systemui.common.olivelink.AndroidColor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LocalAndroidColor implements AndroidColor {
    private final Color initialValue;

    public LocalAndroidColor(Color color) {
        this.initialValue = color;
    }

    @Override // com.oplusos.systemui.common.olivelink.AndroidColor
    public Color get() {
        return this.initialValue;
    }

    @Override // com.oplusos.systemui.common.olivelink.AndroidColor
    public void registerChangeListener(Object obj, Function0 function0) {
    }

    @Override // com.oplusos.systemui.common.olivelink.AndroidColor
    public void set(Color color) {
    }
}
