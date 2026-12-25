package com.android.systemui.keyguard.data.repository;

import android.content.Context;
import android.content.res.Resources;
import android.os.UserHandle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLegacySettingSyncer;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceRemoteUserSelectionManager;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager;
import com.android.systemui.keyguard.shared.model.KeyguardSlotPickerRepresentation;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.customization.data.content.CustomizationProviderContract;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardQuickAffordanceRepository extends FlowDumperImpl {
    public static final Companion Companion = new Companion();
    private static final String SLOT_CONFIG_DELIMITER = ":";
    private static final String TAG = "KeyguardQuickAffordanceRepository";
    private final Context appContext;
    private final Map<String, KeyguardQuickAffordanceConfig> configsByAffordanceId;
    private final MutableStateFlow launchingAffordance;
    private final KeyguardQuickAffordanceLocalUserSelectionManager localUserSelectionManager;
    private final KeyguardQuickAffordanceRemoteUserSelectionManager remoteUserSelectionManager;
    private final CoroutineScope scope;
    private final StateFlow selectionManager;
    private final StateFlow selections;
    private final Flow userId;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Dumpster implements Dumpable {
        public /* synthetic */ KeyguardQuickAffordanceRepository this$0;

        @Override // com.android.systemui.Dumpable
        public void dump(PrintWriter printWriter, String[] strArr) throws Resources.NotFoundException {
            KeyguardQuickAffordanceRepository keyguardQuickAffordanceRepository = this.this$0;
            List<KeyguardSlotPickerRepresentation> slotPickerRepresentations = keyguardQuickAffordanceRepository.getSlotPickerRepresentations();
            Map<String, List<String>> currentSelections = keyguardQuickAffordanceRepository.getCurrentSelections();
            printWriter.println("Slots & selections:");
            for (KeyguardSlotPickerRepresentation keyguardSlotPickerRepresentation : slotPickerRepresentations) {
                String id = keyguardSlotPickerRepresentation.getId();
                int maxSelectedAffordances = keyguardSlotPickerRepresentation.getMaxSelectedAffordances();
                List<String> list = currentSelections.get(id);
                List<String> list2 = list;
                printWriter.println("    " + id + ((list2 == null || list2.isEmpty()) ? " is empty" : FileProvider$$ExternalSyntheticOutline0.m(IssueRecordingState.TAG_TITLE_DELIMITER, CollectionsKt___CollectionsKt.joinToString$default(list, ", ", null, null, null, 62))) + " (capacity = " + maxSelectedAffordances + ")");
            }
            printWriter.println("Available affordances on device:");
            for (KeyguardQuickAffordanceConfig keyguardQuickAffordanceConfig : keyguardQuickAffordanceRepository.configsByAffordanceId.values()) {
                printWriter.println(CarZone$$ExternalSyntheticOutline0.m("    ", keyguardQuickAffordanceConfig.getKey(), " (\"", keyguardQuickAffordanceConfig.pickerName(), "\")"));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository$getAffordancePickerRepresentations$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyguardQuickAffordanceRepository.this.getAffordancePickerRepresentations(this);
        }
    }

    public KeyguardQuickAffordanceRepository(Context context, CoroutineScope coroutineScope, KeyguardQuickAffordanceLocalUserSelectionManager keyguardQuickAffordanceLocalUserSelectionManager, KeyguardQuickAffordanceRemoteUserSelectionManager keyguardQuickAffordanceRemoteUserSelectionManager, UserTracker userTracker, KeyguardQuickAffordanceLegacySettingSyncer keyguardQuickAffordanceLegacySettingSyncer, Set<KeyguardQuickAffordanceConfig> set, DumpManager dumpManager, UserHandle userHandle) {
        super(dumpManager, null);
        this.appContext = context;
        this.scope = coroutineScope;
        this.localUserSelectionManager = keyguardQuickAffordanceLocalUserSelectionManager;
        this.remoteUserSelectionManager = keyguardQuickAffordanceRemoteUserSelectionManager;
        this.userTracker = userTracker;
        this.launchingAffordance = (MutableStateFlow) dumpValue(StateFlowKt.MutableStateFlow(Boolean.FALSE), "launchingAffordance");
        Set<KeyguardQuickAffordanceConfig> set2 = set;
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity < 16 ? 16 : iMapCapacity);
        for (Object obj : set2) {
            linkedHashMap.put(((KeyguardQuickAffordanceConfig) obj).getKey(), obj);
        }
        this.configsByAffordanceId = linkedHashMap;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new KeyguardQuickAffordanceRepository$userId$1(this, null));
        this.userId = flowConflatedCallbackFlow;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(flowConflatedCallbackFlow);
        KeyguardQuickAffordanceRepository$special$$inlined$map$1 keyguardQuickAffordanceRepository$special$$inlined$map$1 = new KeyguardQuickAffordanceRepository$special$$inlined$map$1();
        keyguardQuickAffordanceRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        keyguardQuickAffordanceRepository$special$$inlined$map$1.$userHandle$inlined = userHandle;
        keyguardQuickAffordanceRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        CoroutineScope coroutineScope2 = this.scope;
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(keyguardQuickAffordanceRepository$special$$inlined$map$1, coroutineScope2, companion.getEagerly(), this.localUserSelectionManager);
        this.selectionManager = stateFlowStateIn;
        this.selections = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn, new KeyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1(set, null)), this.scope, companion.getEagerly(), MapsKt__MapsKt.emptyMap());
        keyguardQuickAffordanceLegacySettingSyncer.startOplusSync();
        Dumpster dumpster = new Dumpster();
        dumpster.this$0 = this;
        VarHandle.storeStoreFence();
        dumpManager.registerNormalDumpable("KeyguardQuickAffordances", dumpster);
    }

    public final void clearSelections() {
        ((KeyguardQuickAffordanceSelectionManager) this.selectionManager.getValue()).clearSelections();
        this.appContext.getContentResolver().notifyChange(CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.INSTANCE.getURI(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00b9 -> B:24:0x00ba). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getAffordancePickerRepresentations(kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository.getAffordancePickerRepresentations(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final KeyguardQuickAffordanceConfig getConfig(String str) {
        return this.configsByAffordanceId.get(str);
    }

    public final List<KeyguardQuickAffordanceConfig> getCurrentSelections(String str) {
        List<String> orDefault = ((KeyguardQuickAffordanceSelectionManager) this.selectionManager.getValue()).getSelections().getOrDefault(str, CollectionsKt__CollectionsKt.emptyList());
        Collection<KeyguardQuickAffordanceConfig> collectionValues = this.configsByAffordanceId.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (orDefault.contains(((KeyguardQuickAffordanceConfig) obj).getKey())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final MutableStateFlow getLaunchingAffordance() {
        return this.launchingAffordance;
    }

    public final StateFlow getSelections() {
        return this.selections;
    }

    public final List<KeyguardSlotPickerRepresentation> getSlotPickerRepresentations() throws Resources.NotFoundException {
        String[] stringArray = this.appContext.getResources().getStringArray(R.array.config_keyguardQuickAffordanceSlots);
        if (ListPopupWindow$$ExternalSyntheticOutline0.m(this.appContext) == 1) {
            ArraysKt___ArraysKt.reverse(stringArray);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            str.getClass();
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{":"}, 0, 6);
            if (listSplit$default.size() != 2) {
                Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                return null;
            }
            Pair pair = TuplesKt.to((String) listSplit$default.get(0), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1))));
            String str2 = (String) pair.component1();
            int iIntValue = ((Number) pair.component2()).intValue();
            if (linkedHashSet.contains(str2)) {
                Path$$ExternalSyntheticBUOutline0.m((Object) Bundler$$ExternalSyntheticOutline0.m("Duplicate slot \"", str2, "\"!"));
                return null;
            }
            linkedHashSet.add(str2);
            arrayList.add(new KeyguardSlotPickerRepresentation(str2, iIntValue));
        }
        return arrayList;
    }

    public final void setSelections(String str, List<String> list) {
        ((KeyguardQuickAffordanceSelectionManager) this.selectionManager.getValue()).setSelections(str, list);
        this.appContext.getContentResolver().notifyChange(CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.INSTANCE.getURI(), null);
    }

    public final Map<String, List<String>> getCurrentSelections() {
        return ((KeyguardQuickAffordanceSelectionManager) this.selectionManager.getValue()).getSelections();
    }
}
