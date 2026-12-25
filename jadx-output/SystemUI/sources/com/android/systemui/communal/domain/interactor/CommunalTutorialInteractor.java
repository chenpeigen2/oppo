package com.android.systemui.communal.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.data.repository.CommunalTutorialRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalTutorialInteractor {
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final CommunalTutorialRepository communalTutorialRepository;
    private final StateFlow isTutorialAvailable;
    private final CoroutineScope scope;
    private final Flow tutorialStateToUpdate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalTutorialInteractor$isTutorialAvailable$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function4 {
        /* synthetic */ int I$0;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            int iIntValue = ((Number) obj3).intValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4, (Continuation) obj4);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            anonymousClass1.I$0 = iIntValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            int i = this.I$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2 && i != 10);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public CommunalTutorialInteractor(CoroutineScope coroutineScope, CommunalTutorialRepository communalTutorialRepository, KeyguardInteractor keyguardInteractor, CommunalSettingsInteractor communalSettingsInteractor, CommunalInteractor communalInteractor, TableLogBuffer tableLogBuffer) {
        this.scope = coroutineScope;
        this.communalTutorialRepository = communalTutorialRepository;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.isTutorialAvailable = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.combine(communalInteractor.isCommunalAvailable(), keyguardInteractor.isKeyguardVisible(), communalTutorialRepository.getTutorialSettingState(), new AnonymousClass1(4, null)), tableLogBuffer, "", "isTutorialAvailable", false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
        this.tutorialStateToUpdate = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(FlowKt.transformLatest(communalTutorialRepository.getTutorialSettingState(), new CommunalTutorialInteractor$special$$inlined$flatMapLatest$1(null, communalInteractor, this))));
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new CommunalTutorialInteractor$listenForTransitionToUpdateTutorialState$1(this, null), 7);
    }

    public final StateFlow isTutorialAvailable() {
        return this.isTutorialAvailable;
    }
}
