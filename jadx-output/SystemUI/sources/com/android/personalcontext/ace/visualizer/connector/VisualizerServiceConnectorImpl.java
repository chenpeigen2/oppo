package com.android.personalcontext.ace.visualizer.connector;

import android.service.personalcontext.embedded.InsightSurfaceClientInfo;
import android.service.personalcontext.hint.PublishedContextHint;
import android.util.Log;
import android.view.View;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.gestures.AnchoredDraggableState$$ExternalSyntheticLambda0;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import com.android.personalcontext.ace.common.EmbeddedScrollEvent;
import com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;
import com.android.personalcontext.ace.visualizer.compat.ClientSignalCompat;
import com.android.personalcontext.ace.visualizer.compat.EmbeddedScrollCompat;
import com.android.personalcontext.ace.visualizer.compat.EmptyRenderCompat;
import com.android.personalcontext.ace.visualizer.compat.InsightEventReporterCompat;
import com.android.personalcontext.ace.visualizer.compat.PrototypeTransformCompat;
import com.android.personalcontext.ace.visualizer.compose.ComposeViewFactory;
import com.android.personalcontext.ace.visualizer.session.VisualizerSession;
import com.android.personalcontext.ace.visualizer.session.VisualizerSessionFactory;
import com.android.personalcontext.ace.visualizer.templates.VisualizerTemplate;
import com.android.personalcontext.ace.visualizer.templates.VisualizerTemplateKt;
import com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueueComposablesKt;
import com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueueFactory;
import com.android.systemui.personalcontext.dagger.PersonalContextModuleCompat$Companion$provideEmbeddedScrollCompat$1;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VisualizerServiceConnectorImpl implements VisualizerServiceConnector {
    public static final Companion Companion = new Companion();
    private static final String TAG = "VisualizerService";
    private final ClientSignalCompat clientSignalCompat;
    private final ComposeViewFactory composeViewFactory;
    private final EmbeddedScrollCompat embeddedScrollCompat;
    private final EmptyRenderCompat emptyRenderCompat;
    private final InsightEventReporterCompat insightEventReporterCompat;
    private final PrototypeTransformCompat prototypeTransformationCompat;
    private final VisualizerSessionFactory sessionFactory;
    private final Set<VisualizerTemplate> templates;
    private final TrafficShaperQueueFactory trafficShaperQueueFactory;
    private final Map<UUID, VisualizerSession> sessions = new LinkedHashMap();
    private final Map<UUID, View> embeddedViews = new LinkedHashMap();
    private final Map<UUID, Set<PublishedContextHint>> originHints = new LinkedHashMap();
    private final Map<UUID, MutableState> clientInfoStates = new LinkedHashMap();
    private final Map<UUID, Map<String, List<Object>>> savedComposeStates = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.personalcontext.ace.visualizer.connector.VisualizerServiceConnectorImpl$onClientConnected$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function {
        public /* synthetic */ InsightSurfaceClientInfo $info;
        public /* synthetic */ VisualizerServiceConnectorImpl this$0;

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            Object obj2 = this.this$0.embeddedViews.get(this.$info.getId());
            InsightSurfaceClientInfo insightSurfaceClientInfo = this.$info;
            if (obj2 != null) {
                return this.this$0.sessionFactory.createSession((View) obj2);
            }
            Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) insightSurfaceClientInfo.getId(), "onClientConnected() called before onCreateEmbeddedView() returned a valid ComposeView for ");
            return null;
        }
    }

    /* renamed from: $r8$lambda$E0kkZA0Xjt4kV-AzQQMfjV3cJ4U, reason: not valid java name */
    public static Unit m5297$r8$lambda$E0kkZA0Xjt4kVAzQQMfjV3cJ4U(MutableState mutableState, VisualizerServiceConnectorImpl visualizerServiceConnectorImpl, IRenderToken iRenderToken, IPublishedContextInsight iPublishedContextInsight, Function2 function2, Composer composer, int i) {
        FiniteAnimationSpec finiteAnimationSpecDefaultEffectsSpec;
        int i2 = 0;
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-858363401, i, -1, "com.android.personalcontext.ace.visualizer.connector.VisualizerServiceConnectorImpl.createEmbeddedView.<anonymous>.<anonymous> (VisualizerServiceConnectorImpl.kt:224)");
            }
            Map<String, List<Object>> map = visualizerServiceConnectorImpl.savedComposeStates.get(((IInsightSurfaceClientInfo) mutableState.getValue()).getId());
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new AnchoredDraggableState$$ExternalSyntheticLambda0(0);
                composer.updateRememberedValue(objRememberedValue);
            }
            SaveableStateRegistry SaveableStateRegistry = SaveableStateRegistryKt.SaveableStateRegistry(map, (Function1) objRememberedValue);
            float fM4514constructorimpl = Dp.m4514constructorimpl(((IInsightSurfaceClientInfo) mutableState.getValue()).shouldBlur() ? 5.0f : 0.0f);
            if (((IInsightSurfaceClientInfo) mutableState.getValue()).shouldBlur()) {
                composer.startReplaceGroup(731786103);
                finiteAnimationSpecDefaultEffectsSpec = MaterialTheme.INSTANCE.getMotionScheme(composer, 0).slowEffectsSpec();
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(731907220);
                finiteAnimationSpecDefaultEffectsSpec = MaterialTheme.INSTANCE.getMotionScheme(composer, 0).defaultEffectsSpec();
                composer.endReplaceGroup();
            }
            State stateM91animateDpAsStateAjpBEmI = AnimateAsStateKt.m91animateDpAsStateAjpBEmI(fM4514constructorimpl, finiteAnimationSpecDefaultEffectsSpec, "BlurAnimation", null, composer, 384, 8);
            TrafficShaperQueueFactory trafficShaperQueueFactory = visualizerServiceConnectorImpl.trafficShaperQueueFactory;
            Duration.Companion companion = Duration.Companion;
            ProvidedValue[] providedValueArr = {SaveableStateRegistryKt.getLocalSaveableStateRegistry().provides(SaveableStateRegistry), VisualizerTemplateKt.getLocalInsightSurfaceClientInfo().provides((IInsightSurfaceClientInfo) mutableState.getValue()), VisualizerTemplateKt.getLocalRenderToken().provides(iRenderToken), VisualizerTemplateKt.getLocalPublishedContextInsight().provides(iPublishedContextInsight), VisualizerTemplateKt.getLocalInsightEventReporter().provides(visualizerServiceConnectorImpl.insightEventReporterCompat), VisualizerTemplateKt.getLocalTrafficShaperQueue().provides(TrafficShaperQueueComposablesKt.m5339rememberTrafficShaperQueuedWUq8MI(trafficShaperQueueFactory, DurationKt.toDuration(50L, DurationUnit.MILLISECONDS), composer, 0))};
            VisualizerServiceConnectorImpl$$ExternalSyntheticLambda5 visualizerServiceConnectorImpl$$ExternalSyntheticLambda5 = new VisualizerServiceConnectorImpl$$ExternalSyntheticLambda5(i2);
            visualizerServiceConnectorImpl$$ExternalSyntheticLambda5.f$0 = visualizerServiceConnectorImpl;
            visualizerServiceConnectorImpl$$ExternalSyntheticLambda5.f$1 = mutableState;
            visualizerServiceConnectorImpl$$ExternalSyntheticLambda5.f$2 = SaveableStateRegistry;
            visualizerServiceConnectorImpl$$ExternalSyntheticLambda5.f$3 = stateM91animateDpAsStateAjpBEmI;
            visualizerServiceConnectorImpl$$ExternalSyntheticLambda5.f$4 = function2;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(-1263141577, true, visualizerServiceConnectorImpl$$ExternalSyntheticLambda5, composer, 54), composer, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$hRtm86AUvl0KYKhgWz8QycS7kGo(VisualizerServiceConnectorImpl visualizerServiceConnectorImpl, MutableState mutableState, EmbeddedScrollEvent embeddedScrollEvent) {
        ((PersonalContextModuleCompat$Companion$provideEmbeddedScrollCompat$1) visualizerServiceConnectorImpl.embeddedScrollCompat).sendEmbeddedScrollEvent((IInsightSurfaceClientInfo) mutableState.getValue(), embeddedScrollEvent);
        return Unit.INSTANCE;
    }

    public VisualizerServiceConnectorImpl(Set<VisualizerTemplate> set, VisualizerSessionFactory visualizerSessionFactory, ComposeViewFactory composeViewFactory, EmbeddedScrollCompat embeddedScrollCompat, EmptyRenderCompat emptyRenderCompat, InsightEventReporterCompat insightEventReporterCompat, PrototypeTransformCompat prototypeTransformCompat, TrafficShaperQueueFactory trafficShaperQueueFactory, ClientSignalCompat clientSignalCompat) {
        this.templates = set;
        this.sessionFactory = visualizerSessionFactory;
        this.composeViewFactory = composeViewFactory;
        this.embeddedScrollCompat = embeddedScrollCompat;
        this.emptyRenderCompat = emptyRenderCompat;
        this.insightEventReporterCompat = insightEventReporterCompat;
        this.prototypeTransformationCompat = prototypeTransformCompat;
        this.trafficShaperQueueFactory = trafficShaperQueueFactory;
        this.clientSignalCompat = clientSignalCompat;
    }

    public static final void diff$lambda$25$addIfChanged(List list, Object obj, Object obj2, String str) {
        if (Intrinsics.areEqual(obj, obj2)) {
            return;
        }
        list.add(str);
    }

    @Override // com.android.personalcontext.ace.visualizer.connector.VisualizerServiceConnector
    public void onClientConnected(InsightSurfaceClientInfo insightSurfaceClientInfo) {
        Log.i(TAG, "[AceEmbeddedLifecycle] Visualizer: onClientConnected(" + insightSurfaceClientInfo.getId() + ")");
        Map<UUID, VisualizerSession> map = this.sessions;
        UUID id = insightSurfaceClientInfo.getId();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$info = insightSurfaceClientInfo;
        VarHandle.storeStoreFence();
        map.computeIfAbsent(id, anonymousClass1);
    }

    @Override // com.android.personalcontext.ace.visualizer.connector.VisualizerServiceConnector
    public void onClientDisconnected(IInsightSurfaceClientInfo iInsightSurfaceClientInfo) {
        Log.i(TAG, "[AceEmbeddedLifecycle] Visualizer: onClientDisconnected(" + iInsightSurfaceClientInfo.getId() + ")");
        VisualizerSession visualizerSessionRemove = this.sessions.remove(iInsightSurfaceClientInfo.getId());
        if (visualizerSessionRemove != null) {
            visualizerSessionRemove.destroy();
        }
        this.embeddedViews.remove(iInsightSurfaceClientInfo.getId());
        this.originHints.remove(iInsightSurfaceClientInfo.getId());
        this.clientInfoStates.remove(iInsightSurfaceClientInfo.getId());
        this.savedComposeStates.remove(iInsightSurfaceClientInfo.getId());
    }

    @Override // com.android.personalcontext.ace.visualizer.connector.VisualizerServiceConnector
    public boolean onClientUpdated(IInsightSurfaceClientInfo iInsightSurfaceClientInfo, IInsightSurfaceClientInfo iInsightSurfaceClientInfo2) {
        UUID id = iInsightSurfaceClientInfo2.getId();
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        diff$lambda$25$addIfChanged(listCreateListBuilder, iInsightSurfaceClientInfo.getId(), iInsightSurfaceClientInfo2.getId(), "id=" + iInsightSurfaceClientInfo2.getId());
        diff$lambda$25$addIfChanged(listCreateListBuilder, Integer.valueOf(iInsightSurfaceClientInfo.getDisplayId()), Integer.valueOf(iInsightSurfaceClientInfo2.getDisplayId()), "displayId=" + iInsightSurfaceClientInfo2.getDisplayId());
        diff$lambda$25$addIfChanged(listCreateListBuilder, Integer.valueOf(iInsightSurfaceClientInfo.getMeasureSpecWidth()), Integer.valueOf(iInsightSurfaceClientInfo2.getMeasureSpecWidth()), "measureSpecWidth=" + iInsightSurfaceClientInfo2.getMeasureSpecWidth());
        diff$lambda$25$addIfChanged(listCreateListBuilder, Integer.valueOf(iInsightSurfaceClientInfo.getMeasureSpecHeight()), Integer.valueOf(iInsightSurfaceClientInfo2.getMeasureSpecHeight()), "measureSpecHeight=" + iInsightSurfaceClientInfo2.getMeasureSpecHeight());
        diff$lambda$25$addIfChanged(listCreateListBuilder, iInsightSurfaceClientInfo.getBackgroundColor(), iInsightSurfaceClientInfo2.getBackgroundColor(), "backgroundColor=" + iInsightSurfaceClientInfo2.getBackgroundColor());
        diff$lambda$25$addIfChanged(listCreateListBuilder, Integer.valueOf(iInsightSurfaceClientInfo.getNestedScrollAxes()), Integer.valueOf(iInsightSurfaceClientInfo2.getNestedScrollAxes()), "nestedScrollAxes=" + iInsightSurfaceClientInfo2.getNestedScrollAxes());
        diff$lambda$25$addIfChanged(listCreateListBuilder, Boolean.valueOf(iInsightSurfaceClientInfo.getNestedScrollAxisLocked()), Boolean.valueOf(iInsightSurfaceClientInfo2.getNestedScrollAxisLocked()), "nestedScrollAxisLocked=" + iInsightSurfaceClientInfo2.getNestedScrollAxisLocked());
        diff$lambda$25$addIfChanged(listCreateListBuilder, Boolean.valueOf(iInsightSurfaceClientInfo.shouldBlur()), Boolean.valueOf(iInsightSurfaceClientInfo2.shouldBlur()), "shouldBlur=" + iInsightSurfaceClientInfo2.shouldBlur());
        diff$lambda$25$addIfChanged(listCreateListBuilder, Integer.valueOf(iInsightSurfaceClientInfo.getThemeResourceId()), Integer.valueOf(iInsightSurfaceClientInfo2.getThemeResourceId()), "themeResourceId=" + iInsightSurfaceClientInfo2.getThemeResourceId());
        diff$lambda$25$addIfChanged(listCreateListBuilder, iInsightSurfaceClientInfo.getPackageName(), iInsightSurfaceClientInfo2.getPackageName(), "packageName=" + iInsightSurfaceClientInfo2.getPackageName());
        diff$lambda$25$addIfChanged(listCreateListBuilder, iInsightSurfaceClientInfo.getConfiguration(), iInsightSurfaceClientInfo2.getConfiguration(), "configuration changed");
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder), ", ", "{", "}", null, 56);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = "no changes";
        }
        Log.i(TAG, "[AceEmbeddedLifecycle] Visualizer: onClientUpdated(" + id + "): " + strJoinToString$default);
        MutableState mutableState = this.clientInfoStates.get(iInsightSurfaceClientInfo2.getId());
        if (mutableState == null) {
            return false;
        }
        mutableState.setValue(iInsightSurfaceClientInfo2);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01df  */
    @Override // com.android.personalcontext.ace.visualizer.connector.VisualizerServiceConnector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateEmbeddedView(android.content.Context r18, com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight r19, com.android.personalcontext.ace.common.wrappers.IRenderToken r20, com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo r21) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.connector.VisualizerServiceConnectorImpl.onCreateEmbeddedView(android.content.Context, com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight, com.android.personalcontext.ace.common.wrappers.IRenderToken, com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo):android.view.View");
    }
}
