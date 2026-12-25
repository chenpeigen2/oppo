package com.android.systemui.keyguard.domain.interactor;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.data.repository.KeyguardServiceShowLockscreenRepository;
import com.android.systemui.keyguard.data.repository.ShowLockscreenCallback;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardServiceShowLockscreenInteractor implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ShowLockscreenInteractor";
    private final CoroutineScope backgroundScope;
    private final Lazy keyguardEnabledInteractor;
    private final KeyguardServiceShowLockscreenRepository repository;
    private final SelectedUserInteractor selectedUserInteractor;

    @SuppressLint({"SharedFlowCreation"})
    private final MutableSharedFlow showNowEvents = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
    private final Lazy wmLockscreenVisibilityInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor$onKeyguardServiceDoKeyguardTimeout$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Bundle $options;
        int I$0;
        int label;
        final /* synthetic */ KeyguardServiceShowLockscreenInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Bundle bundle, KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor, Continuation continuation) {
            super(2, continuation);
            this.$options = bundle;
            this.this$0 = keyguardServiceShowLockscreenInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$options, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0076, code lost:
        
            if (r7 == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00be, code lost:
        
            if (r7.emit(r1, r6) != r0) goto L26;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L14
                kotlin.ResultKt.throwOnFailure(r7)
                goto Lc1
            L14:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                return r2
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L79
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                android.os.Bundle r7 = r6.$options
                java.lang.String r1 = "onSwitchCallback"
                if (r7 == 0) goto L2b
                android.os.IBinder r2 = r7.getBinder(r1)
            L2b:
                if (r2 == 0) goto Lb0
                com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor r7 = r6.this$0
                com.android.systemui.user.domain.interactor.SelectedUserInteractor r7 = com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor.access$getSelectedUserInteractor$p(r7)
                int r7 = r7.getSelectedUserId()
                com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor r2 = r6.this$0
                com.android.systemui.keyguard.data.repository.KeyguardServiceShowLockscreenRepository r2 = com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor.access$getRepository$p(r2)
                android.os.Bundle r5 = r6.$options
                android.os.IBinder r1 = r5.getBinder(r1)
                android.os.IRemoteCallback r1 = android.os.IRemoteCallback.Stub.asInterface(r1)
                r2.addShowLockscreenCallback(r7, r1)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "lockNowCallback required for user "
                r1.<init>(r2)
                r1.append(r7)
                java.lang.String r2 = ". system_server will crash if not invoked."
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                java.lang.String r2 = "ShowLockscreenInteractor"
                android.util.Log.d(r2, r1)
                com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor r1 = r6.this$0
                dagger.Lazy r1 = com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor.access$getKeyguardEnabledInteractor$p(r1)
                java.lang.Object r1 = r1.get()
                com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor r1 = (com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor) r1
                r6.I$0 = r7
                r6.label = r4
                java.lang.Object r7 = r1.isKeyguardEnabledAndNotSuppressed(r6)
                if (r7 != r0) goto L79
                goto Lc0
            L79:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor r1 = r6.this$0
                if (r7 != 0) goto L89
                java.lang.String r7 = "Keyguard is disabled or suppressed"
                com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor.access$notifyShowLockscreenCallbacks(r1, r7)
                goto Lb0
            L89:
                dagger.Lazy r7 = com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor.access$getWmLockscreenVisibilityInteractor$p(r1)
                java.lang.Object r7 = r7.get()
                com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor r7 = (com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor) r7
                kotlinx.coroutines.flow.StateFlow r7 = r7.getLockscreenVisibility()
                java.lang.Object r7 = r7.getValue()
                kotlin.Pair r7 = (kotlin.Pair) r7
                java.lang.Object r7 = r7.getFirst()
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto Lb0
                com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor r7 = r6.this$0
                java.lang.String r1 = "lockscreen already visible"
                com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor.access$notifyShowLockscreenCallbacks(r7, r1)
            Lb0:
                com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor r7 = r6.this$0
                kotlinx.coroutines.flow.MutableSharedFlow r7 = r7.getShowNowEvents()
                com.android.systemui.keyguard.domain.interactor.ShowWhileAwakeReason r1 = com.android.systemui.keyguard.domain.interactor.ShowWhileAwakeReason.KEYGUARD_TIMEOUT_WHILE_SCREEN_ON
                r6.label = r3
                java.lang.Object r6 = r7.emit(r1, r6)
                if (r6 != r0) goto Lc1
            Lc0:
                return r0
            Lc1:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor$start$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C14081 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final class C02161 implements FlowCollector {
            public /* synthetic */ KeyguardServiceShowLockscreenInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                if (((Boolean) ((Pair) obj).component1()).booleanValue()) {
                    KeyguardServiceShowLockscreenInteractor.access$notifyShowLockscreenCallbacks(this.this$0, "lockscreen became visible");
                }
                return Unit.INSTANCE;
            }
        }

        public C14081(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardServiceShowLockscreenInteractor.this.new C14081(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14081) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow lockscreenVisibility = ((WindowManagerLockscreenVisibilityInteractor) KeyguardServiceShowLockscreenInteractor.this.wmLockscreenVisibilityInteractor.get()).getLockscreenVisibility();
                KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor = KeyguardServiceShowLockscreenInteractor.this;
                C02161 c02161 = new C02161();
                c02161.this$0 = keyguardServiceShowLockscreenInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (lockscreenVisibility.collect(c02161, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    public KeyguardServiceShowLockscreenInteractor(CoroutineScope coroutineScope, SelectedUserInteractor selectedUserInteractor, KeyguardServiceShowLockscreenRepository keyguardServiceShowLockscreenRepository, Lazy lazy, Lazy lazy2) {
        this.backgroundScope = coroutineScope;
        this.selectedUserInteractor = selectedUserInteractor;
        this.repository = keyguardServiceShowLockscreenRepository;
        this.wmLockscreenVisibilityInteractor = lazy;
        this.keyguardEnabledInteractor = lazy2;
    }

    public static final void access$notifyShowLockscreenCallbacks(KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor, String str) {
        ArrayList arrayList;
        synchronized (keyguardServiceShowLockscreenInteractor.repository.getShowLockscreenCallbacks()) {
            arrayList = new ArrayList(keyguardServiceShowLockscreenInteractor.repository.getShowLockscreenCallbacks());
            keyguardServiceShowLockscreenInteractor.repository.getShowLockscreenCallbacks().clear();
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ShowLockscreenCallback showLockscreenCallback = (ShowLockscreenCallback) obj;
            if (showLockscreenCallback.getUserId() != keyguardServiceShowLockscreenInteractor.selectedUserInteractor.getSelectedUserId()) {
                Log.i(TAG, "Not notifying lockNowCallback due to user mismatch");
                return;
            }
            Log.i(TAG, "Notifying lockNowCallback: ".concat(str));
            try {
                showLockscreenCallback.getRemoteCallback().sendResult((Bundle) null);
            } catch (RemoteException e) {
                Log.e(TAG, "Could not issue lockNowCallback sendResult", e);
            }
        }
    }

    public final CoroutineScope getBackgroundScope() {
        return this.backgroundScope;
    }

    public final MutableSharedFlow getShowNowEvents() {
        return this.showNowEvents;
    }

    public final void onKeyguardServiceDoKeyguardTimeout(Bundle bundle) {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(bundle, this, null), 3);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.backgroundScope, null, null, new C14081(null), 3);
    }
}
