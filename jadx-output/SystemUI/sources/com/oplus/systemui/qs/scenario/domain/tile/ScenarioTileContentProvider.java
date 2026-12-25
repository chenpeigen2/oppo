package com.oplus.systemui.qs.scenario.domain.tile;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileProviderActionInfo;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.TileHandlerThread;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileContentProvider implements ScenarioTileActionProvider.ScenarioTileStateWriteProvider, ScenarioTileActionProvider.ScenarioTileStateReadProvider, ScenarioTileActionProvider {
    public static final Companion Companion = new Companion();
    private static final String KEY_TIP = "scenarioTip";
    private static final String TAG = "ScenarioTileContentProvider";
    private final MutableStateFlow _tileState;
    private final Context context;
    private final Handler handler;
    public boolean isListening;
    private final ScenarioTileContentProvider$observer$1 observer;
    private final ScenarioTileProviderActionInfo providerInfo;
    private final StateFlow tileState;
    private final Uri uri;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ScenarioTileContentProviderFactory {
        ScenarioTileContentProvider create(ScenarioTileProviderActionInfo scenarioTileProviderActionInfo);
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileContentProvider$observer$1] */
    public ScenarioTileContentProvider(ScenarioTileProviderActionInfo scenarioTileProviderActionInfo, Context context) {
        this.providerInfo = scenarioTileProviderActionInfo;
        this.context = context;
        final Handler handler = new Handler(TileHandlerThread.Companion.getInstance().getLooper());
        this.handler = handler;
        this.uri = Uri.parse(scenarioTileProviderActionInfo.getUri());
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow("");
        this._tileState = MutableStateFlow;
        this.tileState = FlowKt.asStateFlow(MutableStateFlow);
        this.observer = new ContentObserver(handler) { // from class: com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileContentProvider$observer$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri, int i) {
                super.onChange(z, uri, i);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "ScenarioTileContentProvider-->".concat("onChange: selfChange = " + z + ", uri = " + uri));
                }
                if (z) {
                    return;
                }
                this.this$0.queryTileState();
            }
        };
    }

    @Override // com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider.ScenarioTileStateReadProvider
    public StateFlow getTileState() {
        return this.tileState;
    }

    @Override // com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider.ScenarioTileStateReadProvider
    public final boolean isActive() {
        return Intrinsics.areEqual(getTileState().getValue(), this.providerInfo.getOn()) || Intrinsics.areEqual(getTileState().getValue(), this.providerInfo.getInoperable());
    }

    @Override // com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider.ScenarioTileStateReadProvider
    public final boolean isInoperable() {
        return Intrinsics.areEqual(getTileState().getValue(), this.providerInfo.getInoperable());
    }

    @Override // com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider.ScenarioTileStateReadProvider
    public final boolean isUnavailable() {
        return Intrinsics.areEqual(getTileState().getValue(), this.providerInfo.getUnavailable());
    }

    public final void queryTileState() {
        Object objM10817constructorimpl;
        String string;
        try {
            Cursor cursorQuery = this.context.getContentResolver().query(this.uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        int columnIndex = cursorQuery.getColumnIndex(this.providerInfo.getKey());
                        string = cursorQuery.isNull(columnIndex) ? null : cursorQuery.getString(columnIndex);
                        if (string == null) {
                            string = "";
                        }
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                            Log.d("SystemUi--QuickSettings", "ScenarioTileContentProvider-->".concat("queryTileState: state = " + ((Object) string)));
                        }
                    } else {
                        string = null;
                    }
                    CloseableKt.closeFinally(cursorQuery, null);
                } finally {
                }
            } else {
                string = null;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(string);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.w$default(LogUtil.TAG_QS, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("queryTileState: e = ", thM10818exceptionOrNullimpl), null, 8);
        }
        String str = (String) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
        this._tileState.setValue(str != null ? str : "");
    }

    @Override // com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider.ScenarioTileStateReadProvider
    public void setListening(boolean z) {
        Object objM10817constructorimpl;
        if (this.isListening != z) {
            ScenarioTileContentProvider$observer$1 scenarioTileContentProvider$observer$1 = this.observer;
            if (z) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "ScenarioTileContentProvider-->".concat("registerContentObserver: " + this.uri));
                }
                try {
                    this.context.getContentResolver().registerContentObserver(this.uri, false, scenarioTileContentProvider$observer$1);
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    LogUtil.w$default(LogUtil.TAG_QS, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("registerContentObserver: error = ", thM10818exceptionOrNullimpl), null, 8);
                }
                queryTileState();
            } else {
                unregisterContentObserver(scenarioTileContentProvider$observer$1);
            }
            this.isListening = z;
        }
    }

    @Override // com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider.ScenarioTileStateWriteProvider
    public String switchTileState(boolean z, boolean z2, boolean z3) {
        String inoperable;
        if (z2) {
            inoperable = this.providerInfo.getUnavailable();
        } else {
            ScenarioTileProviderActionInfo scenarioTileProviderActionInfo = this.providerInfo;
            inoperable = z3 ? scenarioTileProviderActionInfo.getInoperable() : z ? scenarioTileProviderActionInfo.getOn() : scenarioTileProviderActionInfo.getOff();
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString(this.providerInfo.getKey(), inoperable);
            Map<String, String> extras = this.providerInfo.getExtras();
            if (extras != null) {
                for (Map.Entry<String, String> entry : extras.entrySet()) {
                    bundle.putString(entry.getKey(), entry.getValue());
                }
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                String str = LogUtil.TAG + LogUtil.TAG_QS;
                StringBuilder sb = new StringBuilder();
                sb.append(TAG);
                sb.append(LogUtil.SEPARATOR);
                sb.append("switchTileState: state = " + inoperable + ", providerInfo = " + this.providerInfo);
                Log.d(str, sb.toString());
            }
            ContentResolver contentResolver = this.context.getContentResolver();
            Bundle bundleCall = contentResolver != null ? contentResolver.call(this.uri, this.providerInfo.getMethod(), this.providerInfo.getArgs(), bundle) : null;
            if (bundleCall != null) {
                return bundleCall.getString(KEY_TIP);
            }
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM != null) {
                LogUtil.w$default(LogUtil.TAG_QS, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("switchTileState: e = ", thM), null, 8);
            }
        }
        return null;
    }

    public final void unregisterContentObserver(ContentObserver contentObserver) {
        Object objM10817constructorimpl;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "ScenarioTileContentProvider-->unregisterContentObserver: ");
        }
        try {
            this.context.getContentResolver().unregisterContentObserver(contentObserver);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.w$default(LogUtil.TAG_QS, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("unregisterContentObserver: error = ", thM10818exceptionOrNullimpl), null, 8);
        }
    }
}
