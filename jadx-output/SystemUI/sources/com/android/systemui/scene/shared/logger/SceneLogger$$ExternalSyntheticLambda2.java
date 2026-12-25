package com.android.systemui.scene.shared.logger;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.scene.data.model.SceneStack;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SceneLogger$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SceneLogger f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ SceneLogger$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return SceneLogger.$r8$lambda$1ZycRJ_B94WxLPSNBvC21YUd53E(this.f$0, (SceneStack) this.f$1, (String) this.f$2);
            default:
                return SceneLogger.$r8$lambda$_24cBCH6YXo9oBPXvRP9p9B3CJw(this.f$0, (SceneKey) this.f$1, this.f$2);
        }
    }
}
