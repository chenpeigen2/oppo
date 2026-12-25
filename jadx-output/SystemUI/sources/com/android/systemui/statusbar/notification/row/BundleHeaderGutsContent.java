package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.notifications.ui.composable.row.BundleHeaderGutsKt;
import com.android.systemui.statusbar.notification.collection.BundleEntryAdapter;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BundleHeaderGutsContent implements NotificationGuts.GutsContent {
    private ComposeView composeView;
    private NotificationGuts gutsParent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent$bindNotification$3, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        final /* synthetic */ BundleHeaderGutsViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BundleHeaderGutsContent this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent$bindNotification$3$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ BundleHeaderGutsViewModel $viewModel;
            int label;
            final /* synthetic */ BundleHeaderGutsContent this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BundleHeaderGutsViewModel bundleHeaderGutsViewModel, BundleHeaderGutsContent bundleHeaderGutsContent, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = bundleHeaderGutsViewModel;
                this.this$0 = bundleHeaderGutsContent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$viewModel, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.$viewModel.setSwitchState(true);
                ComposeView composeView = this.this$0.composeView;
                BundleHeaderGutsViewModel bundleHeaderGutsViewModel = this.$viewModel;
                BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0 bundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0 = new BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0(0);
                bundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0.f$0 = bundleHeaderGutsViewModel;
                VarHandle.storeStoreFence();
                composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1281666594, true, bundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(BundleHeaderGutsViewModel bundleHeaderGutsViewModel, BundleHeaderGutsContent bundleHeaderGutsContent, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = bundleHeaderGutsViewModel;
            this.this$0 = bundleHeaderGutsContent;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$viewModel, this.this$0, (Continuation) obj3);
            anonymousClass3.L$0 = (LifecycleOwner) obj;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.this$0, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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

    public static Unit $r8$lambda$51tacRIhr_1O6YTpEjwVle2aKKs(BundleHeaderGutsContent bundleHeaderGutsContent) {
        NotificationGuts notificationGuts = bundleHeaderGutsContent.gutsParent;
        if (notificationGuts != null) {
            notificationGuts.closeControls(bundleHeaderGutsContent.composeView, true);
        }
        return Unit.INSTANCE;
    }

    public BundleHeaderGutsContent(Context context) {
        this.composeView = BundleHeaderGutsKt.createBundleHeaderGutsComposeView(context);
    }

    public final void bindNotification(ExpandableNotificationRow expandableNotificationRow, Function0 function0, Function0 function02, Function2 function2) {
        BundleRepository bundleRepository = ((BundleEntryAdapter) expandableNotificationRow.getEntryAdapter()).getEntry().getBundleRepository();
        int titleText = bundleRepository.getTitleText();
        int bundleIcon = bundleRepository.getBundleIcon();
        Integer summaryTextRes = bundleRepository.getSummaryTextRes();
        String summaryText = bundleRepository.getSummaryText();
        BundleHeaderGutsContent$$ExternalSyntheticLambda0 bundleHeaderGutsContent$$ExternalSyntheticLambda0 = new BundleHeaderGutsContent$$ExternalSyntheticLambda0();
        bundleHeaderGutsContent$$ExternalSyntheticLambda0.f$0 = function2;
        bundleHeaderGutsContent$$ExternalSyntheticLambda0.f$1 = bundleRepository;
        VarHandle.storeStoreFence();
        BundleHeaderGutsContent$$ExternalSyntheticLambda1 bundleHeaderGutsContent$$ExternalSyntheticLambda1 = new BundleHeaderGutsContent$$ExternalSyntheticLambda1(0);
        bundleHeaderGutsContent$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.composeView, null, new AnonymousClass3(new BundleHeaderGutsViewModel(titleText, summaryTextRes, summaryText, bundleIcon, function0, bundleHeaderGutsContent$$ExternalSyntheticLambda0, function02, bundleHeaderGutsContent$$ExternalSyntheticLambda1), this, null), 3);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public int getActualHeight() {
        return this.composeView.getMeasuredHeight();
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public View getContentView() {
        return this.composeView;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean handleCloseControls(boolean z, boolean z2) {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean needsFalsingProtection() {
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public void setGutsParent(NotificationGuts notificationGuts) {
        this.gutsParent = notificationGuts;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean shouldBeSavedOnClose() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean willBeRemoved() {
        return false;
    }
}
