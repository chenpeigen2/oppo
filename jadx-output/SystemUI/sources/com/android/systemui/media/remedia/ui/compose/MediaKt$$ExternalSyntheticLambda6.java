package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ Expandable f$1;
    public /* synthetic */ MediaViewModel$cards$2$1$1 f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ContentScope contentScope = this.f$0;
        Expandable expandable = this.f$1;
        MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = this.f$2;
        Modifier modifier = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).getClass();
        MediaKt.CompactCardForeground(contentScope, expandable, mediaViewModel$cards$2$1$1, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
