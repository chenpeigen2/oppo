package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.content.res.Configuration;
import com.android.systemui.CoreStartable;
import com.android.systemui.DependencyEx;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RemoteInputQuickSettingsDisabler implements ConfigurationController.ConfigurationListener, CoreStartable {
    private final CoroutineScope backgroundScope;
    private final CommandQueue commandQueue;
    private final Context context;
    public boolean isLandscape;
    private RemoteInputQuickSettingsDisablerEx mEx;
    public boolean remoteInputActive;
    private final ShadeModeInteractor shadeModeInteractor;
    public boolean shouldUseSplitNotificationShade;
    private final SplitShadeStateController splitShadeStateController;

    public RemoteInputQuickSettingsDisabler(Context context, CommandQueue commandQueue, SplitShadeStateController splitShadeStateController, ShadeModeInteractor shadeModeInteractor, ConfigurationController configurationController, CoroutineScope coroutineScope) {
        this.context = context;
        this.commandQueue = commandQueue;
        this.splitShadeStateController = splitShadeStateController;
        this.shadeModeInteractor = shadeModeInteractor;
        this.backgroundScope = coroutineScope;
        this.shouldUseSplitNotificationShade = splitShadeStateController.shouldUseSplitNotificationShade(context.getResources());
        this.isLandscape = context.getResources().getConfiguration().orientation == 2;
        configurationController.addCallback(this);
        this.mEx = (RemoteInputQuickSettingsDisablerEx) DependencyEx.sDependency.getDependency(RemoteInputQuickSettingsDisablerEx.class);
    }

    public final int adjustDisableFlags(int i) {
        return (!this.remoteInputActive || ((!this.isLandscape || this.shouldUseSplitNotificationShade) && !this.mEx.isFoldOpenAndLarge())) ? i : i | 1;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) {
        boolean z = false;
        boolean z2 = configuration.orientation == 2;
        if (z2 != this.isLandscape) {
            this.isLandscape = z2;
            z = true;
        }
        boolean zShouldUseSplitNotificationShade = this.splitShadeStateController.shouldUseSplitNotificationShade(this.context.getResources());
        if (zShouldUseSplitNotificationShade != this.shouldUseSplitNotificationShade) {
            this.shouldUseSplitNotificationShade = zShouldUseSplitNotificationShade;
            z = true;
        }
        if (z) {
            this.commandQueue.recomputeDisableFlags(this.context.getDisplayId(), true);
        }
    }

    public final void setRemoteInputActive(boolean z) {
        if (this.remoteInputActive != z) {
            this.remoteInputActive = z;
            this.commandQueue.recomputeDisableFlags(this.context.getDisplayId(), true);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
