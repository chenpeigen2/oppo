package com.android.systemui.biometrics.domain.interactor;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.biometrics.shared.model.WatchRangingState;
import com.android.systemui.common.coroutine.ChannelExt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PromptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ PromptSelectorInteractorImpl f$0;
    public /* synthetic */ ProducerScope f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PromptSelectorInteractorImpl promptSelectorInteractorImpl = this.f$0;
        ProducerScope producerScope = this.f$1;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        ExifInterface$$ExternalSyntheticOutline1.m(iIntValue, "authenticationState updated: ", "PromptSelectorInteractor");
        WatchRangingState watchRangingState = WatchRangingState.WATCH_RANGING_IDLE;
        if (iIntValue == 2) {
            promptSelectorInteractorImpl.logEvent(4, -1);
        } else if (iIntValue == 3) {
            promptSelectorInteractorImpl.logEvent(6, iIntValue2);
        } else if (iIntValue == 1) {
            promptSelectorInteractorImpl.logEvent(5, -1);
        }
        ChannelExt channelExt = ChannelExt.INSTANCE;
        for (Object obj3 : WatchRangingState.getEntries()) {
            if (((WatchRangingState) obj3).ordinal() == iIntValue) {
                channelExt.trySendWithFailureLogging(producerScope, obj3, "PromptSelectorInteractor", "Error sending WatchRangingState");
                return Unit.INSTANCE;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Collection contains no element matching the predicate.");
        return null;
    }
}
