package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.content.Content;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MovableElementKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SceneTransitionLayoutImpl f$0;
    public /* synthetic */ Content f$1;
    public /* synthetic */ ElementKey f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ Function3 f$4;
    public /* synthetic */ int f$5;

    public /* synthetic */ MovableElementKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$0;
                Content content = this.f$1;
                ElementKey elementKey = this.f$2;
                Modifier modifier = this.f$3;
                Function3 function3 = this.f$4;
                int i = this.f$5;
                ((Integer) obj2).intValue();
                MovableElementKt.ElementWithValues(sceneTransitionLayoutImpl, content, elementKey, modifier, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                SceneTransitionLayoutImpl sceneTransitionLayoutImpl2 = this.f$0;
                Content content2 = this.f$1;
                ElementKey elementKey2 = this.f$2;
                Modifier modifier2 = this.f$3;
                Function3 function32 = this.f$4;
                int i2 = this.f$5;
                ((Integer) obj2).intValue();
                MovableElementKt.Element(sceneTransitionLayoutImpl2, content2, elementKey2, modifier2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            default:
                SceneTransitionLayoutImpl sceneTransitionLayoutImpl3 = this.f$0;
                Content content3 = this.f$1;
                MovableElementKey movableElementKey = (MovableElementKey) this.f$2;
                Modifier modifier3 = this.f$3;
                Function3 function33 = this.f$4;
                int i3 = this.f$5;
                ((Integer) obj2).intValue();
                MovableElementKt.MovableElement(sceneTransitionLayoutImpl3, content3, movableElementKey, modifier3, function33, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
