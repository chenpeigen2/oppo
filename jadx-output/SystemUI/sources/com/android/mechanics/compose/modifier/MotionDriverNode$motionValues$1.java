package com.android.mechanics.compose.modifier;

import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final /* synthetic */ class MotionDriverNode$motionValues$1 extends MutablePropertyReference0Impl {
    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.jvm.internal.MutablePropertyReference0, kotlin.reflect.KMutableProperty0, kotlin.reflect.KProperty0
    public Object get() {
        return Float.valueOf(((MotionDriverNode) this.receiver).getInput());
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.jvm.internal.MutablePropertyReference0, kotlin.reflect.KMutableProperty0
    public void set(Object obj) {
        ((MotionDriverNode) this.receiver).setInput(((Number) obj).floatValue());
    }
}
