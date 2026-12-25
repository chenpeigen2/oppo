package com.android.systemui.model;

import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SceneContainerPluginImpl$$ExternalSyntheticLambda7 implements Function0 {
    public /* synthetic */ SceneContainerPluginImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ((ShadeDisplaysRepository) this.f$0.shadeDisplaysRepository.get()).getPendingDisplayId();
    }
}
