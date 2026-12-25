package com.android.compose.animation.scene.content;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.MovableElementKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ContentScopeImpl$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContentScopeImpl f$0;
    public /* synthetic */ ElementKey f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ContentScopeImpl contentScopeImpl = this.f$0;
                ElementKey elementKey = this.f$1;
                Modifier modifier = this.f$2;
                Function3 function3 = this.f$3;
                int i = this.f$4;
                ((Integer) obj2).getClass();
                contentScopeImpl.ElementWithValues(elementKey, modifier, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                ContentScopeImpl contentScopeImpl2 = this.f$0;
                ElementKey elementKey2 = this.f$1;
                Modifier modifier2 = this.f$2;
                Function3 function32 = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).getClass();
                contentScopeImpl2.Element(elementKey2, modifier2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            default:
                ContentScopeImpl contentScopeImpl3 = this.f$0;
                MovableElementKey movableElementKey = (MovableElementKey) this.f$1;
                Modifier modifier3 = this.f$2;
                Function3 function33 = this.f$3;
                int i3 = this.f$4;
                ((Integer) obj2).getClass();
                contentScopeImpl3.MovableElement(movableElementKey, modifier3, function33, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
