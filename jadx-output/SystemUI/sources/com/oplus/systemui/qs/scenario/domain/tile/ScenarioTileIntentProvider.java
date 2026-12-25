package com.oplus.systemui.qs.scenario.domain.tile;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileIntentActionInfo;
import com.oplus.zoomwindow.OplusZoomWindowManager;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileIntentProvider implements ScenarioTileActionProvider {
    public static final Companion Companion = new Companion();
    private static final String START_TYPE = "startType";
    private static final String TAG = "ScenarioTileIntentProvider";
    private final Context context;
    private final ScenarioTileIntentActionInfo intentInfo;
    private final SelectedUserInteractor selectedUserInteractor;
    private String validPackage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ScenarioTileIntentProviderFactory {
        ScenarioTileIntentProvider create(ScenarioTileIntentActionInfo scenarioTileIntentActionInfo);
    }

    public ScenarioTileIntentProvider(ScenarioTileIntentActionInfo scenarioTileIntentActionInfo, Context context, SelectedUserInteractor selectedUserInteractor) {
        this.intentInfo = scenarioTileIntentActionInfo;
        this.context = context;
        this.selectedUserInteractor = selectedUserInteractor;
    }

    private final String getValidPackage() {
        if (this.validPackage == null) {
            List<String> packages = this.intentInfo.getPackages();
            String str = null;
            if (packages != null) {
                for (String str2 : packages) {
                    if (AppInfoUtil.isPackageInstalled(this.context, str2)) {
                        str = str2;
                    }
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Collection contains no element matching the predicate.");
                return null;
            }
            this.validPackage = str;
        }
        return this.validPackage;
    }

    public final Intent getIntent(String str) {
        Integer intOrNull;
        ComponentName componentNameUnflattenFromString;
        Intent intent = new Intent();
        String action = this.intentInfo.getAction();
        if (action != null) {
            intent.setAction(action);
        }
        String component = this.intentInfo.getComponent();
        if (component != null && (componentNameUnflattenFromString = ComponentName.unflattenFromString(component)) != null) {
            intent.setComponent(componentNameUnflattenFromString);
        }
        String data = this.intentInfo.getData();
        if (data != null) {
            intent.setData(Uri.parse(data));
        }
        List<String> category = this.intentInfo.getCategory();
        if (category != null) {
            Iterator<T> it = category.iterator();
            while (it.hasNext()) {
                intent.addCategory((String) it.next());
            }
        }
        Map<String, String> extras = this.intentInfo.getExtras();
        if (extras != null) {
            for (Map.Entry<String, String> entry : extras.entrySet()) {
                intent.putExtra(entry.getKey(), entry.getValue());
            }
        }
        intent.putExtra(START_TYPE, str);
        String flags = this.intentInfo.getFlags();
        if (flags != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(flags)) != null) {
            intent.addFlags(intOrNull.intValue());
        }
        String validPackage = getValidPackage();
        if (validPackage != null) {
            intent.setPackage(validPackage);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "ScenarioTileIntentProvider-->".concat("getIntent: intentInfo = " + this.intentInfo));
        }
        return intent;
    }

    public final boolean isActivity() {
        return this.intentInfo.isActivity;
    }

    public final boolean isSupportZoomWindow() {
        Object objM10817constructorimpl;
        try {
            int selectedUserId = this.selectedUserInteractor.getSelectedUserId();
            String validPackage = getValidPackage();
            boolean zIsSupportZoomMode = validPackage != null ? OplusZoomWindowManager.getInstance().isSupportZoomMode(validPackage, selectedUserId, this.context.getPackageName(), (Bundle) null) : false;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "ScenarioTileIntentProvider-->".concat("isSupportZoomWindow: result = " + zIsSupportZoomMode));
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(zIsSupportZoomMode));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.w$default(LogUtil.TAG_QS, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("isSupportZoomWindow: error = ", thM10818exceptionOrNullimpl), null, 8);
        }
        Boolean bool = Boolean.FALSE;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bool;
        }
        return ((Boolean) objM10817constructorimpl).booleanValue();
    }

    public final boolean openByZoonWindow() {
        return Intrinsics.areEqual(this.intentInfo.getOpenByZoomWindow(), Boolean.TRUE);
    }
}
