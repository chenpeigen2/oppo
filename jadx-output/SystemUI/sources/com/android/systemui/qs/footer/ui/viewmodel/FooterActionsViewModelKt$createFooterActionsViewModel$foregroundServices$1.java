package com.android.systemui.qs.footer.ui.viewmodel;

import android.view.ContextThemeWrapper;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor;
import com.android.systemui.qs.panels.domain.model.TextFeedbackModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class FooterActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1 extends SuspendLambda implements Function5 {
    final /* synthetic */ ActivityStarter $activityStarter;
    final /* synthetic */ FalsingManager $falsingManager;
    final /* synthetic */ FooterActionsInteractor $footerActionsInteractor;
    final /* synthetic */ ContextThemeWrapper $qsThemedContext;
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        final /* synthetic */ ActivityStarter $activityStarter;
        final /* synthetic */ FalsingManager $falsingManager;
        final /* synthetic */ FooterActionsInteractor $footerActionsInteractor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FalsingManager falsingManager, ActivityStarter activityStarter, FooterActionsInteractor footerActionsInteractor) {
            super(1, Intrinsics.Kotlin.class, "onForegroundServiceButtonClicked", "createFooterActionsViewModel$onForegroundServiceButtonClicked(Lcom/android/systemui/plugins/FalsingManager;Lcom/android/systemui/plugins/ActivityStarter;Lcom/android/systemui/qs/footer/domain/interactor/FooterActionsInteractor;Lcom/android/systemui/animation/Expandable;)V", 0);
            this.$falsingManager = falsingManager;
            this.$activityStarter = activityStarter;
            this.$footerActionsInteractor = footerActionsInteractor;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Expandable expandable = (Expandable) obj;
            FalsingManager falsingManager = this.$falsingManager;
            ActivityStarter activityStarter = this.$activityStarter;
            FooterActionsInteractor footerActionsInteractor = this.$footerActionsInteractor;
            if (!falsingManager.isFalseTap(1)) {
                FooterActionsViewModelKt$createFooterActionsViewModel$onForegroundServiceButtonClicked$1 footerActionsViewModelKt$createFooterActionsViewModel$onForegroundServiceButtonClicked$1 = new FooterActionsViewModelKt$createFooterActionsViewModel$onForegroundServiceButtonClicked$1();
                footerActionsViewModelKt$createFooterActionsViewModel$onForegroundServiceButtonClicked$1.$footerActionsInteractor = footerActionsInteractor;
                footerActionsViewModelKt$createFooterActionsViewModel$onForegroundServiceButtonClicked$1.$expandable = expandable;
                VarHandle.storeStoreFence();
                activityStarter.dismissKeyguardThenExecute(footerActionsViewModelKt$createFooterActionsViewModel$onForegroundServiceButtonClicked$1, null, true);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FooterActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1(ContextThemeWrapper contextThemeWrapper, FalsingManager falsingManager, ActivityStarter activityStarter, FooterActionsInteractor footerActionsInteractor, Continuation continuation) {
        super(5, continuation);
        this.$qsThemedContext = contextThemeWrapper;
        this.$falsingManager = falsingManager;
        this.$activityStarter = activityStarter;
        this.$footerActionsInteractor = footerActionsInteractor;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        FooterActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1 footerActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1 = new FooterActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1(this.$qsThemedContext, this.$falsingManager, this.$activityStarter, this.$footerActionsInteractor, (Continuation) obj5);
        footerActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1.I$0 = iIntValue;
        footerActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1.Z$0 = zBooleanValue;
        footerActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1.L$0 = (FooterActionsSecurityButtonViewModel) obj3;
        footerActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1.L$1 = (TextFeedbackModel) obj4;
        return footerActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        boolean z = this.Z$0;
        FooterActionsSecurityButtonViewModel footerActionsSecurityButtonViewModel = (FooterActionsSecurityButtonViewModel) this.L$0;
        TextFeedbackModel textFeedbackModel = (TextFeedbackModel) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (i <= 0) {
            return null;
        }
        return FooterActionsViewModelKt.foregroundServicesButtonViewModel(this.$qsThemedContext, i, footerActionsSecurityButtonViewModel, textFeedbackModel, z, new AnonymousClass1(this.$falsingManager, this.$activityStarter, this.$footerActionsInteractor));
    }
}
