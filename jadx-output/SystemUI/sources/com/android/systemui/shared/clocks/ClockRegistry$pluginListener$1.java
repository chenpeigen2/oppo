package com.android.systemui.shared.clocks;

import android.content.Context;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginLifecycleManager;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMetadata;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProviderPlugin;
import com.android.systemui.shared.clocks.ClockRegistry;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockRegistry$pluginListener$1 implements PluginListener {
    public MessageBuffer logBuffer;
    public /* synthetic */ ClockRegistry this$0;

    @Override // com.android.systemui.plugins.PluginListener
    public MessageBuffer getLogBuffer() {
        return this.logBuffer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.plugins.PluginListener
    public final boolean onPluginAttached(PluginLifecycleManager pluginLifecycleManager) {
        String string;
        ClockRegistry clockRegistry = this.this$0;
        if (clockRegistry.getKeepAllLoaded()) {
            Logger logger = clockRegistry.logger;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, new ClockRegistry$$ExternalSyntheticLambda1(10), null);
            logMessageObtain.setStr1(pluginLifecycleManager.getPackageName());
            logger.getBuffer().commit(logMessageObtain);
            return true;
        }
        List<ClockMetadata> list = (List) ClockRegistryKt.KNOWN_PLUGINS.get(pluginLifecycleManager.getPackageName());
        if (list == null) {
            Logger logger2 = clockRegistry.logger;
            LogMessage logMessageObtain2 = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.WARNING, new ClockRegistry$$ExternalSyntheticLambda1(11), null);
            logMessageObtain2.setStr1(pluginLifecycleManager.getPackageName());
            logger2.getBuffer().commit(logMessageObtain2);
            return true;
        }
        Logger logger3 = clockRegistry.logger;
        LogMessage logMessageObtain3 = logger3.getBuffer().obtain(logger3.getTag(), LogLevel.INFO, new ClockRegistry$$ExternalSyntheticLambda1(12), null);
        logMessageObtain3.setStr1(pluginLifecycleManager.getPackageName());
        logger3.getBuffer().commit(logMessageObtain3);
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        boolean z = false;
        for (ClockMetadata clockMetadata : list) {
            String clockId = clockMetadata.getClockId();
            ConcurrentHashMap concurrentHashMap = clockRegistry.availableClocks;
            ClockRegistry.ClockInfo clockInfo = new ClockRegistry.ClockInfo(clockMetadata, null, pluginLifecycleManager);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(clockId, clockInfo);
            if (objPutIfAbsent == 0) {
                ref$BooleanRef.element = true;
                ClockRegistry.access$onConnected(clockRegistry, clockInfo);
            }
            if (objPutIfAbsent != 0) {
                clockInfo = objPutIfAbsent;
            }
            ClockRegistry.ClockInfo clockInfo2 = clockInfo;
            if (pluginLifecycleManager.equals(clockInfo2.getManager())) {
                z = z || Intrinsics.areEqual(clockRegistry.getCurrentClockId(), clockMetadata.getClockId());
                clockInfo2.setProvider(null);
            } else {
                Logger logger4 = clockRegistry.logger;
                LogMessage logMessageObtain4 = logger4.getBuffer().obtain(logger4.getTag(), LogLevel.ERROR, new ClockRegistry$$ExternalSyntheticLambda1(13), null);
                logMessageObtain4.setStr1(clockId);
                PluginLifecycleManager<ClockProviderPlugin> manager = clockInfo2.getManager();
                if (manager == null || (string = manager.toString()) == null) {
                    ClockProvider provider = clockInfo2.getProvider();
                    string = provider != null ? provider.toString() : null;
                }
                logMessageObtain4.setStr2(string);
                logMessageObtain4.setStr3(pluginLifecycleManager.toString());
                logger4.getBuffer().commit(logMessageObtain4);
            }
        }
        if (ref$BooleanRef.element) {
            ClockRegistry.access$triggerOnAvailableClocksChanged(clockRegistry);
        }
        clockRegistry.verifyLoadedProviders();
        return z;
    }

    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginDetached(PluginLifecycleManager pluginLifecycleManager) {
        ArrayList arrayList = new ArrayList();
        ClockRegistry clockRegistry = this.this$0;
        Set setEntrySet = clockRegistry.availableClocks.entrySet();
        ClockRegistry$pluginListener$1$$ExternalSyntheticLambda0 clockRegistry$pluginListener$1$$ExternalSyntheticLambda0 = new ClockRegistry$pluginListener$1$$ExternalSyntheticLambda0();
        clockRegistry$pluginListener$1$$ExternalSyntheticLambda0.f$0 = pluginLifecycleManager;
        clockRegistry$pluginListener$1$$ExternalSyntheticLambda0.f$1 = arrayList;
        VarHandle.storeStoreFence();
        CollectionsKt__MutableCollectionsKt.removeAll(setEntrySet, clockRegistry$pluginListener$1$$ExternalSyntheticLambda0);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ClockRegistry.access$onDisconnected(clockRegistry, (ClockRegistry.ClockInfo) obj);
        }
        if (arrayList.size() > 0) {
            ClockRegistry.access$triggerOnAvailableClocksChanged(clockRegistry);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginLoaded(Plugin plugin, Context context, PluginLifecycleManager pluginLifecycleManager) {
        String string;
        ClockProviderPlugin clockProviderPlugin = (ClockProviderPlugin) plugin;
        ClockRegistry clockRegistry = this.this$0;
        clockProviderPlugin.initialize(clockRegistry.getClockBuffers());
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        for (ClockMetadata clockMetadata : clockProviderPlugin.getClocks()) {
            String clockId = clockMetadata.getClockId();
            ConcurrentHashMap concurrentHashMap = clockRegistry.availableClocks;
            ClockRegistry.ClockInfo clockInfo = new ClockRegistry.ClockInfo(clockMetadata, clockProviderPlugin, pluginLifecycleManager);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(clockId, clockInfo);
            if (objPutIfAbsent == 0) {
                ref$BooleanRef.element = true;
                ClockRegistry.access$onConnected(clockRegistry, clockInfo);
            }
            if (objPutIfAbsent != 0) {
                clockInfo = objPutIfAbsent;
            }
            ClockRegistry.ClockInfo clockInfo2 = clockInfo;
            if (Intrinsics.areEqual(pluginLifecycleManager, clockInfo2.getManager())) {
                String replacementTarget = clockMetadata.getReplacementTarget();
                if (replacementTarget != null) {
                    clockRegistry.replacementMap.put(clockId, replacementTarget);
                }
                clockInfo2.setProvider(clockProviderPlugin);
                ClockRegistry.access$onLoaded(clockRegistry, clockInfo2);
            } else {
                Logger logger = clockRegistry.logger;
                String string2 = null;
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, new ClockRegistry$$ExternalSyntheticLambda1(9), null);
                logMessageObtain.setStr1(clockId);
                PluginLifecycleManager<ClockProviderPlugin> manager = clockInfo2.getManager();
                if (manager == null || (string = manager.toString()) == null) {
                    ClockProvider provider = clockInfo2.getProvider();
                    if (provider != null) {
                        string2 = provider.toString();
                    }
                } else {
                    string2 = string;
                }
                logMessageObtain.setStr2(string2);
                logMessageObtain.setStr3(pluginLifecycleManager.toString());
                logger.getBuffer().commit(logMessageObtain);
                pluginLifecycleManager.unloadPlugin();
            }
        }
        if (ref$BooleanRef.element) {
            ClockRegistry.access$triggerOnAvailableClocksChanged(clockRegistry);
        }
        clockRegistry.verifyLoadedProviders();
    }

    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginUnloaded(Plugin plugin, PluginLifecycleManager pluginLifecycleManager) {
        ClockProvider provider;
        PluginLifecycleManager<ClockProviderPlugin> manager;
        String string;
        ClockRegistry clockRegistry = this.this$0;
        Iterator<ClockMetadata> it = ((ClockProviderPlugin) plugin).getClocks().iterator();
        while (it.hasNext()) {
            String clockId = it.next().getClockId();
            ClockRegistry.ClockInfo clockInfo = (ClockRegistry.ClockInfo) clockRegistry.availableClocks.get(clockId);
            String string2 = null;
            if (Intrinsics.areEqual(clockInfo != null ? clockInfo.getManager() : null, pluginLifecycleManager)) {
                clockInfo.setProvider(null);
                ClockRegistry.access$onUnloaded(clockRegistry, clockInfo);
            } else {
                Logger logger = clockRegistry.logger;
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, new ClockRegistry$$ExternalSyntheticLambda1(8), null);
                logMessageObtain.setStr1(clockId);
                if (clockInfo != null && (manager = clockInfo.getManager()) != null && (string = manager.toString()) != null) {
                    string2 = string;
                } else if (clockInfo != null && (provider = clockInfo.getProvider()) != null) {
                    string2 = provider.toString();
                }
                logMessageObtain.setStr2(string2);
                logMessageObtain.setStr3(pluginLifecycleManager.toString());
                logger.getBuffer().commit(logMessageObtain);
            }
        }
        clockRegistry.verifyLoadedProviders();
    }
}
