package com.android.systemui.qs.footer.ui.viewmodel;

import android.content.Context;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1 implements Flow {
    public /* synthetic */ Object $onUserSwitcherClicked$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $themedContext$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ Function1 $onUserSwitcherClicked$inlined;
        public /* synthetic */ Context $themedContext$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1$2$1 r0 = (com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1$2$1 r0 = new com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1$2$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 != r4) goto L32
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$1
                com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1$2$1 r6 = (com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L89
            L32:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                return r3
            L38:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                r2 = r7
                com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel r2 = (com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel) r2
                com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel$Disabled r5 = com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel.Disabled.INSTANCE
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
                if (r5 == 0) goto L49
                goto L65
            L49:
                boolean r5 = r2 instanceof com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel.Enabled
                if (r5 == 0) goto L8c
                com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel$Enabled r2 = (com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel.Enabled) r2
                android.graphics.drawable.Drawable r5 = r2.getCurrentUserImage()
                if (r5 != 0) goto L5d
                java.lang.String r6 = "FooterActionsViewModel"
                java.lang.String r2 = "Skipped the addition of user switcher button because currentUserImage is missing"
                android.util.Log.e(r6, r2)
                goto L65
            L5d:
                android.content.Context r3 = r6.$themedContext$inlined
                kotlin.jvm.functions.Function1 r6 = r6.$onUserSwitcherClicked$inlined
                com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel r3 = com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt.userSwitcherButtonViewModel(r3, r2, r6)
            L65:
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$0 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$2 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$3 = r6
                r6 = 0
                r0.I$0 = r6
                r0.label = r4
                java.lang.Object r6 = r8.emit(r3, r0)
                if (r6 != r1) goto L89
                return r1
            L89:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L8c:
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                Context context = (Context) this.$themedContext$inlined;
                Function1 function1 = (Function1) this.$onUserSwitcherClicked$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.$themedContext$inlined = context;
                anonymousClass2.$onUserSwitcherClicked$inlined = function1;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                FalsingManager falsingManager = (FalsingManager) this.$themedContext$inlined;
                FooterActionsInteractor footerActionsInteractor = (FooterActionsInteractor) this.$onUserSwitcherClicked$inlined;
                FooterActionsViewModelKt$createFooterActionsViewModel$$inlined$map$1$2 footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$1$2 = new FooterActionsViewModelKt$createFooterActionsViewModel$$inlined$map$1$2();
                footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$1$2.$falsingManager$inlined = falsingManager;
                footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$1$2.$footerActionsInteractor$inlined = footerActionsInteractor;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
