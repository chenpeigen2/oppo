package com.android.systemui.scene.data.repository;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.unit.IntRect;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import com.android.systemui.common.data.datastore.DataStoreWrapper;
import com.android.systemui.common.data.datastore.DataStoreWrapperFactory;
import com.android.systemui.scene.data.model.DualShadeEducationImpressionModel;
import com.android.systemui.scene.shared.model.DualShadeEducationElement;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DualShadeEducationRepository {
    public static final Companion Companion = new Companion();
    private static final String DATA_STORE_FILE_NAME = "dual_shade_education.preferences_pb";
    private final SnapshotStateMap _elementBounds;
    private final CoroutineScope backgroundScope;
    private DataStoreWrapper dataStore;
    private Job dataStoreJob;
    private final DataStoreWrapperFactory dataStoreWrapperFactory;
    private final MutableState impressions$delegate = SnapshotStateKt.mutableStateOf(new DualShadeEducationImpressionModel(false, false, false, false), SnapshotStateKt.structuralEqualityPolicy());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class Keys {
            public static final Keys INSTANCE = new Keys();
            private static final Preferences.Key EverShownNotificationsShade = PreferencesKeys.stringKey("ever_shown_notifications_shade");
            private static final Preferences.Key EverShownQuickSettingsShade = PreferencesKeys.stringKey("ever_shown_quick_settings_shade");
            private static final Preferences.Key EverShownNotificationsTooltip = PreferencesKeys.stringKey("ever_shown_notifications_tooltip");
            private static final Preferences.Key EverShownQuickSettingsTooltip = PreferencesKeys.stringKey("ever_shown_quick_settings_tooltip");

            public final Preferences.Key getEverShownNotificationsShade() {
                return EverShownNotificationsShade;
            }

            public final Preferences.Key getEverShownNotificationsTooltip() {
                return EverShownNotificationsTooltip;
            }

            public final Preferences.Key getEverShownQuickSettingsShade() {
                return EverShownQuickSettingsShade;
            }

            public final Preferences.Key getEverShownQuickSettingsTooltip() {
                return EverShownQuickSettingsTooltip;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.data.repository.DualShadeEducationRepository$activateFor$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DualShadeEducationRepository.this.activateFor(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.data.repository.DualShadeEducationRepository$activateFor$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ DataStoreWrapper $newDataStore;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DataStoreWrapper dataStoreWrapper, Continuation continuation) {
            super(2, continuation);
            this.$newDataStore = dataStoreWrapper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = DualShadeEducationRepository.this.new AnonymousClass2(this.$newDataStore, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DualShadeEducationRepository dualShadeEducationRepository = DualShadeEducationRepository.this;
                DataStoreWrapper dataStoreWrapper = this.$newDataStore;
                DualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0 dualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0 = new DualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0();
                dualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0.f$0 = coroutineScope;
                dualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0.f$1 = dualShadeEducationRepository;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                dualShadeEducationRepository.getClass();
                Flow data = dataStoreWrapper.getData();
                DualShadeEducationRepository$repeatWhenPrefsChange$2 dualShadeEducationRepository$repeatWhenPrefsChange$2 = new DualShadeEducationRepository$repeatWhenPrefsChange$2();
                dualShadeEducationRepository$repeatWhenPrefsChange$2.$receiver = dualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                Object objCollect = data.collect(dualShadeEducationRepository$repeatWhenPrefsChange$2, this);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.data.repository.DualShadeEducationRepository$persist$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C15322 extends SuspendLambda implements Function2 {
        final /* synthetic */ Preferences.Key $key;
        final /* synthetic */ boolean $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15322(Preferences.Key key, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$key = key;
            this.$value = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DualShadeEducationRepository.this.new C15322(this.$key, this.$value, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15322) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DataStoreWrapper dataStoreWrapper = DualShadeEducationRepository.this.dataStore;
                if (dataStoreWrapper == null) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Cannot persist values to a null data store. Call activateFor before doing so");
                    return null;
                }
                Preferences.Key key = this.$key;
                boolean z = this.$value;
                DualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0 dualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0 = new DualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0();
                dualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0.f$0 = key;
                dualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0.f$1 = z;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (dataStoreWrapper.edit(dualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public DualShadeEducationRepository(CoroutineScope coroutineScope, DataStoreWrapperFactory dataStoreWrapperFactory) {
        this.backgroundScope = coroutineScope;
        this.dataStoreWrapperFactory = dataStoreWrapperFactory;
        DualShadeEducationElement dualShadeEducationElement = DualShadeEducationElement.Notifications;
        IntRect.Companion companion = IntRect.Companion;
        this._elementBounds = SnapshotStateKt.mutableStateMapOf(TuplesKt.to(dualShadeEducationElement, companion.getZero()), TuplesKt.to(DualShadeEducationElement.QuickSettings, companion.getZero()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setImpressions(DualShadeEducationImpressionModel dualShadeEducationImpressionModel) {
        this.impressions$delegate.setValue(dualShadeEducationImpressionModel);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object activateFor(int r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.scene.data.repository.DualShadeEducationRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.scene.data.repository.DualShadeEducationRepository$activateFor$1 r0 = (com.android.systemui.scene.data.repository.DualShadeEducationRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.scene.data.repository.DualShadeEducationRepository$activateFor$1 r0 = new com.android.systemui.scene.data.repository.DualShadeEducationRepository$activateFor$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2c
            int r6 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L44
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.Job r7 = r5.dataStoreJob
            if (r7 == 0) goto L44
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.JobKt.cancelAndJoin(r7, r0)
            if (r7 != r1) goto L44
            return r1
        L44:
            kotlinx.coroutines.CoroutineScope r7 = r5.backgroundScope
            kotlin.coroutines.CoroutineContext r7 = r7.getCoroutineContext()
            kotlinx.coroutines.CoroutineScope r0 = r5.backgroundScope
            kotlin.coroutines.CoroutineContext r0 = r0.getCoroutineContext()
            kotlinx.coroutines.Job$Key r1 = kotlinx.coroutines.Job.Key
            kotlin.coroutines.CoroutineContext$Element r0 = r0.get(r1)
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            kotlinx.coroutines.CompletableJob r0 = kotlinx.coroutines.JobKt.Job(r0)
            kotlin.coroutines.CoroutineContext r7 = r7.plus(r0)
            kotlinx.coroutines.CoroutineScope r7 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r7)
            kotlin.coroutines.CoroutineContext r0 = r7.getCoroutineContext()
            kotlin.coroutines.CoroutineContext$Element r0 = r0.get(r1)
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            r5.dataStoreJob = r0
            com.android.systemui.common.data.datastore.DataStoreWrapperFactory r0 = r5.dataStoreWrapperFactory
            java.lang.String r1 = "dual_shade_education.preferences_pb"
            com.android.systemui.common.data.datastore.DataStoreWrapper r6 = r0.create(r1, r6, r7)
            r5.dataStore = r6
            com.android.systemui.scene.data.repository.DualShadeEducationRepository$activateFor$2 r0 = new com.android.systemui.scene.data.repository.DualShadeEducationRepository$activateFor$2
            r0.<init>(r6, r3)
            r5 = 3
            kotlinx.coroutines.BuildersKt.launch$default(r7, r3, r3, r0, r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.data.repository.DualShadeEducationRepository.activateFor(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Map<DualShadeEducationElement, IntRect> getElementBounds() {
        return this._elementBounds;
    }

    public final DualShadeEducationImpressionModel getImpressions() {
        return (DualShadeEducationImpressionModel) this.impressions$delegate.getValue();
    }

    public final Object persist(Preferences.Key key, boolean z, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundScope.getCoroutineContext(), new C15322(key, z, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void setElementBounds(DualShadeEducationElement dualShadeEducationElement, IntRect intRect) {
        this._elementBounds.put(dualShadeEducationElement, intRect);
    }

    public final Object setEverShownNotificationsShade(boolean z, Continuation continuation) {
        Object objPersist = persist(Companion.Keys.INSTANCE.getEverShownNotificationsShade(), z, continuation);
        return objPersist == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPersist : Unit.INSTANCE;
    }

    public final Object setEverShownNotificationsTooltip(boolean z, Continuation continuation) {
        Object objPersist = persist(Companion.Keys.INSTANCE.getEverShownNotificationsTooltip(), z, continuation);
        return objPersist == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPersist : Unit.INSTANCE;
    }

    public final Object setEverShownQuickSettingsShade(boolean z, Continuation continuation) {
        Object objPersist = persist(Companion.Keys.INSTANCE.getEverShownQuickSettingsShade(), z, continuation);
        return objPersist == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPersist : Unit.INSTANCE;
    }

    public final Object setEverShownQuickSettingsTooltip(boolean z, Continuation continuation) {
        Object objPersist = persist(Companion.Keys.INSTANCE.getEverShownQuickSettingsTooltip(), z, continuation);
        return objPersist == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPersist : Unit.INSTANCE;
    }
}
