package com.android.systemui.biometrics.data.repository;

import android.util.Log;
import com.android.systemui.biometrics.shared.model.AuthenticationState;
import com.android.systemui.common.coroutine.ChannelExt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ProducerScope f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ProducerScope producerScope = this.f$0;
        AuthenticationState authenticationState = (AuthenticationState) obj;
        Log.d("BiometricStatusRepositoryImpl", "authenticationState updated: " + authenticationState);
        ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, authenticationState, "BiometricStatusRepositoryImpl", "Error sending AuthenticationState state");
        return Unit.INSTANCE;
    }
}
