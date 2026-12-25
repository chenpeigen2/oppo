package com.android.systemui.complication;

import android.content.pm.UserInfo;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.ArraySet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.dream.DreamBackend;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.shared.condition.Monitor;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.condition.ConditionalCoreStartable;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ComplicationTypesUpdater extends ConditionalCoreStartable {
    private final CoroutineScope bgScope;
    private final DreamBackend dreamBackend;
    private final DreamOverlayStateController dreamOverlayStateController;
    private final SecureSettingsRepository secureSettingsRepository;
    private final SelectedUserInteractor selectedUserInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.complication.ComplicationTypesUpdater$onStart$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $complicationsEnabled;
        final /* synthetic */ Flow $homeControlsEnabled;
        final /* synthetic */ Flow $lockscreenControlsEnabled;
        int label;
        final /* synthetic */ ComplicationTypesUpdater this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.complication.ComplicationTypesUpdater$onStart$1$1, reason: invalid class name and collision with other inner class name */
        final class C01661 extends SuspendLambda implements Function5 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ComplicationTypesUpdater this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01661(ComplicationTypesUpdater complicationTypesUpdater, Continuation continuation) {
                super(5, continuation);
                this.this$0 = complicationTypesUpdater;
            }

            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                ((Boolean) obj).booleanValue();
                ((Boolean) obj2).booleanValue();
                ((Boolean) obj3).booleanValue();
                C01661 c01661 = new C01661(this.this$0, (Continuation) obj5);
                c01661.L$0 = (UserInfo) obj4;
                return c01661.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                UserInfo userInfo = (UserInfo) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxInt(ComplicationTypesUpdater.access$getAvailableComplicationTypes(this.this$0, userInfo.getUserHandle()));
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.complication.ComplicationTypesUpdater$onStart$1$2, reason: invalid class name */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ ComplicationTypesUpdater this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.this$0.dreamOverlayStateController.setAvailableComplicationTypes(((Number) obj).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Flow flow, Flow flow2, Flow flow3, ComplicationTypesUpdater complicationTypesUpdater, Continuation continuation) {
            super(2, continuation);
            this.$complicationsEnabled = flow;
            this.$homeControlsEnabled = flow2;
            this.$lockscreenControlsEnabled = flow3;
            this.this$0 = complicationTypesUpdater;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$complicationsEnabled, this.$homeControlsEnabled, this.$lockscreenControlsEnabled, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(this.$complicationsEnabled, this.$homeControlsEnabled, this.$lockscreenControlsEnabled, this.this$0.selectedUserInteractor.getSelectedUserInfo(), new C01661(this.this$0, null)));
                ComplicationTypesUpdater complicationTypesUpdater = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = complicationTypesUpdater;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowDistinctUntilChanged.collect(anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public ComplicationTypesUpdater(DreamBackend dreamBackend, DreamOverlayStateController dreamOverlayStateController, SecureSettingsRepository secureSettingsRepository, SelectedUserInteractor selectedUserInteractor, CoroutineScope coroutineScope, Monitor monitor) {
        super(monitor);
        this.dreamBackend = dreamBackend;
        this.dreamOverlayStateController = dreamOverlayStateController;
        this.secureSettingsRepository = secureSettingsRepository;
        this.selectedUserInteractor = selectedUserInteractor;
        this.bgScope = coroutineScope;
    }

    public static final int access$getAvailableComplicationTypes(ComplicationTypesUpdater complicationTypesUpdater, UserHandle userHandle) {
        DreamBackend dreamBackend = complicationTypesUpdater.dreamBackend;
        ArraySet arraySet = Settings.Secure.getIntForUser(dreamBackend.mContext.getContentResolver(), "screensaver_complications_enabled", 1, userHandle.getIdentifier()) == 1 ? new ArraySet(dreamBackend.mSupportedComplications) : new ArraySet();
        if (!dreamBackend.getHomeControlsEnabled(userHandle)) {
            arraySet.remove(6);
        } else if (dreamBackend.mSupportedComplications.contains(6)) {
            arraySet.add(6);
        }
        return arraySet.stream().mapToInt(new ComplicationUtils$$ExternalSyntheticLambda0()).reduce(0, new ComplicationUtils$$ExternalSyntheticLambda1());
    }

    @Override // com.android.systemui.util.condition.ConditionalCoreStartable
    public final void onStart() {
        CoroutineTracingKt.launchTraced$default(this.bgScope, "ComplicationTypesUpdater#onStart", null, null, new AnonymousClass1(this.secureSettingsRepository.boolSetting("screensaver_complications_enabled", false), this.secureSettingsRepository.boolSetting("screensaver_home_controls_enabled", false), this.secureSettingsRepository.boolSetting("lockscreen_show_controls", false), this, null), 6);
    }
}
