package com.android.compose.animation.scene;

import com.android.compose.animation.scene.SceneTransitions;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SceneTransitions$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContentKey f$0;
    public /* synthetic */ ContentKey f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = false;
        switch (this.$r8$classId) {
            case 0:
                ContentKey contentKey = this.f$0;
                ContentKey contentKey2 = this.f$1;
                TransitionSpecImpl transitionSpecImpl = (TransitionSpecImpl) obj;
                SceneTransitions.Companion companion = SceneTransitions.Companion;
                if (Intrinsics.areEqual(transitionSpecImpl.getFrom(), contentKey) && Intrinsics.areEqual(transitionSpecImpl.getTo(), contentKey2)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                ContentKey contentKey3 = this.f$0;
                ContentKey contentKey4 = this.f$1;
                TransitionSpecImpl transitionSpecImpl2 = (TransitionSpecImpl) obj;
                SceneTransitions.Companion companion2 = SceneTransitions.Companion;
                if (Intrinsics.areEqual(transitionSpecImpl2.getFrom(), contentKey3) && Intrinsics.areEqual(transitionSpecImpl2.getTo(), contentKey4)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                ContentKey contentKey5 = this.f$0;
                ContentKey contentKey6 = this.f$1;
                TransitionSpecImpl transitionSpecImpl3 = (TransitionSpecImpl) obj;
                SceneTransitions.Companion companion3 = SceneTransitions.Companion;
                if ((Intrinsics.areEqual(transitionSpecImpl3.getFrom(), contentKey5) && transitionSpecImpl3.getTo() == null) || (Intrinsics.areEqual(transitionSpecImpl3.getTo(), contentKey6) && transitionSpecImpl3.getFrom() == null)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                ContentKey contentKey7 = this.f$0;
                ContentKey contentKey8 = this.f$1;
                TransitionSpecImpl transitionSpecImpl4 = (TransitionSpecImpl) obj;
                SceneTransitions.Companion companion4 = SceneTransitions.Companion;
                if ((Intrinsics.areEqual(transitionSpecImpl4.getFrom(), contentKey7) && transitionSpecImpl4.getTo() == null) || (Intrinsics.areEqual(transitionSpecImpl4.getTo(), contentKey8) && transitionSpecImpl4.getFrom() == null)) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
