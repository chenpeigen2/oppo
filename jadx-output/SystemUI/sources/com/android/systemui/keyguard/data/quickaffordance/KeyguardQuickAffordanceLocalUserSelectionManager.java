package com.android.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.UserHandle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.backup.BackupHelper;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardQuickAffordanceLocalUserSelectionManager implements KeyguardQuickAffordanceSelectionManager {
    private static final String AFFORDANCE_DELIMITER = ",";
    public static final Companion Companion = new Companion();
    public static final String FILE_NAME = "quick_affordance_selections";
    private static final String KEY_PREFIX_SLOT = "slot_";
    private static final String SLOT_AFFORDANCES_DELIMITER = ":";
    private static final String TAG = "KeyguardQuickAffordancePrimaryUserSelectionManager";
    private final Flow backupRestorationEvents;
    private final Context context;
    private final Lazy defaults$delegate;
    private final Flow selections;
    private SharedPreferences sharedPrefs = instantiateSharedPrefs();
    private final UserFileManager userFileManager;
    private final Flow userId;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public static Map $r8$lambda$Rxj1yAH5lJkCztaFTN0jG9peo2g(KeyguardQuickAffordanceLocalUserSelectionManager keyguardQuickAffordanceLocalUserSelectionManager) throws Resources.NotFoundException {
        String[] stringArray = keyguardQuickAffordanceLocalUserSelectionManager.context.getResources().getStringArray(R.array.config_keyguardQuickAffordanceDefaults);
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(stringArray.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (String str : stringArray) {
            str.getClass();
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{":"}, 0, 6);
            if (listSplit$default.size() != 2) {
                Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                return null;
            }
            Pair pair = TuplesKt.to((String) listSplit$default.get(0), StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{","}, 0, 6));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public KeyguardQuickAffordanceLocalUserSelectionManager(Context context, UserFileManager userFileManager, UserTracker userTracker, BroadcastDispatcher broadcastDispatcher) {
        this.context = context;
        this.userFileManager = userFileManager;
        this.userTracker = userTracker;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new KeyguardQuickAffordanceLocalUserSelectionManager$userId$1(this, null));
        this.userId = flowConflatedCallbackFlow;
        KeyguardQuickAffordanceLocalUserSelectionManager$$ExternalSyntheticLambda0 keyguardQuickAffordanceLocalUserSelectionManager$$ExternalSyntheticLambda0 = new KeyguardQuickAffordanceLocalUserSelectionManager$$ExternalSyntheticLambda0();
        keyguardQuickAffordanceLocalUserSelectionManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.defaults$delegate = LazyKt__LazyJVMKt.lazy(keyguardQuickAffordanceLocalUserSelectionManager$$ExternalSyntheticLambda0);
        Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter(BackupHelper.ACTION_RESTORE_FINISHED), (UserHandle) null, 4, "com.android.systemui.permission.SELF", 2);
        this.backupRestorationEvents = flowBroadcastFlow$default;
        this.selections = FlowKt.transformLatest(FlowKt.combine(flowConflatedCallbackFlow, FlowKt.onStart(flowBroadcastFlow$default, new KeyguardQuickAffordanceLocalUserSelectionManager$selections$1(2, null)), new KeyguardQuickAffordanceLocalUserSelectionManager$selections$2(3, null)), new KeyguardQuickAffordanceLocalUserSelectionManager$special$$inlined$flatMapLatest$1(this, null));
    }

    private final Map<String, List<String>> getDefaults() {
        return (Map) this.defaults$delegate.getValue();
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager
    public final void clearSelections() {
        this.sharedPrefs.edit().clear().apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0162  */
    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getSelections() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager.getSelections():java.util.Map");
    }

    public final SharedPreferences instantiateSharedPrefs() {
        return this.userFileManager.getSharedPreferences("quick_affordance_selections", 0, this.userTracker.getUserId());
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager
    public void setSelections(String str, List<String> list) {
        this.sharedPrefs.edit().putString(FileProvider$$ExternalSyntheticOutline0.m(KEY_PREFIX_SLOT, str), CollectionsKt___CollectionsKt.joinToString$default(list, ",", null, null, null, 62)).apply();
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager
    /* renamed from: getSelections, reason: collision with other method in class */
    public Flow mo5956getSelections() {
        return this.selections;
    }
}
