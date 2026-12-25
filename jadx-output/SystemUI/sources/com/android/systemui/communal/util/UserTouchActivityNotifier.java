package com.android.systemui.communal.util;

import android.view.MotionEvent;
import com.android.systemui.power.data.repository.PowerRepositoryImpl;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UserTouchActivityNotifier {
    private Long lastNotification;
    private final PowerInteractor powerInteractor;
    public final int rateLimitMs;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.util.UserTouchActivityNotifier$notifyActivity$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserTouchActivityNotifier.this.new AnonymousClass2(continuation);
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
            ((PowerRepositoryImpl) UserTouchActivityNotifier.this.powerInteractor.repository).userTouch();
            return Unit.INSTANCE;
        }
    }

    public UserTouchActivityNotifier(CoroutineScope coroutineScope, PowerInteractor powerInteractor, int i) {
        this.scope = coroutineScope;
        this.powerInteractor = powerInteractor;
        this.rateLimitMs = i;
    }

    public final void notifyActivity(MotionEvent motionEvent) {
        Long l;
        int action = motionEvent.getAction();
        if (action != 0 && action != 1 && action != 3 && (l = this.lastNotification) != null) {
            if (motionEvent.getEventTime() - l.longValue() < this.rateLimitMs) {
                return;
            }
        }
        this.lastNotification = Long.valueOf(motionEvent.getEventTime());
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass2(null), 3);
    }
}
