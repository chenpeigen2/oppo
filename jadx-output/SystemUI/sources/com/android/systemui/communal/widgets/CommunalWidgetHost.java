package com.android.systemui.communal.widgets;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.os.UserHandle;
import android.widget.RemoteViews;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl;
import com.android.systemui.communal.widgets.CommunalAppWidgetHost;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalWidgetHost implements CommunalAppWidgetHost.Observer {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CommunalWidgetHost";
    private final MutableStateFlow _appWidgetProviders;
    private final CommunalAppWidgetHost appWidgetHost;
    private final Optional<AppWidgetManager> appWidgetManager;
    private final StateFlow appWidgetProviders;
    private final CoroutineScope bgScope;
    private final Logger logger;
    private final SelectedUserInteractor selectedUserInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class CommunalAppWidgetHostListener implements AppWidgetHost.AppWidgetHostListener {
        public final int appWidgetId;
        private final Function2 onUpdateProviderInfo;

        public CommunalAppWidgetHostListener(int i, Function2 function2) {
            this.appWidgetId = i;
            this.onUpdateProviderInfo = function2;
        }

        public void onUpdateProviderInfo(AppWidgetProviderInfo appWidgetProviderInfo) {
            this.onUpdateProviderInfo.invoke(Integer.valueOf(this.appWidgetId), appWidgetProviderInfo);
        }

        public final void onViewDataChanged(int i) {
        }

        public void updateAppWidget(RemoteViews remoteViews) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean requiresConfiguration(AppWidgetProviderInfo appWidgetProviderInfo) {
            int i = appWidgetProviderInfo.widgetFeatures;
            return (appWidgetProviderInfo.configure == null || ((i & 4) != 0 && (i & 1) != 0)) ? false : true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.CommunalWidgetHost$addListener$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2 {
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((CommunalWidgetHost) this.receiver).onProviderInfoUpdated(((Number) obj).intValue(), (AppWidgetProviderInfo) obj2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.CommunalWidgetHost$onHostStopListening$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12941 extends SuspendLambda implements Function2 {
        int label;

        public C12941(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetHost.this.new C12941(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12941) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Set setKeySet = ((Map) CommunalWidgetHost.this._appWidgetProviders.getValue()).keySet();
            CommunalWidgetHost communalWidgetHost = CommunalWidgetHost.this;
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                communalWidgetHost.appWidgetHost.removeListener(((Number) it.next()).intValue());
            }
            CommunalWidgetHost.this._appWidgetProviders.setValue(MapsKt__MapsKt.emptyMap());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.CommunalWidgetHost$onProviderInfoUpdated$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12951 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $appWidgetId;
        final /* synthetic */ AppWidgetProviderInfo $providerInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12951(int i, AppWidgetProviderInfo appWidgetProviderInfo, Continuation continuation) {
            super(2, continuation);
            this.$appWidgetId = i;
            this.$providerInfo = appWidgetProviderInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetHost.this.new C12951(this.$appWidgetId, this.$providerInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12951) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            MutableStateFlow mutableStateFlow = CommunalWidgetHost.this._appWidgetProviders;
            Map mutableMap = MapsKt__MapsKt.toMutableMap((Map) CommunalWidgetHost.this._appWidgetProviders.getValue());
            int i = this.$appWidgetId;
            mutableMap.put(Boxing.boxInt(i), this.$providerInfo);
            mutableStateFlow.setValue(mutableMap);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.CommunalWidgetHost$refreshProviders$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12961 extends SuspendLambda implements Function2 {
        int label;

        public C12961(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetHost.this.new C12961(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12961) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int[] appWidgetIds = CommunalWidgetHost.this.appWidgetHost.getAppWidgetIds();
            CommunalWidgetHost communalWidgetHost = CommunalWidgetHost.this;
            for (int i : appWidgetIds) {
                try {
                    communalWidgetHost.addListener(i);
                    linkedHashMap.put(Boxing.boxInt(i), communalWidgetHost.getAppWidgetInfo(i));
                } catch (Exception e) {
                    if (!ExceptionExtKt.isBinderSizeError(e)) {
                        throw e;
                    }
                    communalWidgetHost.logger.e("failed to add listener for " + i, e);
                }
            }
            CommunalWidgetHost.this._appWidgetProviders.setValue(MapsKt__MapsKt.toMap(linkedHashMap));
            return Unit.INSTANCE;
        }
    }

    public CommunalWidgetHost(CoroutineScope coroutineScope, Optional<AppWidgetManager> optional, CommunalAppWidgetHost communalAppWidgetHost, SelectedUserInteractor selectedUserInteractor, LogBuffer logBuffer, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper) {
        this.bgScope = coroutineScope;
        this.appWidgetManager = optional;
        this.appWidgetHost = communalAppWidgetHost;
        this.selectedUserInteractor = selectedUserInteractor;
        ((GlanceableHubMultiUserHelperImpl) glanceableHubMultiUserHelper).assertNotInHeadlessSystemUser();
        this.logger = new Logger(logBuffer, TAG);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(MapsKt__MapsKt.emptyMap());
        this._appWidgetProviders = MutableStateFlow;
        this.appWidgetProviders = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final void addListener(int i) {
        this.appWidgetHost.setListener(i, new CommunalAppWidgetHostListener(i, new AnonymousClass1(2, this, CommunalWidgetHost.class, "onProviderInfoUpdated", "onProviderInfoUpdated(ILandroid/appwidget/AppWidgetProviderInfo;)V", 0)));
    }

    public final Integer allocateIdAndBindWidget(ComponentName componentName, UserHandle userHandle) {
        boolean zBindAppWidgetIdIfAllowed;
        int iAllocateAppWidgetId = this.appWidgetHost.allocateAppWidgetId();
        if (userHandle == null) {
            userHandle = new UserHandle(this.selectedUserInteractor.getSelectedUserId());
        }
        if (this.appWidgetManager.isPresent()) {
            zBindAppWidgetIdIfAllowed = this.appWidgetManager.get().bindAppWidgetIdIfAllowed(iAllocateAppWidgetId, userHandle, componentName, CommunalWidgetHost$$ExternalSyntheticOutline0.m(2, "appWidgetCategory"));
        } else {
            zBindAppWidgetIdIfAllowed = false;
        }
        if (zBindAppWidgetIdIfAllowed) {
            Logger.d$default(this.logger, "Successfully bound the widget " + componentName, null, 2, null);
            onProviderInfoUpdated(iAllocateAppWidgetId, getAppWidgetInfo(iAllocateAppWidgetId));
            return Integer.valueOf(iAllocateAppWidgetId);
        }
        this.appWidgetHost.deleteAppWidgetId(iAllocateAppWidgetId);
        Logger.d$default(this.logger, "Failed to bind the widget " + componentName, null, 2, null);
        return null;
    }

    public final AppWidgetProviderInfo getAppWidgetInfo(int i) {
        AppWidgetManager appWidgetManagerOrElse = this.appWidgetManager.orElse(null);
        if (appWidgetManagerOrElse != null) {
            return appWidgetManagerOrElse.getAppWidgetInfo(i);
        }
        return null;
    }

    public final StateFlow getAppWidgetProviders() {
        return this.appWidgetProviders;
    }

    public final void onAllocateAppWidgetId(int i) throws Exception {
        try {
            addListener(i);
        } catch (Exception e) {
            if (!ExceptionExtKt.isBinderSizeError(e)) {
                throw e;
            }
            this.logger.e("Could not add listener upon allocation", e);
        }
    }

    public final void onDeleteAppWidgetId(int i) {
        this.appWidgetHost.removeListener(i);
        MutableStateFlow mutableStateFlow = this._appWidgetProviders;
        Map mutableMap = MapsKt__MapsKt.toMutableMap((Map) mutableStateFlow.getValue());
        mutableMap.remove(Integer.valueOf(i));
        mutableStateFlow.setValue(mutableMap);
    }

    public final void onHostStopListening() {
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new C12941(null), 7);
    }

    public final void onProviderInfoUpdated(int i, AppWidgetProviderInfo appWidgetProviderInfo) {
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new C12951(i, appWidgetProviderInfo, null), 7);
    }

    public final void refreshProviders() {
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new C12961(null), 7);
    }

    public final void startObservingHost() {
        this.appWidgetHost.addObserver(this);
    }

    public final void stopObservingHost() {
        this.appWidgetHost.removeObserver(this);
    }
}
