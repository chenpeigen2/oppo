package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.window.PopupProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda21 implements Function2 {
    public /* synthetic */ SearchBarState f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ PopupProperties f$10;
    public /* synthetic */ Function3 f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Shape f$3;
    public /* synthetic */ Shape f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ long f$6;
    public /* synthetic */ SearchBarColors f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ float f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SearchBarState searchBarState = this.f$0;
        Function2 function2 = this.f$1;
        Modifier modifier = this.f$2;
        Shape shape = this.f$3;
        Shape shape2 = this.f$4;
        float f = this.f$5;
        long j = this.f$6;
        SearchBarColors searchBarColors = this.f$7;
        float f2 = this.f$8;
        float f3 = this.f$9;
        PopupProperties popupProperties = this.f$10;
        Function3 function3 = this.f$11;
        int i = this.f$12;
        int i2 = this.f$13;
        int i3 = this.f$14;
        ((Integer) obj2).intValue();
        SearchBarKt.m1581ExpandedDockedSearchBarWithGapAX2PdCw(searchBarState, function2, modifier, shape, shape2, f, j, searchBarColors, f2, f3, popupProperties, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
