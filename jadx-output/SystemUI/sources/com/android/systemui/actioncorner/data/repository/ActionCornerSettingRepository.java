package com.android.systemui.actioncorner.data.repository;

import com.android.systemui.actioncorner.data.model.ActionType;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.wm.shell.desktopmode.api.DesktopMode;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ActionCornerSettingRepository {
    private final CoroutineDispatcher backgroundDispatcher;
    private final CoroutineScope backgroundScope;
    private final StateFlow bottomLeftCornerAction;
    private final StateFlow bottomRightCornerAction;
    private final Optional<DesktopMode> desktopMode;
    private final Flow isAnyActionConfigured;
    private final SecureSettingsRepository settingsRepository;
    private final StateFlow topLeftCornerAction;
    private final StateFlow topRightCornerAction;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.actioncorner.data.repository.ActionCornerSettingRepository$isAnyActionConfigured$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function5 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        /* synthetic */ Object L$3;
        int label;

        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(5, (Continuation) obj5);
            anonymousClass1.L$0 = (ActionType) obj;
            anonymousClass1.L$1 = (ActionType) obj2;
            anonymousClass1.L$2 = (ActionType) obj3;
            anonymousClass1.L$3 = (ActionType) obj4;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ActionType actionType = (ActionType) this.L$0;
            ActionType actionType2 = (ActionType) this.L$1;
            ActionType actionType3 = (ActionType) this.L$2;
            ActionType actionType4 = (ActionType) this.L$3;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ActionType[]{actionType, actionType2, actionType3, actionType4});
            boolean z = false;
            if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                Iterator it = listListOf.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((ActionType) it.next()) != ActionType.NONE) {
                        z = true;
                        break;
                    }
                }
            }
            return Boxing.boxBoolean(z);
        }
    }

    public ActionCornerSettingRepository(SecureSettingsRepository secureSettingsRepository, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Optional<DesktopMode> optional) {
        this.settingsRepository = secureSettingsRepository;
        this.backgroundScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.desktopMode = optional;
        StateFlow cornerActionFlow = getCornerActionFlow("action_corner_top_left_action");
        this.topLeftCornerAction = cornerActionFlow;
        StateFlow cornerActionFlow2 = getCornerActionFlow("action_corner_top_right_action");
        this.topRightCornerAction = cornerActionFlow2;
        StateFlow cornerActionFlow3 = getCornerActionFlow("action_corner_bottom_left_action");
        this.bottomLeftCornerAction = cornerActionFlow3;
        StateFlow cornerActionFlow4 = getCornerActionFlow("action_corner_bottom_right_action");
        this.bottomRightCornerAction = cornerActionFlow4;
        this.isAnyActionConfigured = FlowKt.distinctUntilChanged(FlowKt.combine(cornerActionFlow, cornerActionFlow2, cornerActionFlow3, cornerActionFlow4, new AnonymousClass1(5, null)));
    }

    public final StateFlow getBottomLeftCornerAction() {
        return this.bottomLeftCornerAction;
    }

    public final StateFlow getBottomRightCornerAction() {
        return this.bottomRightCornerAction;
    }

    public final StateFlow getCornerActionFlow(String str) {
        Flow flowIntSetting = this.settingsRepository.intSetting(str, 0);
        ActionCornerSettingRepository$getCornerActionFlow$$inlined$map$1 actionCornerSettingRepository$getCornerActionFlow$$inlined$map$1 = new ActionCornerSettingRepository$getCornerActionFlow$$inlined$map$1();
        actionCornerSettingRepository$getCornerActionFlow$$inlined$map$1.$this_unsafeTransform$inlined = flowIntSetting;
        actionCornerSettingRepository$getCornerActionFlow$$inlined$map$1.receiver$inlined = this;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(FlowKt.flowOn(actionCornerSettingRepository$getCornerActionFlow$$inlined$map$1, this.backgroundDispatcher), this.backgroundScope, SharingStarted.Companion.getEagerly(), ActionType.NONE);
    }

    public final StateFlow getTopLeftCornerAction() {
        return this.topLeftCornerAction;
    }

    public final StateFlow getTopRightCornerAction() {
        return this.topRightCornerAction;
    }

    public final Flow isAnyActionConfigured() {
        return this.isAnyActionConfigured;
    }
}
