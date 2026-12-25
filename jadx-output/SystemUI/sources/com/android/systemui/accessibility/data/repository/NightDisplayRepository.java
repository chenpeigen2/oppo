package com.android.systemui.accessibility.data.repository;

import android.hardware.display.ColorDisplayManager;
import android.os.UserHandle;
import com.android.systemui.accessibility.data.model.NightDisplayState;
import com.android.systemui.dagger.NightDisplayListenerModule$Builder;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import com.android.systemui.user.utils.UserScopedService;
import com.android.systemui.util.kotlin.LocationControllerExtKt;
import com.android.systemui.util.settings.GlobalSettings;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NightDisplayRepository {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String DISPLAY_AUTO_MODE_RAW_SETTING_NAME = "night_display_auto_mode";

    @Deprecated
    public static final String IS_FORCE_AUTO_MODE_AVAILABLE_SETTING_NAME = "night_display_forced_auto_mode_available";

    @Deprecated
    public static final String NIGHT_DISPLAY_FORCED_AUTO_MODE_AVAILABLE = "1";
    private final CoroutineContext bgCoroutineContext;
    private final UserScopedService colorDisplayManagerUserScopedService;
    private final GlobalSettings globalSettings;
    private final Flow isForceAutoModeAvailable;
    private final LocationController locationController;
    private final NightDisplayListenerModule$Builder nightDisplayListenerBuilder;
    private final CoroutineScope scope;
    private final SecureSettings secureSettings;
    private final Map<Integer, Flow> stateFlowUserMap = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.NightDisplayRepository$setNightDisplayActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $activated;
        final /* synthetic */ UserHandle $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UserHandle userHandle, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$user = userHandle;
            this.$activated = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NightDisplayRepository.this.new AnonymousClass2(this.$user, this.$activated, continuation);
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
            ((ColorDisplayManager) NightDisplayRepository.this.colorDisplayManagerUserScopedService.forUser(this.$user)).setNightDisplayActivated(this.$activated);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.NightDisplayRepository$setNightDisplayAutoMode$2, reason: invalid class name and case insensitive filesystem */
    final class C11842 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $autoMode;
        final /* synthetic */ UserHandle $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11842(UserHandle userHandle, int i, Continuation continuation) {
            super(2, continuation);
            this.$user = userHandle;
            this.$autoMode = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NightDisplayRepository.this.new C11842(this.$user, this.$autoMode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11842) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ((ColorDisplayManager) NightDisplayRepository.this.colorDisplayManagerUserScopedService.forUser(this.$user)).setNightDisplayAutoMode(this.$autoMode);
            return Unit.INSTANCE;
        }
    }

    public NightDisplayRepository(CoroutineContext coroutineContext, CoroutineScope coroutineScope, GlobalSettings globalSettings, SecureSettings secureSettings, NightDisplayListenerModule$Builder nightDisplayListenerModule$Builder, UserScopedService userScopedService, LocationController locationController) {
        this.bgCoroutineContext = coroutineContext;
        this.scope = coroutineScope;
        this.globalSettings = globalSettings;
        this.secureSettings = secureSettings;
        this.nightDisplayListenerBuilder = nightDisplayListenerModule$Builder;
        this.colorDisplayManagerUserScopedService = userScopedService;
        this.locationController = locationController;
        Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(globalSettings, IS_FORCE_AUTO_MODE_AVAILABLE_SETTING_NAME), new NightDisplayRepository$isForceAutoModeAvailable$1(2, null));
        NightDisplayRepository$special$$inlined$map$1 nightDisplayRepository$special$$inlined$map$1 = new NightDisplayRepository$special$$inlined$map$1();
        nightDisplayRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        nightDisplayRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isForceAutoModeAvailable = FlowKt.distinctUntilChanged(nightDisplayRepository$special$$inlined$map$1);
    }

    public final NightDisplayState initialState(UserHandle userHandle) {
        ColorDisplayManager colorDisplayManager = (ColorDisplayManager) this.colorDisplayManagerUserScopedService.forUser(userHandle);
        return new NightDisplayState(colorDisplayManager.getNightDisplayAutoMode(), colorDisplayManager.isNightDisplayActivated(), colorDisplayManager.getNightDisplayCustomStartTime(), colorDisplayManager.getNightDisplayCustomEndTime(), Intrinsics.areEqual(this.globalSettings.getString(IS_FORCE_AUTO_MODE_AVAILABLE_SETTING_NAME), "1") && isNightDisplayAutoModeRawSettingNotSet(userHandle.getIdentifier()), ((LocationControllerImpl) this.locationController).isLocationEnabled());
    }

    public final boolean isNightDisplayAutoModeRawSettingNotSet(int i) {
        return this.secureSettings.getIntForUser(DISPLAY_AUTO_MODE_RAW_SETTING_NAME, -1, i) == -1;
    }

    public final Flow nightDisplayState(UserHandle userHandle) {
        Flow flowFlowOf;
        Flow flow = this.stateFlowUserMap.get(Integer.valueOf(userHandle.getIdentifier()));
        if (flow != null) {
            return flow;
        }
        Flow flowCallbackFlow = FlowKt.callbackFlow(new NightDisplayRepository$colorDisplayManagerChangeEventFlow$1(this, userHandle, null));
        Flow flow2 = this.isForceAutoModeAvailable;
        if (userHandle.getIdentifier() == -10000) {
            flowFlowOf = FlowKt.flowOf(Boolean.TRUE);
        } else {
            Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(this.secureSettings, userHandle.getIdentifier(), DISPLAY_AUTO_MODE_RAW_SETTING_NAME), new NightDisplayRepository$isDisplayAutoModeRawNotSet$1(2, null));
            NightDisplayRepository$isDisplayAutoModeRawNotSet$$inlined$map$1 nightDisplayRepository$isDisplayAutoModeRawNotSet$$inlined$map$1 = new NightDisplayRepository$isDisplayAutoModeRawNotSet$$inlined$map$1();
            nightDisplayRepository$isDisplayAutoModeRawNotSet$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
            nightDisplayRepository$isDisplayAutoModeRawNotSet$$inlined$map$1.this$0 = this;
            nightDisplayRepository$isDisplayAutoModeRawNotSet$$inlined$map$1.$userHandle$inlined = userHandle;
            VarHandle.storeStoreFence();
            flowFlowOf = nightDisplayRepository$isDisplayAutoModeRawNotSet$$inlined$map$1;
        }
        Flow flowCombine = FlowKt.combine(flow2, FlowKt.distinctUntilChanged(flowFlowOf), new NightDisplayRepository$shouldForceAutoMode$1(3, null));
        NightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$1 nightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$1 = new NightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$1(0);
        nightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$1.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        Flow flowIsLocationEnabledFlow = LocationControllerExtKt.isLocationEnabledFlow(this.locationController);
        NightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$1 nightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$12 = new NightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$1(1);
        nightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$12.$this_unsafeTransform$inlined = flowIsLocationEnabledFlow;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowKt.conflate(FlowKt.scan(FlowKt.merge(flowCallbackFlow, nightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$1, nightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$12), initialState(userHandle), new NightDisplayRepository$nightDisplayState$1$3(3, null))), new NightDisplayRepository$nightDisplayState$1$4(this, userHandle, null)), this.bgCoroutineContext), this.scope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), new NightDisplayState(0, true, null, null, false, false));
    }

    public final Object setNightDisplayActivated(boolean z, UserHandle userHandle, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.bgCoroutineContext, new AnonymousClass2(userHandle, z, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object setNightDisplayAutoMode(int i, UserHandle userHandle, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.bgCoroutineContext, new C11842(userHandle, i, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
