package com.android.compose;

import android.graphics.drawable.Drawable;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PlatformButtonsKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Shape f$4;
    public /* synthetic */ Object f$5;
    public /* synthetic */ Object f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.f$0;
                Modifier modifier = this.f$1;
                boolean z = this.f$2;
                IconButtonColors iconButtonColors = (IconButtonColors) this.f$3;
                Shape shape = this.f$4;
                Drawable drawable = (Drawable) this.f$5;
                String str = (String) this.f$6;
                int i = this.f$7;
                int i2 = this.f$8;
                ((Integer) obj2).intValue();
                PlatformButtonsKt.PlatformIconButton(function0, modifier, z, iconButtonColors, shape, drawable, str, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                Function0 function02 = this.f$0;
                Modifier modifier2 = this.f$1;
                boolean z2 = this.f$2;
                ButtonColors buttonColors = (ButtonColors) this.f$3;
                PaddingValues paddingValues = (PaddingValues) this.f$5;
                Shape shape2 = this.f$4;
                Function3 function3 = (Function3) this.f$6;
                int i3 = this.f$7;
                int i4 = this.f$8;
                ((Integer) obj2).intValue();
                PlatformButtonsKt.PlatformButton(function02, modifier2, z2, buttonColors, paddingValues, shape2, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
