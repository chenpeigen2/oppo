package com.android.systemui.keyguard.data.repository;

import android.os.Handler;
import com.android.systemui.keyguard.shared.model.KeyguardBlueprint;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.util.Assert;
import com.android.systemui.util.ThreadAssert;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardBlueprintRepository {

    /* renamed from: assert, reason: not valid java name */
    private final ThreadAssert f77assert;
    private final MutableStateFlow blueprint;
    private final TreeMap<String, KeyguardBlueprint> blueprintIdMap;
    private final Handler handler;
    private final Logger logger;
    private final MutableSharedFlow refreshTransition;
    private IntraBlueprintTransition.Config targetTransitionConfig;

    public KeyguardBlueprintRepository(Set<KeyguardBlueprint> set, Handler handler, ThreadAssert threadAssert, LogBuffer logBuffer) {
        this.handler = handler;
        this.f77assert = threadAssert;
        this.logger = new Logger(logBuffer, "KeyguardBlueprintRepository");
        TreeMap<String, KeyguardBlueprint> treeMap = new TreeMap<>();
        Set<KeyguardBlueprint> set2 = set;
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity < 16 ? 16 : iMapCapacity);
        for (Object obj : set2) {
            linkedHashMap.put(((KeyguardBlueprint) obj).getId(), obj);
        }
        treeMap.putAll(linkedHashMap);
        this.blueprintIdMap = treeMap;
        KeyguardBlueprint keyguardBlueprint = treeMap.get("default");
        keyguardBlueprint.getClass();
        this.blueprint = StateFlowKt.MutableStateFlow(keyguardBlueprint);
        this.refreshTransition = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5);
    }

    public static /* synthetic */ void getTargetTransitionConfig$annotations() {
    }

    public final boolean applyBlueprint(String str) {
        KeyguardBlueprint keyguardBlueprint = this.blueprintIdMap.get(str);
        if (keyguardBlueprint != null) {
            if (keyguardBlueprint.equals(this.blueprint.getValue())) {
                return true;
            }
            this.blueprint.setValue(keyguardBlueprint);
            return true;
        }
        Logger logger = this.logger;
        KeyguardBlueprintRepository$$ExternalSyntheticLambda0 keyguardBlueprintRepository$$ExternalSyntheticLambda0 = new KeyguardBlueprintRepository$$ExternalSyntheticLambda0(0);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, keyguardBlueprintRepository$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logger.getBuffer().commit(logMessageObtain);
        return false;
    }

    public final ThreadAssert getAssert() {
        return this.f77assert;
    }

    public final MutableStateFlow getBlueprint() {
        return this.blueprint;
    }

    public final Handler getHandler() {
        return this.handler;
    }

    public final MutableSharedFlow getRefreshTransition() {
        return this.refreshTransition;
    }

    public final IntraBlueprintTransition.Config getTargetTransitionConfig() {
        return this.targetTransitionConfig;
    }

    public final void printBlueprints(PrintWriter printWriter) {
        int i = 0;
        for (Object obj : this.blueprintIdMap.entrySet()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            printWriter.println(i + IssueRecordingState.TAG_TITLE_DELIMITER + ((Map.Entry) obj).getKey());
            i = i2;
        }
    }

    public final void refreshBlueprint(IntraBlueprintTransition.Config config) {
        IntraBlueprintTransition.Type type;
        this.f77assert.getClass();
        Assert.isMainThread();
        IntraBlueprintTransition.Config config2 = this.targetTransitionConfig;
        if (((config2 == null || (type = config2.getType()) == null) ? Integer.MIN_VALUE : type.getPriority()) >= config.getType().getPriority()) {
            Logger logger = this.logger;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, new KeyguardBlueprintRepository$$ExternalSyntheticLambda0(1), null);
            logMessageObtain.setStr1(String.valueOf(config));
            logger.getBuffer().commit(logMessageObtain);
            return;
        }
        if (this.targetTransitionConfig == null) {
            Handler handler = this.handler;
            KeyguardBlueprintRepository$refreshBlueprint$scheduleCallback$1 keyguardBlueprintRepository$refreshBlueprint$scheduleCallback$1 = new KeyguardBlueprintRepository$refreshBlueprint$scheduleCallback$1();
            keyguardBlueprintRepository$refreshBlueprint$scheduleCallback$1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(keyguardBlueprintRepository$refreshBlueprint$scheduleCallback$1);
        }
        this.targetTransitionConfig = config;
    }

    public final void setTargetTransitionConfig(IntraBlueprintTransition.Config config) {
        this.targetTransitionConfig = config;
    }
}
