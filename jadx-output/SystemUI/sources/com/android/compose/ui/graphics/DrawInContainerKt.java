package com.android.compose.ui.graphics;

import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DrawInContainerKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.ui.graphics.DrawInContainerKt$drawInContainer$2, reason: invalid class name */
    public final class AnonymousClass2 implements Function2 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // kotlin.jvm.functions.Function2
        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return null;
        }
    }

    public static final Modifier container(Modifier modifier, ContainerState containerState) {
        return modifier.then(new ContainerElement(containerState));
    }

    public static final Modifier drawInContainer(Modifier modifier, ContainerState containerState, Function0 function0, float f, Function2 function2) {
        return modifier.then(new DrawInContainerElement(containerState, function0, f, function2));
    }
}
