package com.android.systemui.media.controls.ui.animation;

import com.android.systemui.monet.ColorScheme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class ColorSchemeTransition$backgroundColor$2$1 extends FunctionReferenceImpl implements Function1 {
    public static final ColorSchemeTransition$backgroundColor$2$1 INSTANCE = new ColorSchemeTransition$backgroundColor$2$1();

    public ColorSchemeTransition$backgroundColor$2$1() {
        super(1, MediaColorSchemesKt.class, "backgroundFromScheme", "backgroundFromScheme(Lcom/android/systemui/monet/ColorScheme;)I", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Integer.valueOf(MediaColorSchemesKt.backgroundFromScheme((ColorScheme) obj));
    }
}
