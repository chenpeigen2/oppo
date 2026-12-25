package com.android.systemui.communal.widgets;

import android.appwidget.AppWidgetEvent;
import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetProviderInfo;
import android.widget.RemoteViews;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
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
public final class AppWidgetHostListenerDelegate implements AppWidgetHost.AppWidgetHostListener {
    private final AppWidgetHost.AppWidgetHostListener listener;
    private final CoroutineScope mainScope;
    private final String tag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        AppWidgetHostListenerDelegate create(String str, AppWidgetHost.AppWidgetHostListener appWidgetHostListener);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.AppWidgetHostListenerDelegate$onUpdateProviderInfo$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ AppWidgetProviderInfo $appWidget;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AppWidgetProviderInfo appWidgetProviderInfo, Continuation continuation) {
            super(2, continuation);
            this.$appWidget = appWidgetProviderInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppWidgetHostListenerDelegate.this.new AnonymousClass1(this.$appWidget, continuation);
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
            AppWidgetHostListenerDelegate.this.listener.onUpdateProviderInfo(this.$appWidget);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.AppWidgetHostListenerDelegate$onViewDataChanged$1, reason: invalid class name and case insensitive filesystem */
    final class C12891 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $viewId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12891(int i, Continuation continuation) {
            super(2, continuation);
            this.$viewId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppWidgetHostListenerDelegate.this.new C12891(this.$viewId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12891) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            AppWidgetHostListenerDelegate.this.listener.onViewDataChanged(this.$viewId);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.AppWidgetHostListenerDelegate$updateAppWidget$1, reason: invalid class name and case insensitive filesystem */
    final class C12901 extends SuspendLambda implements Function2 {
        final /* synthetic */ RemoteViews $views;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12901(RemoteViews remoteViews, Continuation continuation) {
            super(2, continuation);
            this.$views = remoteViews;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppWidgetHostListenerDelegate.this.new C12901(this.$views, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12901) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            AppWidgetHostListenerDelegate.this.listener.updateAppWidget(this.$views);
            return Unit.INSTANCE;
        }
    }

    public AppWidgetHostListenerDelegate(CoroutineScope coroutineScope, String str, AppWidgetHost.AppWidgetHostListener appWidgetHostListener) {
        this.mainScope = coroutineScope;
        this.tag = str;
        this.listener = appWidgetHostListener;
    }

    public AppWidgetEvent collectWidgetEvent() {
        return this.listener.collectWidgetEvent();
    }

    public void onUpdateProviderInfo(AppWidgetProviderInfo appWidgetProviderInfo) {
        CoroutineTracingKt.launchTraced$default(this.mainScope, Bundler$$ExternalSyntheticOutline0.m(this.tag, "#onUpdateProviderInfo"), null, null, new AnonymousClass1(appWidgetProviderInfo, null), 6);
    }

    public final void onViewDataChanged(int i) {
        CoroutineTracingKt.launchTraced$default(this.mainScope, Bundler$$ExternalSyntheticOutline0.m(this.tag, "#onViewDataChanged"), null, null, new C12891(i, null), 6);
    }

    public void updateAppWidget(RemoteViews remoteViews) {
        CoroutineTracingKt.launchTraced$default(this.mainScope, Bundler$$ExternalSyntheticOutline0.m(this.tag, "#updateAppWidget"), null, null, new C12901(remoteViews, null), 6);
    }
}
