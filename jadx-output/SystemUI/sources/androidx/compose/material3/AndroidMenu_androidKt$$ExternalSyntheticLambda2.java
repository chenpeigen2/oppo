package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.window.PopupProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidMenu_androidKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ BorderStroke f$10;
    public /* synthetic */ Function3 f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ ScrollState f$4;
    public /* synthetic */ PopupProperties f$5;
    public /* synthetic */ Shape f$6;
    public /* synthetic */ long f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ float f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        Function0 function0 = this.f$1;
        Modifier modifier = this.f$2;
        long j = this.f$3;
        ScrollState scrollState = this.f$4;
        PopupProperties popupProperties = this.f$5;
        Shape shape = this.f$6;
        long j2 = this.f$7;
        float f = this.f$8;
        float f2 = this.f$9;
        BorderStroke borderStroke = this.f$10;
        Function3 function3 = this.f$11;
        int i = this.f$12;
        int i2 = this.f$13;
        int i3 = this.f$14;
        ((Integer) obj2).intValue();
        AndroidMenu_androidKt.m1040DropdownMenuIlH_yew(z, function0, modifier, j, scrollState, popupProperties, shape, j2, f, f2, borderStroke, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
