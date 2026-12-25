package com.oplus.systemui.statusbar.phone.policy;

import android.util.Log;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.PolicyObserver;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPolicyObserver extends PolicyObserver implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusPolicyObserver";
    private final DumpManager dumpManager;
    private Lazy satellitePolicy;
    private final Set<String> policyBlockSet = new LinkedHashSet();
    private final List<IconBlockPolicy> policies = new ArrayList();
    private final List<PolicyObserver.IconBlockCallback> callbacks = new ArrayList();
    private final CopyOnWriteArrayList<String> blockList = new CopyOnWriteArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusPolicyObserver(DumpManager dumpManager) {
        this.dumpManager = dumpManager;
    }

    @Override // com.android.systemui.statusbar.policy.PolicyObserver
    public void addCallback(PolicyObserver.IconBlockCallback iconBlockCallback) {
        if (this.callbacks.contains(iconBlockCallback)) {
            return;
        }
        this.callbacks.add(iconBlockCallback);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("OplusPolicyObserver:");
        printWriter.println("  policyBlockSet: " + this.policyBlockSet);
        printWriter.println("  callbacks: " + this.callbacks);
        Iterator<T> it = this.policies.iterator();
        while (it.hasNext()) {
            ((IconBlockPolicy) it.next()).dump(printWriter, strArr);
        }
    }

    @Override // com.android.systemui.statusbar.policy.PolicyObserver
    public List<String> getBlockList() {
        return CollectionsKt___CollectionsKt.toList(this.policyBlockSet);
    }

    public final Lazy getSatellitePolicy() {
        return this.satellitePolicy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void init() {
        Lazy lazy = this.satellitePolicy;
        if (lazy != null) {
            this.policies.add(lazy.get());
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.policies.size(), "init size: ", "OplusPolicyObserver-->", "SystemUi--Statusbar");
        }
        Iterator<T> it = this.policies.iterator();
        while (it.hasNext()) {
            ((SatellitePolicy) ((IconBlockPolicy) it.next())).init();
        }
        this.dumpManager.registerDumpable(this);
    }

    public final void notifyChanged() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = this.policies.iterator();
        while (it.hasNext()) {
            linkedHashSet.addAll(((IconBlockPolicy) it.next()).getBlockList());
        }
        if (this.policyBlockSet.size() == linkedHashSet.size() && this.policyBlockSet.containsAll(linkedHashSet)) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "OplusPolicyObserver-->".concat("notifyChanged: " + this.policyBlockSet + " -> " + linkedHashSet));
        }
        this.policyBlockSet.clear();
        this.policyBlockSet.addAll(linkedHashSet);
        this.blockList.clear();
        this.blockList.addAll(this.policyBlockSet);
        Iterator it2 = CollectionsKt___CollectionsKt.toList(this.callbacks).iterator();
        while (it2.hasNext()) {
            ((PolicyObserver.IconBlockCallback) it2.next()).onChanged(this.blockList);
        }
    }

    @Override // com.android.systemui.statusbar.policy.PolicyObserver
    public void removeCallback(PolicyObserver.IconBlockCallback iconBlockCallback) {
        this.callbacks.remove(iconBlockCallback);
    }

    public final void setSatellitePolicy(Lazy lazy) {
        this.satellitePolicy = lazy;
    }
}
