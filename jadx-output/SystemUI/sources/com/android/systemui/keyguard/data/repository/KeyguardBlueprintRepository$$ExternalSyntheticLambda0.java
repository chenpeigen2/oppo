package com.android.systemui.keyguard.data.repository;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardBlueprintRepository$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return Bundler$$ExternalSyntheticOutline0.m("Could not find blueprint with id: ", logMessage.getStr1(), ". Perhaps it was not added to KeyguardBlueprintModule?");
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("Skipping low priority transition: ", logMessage.getStr1());
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("refreshBlueprint: Failed to emit blueprint refresh: ", logMessage.getStr1());
        }
    }
}
