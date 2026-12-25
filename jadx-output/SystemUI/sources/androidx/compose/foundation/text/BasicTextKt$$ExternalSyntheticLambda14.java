package androidx.compose.foundation.text;

import androidx.compose.foundation.text.modifiers.SelectionController;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextKt$$ExternalSyntheticLambda14 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ AnnotatedString f$1;
    public /* synthetic */ FontFamily.Resolver f$10;
    public /* synthetic */ SelectionController f$11;
    public /* synthetic */ ColorProducer f$12;
    public /* synthetic */ Function1 f$13;
    public /* synthetic */ TextAutoSize f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ int f$16;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Map f$4;
    public /* synthetic */ TextStyle f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        Modifier modifier = this.f$0;
        AnnotatedString annotatedString = this.f$1;
        Function1 function1 = this.f$2;
        boolean z = this.f$3;
        Map map = this.f$4;
        TextStyle textStyle = this.f$5;
        int i = this.f$6;
        boolean z2 = this.f$7;
        int i2 = this.f$8;
        int i3 = this.f$9;
        FontFamily.Resolver resolver = this.f$10;
        SelectionController selectionController = this.f$11;
        ColorProducer colorProducer = this.f$12;
        Function1 function12 = this.f$13;
        TextAutoSize textAutoSize = this.f$14;
        int i4 = this.f$15;
        int i5 = this.f$16;
        ((Integer) obj2).getClass();
        BasicTextKt.m680LayoutWithLinksAndInlineContent11Od_4g(modifier, annotatedString, function1, z, map, textStyle, i, z2, i2, i3, resolver, selectionController, colorProducer, function12, textAutoSize, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5));
        return Unit.INSTANCE;
    }
}
