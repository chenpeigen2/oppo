package com.android.systemui.deviceentry.data.repository;

import android.content.res.Resources;
import android.os.Build;
import android.os.PowerManager;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.util.settings.GlobalSettings;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.stream.Collectors;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FaceWakeUpTriggersConfigImpl implements Dumpable, FaceWakeUpTriggersConfig {
    private final Set<Integer> defaultTriggerFaceAuthOnWakeUpFrom;
    private final Set<Integer> triggerFaceAuthOnWakeUpFrom;
    private final Set<WakeSleepReason> wakeSleepReasonsToTriggerFaceAuth;

    public FaceWakeUpTriggersConfigImpl(Resources resources, GlobalSettings globalSettings, DumpManager dumpManager) {
        String string;
        Set<Integer> set;
        Set<Integer> set2 = ArraysKt___ArraysKt.toSet(resources.getIntArray(R.array.config_face_auth_wake_up_triggers));
        this.defaultTriggerFaceAuthOnWakeUpFrom = set2;
        if (Build.IS_DEBUGGABLE && (string = globalSettings.getString("face_wake_triggers")) != null && (set = (Set) StringsKt__StringsKt.split$default(string, new String[]{"|"}, 0, 6).stream().map(FaceWakeUpTriggersConfigImpl$processStringArray$1$1.INSTANCE).collect(Collectors.toSet())) != null) {
            set2 = set;
        }
        this.triggerFaceAuthOnWakeUpFrom = set2;
        Set<Integer> set3 = set2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set3, 10));
        Iterator<T> it = set3.iterator();
        while (it.hasNext()) {
            arrayList.add(WakeSleepReason.Companion.fromPowerManagerWakeReason(((Number) it.next()).intValue()));
        }
        this.wakeSleepReasonsToTriggerFaceAuth = CollectionsKt___CollectionsKt.toSet(arrayList);
        dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("FaceWakeUpTriggers:");
        Iterator<Integer> it = this.triggerFaceAuthOnWakeUpFrom.iterator();
        while (it.hasNext()) {
            ActionReceiver$$ExternalSyntheticOutline1.m("    ", PowerManager.wakeReasonToString(it.next().intValue()), printWriter);
        }
    }

    @Override // com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfig
    public boolean shouldTriggerFaceAuthOnWakeUpFrom(WakeSleepReason wakeSleepReason) {
        return this.wakeSleepReasonsToTriggerFaceAuth.contains(wakeSleepReason);
    }
}
