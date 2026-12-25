package com.oplus.anim;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class EffectiveCompositionFactory$$ExternalSyntheticLambda5 implements EffectiveAnimationListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ AtomicBoolean f$1;

    @Override // com.oplus.anim.EffectiveAnimationListener
    public final void onResult(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                String str = this.f$0;
                AtomicBoolean atomicBoolean = this.f$1;
                Map map = EffectiveCompositionFactory.taskCache;
                map.remove(str);
                atomicBoolean.set(true);
                if (map.size() == 0) {
                    EffectiveCompositionFactory.notifyTaskCacheIdleListeners();
                    break;
                }
                break;
            default:
                String str2 = this.f$0;
                AtomicBoolean atomicBoolean2 = this.f$1;
                Map map2 = EffectiveCompositionFactory.taskCache;
                map2.remove(str2);
                atomicBoolean2.set(true);
                if (map2.size() == 0) {
                    EffectiveCompositionFactory.notifyTaskCacheIdleListeners();
                    break;
                }
                break;
        }
    }
}
