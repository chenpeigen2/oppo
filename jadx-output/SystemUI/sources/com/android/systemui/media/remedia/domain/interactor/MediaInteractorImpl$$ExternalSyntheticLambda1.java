package com.android.systemui.media.remedia.domain.interactor;

import com.android.systemui.media.controls.shared.model.SuggestionData;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaInteractorImpl$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaInteractorImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SuggestionData suggestionData;
        Runnable onSuggestionSpaceVisible;
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                MediaInteractorImpl.Companion companion = MediaInteractorImpl.Companion;
                ((SuggestionData) obj2).getSuggestedMediaDeviceData().getConnect().invoke();
                break;
            default:
                MediaDataModel mediaDataModel = (MediaDataModel) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (!mediaDataModel.isResume && zBooleanValue && (suggestionData = mediaDataModel.getSuggestionData()) != null && (onSuggestionSpaceVisible = suggestionData.getOnSuggestionSpaceVisible()) != null) {
                    onSuggestionSpaceVisible.run();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
