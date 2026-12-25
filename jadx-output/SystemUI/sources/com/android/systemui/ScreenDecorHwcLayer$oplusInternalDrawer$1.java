package com.android.systemui;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Size;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final /* synthetic */ class ScreenDecorHwcLayer$oplusInternalDrawer$1 extends FunctionReferenceImpl implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ScreenDecorHwcLayer.access$drawInternal((ScreenDecorHwcLayer) this.receiver, (Canvas) obj, (Drawable) obj2, (Size) obj3);
        return Unit.INSTANCE;
    }
}
