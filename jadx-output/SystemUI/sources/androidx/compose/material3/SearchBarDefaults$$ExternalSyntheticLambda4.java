package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarDefaults$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ SearchBarDefaults f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ TextFieldColors f$11;
    public /* synthetic */ MutableInteractionSource f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ Function2 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SearchBarDefaults searchBarDefaults = this.f$0;
        String str = this.f$1;
        Function1 function1 = this.f$2;
        Function1 function12 = this.f$3;
        boolean z = this.f$4;
        Function1 function13 = this.f$5;
        Modifier modifier = this.f$6;
        boolean z2 = this.f$7;
        Function2 function2 = this.f$8;
        Function2 function22 = this.f$9;
        Function2 function23 = this.f$10;
        TextFieldColors textFieldColors = this.f$11;
        MutableInteractionSource mutableInteractionSource = this.f$12;
        int i = this.f$13;
        int i2 = this.f$14;
        int i3 = this.f$15;
        ((Integer) obj2).getClass();
        searchBarDefaults.InputField(str, function1, function12, z, function13, modifier, z2, function2, function22, function23, textFieldColors, mutableInteractionSource, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
