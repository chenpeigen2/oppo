package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ Expandable f$1;
    public /* synthetic */ MediaViewModel f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ AnimatedColorScheme f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ Modifier f$7;
    public /* synthetic */ int f$8;

    public /* synthetic */ MediaKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.$r8$classId) {
            case 0:
                ContentScope contentScope = this.f$0;
                Expandable expandable = this.f$1;
                MediaViewModel mediaViewModel = this.f$2;
                int i = this.f$3;
                AnimatedColorScheme animatedColorScheme = this.f$4;
                boolean z = this.f$5;
                boolean z2 = this.f$6;
                Modifier modifier = this.f$7;
                int i2 = this.f$8;
                ((Integer) obj2).getClass();
                MediaKt.CardForeground(i, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), (Composer) obj, modifier, contentScope, expandable, animatedColorScheme, mediaViewModel, z, z2);
                break;
            default:
                ContentScope contentScope2 = this.f$0;
                Expandable expandable2 = this.f$1;
                MediaViewModel mediaViewModel2 = this.f$2;
                int i3 = this.f$3;
                boolean z3 = this.f$5;
                boolean z4 = this.f$6;
                AnimatedColorScheme animatedColorScheme2 = this.f$4;
                Modifier modifier2 = this.f$7;
                int i4 = this.f$8;
                ((Integer) obj2).getClass();
                MediaKt.CardForegroundContent(i3, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), (Composer) obj, modifier2, contentScope2, expandable2, animatedColorScheme2, mediaViewModel2, z3, z4);
                break;
        }
        return Unit.INSTANCE;
    }
}
