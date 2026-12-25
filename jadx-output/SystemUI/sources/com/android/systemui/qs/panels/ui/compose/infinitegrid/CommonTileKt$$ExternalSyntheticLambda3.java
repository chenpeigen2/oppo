package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import android.graphics.drawable.Drawable;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommonTileKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Function0 f$10;
    public /* synthetic */ Function0 f$11;
    public /* synthetic */ Function0 f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Drawable f$3;
    public /* synthetic */ TileColors f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ Function0 f$7;
    public /* synthetic */ AccessibilityUiState f$8;
    public /* synthetic */ RoundedCornerShape f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        String str2 = this.f$1;
        Function1 function1 = this.f$2;
        Drawable drawable = this.f$3;
        TileColors tileColors = this.f$4;
        Function0 function0 = this.f$5;
        Modifier modifier = this.f$6;
        Function0 function02 = this.f$7;
        AccessibilityUiState accessibilityUiState = this.f$8;
        RoundedCornerShape roundedCornerShape = this.f$9;
        Function0 function03 = this.f$10;
        Function0 function04 = this.f$11;
        Function0 function05 = this.f$12;
        int i = this.f$13;
        int i2 = this.f$14;
        int i3 = this.f$15;
        ((Integer) obj2).intValue();
        CommonTileKt.LargeTileContent(str, str2, function1, drawable, tileColors, function0, modifier, function02, accessibilityUiState, roundedCornerShape, function03, function04, function05, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
