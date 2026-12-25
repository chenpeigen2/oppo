package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.haptics.msdl.qs.TileHapticsViewModel;
import com.android.systemui.qs.panels.ui.compose.BounceableInfo;
import com.android.systemui.qs.panels.ui.viewmodel.DetailsViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ TileViewModel f$1;
    public /* synthetic */ DetailsViewModel f$10;
    public /* synthetic */ boolean f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ CoroutineScope f$4;
    public /* synthetic */ BounceableInfo f$5;
    public /* synthetic */ TileHapticsViewModel.Factory f$6;
    public /* synthetic */ Modifier f$7;
    public /* synthetic */ Function0 f$8;
    public /* synthetic */ Function1 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        TileViewModel tileViewModel = this.f$1;
        boolean z = this.f$2;
        Function0 function0 = this.f$3;
        CoroutineScope coroutineScope = this.f$4;
        BounceableInfo bounceableInfo = this.f$5;
        TileHapticsViewModel.Factory factory = this.f$6;
        Modifier modifier = this.f$7;
        Function0 function02 = this.f$8;
        Function1 function1 = this.f$9;
        DetailsViewModel detailsViewModel = this.f$10;
        boolean z2 = this.f$11;
        int i = this.f$12;
        int i2 = this.f$13;
        int i3 = this.f$14;
        ((Integer) obj2).intValue();
        TileKt.Tile(contentScope, tileViewModel, z, function0, coroutineScope, bounceableInfo, factory, modifier, function02, function1, detailsViewModel, z2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
