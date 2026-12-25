package com.android.systemui.recordissue;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.os.Handler;
import com.android.systemui.R;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.traceur.PresetTraceConfigs;
import com.android.traceur.TraceConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IssueRecordingState {
    private static final String HAS_APPROVED_SCREEN_RECORDING = "HasApprovedScreenRecord";
    public static final String KEY_ISSUE_TYPE_INDEX = "key_issueTypeIndex";
    private static final String KEY_ONGOING_ISSUE_RECORDING = "issueRecordingOngoing";
    private static final String KEY_RECORD_SCREEN = "key_recordScreen";
    private static final String KEY_TAG_TITLES = "key_tagTitles";
    private static final String KEY_TAKE_BUG_REPORT = "key_takeBugReport";
    public static final String TAG_TITLE_DELIMITER = ": ";
    private final GlobalSettings globalSettings;
    public boolean isRecording;
    private final ContentObserver onRecordingChangeListener;
    private final ContentResolver resolver;
    private final UserFileManager userFileManager;
    private final UserTracker userTracker;
    public static final Companion Companion = new Companion();
    private static final LinkedHashMap<Integer, TraceConfig> ALL_ISSUE_TYPES = MapsKt__MapsKt.linkedMapOf(new Pair(Integer.valueOf(R.string.performance), PresetTraceConfigs.getPerformanceConfig()), new Pair(Integer.valueOf(R.string.user_interface), PresetTraceConfigs.getUiConfig()), new Pair(Integer.valueOf(R.string.battery), PresetTraceConfigs.getBatteryConfig()), new Pair(Integer.valueOf(R.string.thermal), PresetTraceConfigs.getThermalConfig()), new Pair(Integer.valueOf(R.string.custom), null));
    private final CustomTraceState customTraceState = new CustomTraceState(getPrefs());
    private final CopyOnWriteArrayList<Runnable> listeners = new CopyOnWriteArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final LinkedHashMap<Integer, TraceConfig> getALL_ISSUE_TYPES() {
            return IssueRecordingState.ALL_ISSUE_TYPES;
        }
    }

    public IssueRecordingState(UserTracker userTracker, UserFileManager userFileManager, final Handler handler, ContentResolver contentResolver, GlobalSettings globalSettings) {
        this.userTracker = userTracker;
        this.userFileManager = userFileManager;
        this.resolver = contentResolver;
        this.globalSettings = globalSettings;
        this.onRecordingChangeListener = new ContentObserver(handler) { // from class: com.android.systemui.recordissue.IssueRecordingState$onRecordingChangeListener$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                IssueRecordingState issueRecordingState = this;
                issueRecordingState.setRecording(issueRecordingState.globalSettings.getInt("issueRecordingOngoing", 0) == 1);
                Iterator it = this.listeners.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        };
    }

    private final int getIssueTypeIndex() {
        return getPrefs().getInt(KEY_ISSUE_TYPE_INDEX, -1);
    }

    public static /* synthetic */ void getOnRecordingChangeListener$annotations() {
    }

    private final SharedPreferences getPrefs() {
        return this.userFileManager.getSharedPreferences("record_issue", 0, this.userTracker.getUserId());
    }

    private final void setHasUserApprovedScreenRecording(boolean z) {
        getPrefs().edit().putBoolean(HAS_APPROVED_SCREEN_RECORDING, z).apply();
    }

    private final void setIssueTypeIndex(int i) {
        getPrefs().edit().putInt(KEY_ISSUE_TYPE_INDEX, i).apply();
    }

    @SuppressLint({"RegisterContentObserverViaContentResolver"})
    public final void addListener(Runnable runnable) {
        if (this.listeners.isEmpty()) {
            this.resolver.registerContentObserver(this.globalSettings.getUriFor(KEY_ONGOING_ISSUE_RECORDING), false, this.onRecordingChangeListener);
        }
        this.listeners.add(runnable);
    }

    public final CustomTraceState getCustomTraceState() {
        return this.customTraceState;
    }

    public final boolean getHasUserApprovedScreenRecording() {
        return getPrefs().getBoolean(HAS_APPROVED_SCREEN_RECORDING, false);
    }

    public final int getIssueTypeRes() {
        if (getIssueTypeIndex() == -1) {
            return -1;
        }
        return CollectionsKt___CollectionsKt.toIntArray(ALL_ISSUE_TYPES.keySet())[getIssueTypeIndex()];
    }

    public final ContentObserver getOnRecordingChangeListener() {
        return this.onRecordingChangeListener;
    }

    public final boolean getRecordScreen() {
        return getPrefs().getBoolean(KEY_RECORD_SCREEN, false);
    }

    public final Set<String> getTagTitles() {
        Set<String> stringSet = getPrefs().getStringSet(KEY_TAG_TITLES, SetsKt__SetsKt.emptySet());
        return stringSet == null ? SetsKt__SetsKt.emptySet() : stringSet;
    }

    public final boolean getTakeBugreport() {
        return getPrefs().getBoolean(KEY_TAKE_BUG_REPORT, false);
    }

    public final TraceConfig getTraceConfig() {
        TraceConfig traceConfig = ALL_ISSUE_TYPES.get(Integer.valueOf(getIssueTypeRes()));
        return traceConfig == null ? this.customTraceState.getTraceConfig() : traceConfig;
    }

    public final void markUserApprovalForScreenRecording() {
        setHasUserApprovedScreenRecording(true);
    }

    @SuppressLint({"RegisterContentObserverViaContentResolver"})
    public final void removeListener(Runnable runnable) {
        this.listeners.remove(runnable);
        if (this.listeners.isEmpty()) {
            this.resolver.unregisterContentObserver(this.onRecordingChangeListener);
        }
    }

    public final void setIssueTypeRes(int i) {
        setIssueTypeIndex(ArraysKt___ArraysKt.indexOf(CollectionsKt___CollectionsKt.toIntArray(ALL_ISSUE_TYPES.keySet()), i));
    }

    public final void setRecordScreen(boolean z) {
        getPrefs().edit().putBoolean(KEY_RECORD_SCREEN, z).apply();
    }

    public final void setRecording(boolean z) {
        this.globalSettings.putInt(KEY_ONGOING_ISSUE_RECORDING, z ? 1 : 0);
        this.isRecording = z;
    }

    public final void setTagTitles(Set<String> set) {
        getPrefs().edit().putStringSet(KEY_TAG_TITLES, set).apply();
    }

    public final void setTakeBugreport(boolean z) {
        getPrefs().edit().putBoolean(KEY_TAKE_BUG_REPORT, z).apply();
    }
}
