package com.android.systemui.keyguard.domain.interactor;

import android.view.KeyEvent;
import com.android.settingslib.volume.data.repository.AudioRepository;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.telephony.domain.interactor.TelephonyInteractor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardMediaKeyInteractor extends ExclusiveActivatable {
    private final AudioRepository audioRepository;
    private final TelephonyInteractor telephonyInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor$onActivated$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyguardMediaKeyInteractor.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor$onActivated$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            ((Boolean) obj).booleanValue();
            return Unit.INSTANCE;
        }
    }

    public KeyguardMediaKeyInteractor(TelephonyInteractor telephonyInteractor, AudioRepository audioRepository) {
        this.telephonyInteractor = telephonyInteractor;
        this.audioRepository = audioRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor$onActivated$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor$onActivated$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L44
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.telephony.domain.interactor.TelephonyInteractor r5 = r5.telephonyInteractor
            kotlinx.coroutines.flow.StateFlow r5 = r5.isInCall()
            r0.label = r4
            com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor$onActivated$2 r6 = com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor.AnonymousClass2.INSTANCE
            java.lang.Object r5 = r5.collect(r6, r0)
            if (r5 != r1) goto L44
            return r1
        L44:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean processMediaKeyEvent(KeyEvent keyEvent) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
        return false;
    }
}
