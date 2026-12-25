package com.android.systemui.scene.data.repository;

import com.android.systemui.scene.data.model.DualShadeEducationImpressionModel;
import com.android.systemui.scene.data.repository.DualShadeEducationRepository;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ DualShadeEducationRepository f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CoroutineScope coroutineScope = this.f$0;
        DualShadeEducationRepository dualShadeEducationRepository = this.f$1;
        Map map = (Map) obj;
        if (!CoroutineScopeKt.isActive(coroutineScope)) {
            return Unit.INSTANCE;
        }
        DualShadeEducationRepository.Companion.Keys keys = DualShadeEducationRepository.Companion.Keys.INSTANCE;
        String str = (String) map.get(keys.getEverShownNotificationsShade().getName());
        dualShadeEducationRepository.getClass();
        dualShadeEducationRepository.setImpressions(new DualShadeEducationImpressionModel(Intrinsics.areEqual(str, "true"), Intrinsics.areEqual((String) map.get(keys.getEverShownQuickSettingsShade().getName()), "true"), Intrinsics.areEqual((String) map.get(keys.getEverShownNotificationsTooltip().getName()), "true"), Intrinsics.areEqual((String) map.get(keys.getEverShownQuickSettingsTooltip().getName()), "true")));
        return Unit.INSTANCE;
    }
}
