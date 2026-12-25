package com.android.systemui.statusbar.policy.ui.dialog.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.service.notification.SystemZenRules;
import android.service.notification.ZenModeConfig;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.settingslib.notification.modes.ZenModeDescriptions;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogEventLogger;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ModesDialogViewModel {
    private final CoroutineDispatcher bgDispatcher;
    private final Context context;
    private final ModesDialogDelegate dialogDelegate;
    private final ModesDialogEventLogger dialogEventLogger;
    private final Flow tiles;
    private final Flow visibleModes;
    private final ZenModeDescriptions zenModeDescriptions;
    private final ZenModeInteractor zenModeInteractor;

    public ModesDialogViewModel(Context context, ZenModeInteractor zenModeInteractor, CoroutineDispatcher coroutineDispatcher, ModesDialogDelegate modesDialogDelegate, ModesDialogEventLogger modesDialogEventLogger) {
        this.context = context;
        this.zenModeInteractor = zenModeInteractor;
        this.bgDispatcher = coroutineDispatcher;
        this.dialogDelegate = modesDialogDelegate;
        this.dialogEventLogger = modesDialogEventLogger;
        this.zenModeDescriptions = new ZenModeDescriptions(context);
        Flow flowScan = FlowKt.scan(zenModeInteractor.getModes(), CollectionsKt__CollectionsKt.emptyList(), new ModesDialogViewModel$visibleModes$1(3, null));
        this.visibleModes = flowScan;
        ModesDialogViewModel$special$$inlined$map$1 modesDialogViewModel$special$$inlined$map$1 = new ModesDialogViewModel$special$$inlined$map$1();
        modesDialogViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowScan;
        modesDialogViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.tiles = FlowKt.flowOn(modesDialogViewModel$special$$inlined$map$1, coroutineDispatcher);
    }

    public static final String access$getTileSubtext(ModesDialogViewModel modesDialogViewModel, ZenMode zenMode) {
        String modeDescription = modesDialogViewModel.getModeDescription(zenMode, false);
        if (!zenMode.isActive()) {
            return modeDescription == null ? modesDialogViewModel.context.getString(R.string.zen_mode_off) : modeDescription;
        }
        Context context = modesDialogViewModel.context;
        if (modeDescription != null) {
            String string = context.getString(R.string.zen_mode_on_with_details, modeDescription);
            string.getClass();
            return string;
        }
        String string2 = context.getString(R.string.zen_mode_on);
        string2.getClass();
        return string2;
    }

    public static final void access$openSettings(ModesDialogViewModel modesDialogViewModel, ZenMode zenMode) {
        modesDialogViewModel.dialogEventLogger.logModeSettings(zenMode);
        modesDialogViewModel.dialogDelegate.launchFromDialog(new Intent("android.settings.AUTOMATIC_ZEN_RULE_SETTINGS").putExtra("android.provider.extra.AUTOMATIC_ZEN_RULE_ID", zenMode.getId()));
    }

    public final CoroutineDispatcher getBgDispatcher() {
        return this.bgDispatcher;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getModeDescription(ZenMode zenMode, boolean z) {
        String string;
        ZenModeConfig.ScheduleInfo scheduleInfoTryParseScheduleConditionId;
        String daysOfWeekFull;
        if (!zenMode.mRule.isEnabled()) {
            return this.context.getResources().getString(R.string.zen_mode_set_up);
        }
        if (!zenMode.mRule.isManualInvocationAllowed() && !zenMode.isActive()) {
            return this.context.getResources().getString(R.string.zen_mode_no_manual_invocation);
        }
        ZenModeDescriptions zenModeDescriptions = this.zenModeDescriptions;
        if (!z) {
            return zenModeDescriptions.getTriggerDescription(zenMode);
        }
        zenModeDescriptions.getClass();
        if (!"android".equals(zenMode.mRule.getPackageName()) || zenMode.getType() != 1 || (scheduleInfoTryParseScheduleConditionId = ZenModeConfig.tryParseScheduleConditionId(zenMode.getRule().getConditionId())) == null || (daysOfWeekFull = SystemZenRules.getDaysOfWeekFull(zenModeDescriptions.mContext, scheduleInfoTryParseScheduleConditionId)) == null) {
            string = null;
        } else {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(daysOfWeekFull, ", ");
            sbM16m.append(SystemZenRules.getTimeSummary(zenModeDescriptions.mContext, scheduleInfoTryParseScheduleConditionId));
            string = sbM16m.toString();
        }
        return string == null ? this.zenModeDescriptions.getTriggerDescription(zenMode) : string;
    }

    public final Flow getTiles() {
        return this.tiles;
    }
}
