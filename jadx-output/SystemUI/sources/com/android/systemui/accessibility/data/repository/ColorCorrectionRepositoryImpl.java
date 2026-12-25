package com.android.systemui.accessibility.data.repository;

import android.os.UserHandle;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ColorCorrectionRepositoryImpl implements ColorCorrectionRepository {
    public static final Companion Companion = new Companion();
    private static final String SETTING_NAME = "accessibility_display_daltonizer_enabled";
    private final CoroutineContext bgCoroutineContext;
    private final CoroutineScope scope;
    private final SecureSettings secureSettings;
    private final Map<Integer, Flow> userMap = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.ColorCorrectionRepositoryImpl$setIsEnabled$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isEnabled;
        final /* synthetic */ UserHandle $userHandle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, UserHandle userHandle, Continuation continuation) {
            super(2, continuation);
            this.$isEnabled = z;
            this.$userHandle = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ColorCorrectionRepositoryImpl.this.new AnonymousClass2(this.$isEnabled, this.$userHandle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SecureSettings secureSettings = ColorCorrectionRepositoryImpl.this.secureSettings;
            boolean z = this.$isEnabled;
            return Boxing.boxBoolean(secureSettings.putIntForUser(ColorCorrectionRepositoryImpl.SETTING_NAME, z ? 1 : 0, this.$userHandle.getIdentifier()));
        }
    }

    public ColorCorrectionRepositoryImpl(CoroutineContext coroutineContext, CoroutineScope coroutineScope, SecureSettings secureSettings) {
        this.bgCoroutineContext = coroutineContext;
        this.scope = coroutineScope;
        this.secureSettings = secureSettings;
    }

    @Override // com.android.systemui.accessibility.data.repository.ColorCorrectionRepository
    public Flow isEnabled(UserHandle userHandle) {
        Map<Integer, Flow> map = this.userMap;
        Integer numValueOf = Integer.valueOf(userHandle.getIdentifier());
        Flow flowShareIn = map.get(numValueOf);
        if (flowShareIn == null) {
            Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(this.secureSettings, userHandle.getIdentifier(), SETTING_NAME), new ColorCorrectionRepositoryImpl$isEnabled$1$1(2, null));
            ColorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1 colorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1 = new ColorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1();
            colorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
            colorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1.this$0 = this;
            colorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1.$userHandle$inlined = userHandle;
            VarHandle.storeStoreFence();
            flowShareIn = FlowKt.shareIn(FlowKt.flowOn(FlowKt.distinctUntilChanged(colorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1), this.bgCoroutineContext), this.scope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), 1);
            map.put(numValueOf, flowShareIn);
        }
        return flowShareIn;
    }

    @Override // com.android.systemui.accessibility.data.repository.ColorCorrectionRepository
    public Object setIsEnabled(boolean z, UserHandle userHandle, Continuation continuation) {
        return BuildersKt.withContext(this.bgCoroutineContext, new AnonymousClass2(z, userHandle, null), continuation);
    }
}
