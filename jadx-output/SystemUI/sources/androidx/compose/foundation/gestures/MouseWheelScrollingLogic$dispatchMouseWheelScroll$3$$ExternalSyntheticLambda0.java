package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.MouseWheelScrollingLogic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MouseWheelScrollingLogic$dispatchMouseWheelScroll$3$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MouseWheelScrollingLogic f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ Ref$FloatRef f$2;
    public /* synthetic */ ScrollingLogic f$3;
    public /* synthetic */ Ref$BooleanRef f$4;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, androidx.compose.foundation.gestures.MouseWheelScrollingLogic$MouseWheelScrollDelta] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MouseWheelScrollingLogic mouseWheelScrollingLogic = this.f$0;
        Ref$ObjectRef ref$ObjectRef = this.f$1;
        Ref$FloatRef ref$FloatRef = this.f$2;
        ScrollingLogic scrollingLogic = this.f$3;
        Ref$BooleanRef ref$BooleanRef = this.f$4;
        float fFloatValue = ((Float) obj).floatValue();
        MouseWheelScrollingLogic.MouseWheelScrollDelta mouseWheelScrollDeltaSumOrNull = MouseWheelScrollingLogic.sumOrNull(mouseWheelScrollingLogic.channel);
        if (mouseWheelScrollDeltaSumOrNull != null) {
            mouseWheelScrollingLogic.trackVelocity(mouseWheelScrollDeltaSumOrNull);
            ?? Plus = ((MouseWheelScrollingLogic.MouseWheelScrollDelta) ref$ObjectRef.element).plus(mouseWheelScrollDeltaSumOrNull);
            ref$ObjectRef.element = Plus;
            ref$FloatRef.element = scrollingLogic.m326toSingleAxisDeltaFromAnglek4lQ0M(scrollingLogic.m322reverseIfNeededMKHz9U(Plus.m308getValueF1C5BW0()));
            ref$BooleanRef.element = !MouseWheelScrollingLogicKt.access$isLowScrollingDelta(r0 - fFloatValue);
        }
        return Boolean.valueOf(mouseWheelScrollDeltaSumOrNull != null);
    }
}
