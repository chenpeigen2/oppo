package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class OffsetKt {
    public static final Modifier absoluteOffset(Modifier modifier, Function1 function1) {
        OffsetKt$$ExternalSyntheticLambda0 offsetKt$$ExternalSyntheticLambda0 = new OffsetKt$$ExternalSyntheticLambda0(1);
        offsetKt$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        return modifier.then(new OffsetPxElement(function1, false, offsetKt$$ExternalSyntheticLambda0));
    }

    /* renamed from: absoluteOffset-VpY3zN4, reason: not valid java name */
    public static final Modifier m436absoluteOffsetVpY3zN4(Modifier modifier, float f, float f2) {
        OffsetKt$$ExternalSyntheticLambda2 offsetKt$$ExternalSyntheticLambda2 = new OffsetKt$$ExternalSyntheticLambda2(0);
        offsetKt$$ExternalSyntheticLambda2.f$0 = f;
        offsetKt$$ExternalSyntheticLambda2.f$1 = f2;
        VarHandle.storeStoreFence();
        return modifier.then(new OffsetElement(f, f2, false, offsetKt$$ExternalSyntheticLambda2));
    }

    public static final Modifier offset(Modifier modifier, Function1 function1) {
        OffsetKt$$ExternalSyntheticLambda0 offsetKt$$ExternalSyntheticLambda0 = new OffsetKt$$ExternalSyntheticLambda0(0);
        offsetKt$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        return modifier.then(new OffsetPxElement(function1, true, offsetKt$$ExternalSyntheticLambda0));
    }

    /* renamed from: offset-VpY3zN4, reason: not valid java name */
    public static final Modifier m437offsetVpY3zN4(Modifier modifier, float f, float f2) {
        OffsetKt$$ExternalSyntheticLambda2 offsetKt$$ExternalSyntheticLambda2 = new OffsetKt$$ExternalSyntheticLambda2(1);
        offsetKt$$ExternalSyntheticLambda2.f$0 = f;
        offsetKt$$ExternalSyntheticLambda2.f$1 = f2;
        VarHandle.storeStoreFence();
        return modifier.then(new OffsetElement(f, f2, true, offsetKt$$ExternalSyntheticLambda2));
    }

    /* renamed from: offset-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m438offsetVpY3zN4$default(Modifier modifier, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Dp.m4514constructorimpl(0.0f);
        }
        if ((i & 2) != 0) {
            f2 = Dp.m4514constructorimpl(0.0f);
        }
        return m437offsetVpY3zN4(modifier, f, f2);
    }
}
