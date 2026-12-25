package com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel;

import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class EmptyShadeViewModel$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ EmptyShadeViewModel$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                Flow configurationValues = ((ConfigurationInteractor) obj).getConfigurationValues();
                EmptyShadeViewModel$primaryLocale_delegate$lambda$2$$inlined$map$1 emptyShadeViewModel$primaryLocale_delegate$lambda$2$$inlined$map$1 = new EmptyShadeViewModel$primaryLocale_delegate$lambda$2$$inlined$map$1();
                emptyShadeViewModel$primaryLocale_delegate$lambda$2$$inlined$map$1.$this_unsafeTransform$inlined = configurationValues;
                VarHandle.storeStoreFence();
                return FlowKt.distinctUntilChanged(FlowKt.onStart(emptyShadeViewModel$primaryLocale_delegate$lambda$2$$inlined$map$1, new EmptyShadeViewModel$primaryLocale$2$2(2, null)));
            default:
                return EmptyShadeViewModel.$r8$lambda$x9KX3i6bNohKQ1x3wfN1K00DvBI((EmptyShadeViewModel) obj);
        }
    }
}
