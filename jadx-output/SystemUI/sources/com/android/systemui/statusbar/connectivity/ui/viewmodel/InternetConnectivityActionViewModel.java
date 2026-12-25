package com.android.systemui.statusbar.connectivity.ui.viewmodel;

import android.os.Handler;
import com.android.systemui.CoreStartable;
import com.android.systemui.qs.panels.ui.viewmodel.DetailsViewModel;
import com.android.systemui.qs.tiles.dialog.InternetDialogManager;
import com.android.systemui.retail.domain.interactor.RetailModeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.connectivity.AccessPointController;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import com.android.systemui.statusbar.connectivity.domain.interactor.InternetConnectivityActionInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InternetConnectivityActionViewModel implements CoreStartable {

    @Deprecated
    public static final String ACTION_INTERNET_CONNECTIVITY_LOGGING = "ACTION_INTERNET_CONNECTIVITY";
    private static final Companion Companion = new Companion();
    private final AccessPointController accessPointController;
    private final DetailsViewModel detailsViewModel;
    private final InternetConnectivityActionInteractor interactor;
    private final InternetDialogManager internetDialogManager;
    private final Handler mainHandler;
    private final RetailModeInteractor retailModeInteractor;
    private final CoroutineScope scope;
    private final ShadeInteractor shadeInteractor;
    private final ShadeModeInteractor shadeModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.connectivity.ui.viewmodel.InternetConnectivityActionViewModel$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.connectivity.ui.viewmodel.InternetConnectivityActionViewModel$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C04471 implements FlowCollector {
            public /* synthetic */ InternetConnectivityActionViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.connectivity.ui.viewmodel.InternetConnectivityActionViewModel$start$1$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes6.dex */
            public final class RunnableC04481 implements Runnable {
                public /* synthetic */ InternetConnectivityActionViewModel this$0;

                @Override // java.lang.Runnable
                public final void run() {
                    InternetConnectivityActionViewModel.access$handleInternetConnectivityAction(this.this$0);
                }
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                InternetConnectivityActionViewModel internetConnectivityActionViewModel = this.this$0;
                Handler handler = internetConnectivityActionViewModel.mainHandler;
                RunnableC04481 runnableC04481 = new RunnableC04481();
                runnableC04481.this$0 = internetConnectivityActionViewModel;
                VarHandle.storeStoreFence();
                handler.post(runnableC04481);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return InternetConnectivityActionViewModel.this.new AnonymousClass1(continuation);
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
                Flow internetConnectivityActionEvent = InternetConnectivityActionViewModel.this.interactor.getInternetConnectivityActionEvent();
                InternetConnectivityActionViewModel internetConnectivityActionViewModel = InternetConnectivityActionViewModel.this;
                C04471 c04471 = new C04471();
                c04471.this$0 = internetConnectivityActionViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (internetConnectivityActionEvent.collect(c04471, this) == coroutine_suspended) {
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

    public InternetConnectivityActionViewModel(CoroutineScope coroutineScope, Handler handler, InternetConnectivityActionInteractor internetConnectivityActionInteractor, InternetDialogManager internetDialogManager, AccessPointController accessPointController, ShadeInteractor shadeInteractor, DetailsViewModel detailsViewModel, ShadeModeInteractor shadeModeInteractor, RetailModeInteractor retailModeInteractor) {
        this.scope = coroutineScope;
        this.mainHandler = handler;
        this.interactor = internetConnectivityActionInteractor;
        this.internetDialogManager = internetDialogManager;
        this.accessPointController = accessPointController;
        this.shadeInteractor = shadeInteractor;
        this.detailsViewModel = detailsViewModel;
        this.shadeModeInteractor = shadeModeInteractor;
        this.retailModeInteractor = retailModeInteractor;
    }

    public static final void access$handleInternetConnectivityAction(InternetConnectivityActionViewModel internetConnectivityActionViewModel) {
        internetConnectivityActionViewModel.internetDialogManager.create(true, ((AccessPointControllerImpl) internetConnectivityActionViewModel.accessPointController).canConfigMobileData(), ((AccessPointControllerImpl) internetConnectivityActionViewModel.accessPointController).canConfigWifi(), null);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
    }
}
