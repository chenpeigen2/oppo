package androidx.compose.material3;

import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ AnnotatedString f$0;
    public /* synthetic */ ColorProducer f$1;
    public /* synthetic */ TextAlign f$10;
    public /* synthetic */ long f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ boolean f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ Map f$16;
    public /* synthetic */ Function1 f$17;
    public /* synthetic */ TextStyle f$18;
    public /* synthetic */ int f$19;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$20;
    public /* synthetic */ int f$21;
    public /* synthetic */ TextAutoSize f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ FontStyle f$5;
    public /* synthetic */ FontWeight f$6;
    public /* synthetic */ FontFamily f$7;
    public /* synthetic */ long f$8;
    public /* synthetic */ TextDecoration f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        AnnotatedString annotatedString = this.f$0;
        ColorProducer colorProducer = this.f$1;
        Modifier modifier = this.f$2;
        TextAutoSize textAutoSize = this.f$3;
        long j = this.f$4;
        FontStyle fontStyle = this.f$5;
        FontWeight fontWeight = this.f$6;
        FontFamily fontFamily = this.f$7;
        long j2 = this.f$8;
        TextDecoration textDecoration = this.f$9;
        TextAlign textAlign = this.f$10;
        long j3 = this.f$11;
        int i = this.f$12;
        boolean z = this.f$13;
        int i2 = this.f$14;
        int i3 = this.f$15;
        Map map = this.f$16;
        Function1 function1 = this.f$17;
        TextStyle textStyle = this.f$18;
        int i4 = this.f$19;
        int i5 = this.f$20;
        int i6 = this.f$21;
        ((Integer) obj2).intValue();
        TextKt.m1733TextG6fR4hs(annotatedString, colorProducer, modifier, textAutoSize, j, fontStyle, fontWeight, fontFamily, j2, textDecoration, textAlign, j3, i, z, i2, i3, map, function1, textStyle, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
        return Unit.INSTANCE;
    }
}
