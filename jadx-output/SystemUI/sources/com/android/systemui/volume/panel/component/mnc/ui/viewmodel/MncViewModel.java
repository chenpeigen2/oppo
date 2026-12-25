package com.android.systemui.volume.panel.component.mnc.ui.viewmodel;

import android.content.Context;
import com.android.systemui.statusbar.quickactions.av.domain.interactor.DesktopEffectInteractor;
import com.android.systemui.user.data.repository.UserRepository;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MncViewModel {
    private final StateFlow buttonViewModel;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final DesktopEffectInteractor desktopEffectInteractor;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.mnc.ui.viewmodel.MncViewModel$setIsMncEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $enabled;
        int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MncViewModel.this.new AnonymousClass1(this.$enabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r1.setStudioMic(r3, r4, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1d
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4e
            L12:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L19:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L33
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.volume.panel.component.mnc.ui.viewmodel.MncViewModel r6 = com.android.systemui.volume.panel.component.mnc.ui.viewmodel.MncViewModel.this
                com.android.systemui.user.data.repository.UserRepository r6 = com.android.systemui.volume.panel.component.mnc.ui.viewmodel.MncViewModel.access$getUserRepository$p(r6)
                kotlinx.coroutines.flow.Flow r6 = r6.selectedUserInfo()
                r5.label = r3
                java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.first(r6, r5)
                if (r6 != r0) goto L33
                goto L4d
            L33:
                android.content.pm.UserInfo r6 = (android.content.pm.UserInfo) r6
                int r6 = r6.id
                com.android.systemui.volume.panel.component.mnc.ui.viewmodel.MncViewModel r1 = com.android.systemui.volume.panel.component.mnc.ui.viewmodel.MncViewModel.this
                com.android.systemui.statusbar.quickactions.av.domain.interactor.DesktopEffectInteractor r1 = com.android.systemui.volume.panel.component.mnc.ui.viewmodel.MncViewModel.access$getDesktopEffectInteractor$p(r1)
                boolean r3 = r5.$enabled
                java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
                r5.I$0 = r6
                r5.label = r2
                java.lang.Object r5 = r1.setStudioMic(r3, r4, r5)
                if (r5 != r0) goto L4e
            L4d:
                return r0
            L4e:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.mnc.ui.viewmodel.MncViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public MncViewModel(Context context, CoroutineScope coroutineScope, UserRepository userRepository, DesktopEffectInteractor desktopEffectInteractor) {
        this.context = context;
        this.coroutineScope = coroutineScope;
        this.userRepository = userRepository;
        this.desktopEffectInteractor = desktopEffectInteractor;
        Flow flowTransformLatest = FlowKt.transformLatest(userRepository.selectedUserInfo(), new MncViewModel$special$$inlined$flatMapLatest$1(null, this));
        MncViewModel$special$$inlined$map$1 mncViewModel$special$$inlined$map$1 = new MncViewModel$special$$inlined$map$1();
        mncViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransformLatest;
        mncViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.buttonViewModel = FlowKt.stateIn(mncViewModel$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.getEagerly(), null);
    }

    public final StateFlow getButtonViewModel() {
        return this.buttonViewModel;
    }

    public final void setIsMncEnabled(boolean z) {
        BuildersKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(z, null), 3);
    }
}
