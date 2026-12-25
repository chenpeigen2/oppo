package com.android.systemui.statusbar.notification.footer.ui.viewbinder;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.footer.ui.view.FooterView;
import com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder;
import com.android.systemui.statusbar.notification.footer.ui.viewmodel.FooterViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class FooterViewBinder$bindSettingsButton$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ FooterView $footer;
    final /* synthetic */ NotificationActivityStarter $notificationActivityStarter;
    final /* synthetic */ FooterViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder$bindSettingsButton$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ FooterView $footer;
        final /* synthetic */ FooterViewModel $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FooterView footerView, FooterViewModel footerViewModel, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = footerViewModel;
            this.$footer = footerView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$footer, this.$viewModel, continuation);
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
                Flow settingsButtonVisible = this.$viewModel.getSettingsButtonVisible();
                FooterView footerView = this.$footer;
                FooterViewBinder.AnonymousClass2.AnonymousClass5.AnonymousClass1 anonymousClass1 = new FooterViewBinder.AnonymousClass2.AnonymousClass5.AnonymousClass1(5);
                anonymousClass1.$footer = footerView;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (settingsButtonVisible.collect(anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FooterViewBinder$bindSettingsButton$2(NotificationActivityStarter notificationActivityStarter, FooterView footerView, FooterViewModel footerViewModel, Continuation continuation) {
        super(2, continuation);
        this.$footer = footerView;
        this.$notificationActivityStarter = notificationActivityStarter;
        this.$viewModel = footerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FooterViewBinder$bindSettingsButton$2 footerViewBinder$bindSettingsButton$2 = new FooterViewBinder$bindSettingsButton$2(this.$notificationActivityStarter, this.$footer, this.$viewModel, continuation);
        footerViewBinder$bindSettingsButton$2.L$0 = obj;
        return footerViewBinder$bindSettingsButton$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FooterViewBinder$bindSettingsButton$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        NotificationActivityStarter.SettingsIntent settingsIntentForNotificationSettings = NotificationActivityStarter.SettingsIntent.Companion.forNotificationSettings(Boxing.boxInt(30));
        NotificationActivityStarter notificationActivityStarter = this.$notificationActivityStarter;
        FooterViewBinder$bindHistoryButton$2$$ExternalSyntheticLambda0 footerViewBinder$bindHistoryButton$2$$ExternalSyntheticLambda0 = new FooterViewBinder$bindHistoryButton$2$$ExternalSyntheticLambda0(1);
        footerViewBinder$bindHistoryButton$2$$ExternalSyntheticLambda0.f$0 = notificationActivityStarter;
        footerViewBinder$bindHistoryButton$2$$ExternalSyntheticLambda0.f$1 = settingsIntentForNotificationSettings;
        VarHandle.storeStoreFence();
        this.$footer.setSettingsButtonClickListener(new FooterViewBinder$sam$android_view_View_OnClickListener$0(footerViewBinder$bindHistoryButton$2$$ExternalSyntheticLambda0));
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$footer, this.$viewModel, null), 7);
    }
}
