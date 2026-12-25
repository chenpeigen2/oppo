package com.android.systemui.communal.widgets;

import android.app.ActivityOptions;
import android.content.IntentSender;
import android.os.OutcomeReceiver;
import androidx.activity.ComponentActivity;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl;
import com.android.systemui.util.ReferenceExtKt;
import dagger.Lazy;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WidgetConfigurationController implements WidgetConfigurator, OutcomeReceiver {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    private final ComponentActivity activity;
    private final Lazy appWidgetHostLazy;
    private final CoroutineDispatcher bgDispatcher;
    private final GlanceableHubMultiUserHelper glanceableHubMultiUserHelper;
    private final Lazy glanceableHubWidgetManagerLazy;
    private final Executor mainExecutor;
    private final ReadWriteProperty result$delegate = ReferenceExtKt.nullableAtomicReference(null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        WidgetConfigurationController create(ComponentActivity componentActivity);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.WidgetConfigurationController$configureWidget$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $appWidgetId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$appWidgetId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WidgetConfigurationController.this.new AnonymousClass2(this.$appWidgetId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = false;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (WidgetConfigurationController.this.getResult() != null) {
                    Path$$ExternalSyntheticBUOutline0.m$1("There is already a pending configuration");
                    return null;
                }
                WidgetConfigurationController.this.setResult(CompletableDeferredKt.CompletableDeferred((Job) null));
                try {
                    if (WidgetConfigurationController.this.glanceableHubMultiUserHelper.getGlanceableHubHsumFlagEnabled() && ((GlanceableHubMultiUserHelperImpl) WidgetConfigurationController.this.glanceableHubMultiUserHelper).isInHeadlessSystemUser()) {
                        Object obj2 = WidgetConfigurationController.this.glanceableHubWidgetManagerLazy.get();
                        int i2 = this.$appWidgetId;
                        WidgetConfigurationController widgetConfigurationController = WidgetConfigurationController.this;
                        ((GlanceableHubWidgetManager) obj2).getIntentSenderForConfigureActivity(i2, widgetConfigurationController, widgetConfigurationController.mainExecutor);
                    } else {
                        Object obj3 = WidgetConfigurationController.this.appWidgetHostLazy.get();
                        WidgetConfigurationController widgetConfigurationController2 = WidgetConfigurationController.this;
                        ((CommunalAppWidgetHost) obj3).startAppWidgetConfigureActivityForResult(widgetConfigurationController2.activity, this.$appWidgetId, 0, 100, widgetConfigurationController2.getActivityOptions().toBundle());
                    }
                } catch (Exception unused) {
                    WidgetConfigurationController.this.setConfigurationResult(0);
                }
                CompletableDeferred result = WidgetConfigurationController.this.getResult();
                if (result != null) {
                    this.label = 1;
                    obj = result.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                WidgetConfigurationController.this.setResult(null);
                return Boxing.boxBoolean(z);
            }
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
                z = true;
            }
            WidgetConfigurationController.this.setResult(null);
            return Boxing.boxBoolean(z);
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(WidgetConfigurationController.class, "result", "getResult()Lkotlinx/coroutines/CompletableDeferred;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        Companion = new Companion();
    }

    public WidgetConfigurationController(ComponentActivity componentActivity, Lazy lazy, CoroutineDispatcher coroutineDispatcher, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper, Lazy lazy2, Executor executor) {
        this.activity = componentActivity;
        this.appWidgetHostLazy = lazy;
        this.bgDispatcher = coroutineDispatcher;
        this.glanceableHubMultiUserHelper = glanceableHubMultiUserHelper;
        this.glanceableHubWidgetManagerLazy = lazy2;
        this.mainExecutor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActivityOptions getActivityOptions() {
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
        activityOptionsMakeBasic.setSplashScreenStyle(0);
        return activityOptionsMakeBasic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CompletableDeferred getResult() {
        return (CompletableDeferred) this.result$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setResult(CompletableDeferred completableDeferred) {
        this.result$delegate.setValue(this, $$delegatedProperties[0], completableDeferred);
    }

    @Override // com.android.systemui.communal.widgets.WidgetConfigurator
    public Object configureWidget(int i, Continuation continuation) {
        return BuildersKt.withContext(this.bgDispatcher, new AnonymousClass2(i, null), continuation);
    }

    @Override // android.os.OutcomeReceiver
    public void onError(Throwable th) {
        setConfigurationResult(0);
    }

    @Override // android.os.OutcomeReceiver
    public void onResult(IntentSender intentSender) throws IntentSender.SendIntentException {
        if (intentSender == null) {
            setConfigurationResult(0);
        } else {
            this.activity.startIntentSenderForResult(intentSender, 100, null, 0, 0, 0, getActivityOptions().toBundle());
        }
    }

    public final void setConfigurationResult(int i) {
        CompletableDeferred result = getResult();
        if (result != null) {
            ((CompletableDeferredImpl) result).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Boolean.valueOf(i == -1));
        }
    }
}
