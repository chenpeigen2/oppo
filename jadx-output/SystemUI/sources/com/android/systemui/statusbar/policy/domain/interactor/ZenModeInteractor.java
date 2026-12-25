package com.android.systemui.statusbar.policy.domain.interactor;

import android.content.Context;
import android.service.notification.ZenPolicy;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.settingslib.notification.data.repository.ZenModeRepository;
import com.android.settingslib.notification.modes.ZenIconLoader;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.systemui.shared.notifications.data.repository.NotificationSettingsRepository;
import com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepository;
import com.android.systemui.statusbar.policy.data.repository.UserSetupRepository;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ZenModeInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ZenModeInteractor";
    private final Flow activeModes;
    private final Flow areNotificationsHiddenInShade;
    private final CoroutineScope backgroundScope;
    private final CoroutineDispatcher bgDispatcher;
    private final Context context;
    private final StateFlow dndMode;
    private final StateFlow hasNextAlarm;
    private final ZenIconLoader iconLoader;
    private final Flow isZenAvailable;
    private final Flow isZenModeEnabled;
    private final Flow mainActiveMode;
    private final StateFlow modes;
    private final Lazy modesHidingNotifications$delegate;
    private final NotificationSettingsRepository notificationSettingsRepository;
    private final Map<Integer, Function1> zenModeByStreamPredicates;
    private final ZenModeRepository zenModeRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$getModeIcon$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZenModeInteractor.this.getModeIcon(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$isZenAvailable$1, reason: invalid class name and case insensitive filesystem */
    final class C16691 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            C16691 c16691 = new C16691(3, (Continuation) obj3);
            c16691.Z$0 = zBooleanValue;
            c16691.Z$1 = zBooleanValue2;
            return c16691.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* renamed from: $r8$lambda$vGldBTX-71YJ7DPxo3V6eZOHVls, reason: not valid java name */
    public static Flow m6860$r8$lambda$vGldBTX71YJ7DPxo3V6eZOHVls(ZenModeInteractor zenModeInteractor) {
        StateFlow stateFlow = zenModeInteractor.modes;
        ZenModeInteractor$special$$inlined$map$3 zenModeInteractor$special$$inlined$map$3 = new ZenModeInteractor$special$$inlined$map$3(3);
        zenModeInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = stateFlow;
        zenModeInteractor$special$$inlined$map$3.this$0 = zenModeInteractor;
        VarHandle.storeStoreFence();
        ZenModeInteractor$special$$inlined$map$3 zenModeInteractor$special$$inlined$map$32 = new ZenModeInteractor$special$$inlined$map$3(4);
        zenModeInteractor$special$$inlined$map$32.$this_unsafeTransform$inlined = zenModeInteractor$special$$inlined$map$3;
        zenModeInteractor$special$$inlined$map$32.this$0 = zenModeInteractor;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(FlowKt.flowOn(zenModeInteractor$special$$inlined$map$32, zenModeInteractor.bgDispatcher));
    }

    public ZenModeInteractor(Context context, ZenModeRepository zenModeRepository, NotificationSettingsRepository notificationSettingsRepository, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, ZenIconLoader zenIconLoader, DeviceProvisioningRepository deviceProvisioningRepository, UserSetupRepository userSetupRepository) {
        this.context = context;
        this.zenModeRepository = zenModeRepository;
        this.notificationSettingsRepository = notificationSettingsRepository;
        this.bgDispatcher = coroutineDispatcher;
        this.backgroundScope = coroutineScope;
        this.iconLoader = zenIconLoader;
        int i = 0;
        ZenModeInteractor$$ExternalSyntheticLambda0 zenModeInteractor$$ExternalSyntheticLambda0 = new ZenModeInteractor$$ExternalSyntheticLambda0(0);
        zenModeInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Pair pair = TuplesKt.to(3, zenModeInteractor$$ExternalSyntheticLambda0);
        ZenModeInteractor$$ExternalSyntheticLambda0 zenModeInteractor$$ExternalSyntheticLambda02 = new ZenModeInteractor$$ExternalSyntheticLambda0(1);
        zenModeInteractor$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        Pair pair2 = TuplesKt.to(4, zenModeInteractor$$ExternalSyntheticLambda02);
        ZenModeInteractor$$ExternalSyntheticLambda0 zenModeInteractor$$ExternalSyntheticLambda03 = new ZenModeInteractor$$ExternalSyntheticLambda0(2);
        zenModeInteractor$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        Pair pair3 = TuplesKt.to(1, zenModeInteractor$$ExternalSyntheticLambda03);
        ZenModeInteractor$$ExternalSyntheticLambda0 zenModeInteractor$$ExternalSyntheticLambda04 = new ZenModeInteractor$$ExternalSyntheticLambda0(3);
        zenModeInteractor$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.zenModeByStreamPredicates = MapsKt__MapsKt.mapOf(pair, pair2, pair3, TuplesKt.to(11, zenModeInteractor$$ExternalSyntheticLambda04));
        this.hasNextAlarm = zenModeRepository.getHasNextAlarm();
        this.isZenAvailable = FlowKt.combine(deviceProvisioningRepository.isDeviceProvisioned(), userSetupRepository.isUserSetUp(), new C16691(3, null));
        StateFlow globalZenMode = zenModeRepository.getGlobalZenMode();
        ZenModeInteractor$special$$inlined$map$1 zenModeInteractor$special$$inlined$map$1 = new ZenModeInteractor$special$$inlined$map$1(i);
        zenModeInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = globalZenMode;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(zenModeInteractor$special$$inlined$map$1);
        this.isZenModeEnabled = flowDistinctUntilChanged;
        this.areNotificationsHiddenInShade = FlowKt.distinctUntilChanged(FlowKt.combine(flowDistinctUntilChanged, zenModeRepository.getConsolidatedNotificationPolicy(), new ZenModeInteractor$areNotificationsHiddenInShade$1(3, null)));
        StateFlow stateFlowMo5373getModes = zenModeRepository.mo5373getModes();
        this.modes = stateFlowMo5373getModes;
        StateFlow stateFlowMo5373getModes2 = zenModeRepository.mo5373getModes();
        ZenModeInteractor$special$$inlined$map$1 zenModeInteractor$special$$inlined$map$12 = new ZenModeInteractor$special$$inlined$map$1(1);
        zenModeInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowMo5373getModes2;
        VarHandle.storeStoreFence();
        this.dndMode = FlowKt.stateIn(zenModeInteractor$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.getEagerly(), null);
        ZenModeInteractor$special$$inlined$map$3 zenModeInteractor$special$$inlined$map$3 = new ZenModeInteractor$special$$inlined$map$3(i);
        zenModeInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = stateFlowMo5373getModes;
        zenModeInteractor$special$$inlined$map$3.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(FlowKt.flowOn(zenModeInteractor$special$$inlined$map$3, coroutineDispatcher));
        this.activeModes = flowDistinctUntilChanged2;
        ZenModeInteractor$special$$inlined$map$1 zenModeInteractor$special$$inlined$map$13 = new ZenModeInteractor$special$$inlined$map$1(2);
        zenModeInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = flowDistinctUntilChanged2;
        VarHandle.storeStoreFence();
        this.mainActiveMode = FlowKt.distinctUntilChanged(zenModeInteractor$special$$inlined$map$13);
        ZenModeInteractor$$ExternalSyntheticLambda4 zenModeInteractor$$ExternalSyntheticLambda4 = new ZenModeInteractor$$ExternalSyntheticLambda4();
        zenModeInteractor$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.modesHidingNotifications$delegate = LazyKt__LazyJVMKt.lazy(zenModeInteractor$$ExternalSyntheticLambda4);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c4 A[LOOP:0: B:28:0x00be->B:30:0x00c4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$buildActiveZenModes(com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor r7, java.util.List r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7.getClass()
            boolean r0 = r9 instanceof com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$buildActiveZenModes$1
            if (r0 == 0) goto L16
            r0 = r9
            com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$buildActiveZenModes$1 r0 = (com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$buildActiveZenModes$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$buildActiveZenModes$1 r0 = new com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$buildActiveZenModes$1
            r0.<init>(r7, r9)
        L1b:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 != r4) goto L41
            java.lang.Object r7 = r0.L$4
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r0.L$3
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r1 = r0.L$2
            com.android.settingslib.notification.modes.ZenMode r1 = (com.android.settingslib.notification.modes.ZenMode) r1
            java.lang.Object r1 = r0.L$1
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r0 = r0.L$0
            java.util.List r0 = (java.util.List) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto La5
        L41:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L47:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r8
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r9 = r9.iterator()
        L56:
            boolean r5 = r9.hasNext()
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r9.next()
            r6 = r5
            com.android.settingslib.notification.modes.ZenMode r6 = (com.android.settingslib.notification.modes.ZenMode) r6
            boolean r6 = r6.isActive()
            if (r6 == 0) goto L56
            r2.add(r5)
            goto L56
        L6d:
            java.util.Comparator r9 = com.android.settingslib.notification.modes.ZenMode.PRIORITIZING_COMPARATOR
            java.util.List r9 = kotlin.collections.CollectionsKt___CollectionsKt.sortedWith(r2, r9)
            java.lang.Object r2 = kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull(r9)
            com.android.settingslib.notification.modes.ZenMode r2 = (com.android.settingslib.notification.modes.ZenMode) r2
            if (r2 == 0) goto Lad
            java.lang.String r3 = r2.getId()
            java.lang.String r5 = r2.getName()
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r8
            r0.L$1 = r9
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$2 = r8
            r0.L$3 = r5
            r0.L$4 = r3
            r8 = 0
            r0.I$0 = r8
            r0.label = r4
            java.lang.Object r7 = r7.getModeIcon(r2, r0)
            if (r7 != r1) goto La1
            return r1
        La1:
            r1 = r9
            r8 = r5
            r9 = r7
            r7 = r3
        La5:
            com.android.systemui.common.shared.model.Icon$Loaded r9 = (com.android.systemui.common.shared.model.Icon.Loaded) r9
            com.android.systemui.statusbar.policy.domain.model.ZenModeInfo r3 = new com.android.systemui.statusbar.policy.domain.model.ZenModeInfo
            r3.<init>(r7, r8, r9)
            r9 = r1
        Lad:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r7 = new java.util.ArrayList
            r8 = 10
            int r8 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r9, r8)
            r7.<init>(r8)
            java.util.Iterator r8 = r9.iterator()
        Lbe:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Ld2
            java.lang.Object r9 = r8.next()
            com.android.settingslib.notification.modes.ZenMode r9 = (com.android.settingslib.notification.modes.ZenMode) r9
            java.lang.String r9 = r9.getName()
            r7.add(r9)
            goto Lbe
        Ld2:
            com.android.systemui.statusbar.policy.domain.model.ActiveZenModes r8 = new com.android.systemui.statusbar.policy.domain.model.ActiveZenModes
            r8.<init>(r7, r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor.access$buildActiveZenModes(com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    private final int getZenDuration() {
        return ((Number) this.notificationSettingsRepository.getZenDuration().getValue()).intValue();
    }

    public static ZenPolicy policyOrNull(ZenMode zenMode) {
        try {
            return zenMode.getPolicy();
        } catch (NullPointerException unused) {
            ConstraintSet$$ExternalSyntheticOutline0.m("Mode ", zenMode.getId(), " has no ZenPolicy, skipping policy checks", TAG);
            return null;
        }
    }

    public final void activateMode(ZenMode zenMode) {
        Duration durationOfMinutes = null;
        if (!zenMode.isManualDnd()) {
            this.zenModeRepository.activateMode(zenMode, null);
            return;
        }
        int zenDuration = getZenDuration();
        if (zenDuration == -1) {
            Log.e(TAG, "Interactor cannot handle showing the zen duration prompt. Please use EnableZenModeDialog when this setting is active.");
        } else if (zenDuration != 0) {
            durationOfMinutes = Duration.ofMinutes(getZenDuration());
        }
        this.zenModeRepository.activateMode(zenMode, durationOfMinutes);
    }

    /* renamed from: activeModesBlockingStream-tLTdkI8, reason: not valid java name */
    public final Flow m6861activeModesBlockingStreamtLTdkI8(int i) {
        Function1 function1 = this.zenModeByStreamPredicates.get(Integer.valueOf(i));
        if (function1 == null) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) Bundler$$ExternalSyntheticOutline0.m(AudioStream.m5396toStringimpl(i), " is unsupported. Use canBeBlockedByZenMode to check if the stream can be affected by the Zen Mode."));
            return null;
        }
        StateFlow stateFlow = this.modes;
        ZenModeInteractor$special$$inlined$map$3 zenModeInteractor$special$$inlined$map$3 = new ZenModeInteractor$special$$inlined$map$3(1);
        zenModeInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = stateFlow;
        zenModeInteractor$special$$inlined$map$3.this$0 = function1;
        VarHandle.storeStoreFence();
        ZenModeInteractor$special$$inlined$map$3 zenModeInteractor$special$$inlined$map$32 = new ZenModeInteractor$special$$inlined$map$3(2);
        zenModeInteractor$special$$inlined$map$32.$this_unsafeTransform$inlined = zenModeInteractor$special$$inlined$map$3;
        zenModeInteractor$special$$inlined$map$32.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(FlowKt.flowOn(zenModeInteractor$special$$inlined$map$32, this.bgDispatcher));
    }

    /* renamed from: canBeBlockedByZenMode-tLTdkI8, reason: not valid java name */
    public final boolean m6862canBeBlockedByZenModetLTdkI8(int i) {
        return this.zenModeByStreamPredicates.containsKey(Integer.valueOf(i));
    }

    public final void deactivateAllModes() {
        List<ZenMode> modes = this.zenModeRepository.getModes();
        ArrayList arrayList = new ArrayList();
        for (Object obj : modes) {
            if (((ZenMode) obj).isActive()) {
                arrayList.add(obj);
            }
        }
        Iterator it = CollectionsKt___CollectionsKt.sortedWith(arrayList, ZenMode.PRIORITIZING_COMPARATOR.reversed()).iterator();
        while (it.hasNext()) {
            deactivateMode((ZenMode) it.next());
        }
    }

    public final void deactivateMode(ZenMode zenMode) {
        this.zenModeRepository.deactivateMode(zenMode);
    }

    public final Flow getActiveModes() {
        return this.activeModes;
    }

    public final Flow getAreNotificationsHiddenInShade() {
        return this.areNotificationsHiddenInShade;
    }

    public final ZenMode getDndMode() {
        boolean z = false;
        Object obj = null;
        for (Object obj2 : this.zenModeRepository.getModes()) {
            if (((ZenMode) obj2).isManualDnd()) {
                if (z) {
                    Path$$ExternalSyntheticBUOutline0.m("Collection contains more than one matching element.");
                    return null;
                }
                z = true;
                obj = obj2;
            }
        }
        if (z) {
            return (ZenMode) obj;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Collection contains no element matching the predicate.");
        return null;
    }

    public final StateFlow getHasNextAlarm() {
        return this.hasNextAlarm;
    }

    public final Flow getMainActiveMode() {
        return this.mainActiveMode;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getModeIcon(com.android.settingslib.notification.modes.ZenMode r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$getModeIcon$1 r0 = (com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$getModeIcon$1 r0 = new com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$getModeIcon$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.L$0
            r7 = r6
            com.android.settingslib.notification.modes.ZenMode r7 = (com.android.settingslib.notification.modes.ZenMode) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7d
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.settingslib.notification.modes.ZenIconLoader r8 = r6.iconLoader
            android.content.Context r6 = r6.context
            r8.getClass()
            com.android.settingslib.notification.modes.ZenIcon$Key r2 = r7.getIconKey()
            com.google.common.util.concurrent.ListenableFuture r4 = r8.loadIcon(r6, r2, r3)
            com.google.common.util.concurrent.FluentFuture r4 = com.google.common.util.concurrent.FluentFuture.from(r4)
            com.android.settingslib.notification.modes.ZenIconLoader$$ExternalSyntheticLambda0 r5 = new com.android.settingslib.notification.modes.ZenIconLoader$$ExternalSyntheticLambda0
            r5.<init>()
            r5.f$0 = r8
            r5.f$1 = r2
            r5.f$2 = r6
            r5.f$3 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            com.google.common.util.concurrent.ListeningExecutorService r6 = r8.mBackgroundExecutor
            int r8 = com.google.common.util.concurrent.AbstractTransformFuture.$r8$clinit
            r6.getClass()
            com.google.common.util.concurrent.AbstractTransformFuture$AsyncTransformFuture r8 = new com.google.common.util.concurrent.AbstractTransformFuture$AsyncTransformFuture
            r8.<init>()
            r8.inputFuture = r4
            r8.function = r5
            java.util.concurrent.Executor r6 = com.google.common.util.concurrent.MoreExecutors.rejectionPropagatingExecutor(r6, r8)
            r4.addListener(r6, r8)
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r8 = androidx.concurrent.futures.ListenableFutureKt.await(r8, r0)
            if (r8 != r1) goto L7d
            return r1
        L7d:
            com.android.settingslib.notification.modes.ZenIcon r8 = (com.android.settingslib.notification.modes.ZenIcon) r8
            android.graphics.drawable.Drawable r6 = r8.drawable
            android.graphics.drawable.Drawable$ConstantState r0 = r6.getConstantState()
            if (r0 == 0) goto L93
            android.graphics.drawable.Drawable r0 = r0.newDrawable()
            if (r0 == 0) goto L93
            android.graphics.drawable.Drawable r0 = r0.mutate()
            if (r0 != 0) goto L97
        L93:
            android.graphics.drawable.Drawable r0 = r6.mutate()
        L97:
            com.android.systemui.common.shared.model.ContentDescription$Loaded r6 = new com.android.systemui.common.shared.model.ContentDescription$Loaded
            java.lang.String r7 = r7.getName()
            r6.<init>(r7)
            com.android.settingslib.notification.modes.ZenIcon$Key r7 = r8.key
            java.lang.String r8 = r7.resPackage
            int r7 = r7.resId
            com.android.systemui.common.shared.model.Icon$Loaded r1 = new com.android.systemui.common.shared.model.Icon$Loaded
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
            r1.<init>(r0, r6, r7, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor.getModeIcon(com.android.settingslib.notification.modes.ZenMode, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final StateFlow getModes() {
        return this.modes;
    }

    public final Flow getModesHidingNotifications() {
        return (Flow) this.modesHidingNotifications$delegate.getValue();
    }

    public final Flow isZenAvailable() {
        return this.isZenAvailable;
    }

    public final Flow isZenModeEnabled() {
        return this.isZenModeEnabled;
    }

    public final void setHasNextAlarm(boolean z) {
        this.zenModeRepository.getHasNextAlarm().setValue(Boolean.valueOf(z));
    }

    public final boolean shouldAskForZenDuration(ZenMode zenMode) {
        return zenMode.isManualDnd() && getZenDuration() == -1;
    }

    /* renamed from: getDndMode, reason: collision with other method in class */
    public final StateFlow m6863getDndMode() {
        return this.dndMode;
    }
}
