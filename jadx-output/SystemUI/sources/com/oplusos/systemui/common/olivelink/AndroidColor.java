package com.oplusos.systemui.common.olivelink;

import android.graphics.Color;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface AndroidColor {
    Color get();

    void registerChangeListener(Object obj, Function0 function0);

    void set(Color color);
}
