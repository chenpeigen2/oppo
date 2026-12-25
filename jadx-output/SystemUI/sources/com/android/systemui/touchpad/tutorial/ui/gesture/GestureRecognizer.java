package com.android.systemui.touchpad.tutorial.ui.gesture;

import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface GestureRecognizer extends Consumer {
    void addGestureStateCallback(Function1 function1);

    void clearGestureStateCallback();
}
