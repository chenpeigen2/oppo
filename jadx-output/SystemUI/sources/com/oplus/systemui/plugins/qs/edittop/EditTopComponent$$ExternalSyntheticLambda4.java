package com.oplus.systemui.plugins.qs.edittop;

import android.content.res.Resources;
import com.android.systemui.R;
import com.oplus.systemui.plugins.qs.OplusQSRootView;
import com.oplus.systemui.plugins.qs.edittop.EditTopComponent;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class EditTopComponent$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSRootView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Resources.NotFoundException {
        float dimension;
        int i = this.$r8$classId;
        OplusQSRootView oplusQSRootView = this.f$0;
        switch (i) {
            case 0:
                EditTopComponent.Companion companion = EditTopComponent.Companion;
                dimension = oplusQSRootView.getContext().getResources().getDimension(R.dimen.qs_edit_top_button_height);
                break;
            case 1:
                EditTopComponent.Companion companion2 = EditTopComponent.Companion;
                dimension = oplusQSRootView.getContext().getResources().getDimension(R.dimen.qs_edit_top_button_height);
                break;
            default:
                EditTopComponent.Companion companion3 = EditTopComponent.Companion;
                dimension = oplusQSRootView.getContext().getResources().getDimension(R.dimen.qs_edit_top_button_height);
                break;
        }
        return Float.valueOf(dimension / 2.0f);
    }
}
