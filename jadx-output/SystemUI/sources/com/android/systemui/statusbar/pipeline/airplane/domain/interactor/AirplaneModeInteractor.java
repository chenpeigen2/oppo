package com.android.systemui.statusbar.pipeline.airplane.domain.interactor;

import com.android.systemui.statusbar.pipeline.airplane.data.repository.AirplaneModeRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AirplaneModeInteractor {
    private final AirplaneModeRepository airplaneModeRepository;
    private final StateFlow isAirplaneMode;
    private final Flow isForceHidden;
    private final MobileConnectionsRepository mobileConnectionsRepository;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class SetResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SetResult[] $VALUES;
        public static final SetResult BLOCKED_BY_ECM;
        public static final SetResult SUCCESS;

        static {
            SetResult setResult = new SetResult("SUCCESS", 0);
            SUCCESS = setResult;
            SetResult setResult2 = new SetResult("BLOCKED_BY_ECM", 1);
            BLOCKED_BY_ECM = setResult2;
            SetResult[] setResultArr = {setResult, setResult2};
            $VALUES = setResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(setResultArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SetResult valueOf(String str) {
            return (SetResult) Enum.valueOf(SetResult.class, str);
        }

        public static SetResult[] values() {
            return (SetResult[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor$setIsAirplaneMode$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AirplaneModeInteractor.this.setIsAirplaneMode(false, this);
        }
    }

    public AirplaneModeInteractor(AirplaneModeRepository airplaneModeRepository, ConnectivityRepository connectivityRepository, MobileConnectionsRepository mobileConnectionsRepository) {
        this.airplaneModeRepository = airplaneModeRepository;
        this.mobileConnectionsRepository = mobileConnectionsRepository;
        this.isAirplaneMode = airplaneModeRepository.isAirplaneMode();
        StateFlow forceHiddenSlots = connectivityRepository.getForceHiddenSlots();
        AirplaneModeInteractor$special$$inlined$map$1 airplaneModeInteractor$special$$inlined$map$1 = new AirplaneModeInteractor$special$$inlined$map$1();
        airplaneModeInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = forceHiddenSlots;
        VarHandle.storeStoreFence();
        this.isForceHidden = airplaneModeInteractor$special$$inlined$map$1;
    }

    public final StateFlow isAirplaneMode() {
        return this.isAirplaneMode;
    }

    public final Flow isForceHidden() {
        return this.isForceHidden;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        if (r5.setIsAirplaneMode(r6, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setIsAirplaneMode(boolean r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor$setIsAirplaneMode$1 r0 = (com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor$setIsAirplaneMode$1 r0 = new com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor$setIsAirplaneMode$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L61
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L33:
            boolean r6 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository r7 = r5.mobileConnectionsRepository
            r0.Z$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.isInEcmMode(r0)
            if (r7 != r1) goto L49
            goto L60
        L49:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L54
            com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor$SetResult r5 = com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor.SetResult.BLOCKED_BY_ECM
            return r5
        L54:
            com.android.systemui.statusbar.pipeline.airplane.data.repository.AirplaneModeRepository r5 = r5.airplaneModeRepository
            r0.Z$0 = r6
            r0.label = r3
            java.lang.Object r5 = r5.setIsAirplaneMode(r6, r0)
            if (r5 != r1) goto L61
        L60:
            return r1
        L61:
            com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor$SetResult r5 = com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor.SetResult.SUCCESS
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor.setIsAirplaneMode(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
