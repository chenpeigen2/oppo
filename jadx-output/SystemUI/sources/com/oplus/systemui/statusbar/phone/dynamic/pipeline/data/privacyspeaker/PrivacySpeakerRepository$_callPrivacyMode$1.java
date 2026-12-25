package com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.privacyspeaker;

import android.database.ContentObserver;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.util.settings.GlobalSettings;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class PrivacySpeakerRepository$_callPrivacyMode$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ GlobalSettings $globalSettings;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacySpeakerRepository$_callPrivacyMode$1(GlobalSettings globalSettings, Continuation continuation) {
        super(2, continuation);
        this.$globalSettings = globalSettings;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PrivacySpeakerRepository$_callPrivacyMode$1 privacySpeakerRepository$_callPrivacyMode$1 = new PrivacySpeakerRepository$_callPrivacyMode$1(this.$globalSettings, continuation);
        privacySpeakerRepository$_callPrivacyMode$1.L$0 = obj;
        return privacySpeakerRepository$_callPrivacyMode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrivacySpeakerRepository$_callPrivacyMode$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.ContentObserver, com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.privacyspeaker.PrivacySpeakerRepository$_callPrivacyMode$1$observer$1, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ?? r7 = new ContentObserver() { // from class: com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.privacyspeaker.PrivacySpeakerRepository$_callPrivacyMode$1$observer$1
                {
                    super(null);
                }

                @Override // android.database.ContentObserver
                public final void onChange(boolean z) {
                    producerScope.mo11133trySendJP2dKIU(Unit.INSTANCE);
                }
            };
            producerScope.mo11133trySendJP2dKIU(Unit.INSTANCE);
            this.$globalSettings.registerContentObserverSync("oplus_call_privacy_mode", (ContentObserver) r7);
            GlobalSettings globalSettings = this.$globalSettings;
            PrivacySpeakerRepository$_callPrivacyMode$1$$ExternalSyntheticLambda0 privacySpeakerRepository$_callPrivacyMode$1$$ExternalSyntheticLambda0 = new PrivacySpeakerRepository$_callPrivacyMode$1$$ExternalSyntheticLambda0();
            privacySpeakerRepository$_callPrivacyMode$1$$ExternalSyntheticLambda0.f$0 = globalSettings;
            privacySpeakerRepository$_callPrivacyMode$1$$ExternalSyntheticLambda0.f$1 = r7;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(r7);
            this.label = 1;
            if (BuildScopeKt.awaitClose(privacySpeakerRepository$_callPrivacyMode$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
