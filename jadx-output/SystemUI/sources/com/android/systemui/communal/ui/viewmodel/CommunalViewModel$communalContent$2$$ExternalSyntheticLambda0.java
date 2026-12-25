package com.android.systemui.communal.ui.viewmodel;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalViewModel$communalContent$2$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("CommunalContent: ", ((LogMessage) obj).getStr1());
            case 1:
                return ((CommunalContentModel) obj).getKey();
            case 2:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("_isMediaHostVisible: ", ((LogMessage) obj).getBool1());
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("Content updated: ", ((LogMessage) obj).getStr1());
            default:
                return ((CommunalContentModel) obj).getKey();
        }
    }
}
