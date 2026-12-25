package com.android.systemui.communal.ui.viewmodel;

import android.appwidget.AppWidgetHost;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl;
import com.android.systemui.communal.widgets.CommunalAppWidgetHost;
import com.android.systemui.communal.widgets.GlanceableHubWidgetManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CommunalAppWidgetViewModel$handleSetListener$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $appWidgetId;
    final /* synthetic */ AppWidgetHost.AppWidgetHostListener $listener;
    int label;
    final /* synthetic */ CommunalAppWidgetViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalAppWidgetViewModel$handleSetListener$2(CommunalAppWidgetViewModel communalAppWidgetViewModel, int i, AppWidgetHost.AppWidgetHostListener appWidgetHostListener, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communalAppWidgetViewModel;
        this.$appWidgetId = i;
        this.$listener = appWidgetHostListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommunalAppWidgetViewModel$handleSetListener$2(this.this$0, this.$appWidgetId, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalAppWidgetViewModel$handleSetListener$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (this.this$0.multiUserHelper.getGlanceableHubHsumFlagEnabled() && ((GlanceableHubMultiUserHelperImpl) this.this$0.multiUserHelper).isInHeadlessSystemUser()) {
            Object obj2 = this.this$0.glanceableHubWidgetManagerLazy.get();
            int i = this.$appWidgetId;
            CommunalAppWidgetViewModel communalAppWidgetViewModel = this.this$0;
            AppWidgetHost.AppWidgetHostListener appWidgetHostListener = this.$listener;
            ((GlanceableHubWidgetManager) obj2).setAppWidgetHostListener(i, communalAppWidgetViewModel.listenerDelegateFactory.create("CommunalAppWidgetViewModel_" + i, appWidgetHostListener));
        } else {
            Object obj3 = this.this$0.appWidgetHostLazy.get();
            int i2 = this.$appWidgetId;
            CommunalAppWidgetViewModel communalAppWidgetViewModel2 = this.this$0;
            AppWidgetHost.AppWidgetHostListener appWidgetHostListener2 = this.$listener;
            ((CommunalAppWidgetHost) obj3).setListener(i2, communalAppWidgetViewModel2.listenerDelegateFactory.create("CommunalAppWidgetViewModel_" + i2, appWidgetHostListener2));
        }
        return Unit.INSTANCE;
    }
}
