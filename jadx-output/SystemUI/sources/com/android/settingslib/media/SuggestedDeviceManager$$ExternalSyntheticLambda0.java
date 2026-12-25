package com.android.settingslib.media;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SuggestedDeviceManager$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SuggestedDeviceManager f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SuggestedDeviceManager suggestedDeviceManager = this.f$0;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        suggestedDeviceManager.getClass();
        if (!suggestedDeviceManager.isCurrentSuggestion(((SuggestedDeviceState) obj).getSuggestedDeviceInfo())) {
            Log.w("SuggestedDeviceManager", "onSuggestedDeviceConnectionFinished. Suggestion got changed.");
        } else if (!zBooleanValue) {
            suggestedDeviceManager.overrideSuggestedStateWithExpiration(3, 10000L);
        }
        return Unit.INSTANCE;
    }
}
