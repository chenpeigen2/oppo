package com.android.systemui.education.domain.interactor;

import com.android.systemui.education.data.model.GestureEduModel;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ContextualEducationInteractor$$ExternalSyntheticLambda5 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(((GestureEduModel) obj).getSignalCount() == ((GestureEduModel) obj2).getSignalCount());
    }
}
